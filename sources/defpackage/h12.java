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
public final class h12 implements pj, nd, yn3, qr5, ch6, x37, vn6, sy9, yj7, og5, rj7, e93 {
    public final byte a;
    public final long b;
    public final Object c;

    public h12(long j, rb0 rb0Var) {
        this.a = (byte) 11;
        this.b = j;
        this.c = rb0Var;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        ahb ahbVar = (ahb) this.c;
        kh7.s1(ahbVar.a0.a).O1().q(this.b, str, new sgb(ahbVar, (byte) 2));
    }

    @Override
    public final Object apply(Object obj) {
        rb0 rb0Var = (rb0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = rb0Var.a;
        gt8 gt8Var = rb0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(ht8.a(gt8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(ht8.a(gt8Var)));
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
                kea.B(((th6) obj).h.K1).q0(iea.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.C1;
                kea.B(((int[]) obj)[0]).q0(iea.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                g11 g11Var = (g11) this.c;
                long j = this.b;
                or5 p = imageReceiver.p();
                if (z && p != null) {
                    Bitmap bitmap = p.c;
                    if (bitmap == null) {
                        Drawable drawable = p.d;
                        if (drawable instanceof BitmapDrawable) {
                            bitmap = ((BitmapDrawable) drawable).getBitmap();
                        }
                    }
                    g11Var.onComplete(new Pair(Long.valueOf(j), bitmap));
                    return;
                }
                return;
            default:
                ResultCallback resultCallback = (ResultCallback) this.c;
                long j2 = this.b;
                or5 p2 = imageReceiver.p();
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
                        Utilities.e.b(new mg2(j2, bitmap2, (byte) 1));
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
        fkc fkcVar = (fkc) this.c;
        if (str == null) {
            dp3.K(tL_error);
        }
        pl.f3(new zo3(fkcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final g93 createDataSource() {
        return new xmc(((bnc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final boolean d(wn6 wn6Var, boolean z) {
        yjc yjcVar = (yjc) this.c;
        if (z) {
            yjcVar.a(Long.valueOf(this.b), wn6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        q6c q6cVar = (q6c) this.c;
        e eVar = q6cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            kh7 messagesController = eVar.getMessagesController();
            sc scVar = new sc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, scVar, null, new eh1(q6cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final void g(boolean z) {
        bw1 bw1Var = ((x8c) this.c).s;
        if (xq8.A(bw1Var)) {
            bw1Var.Ha(this.b, false);
        }
    }

    @Override
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        try {
            return g27Var.o(f17Var, rs5.u(nx6.a(f17Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return tve.b(e);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                z3a z3aVar = ((rl3) obj).D0.e0;
                pn3 pn3Var = (pn3) z3aVar.y0.f(j);
                if (pn3Var != null) {
                    z3aVar.y0.l(j);
                    z3aVar.u0.remove(pn3Var);
                    z3aVar.w0.remove(pn3Var);
                    z3aVar.v0.remove(pn3Var);
                    z3aVar.f();
                    ak7.a0(z3aVar.t0).a.b(new wt(z3aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((al3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        w22 w22Var = (w22) this.c;
        k22 k22Var = w22Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        long j = this.b;
        if (k22Var != chatAttachAlertPhotoLayout && k22Var != w22Var.w1) {
            if (!k22Var.W(z, i, i2, j, w22Var.w0())) {
                w22Var.F4 = true;
                w22Var.dismiss();
            }
            R0 = false;
        } else {
            R0 = w22Var.R0(z, i, i2, j, w22Var.w0());
        }
        qy1 qy1Var = w22Var.m1;
        if (qy1Var != null) {
            qy1Var.f(!R0);
            w22Var.m1 = null;
        }
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    public h12(dp3 dp3Var, long j, fkc fkcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = fkcVar;
    }

    public h12(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    private final void j(ImageReceiver imageReceiver) {
    }

    private final void k(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e(TLRPC.User user) {
    }

    private final void h(int i, Drawable drawable) {
    }

    private final void i(int i, Drawable drawable) {
    }
}
