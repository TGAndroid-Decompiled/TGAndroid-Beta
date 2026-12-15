package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mfc extends rg9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public mfc(ko0 ko0Var, int i) {
        this.c = ko0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        s3d s3dVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (s3dVar = ((z0d) ((ko0) this.c).c).o0) != null) {
                    s3dVar.a();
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
                pfc pfcVar = (pfc) obj;
                dgc dgcVar = pfcVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > bm.M(96.0f)) {
                    View findFocus = dgcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = dgcVar;
                    }
                    bm.w1(findFocus);
                }
                if (i2 != 0 && dgcVar.c()) {
                    pfcVar.k1 = dgcVar.getContentTopOffset();
                    pfcVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                z0d z0dVar = (z0d) ((ko0) obj).c;
                if (i3 == 0) {
                    z0dVar.J0();
                    return;
                } else {
                    recyclerView.post(new gzc(z0dVar, (byte) 9));
                    return;
                }
        }
    }

    public mfc(pfc pfcVar) {
        this.c = pfcVar;
    }
}
