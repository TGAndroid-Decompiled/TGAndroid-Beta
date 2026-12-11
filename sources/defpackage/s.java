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
        az1 az1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                ewb ewbVar = (ewb) obj2;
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
                if (b1Var.c2 == djc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                uz5 I = uz5.I(b1Var.c, ewbVar, b1Var.y2);
                I.l(2131231515, jh6.M0(2131745233, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745164;
                } else {
                    i = 2131745515;
                }
                I.b(2131232087, jh6.M0(i, null), new kx6(b1Var, context, ewbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ca7 ca7Var = (ca7) obj2;
                x97 x97Var = (x97) obj;
                int i2 = ChatActivityEnterView.W7;
                ewb ewbVar2 = chatActivityEnterView.K4;
                if (ca7Var.G3() || (az1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(az1Var.getTextToUse())) {
                    return false;
                }
                if (x97Var != null && (!x97Var.c || x97Var.i)) {
                    return false;
                }
                int i3 = ca7Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                dc7 dc7Var = new dc7(chatActivityEnterView.getContext(), ewbVar2);
                dc7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (x97Var != null) {
                    ArrayList arrayList2 = x97Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        ca7 ca7Var2 = (ca7) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(ca7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(ca7Var, true));
                }
                dc7Var.r(arrayList);
                uz5 I2 = uz5.I(chatActivityEnterView.b2, ewbVar2, chatActivityEnterView.u2);
                db7 db7Var = new db7(chatActivityEnterView.getContext(), 2131624142, jh6.M0(2131752535, null), 2131624141, jh6.M0(2131752534, null), chatActivityEnterView.K4);
                db7Var.a(!chatActivityEnterView.m7, false);
                db7Var.setOnClickListener(new vg(chatActivityEnterView, arrayList, db7Var, dc7Var, (byte) 8));
                I2.q(db7Var);
                I2.b0();
                dc7Var.q(I2);
                dc7Var.s(chatActivityEnterView.u2, false, new vg(chatActivityEnterView, x97Var, ca7Var, dc7Var, (byte) 9));
                dc7Var.show();
                return true;
        }
    }
}
