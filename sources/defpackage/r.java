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
        yz1 yz1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj3;
                f6c f6cVar = (f6c) obj2;
                Context context = (Context) obj;
                if (a1Var.g2) {
                    return false;
                }
                if (a1Var.i2 != null) {
                    if (a1Var.a1() == null) {
                        return false;
                    }
                } else if (a1Var.h2 == null || a1Var.b1() == null) {
                    return false;
                }
                if (a1Var.f2 == ztc.h(a1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                y56 I = y56.I(a1Var.c, f6cVar, a1Var.B2);
                I.l(2131231517, on6.M0(2131745181, null), new a(a1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745112;
                } else {
                    i = 2131745463;
                }
                I.b(2131232091, on6.M0(i, null), new e47(a1Var, context, f6cVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ug7 ug7Var = (ug7) obj2;
                pg7 pg7Var = (pg7) obj;
                float f = ChatActivityEnterView.j9;
                f6c f6cVar2 = chatActivityEnterView.N4;
                if (ug7Var.K3() || (yz1Var = chatActivityEnterView.I0) == null || TextUtils.isEmpty(yz1Var.getTextToUse())) {
                    return false;
                }
                if (pg7Var != null && (!pg7Var.c || pg7Var.i)) {
                    return false;
                }
                int i2 = ug7Var.D;
                if (i2 != 1 && i2 != 3 && i2 != 8) {
                    return false;
                }
                ui7 ui7Var = new ui7(chatActivityEnterView.getContext(), f6cVar2);
                ui7Var.k0 = true;
                ArrayList arrayList = new ArrayList();
                if (pg7Var != null) {
                    ArrayList arrayList2 = pg7Var.d;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        ug7 ug7Var2 = (ug7) arrayList2.get(i3);
                        if (i3 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.C0(ug7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.C0(ug7Var, true));
                }
                ui7Var.r(arrayList);
                y56 I2 = y56.I(chatActivityEnterView.e2, f6cVar2, chatActivityEnterView.x2);
                uh7 uh7Var = new uh7(chatActivityEnterView.getContext(), 2131624158, on6.M0(2131752535, null), 2131624157, on6.M0(2131752534, null), chatActivityEnterView.N4);
                uh7Var.a(!chatActivityEnterView.x8, false);
                uh7Var.setOnClickListener(new xg(chatActivityEnterView, arrayList, uh7Var, ui7Var, (byte) 8));
                I2.q(uh7Var);
                I2.b0();
                ui7Var.q(I2);
                ui7Var.s(chatActivityEnterView.x2, false, new xg(chatActivityEnterView, pg7Var, ug7Var, ui7Var, (byte) 9));
                ui7Var.show();
                return true;
        }
    }
}
