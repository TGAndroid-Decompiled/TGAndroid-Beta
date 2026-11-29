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
public final class q22 implements sfc {
    public final byte a;
    public final Object b;

    public q22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        u99 u99Var;
        id1 id1Var;
        scc sccVar;
        View view2;
        byte b = this.a;
        int i = 3;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                s67 s67Var = (s67) obj;
                ((y22) obj2).P = s67Var;
                return Boolean.valueOf(MediaController.z().q0(te4.t(s67Var), s67Var, 0L, true, null, 0L));
            case 1:
                sj8 sj8Var = (sj8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = brb.Gc;
                if (!brb.I.o()) {
                    i = 6;
                }
                gjb c = sq3.c(i * 0.12f, i2);
                c.t = true;
                c.m = brb.hf;
                imageReceiver.a0(ep5.p(r0d.b(sj8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(hm.p)))), null, null, null, new qk2(c), null, 0);
                view3.addOnAttachStateChangeListener(new rj8(imageReceiver, (byte) 0));
                imageReceiver.q0(hm.L(14.0f));
                return new ac1(imageReceiver, view3.getContext().getResources().getDrawable(2131231651).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((e35) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!ncc.K(u99Var.U(view).f));
            case 3:
                Paint[] paintArr = ((eh5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                t06 t06Var = (t06) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    o22 o22Var = new o22(t06Var.getContext(), new i06(t06Var), false, false, false, t06Var.G1);
                    o22Var.n = true;
                    o22Var.w1(nd6.M0(2131754421, null));
                    o22Var.W3 = new pk4(t06Var, o22Var, false, (byte) 6);
                    o22Var.setOnDismissListener(new h5((byte) 5));
                    o22Var.u1(1, false);
                    o22Var.a1();
                    MediaController.Z1 = true;
                    o22Var.d2.getClass();
                    ChatAttachAlertPhotoLayout.i0();
                    o22Var.show();
                } else if (num.intValue() == 6 && (id1Var = t06Var.P1) != null) {
                    id1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                bj6 bj6Var = (bj6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    hm.c3(new wi6(bj6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.e7;
                profileActivity.getClass();
                if (uRLSpan != null) {
                    profileActivity.i3(uRLSpan.getURL(), null);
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
                s67 s67Var2 = (s67) obj;
                ((k4a) obj2).k2 = s67Var2;
                return Boolean.valueOf(MediaController.z().q0(te4.t(s67Var2), s67Var2, 0L, true, null, 0L));
            case 9:
                o1b o1bVar = (o1b) obj2;
                return o1bVar.r[((Integer) obj).intValue() % o1bVar.r.length];
            case 10:
                rkb rkbVar = (rkb) obj2;
                return rkbVar.r[((Integer) obj).intValue() % rkbVar.r.length];
            case 11:
                if (((View) obj).getParent() != ((scc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!ncc.K(sccVar.U(view2).f));
            default:
                return new hzc((wu) obj2, (Integer) obj, (byte) 2);
        }
    }
}
