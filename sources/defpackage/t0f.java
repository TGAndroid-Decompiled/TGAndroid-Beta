package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class t0f extends ag9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public t0f(ap0 ap0Var, int i) {
        this.c = ap0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        xqf xqfVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (xqfVar = ((cof) ((ap0) this.c).c).r0) != null) {
                    xqfVar.a();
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
                w0f w0fVar = (w0f) obj;
                g1f g1fVar = w0fVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > nm.M(96.0f)) {
                    View findFocus = g1fVar.findFocus();
                    if (findFocus == null) {
                        findFocus = g1fVar;
                    }
                    nm.x1(findFocus);
                }
                if (i2 != 0 && g1fVar.c()) {
                    w0fVar.n1 = g1fVar.getContentTopOffset();
                    w0fVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                cof cofVar = (cof) ((ap0) obj).c;
                if (i3 == 0) {
                    cofVar.S0();
                    return;
                } else {
                    recyclerView.post(new kmf(cofVar, (byte) 9));
                    return;
                }
        }
    }

    public t0f(w0f w0fVar) {
        this.c = w0fVar;
    }
}
