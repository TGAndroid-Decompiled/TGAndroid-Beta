package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ss8 implements View.OnClickListener {
    public final pd7 a;
    public final zv1 b;
    public final bi9 c;
    public final LinearLayout d;
    public final g16 e;
    public final g16 f;
    public final ws8 h;

    public ss8(ws8 ws8Var, pd7 pd7Var, zv1 zv1Var, bi9 bi9Var, LinearLayout linearLayout, g16 g16Var, g16 g16Var2) {
        this.h = ws8Var;
        this.a = pd7Var;
        this.b = zv1Var;
        this.c = bi9Var;
        this.d = linearLayout;
        this.e = g16Var;
        this.f = g16Var2;
    }

    @Override
    public final void onClick(View view) {
        pd7 pd7Var = this.a;
        ArrayList arrayList = pd7Var.b;
        ArrayList arrayList2 = pd7Var.c;
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            ws8 ws8Var = this.h;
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
                ws8Var.b(false);
                return;
            }
            if (hqa.Z0 > 0 && zv1Var.n1.getKeyboardHeight() < bm.M(20.0f)) {
                b41 t = new j41(u21.a(ws8Var.getContext()), ws8Var.b).t(bm.W2(wi6.M0(2131748157, null)), null);
                zv1Var.D1 = t;
                t.j = 4000;
                t.j();
                hqa.Q(hqa.Z0 - 1);
            }
            bi9 bi9Var = this.c;
            bi9Var.requestLayout();
            this.d.requestLayout();
            bi9Var.getAdapter().f();
            this.e.N(this.f);
        }
    }
}
