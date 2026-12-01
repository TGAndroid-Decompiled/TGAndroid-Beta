package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class lac extends lc9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public lac(mn0 mn0Var, int i) {
        this.c = mn0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        tyc tycVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (tycVar = ((zvc) ((mn0) this.c).c).o0) != null) {
                    tycVar.a();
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
                oac oacVar = (oac) obj;
                cbc cbcVar = oacVar.j1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > gl.M(96.0f)) {
                    View findFocus = cbcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = cbcVar;
                    }
                    gl.u1(findFocus);
                }
                if (i2 != 0 && cbcVar.c()) {
                    oacVar.k1 = cbcVar.getContentTopOffset();
                    oacVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                zvc zvcVar = (zvc) ((mn0) obj).c;
                if (i3 == 0) {
                    zvcVar.H0();
                    return;
                } else {
                    recyclerView.post(new guc(zvcVar, (byte) 9));
                    return;
                }
        }
    }

    public lac(oac oacVar) {
        this.c = oacVar;
    }
}
