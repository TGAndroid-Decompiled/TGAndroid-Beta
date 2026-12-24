package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;
public final class tq1 implements View.OnClickListener {
    public final pd7 a;
    public final bi9 b;
    public final LinearLayout c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final int[] e;
    public final zv1 f;

    public tq1(zv1 zv1Var, pd7 pd7Var, bi9 bi9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = zv1Var;
        this.a = pd7Var;
        this.b = bi9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override
    public final void onClick(View view) {
        pd7 pd7Var = this.a;
        ArrayList arrayList = pd7Var.b;
        ArrayList arrayList2 = pd7Var.c;
        zv1 zv1Var = this.f;
        if (zv1Var.k9 != null && !arrayList2.isEmpty()) {
            if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject != null) {
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    zv1Var.presentFragment(new ProfileActivity(bundle, null));
                    zv1Var.L5(true);
                    return;
                }
                return;
            }
            if (hqa.Z0 > 0 && zv1Var.n1.getKeyboardHeight() < bm.M(20.0f)) {
                b41 t = new j41(u21.a(zv1Var.getParentActivity()), zv1Var.Ia).t(bm.W2(wi6.M0(2131748157, null)), null);
                zv1Var.D1 = t;
                t.j = 4000;
                t.j();
                hqa.Q(hqa.Z0 - 1);
            }
            bi9 bi9Var = this.b;
            bi9Var.requestLayout();
            this.c.requestLayout();
            bi9Var.getAdapter().f();
            this.d.getSwipeBack().e(this.e[0]);
        }
    }
}
