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
public final class d32 implements ymc {
    public final byte a;
    public final Object b;

    public d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        dg9 dg9Var;
        td1 td1Var;
        wjc wjcVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ab7 ab7Var = (ab7) obj;
                ((l32) obj2).d0 = ab7Var;
                return Boolean.valueOf(MediaController.y().m0(io4.t(ab7Var), ab7Var, 0L, true, null, 0L));
            case 1:
                aq8 aq8Var = (aq8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = cyb.Ac;
                if (cyb.I.o()) {
                    i = 3;
                }
                hqb c = ks3.c(i * 0.12f, i2);
                c.t = true;
                c.m = cyb.bf;
                imageReceiver.a0(st5.p(k8d.b(aq8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new tl2(c), null, 0);
                view3.addOnAttachStateChangeListener(new zp8(imageReceiver, (byte) 0));
                imageReceiver.q0(bm.M(14.0f));
                return new mc1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((h75) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!rjc.K(dg9Var.V(view).f));
            case 3:
                Paint[] paintArr = ((ul5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                j56 j56Var = (j56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(j56Var.getContext(), new y46(j56Var), false, false, false, j56Var.r1);
                    b32Var.Y0(hi6.M0(2131754421, null));
                    b32Var.d3 = new qq4(j56Var, b32Var, false, (byte) 5);
                    b32Var.setOnDismissListener(new h5((byte) 5));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.N1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.E0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (td1Var = j56Var.A1) != null) {
                    td1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                un6 un6Var = (un6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.f3(new pn6(un6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                f18 f18Var = (f18) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                f18Var.run();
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
                ab7 ab7Var2 = (ab7) obj;
                ((qaa) obj2).g2 = ab7Var2;
                return Boolean.valueOf(MediaController.y().m0(io4.t(ab7Var2), ab7Var2, 0L, true, null, 0L));
            case 10:
                o8b o8bVar = (o8b) obj2;
                return o8bVar.r[((Integer) obj).intValue() % o8bVar.r.length];
            case 11:
                srb srbVar = (srb) obj2;
                return srbVar.r[((Integer) obj).intValue() % srbVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((wjc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!rjc.K(wjcVar.V(view2).f));
            default:
                return new xxc((tu) obj2, (Integer) obj, (byte) 27);
        }
    }
}
