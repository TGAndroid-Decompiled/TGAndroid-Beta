package defpackage;
public final class u5d implements Runnable {
    public final byte a;
    public final su b;

    public u5d(su suVar, byte b) {
        this.a = b;
        this.b = suVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        su suVar = this.b;
        switch (b) {
            case 0:
                boolean z = suVar.a0;
                gu0 gu0Var = suVar.c0;
                if (z) {
                    gu0Var.requestFocus();
                    am.H3(gu0Var);
                    return;
                }
                gu0Var.clearFocus();
                am.w1(gu0Var);
                return;
            default:
                suVar.B0 = true;
                if (suVar.getParent() != null) {
                    suVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    suVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
