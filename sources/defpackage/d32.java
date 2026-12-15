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
public final class d32 implements rmc {
    public final byte a;
    public final Object b;

    public d32(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        ag9 ag9Var;
        td1 td1Var;
        pjc pjcVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xa7 xa7Var = (xa7) obj;
                ((l32) obj2).d0 = xa7Var;
                return Boolean.valueOf(MediaController.y().m0(go4.t(xa7Var), xa7Var, 0L, true, null, 0L));
            case 1:
                xp8 xp8Var = (xp8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = vxb.Ac;
                if (vxb.I.o()) {
                    i = 3;
                }
                aqb c = is3.c(i * 0.12f, i2);
                c.t = true;
                c.m = vxb.bf;
                imageReceiver.a0(qt5.p(b8d.b(xp8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new tl2(c), null, 0);
                view3.addOnAttachStateChangeListener(new wp8(imageReceiver, (byte) 0));
                imageReceiver.q0(bm.M(14.0f));
                return new mc1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((f75) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!kjc.K(ag9Var.V(view).f));
            case 3:
                Paint[] paintArr = ((sl5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                h56 h56Var = (h56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    b32 b32Var = new b32(h56Var.getContext(), new w46(h56Var), false, false, false, h56Var.r1);
                    b32Var.Y0(fi6.M0(2131754421, null));
                    b32Var.d3 = new oq4(h56Var, b32Var, false, (byte) 5);
                    b32Var.setOnDismissListener(new h5((byte) 5));
                    b32Var.X0(1, false);
                    b32Var.v0();
                    MediaController.M1 = true;
                    b32Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.E0();
                    b32Var.show();
                } else if (num.intValue() == 6 && (td1Var = h56Var.A1) != null) {
                    td1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                sn6 sn6Var = (sn6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.f3(new nn6(sn6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                c18 c18Var = (c18) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                c18Var.run();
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
                xa7 xa7Var2 = (xa7) obj;
                ((naa) obj2).g2 = xa7Var2;
                return Boolean.valueOf(MediaController.y().m0(go4.t(xa7Var2), xa7Var2, 0L, true, null, 0L));
            case 10:
                l8b l8bVar = (l8b) obj2;
                return l8bVar.r[((Integer) obj).intValue() % l8bVar.r.length];
            case 11:
                lrb lrbVar = (lrb) obj2;
                return lrbVar.r[((Integer) obj).intValue() % lrbVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((pjc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!kjc.K(pjcVar.V(view2).f));
            default:
                return new qxc((tu) obj2, (Integer) obj, (byte) 27);
        }
    }
}
