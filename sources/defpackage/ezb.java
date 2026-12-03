package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ezb implements View.OnClickListener {
    public final ca7 a;
    public final bw1 b;
    public final lc9 c;
    public final LinearLayout d;
    public final by5 e;
    public final by5 f;
    public final izb h;

    public ezb(izb izbVar, ca7 ca7Var, bw1 bw1Var, lc9 lc9Var, LinearLayout linearLayout, by5 by5Var, by5 by5Var2) {
        this.h = izbVar;
        this.a = ca7Var;
        this.b = bw1Var;
        this.c = lc9Var;
        this.d = linearLayout;
        this.e = by5Var;
        this.f = by5Var2;
    }

    @Override
    public final void onClick(View view) {
        ca7 ca7Var = this.a;
        ArrayList arrayList = ca7Var.b;
        ArrayList arrayList2 = ca7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            izb izbVar = this.h;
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
                izbVar.b(false);
                return;
            }
            if (lka.X0 > 0 && bw1Var.m1.getKeyboardHeight() < ol.M(20.0f)) {
                t31 t = new b41(m21.a(izbVar.getContext()), izbVar.a).t(ol.T2(of6.M0(2131748231, null)), null);
                bw1Var.C1 = t;
                t.j = 4000;
                t.j();
                lka.P(lka.X0 - 1);
            }
            lc9 lc9Var = this.c;
            lc9Var.requestLayout();
            this.d.requestLayout();
            lc9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
