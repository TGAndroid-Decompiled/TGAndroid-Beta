package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class vq1 implements View.OnClickListener {
    public final hc7 a;
    public final ag9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final gw1 f;

    public vq1(gw1 gw1Var, hc7 hc7Var, ag9 ag9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = gw1Var;
        this.a = hc7Var;
        this.b = ag9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        hc7 hc7Var = this.a;
        ArrayList arrayList = hc7Var.b;
        ArrayList arrayList2 = hc7Var.c;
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
                    gw1Var.L5(true);
                    return;
                }
                return;
            }
            if (doa.Y0 > 0 && gw1Var.m1.getKeyboardHeight() < bm.M(20.0f)) {
                e41 t = new m41(x21.a(gw1Var.getParentActivity()), gw1Var.Ga).t(bm.V2(fi6.M0(2131748206, null)), null);
                gw1Var.C1 = t;
                t.j = 4000;
                t.j();
                doa.O(doa.Y0 - 1);
            }
            ag9 ag9Var = this.b;
            ag9Var.requestLayout();
            this.c.requestLayout();
            ag9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
