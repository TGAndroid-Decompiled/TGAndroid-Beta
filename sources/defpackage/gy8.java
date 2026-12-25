package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class gy8 implements View.OnClickListener {
    public final aj7 a;
    public final wx1 b;
    public final un9 c;
    public final LinearLayout d;
    public final d76 e;
    public final d76 f;
    public final ky8 h;

    public gy8(ky8 ky8Var, aj7 aj7Var, wx1 wx1Var, un9 un9Var, LinearLayout linearLayout, d76 d76Var, d76 d76Var2) {
        this.h = ky8Var;
        this.a = aj7Var;
        this.b = wx1Var;
        this.c = un9Var;
        this.d = linearLayout;
        this.e = d76Var;
        this.f = d76Var2;
    }

    @Override
    public final void onClick(View view) {
        aj7 aj7Var = this.a;
        ArrayList arrayList = aj7Var.b;
        ArrayList arrayList2 = aj7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            ky8 ky8Var = this.h;
            wx1 wx1Var = this.b;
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
                wx1Var.presentFragment(new ProfileActivity(bundle, null));
                ky8Var.b(false);
                return;
            }
            if (xwa.Y0 > 0 && wx1Var.q1.getKeyboardHeight() < cn.M(20.0f)) {
                u51 t = new b61(n41.a(ky8Var.getContext()), ky8Var.b).t(cn.W2(uo6.M0(2131748127, null)), null);
                wx1Var.G1 = t;
                t.j = 4000;
                t.j();
                xwa.Q(xwa.Y0 - 1);
            }
            un9 un9Var = this.c;
            un9Var.requestLayout();
            this.d.requestLayout();
            un9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
