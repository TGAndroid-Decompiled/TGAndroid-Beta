package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class pq1 implements View.OnClickListener {
    public final ea7 a;
    public final mc9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final cw1 f;

    public pq1(cw1 cw1Var, ea7 ea7Var, mc9 mc9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = cw1Var;
        this.a = ea7Var;
        this.b = mc9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        ea7 ea7Var = this.a;
        ArrayList arrayList = ea7Var.b;
        ArrayList arrayList2 = ea7Var.c;
        cw1 cw1Var = this.f;
        if (cw1Var.i9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    cw1Var.presentFragment(new ProfileActivity(bundle, null));
                    cw1Var.M5(true);
                    return;
                }
                return;
            }
            if (mka.X0 > 0 && cw1Var.m1.getKeyboardHeight() < pl.M(20.0f)) {
                u31 t = new c41(n21.a(cw1Var.getParentActivity()), cw1Var.Da).t(pl.U2(qf6.M0(2131748231, null)), null);
                cw1Var.C1 = t;
                t.j = 4000;
                t.j();
                mka.P(mka.X0 - 1);
            }
            mc9 mc9Var = this.b;
            mc9Var.requestLayout();
            this.c.requestLayout();
            mc9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
