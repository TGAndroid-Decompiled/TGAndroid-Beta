package defpackage;

import android.app.DownloadManager;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class h17 implements r28 {
    public final k5 a;
    public final ef b;
    public final ArrayList c;
    public float e;
    public boolean f;
    public boolean h;
    public int n;
    public CountDownLatch r;
    public final js7 s;
    public final boolean w;
    public final HashMap d = new HashMap();
    public final AtomicBoolean x = new AtomicBoolean();

    public h17(Context context, k5 k5Var, ArrayList arrayList, js7 js7Var) {
        ab3 ab3Var;
        this.a = k5Var;
        this.c = arrayList;
        this.s = js7Var;
        this.w = ((qh7) arrayList.get(0)).U3();
        v28.f(k5Var.a).a(this, v28.a2);
        int i = k5Var.a;
        v28.f(i).a(this, v28.Z1);
        v28.f(i).a(this, v28.b2);
        if (PhotoViewer.r0().W0()) {
            ab3Var = new ab3();
        } else {
            ab3Var = null;
        }
        ef efVar = new ef(2, ab3Var, context);
        this.b = efVar;
        efVar.n(uo6.M0(2131748418, null));
        efVar.setCancelable(true);
        efVar.L = true;
        efVar.setOnCancelListener(new yu0(this, (byte) 14));
    }

    public final void a(java.io.File r28, java.io.File r29, java.lang.String r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h17.a(java.io.File, java.io.File, java.lang.String):void");
    }

    public final boolean b(qh7 qh7Var) {
        TLRPC.MessageMedia r1;
        TLRPC.Photo photo;
        TLRPC.PhotoSize y;
        ?? r2;
        ?? r6;
        boolean z = false;
        if (!qh7Var.P3() || (r1 = qh7.r1(qh7Var.k)) == null || (photo = r1.photo) == null || r1.document == null || (y = mk4.y(photo.sizes, cn.b1(true), false, null, true)) == null) {
            return false;
        }
        mk4.I(this.a.a);
        File M = mk4.M(y, null, false, true);
        File M2 = mk4.M(r1.document, null, false, true);
        if (M != null && M.exists()) {
            r2 = 0;
        } else {
            r2 = 1;
        }
        if (M2 != null && M2.exists()) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        int i = r2 + r6;
        if (i > 0) {
            this.r = new CountDownLatch(i);
            cn.g3(new z37(this, (boolean) r2, y, qh7Var, r1.photo, (boolean) r6, r1.document));
            this.r.await();
        }
        if (!this.f) {
            if (M == null || !M.exists()) {
                M = mk4.M(y, null, true, true);
            }
            if (M2 == null || !M2.exists()) {
                M2 = mk4.M(r1.document, null, true, true);
            }
            if (M != null && M.exists() && M2 != null && M2.exists()) {
                String F = mk4.F(M);
                if (TextUtils.isEmpty(F)) {
                    F = "jpg";
                }
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(F.toLowerCase());
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    mimeTypeFromExtension = "image/jpeg";
                }
                String q0 = cn.q0(0, F);
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Downloads.getContentUri("external_primary");
                    contentValues.put("relative_path", new File(Environment.DIRECTORY_DOWNLOADS, "Telegram") + File.separator);
                    contentValues.put("_display_name", q0);
                    contentValues.put("mime_type", mimeTypeFromExtension);
                    Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
                    if (insert != null) {
                        OutputStream openOutputStream = a.b.getContentResolver().openOutputStream(insert);
                        if (openOutputStream != null) {
                            try {
                                MediaController.G0(M, M2, openOutputStream, null);
                                z = !this.f;
                                openOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    openOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        if (z) {
                            this.n++;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                    }
                } else {
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Telegram");
                    file.mkdirs();
                    File file2 = new File(file, q0);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        MediaController.G0(M, M2, fileOutputStream, null);
                        fileOutputStream.close();
                        if (this.f) {
                            file2.delete();
                        } else {
                            ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file2.getName(), file2.getName(), false, mimeTypeFromExtension, file2.getAbsolutePath(), file2.length(), true);
                            this.n++;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                float size = (100.0f / this.c.size()) + this.e;
                this.e = size;
                cn.g3(new f17(this, (int) size, (byte) 4));
                return true;
            }
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.a2;
        HashMap hashMap = this.d;
        if (i != i3 && i != v28.b2) {
            if (i == v28.Z1 && hashMap.containsKey((String) objArr[0])) {
                cn.g3(new f17(this, (int) y50.B(((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()), this.c.size(), 100.0f, this.e), (byte) 0));
            }
        } else if (hashMap.remove((String) objArr[0]) != null) {
            this.r.countDown();
        }
    }
}
