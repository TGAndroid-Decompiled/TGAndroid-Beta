package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class q3c implements View.OnClickListener {
    public final mc7 a;
    public final gw1 b;
    public final eg9 c;
    public final LinearLayout d;
    public final t06 e;
    public final t06 f;
    public final u3c h;

    public q3c(u3c u3cVar, mc7 mc7Var, gw1 gw1Var, eg9 eg9Var, LinearLayout linearLayout, t06 t06Var, t06 t06Var2) {
        this.h = u3cVar;
        this.a = mc7Var;
        this.b = gw1Var;
        this.c = eg9Var;
        this.d = linearLayout;
        this.e = t06Var;
        this.f = t06Var2;
    }

    @Override
    public final void onClick(View view) {
        mc7 mc7Var = this.a;
        ArrayList arrayList = mc7Var.b;
        ArrayList arrayList2 = mc7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            u3c u3cVar = this.h;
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
                u3cVar.b(false);
                return;
            }
            if (hoa.Y0 > 0 && gw1Var.m1.getKeyboardHeight() < bm.M(20.0f)) {
                e41 t = new m41(x21.a(u3cVar.getContext()), u3cVar.a).t(bm.V2(ii6.M0(2131748206, null)), null);
                gw1Var.C1 = t;
                t.j = 4000;
                t.j();
                hoa.O(hoa.Y0 - 1);
            }
            eg9 eg9Var = this.c;
            eg9Var.requestLayout();
            this.d.requestLayout();
            eg9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
