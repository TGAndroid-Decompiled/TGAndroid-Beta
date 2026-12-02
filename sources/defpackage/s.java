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
                cy5 I = cy5.I(b1Var.c, stbVar, b1Var.y2);
                I.l(2131231515, pf6.M0(2131745298, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745229;
                } else {
                    i = 2131745574;
                }
                I.b(2131232085, pf6.M0(i, null), new aw6(b1Var, context, stbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                t87 t87Var = (t87) obj2;
                o87 o87Var = (o87) obj;
                int i2 = ChatActivityEnterView.Y7;
                stb stbVar2 = chatActivityEnterView.K4;
                if (t87Var.F3() || (vy1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(vy1Var.getTextToUse())) {
                    return false;
                }
                if (o87Var != null && (!o87Var.c || o87Var.i)) {
                    return false;
                }
                int i3 = t87Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                ta7 ta7Var = new ta7(chatActivityEnterView.getContext(), stbVar2);
                ta7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (o87Var != null) {
                    ArrayList arrayList2 = o87Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        t87 t87Var2 = (t87) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.B0(t87Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.B0(t87Var, true));
                }
                ta7Var.r(arrayList);
                cy5 I2 = cy5.I(chatActivityEnterView.b2, stbVar2, chatActivityEnterView.u2);
                u97 u97Var = new u97(chatActivityEnterView.getContext(), 2131624141, pf6.M0(2131752533, null), 2131624140, pf6.M0(2131752532, null), chatActivityEnterView.K4);
                u97Var.a(!chatActivityEnterView.o7, false);
                u97Var.setOnClickListener(new jg(chatActivityEnterView, arrayList, u97Var, ta7Var, (byte) 8));
                I2.q(u97Var);
                I2.b0();
                ta7Var.q(I2);
                ta7Var.s(chatActivityEnterView.u2, false, new jg(chatActivityEnterView, o87Var, t87Var, ta7Var, (byte) 9));
                ta7Var.show();
                return true;
        }
    }
}
