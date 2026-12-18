package defpackage;

import android.content.Context;
import android.view.View;
public final class i75 extends pcb {
    public final byte D3 = 1;
    public final k01 E3;

    public i75(u75 u75Var, Context context, int i, long j, f6c f6cVar) {
        super(context, i, j, f6cVar, null);
        this.E3 = u75Var;
    }

    @Override
    public final int I() {
        switch (this.D3) {
            case 1:
                return ((pcb) this.E3).I();
            default:
                return super.I();
        }
    }

    @Override
    public final d51 j() {
        switch (this.D3) {
            case 0:
                u75 u75Var = (u75) this.E3;
                return new d51(u75Var.c, u75Var.K0);
            default:
                return super.j();
        }
    }

    public i75(pcb pcbVar, Context context, int i, long j, f6c f6cVar, View view) {
        super(context, i, j, f6cVar, view);
        this.E3 = pcbVar;
    }
}
