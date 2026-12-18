package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class sr1 implements View.OnClickListener {
    public final di7 a;
    public final bn9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final zw1 f;

    public sr1(zw1 zw1Var, di7 di7Var, bn9 bn9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = zw1Var;
        this.a = di7Var;
        this.b = bn9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        di7 di7Var = this.a;
        ArrayList arrayList = di7Var.b;
        ArrayList arrayList2 = di7Var.c;
        zw1 zw1Var = this.f;
        if (zw1Var.m9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    zw1Var.presentFragment(new ProfileActivity(bundle, null));
                    zw1Var.S5(true);
                    return;
                }
                return;
            }
            if (hwa.Y0 > 0 && zw1Var.p1.getKeyboardHeight() < cm.M(20.0f)) {
                w41 t = new d51(p31.a(zw1Var.getParentActivity()), zw1Var.Ka).t(cm.V2(on6.M0(2131748170, null)), null);
                zw1Var.F1 = t;
                t.j = 4000;
                t.j();
                hwa.O(hwa.Y0 - 1);
            }
            bn9 bn9Var = this.b;
            bn9Var.requestLayout();
            this.c.requestLayout();
            bn9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
