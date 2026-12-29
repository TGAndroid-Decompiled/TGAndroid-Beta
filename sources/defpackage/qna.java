package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class qna extends sh9 {
    public final byte a;
    public final noa b;

    public qna(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t31 t31Var;
        byte b = this.a;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    noaVar.Q0();
                    noaVar.k2 = noaVar.j2;
                }
                o41 o41Var = o41.x;
                if (o41Var != null && (t31Var = o41Var.e) != null && (t31Var.getParent() instanceof View) && ((View) o41.x.e.getParent()).getParent() == noaVar.v1) {
                    o41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    noaVar.Q0();
                    noaVar.k2 = noaVar.j2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    noaVar.Q0();
                    noaVar.k2 = noaVar.j2;
                    return;
                }
                return;
        }
    }
}
