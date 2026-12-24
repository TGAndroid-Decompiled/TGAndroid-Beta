package defpackage;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class g29 implements uj6 {
    public final byte a;
    public final KeyEvent.Callback b;

    public g29(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                n29 n29Var = (n29) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(n29Var.w2);
                mx0 mx0Var = new mx0(n29Var, (byte) 10);
                e eVar = n29Var.n2;
                if (eVar != null) {
                    mx0Var.setParentFragment(eVar);
                }
                new k29(n29Var, mx0Var, n29Var.getContext(), n29Var.K0, arrayList).show();
                return;
            case 1:
                w4c w4cVar = (w4c) callback;
                if (clickableSpan instanceof URLSpan) {
                    m31.o(w4cVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    return;
                } else {
                    clickableSpan.onClick(w4cVar.a);
                    return;
                }
            default:
                gpc gpcVar = (gpc) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(gpcVar.b);
                    return;
                }
                return;
        }
    }
}
