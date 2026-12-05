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
        vy1 vy1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                hvb hvbVar = (hvb) obj2;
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
                if (b1Var.c2 == nic.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                ny5 I = ny5.I(b1Var.c, hvbVar, b1Var.y2);
                I.l(2131231515, ag6.M0(2131745255, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745186;
                } else {
                    i = 2131745531;
                }
                I.b(2131232085, ag6.M0(i, null), new lw6(b1Var, context, hvbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                e97 e97Var = (e97) obj2;
                z87 z87Var = (z87) obj;
                int i2 = ChatActivityEnterView.Y7;
                hvb hvbVar2 = chatActivityEnterView.K4;
                if (e97Var.G3() || (vy1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(vy1Var.getTextToUse())) {
                    return false;
                }
                if (z87Var != null && (!z87Var.c || z87Var.i)) {
                    return false;
                }
                int i3 = e97Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                eb7 eb7Var = new eb7(chatActivityEnterView.getContext(), hvbVar2);
                eb7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (z87Var != null) {
                    ArrayList arrayList2 = z87Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        e97 e97Var2 = (e97) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(e97Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(e97Var, true));
                }
                eb7Var.r(arrayList);
                ny5 I2 = ny5.I(chatActivityEnterView.b2, hvbVar2, chatActivityEnterView.u2);
                fa7 fa7Var = new fa7(chatActivityEnterView.getContext(), 2131624141, ag6.M0(2131752533, null), 2131624140, ag6.M0(2131752532, null), chatActivityEnterView.K4);
                fa7Var.a(!chatActivityEnterView.o7, false);
                fa7Var.setOnClickListener(new kg(chatActivityEnterView, arrayList, fa7Var, eb7Var, (byte) 8));
                I2.q(fa7Var);
                I2.b0();
                eb7Var.q(I2);
                eb7Var.s(chatActivityEnterView.u2, false, new kg(chatActivityEnterView, z87Var, e97Var, eb7Var, (byte) 9));
                eb7Var.show();
                return true;
        }
    }
}
