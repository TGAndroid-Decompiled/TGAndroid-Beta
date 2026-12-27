package defpackage;

import org.telegram.ui.ActionBar.e;
public final class u1e implements Runnable {
    public final byte a;
    public final a2e b;

    public u1e(a2e a2eVar, byte b) {
        this.a = b;
        this.b = a2eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a2e a2eVar = this.b;
        switch (b) {
            case 0:
                new w19((e) a2eVar, 11, false).show();
                return;
            default:
                a2eVar.e.requestFocus();
                an.J3(a2eVar.e);
                return;
        }
    }
}
