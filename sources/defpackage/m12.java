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
public final class m12 implements bk, vd, to3, xt5, jj6, t57, dq6, y0a, xl7, vi5, ql7, aa3 {
    public final byte a;
    public final long b;
    public final Object c;

    public m12(long j, cc0 cc0Var) {
        this.a = (byte) 11;
        this.b = j;
        this.c = cc0Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        boolean R0;
        b32 b32Var = (b32) this.c;
        p22 p22Var = b32Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        long j = this.b;
        if (p22Var != chatAttachAlertPhotoLayout && p22Var != b32Var.w1) {
            if (!p22Var.X(z, i, i2, j, b32Var.w0())) {
                b32Var.F4 = true;
                b32Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = b32Var.R0(z, i, i2, j, b32Var.w0());
        }
        wy1 wy1Var = b32Var.m1;
        if (wy1Var != null) {
            wy1Var.f(!R0);
            b32Var.m1 = null;
        }
    }

    @Override
    public final void a(String str) {
        sjb sjbVar = (sjb) this.c;
        lj7.s1(sjbVar.a0.a).O1().q(this.b, str, new kjb(sjbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        cc0 cc0Var = (cc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = cc0Var.a;
        mv8 mv8Var = cc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(nv8.a(mv8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(nv8.a(mv8Var)));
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
                qga.B(((ak6) obj).h.K1).q0(oga.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.D1;
                qga.B(((int[]) obj)[0]).q0(oga.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        xmc xmcVar = (xmc) this.c;
        if (str == null) {
            zp3.K(tL_error);
        }
        bm.g3(new wp3(xmcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final ca3 createDataSource() {
        return new ppc(((tpc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final boolean d(eq6 eq6Var, boolean z) {
        qmc qmcVar = (qmc) this.c;
        if (z) {
            qmcVar.a(Long.valueOf(this.b), eq6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        l9c l9cVar = (l9c) this.c;
        e eVar = l9cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            lj7 messagesController = eVar.getMessagesController();
            vc vcVar = new vc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, vcVar, null, new ph1(l9cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final Object k(d47 d47Var, a37 a37Var, int i) {
        try {
            return d47Var.o(a37Var, yu5.u(kz6.a(a37Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return nye.b(e);
        }
    }

    @Override
    public final void n(boolean z) {
        gw1 gw1Var = ((rbc) this.c).s;
        if (ct8.B(gw1Var)) {
            gw1Var.Ea(this.b, false);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                c6a c6aVar = ((om3) obj).D0.e0;
                ko3 ko3Var = (ko3) c6aVar.y0.f(j);
                if (ko3Var != null) {
                    c6aVar.y0.l(j);
                    c6aVar.u0.remove(ko3Var);
                    c6aVar.w0.remove(ko3Var);
                    c6aVar.v0.remove(ko3Var);
                    c6aVar.f();
                    zl7.a0(c6aVar.t0).a.b(new hu(c6aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((xl3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                q11 q11Var = (q11) this.c;
                long j = this.b;
                vt5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    q11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                vt5 p2 = imageReceiver.p();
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

    @Override
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    public m12(zp3 zp3Var, long j, xmc xmcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = xmcVar;
    }

    public m12(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void i(ImageReceiver imageReceiver) {
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e(TLRPC.User user) {
    }

    private final void g(int i, Drawable drawable) {
    }

    private final void h(int i, Drawable drawable) {
    }
}
