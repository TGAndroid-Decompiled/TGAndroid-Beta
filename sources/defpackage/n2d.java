package defpackage;
public final class n2d implements Runnable {
    public final byte a;
    public final vt b;

    public n2d(vt vtVar, byte b) {
        this.a = b;
        this.b = vtVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vt vtVar = this.b;
        switch (b) {
            case 0:
                boolean z = vtVar.a0;
                jt0 jt0Var = vtVar.c0;
                if (z) {
                    jt0Var.requestFocus();
                    gl.F3(jt0Var);
                    return;
                }
                jt0Var.clearFocus();
                gl.u1(jt0Var);
                return;
            default:
                vtVar.B0 = true;
                if (vtVar.getParent() != null) {
                    vtVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    vtVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
