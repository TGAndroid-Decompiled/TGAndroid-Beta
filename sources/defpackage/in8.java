package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class in8 implements r76 {
    public final byte a;
    public final oy0 b;

    public in8(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                on8 on8Var = (on8) oy0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(on8Var.x2);
                qu0 qu0Var = new qu0(on8Var, (byte) 10);
                e eVar = on8Var.o2;
                if (eVar != null) {
                    qu0Var.setParentFragment(eVar);
                }
                new ln8(on8Var, qu0Var, on8Var.getContext(), on8Var.J0, arrayList).show();
                return;
            default:
                s6c s6cVar = (s6c) oy0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(s6cVar.b);
                    return;
                }
                return;
        }
    }
}
