package defpackage;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class h19 implements sj6 {
    public final byte a;
    public final KeyEvent.Callback b;

    public h19(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                n19 n19Var = (n19) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(n19Var.w2);
                lx0 lx0Var = new lx0(n19Var, (byte) 10);
                e eVar = n19Var.n2;
                if (eVar != null) {
                    lx0Var.setParentFragment(eVar);
                }
                new k19(n19Var, lx0Var, n19Var.getContext(), n19Var.K0, arrayList).show();
                return;
            case 1:
                q3c q3cVar = (q3c) callback;
                if (clickableSpan instanceof URLSpan) {
                    k31.o(q3cVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    return;
                } else {
                    clickableSpan.onClick(q3cVar.a);
                    return;
                }
            default:
                ync yncVar = (ync) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(yncVar.b);
                    return;
                }
                return;
        }
    }
}
