package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class uq1 implements View.OnClickListener {
    public final ua7 a;
    public final ce9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final gw1 f;

    public uq1(gw1 gw1Var, ua7 ua7Var, ce9 ce9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = gw1Var;
        this.a = ua7Var;
        this.b = ce9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        ua7 ua7Var = this.a;
        ArrayList arrayList = ua7Var.b;
        ArrayList arrayList2 = ua7Var.c;
        gw1 gw1Var = this.f;
        if (gw1Var.i9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    gw1Var.presentFragment(new ProfileActivity(bundle, null));
                    gw1Var.M5(true);
                    return;
                }
                return;
            }
            if (fma.X0 > 0 && gw1Var.m1.getKeyboardHeight() < ul.M(20.0f)) {
                z31 t = new h41(s21.a(gw1Var.getParentActivity()), gw1Var.Da).t(ul.U2(fg6.M0(2131748232, null)), null);
                gw1Var.C1 = t;
                t.j = 4000;
                t.j();
                fma.O(fma.X0 - 1);
            }
            ce9 ce9Var = this.b;
            ce9Var.requestLayout();
            this.c.requestLayout();
            ce9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
