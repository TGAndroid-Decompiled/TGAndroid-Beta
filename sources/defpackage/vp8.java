package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vp8 implements s96 {
    public final byte a;
    public final zy0 b;

    public vp8(zy0 zy0Var, byte b) {
        this.a = b;
        this.b = zy0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        zy0 zy0Var = this.b;
        switch (b) {
            case 0:
                bq8 bq8Var = (bq8) zy0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(bq8Var.t2);
                cv0 cv0Var = new cv0(bq8Var, (byte) 10);
                e eVar = bq8Var.k2;
                if (eVar != null) {
                    cv0Var.setParentFragment(eVar);
                }
                new yp8(bq8Var, cv0Var, bq8Var.getContext(), bq8Var.H0, arrayList).show();
                return;
            default:
                g9c g9cVar = (g9c) zy0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(g9cVar.b);
                    return;
                }
                return;
        }
    }
}
