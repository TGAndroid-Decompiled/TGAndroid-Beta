package defpackage;

import android.text.style.ClickableSpan;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ft8 implements hc6 {
    public final byte a;
    public final wz0 b;

    public ft8(wz0 wz0Var, byte b) {
        this.a = b;
        this.b = wz0Var;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        wz0 wz0Var = this.b;
        switch (b) {
            case 0:
                lt8 lt8Var = (lt8) wz0Var;
                ArrayList arrayList = new ArrayList();
                arrayList.add(lt8Var.t2);
                zv0 zv0Var = new zv0(lt8Var, (byte) 10);
                e eVar = lt8Var.k2;
                if (eVar != null) {
                    zv0Var.setParentFragment(eVar);
                }
                new it8(lt8Var, zv0Var, lt8Var.getContext(), lt8Var.H0, arrayList).show();
                return;
            default:
                ncc nccVar = (ncc) wz0Var;
                if (clickableSpan != null) {
                    clickableSpan.onClick(nccVar.b);
                    return;
                }
                return;
        }
    }
}
