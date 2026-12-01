package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rp8 implements s96 {
    public final byte a;
    public final zy0 b;

    public rp8(zy0 zy0Var, byte b) {
        this.a = b;
        this.b = zy0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        zy0 zy0Var = this.b;
        switch (b) {
            case 0:
                xp8 xp8Var = (xp8) zy0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(xp8Var.t2);
                cv0 cv0Var = new cv0(xp8Var, (byte) 10);
                e eVar = xp8Var.k2;
                if (eVar != null) {
                    cv0Var.setParentFragment(eVar);
                }
                new up8(xp8Var, cv0Var, xp8Var.getContext(), xp8Var.H0, arrayList).show();
                return;
            default:
                b9c b9cVar = (b9c) zy0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(b9cVar.b);
                    return;
                }
                return;
        }
    }
}
