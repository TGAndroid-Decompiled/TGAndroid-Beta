package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class tdc extends pf9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public tdc(ko0 ko0Var, int i) {
        this.c = ko0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        y1d y1dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (y1dVar = ((hzc) ((ko0) this.c).c).o0) != null) {
                    y1dVar.a();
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
                wdc wdcVar = (wdc) obj;
                kec kecVar = wdcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > am.M(96.0f)) {
                    View findFocus = kecVar.findFocus();
                    if (findFocus == null) {
                        findFocus = kecVar;
                    }
                    am.w1(findFocus);
                }
                if (i2 != 0 && kecVar.c()) {
                    wdcVar.k1 = kecVar.getContentTopOffset();
                    wdcVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                hzc hzcVar = (hzc) ((ko0) obj).c;
                if (i3 == 0) {
                    hzcVar.J0();
                    return;
                } else {
                    recyclerView.post(new nxc(hzcVar, (byte) 9));
                    return;
                }
        }
    }

    public tdc(wdc wdcVar) {
        this.c = wdcVar;
    }
}
