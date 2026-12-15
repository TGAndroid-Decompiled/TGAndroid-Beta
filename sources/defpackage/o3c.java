package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class o3c implements View.OnClickListener {
    public final lc7 a;
    public final gw1 b;
    public final dg9 c;
    public final LinearLayout d;
    public final s06 e;
    public final s06 f;
    public final s3c h;

    public o3c(s3c s3cVar, lc7 lc7Var, gw1 gw1Var, dg9 dg9Var, LinearLayout linearLayout, s06 s06Var, s06 s06Var2) {
        this.h = s3cVar;
        this.a = lc7Var;
        this.b = gw1Var;
        this.c = dg9Var;
        this.d = linearLayout;
        this.e = s06Var;
        this.f = s06Var2;
    }

    @Override
    public final void onClick(View view) {
        lc7 lc7Var = this.a;
        ArrayList arrayList = lc7Var.b;
        ArrayList arrayList2 = lc7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            s3c s3cVar = this.h;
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
                s3cVar.b(false);
                return;
            }
            if (goa.Y0 > 0 && gw1Var.m1.getKeyboardHeight() < bm.M(20.0f)) {
                e41 t = new m41(x21.a(s3cVar.getContext()), s3cVar.a).t(bm.V2(hi6.M0(2131748206, null)), null);
                gw1Var.C1 = t;
                t.j = 4000;
                t.j();
                goa.O(goa.Y0 - 1);
            }
            dg9 dg9Var = this.c;
            dg9Var.requestLayout();
            this.d.requestLayout();
            dg9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
