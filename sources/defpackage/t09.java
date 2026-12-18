package defpackage;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class t09 implements li6 {
    public final byte a;
    public final KeyEvent.Callback b;

    public t09(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                z09 z09Var = (z09) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(z09Var.w2);
                nw0 nw0Var = new nw0(z09Var, (byte) 10);
                e eVar = z09Var.n2;
                if (eVar != null) {
                    nw0Var.setParentFragment(eVar);
                }
                new w09(z09Var, nw0Var, z09Var.getContext(), z09Var.K0, arrayList).show();
                return;
            case 1:
                v2c v2cVar = (v2c) callback;
                if (clickableSpan instanceof URLSpan) {
                    l21.o(v2cVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    return;
                } else {
                    clickableSpan.onClick(v2cVar.a);
                    return;
                }
            default:
                bnc bncVar = (bnc) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(bncVar.b);
                    return;
                }
                return;
        }
    }
}
