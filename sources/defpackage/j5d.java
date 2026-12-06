package defpackage;
public final class j5d implements Runnable {
    public final byte a;
    public final ou b;

    public j5d(ou ouVar, byte b) {
        this.a = b;
        this.b = ouVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ou ouVar = this.b;
        switch (b) {
            case 0:
                boolean z = ouVar.a0;
                bu0 bu0Var = ouVar.c0;
                if (z) {
                    bu0Var.requestFocus();
                    ul.G3(bu0Var);
                    return;
                }
                bu0Var.clearFocus();
                ul.v1(bu0Var);
                return;
            default:
                ouVar.B0 = true;
                if (ouVar.getParent() != null) {
                    ouVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    ouVar.performHapticFeedback(0, 1);
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
