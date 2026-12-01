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
                ysb ysbVar = (ysb) obj2;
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
                if (b1Var.c2 == bgc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                ix5 I = ix5.I(b1Var.c, ysbVar, b1Var.y2);
                I.l(2131231515, ve6.M0(2131745303, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745234;
                } else {
                    i = 2131745579;
                }
                I.b(2131232085, ve6.M0(i, null), new hv6(b1Var, context, ysbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                a87 a87Var = (a87) obj2;
                v77 v77Var = (v77) obj;
                int i2 = ChatActivityEnterView.X7;
                ysb ysbVar2 = chatActivityEnterView.K4;
                if (a87Var.F3() || (iy1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(iy1Var.getTextToUse())) {
                    return false;
                }
                if (v77Var != null && (!v77Var.c || v77Var.i)) {
                    return false;
                }
                int i3 = a87Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                aa7 aa7Var = new aa7(chatActivityEnterView.getContext(), ysbVar2);
                aa7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (v77Var != null) {
                    ArrayList arrayList2 = v77Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        a87 a87Var2 = (a87) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.B0(a87Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.B0(a87Var, true));
                }
                aa7Var.r(arrayList);
                ix5 I2 = ix5.I(chatActivityEnterView.b2, ysbVar2, chatActivityEnterView.u2);
                b97 b97Var = new b97(chatActivityEnterView.getContext(), 2131624141, ve6.M0(2131752533, null), 2131624140, ve6.M0(2131752532, null), chatActivityEnterView.K4);
                b97Var.a(!chatActivityEnterView.n7, false);
                b97Var.setOnClickListener(new bg(chatActivityEnterView, arrayList, b97Var, aa7Var, (byte) 8));
                I2.q(b97Var);
                I2.b0();
                aa7Var.q(I2);
                aa7Var.s(chatActivityEnterView.u2, false, new bg(chatActivityEnterView, v77Var, a87Var, aa7Var, (byte) 9));
                aa7Var.show();
                return true;
        }
    }
}
