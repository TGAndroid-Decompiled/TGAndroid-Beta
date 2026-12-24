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
public final class f12 implements bk, vd, uo3, ku5, yj6, yr6, z67, wq6, u2a, cn7, jj5, vm7, v93 {
    public final byte a;
    public final long b;
    public final Object c;

    public f12(long j, cc0 cc0Var) {
        this.a = (byte) 12;
        this.b = j;
        this.c = cc0Var;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        boolean R0;
        u22 u22Var = (u22) this.c;
        i22 i22Var = u22Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
        long j = this.b;
        if (i22Var != chatAttachAlertPhotoLayout && i22Var != u22Var.w1) {
            if (!i22Var.W(z, i, i2, j, u22Var.w0())) {
                u22Var.F4 = true;
                u22Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = u22Var.R0(z, i, i2, j, u22Var.w0());
        }
        py1 py1Var = u22Var.m1;
        if (py1Var != null) {
            py1Var.f(!R0);
            u22Var.m1 = null;
        }
    }

    @Override
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        vlb vlbVar = (vlb) this.c;
        pk7.u1(vlbVar.a0.a).Q1().q(this.b, str, new nlb(vlbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        cc0 cc0Var = (cc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = cc0Var.a;
        fx8 fx8Var = cc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(gx8.a(fx8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(gx8.a(fx8Var)));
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
                pia.B(((pk6) obj).h.K1).q0(nia.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.G1;
                pia.B(((int[]) obj)[0]).q0(nia.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final boolean c(xq6 xq6Var, boolean z) {
        vpc vpcVar = (vpc) this.c;
        if (z) {
            vpcVar.a(Long.valueOf(this.b), xq6Var);
            return true;
        }
        return true;
    }

    @Override
    public final x93 createDataSource() {
        return new ysc(((ctc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        cqc cqcVar = (cqc) this.c;
        if (str == null) {
            cq3.K(tL_error);
        }
        bm.h3(new zp3(cqcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final TLRPC.Document f(TLRPC.Document document) {
        fs6 fs6Var = (fs6) this.c;
        long j = this.b;
        synchronized (fs6Var) {
            fs6Var.e.remove(Long.valueOf(j));
        }
        return fs6Var.i(j);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        ecc eccVar = (ecc) this.c;
        e eVar = eccVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            pk7 messagesController = eVar.getMessagesController();
            vc vcVar = new vc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, vcVar, null, new mh1(eccVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        try {
            return i57Var.o(g47Var, lv5.u(p07.a(g47Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            rtd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return v1f.b(e);
        }
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void p(boolean z) {
        zv1 zv1Var = ((kec) this.c).s;
        if (vu8.B(zv1Var)) {
            zv1Var.Ga(this.b, false);
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                b8a b8aVar = ((om3) obj).D0.e0;
                lo3 lo3Var = (lo3) b8aVar.y0.f(j);
                if (lo3Var != null) {
                    b8aVar.y0.l(j);
                    b8aVar.u0.remove(lo3Var);
                    b8aVar.w0.remove(lo3Var);
                    b8aVar.v0.remove(lo3Var);
                    b8aVar.f();
                    en7.a0(b8aVar.t0).a.b(new hu(b8aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((wl3) obj).a.getMediaDataController().S1(j);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                n11 n11Var = (n11) this.c;
                long j = this.b;
                iu5 o = imageReceiver.o();
                if (z && o != null) {
                    Bitmap bitmap = o.c;
                    if (bitmap == null) {
                        Drawable drawable = o.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    n11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                iu5 o2 = imageReceiver.o();
                if (z && o2 != null && !o2.c.isRecycled()) {
                    Bitmap bitmap2 = o2.c;
                    if (bitmap2 == null) {
                        Drawable drawable2 = o2.d;
                        if (drawable2 instanceof BitmapDrawable) {
                            bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                        }
                    }
                    if (bitmap2 != null) {
                        if (resultCallback != null) {
                            resultCallback.onComplete(new Pair(Long.valueOf(j2), bitmap2));
                        }
                        Utilities.e.b(new dh2(j2, bitmap2, (byte) 1));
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

    public f12(cq3 cq3Var, long j, cqc cqcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = cqcVar;
    }

    public f12(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void g(TLRPC.User user) {
    }

    private final void e(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
