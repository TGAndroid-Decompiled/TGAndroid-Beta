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
                nvb nvbVar = (nvb) obj2;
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
                if (b1Var.c2 == uic.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                sy5 I = sy5.I(b1Var.c, nvbVar, b1Var.y2);
                I.l(2131231515, fg6.M0(2131745256, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745187;
                } else {
                    i = 2131745532;
                }
                I.b(2131232085, fg6.M0(i, null), new rw6(b1Var, context, nvbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                k97 k97Var = (k97) obj2;
                f97 f97Var = (f97) obj;
                int i2 = ChatActivityEnterView.W7;
                nvb nvbVar2 = chatActivityEnterView.K4;
                if (k97Var.G3() || (az1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(az1Var.getTextToUse())) {
                    return false;
                }
                if (f97Var != null && (!f97Var.c || f97Var.i)) {
                    return false;
                }
                int i3 = k97Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                kb7 kb7Var = new kb7(chatActivityEnterView.getContext(), nvbVar2);
                kb7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (f97Var != null) {
                    ArrayList arrayList2 = f97Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        k97 k97Var2 = (k97) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(k97Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(k97Var, true));
                }
                kb7Var.r(arrayList);
                sy5 I2 = sy5.I(chatActivityEnterView.b2, nvbVar2, chatActivityEnterView.u2);
                la7 la7Var = new la7(chatActivityEnterView.getContext(), 2131624142, fg6.M0(2131752534, null), 2131624141, fg6.M0(2131752533, null), chatActivityEnterView.K4);
                la7Var.a(!chatActivityEnterView.m7, false);
                la7Var.setOnClickListener(new qg(chatActivityEnterView, arrayList, la7Var, kb7Var, (byte) 8));
                I2.q(la7Var);
                I2.b0();
                kb7Var.q(I2);
                kb7Var.s(chatActivityEnterView.u2, false, new qg(chatActivityEnterView, f97Var, k97Var, kb7Var, (byte) 9));
                kb7Var.show();
                return true;
        }
    }
}
