package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class tx8 implements View.OnClickListener {
    public final di7 a;
    public final zw1 b;
    public final bn9 c;
    public final LinearLayout d;
    public final y56 e;
    public final y56 f;
    public final xx8 h;

    public tx8(xx8 xx8Var, di7 di7Var, zw1 zw1Var, bn9 bn9Var, LinearLayout linearLayout, y56 y56Var, y56 y56Var2) {
        this.h = xx8Var;
        this.a = di7Var;
        this.b = zw1Var;
        this.c = bn9Var;
        this.d = linearLayout;
        this.e = y56Var;
        this.f = y56Var2;
    }

    @Override
    public final void onClick(View view) {
        di7 di7Var = this.a;
        ArrayList arrayList = di7Var.b;
        ArrayList arrayList2 = di7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            xx8 xx8Var = this.h;
            zw1 zw1Var = this.b;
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
                zw1Var.presentFragment(new ProfileActivity(bundle, null));
                xx8Var.b(false);
                return;
            }
            if (hwa.Y0 > 0 && zw1Var.p1.getKeyboardHeight() < cm.M(20.0f)) {
                w41 t = new d51(p31.a(xx8Var.getContext()), xx8Var.b).t(cm.V2(on6.M0(2131748170, null)), null);
                zw1Var.F1 = t;
                t.j = 4000;
                t.j();
                hwa.O(hwa.Y0 - 1);
            }
            bn9 bn9Var = this.c;
            bn9Var.requestLayout();
            this.d.requestLayout();
            bn9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
