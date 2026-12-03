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
        wy1 wy1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                stb stbVar = (stb) obj2;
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
                if (b1Var.c2 == ygc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                dy5 I = dy5.I(b1Var.c, stbVar, b1Var.y2);
                I.l(2131231515, qf6.M0(2131745295, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745226;
                } else {
                    i = 2131745571;
                }
                I.b(2131232085, qf6.M0(i, null), new bw6(b1Var, context, stbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                u87 u87Var = (u87) obj2;
                p87 p87Var = (p87) obj;
                int i2 = ChatActivityEnterView.Y7;
                stb stbVar2 = chatActivityEnterView.K4;
                if (u87Var.G3() || (wy1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(wy1Var.getTextToUse())) {
                    return false;
                }
                if (p87Var != null && (!p87Var.c || p87Var.i)) {
                    return false;
                }
                int i3 = u87Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                ua7 ua7Var = new ua7(chatActivityEnterView.getContext(), stbVar2);
                ua7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (p87Var != null) {
                    ArrayList arrayList2 = p87Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        u87 u87Var2 = (u87) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(u87Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(u87Var, true));
                }
                ua7Var.r(arrayList);
                dy5 I2 = dy5.I(chatActivityEnterView.b2, stbVar2, chatActivityEnterView.u2);
                v97 v97Var = new v97(chatActivityEnterView.getContext(), 2131624141, qf6.M0(2131752533, null), 2131624140, qf6.M0(2131752532, null), chatActivityEnterView.K4);
                v97Var.a(!chatActivityEnterView.o7, false);
                v97Var.setOnClickListener(new kg(chatActivityEnterView, arrayList, v97Var, ua7Var, (byte) 8));
                I2.q(v97Var);
                I2.b0();
                ua7Var.q(I2);
                ua7Var.s(chatActivityEnterView.u2, false, new kg(chatActivityEnterView, p87Var, u87Var, ua7Var, (byte) 9));
                ua7Var.show();
                return true;
        }
    }
}
