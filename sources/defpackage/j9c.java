package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class j9c extends kb9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public j9c(bn0 bn0Var, int i) {
        this.c = bn0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        sxc sxcVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (sxcVar = ((zuc) ((bn0) this.c).c).o0) != null) {
                    sxcVar.a();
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
                m9c m9cVar = (m9c) obj;
                aac aacVar = m9cVar.n1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > hl.M(96.0f)) {
                    View findFocus = aacVar.findFocus();
                    if (findFocus == null) {
                        findFocus = aacVar;
                    }
                    hl.u1(findFocus);
                }
                if (i2 != 0 && aacVar.c()) {
                    m9cVar.o1 = aacVar.getContentTopOffset();
                    m9cVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                zuc zucVar = (zuc) ((bn0) obj).c;
                if (i3 == 0) {
                    zucVar.H0();
                    return;
                } else {
                    recyclerView.post(new gtc(zucVar, (byte) 9));
                    return;
                }
        }
    }

    public j9c(m9c m9cVar) {
        this.c = m9cVar;
    }
}
