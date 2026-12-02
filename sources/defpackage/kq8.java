package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class kq8 implements ma6 {
    public final byte a;
    public final lz0 b;

    public kq8(lz0 lz0Var, byte b) {
        this.a = b;
        this.b = lz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        lz0 lz0Var = this.b;
        switch (b) {
            case 0:
                qq8 qq8Var = (qq8) lz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(qq8Var.t2);
                ov0 ov0Var = new ov0(qq8Var, (byte) 10);
                e eVar = qq8Var.k2;
                if (eVar != null) {
                    ov0Var.setParentFragment(eVar);
                }
                new nq8(qq8Var, ov0Var, qq8Var.getContext(), qq8Var.H0, arrayList).show();
                return;
            default:
                z9c z9cVar = (z9c) lz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(z9cVar.b);
                    return;
                }
                return;
        }
    }
}
