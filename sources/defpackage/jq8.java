package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class jq8 implements la6 {
    public final byte a;
    public final lz0 b;

    public jq8(lz0 lz0Var, byte b) {
        this.a = b;
        this.b = lz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        lz0 lz0Var = this.b;
        switch (b) {
            case 0:
                pq8 pq8Var = (pq8) lz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(pq8Var.t2);
                ov0 ov0Var = new ov0(pq8Var, (byte) 10);
                e eVar = pq8Var.k2;
                if (eVar != null) {
                    ov0Var.setParentFragment(eVar);
                }
                new mq8(pq8Var, ov0Var, pq8Var.getContext(), pq8Var.H0, arrayList).show();
                return;
            default:
                y9c y9cVar = (y9c) lz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(y9cVar.b);
                    return;
                }
                return;
        }
    }
}
