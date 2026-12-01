package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class rac extends pc9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public rac(mn0 mn0Var, int i) {
        this.c = mn0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yyc yycVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (yycVar = ((dwc) ((mn0) this.c).c).o0) != null) {
                    yycVar.a();
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                uac uacVar = (uac) obj;
                ibc ibcVar = uacVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > gl.M(96.0f)) {
                    View findFocus = ibcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = ibcVar;
                    }
                    gl.u1(findFocus);
                }
                if (i2 != 0 && ibcVar.c()) {
                    uacVar.k1 = ibcVar.getContentTopOffset();
                    uacVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                dwc dwcVar = (dwc) ((mn0) obj).c;
                if (i3 == 0) {
                    dwcVar.I0();
                    return;
                } else {
                    recyclerView.post(new luc(dwcVar, (byte) 9));
                    return;
                }
        }
    }

    public rac(uac uacVar) {
        this.c = uacVar;
    }
}
