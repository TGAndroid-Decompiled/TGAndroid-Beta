package defpackage;

import android.view.View;
public final class gz9 implements Runnable {
    public final byte a;
    public final b0a b;
    public final nn0 c;

    public gz9(b0a b0aVar, nn0 nn0Var, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = nn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nn0 nn0Var = this.c;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                View K1 = b0aVar.K1(nn0Var);
                if (K1 instanceof w3a) {
                    w3a w3aVar = (w3a) K1;
                    w3aVar.A();
                    w3aVar.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                b0aVar.h3(nn0Var);
                return;
            case 2:
                b0aVar.h3(nn0Var);
                return;
            case 3:
                b0aVar.i3(nn0Var);
                return;
            case 4:
                b0aVar.h3(nn0Var);
                return;
            default:
                b0aVar.h3(nn0Var);
                return;
        }
    }
}
