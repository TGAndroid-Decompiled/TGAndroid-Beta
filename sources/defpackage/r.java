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
        uy1 uy1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                wie wieVar = (wie) obj2;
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
                if (a1Var.f2 == b6f.h(a1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                g16 I = g16.I(a1Var.c, wieVar, a1Var.B2);
                I.l(2131231518, ki6.M0(2131745139, null), new a(a1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745070;
                } else {
                    i = 2131745421;
                }
                I.b(2131232092, ki6.M0(i, null), new jy6(a1Var, context, wieVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                xa7 xa7Var = (xa7) obj2;
                ra7 ra7Var = (ra7) obj;
                float f = ChatActivityEnterView.s9;
                wie wieVar2 = chatActivityEnterView.N4;
                if (xa7Var.S3() || (uy1Var = chatActivityEnterView.I0) == null || TextUtils.isEmpty(uy1Var.getTextToUse())) {
                    return false;
                }
                if (ra7Var != null && (!ra7Var.c || ra7Var.i)) {
                    return false;
                }
                int i2 = xa7Var.D;
                if (i2 != 1 && i2 != 3 && i2 != 8) {
                    return false;
                }
                vc7 vc7Var = new vc7(chatActivityEnterView.getContext(), wieVar2);
                vc7Var.k0 = true;
                ArrayList arrayList = new ArrayList();
                if (ra7Var != null) {
                    ArrayList arrayList2 = ra7Var.d;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        xa7 xa7Var2 = (xa7) arrayList2.get(i3);
                        if (i3 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.D0(xa7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.D0(xa7Var, true));
                }
                vc7Var.r(arrayList);
                g16 I2 = g16.I(chatActivityEnterView.e2, wieVar2, chatActivityEnterView.x2);
                vb7 vb7Var = new vb7(chatActivityEnterView.getContext(), 2131624159, ki6.M0(2131752503, null), 2131624158, ki6.M0(2131752502, null), chatActivityEnterView.N4);
                vb7Var.a(!chatActivityEnterView.F8, false);
                vb7Var.setOnClickListener(new th(chatActivityEnterView, arrayList, vb7Var, vc7Var, (byte) 8));
                I2.q(vb7Var);
                I2.b0();
                vc7Var.q(I2);
                vc7Var.s(chatActivityEnterView.x2, false, new th(chatActivityEnterView, ra7Var, xa7Var, vc7Var, (byte) 9));
                vc7Var.show();
                return true;
        }
    }
}
