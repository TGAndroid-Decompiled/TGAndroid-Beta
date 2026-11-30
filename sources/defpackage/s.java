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
                kqb kqbVar = (kqb) obj2;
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
                if (b1Var.g2 == pdc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                gv5 I = gv5.I(b1Var.c, kqbVar, b1Var.C2);
                I.l(2131231515, sc6.M0(2131745303, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745234;
                } else {
                    i = 2131745579;
                }
                I.b(2131232085, sc6.M0(i, null), new ht6(b1Var, context, kqbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                y57 y57Var = (y57) obj2;
                t57 t57Var = (t57) obj;
                int i2 = ChatActivityEnterView.X7;
                kqb kqbVar2 = chatActivityEnterView.K4;
                if (y57Var.F3() || (wx1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(wx1Var.getTextToUse())) {
                    return false;
                }
                if (t57Var != null && (!t57Var.c || t57Var.i)) {
                    return false;
                }
                int i3 = y57Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                x77 x77Var = new x77(chatActivityEnterView.getContext(), kqbVar2);
                x77Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (t57Var != null) {
                    ArrayList arrayList2 = t57Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        y57 y57Var2 = (y57) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.B0(y57Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.B0(y57Var, true));
                }
                x77Var.r(arrayList);
                gv5 I2 = gv5.I(chatActivityEnterView.b2, kqbVar2, chatActivityEnterView.u2);
                y67 y67Var = new y67(chatActivityEnterView.getContext(), 2131624141, sc6.M0(2131752533, null), 2131624140, sc6.M0(2131752532, null), chatActivityEnterView.K4);
                y67Var.a(!chatActivityEnterView.n7, false);
                y67Var.setOnClickListener(new bg(chatActivityEnterView, arrayList, y67Var, x77Var, (byte) 8));
                I2.q(y67Var);
                I2.b0();
                x77Var.q(I2);
                x77Var.s(chatActivityEnterView.u2, false, new bg(chatActivityEnterView, t57Var, y57Var, x77Var, (byte) 9));
                x77Var.show();
                return true;
        }
    }
}
