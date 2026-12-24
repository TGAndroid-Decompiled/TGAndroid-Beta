package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class gkc extends lp9 {
    public final byte a;
    public final qkc b;

    public gkc(qkc qkcVar, byte b) {
        this.a = b;
        this.b = qkcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qx3 qx3Var;
        byte b = this.a;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                qkcVar.H0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (qx3Var = qkcVar.l1) != null) {
                    qx3Var.f(i, i2);
                    qkcVar.G0();
                    return;
                }
                return;
        }
    }
}
