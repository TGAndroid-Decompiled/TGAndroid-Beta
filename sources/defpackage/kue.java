package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class kue extends ag9 {
    public final byte a;
    public final uue b;

    public kue(uue uueVar, byte b) {
        this.a = b;
        this.b = uueVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        iu3 iu3Var;
        byte b = this.a;
        uue uueVar = this.b;
        switch (b) {
            case 0:
                uueVar.H0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (iu3Var = uueVar.l1) != null) {
                    iu3Var.f(i, i2);
                    uueVar.G0();
                    return;
                }
                return;
        }
    }
}
