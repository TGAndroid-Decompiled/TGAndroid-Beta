package defpackage;

import android.app.DownloadManager;
import android.content.ContentValues;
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
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class or6 implements jr7 {
    public k5 a;
    public hd b;
    public ArrayList c;
    public HashMap d;
    public float e;
    public boolean f;
    public boolean h;
    public int n;
    public CountDownLatch r;
    public pi7 s;
    public boolean w;

    public final void a(java.io.File r28, java.io.File r29, java.lang.String r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or6.a(java.io.File, java.io.File, java.lang.String):void");
    }

    public final boolean b(a87 a87Var) {
        TLRPC.MessageMedia n1;
        TLRPC.Photo photo;
        TLRPC.PhotoSize x;
        ?? r2;
        ?? r6;
        boolean z = false;
        if (!a87Var.D3() || (n1 = a87.n1(a87Var.k)) == null || (photo = n1.photo) == null || n1.document == null || (x = vd4.x(photo.sizes, gl.Z0(true), false, null, true)) == null) {
            return false;
        }
        vd4.H(this.a.a);
        File L = vd4.L(x, null, false, true);
        File L2 = vd4.L(n1.document, null, false, true);
        if (L != null && L.exists()) {
            r2 = 0;
        } else {
            r2 = 1;
        }
        if (L2 != null && L2.exists()) {
            r6 = 0;
        } else {
            r6 = 1;
        }
        int i = r2 + r6;
        if (i > 0) {
            this.r = new CountDownLatch(i);
            gl.d3(new iu6(this, (boolean) r2, x, a87Var, n1.photo, (boolean) r6, n1.document));
            this.r.await();
        }
        if (!this.f) {
            if (L == null || !L.exists()) {
                L = vd4.L(x, null, true, true);
            }
            if (L2 == null || !L2.exists()) {
                L2 = vd4.L(n1.document, null, true, true);
            }
            if (L != null && L.exists() && L2 != null && L2.exists()) {
                String E = vd4.E(L);
                if (TextUtils.isEmpty(E)) {
                    E = "jpg";
                }
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(E.toLowerCase());
                if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                    mimeTypeFromExtension = "image/jpeg";
                }
                String q0 = gl.q0(0, E);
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
                                MediaController.M0(L, L2, openOutputStream, null);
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
                        MediaController.M0(L, L2, fileOutputStream, null);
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
                gl.d3(new mr6(this, (int) size, (byte) 3));
                return true;
            }
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        HashMap hashMap = this.d;
        if (i != nr7.Y1 && i != nr7.Z1) {
            if (i == nr7.X1 && hashMap.containsKey((String) objArr[0])) {
                gl.d3(new mr6(this, (int) m00.B(((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()), this.c.size(), 100.0f, this.e), (byte) 0));
            }
        } else if (hashMap.remove((String) objArr[0]) != null) {
            this.r.countDown();
        }
    }
}
