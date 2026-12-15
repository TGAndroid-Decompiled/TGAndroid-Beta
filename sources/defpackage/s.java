package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class s implements View.OnLongClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public s(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        int i;
        az1 az1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                yxb yxbVar = (yxb) obj2;
                Context context = (Context) obj;
                if (b1Var.d2) {
                    return false;
                }
                if (b1Var.f2 != null) {
                    if (b1Var.a1() == null) {
                        return false;
                    }
                } else if (b1Var.e2 == null || b1Var.b1() == null) {
                    return false;
                }
                if (b1Var.c2 == dlc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                s06 I = s06.I(b1Var.c, yxbVar, b1Var.y2);
                I.l(2131231515, hi6.M0(2131745217, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745148;
                } else {
                    i = 2131745499;
                }
                I.b(2131232087, hi6.M0(i, null), new iy6(b1Var, context, yxbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ab7 ab7Var = (ab7) obj2;
                va7 va7Var = (va7) obj;
                int i2 = ChatActivityEnterView.U7;
                yxb yxbVar2 = chatActivityEnterView.K4;
                if (ab7Var.H3() || (az1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(az1Var.getTextToUse())) {
                    return false;
                }
                if (va7Var != null && (!va7Var.c || va7Var.i)) {
                    return false;
                }
                int i3 = ab7Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                bd7 bd7Var = new bd7(chatActivityEnterView.getContext(), yxbVar2);
                bd7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (va7Var != null) {
                    ArrayList arrayList2 = va7Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        ab7 ab7Var2 = (ab7) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(ab7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(ab7Var, true));
                }
                bd7Var.r(arrayList);
                s06 I2 = s06.I(chatActivityEnterView.b2, yxbVar2, chatActivityEnterView.u2);
                bc7 bc7Var = new bc7(chatActivityEnterView.getContext(), 2131624142, hi6.M0(2131752535, null), 2131624141, hi6.M0(2131752534, null), chatActivityEnterView.K4);
                bc7Var.a(!chatActivityEnterView.k7, false);
                bc7Var.setOnClickListener(new wg(chatActivityEnterView, arrayList, bc7Var, bd7Var, (byte) 8));
                I2.q(bc7Var);
                I2.b0();
                bd7Var.q(I2);
                bd7Var.s(chatActivityEnterView.u2, false, new wg(chatActivityEnterView, va7Var, ab7Var, bd7Var, (byte) 9));
                bd7Var.show();
                return true;
        }
    }
}
