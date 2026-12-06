package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class b1c implements View.OnClickListener {
    public final ua7 a;
    public final gw1 b;
    public final ce9 c;
    public final LinearLayout d;
    public final sy5 e;
    public final sy5 f;
    public final f1c h;

    public b1c(f1c f1cVar, ua7 ua7Var, gw1 gw1Var, ce9 ce9Var, LinearLayout linearLayout, sy5 sy5Var, sy5 sy5Var2) {
        this.h = f1cVar;
        this.a = ua7Var;
        this.b = gw1Var;
        this.c = ce9Var;
        this.d = linearLayout;
        this.e = sy5Var;
        this.f = sy5Var2;
    }

    @Override
    public final void onClick(View view) {
        ua7 ua7Var = this.a;
        ArrayList arrayList = ua7Var.b;
        ArrayList arrayList2 = ua7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            f1c f1cVar = this.h;
            gw1 gw1Var = this.b;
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
                gw1Var.presentFragment(new ProfileActivity(bundle, null));
                f1cVar.b(false);
                return;
            }
            if (fma.X0 > 0 && gw1Var.m1.getKeyboardHeight() < ul.M(20.0f)) {
                z31 t = new h41(s21.a(f1cVar.getContext()), f1cVar.a).t(ul.U2(fg6.M0(2131748232, null)), null);
                gw1Var.C1 = t;
                t.j = 4000;
                t.j();
                fma.O(fma.X0 - 1);
            }
            ce9 ce9Var = this.c;
            ce9Var.requestLayout();
            this.d.requestLayout();
            ce9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
