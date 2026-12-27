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
        p02 p02Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                krd krdVar = (krd) obj2;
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
                if (a1Var.f2 == mfe.h(a1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                y66 I = y66.I(a1Var.c, krdVar, a1Var.B2);
                I.l(2131231518, qo6.M0(2131745139, null), new a(a1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745070;
                } else {
                    i = 2131745421;
                }
                I.b(2131232092, qo6.M0(i, null), new h57(a1Var, context, krdVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                vh7 vh7Var = (vh7) obj2;
                qh7 qh7Var = (qh7) obj;
                float f = ChatActivityEnterView.s9;
                krd krdVar2 = chatActivityEnterView.N4;
                if (vh7Var.R3() || (p02Var = chatActivityEnterView.I0) == null || TextUtils.isEmpty(p02Var.getTextToUse())) {
                    return false;
                }
                if (qh7Var != null && (!qh7Var.c || qh7Var.i)) {
                    return false;
                }
                int i2 = vh7Var.D;
                if (i2 != 1 && i2 != 3 && i2 != 8) {
                    return false;
                }
                vj7 vj7Var = new vj7(chatActivityEnterView.getContext(), krdVar2);
                vj7Var.k0 = true;
                ArrayList arrayList = new ArrayList();
                if (qh7Var != null) {
                    ArrayList arrayList2 = qh7Var.d;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        vh7 vh7Var2 = (vh7) arrayList2.get(i3);
                        if (i3 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.D0(vh7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.D0(vh7Var, true));
                }
                vj7Var.r(arrayList);
                y66 I2 = y66.I(chatActivityEnterView.e2, krdVar2, chatActivityEnterView.x2);
                wi7 wi7Var = new wi7(chatActivityEnterView.getContext(), 2131624159, qo6.M0(2131752503, null), 2131624158, qo6.M0(2131752502, null), chatActivityEnterView.N4);
                wi7Var.a(!chatActivityEnterView.F8, false);
                wi7Var.setOnClickListener(new wh(chatActivityEnterView, arrayList, wi7Var, vj7Var, (byte) 8));
                I2.q(wi7Var);
                I2.b0();
                vj7Var.q(I2);
                vj7Var.s(chatActivityEnterView.x2, false, new wh(chatActivityEnterView, qh7Var, vh7Var, vj7Var, (byte) 9));
                vj7Var.show();
                return true;
        }
    }
}
