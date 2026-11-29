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
        ty1 ty1Var;
        boolean z2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj3;
                wqb wqbVar = (wqb) obj2;
                Context context = (Context) obj;
                if (b1Var.h2) {
                    return false;
                }
                if (b1Var.j2 != null) {
                    if (b1Var.g1() == null) {
                        return false;
                    }
                } else if (b1Var.i2 == null || b1Var.h1() == null) {
                    return false;
                }
                if (b1Var.g2 == aec.h(b1Var.a).e()) {
                    z = true;
                } else {
                    z = false;
                }
                bw5 G = bw5.G(b1Var.c, wqbVar, b1Var.C2);
                G.k(2131231513, nd6.M0(2131745279, null), new a(b1Var, (byte) 4), !z);
                if (z) {
                    i = 2131745210;
                } else {
                    i = 2131745555;
                }
                G.b(2131232083, nd6.M0(i, null), new bu6(b1Var, context, wqbVar, (byte) 6), false);
                G.a0();
                return true;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                s67 s67Var = (s67) obj2;
                n67 n67Var = (n67) obj;
                int i2 = ChatActivityEnterView.f8;
                wqb wqbVar2 = chatActivityEnterView.K4;
                if (s67Var.F3() || (ty1Var = chatActivityEnterView.F0) == null || TextUtils.isEmpty(ty1Var.getTextToUse())) {
                    return false;
                }
                if (n67Var != null && (!n67Var.c || n67Var.i)) {
                    return false;
                }
                int i3 = s67Var.D;
                if (i3 != 1 && i3 != 3 && i3 != 8) {
                    return false;
                }
                r87 r87Var = new r87(chatActivityEnterView.getContext(), wqbVar2);
                r87Var.h0 = true;
                ArrayList arrayList = new ArrayList();
                if (n67Var != null) {
                    ArrayList arrayList2 = n67Var.d;
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        s67 s67Var2 = (s67) arrayList2.get(i4);
                        if (i4 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(chatActivityEnterView.B0(s67Var2, z2));
                    }
                } else {
                    arrayList.add(chatActivityEnterView.B0(s67Var, true));
                }
                r87Var.r(arrayList);
                bw5 G2 = bw5.G(chatActivityEnterView.b2, wqbVar2, chatActivityEnterView.u2);
                s77 s77Var = new s77(chatActivityEnterView.getContext(), 2131624139, nd6.M0(2131752509, null), 2131624138, nd6.M0(2131752508, null), chatActivityEnterView.K4);
                s77Var.a(!chatActivityEnterView.v7, false);
                s77Var.setOnClickListener(new ch(chatActivityEnterView, arrayList, s77Var, r87Var, (byte) 8));
                G2.p(s77Var);
                G2.Z();
                r87Var.q(G2);
                r87Var.s(chatActivityEnterView.u2, false, new ch(chatActivityEnterView, n67Var, s67Var, r87Var, (byte) 9));
                r87Var.show();
                return true;
        }
    }
}
