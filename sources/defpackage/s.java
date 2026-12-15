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
                ayb aybVar = (ayb) obj2;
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
                if (b1Var.c2 == glc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                t06 I = t06.I(b1Var.c, aybVar, b1Var.y2);
                I.l(2131231515, ii6.M0(2131745217, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745148;
                } else {
                    i = 2131745499;
                }
                I.b(2131232087, ii6.M0(i, null), new jy6(b1Var, context, aybVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                bb7 bb7Var = (bb7) obj2;
                wa7 wa7Var = (wa7) obj;
                int i2 = ChatActivityEnterView.U7;
                ayb aybVar2 = chatActivityEnterView.K4;
                if (bb7Var.H3() || (az1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(az1Var.getTextToUse())) {
                    return false;
                }
                if (wa7Var != null && (!wa7Var.c || wa7Var.i)) {
                    return false;
                }
                int i3 = bb7Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                cd7 cd7Var = new cd7(chatActivityEnterView.getContext(), aybVar2);
                cd7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (wa7Var != null) {
                    ArrayList arrayList2 = wa7Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        bb7 bb7Var2 = (bb7) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(bb7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(bb7Var, true));
                }
                cd7Var.r(arrayList);
                t06 I2 = t06.I(chatActivityEnterView.b2, aybVar2, chatActivityEnterView.u2);
                cc7 cc7Var = new cc7(chatActivityEnterView.getContext(), 2131624142, ii6.M0(2131752535, null), 2131624141, ii6.M0(2131752534, null), chatActivityEnterView.K4);
                cc7Var.a(!chatActivityEnterView.k7, false);
                cc7Var.setOnClickListener(new wg(chatActivityEnterView, arrayList, cc7Var, cd7Var, (byte) 8));
                I2.q(cc7Var);
                I2.b0();
                cd7Var.q(I2);
                cd7Var.s(chatActivityEnterView.u2, false, new wg(chatActivityEnterView, wa7Var, bb7Var, cd7Var, (byte) 9));
                cd7Var.show();
                return true;
        }
    }
}
