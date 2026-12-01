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
public final class l22 implements thc {
    public final byte a;
    public final Object b;

    public l22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        tb9 tb9Var;
        tc1 tc1Var;
        tec tecVar;
        View view2;
        byte b = this.a;
        int i = 3;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a87 a87Var = (a87) obj;
                ((t22) obj2).d0 = a87Var;
                return Boolean.valueOf(MediaController.z().q0(of4.u(a87Var), a87Var, 0L, true, null, 0L));
            case 1:
                vl8 vl8Var = (vl8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = ctb.Gc;
                if (!ctb.I.o()) {
                    i = 6;
                }
                ilb c = sq3.c(i * 0.12f, i2);
                c.t = true;
                c.m = ctb.hf;
                imageReceiver.a0(jq5.p(b3d.b(vl8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(gl.p)))), null, null, null, new lk2(c), null, 0);
                view3.addOnAttachStateChangeListener(new ul8(imageReceiver, (byte) 0));
                imageReceiver.q0(gl.M(14.0f));
                return new mb1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((c45) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!oec.K(tb9Var.U(view).f));
            case 3:
                Paint[] paintArr = ((li5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                z16 z16Var = (z16) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    j22 j22Var = new j22(z16Var.getContext(), new o16(z16Var), false, false, false, z16Var.G1);
                    j22Var.Y0(ve6.M0(2131754421, null));
                    j22Var.d3 = new jl4(z16Var, j22Var, false, (byte) 6);
                    j22Var.setOnDismissListener(new h5((byte) 5));
                    j22Var.X0(1, false);
                    j22Var.v0();
                    MediaController.Z1 = true;
                    j22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    j22Var.show();
                } else if (num.intValue() == 6 && (tc1Var = z16Var.P1) != null) {
                    tc1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                gk6 gk6Var = (gk6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    gl.d3(new ck6(gk6Var, (byte) 3));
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
                a87 a87Var2 = (a87) obj;
                ((l6a) obj2).g2 = a87Var2;
                return Boolean.valueOf(MediaController.z().q0(of4.u(a87Var2), a87Var2, 0L, true, null, 0L));
            case 9:
                s3b s3bVar = (s3b) obj2;
                return s3bVar.r[((Integer) obj).intValue() % s3bVar.r.length];
            case 10:
                tmb tmbVar = (tmb) obj2;
                return tmbVar.r[((Integer) obj).intValue() % tmbVar.r.length];
            case 11:
                if (((View) obj).getParent() != ((tec) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!oec.K(tecVar.U(view2).f));
            default:
                return new xzc((vt) obj2, (Integer) obj, (byte) 5);
        }
    }
}
