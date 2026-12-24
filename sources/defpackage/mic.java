package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mic extends si9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public mic(io0 io0Var, int i) {
        this.c = io0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        m7d m7dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (m7dVar = ((s4d) ((io0) this.c).c).o0) != null) {
                    m7dVar.a();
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
                pic picVar = (pic) obj;
                djc djcVar = picVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > bm.M(96.0f)) {
                    View findFocus = djcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = djcVar;
                    }
                    bm.x1(findFocus);
                }
                if (i2 != 0 && djcVar.c()) {
                    picVar.k1 = djcVar.getContentTopOffset();
                    picVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                s4d s4dVar = (s4d) ((io0) obj).c;
                if (i3 == 0) {
                    s4dVar.J0();
                    return;
                } else {
                    recyclerView.post(new a3d(s4dVar, (byte) 9));
                    return;
                }
        }
    }

    public mic(pic picVar) {
        this.c = picVar;
    }
}
