package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class to8 implements View.OnClickListener {
    public final oa7 a;
    public final bw1 b;
    public final td9 c;
    public final LinearLayout d;
    public final ny5 e;
    public final ny5 f;
    public final xo8 h;

    public to8(xo8 xo8Var, oa7 oa7Var, bw1 bw1Var, td9 td9Var, LinearLayout linearLayout, ny5 ny5Var, ny5 ny5Var2) {
        this.h = xo8Var;
        this.a = oa7Var;
        this.b = bw1Var;
        this.c = td9Var;
        this.d = linearLayout;
        this.e = ny5Var;
        this.f = ny5Var2;
    }

    @Override
    public final void onClick(View view) {
        oa7 oa7Var = this.a;
        ArrayList arrayList = oa7Var.b;
        ArrayList arrayList2 = oa7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            xo8 xo8Var = this.h;
            bw1 bw1Var = this.b;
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
                bw1Var.presentFragment(new ProfileActivity(bundle, null));
                xo8Var.b(false);
                return;
            }
            if (tla.X0 > 0 && bw1Var.m1.getKeyboardHeight() < pl.M(20.0f)) {
                u31 t = new c41(n21.a(xo8Var.getContext()), xo8Var.b).t(pl.U2(ag6.M0(2131748231, null)), null);
                bw1Var.C1 = t;
                t.j = 4000;
                t.j();
                tla.P(tla.X0 - 1);
            }
            td9 td9Var = this.c;
            td9Var.requestLayout();
            this.d.requestLayout();
            td9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
