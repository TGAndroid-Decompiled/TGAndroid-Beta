package defpackage;

import org.telegram.ui.ActionBar.e;
public final class lgc implements Runnable {
    public final byte a;
    public final qgc b;

    public lgc(qgc qgcVar, byte b) {
        this.a = b;
        this.b = qgcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qgc qgcVar = this.b;
        switch (b) {
            case 0:
                new m09((e) qgcVar, 11, false).show();
                return;
            default:
                qgcVar.e.requestFocus();
                cm.H3(qgcVar.e);
                return;
        }
    }
}
