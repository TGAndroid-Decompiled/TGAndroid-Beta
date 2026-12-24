package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mwa extends lp9 {
    public final byte a;
    public final jxa b;

    public mwa(jxa jxaVar, byte b) {
        this.a = b;
        this.b = jxaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a51 a51Var;
        byte b = this.a;
        jxa jxaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    jxaVar.Q0();
                    jxaVar.k2 = jxaVar.j2;
                }
                w51 w51Var = w51.x;
                if (w51Var != null && (a51Var = w51Var.e) != null && (a51Var.getParent() instanceof View) && ((View) w51.x.e.getParent()).getParent() == jxaVar.v1) {
                    w51.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    jxaVar.Q0();
                    jxaVar.k2 = jxaVar.j2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    jxaVar.Q0();
                    jxaVar.k2 = jxaVar.j2;
                    return;
                }
                return;
        }
    }
}
