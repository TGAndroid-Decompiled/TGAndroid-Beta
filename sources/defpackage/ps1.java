package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class ps1 implements View.OnClickListener {
    public final aj7 a;
    public final un9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final wx1 f;

    public ps1(wx1 wx1Var, aj7 aj7Var, un9 un9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = wx1Var;
        this.a = aj7Var;
        this.b = un9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        aj7 aj7Var = this.a;
        ArrayList arrayList = aj7Var.b;
        ArrayList arrayList2 = aj7Var.c;
        wx1 wx1Var = this.f;
        if (wx1Var.o9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    wx1Var.presentFragment(new ProfileActivity(bundle, null));
                    wx1Var.S5(true);
                    return;
                }
                return;
            }
            if (xwa.Y0 > 0 && wx1Var.q1.getKeyboardHeight() < cn.M(20.0f)) {
                u51 t = new b61(n41.a(wx1Var.getParentActivity()), wx1Var.Ma).t(cn.W2(uo6.M0(2131748127, null)), null);
                wx1Var.G1 = t;
                t.j = 4000;
                t.j();
                xwa.Q(xwa.Y0 - 1);
            }
            un9 un9Var = this.b;
            un9Var.requestLayout();
            this.c.requestLayout();
            un9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
