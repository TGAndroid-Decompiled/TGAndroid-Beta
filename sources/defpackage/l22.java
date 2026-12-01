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
public final class l22 implements qhc {
    public final byte a;
    public final Object b;

    public l22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        qb9 qb9Var;
        tc1 tc1Var;
        qec qecVar;
        View view2;
        byte b = this.a;
        int i = 3;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                z77 z77Var = (z77) obj;
                ((t22) obj2).d0 = z77Var;
                return Boolean.valueOf(MediaController.z().q0(nf4.u(z77Var), z77Var, 0L, true, null, 0L));
            case 1:
                sl8 sl8Var = (sl8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = zsb.Gc;
                if (!zsb.I.o()) {
                    i = 6;
                }
                flb c = rq3.c(i * 0.12f, i2);
                c.t = true;
                c.m = zsb.hf;
                imageReceiver.a0(iq5.p(y2d.b(sl8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(gl.p)))), null, null, null, new lk2(c), null, 0);
                view3.addOnAttachStateChangeListener(new rl8(imageReceiver, (byte) 0));
                imageReceiver.q0(gl.M(14.0f));
                return new mb1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((b45) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!lec.K(qb9Var.U(view).f));
            case 3:
                Paint[] paintArr = ((ki5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                y16 y16Var = (y16) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    j22 j22Var = new j22(y16Var.getContext(), new n16(y16Var), false, false, false, y16Var.G1);
                    j22Var.Y0(ue6.M0(2131754421, null));
                    j22Var.d3 = new jl4(y16Var, j22Var, false, (byte) 6);
                    j22Var.setOnDismissListener(new h5((byte) 5));
                    j22Var.X0(1, false);
                    j22Var.v0();
                    MediaController.Z1 = true;
                    j22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    j22Var.show();
                } else if (num.intValue() == 6 && (tc1Var = y16Var.P1) != null) {
                    tc1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                fk6 fk6Var = (fk6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    gl.d3(new bk6(fk6Var, (byte) 3));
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
                z77 z77Var2 = (z77) obj;
                ((i6a) obj2).g2 = z77Var2;
                return Boolean.valueOf(MediaController.z().q0(nf4.u(z77Var2), z77Var2, 0L, true, null, 0L));
            case 9:
                p3b p3bVar = (p3b) obj2;
                return p3bVar.r[((Integer) obj).intValue() % p3bVar.r.length];
            case 10:
                qmb qmbVar = (qmb) obj2;
                return qmbVar.r[((Integer) obj).intValue() % qmbVar.r.length];
            case 11:
                if (((View) obj).getParent() != ((qec) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!lec.K(qecVar.U(view2).f));
            default:
                return new uzc((vt) obj2, (Integer) obj, (byte) 5);
        }
    }
}
