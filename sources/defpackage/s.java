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
                rtb rtbVar = (rtb) obj2;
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
                if (b1Var.c2 == xgc.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                by5 I = by5.I(b1Var.c, rtbVar, b1Var.y2);
                I.l(2131231515, of6.M0(2131745298, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745229;
                } else {
                    i = 2131745574;
                }
                I.b(2131232085, of6.M0(i, null), new zv6(b1Var, context, rtbVar, (byte) 6), false);
                I.c0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                s87 s87Var = (s87) obj2;
                n87 n87Var = (n87) obj;
                int i2 = ChatActivityEnterView.Y7;
                rtb rtbVar2 = chatActivityEnterView.K4;
                if (s87Var.F3() || (vy1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(vy1Var.getTextToUse())) {
                    return false;
                }
                if (n87Var != null && (!n87Var.c || n87Var.i)) {
                    return false;
                }
                int i3 = s87Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                sa7 sa7Var = new sa7(chatActivityEnterView.getContext(), rtbVar2);
                sa7Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (n87Var != null) {
                    ArrayList arrayList2 = n87Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        s87 s87Var2 = (s87) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.B0(s87Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.B0(s87Var, true));
                }
                sa7Var.r(arrayList);
                by5 I2 = by5.I(chatActivityEnterView.b2, rtbVar2, chatActivityEnterView.u2);
                t97 t97Var = new t97(chatActivityEnterView.getContext(), 2131624141, of6.M0(2131752533, null), 2131624140, of6.M0(2131752532, null), chatActivityEnterView.K4);
                t97Var.a(!chatActivityEnterView.o7, false);
                t97Var.setOnClickListener(new jg(chatActivityEnterView, arrayList, t97Var, sa7Var, (byte) 8));
                I2.q(t97Var);
                I2.b0();
                sa7Var.q(I2);
                sa7Var.s(chatActivityEnterView.u2, false, new jg(chatActivityEnterView, n87Var, s87Var, sa7Var, (byte) 9));
                sa7Var.show();
                return true;
        }
    }
}
