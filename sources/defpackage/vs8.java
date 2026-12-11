package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vs8 implements gc6 {
    public final byte a;
    public final wz0 b;

    public vs8(wz0 wz0Var, byte b) {
        this.a = b;
        this.b = wz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        wz0 wz0Var = this.b;
        switch (b) {
            case 0:
                bt8 bt8Var = (bt8) wz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(bt8Var.t2);
                zv0 zv0Var = new zv0(bt8Var, (byte) 10);
                e eVar = bt8Var.k2;
                if (eVar != null) {
                    zv0Var.setParentFragment(eVar);
                }
                new ys8(bt8Var, zv0Var, bt8Var.getContext(), bt8Var.H0, arrayList).show();
                return;
            default:
                hcc hccVar = (hcc) wz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(hccVar.b);
                    return;
                }
                return;
        }
    }
}
