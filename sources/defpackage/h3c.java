package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class h3c implements View.OnClickListener {
    public final hc7 a;
    public final gw1 b;
    public final ag9 c;
    public final LinearLayout d;
    public final q06 e;
    public final q06 f;
    public final l3c h;

    public h3c(l3c l3cVar, hc7 hc7Var, gw1 gw1Var, ag9 ag9Var, LinearLayout linearLayout, q06 q06Var, q06 q06Var2) {
        this.h = l3cVar;
        this.a = hc7Var;
        this.b = gw1Var;
        this.c = ag9Var;
        this.d = linearLayout;
        this.e = q06Var;
        this.f = q06Var2;
    }

    @Override
    public final void onClick(View view) {
        hc7 hc7Var = this.a;
        ArrayList arrayList = hc7Var.b;
        ArrayList arrayList2 = hc7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            l3c l3cVar = this.h;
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
                l3cVar.b(false);
                return;
            }
            if (doa.Y0 > 0 && gw1Var.m1.getKeyboardHeight() < bm.M(20.0f)) {
                e41 t = new m41(x21.a(l3cVar.getContext()), l3cVar.a).t(bm.V2(fi6.M0(2131748206, null)), null);
                gw1Var.C1 = t;
                t.j = 4000;
                t.j();
                doa.O(doa.Y0 - 1);
            }
            ag9 ag9Var = this.c;
            ag9Var.requestLayout();
            this.d.requestLayout();
            ag9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
