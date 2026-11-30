package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class qo8 implements u86 {
    public final byte a;
    public final oy0 b;

    public qo8(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                wo8 wo8Var = (wo8) oy0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(wo8Var.x2);
                qu0 qu0Var = new qu0(wo8Var, (byte) 10);
                e eVar = wo8Var.o2;
                if (eVar != null) {
                    qu0Var.setParentFragment(eVar);
                }
                new to8(wo8Var, qu0Var, wo8Var.getContext(), wo8Var.J0, arrayList).show();
                return;
            default:
                z7c z7cVar = (z7c) oy0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(z7cVar.b);
                    return;
                }
                return;
        }
    }
}
