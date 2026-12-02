package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class pg9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final stb d;
    public final ap9 e;

    public pg9(e eVar, Context context, stb stbVar, ap9 ap9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = stbVar;
        this.e = ap9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ap9 ap9Var = this.e;
        stb stbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                b41.b0(eVar).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 11), stbVar)).j();
                ol.d3(ap9Var);
                return;
            case 1:
                b41.b0(eVar).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 9), stbVar)).j();
                ol.d3(ap9Var);
                return;
            default:
                b41.b0(eVar).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 14), stbVar)).j();
                ol.d3(ap9Var);
                return;
        }
    }
}
