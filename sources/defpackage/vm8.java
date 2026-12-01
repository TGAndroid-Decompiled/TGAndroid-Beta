package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class vm8 implements View.OnClickListener {
    public final j97 a;
    public final ov1 b;
    public final ub9 c;
    public final LinearLayout d;
    public final hx5 e;
    public final hx5 f;
    public final an8 h;

    public vm8(an8 an8Var, j97 j97Var, ov1 ov1Var, ub9 ub9Var, LinearLayout linearLayout, hx5 hx5Var, hx5 hx5Var2) {
        this.h = an8Var;
        this.a = j97Var;
        this.b = ov1Var;
        this.c = ub9Var;
        this.d = linearLayout;
        this.e = hx5Var;
        this.f = hx5Var2;
    }

    @Override
    public final void onClick(View view) {
        j97 j97Var = this.a;
        ArrayList arrayList = j97Var.b;
        ArrayList arrayList2 = j97Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            an8 an8Var = this.h;
            ov1 ov1Var = this.b;
            if (size == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
                TLObject tLObject = (TLObject) arrayList2.get(0);
                if (tLObject == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                } else if (tLObject instanceof TLRPC.Chat) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                }
                ov1Var.presentFragment(new ProfileActivity(bundle, null));
                an8Var.b(false);
                return;
            }
            if (wja.Y0 > 0 && ov1Var.m1.getKeyboardHeight() < gl.M(20.0f)) {
                h31 t = new p31(a21.a(an8Var.getContext()), an8Var.b).t(gl.T2(ue6.M0(2131748234, null)), null);
                ov1Var.C1 = t;
                t.j = 4000;
                t.j();
                wja.P(wja.Y0 - 1);
            }
            ub9 ub9Var = this.c;
            ub9Var.requestLayout();
            this.d.requestLayout();
            ub9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
