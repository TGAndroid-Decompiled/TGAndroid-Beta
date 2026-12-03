package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class og9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final rtb d;
    public final zo9 e;

    public og9(e eVar, Context context, rtb rtbVar, zo9 zo9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = rtbVar;
        this.e = zo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zo9 zo9Var = this.e;
        rtb rtbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                b41.b0(eVar).c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 11), rtbVar)).j();
                ol.d3(zo9Var);
                return;
            case 1:
                b41.b0(eVar).c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 9), rtbVar)).j();
                ol.d3(zo9Var);
                return;
            default:
                b41.b0(eVar).c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 14), rtbVar)).j();
                ol.d3(zo9Var);
                return;
        }
    }
}
