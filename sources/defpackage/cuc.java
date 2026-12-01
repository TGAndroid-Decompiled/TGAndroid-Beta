package defpackage;

import android.view.View;
public final class cuc implements yt3 {
    public final byte a;
    public final iuc b;

    public cuc(iuc iucVar, byte b) {
        this.a = b;
        this.b = iucVar;
    }

    @Override
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        iuc iucVar = this.b;
        switch (b) {
            case 0:
                iucVar.C = f;
                iucVar.a.invalidate();
                return;
            case 1:
                iucVar.c0 = f;
                rl1 rl1Var = iucVar.a;
                rl1Var.invalidate();
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                iucVar.a0 = f;
                rl1 rl1Var2 = iucVar.a;
                rl1Var2.invalidate();
                if (rl1Var2.getParent() instanceof View) {
                    ((View) rl1Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
