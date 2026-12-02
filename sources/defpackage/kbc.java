package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kbc extends fd9 {
    public final byte a = 0;
    public int b;
    public final Object c;

    public kbc(yn0 yn0Var, int i) {
        this.c = yn0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        tzc tzcVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (tzcVar = ((ywc) ((yn0) this.c).c).o0) != null) {
                    tzcVar.a();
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
                nbc nbcVar = (nbc) obj;
                bcc bccVar = nbcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > ol.M(96.0f)) {
                    View findFocus = bccVar.findFocus();
                    if (findFocus == null) {
                        findFocus = bccVar;
                    }
                    ol.u1(findFocus);
                }
                if (i2 != 0 && bccVar.c()) {
                    nbcVar.k1 = bccVar.getContentTopOffset();
                    nbcVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                ywc ywcVar = (ywc) ((yn0) obj).c;
                if (i3 == 0) {
                    ywcVar.I0();
                    return;
                } else {
                    recyclerView.post(new gvc(ywcVar, (byte) 9));
                    return;
                }
        }
    }

    public kbc(nbc nbcVar) {
        this.c = nbcVar;
    }
}
