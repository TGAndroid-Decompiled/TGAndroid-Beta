package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class rs1 implements View.OnClickListener {
    public final oj7 a;
    public final uo9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final yx1 f;

    public rs1(yx1 yx1Var, oj7 oj7Var, uo9 uo9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = yx1Var;
        this.a = oj7Var;
        this.b = uo9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        oj7 oj7Var = this.a;
        ArrayList arrayList = oj7Var.b;
        ArrayList arrayList2 = oj7Var.c;
        yx1 yx1Var = this.f;
        if (yx1Var.o9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    yx1Var.presentFragment(new ProfileActivity(bundle, null));
                    yx1Var.S5(true);
                    return;
                }
                return;
            }
            if (yxa.Y0 > 0 && yx1Var.q1.getKeyboardHeight() < cn.M(20.0f)) {
                w51 t = new d61(p41.a(yx1Var.getParentActivity()), yx1Var.Ma).t(cn.W2(xo6.M0(2131748124, null)), null);
                yx1Var.G1 = t;
                t.j = 4000;
                t.j();
                yxa.Q(yxa.Y0 - 1);
            }
            uo9 uo9Var = this.b;
            uo9Var.requestLayout();
            this.c.requestLayout();
            uo9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
