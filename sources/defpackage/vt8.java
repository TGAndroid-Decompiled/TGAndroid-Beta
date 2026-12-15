package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vt8 implements cd6 {
    public final byte a;
    public final wz0 b;

    public vt8(wz0 wz0Var, byte b) {
        this.a = b;
        this.b = wz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        wz0 wz0Var = this.b;
        switch (b) {
            case 0:
                bu8 bu8Var = (bu8) wz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(bu8Var.t2);
                zv0 zv0Var = new zv0(bu8Var, (byte) 10);
                e eVar = bu8Var.k2;
                if (eVar != null) {
                    zv0Var.setParentFragment(eVar);
                }
                new yt8(bu8Var, zv0Var, bu8Var.getContext(), bu8Var.H0, arrayList).show();
                return;
            default:
                aec aecVar = (aec) wz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(aecVar.b);
                    return;
                }
                return;
        }
    }
}
