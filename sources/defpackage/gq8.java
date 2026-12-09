package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class gq8 implements View.OnClickListener {
    public final zb7 a;
    public final kw1 b;
    public final hf9 c;
    public final LinearLayout d;
    public final wz5 e;
    public final wz5 f;
    public final kq8 h;

    public gq8(kq8 kq8Var, zb7 zb7Var, kw1 kw1Var, hf9 hf9Var, LinearLayout linearLayout, wz5 wz5Var, wz5 wz5Var2) {
        this.h = kq8Var;
        this.a = zb7Var;
        this.b = kw1Var;
        this.c = hf9Var;
        this.d = linearLayout;
        this.e = wz5Var;
        this.f = wz5Var2;
    }

    @Override
    public final void onClick(View view) {
        zb7 zb7Var = this.a;
        ArrayList arrayList = zb7Var.b;
        ArrayList arrayList2 = zb7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            kq8 kq8Var = this.h;
            kw1 kw1Var = this.b;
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
                kw1Var.presentFragment(new ProfileActivity(bundle, null));
                kq8Var.b(false);
                return;
            }
            if (bna.X0 > 0 && kw1Var.m1.getKeyboardHeight() < bm.M(20.0f)) {
                e41 t = new m41(x21.a(kq8Var.getContext()), kq8Var.b).t(bm.V2(kh6.M0(2131748223, null)), null);
                kw1Var.C1 = t;
                t.j = 4000;
                t.j();
                bna.O(bna.X0 - 1);
            }
            hf9 hf9Var = this.c;
            hf9Var.requestLayout();
            this.d.requestLayout();
            hf9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
