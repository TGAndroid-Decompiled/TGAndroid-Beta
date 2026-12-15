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
public final class d32 implements anc {
    public final byte a;
    public final Object b;

    public d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        eg9 eg9Var;
        td1 td1Var;
        yjc yjcVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bb7 bb7Var = (bb7) obj;
                ((l32) obj2).d0 = bb7Var;
                return Boolean.valueOf(MediaController.y().m0(jo4.t(bb7Var), bb7Var, 0L, true, null, 0L));
            case 1:
                bq8 bq8Var = (bq8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = eyb.Ac;
                if (eyb.I.o()) {
                    i = 3;
                }
                lqb c = ls3.c(i * 0.12f, i2);
                c.t = true;
                c.m = eyb.bf;
                imageReceiver.a0(tt5.p(n8d.b(bq8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new tl2(c), null, 0);
                view3.addOnAttachStateChangeListener(new aq8(imageReceiver, (byte) 0));
                imageReceiver.q0(bm.M(14.0f));
                return new mc1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((i75) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!tjc.K(eg9Var.V(view).f));
            case 3:
                Paint[] paintArr = ((vl5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                k56 k56Var = (k56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(k56Var.getContext(), new z46(k56Var), false, false, false, k56Var.r1);
                    b32Var.Y0(ii6.M0(2131754421, null));
                    b32Var.d3 = new rq4(k56Var, b32Var, false, (byte) 5);
                    b32Var.setOnDismissListener(new h5((byte) 5));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.N1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.E0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (td1Var = k56Var.A1) != null) {
                    td1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                vn6 vn6Var = (vn6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.f3(new qn6(vn6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                g18 g18Var = (g18) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                g18Var.run();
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
                bb7 bb7Var2 = (bb7) obj;
                ((raa) obj2).g2 = bb7Var2;
                return Boolean.valueOf(MediaController.y().m0(jo4.t(bb7Var2), bb7Var2, 0L, true, null, 0L));
            case 10:
                p8b p8bVar = (p8b) obj2;
                return p8bVar.r[((Integer) obj).intValue() % p8bVar.r.length];
            case 11:
                wrb wrbVar = (wrb) obj2;
                return wrbVar.r[((Integer) obj).intValue() % wrbVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((yjc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!tjc.K(yjcVar.V(view2).f));
            default:
                return new iwc((tu) obj2, (Integer) obj, (byte) 28);
        }
    }
}
