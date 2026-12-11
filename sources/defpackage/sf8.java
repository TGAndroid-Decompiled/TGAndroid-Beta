package defpackage;
public final class sf8 extends ro {
    public final byte b;
    public final wf8 c;

    public sf8(wf8 wf8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = wf8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = wf8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        wf8 wf8Var = this.c;
        switch (b) {
            case 0:
                wf8Var.r = f;
                ((wf8) obj).invalidate();
                return;
            default:
                wf8Var.n = f;
                ((wf8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        wf8 wf8Var = this.c;
        switch (b) {
            case 0:
                wf8 wf8Var2 = (wf8) obj;
                return Float.valueOf(wf8Var.r);
            default:
                wf8 wf8Var3 = (wf8) obj;
                return Float.valueOf(wf8Var.n);
        }
    }
}
