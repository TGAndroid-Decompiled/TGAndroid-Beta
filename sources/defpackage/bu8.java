package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class bu8 implements hd6 {
    public final byte a;
    public final wz0 b;

    public bu8(wz0 wz0Var, byte b) {
        this.a = b;
        this.b = wz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        wz0 wz0Var = this.b;
        switch (b) {
            case 0:
                hu8 hu8Var = (hu8) wz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(hu8Var.t2);
                zv0 zv0Var = new zv0(hu8Var, (byte) 10);
                e eVar = hu8Var.k2;
                if (eVar != null) {
                    zv0Var.setParentFragment(eVar);
                }
                new eu8(hu8Var, zv0Var, hu8Var.getContext(), hu8Var.H0, arrayList).show();
                return;
            default:
                lec lecVar = (lec) wz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(lecVar.b);
                    return;
                }
                return;
        }
    }
}
