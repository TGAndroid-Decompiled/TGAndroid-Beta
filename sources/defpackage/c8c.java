package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class c8c extends da9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public c8c(bn0 bn0Var, int i) {
        this.c = bn0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        hwc hwcVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (hwcVar = ((otc) ((bn0) this.c).c).j0) != null) {
                    hwcVar.a();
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
                f8c f8cVar = (f8c) obj;
                t8c t8cVar = f8cVar.n1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > gl.M(96.0f)) {
                    View findFocus = t8cVar.findFocus();
                    if (findFocus == null) {
                        findFocus = t8cVar;
                    }
                    gl.u1(findFocus);
                }
                if (i2 != 0 && t8cVar.c()) {
                    f8cVar.o1 = t8cVar.getContentTopOffset();
                    f8cVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                otc otcVar = (otc) ((bn0) obj).c;
                if (i3 == 0) {
                    otcVar.F0();
                    return;
                } else {
                    recyclerView.post(new wrc(otcVar, (byte) 3));
                    return;
                }
        }
    }

    public c8c(f8c f8cVar) {
        this.c = f8cVar;
    }
}
