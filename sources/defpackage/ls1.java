package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class ls1 implements View.OnClickListener {
    public final fj7 a;
    public final oo9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final rx1 f;

    public ls1(rx1 rx1Var, fj7 fj7Var, oo9 oo9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = rx1Var;
        this.a = fj7Var;
        this.b = oo9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        fj7 fj7Var = this.a;
        ArrayList arrayList = fj7Var.b;
        ArrayList arrayList2 = fj7Var.c;
        rx1 rx1Var = this.f;
        if (rx1Var.p9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    rx1Var.presentFragment(new ProfileActivity(bundle, null));
                    rx1Var.T5(true);
                    return;
                }
                return;
            }
            if (pxa.Y0 > 0 && rx1Var.q1.getKeyboardHeight() < an.M(20.0f)) {
                q51 t = new x51(j41.a(rx1Var.getParentActivity()), rx1Var.Na).t(an.X2(qo6.M0(2131748127, null)), null);
                rx1Var.G1 = t;
                t.j = 4000;
                t.j();
                pxa.Q(pxa.Y0 - 1);
            }
            oo9 oo9Var = this.b;
            oo9Var.requestLayout();
            this.c.requestLayout();
            oo9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
