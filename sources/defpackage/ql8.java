package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ql8 implements View.OnClickListener {
    public final j87 a;
    public final cv1 b;
    public final ra9 c;
    public final LinearLayout d;
    public final jw5 e;
    public final jw5 f;
    public final ul8 h;

    public ql8(ul8 ul8Var, j87 j87Var, cv1 cv1Var, ra9 ra9Var, LinearLayout linearLayout, jw5 jw5Var, jw5 jw5Var2) {
        this.h = ul8Var;
        this.a = j87Var;
        this.b = cv1Var;
        this.c = ra9Var;
        this.d = linearLayout;
        this.e = jw5Var;
        this.f = jw5Var2;
    }

    @Override
    public final void onClick(View view) {
        j87 j87Var = this.a;
        ArrayList arrayList = j87Var.b;
        ArrayList arrayList2 = j87Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            ul8 ul8Var = this.h;
            cv1 cv1Var = this.b;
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
                cv1Var.presentFragment(new ProfileActivity(bundle, null));
                ul8Var.b(false);
                return;
            }
            if (qia.Y0 > 0 && cv1Var.m1.getKeyboardHeight() < hl.M(20.0f)) {
                w21 t = new e31(p11.a(ul8Var.getContext()), ul8Var.b).t(hl.T2(xd6.M0(2131748234, null)), null);
                cv1Var.C1 = t;
                t.j = 4000;
                t.j();
                qia.P(qia.Y0 - 1);
            }
            ra9 ra9Var = this.c;
            ra9Var.requestLayout();
            this.d.requestLayout();
            ra9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
