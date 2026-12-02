package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class bq1 implements View.OnClickListener {
    public final j97 a;
    public final ub9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final ov1 f;

    public bq1(ov1 ov1Var, j97 j97Var, ub9 ub9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = ov1Var;
        this.a = j97Var;
        this.b = ub9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        j97 j97Var = this.a;
        ArrayList arrayList = j97Var.b;
        ArrayList arrayList2 = j97Var.c;
        ov1 ov1Var = this.f;
        if (ov1Var.i9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    ov1Var.presentFragment(new ProfileActivity(bundle, null));
                    ov1Var.M5(true);
                    return;
                }
                return;
            }
            if (wja.Y0 > 0 && ov1Var.m1.getKeyboardHeight() < gl.M(20.0f)) {
                h31 t = new p31(a21.a(ov1Var.getParentActivity()), ov1Var.Da).t(gl.T2(ue6.M0(2131748231, null)), null);
                ov1Var.C1 = t;
                t.j = 4000;
                t.j();
                wja.P(wja.Y0 - 1);
            }
            ub9 ub9Var = this.b;
            ub9Var.requestLayout();
            this.c.requestLayout();
            ub9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
