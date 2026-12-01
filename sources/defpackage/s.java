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
        iy1 iy1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                vsb vsbVar = (vsb) obj2;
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
                if (b1Var.c2 == yfc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                hx5 I = hx5.I(b1Var.c, vsbVar, b1Var.y2);
                I.l(2131231515, ue6.M0(2131745303, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745234;
                } else {
                    i = 2131745579;
                }
                I.b(2131232085, ue6.M0(i, null), new gv6(b1Var, context, vsbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                z77 z77Var = (z77) obj2;
                u77 u77Var = (u77) obj;
                int i2 = ChatActivityEnterView.X7;
                vsb vsbVar2 = chatActivityEnterView.K4;
                if (z77Var.F3() || (iy1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(iy1Var.getTextToUse())) {
                    return false;
                }
                if (u77Var != null && (!u77Var.c || u77Var.i)) {
                    return false;
                }
                int i3 = z77Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                z97 z97Var = new z97(chatActivityEnterView.getContext(), vsbVar2);
                z97Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (u77Var != null) {
                    ArrayList arrayList2 = u77Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        z77 z77Var2 = (z77) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.B0(z77Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.B0(z77Var, true));
                }
                z97Var.r(arrayList);
                hx5 I2 = hx5.I(chatActivityEnterView.b2, vsbVar2, chatActivityEnterView.u2);
                a97 a97Var = new a97(chatActivityEnterView.getContext(), 2131624141, ue6.M0(2131752533, null), 2131624140, ue6.M0(2131752532, null), chatActivityEnterView.K4);
                a97Var.a(!chatActivityEnterView.n7, false);
                a97Var.setOnClickListener(new bg(chatActivityEnterView, arrayList, a97Var, z97Var, (byte) 8));
                I2.q(a97Var);
                I2.b0();
                z97Var.q(I2);
                z97Var.s(chatActivityEnterView.u2, false, new bg(chatActivityEnterView, u77Var, z77Var, z97Var, (byte) 9));
                z97Var.show();
                return true;
        }
    }
}
