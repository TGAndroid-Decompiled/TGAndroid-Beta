package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class pg9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final stb d;
    public final zo9 e;

    public pg9(e eVar, Context context, stb stbVar, zo9 zo9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = stbVar;
        this.e = zo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zo9 zo9Var = this.e;
        stb stbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                c41.b0(eVar).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 11), stbVar)).j();
                pl.e3(zo9Var);
                return;
            case 1:
                c41.b0(eVar).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 9), stbVar)).j();
                pl.e3(zo9Var);
                return;
            default:
                c41.b0(eVar).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 14), stbVar)).j();
                pl.e3(zo9Var);
                return;
        }
    }
}
