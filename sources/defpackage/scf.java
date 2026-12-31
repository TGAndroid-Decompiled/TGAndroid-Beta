package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class scf extends hc9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public scf(to0 to0Var, int i) {
        this.c = to0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        o2g o2gVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (o2gVar = ((wzf) ((to0) this.c).c).r0) != null) {
                    o2gVar.a();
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
                vcf vcfVar = (vcf) obj;
                edf edfVar = vcfVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > pm.M(96.0f)) {
                    View findFocus = edfVar.findFocus();
                    if (findFocus == null) {
                        findFocus = edfVar;
                    }
                    pm.x1(findFocus);
                }
                if (i2 != 0 && edfVar.c()) {
                    vcfVar.n1 = edfVar.getContentTopOffset();
                    vcfVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                wzf wzfVar = (wzf) ((to0) obj).c;
                if (i3 == 0) {
                    wzfVar.S0();
                    return;
                } else {
                    recyclerView.post(new hyf(wzfVar, (byte) 9));
                    return;
                }
        }
    }

    public scf(vcf vcfVar) {
        this.c = vcfVar;
    }
}
