package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class moc extends sn9 {
    public final byte a = 1;
    public int b;
    public final Object c;

    public moc(ap0 ap0Var, int i) {
        this.c = ap0Var;
        this.b = i;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ped pedVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    return;
                }
                return;
            default:
                if (i == 1 && (pedVar = ((vbd) ((ap0) this.c).c).r0) != null) {
                    pedVar.a();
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
                qoc qocVar = (qoc) obj;
                epc epcVar = qocVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > cm.M(96.0f)) {
                    View findFocus = epcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = epcVar;
                    }
                    cm.w1(findFocus);
                }
                if (i2 != 0 && epcVar.c()) {
                    qocVar.n1 = epcVar.getContentTopOffset();
                    qocVar.b.invalidate();
                    return;
                }
                return;
            default:
                int i3 = this.b;
                vbd vbdVar = (vbd) ((ap0) obj).c;
                if (i3 == 0) {
                    vbdVar.Q0();
                    return;
                } else {
                    recyclerView.post(new dad(vbdVar, (byte) 9));
                    return;
                }
        }
    }

    public moc(qoc qocVar) {
        this.c = qocVar;
    }
}
