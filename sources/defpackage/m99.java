package defpackage;
public final class m99 implements Runnable {
    public final byte a;
    public final aa9 b;
    public final int c;

    public m99(aa9 aa9Var, int i, byte b) {
        this.a = b;
        this.b = aa9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        aa9 aa9Var = this.b;
        switch (b) {
            case 0:
                aa9Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = aa9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}
