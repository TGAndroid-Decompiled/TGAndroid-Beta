package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
public final class u02 implements gj, ed, fn3, nq5, wf6, s27, rw9, si7, lf5, mi7, l83 {
    public final byte a;
    public final long b;
    public final Object c;

    public u02(long j, db0 db0Var) {
        this.a = (byte) 10;
        this.b = j;
        this.c = db0Var;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        qeb qebVar = (qeb) this.c;
        fg7.s1(qebVar.a0.a).O1().q(this.b, str, new heb(qebVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        db0 db0Var = (db0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = db0Var.a;
        dr8 dr8Var = db0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(er8.a(dr8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(er8.a(dr8Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 6:
                float[] fArr = FragmentContextView.W0;
                kca.B(((ng6) obj).h.K1).q0(ica.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.C1;
                kca.B(((int[]) obj)[0]).q0(ica.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                t01 t01Var = (t01) this.c;
                long j = this.b;
                lq5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    t01Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                lq5 p2 = imageReceiver.p();
                if (z && p2 != null && !p2.c.isRecycled()) {
                    Bitmap bitmap2 = p2.c;
                    if (bitmap2 == null) {
                        Drawable drawable2 = p2.d;
                        if (drawable2 instanceof BitmapDrawable) {
                            bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                        }
                    }
                    if (bitmap2 != null) {
                        if (resultCallback != null) {
                            resultCallback.onComplete(new Pair(Long.valueOf(j2), bitmap2));
                        }
                        Utilities.e.c(new zf2(j2, bitmap2, (byte) 1));
                        return;
                    } else if (resultCallback != null) {
                        resultCallback.onComplete(null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        phc phcVar = (phc) this.c;
        if (str == null) {
            ho3.K(tL_error);
        }
        gl.e3(new do3(phcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final n83 createDataSource() {
        return new hkc(((lkc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        e4c e4cVar = (e4c) this.c;
        e eVar = e4cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            fg7 messagesController = eVar.getMessagesController();
            jc jcVar = new jc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, jcVar, null, new rg1(e4cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final void i(boolean z) {
        ov1 ov1Var = ((l6c) this.c).s;
        if (vo8.A(ov1Var)) {
            ov1Var.Ga(this.b, false);
        }
    }

    @Override
    public final Object n(b17 b17Var, a07 a07Var, int i) {
        try {
            return b17Var.o(a07Var, or5.u(iw6.a(a07Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            xkd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return bte.b(e);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                y1a y1aVar = ((yk3) obj).D0.e0;
                wm3 wm3Var = (wm3) y1aVar.y0.f(j);
                if (wm3Var != null) {
                    y1aVar.y0.l(j);
                    y1aVar.u0.remove(wm3Var);
                    y1aVar.w0.remove(wm3Var);
                    y1aVar.v0.remove(wm3Var);
                    y1aVar.f();
                    ui7.a0(y1aVar.t0).a.c(new ht(y1aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((hk3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        j22 j22Var = (j22) this.c;
        x12 x12Var = j22Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        long j = this.b;
        if (x12Var != chatAttachAlertPhotoLayout && x12Var != j22Var.w1) {
            if (!x12Var.W(z, i, i2, j, j22Var.w0())) {
                j22Var.F4 = true;
                j22Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = j22Var.R0(z, i, i2, j, j22Var.w0());
        }
        dy1 dy1Var = j22Var.m1;
        if (dy1Var != null) {
            dy1Var.f(!R0);
            j22Var.m1 = null;
        }
    }

    public u02(ho3 ho3Var, long j, phc phcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = phcVar;
    }

    public u02(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    @Override
    public final void f(TLRPC.User user) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }
}
