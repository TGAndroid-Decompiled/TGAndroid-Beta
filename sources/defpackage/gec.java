package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class gec implements View.OnClickListener {
    public final oj7 a;
    public final yx1 b;
    public final uo9 c;
    public final LinearLayout d;
    public final g76 e;
    public final g76 f;
    public final kec h;

    public gec(kec kecVar, oj7 oj7Var, yx1 yx1Var, uo9 uo9Var, LinearLayout linearLayout, g76 g76Var, g76 g76Var2) {
        this.h = kecVar;
        this.a = oj7Var;
        this.b = yx1Var;
        this.c = uo9Var;
        this.d = linearLayout;
        this.e = g76Var;
        this.f = g76Var2;
    }

    @Override
    public final void onClick(View view) {
        oj7 oj7Var = this.a;
        ArrayList arrayList = oj7Var.b;
        ArrayList arrayList2 = oj7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            kec kecVar = this.h;
            yx1 yx1Var = this.b;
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
                yx1Var.presentFragment(new ProfileActivity(bundle, null));
                kecVar.b(false);
                return;
            }
            if (yxa.Y0 > 0 && yx1Var.q1.getKeyboardHeight() < cn.M(20.0f)) {
                w51 t = new d61(p41.a(kecVar.getContext()), kecVar.a).t(cn.W2(xo6.M0(2131748124, null)), null);
                yx1Var.G1 = t;
                t.j = 4000;
                t.j();
                yxa.Q(yxa.Y0 - 1);
            }
            uo9 uo9Var = this.c;
            uo9Var.requestLayout();
            this.d.requestLayout();
            uo9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
