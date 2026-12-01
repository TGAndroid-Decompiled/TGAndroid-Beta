package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class um8 implements View.OnClickListener {
    public final k97 a;
    public final ov1 b;
    public final tb9 c;
    public final LinearLayout d;
    public final ix5 e;
    public final ix5 f;
    public final zm8 h;

    public um8(zm8 zm8Var, k97 k97Var, ov1 ov1Var, tb9 tb9Var, LinearLayout linearLayout, ix5 ix5Var, ix5 ix5Var2) {
        this.h = zm8Var;
        this.a = k97Var;
        this.b = ov1Var;
        this.c = tb9Var;
        this.d = linearLayout;
        this.e = ix5Var;
        this.f = ix5Var2;
    }

    @Override
    public final void onClick(View view) {
        k97 k97Var = this.a;
        ArrayList arrayList = k97Var.b;
        ArrayList arrayList2 = k97Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            zm8 zm8Var = this.h;
            ov1 ov1Var = this.b;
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
                ov1Var.presentFragment(new ProfileActivity(bundle, null));
                zm8Var.b(false);
                return;
            }
            if (vja.Y0 > 0 && ov1Var.m1.getKeyboardHeight() < gl.M(20.0f)) {
                h31 t = new p31(a21.a(zm8Var.getContext()), zm8Var.b).t(gl.T2(ve6.M0(2131748234, null)), null);
                ov1Var.C1 = t;
                t.j = 4000;
                t.j();
                vja.P(vja.Y0 - 1);
            }
            tb9 tb9Var = this.c;
            tb9Var.requestLayout();
            this.d.requestLayout();
            tb9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
