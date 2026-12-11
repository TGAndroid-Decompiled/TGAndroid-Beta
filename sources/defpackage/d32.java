package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class d32 implements ykc {
    public final byte a;
    public final Object b;

    public d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        ye9 ye9Var;
        qd1 qd1Var;
        whc whcVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ca7 ca7Var = (ca7) obj;
                ((l32) obj2).d0 = ca7Var;
                return Boolean.valueOf(MediaController.y().n0(ah4.t(ca7Var), ca7Var, 0L, true, null, 0L));
            case 1:
                xo8 xo8Var = (xo8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = jwb.Gc;
                if (jwb.I.o()) {
                    i = 3;
                }
                pob c = ur3.c(i * 0.12f, i2);
                c.t = true;
                c.m = jwb.hf;
                imageReceiver.a0(vs5.p(g6d.b(xo8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(am.p)))), null, null, null, new hl2(c), null, 0);
                view3.addOnAttachStateChangeListener(new wo8(imageReceiver, (byte) 0));
                imageReceiver.q0(am.M(14.0f));
                return new jc1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((p65) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!rhc.K(ye9Var.U(view).f));
            case 3:
                Paint[] paintArr = ((xk5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                l46 l46Var = (l46) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(l46Var.getContext(), new a46(l46Var), false, false, false, l46Var.q1);
                    b32Var.Y0(jh6.M0(2131754421, null));
                    b32Var.d3 = new bq4(l46Var, b32Var, false, (byte) 5);
                    b32Var.setOnDismissListener(new h5((byte) 5));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.M1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (qd1Var = l46Var.z1) != null) {
                    qd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                wm6 wm6Var = (wm6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    am.f3(new rm6(wm6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                nh1 nh1Var = (nh1) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                nh1Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.s7;
                profileActivity.getClass();
                if (uRLSpan != null) {
                    profileActivity.q3(uRLSpan.getURL(), null);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 8:
                int i3 = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i3 == -1) {
                    return Boolean.TRUE;
                }
                if (i3 == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                ca7 ca7Var2 = (ca7) obj;
                ((i9a) obj2).g2 = ca7Var2;
                return Boolean.valueOf(MediaController.y().n0(ah4.t(ca7Var2), ca7Var2, 0L, true, null, 0L));
            case 10:
                z6b z6bVar = (z6b) obj2;
                return z6bVar.r[((Integer) obj).intValue() % z6bVar.r.length];
            case 11:
                aqb aqbVar = (aqb) obj2;
                return aqbVar.r[((Integer) obj).intValue() % aqbVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((whc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!rhc.K(whcVar.U(view2).f));
            default:
                return new xvc((su) obj2, (Integer) obj, (byte) 27);
        }
    }
}
