package defpackage;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class sv8 implements td6 {
    public final byte a;
    public final KeyEvent.Callback b;

    public sv8(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                yv8 yv8Var = (yv8) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(yv8Var.t2);
                vv0 vv0Var = new vv0(yv8Var, (byte) 10);
                e eVar = yv8Var.k2;
                if (eVar != null) {
                    vv0Var.setParentFragment(eVar);
                }
                new vv8(yv8Var, vv0Var, yv8Var.getContext(), yv8Var.H0, arrayList).show();
                return;
            case 1:
                cxb cxbVar = (cxb) callback;
                if (clickableSpan instanceof URLSpan) {
                    s11.o(cxbVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    return;
                } else {
                    clickableSpan.onClick(cxbVar.a);
                    return;
                }
            default:
                ahc ahcVar = (ahc) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(ahcVar.b);
                    return;
                }
                return;
        }
    }
}
