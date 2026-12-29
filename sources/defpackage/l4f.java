package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class l4f extends sh9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public l4f(ap0 ap0Var, int i) {
        this.c = ap0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        quf qufVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (qufVar = ((wrf) ((ap0) this.c).c).r0) != null) {
                    qufVar.a();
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
                o4f o4fVar = (o4f) obj;
                y4f y4fVar = o4fVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > nm.M(96.0f)) {
                    View findFocus = y4fVar.findFocus();
                    if (findFocus == null) {
                        findFocus = y4fVar;
                    }
                    nm.x1(findFocus);
                }
                if (i2 != 0 && y4fVar.c()) {
                    o4fVar.n1 = y4fVar.getContentTopOffset();
                    o4fVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                wrf wrfVar = (wrf) ((ap0) obj).c;
                if (i3 == 0) {
                    wrfVar.S0();
                    return;
                } else {
                    recyclerView.post(new eqf(wrfVar, (byte) 9));
                    return;
                }
        }
    }

    public l4f(o4f o4fVar) {
        this.c = o4fVar;
    }
}
