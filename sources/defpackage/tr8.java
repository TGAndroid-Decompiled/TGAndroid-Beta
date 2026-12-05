package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class tr8 implements xa6 {
    public final byte a;
    public final mz0 b;

    public tr8(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                zr8 zr8Var = (zr8) mz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(zr8Var.t2);
                pv0 pv0Var = new pv0(zr8Var, (byte) 10);
                e eVar = zr8Var.k2;
                if (eVar != null) {
                    pv0Var.setParentFragment(eVar);
                }
                new wr8(zr8Var, pv0Var, zr8Var.getContext(), zr8Var.H0, arrayList).show();
                return;
            default:
                nbc nbcVar = (nbc) mz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(nbcVar.b);
                    return;
                }
                return;
        }
    }
}
