package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class as8 implements cb6 {
    public final byte a;
    public final rz0 b;

    public as8(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                gs8 gs8Var = (gs8) rz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(gs8Var.t2);
                uv0 uv0Var = new uv0(gs8Var, (byte) 10);
                e eVar = gs8Var.k2;
                if (eVar != null) {
                    uv0Var.setParentFragment(eVar);
                }
                new ds8(gs8Var, uv0Var, gs8Var.getContext(), gs8Var.H0, arrayList).show();
                return;
            default:
                tbc tbcVar = (tbc) rz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(tbcVar.b);
                    return;
                }
                return;
        }
    }
}
