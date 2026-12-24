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
public final class c52 implements lyc {
    public final byte a;
    public final Object b;

    public c52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        uo9 uo9Var;
        kf1 kf1Var;
        yuc yucVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fi7 fi7Var = (fi7) obj;
                ((k52) obj2).g0 = fi7Var;
                return Boolean.valueOf(MediaController.x().m0(yz6.r(fi7Var), fi7Var, 0L, true, null, 0L));
            case 1:
                hy8 hy8Var = (hy8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = l8c.Ac;
                if (l8c.I.o()) {
                    i = 3;
                }
                q0c c = hw3.c(i * 0.12f, i2);
                c.s = true;
                c.l = l8c.bf;
                imageReceiver.Z(xz5.p(kld.b(hy8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(cn.p)))), null, null, null, new zn2(c), null, 0);
                view3.addOnAttachStateChangeListener(new gy8(imageReceiver, (byte) 0));
                imageReceiver.p0(cn.M(14.0f));
                return new ce1(imageReceiver, view3.getContext().getResources().getDrawable(2131231656).mutate(), false, (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((hd5) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!suc.K(uo9Var.W(view).f));
            case 3:
                Paint[] paintArr = ((wr5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                zb6 zb6Var = (zb6) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    a52 a52Var = new a52(zb6Var.getContext(), new ob6(zb6Var), false, false, false, zb6Var.v1);
                    a52Var.Y0(xo6.M0(2131754421, null));
                    a52Var.g3 = new ct4(zb6Var, a52Var, false, (byte) 7);
                    a52Var.setOnDismissListener(new h5((byte) 5));
                    a52Var.X0(1, false);
                    a52Var.u0();
                    MediaController.Q1 = true;
                    a52Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    a52Var.show();
                } else if (num.intValue() == 6 && (kf1Var = zb6Var.E1) != null) {
                    kf1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                nu6 nu6Var = (nu6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    cn.g3(new ju6(nu6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                i98 i98Var = (i98) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                i98Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                if (uRLSpan != null) {
                    profileActivity.C3(uRLSpan.getURL(), null);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 8:
                int i3 = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i3 == -1) {
                    return Boolean.TRUE;
                }
                if (i3 != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 9:
                fi7 fi7Var2 = (fi7) obj;
                ((cka) obj2).j2 = fi7Var2;
                return Boolean.valueOf(MediaController.x().m0(yz6.r(fi7Var2), fi7Var2, 0L, true, null, 0L));
            case 10:
                iib iibVar = (iib) obj2;
                return iibVar.r[((Integer) obj).intValue() % iibVar.r.length];
            case 11:
                b2c b2cVar = (b2c) obj2;
                return b2cVar.r[((Integer) obj).intValue() % b2cVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((yuc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!suc.K(yucVar.W(view2).f));
            default:
                return new ykd((vv) obj2, (Integer) obj, (byte) 0);
        }
    }
}
