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
        wx1 wx1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                trb trbVar = (trb) obj2;
                Context context = (Context) obj;
                if (b1Var.h2) {
                    return false;
                }
                if (b1Var.j2 != null) {
                    if (b1Var.g1() == null) {
                        return false;
                    }
                } else if (b1Var.i2 == null || b1Var.h1() == null) {
                    return false;
                }
                if (b1Var.g2 == wec.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                jw5 I = jw5.I(b1Var.c, trbVar, b1Var.C2);
                I.l(2131231515, xd6.M0(2131745303, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745234;
                } else {
                    i = 2131745579;
                }
                I.b(2131232085, xd6.M0(i, null), new ju6(b1Var, context, trbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                a77 a77Var = (a77) obj2;
                v67 v67Var = (v67) obj;
                int i2 = ChatActivityEnterView.X7;
                trb trbVar2 = chatActivityEnterView.K4;
                if (a77Var.F3() || (wx1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(wx1Var.getTextToUse())) {
                    return false;
                }
                if (v67Var != null && (!v67Var.c || v67Var.i)) {
                    return false;
                }
                int i3 = a77Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                z87 z87Var = new z87(chatActivityEnterView.getContext(), trbVar2);
                z87Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (v67Var != null) {
                    ArrayList arrayList2 = v67Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        a77 a77Var2 = (a77) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.B0(a77Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.B0(a77Var, true));
                }
                z87Var.r(arrayList);
                jw5 I2 = jw5.I(chatActivityEnterView.b2, trbVar2, chatActivityEnterView.u2);
                a87 a87Var = new a87(chatActivityEnterView.getContext(), 2131624141, xd6.M0(2131752533, null), 2131624140, xd6.M0(2131752532, null), chatActivityEnterView.K4);
                a87Var.a(!chatActivityEnterView.n7, false);
                a87Var.setOnClickListener(new cg(chatActivityEnterView, arrayList, a87Var, z87Var, (byte) 8));
                I2.q(a87Var);
                I2.b0();
                z87Var.q(I2);
                z87Var.s(chatActivityEnterView.u2, false, new cg(chatActivityEnterView, v67Var, a77Var, z87Var, (byte) 9));
                z87Var.show();
                return true;
        }
    }
}
