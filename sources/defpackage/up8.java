package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class up8 implements s96 {
    public final byte a;
    public final zy0 b;

    public up8(zy0 zy0Var, byte b) {
        this.a = b;
        this.b = zy0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        zy0 zy0Var = this.b;
        switch (b) {
            case 0:
                aq8 aq8Var = (aq8) zy0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(aq8Var.t2);
                cv0 cv0Var = new cv0(aq8Var, (byte) 10);
                e eVar = aq8Var.k2;
                if (eVar != null) {
                    cv0Var.setParentFragment(eVar);
                }
                new xp8(aq8Var, cv0Var, aq8Var.getContext(), aq8Var.H0, arrayList).show();
                return;
            default:
                e9c e9cVar = (e9c) zy0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(e9cVar.b);
                    return;
                }
                return;
        }
    }
}
