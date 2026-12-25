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
        u02 u02Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                z6c z6cVar = (z6c) obj2;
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
                if (a1Var.f2 == yuc.h(a1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                d76 I = d76.I(a1Var.c, z6cVar, a1Var.B2);
                I.l(2131231518, uo6.M0(2131745139, null), new a(a1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745070;
                } else {
                    i = 2131745421;
                }
                I.b(2131232092, uo6.M0(i, null), new z47(a1Var, context, z6cVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                qh7 qh7Var = (qh7) obj2;
                lh7 lh7Var = (lh7) obj;
                float f = ChatActivityEnterView.s9;
                z6c z6cVar2 = chatActivityEnterView.N4;
                if (qh7Var.R3() || (u02Var = chatActivityEnterView.I0) == null || TextUtils.isEmpty(u02Var.getTextToUse())) {
                    return false;
                }
                if (lh7Var != null && (!lh7Var.c || lh7Var.i)) {
                    return false;
                }
                int i2 = qh7Var.D;
                if (i2 != 1 && i2 != 3 && i2 != 8) {
                    return false;
                }
                qj7 qj7Var = new qj7(chatActivityEnterView.getContext(), z6cVar2);
                qj7Var.k0 = true;
                ArrayList arrayList = new ArrayList();
                if (lh7Var != null) {
                    ArrayList arrayList2 = lh7Var.d;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        qh7 qh7Var2 = (qh7) arrayList2.get(i3);
                        if (i3 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.D0(qh7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.D0(qh7Var, true));
                }
                qj7Var.r(arrayList);
                d76 I2 = d76.I(chatActivityEnterView.e2, z6cVar2, chatActivityEnterView.x2);
                ri7 ri7Var = new ri7(chatActivityEnterView.getContext(), 2131624159, uo6.M0(2131752503, null), 2131624158, uo6.M0(2131752502, null), chatActivityEnterView.N4);
                ri7Var.a(!chatActivityEnterView.F8, false);
                ri7Var.setOnClickListener(new xh(chatActivityEnterView, arrayList, ri7Var, qj7Var, (byte) 8));
                I2.q(ri7Var);
                I2.b0();
                qj7Var.q(I2);
                qj7Var.s(chatActivityEnterView.x2, false, new xh(chatActivityEnterView, lh7Var, qh7Var, qj7Var, (byte) 9));
                qj7Var.show();
                return true;
        }
    }
}
