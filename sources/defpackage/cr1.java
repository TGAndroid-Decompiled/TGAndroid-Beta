package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class cr1 implements View.OnClickListener {
    public final kd7 a;
    public final ch9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final yv1 f;

    public cr1(yv1 yv1Var, kd7 kd7Var, ch9 ch9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = yv1Var;
        this.a = kd7Var;
        this.b = ch9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        kd7 kd7Var = this.a;
        ArrayList arrayList = kd7Var.b;
        ArrayList arrayList2 = kd7Var.c;
        yv1 yv1Var = this.f;
        if (yv1Var.p9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof k2d) {
                        bundle.putLong("user_id", ((k2d) tLObject).id);
                    } else if (tLObject instanceof bxb) {
                        bundle.putLong("chat_id", ((bxb) tLObject).id);
                    }
                    yv1Var.presentFragment(new ProfileActivity(bundle, null));
                    yv1Var.T5(true);
                    return;
                }
                return;
            }
            if (apa.Y0 > 0 && yv1Var.q1.getKeyboardHeight() < nm.M(20.0f)) {
                o41 t = new v41(i31.a(yv1Var.getParentActivity()), yv1Var.Na).t(nm.X2(fj6.M0(2131748094, null)), null);
                yv1Var.G1 = t;
                t.j = 4000;
                t.j();
                apa.Q(apa.Y0 - 1);
            }
            ch9 ch9Var = this.b;
            ch9Var.requestLayout();
            this.c.requestLayout();
            ch9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
