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
public final class m12 implements ak, ud, go3, at5, li6, v47, hp6, pz9, xk7, yh5, qk7, m93 {
    public final byte a;
    public final long b;
    public final Object c;

    public m12(long j, bc0 bc0Var) {
        this.a = (byte) 11;
        this.b = j;
        this.c = bc0Var;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        zhb zhbVar = (zhb) this.c;
        li7.s1(zhbVar.a0.a).O1().q(this.b, str, new rhb(zhbVar, (byte) 2));
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        switch (this.a) {
            case 4:
                q11 q11Var = (q11) this.c;
                long j = this.b;
                ys5 p = imageReceiver.p();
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
                ys5 p2 = imageReceiver.p();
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
                        Utilities.e.b(new ug2(j2, bitmap2, (byte) 1));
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
    public final Object apply(Object obj) {
        bc0 bc0Var = (bc0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = bc0Var.a;
        ju8 ju8Var = bc0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(ku8.a(ju8Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(ku8.a(ju8Var)));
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
                ifa.B(((cj6) obj).h.K1).q0(gfa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
            default:
                String str = LaunchActivity.D1;
                ifa.B(((int[]) obj)[0]).q0(gfa.d(messageMedia, this.b, null, null, null, null, true, 0));
                return;
        }
    }

    @Override
    public final boolean c(ip6 ip6Var, boolean z) {
        qkc qkcVar = (qkc) this.c;
        if (z) {
            qkcVar.a(Long.valueOf(this.b), ip6Var);
            return true;
        }
        return true;
    }

    @Override
    public final o93 createDataSource() {
        return new pnc(((tnc) this.c).h.createDataSource(), this.b);
    }

    @Override
    public final void d(TLRPC.TL_error tL_error, String str) {
        xkc xkcVar = (xkc) this.c;
        if (str == null) {
            kp3.K(tL_error);
        }
        am.g3(new hp3(xkcVar, str), Math.max(0L, (this.b + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void f(boolean z) {
        hw1 hw1Var = ((r9c) this.c).s;
        if (zr8.A(hw1Var)) {
            hw1Var.Ia(this.b, false);
        }
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        l7c l7cVar = (l7c) this.c;
        e eVar = l7cVar.b;
        int size = arrayList.size();
        int[] iArr = new int[1];
        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = new TLRPC.TL_messages_invitedUsers();
        tL_messages_invitedUsers.updates = new TLRPC.TL_updates();
        int i2 = 0;
        while (i2 < size) {
            li7 messagesController = eVar.getMessagesController();
            uc ucVar = new uc((byte) 10);
            long j = this.b;
            messagesController.j(j, (TLRPC.User) arrayList.get(i2), i, null, eVar, false, ucVar, null, new mh1(l7cVar, tL_messages_invitedUsers, iArr, size, arrayList, j), false);
            i2++;
            size = size;
            iArr = iArr;
            tL_messages_invitedUsers = tL_messages_invitedUsers;
        }
    }

    @Override
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        try {
            return e37Var.o(d27Var, bu5.u(my6.a(d27Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return jwe.b(e);
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                v4a v4aVar = ((am3) obj).D0.e0;
                xn3 xn3Var = (xn3) v4aVar.y0.f(j);
                if (xn3Var != null) {
                    v4aVar.y0.l(j);
                    v4aVar.u0.remove(xn3Var);
                    v4aVar.w0.remove(xn3Var);
                    v4aVar.v0.remove(xn3Var);
                    v4aVar.f();
                    zk7.a0(v4aVar.t0).a.b(new gu(v4aVar, j, (byte) 15));
                    return;
                }
                return;
            default:
                ((jl3) obj).a.getMediaDataController().R1(j);
                return;
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        boolean R0;
        b32 b32Var = (b32) this.c;
        p22 p22Var = b32Var.H1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        long j = this.b;
        if (p22Var != chatAttachAlertPhotoLayout && p22Var != b32Var.w1) {
            if (!p22Var.W(z, i, i2, j, b32Var.w0())) {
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
    public final void y0(int i, Drawable drawable) {
        byte b = this.a;
    }

    public m12(kp3 kp3Var, long j, xkc xkcVar) {
        this.a = (byte) 3;
        this.b = j;
        this.c = xkcVar;
    }

    public m12(Object obj, long j, byte b) {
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
