package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class vfc extends vg9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public vfc(ko0 ko0Var, int i) {
        this.c = ko0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        e4d e4dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (e4dVar = ((k1d) ((ko0) this.c).c).o0) != null) {
                    e4dVar.a();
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
                yfc yfcVar = (yfc) obj;
                mgc mgcVar = yfcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > bm.M(96.0f)) {
                    View findFocus = mgcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = mgcVar;
                    }
                    bm.w1(findFocus);
                }
                if (i2 != 0 && mgcVar.c()) {
                    yfcVar.k1 = mgcVar.getContentTopOffset();
                    yfcVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                k1d k1dVar = (k1d) ((ko0) obj).c;
                if (i3 == 0) {
                    k1dVar.J0();
                    return;
                } else {
                    recyclerView.post(new rzc(k1dVar, (byte) 9));
                    return;
                }
        }
    }

    public vfc(yfc yfcVar) {
        this.c = yfcVar;
    }
}
