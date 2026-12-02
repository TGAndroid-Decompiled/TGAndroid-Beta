package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ln8 implements View.OnClickListener {
    public final da7 a;
    public final bw1 b;
    public final mc9 c;
    public final LinearLayout d;
    public final cy5 e;
    public final cy5 f;
    public final pn8 h;

    public ln8(pn8 pn8Var, da7 da7Var, bw1 bw1Var, mc9 mc9Var, LinearLayout linearLayout, cy5 cy5Var, cy5 cy5Var2) {
        this.h = pn8Var;
        this.a = da7Var;
        this.b = bw1Var;
        this.c = mc9Var;
        this.d = linearLayout;
        this.e = cy5Var;
        this.f = cy5Var2;
    }

    @Override
    public final void onClick(View view) {
        da7 da7Var = this.a;
        ArrayList arrayList = da7Var.b;
        ArrayList arrayList2 = da7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            pn8 pn8Var = this.h;
            bw1 bw1Var = this.b;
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
                bw1Var.presentFragment(new ProfileActivity(bundle, null));
                pn8Var.b(false);
                return;
            }
            if (mka.X0 > 0 && bw1Var.m1.getKeyboardHeight() < ol.M(20.0f)) {
                t31 t = new b41(m21.a(pn8Var.getContext()), pn8Var.b).t(ol.T2(pf6.M0(2131748231, null)), null);
                bw1Var.C1 = t;
                t.j = 4000;
                t.j();
                mka.P(mka.X0 - 1);
            }
            mc9 mc9Var = this.c;
            mc9Var.requestLayout();
            this.d.requestLayout();
            mc9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
