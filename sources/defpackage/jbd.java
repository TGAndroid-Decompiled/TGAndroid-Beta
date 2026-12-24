package defpackage;
public final class jbd implements Runnable {
    public final byte a;
    public final tu b;

    public jbd(tu tuVar, byte b) {
        this.a = b;
        this.b = tuVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu tuVar = this.b;
        switch (b) {
            case 0:
                boolean z = tuVar.a0;
                cu0 cu0Var = tuVar.c0;
                if (z) {
                    cu0Var.requestFocus();
                    bm.I3(cu0Var);
                    return;
                }
                cu0Var.clearFocus();
                bm.x1(cu0Var);
                return;
            default:
                tuVar.B0 = true;
                if (tuVar.getParent() != null) {
                    tuVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    tuVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
