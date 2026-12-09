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
public final class h32 implements hlc {
    public final byte a;
    public final Object b;

    public h32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        hf9 hf9Var;
        qd1 qd1Var;
        gic gicVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pa7 pa7Var = (pa7) obj;
                ((p32) obj2).d0 = pa7Var;
                return Boolean.valueOf(MediaController.z().q0(bh4.t(pa7Var), pa7Var, 0L, true, null, 0L));
            case 1:
                hp8 hp8Var = (hp8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = nwb.Gc;
                if (nwb.I.o()) {
                    i = 3;
                }
                tob c = vr3.c(i * 0.12f, i2);
                c.t = true;
                c.m = nwb.hf;
                imageReceiver.a0(ws5.p(q6d.b(hp8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new hl2(c), null, 0);
                view3.addOnAttachStateChangeListener(new gp8(imageReceiver, (byte) 0));
                imageReceiver.q0(bm.M(14.0f));
                return new jc1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((p65) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!bic.K(hf9Var.U(view).f));
            case 3:
                Paint[] paintArr = ((yk5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                o46 o46Var = (o46) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    f32 f32Var = new f32(o46Var.getContext(), new c46(o46Var), false, false, false, o46Var.q1);
                    f32Var.Y0(kh6.M0(2131754421, null));
                    f32Var.d3 = new dq4(o46Var, f32Var, false, (byte) 5);
                    f32Var.setOnDismissListener(new h5((byte) 5));
                    f32Var.X0(1, false);
                    f32Var.v0();
                    MediaController.Z1 = true;
                    f32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    f32Var.show();
                } else if (num.intValue() == 6 && (qd1Var = o46Var.z1) != null) {
                    qd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                wm6 wm6Var = (wm6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.f3(new sm6(wm6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.s7;
                profileActivity.getClass();
                if (uRLSpan != null) {
                    profileActivity.p3(uRLSpan.getURL(), null);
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
                pa7 pa7Var2 = (pa7) obj;
                ((q9a) obj2).g2 = pa7Var2;
                return Boolean.valueOf(MediaController.z().q0(bh4.t(pa7Var2), pa7Var2, 0L, true, null, 0L));
            case 9:
                d7b d7bVar = (d7b) obj2;
                return d7bVar.r[((Integer) obj).intValue() % d7bVar.r.length];
            case 10:
                eqb eqbVar = (eqb) obj2;
                return eqbVar.r[((Integer) obj).intValue() % eqbVar.r.length];
            case 11:
                if (((View) obj).getParent() != ((gic) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!bic.K(gicVar.U(view2).f));
            default:
                return new gwc((tu) obj2, (Integer) obj, (byte) 27);
        }
    }
}
