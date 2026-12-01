package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class vf9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final vsb d;
    public final fq9 e;

    public vf9(e eVar, Context context, vsb vsbVar, fq9 fq9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = vsbVar;
        this.e = fq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fq9 fq9Var = this.e;
        vsb vsbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 11), vsbVar)).j();
                gl.d3(fq9Var);
                return;
            case 1:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 9), vsbVar)).j();
                gl.d3(fq9Var);
                return;
            default:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 14), vsbVar)).j();
                gl.d3(fq9Var);
                return;
        }
    }
}
