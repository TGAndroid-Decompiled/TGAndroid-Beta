package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class r implements View.OnLongClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        int i;
        w02 w02Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                h8c h8cVar = (h8c) obj2;
                Context context = (Context) obj;
                if (a1Var.g2) {
                    return false;
                }
                if (a1Var.i2 != null) {
                    if (a1Var.b1() == null) {
                        return false;
                    }
                } else if (a1Var.h2 == null || a1Var.c1() == null) {
                    return false;
                }
                if (a1Var.f2 == hwc.h(a1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                g76 I = g76.I(a1Var.c, h8cVar, a1Var.B2);
                I.l(2131231518, xo6.M0(2131745136, null), new a(a1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745067;
                } else {
                    i = 2131745418;
                }
                I.b(2131232092, xo6.M0(i, null), new o57(a1Var, context, h8cVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                fi7 fi7Var = (fi7) obj2;
                ai7 ai7Var = (ai7) obj;
                float f = ChatActivityEnterView.s9;
                h8c h8cVar2 = chatActivityEnterView.N4;
                if (fi7Var.R3() || (w02Var = chatActivityEnterView.I0) == null || TextUtils.isEmpty(w02Var.getTextToUse())) {
                    return false;
                }
                if (ai7Var != null && (!ai7Var.c || ai7Var.i)) {
                    return false;
                }
                int i2 = fi7Var.D;
                if (i2 != 1 && i2 != 3 && i2 != 8) {
                    return false;
                }
                fk7 fk7Var = new fk7(chatActivityEnterView.getContext(), h8cVar2);
                fk7Var.k0 = true;
                ArrayList arrayList = new ArrayList();
                if (ai7Var != null) {
                    ArrayList arrayList2 = ai7Var.d;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        fi7 fi7Var2 = (fi7) arrayList2.get(i3);
                        if (i3 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.D0(fi7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.D0(fi7Var, true));
                }
                fk7Var.r(arrayList);
                g76 I2 = g76.I(chatActivityEnterView.e2, h8cVar2, chatActivityEnterView.x2);
                fj7 fj7Var = new fj7(chatActivityEnterView.getContext(), 2131624159, xo6.M0(2131752503, null), 2131624158, xo6.M0(2131752502, null), chatActivityEnterView.N4);
                fj7Var.a(!chatActivityEnterView.F8, false);
                fj7Var.setOnClickListener(new xh(chatActivityEnterView, arrayList, fj7Var, fk7Var, (byte) 8));
                I2.q(fj7Var);
                I2.b0();
                fk7Var.q(I2);
                fk7Var.s(chatActivityEnterView.x2, false, new xh(chatActivityEnterView, ai7Var, fi7Var, fk7Var, (byte) 9));
                fk7Var.show();
                return true;
        }
    }
}
