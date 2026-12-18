package defpackage;
public final class vcd implements ey3 {
    public final byte a;
    public final add b;

    public vcd(add addVar, byte b) {
        this.a = b;
        this.b = addVar;
    }

    @Override
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        add addVar = this.b;
        switch (b) {
            case 0:
                addVar.c.setScaleX(f);
                addVar.c.setScaleY(f);
                return;
            default:
                addVar.T = f2;
                return;
        }
    }
}
