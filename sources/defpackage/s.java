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
                rxb rxbVar = (rxb) obj2;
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
                if (b1Var.c2 == wkc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                q06 I = q06.I(b1Var.c, rxbVar, b1Var.y2);
                I.l(2131231515, fi6.M0(2131745217, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745148;
                } else {
                    i = 2131745499;
                }
                I.b(2131232087, fi6.M0(i, null), new fy6(b1Var, context, rxbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                xa7 xa7Var = (xa7) obj2;
                sa7 sa7Var = (sa7) obj;
                int i2 = ChatActivityEnterView.U7;
                rxb rxbVar2 = chatActivityEnterView.K4;
                if (xa7Var.H3() || (az1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(az1Var.getTextToUse())) {
                    return false;
                }
                if (sa7Var != null && (!sa7Var.c || sa7Var.i)) {
                    return false;
                }
                int i3 = xa7Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                yc7 yc7Var = new yc7(chatActivityEnterView.getContext(), rxbVar2);
                yc7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (sa7Var != null) {
                    ArrayList arrayList2 = sa7Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        xa7 xa7Var2 = (xa7) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(xa7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(xa7Var, true));
                }
                yc7Var.r(arrayList);
                q06 I2 = q06.I(chatActivityEnterView.b2, rxbVar2, chatActivityEnterView.u2);
                xb7 xb7Var = new xb7(chatActivityEnterView.getContext(), 2131624142, fi6.M0(2131752535, null), 2131624141, fi6.M0(2131752534, null), chatActivityEnterView.K4);
                xb7Var.a(!chatActivityEnterView.k7, false);
                xb7Var.setOnClickListener(new wg(chatActivityEnterView, arrayList, xb7Var, yc7Var, (byte) 8));
                I2.q(xb7Var);
                I2.b0();
                yc7Var.q(I2);
                yc7Var.s(chatActivityEnterView.u2, false, new wg(chatActivityEnterView, sa7Var, xa7Var, yc7Var, (byte) 9));
                yc7Var.show();
                return true;
        }
    }
}
