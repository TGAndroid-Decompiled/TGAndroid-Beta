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
public final class u12 implements ogc {
    public final byte a;
    public final Object b;

    public u12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        ra9 ra9Var;
        ic1 ic1Var;
        odc odcVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a77 a77Var = (a77) obj;
                ((c22) obj2).P = a77Var;
                return Boolean.valueOf(MediaController.z().q0(se4.u(a77Var), a77Var, 0L, true, null, 0L));
            case 1:
                rk8 rk8Var = (rk8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = xrb.Gc;
                if (xrb.I.o()) {
                    i = 3;
                }
                dkb c = yp3.c(i * 0.12f, i2);
                c.t = true;
                c.m = xrb.hf;
                imageReceiver.a0(mp5.p(y1d.b(rk8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(hl.p)))), null, null, null, new sj2(c), null, 0);
                view3.addOnAttachStateChangeListener(new qk8(imageReceiver, (byte) 0));
                imageReceiver.q0(hl.M(14.0f));
                return new ab1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((e35) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!jdc.K(ra9Var.U(view).f));
            case 3:
                Paint[] paintArr = ((nh5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                b16 b16Var = (b16) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    s12 s12Var = new s12(b16Var.getContext(), new q06(b16Var), false, false, false, b16Var.G1);
                    s12Var.n = true;
                    s12Var.w1(xd6.M0(2131754421, null));
                    s12Var.W3 = new ao4(b16Var, s12Var, false, (byte) 4);
                    s12Var.setOnDismissListener(new h5((byte) 5));
                    s12Var.u1(1, false);
                    s12Var.a1();
                    MediaController.Z1 = true;
                    s12Var.d2.getClass();
                    ChatAttachAlertPhotoLayout.i0();
                    s12Var.show();
                } else if (num.intValue() == 6 && (ic1Var = b16Var.P1) != null) {
                    ic1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                jj6 jj6Var = (jj6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    hl.d3(new ej6(jj6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.getClass();
                if (uRLSpan != null) {
                    profileActivity.e3(uRLSpan.getURL(), null);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 7:
                int i3 = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i3 == -1) {
                    return Boolean.TRUE;
                }
                if (i3 == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                a77 a77Var2 = (a77) obj;
                ((j5a) obj2).k2 = a77Var2;
                return Boolean.valueOf(MediaController.z().q0(se4.u(a77Var2), a77Var2, 0L, true, null, 0L));
            case 9:
                o2b o2bVar = (o2b) obj2;
                return o2bVar.r[((Integer) obj).intValue() % o2bVar.r.length];
            case 10:
                olb olbVar = (olb) obj2;
                return olbVar.r[((Integer) obj).intValue() % olbVar.r.length];
            case 11:
                if (((View) obj).getParent() != ((odc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!jdc.K(odcVar.U(view2).f));
            default:
                return new uyc((wt) obj2, (Integer) obj, (byte) 5);
        }
    }
}
