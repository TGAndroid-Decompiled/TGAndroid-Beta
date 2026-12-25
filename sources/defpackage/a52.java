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
public final class a52 implements dxc {
    public final byte a;
    public final Object b;

    public a52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        un9 un9Var;
        if1 if1Var;
        ptc ptcVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) obj;
                ((i52) obj2).g0 = qh7Var;
                return Boolean.valueOf(MediaController.x().m0(jz6.s(qh7Var), qh7Var, 0L, true, null, 0L));
            case 1:
                hx8 hx8Var = (hx8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = d7c.Ac;
                if (d7c.I.o()) {
                    i = 3;
                }
                jzb c = fw3.c(i * 0.12f, i2);
                c.s = true;
                c.l = d7c.bf;
                imageReceiver.Z(tz5.p(bkd.b(hx8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(cn.p)))), null, null, null, new xn2(c), null, 0);
                view3.addOnAttachStateChangeListener(new gx8(imageReceiver, (byte) 0));
                imageReceiver.p0(cn.M(14.0f));
                return new ae1(imageReceiver, view3.getContext().getResources().getDrawable(2131231656).mutate(), false, (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((ed5) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!jtc.K(un9Var.W(view).f));
            case 3:
                Paint[] paintArr = ((sr5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                wb6 wb6Var = (wb6) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    y42 y42Var = new y42(wb6Var.getContext(), new lb6(wb6Var), false, false, false, wb6Var.v1);
                    y42Var.Y0(uo6.M0(2131754421, null));
                    y42Var.g3 = new at4(wb6Var, y42Var, false, (byte) 7);
                    y42Var.setOnDismissListener(new h5((byte) 5));
                    y42Var.X0(1, false);
                    y42Var.v0();
                    MediaController.Q1 = true;
                    y42Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    y42Var.show();
                } else if (num.intValue() == 6 && (if1Var = wb6Var.E1) != null) {
                    if1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                ku6 ku6Var = (ku6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    cn.g3(new gu6(ku6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                l88 l88Var = (l88) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                l88Var.run();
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
                if (i3 == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                qh7 qh7Var2 = (qh7) obj;
                ((cja) obj2).j2 = qh7Var2;
                return Boolean.valueOf(MediaController.x().m0(jz6.s(qh7Var2), qh7Var2, 0L, true, null, 0L));
            case 10:
                jhb jhbVar = (jhb) obj2;
                return jhbVar.r[((Integer) obj).intValue() % jhbVar.r.length];
            case 11:
                v0c v0cVar = (v0c) obj2;
                return v0cVar.r[((Integer) obj).intValue() % v0cVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((ptc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!jtc.K(ptcVar.W(view2).f));
            default:
                return new l9d((vv) obj2, (Integer) obj, (byte) 28);
        }
    }
}
