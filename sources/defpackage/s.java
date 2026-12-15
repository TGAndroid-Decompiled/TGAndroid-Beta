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
                cyb cybVar = (cyb) obj2;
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
                if (b1Var.c2 == ilc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                v06 I = v06.I(b1Var.c, cybVar, b1Var.y2);
                I.l(2131231515, ki6.M0(2131745217, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745148;
                } else {
                    i = 2131745499;
                }
                I.b(2131232087, ki6.M0(i, null), new ly6(b1Var, context, cybVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                db7 db7Var = (db7) obj2;
                ya7 ya7Var = (ya7) obj;
                int i2 = ChatActivityEnterView.U7;
                cyb cybVar2 = chatActivityEnterView.K4;
                if (db7Var.H3() || (az1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(az1Var.getTextToUse())) {
                    return false;
                }
                if (ya7Var != null && (!ya7Var.c || ya7Var.i)) {
                    return false;
                }
                int i3 = db7Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                ed7 ed7Var = new ed7(chatActivityEnterView.getContext(), cybVar2);
                ed7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (ya7Var != null) {
                    ArrayList arrayList2 = ya7Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        db7 db7Var2 = (db7) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.A0(db7Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.A0(db7Var, true));
                }
                ed7Var.r(arrayList);
                v06 I2 = v06.I(chatActivityEnterView.b2, cybVar2, chatActivityEnterView.u2);
                ec7 ec7Var = new ec7(chatActivityEnterView.getContext(), 2131624142, ki6.M0(2131752535, null), 2131624141, ki6.M0(2131752534, null), chatActivityEnterView.K4);
                ec7Var.a(!chatActivityEnterView.k7, false);
                ec7Var.setOnClickListener(new wg(chatActivityEnterView, arrayList, ec7Var, ed7Var, (byte) 8));
                I2.q(ec7Var);
                I2.b0();
                ed7Var.q(I2);
                ed7Var.s(chatActivityEnterView.u2, false, new wg(chatActivityEnterView, ya7Var, db7Var, ed7Var, (byte) 9));
                ed7Var.show();
                return true;
        }
    }
}
