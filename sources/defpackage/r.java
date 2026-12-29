package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class r implements View.OnLongClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        int i;
        vy1 vy1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                ule uleVar = (ule) obj2;
                Context context = (Context) obj;
                if (a1Var.g2) {
                    return false;
                }
                if (a1Var.i2 != null) {
                    if (a1Var.b1() == null) {
                        return false;
                    }
                } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    return false;
                }
                if (a1Var.f2 == t9f.h(a1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                h16 I = h16.I(a1Var.c, uleVar, a1Var.B2);
                I.l(2131231518, fj6.M0(2131745106, null), new a(a1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745037;
                } else {
                    i = 2131745388;
                }
                I.b(2131232092, fj6.M0(i, null), new qz6(a1Var, context, uleVar, (byte) 7), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                dc7 dc7Var = (dc7) obj2;
                xb7 xb7Var = (xb7) obj;
                float f = ChatActivityEnterView.s9;
                ule uleVar2 = chatActivityEnterView.N4;
                if (dc7Var.T3() || (vy1Var = chatActivityEnterView.I0) == null || TextUtils.isEmpty(vy1Var.getTextToUse())) {
                    return false;
                }
                if (xb7Var != null && (!xb7Var.c || xb7Var.i)) {
                    return false;
                }
                int i2 = dc7Var.D;
                if (i2 != 1 && i2 != 3 && i2 != 8) {
                    return false;
                }
                be7 be7Var = new be7(chatActivityEnterView.getContext(), uleVar2);
                be7Var.k0 = true;
                ArrayList arrayList = new ArrayList();
                if (xb7Var != null) {
                    ArrayList arrayList2 = xb7Var.d;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        dc7 dc7Var2 = (dc7) arrayList2.get(i3);
                        if (i3 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.D0(dc7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.D0(dc7Var, true));
                }
                be7Var.r(arrayList);
                h16 I2 = h16.I(chatActivityEnterView.e2, uleVar2, chatActivityEnterView.x2);
                bd7 bd7Var = new bd7(chatActivityEnterView.getContext(), 2131624159, fj6.M0(2131752503, null), 2131624158, fj6.M0(2131752502, null), chatActivityEnterView.N4);
                bd7Var.a(!chatActivityEnterView.F8, false);
                bd7Var.setOnClickListener(new th(chatActivityEnterView, arrayList, bd7Var, be7Var, (byte) 8));
                I2.q(bd7Var);
                I2.b0();
                be7Var.q(I2);
                be7Var.s(chatActivityEnterView.x2, false, new th(chatActivityEnterView, xb7Var, dc7Var, be7Var, (byte) 9));
                be7Var.show();
                return true;
        }
    }
}
