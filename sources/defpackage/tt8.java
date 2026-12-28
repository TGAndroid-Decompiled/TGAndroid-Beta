package defpackage;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class tt8 implements jd6 {
    public final byte a;
    public final KeyEvent.Callback b;

    public tt8(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                xt8 xt8Var = (xt8) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(xt8Var.w2);
                hw0 hw0Var = new hw0(xt8Var, (byte) 10);
                e eVar = xt8Var.n2;
                if (eVar != null) {
                    hw0Var.setParentFragment(eVar);
                }
                new wq1(xt8Var, hw0Var, xt8Var.getContext(), xt8Var.K0, arrayList, (byte) 2).show();
                return;
            case 1:
                nfe nfeVar = (nfe) callback;
                if (clickableSpan instanceof URLSpan) {
                    e21.o(nfeVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    return;
                } else {
                    clickableSpan.onClick(nfeVar.a);
                    return;
                }
            default:
                ize izeVar = (ize) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(izeVar.b);
                    return;
                }
                return;
        }
    }
}
