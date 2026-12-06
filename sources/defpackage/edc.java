package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class edc extends ue9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public edc(eo0 eo0Var, int i) {
        this.c = eo0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        o1d o1dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (o1dVar = ((wyc) ((eo0) this.c).c).o0) != null) {
                    o1dVar.a();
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
                hdc hdcVar = (hdc) obj;
                vdc vdcVar = hdcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > ul.M(96.0f)) {
                    View findFocus = vdcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = vdcVar;
                    }
                    ul.v1(findFocus);
                }
                if (i2 != 0 && vdcVar.c()) {
                    hdcVar.k1 = vdcVar.getContentTopOffset();
                    hdcVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                wyc wycVar = (wyc) ((eo0) obj).c;
                if (i3 == 0) {
                    wycVar.I0();
                    return;
                } else {
                    recyclerView.post(new dxc(wycVar, (byte) 9));
                    return;
                }
        }
    }

    public edc(hdc hdcVar) {
        this.c = hdcVar;
    }
}
