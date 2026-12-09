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
        ez1 ez1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                iwb iwbVar = (iwb) obj2;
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
                if (b1Var.c2 == njc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                wz5 I = wz5.I(b1Var.c, iwbVar, b1Var.y2);
                I.l(2131231515, kh6.M0(2131745247, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745178;
                } else {
                    i = 2131745523;
                }
                I.b(2131232087, kh6.M0(i, null), new wx6(b1Var, context, iwbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                pa7 pa7Var = (pa7) obj2;
                ka7 ka7Var = (ka7) obj;
                int i2 = ChatActivityEnterView.W7;
                iwb iwbVar2 = chatActivityEnterView.K4;
                if (pa7Var.G3() || (ez1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(ez1Var.getTextToUse())) {
                    return false;
                }
                if (ka7Var != null && (!ka7Var.c || ka7Var.i)) {
                    return false;
                }
                int i3 = pa7Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                pc7 pc7Var = new pc7(chatActivityEnterView.getContext(), iwbVar2);
                pc7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (ka7Var != null) {
                    ArrayList arrayList2 = ka7Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        pa7 pa7Var2 = (pa7) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(pa7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(pa7Var, true));
                }
                pc7Var.r(arrayList);
                wz5 I2 = wz5.I(chatActivityEnterView.b2, iwbVar2, chatActivityEnterView.u2);
                qb7 qb7Var = new qb7(chatActivityEnterView.getContext(), 2131624142, kh6.M0(2131752534, null), 2131624141, kh6.M0(2131752533, null), chatActivityEnterView.K4);
                qb7Var.a(!chatActivityEnterView.m7, false);
                qb7Var.setOnClickListener(new wg(chatActivityEnterView, arrayList, qb7Var, pc7Var, (byte) 8));
                I2.q(qb7Var);
                I2.b0();
                pc7Var.q(I2);
                pc7Var.s(chatActivityEnterView.u2, false, new wg(chatActivityEnterView, ka7Var, pa7Var, pc7Var, (byte) 9));
                pc7Var.show();
                return true;
        }
    }
}
