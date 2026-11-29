package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class hwb implements View.OnClickListener {
    public final b87 a;
    public final zv1 b;
    public final u99 c;
    public final LinearLayout d;
    public final bw5 e;
    public final bw5 f;
    public final lwb h;

    public hwb(lwb lwbVar, b87 b87Var, zv1 zv1Var, u99 u99Var, LinearLayout linearLayout, bw5 bw5Var, bw5 bw5Var2) {
        this.h = lwbVar;
        this.a = b87Var;
        this.b = zv1Var;
        this.c = u99Var;
        this.d = linearLayout;
        this.e = bw5Var;
        this.f = bw5Var2;
    }

    @Override
    public final void onClick(View view) {
        b87 b87Var = this.a;
        ArrayList arrayList = b87Var.b;
        ArrayList arrayList2 = b87Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            lwb lwbVar = this.h;
            zv1 zv1Var = this.b;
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
                zv1Var.presentFragment(new ProfileActivity(bundle, null));
                lwbVar.b(false);
                return;
            }
            if (rha.Y0 > 0 && zv1Var.m1.getKeyboardHeight() < hm.L(20.0f)) {
                v31 t = new d41(o21.a(lwbVar.getContext()), lwbVar.a).t(hm.S2(nd6.M0(2131748210, null)), null);
                zv1Var.C1 = t;
                t.j = 4000;
                t.j();
                rha.P(rha.Y0 - 1);
            }
            u99 u99Var = this.c;
            u99Var.requestLayout();
            this.d.requestLayout();
            u99Var.getAdapter().f();
            this.e.L(this.f);
        }
    }
}
