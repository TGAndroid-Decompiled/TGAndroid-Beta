package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class p1c implements View.OnClickListener {
    public final nb7 a;
    public final hw1 b;
    public final ye9 c;
    public final LinearLayout d;
    public final uz5 e;
    public final uz5 f;
    public final t1c h;

    public p1c(t1c t1cVar, nb7 nb7Var, hw1 hw1Var, ye9 ye9Var, LinearLayout linearLayout, uz5 uz5Var, uz5 uz5Var2) {
        this.h = t1cVar;
        this.a = nb7Var;
        this.b = hw1Var;
        this.c = ye9Var;
        this.d = linearLayout;
        this.e = uz5Var;
        this.f = uz5Var2;
    }

    @Override
    public final void onClick(View view) {
        nb7 nb7Var = this.a;
        ArrayList arrayList = nb7Var.b;
        ArrayList arrayList2 = nb7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            t1c t1cVar = this.h;
            hw1 hw1Var = this.b;
            if (size == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                } else if (tLObject instanceof TLRPC.Chat) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                }
                hw1Var.presentFragment(new ProfileActivity(bundle, null));
                t1cVar.b(false);
                return;
            }
            if (uma.X0 > 0 && hw1Var.m1.getKeyboardHeight() < am.M(20.0f)) {
                e41 t = new m41(x21.a(t1cVar.getContext()), t1cVar.a).t(am.V2(jh6.M0(2131748215, null)), null);
                hw1Var.C1 = t;
                t.j = 4000;
                t.j();
                uma.O(uma.X0 - 1);
            }
            ye9 ye9Var = this.c;
            ye9Var.requestLayout();
            this.d.requestLayout();
            ye9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
