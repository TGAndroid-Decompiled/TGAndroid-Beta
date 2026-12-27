package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class bz8 implements View.OnClickListener {
    public final fj7 a;
    public final rx1 b;
    public final oo9 c;
    public final LinearLayout d;
    public final y66 e;
    public final y66 f;
    public final fz8 h;

    public bz8(fz8 fz8Var, fj7 fj7Var, rx1 rx1Var, oo9 oo9Var, LinearLayout linearLayout, y66 y66Var, y66 y66Var2) {
        this.h = fz8Var;
        this.a = fj7Var;
        this.b = rx1Var;
        this.c = oo9Var;
        this.d = linearLayout;
        this.e = y66Var;
        this.f = y66Var2;
    }

    @Override
    public final void onClick(View view) {
        fj7 fj7Var = this.a;
        ArrayList arrayList = fj7Var.b;
        ArrayList arrayList2 = fj7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            fz8 fz8Var = this.h;
            rx1 rx1Var = this.b;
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
                rx1Var.presentFragment(new ProfileActivity(bundle, null));
                fz8Var.b(false);
                return;
            }
            if (pxa.Y0 > 0 && rx1Var.q1.getKeyboardHeight() < an.M(20.0f)) {
                q51 t = new x51(j41.a(fz8Var.getContext()), fz8Var.b).t(an.X2(qo6.M0(2131748127, null)), null);
                rx1Var.G1 = t;
                t.j = 4000;
                t.j();
                pxa.Q(pxa.Y0 - 1);
            }
            oo9 oo9Var = this.c;
            oo9Var.requestLayout();
            this.d.requestLayout();
            oo9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
