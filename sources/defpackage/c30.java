package defpackage;

import android.widget.FrameLayout;
public final class c30 implements Runnable {
    public final byte a;
    public final e40 b;
    public final jxb c;

    public c30(e40 e40Var, jxb jxbVar, byte b) {
        this.a = b;
        this.b = e40Var;
        this.c = jxbVar;
    }

    @Override
    public final void run() {
        FrameLayout frameLayout;
        wue wueVar;
        byte b = this.a;
        jxb jxbVar = this.c;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) e40Var.b;
                wueVar = e40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) e40Var.b;
                wueVar = e40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) e40Var.b;
                wueVar = e40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) e40Var.b;
                wueVar = e40Var.K0;
                break;
        }
        qp8.v(frameLayout, wueVar, jxbVar, false);
    }
}
