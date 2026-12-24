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
        ty1 ty1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                k0c k0cVar = (k0c) obj2;
                Context context = (Context) obj;
                if (b1Var.d2) {
                    return false;
                }
                if (b1Var.f2 != null) {
                    if (b1Var.b1() == null) {
                        return false;
                    }
                } else if (b1Var.e2 == null || b1Var.c1() == null) {
                    return false;
                }
                if (b1Var.c2 == znc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                g16 I = g16.I(b1Var.c, k0cVar, b1Var.y2);
                I.l(2131231517, wi6.M0(2131745167, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745098;
                } else {
                    i = 2131745449;
                }
                I.b(2131232091, wi6.M0(i, null), new lz6(b1Var, context, k0cVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                fc7 fc7Var = (fc7) obj2;
                ac7 ac7Var = (ac7) obj;
                int i2 = ChatActivityEnterView.V7;
                k0c k0cVar2 = chatActivityEnterView.K4;
                if (fc7Var.P3() || (ty1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(ty1Var.getTextToUse())) {
                    return false;
                }
                if (ac7Var != null && (!ac7Var.c || ac7Var.i)) {
                    return false;
                }
                int i3 = fc7Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                fe7 fe7Var = new fe7(chatActivityEnterView.getContext(), k0cVar2);
                fe7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (ac7Var != null) {
                    ArrayList arrayList2 = ac7Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        fc7 fc7Var2 = (fc7) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.B0(fc7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.B0(fc7Var, true));
                }
                fe7Var.r(arrayList);
                g16 I2 = g16.I(chatActivityEnterView.b2, k0cVar2, chatActivityEnterView.u2);
                gd7 gd7Var = new gd7(chatActivityEnterView.getContext(), 2131624143, wi6.M0(2131752535, null), 2131624142, wi6.M0(2131752534, null), chatActivityEnterView.K4);
                gd7Var.a(!chatActivityEnterView.k7, false);
                gd7Var.setOnClickListener(new wg(chatActivityEnterView, arrayList, gd7Var, fe7Var, (byte) 8));
                I2.q(gd7Var);
                I2.b0();
                fe7Var.q(I2);
                fe7Var.s(chatActivityEnterView.u2, false, new wg(chatActivityEnterView, ac7Var, fc7Var, fe7Var, (byte) 9));
                fe7Var.show();
                return true;
        }
    }
}
