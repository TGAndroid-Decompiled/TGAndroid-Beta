package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class oq1 implements View.OnClickListener {
    public final ca7 a;
    public final lc9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final bw1 f;

    public oq1(bw1 bw1Var, ca7 ca7Var, lc9 lc9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = bw1Var;
        this.a = ca7Var;
        this.b = lc9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        ca7 ca7Var = this.a;
        ArrayList arrayList = ca7Var.b;
        ArrayList arrayList2 = ca7Var.c;
        bw1 bw1Var = this.f;
        if (bw1Var.i9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    bw1Var.presentFragment(new ProfileActivity(bundle, null));
                    bw1Var.M5(true);
                    return;
                }
                return;
            }
            if (lka.X0 > 0 && bw1Var.m1.getKeyboardHeight() < ol.M(20.0f)) {
                t31 t = new b41(m21.a(bw1Var.getParentActivity()), bw1Var.Da).t(ol.T2(of6.M0(2131748231, null)), null);
                bw1Var.C1 = t;
                t.j = 4000;
                t.j();
                lka.P(lka.X0 - 1);
            }
            lc9 lc9Var = this.b;
            lc9Var.requestLayout();
            this.c.requestLayout();
            lc9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
