package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class jpc extends lo9 {
    public final byte a = 0;
    public int b;
    public final Object c;

    public jpc(zp0 zp0Var, int i) {
        this.c = zp0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ufd ufdVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (ufdVar = ((ycd) ((zp0) this.c).c).r0) != null) {
                    ufdVar.a();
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
                mpc mpcVar = (mpc) obj;
                aqc aqcVar = mpcVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > cn.M(96.0f)) {
                    View findFocus = aqcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = aqcVar;
                    }
                    cn.x1(findFocus);
                }
                if (i2 != 0 && aqcVar.c()) {
                    mpcVar.n1 = aqcVar.getContentTopOffset();
                    mpcVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                ycd ycdVar = (ycd) ((zp0) obj).c;
                if (i3 == 0) {
                    ycdVar.S0();
                    return;
                } else {
                    recyclerView.post(new gbd(ycdVar, (byte) 9));
                    return;
                }
        }
    }

    public jpc(mpc mpcVar) {
        this.c = mpcVar;
    }
}
