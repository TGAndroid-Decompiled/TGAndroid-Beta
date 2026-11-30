package defpackage;
public final class d12 extends rn {
    public final byte b;
    public final s12 c;

    public d12(s12 s12Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = s12Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = s12Var;
                return;
        }
    }

    @Override
    public final void b(java.lang.Object r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d12.b(java.lang.Object, float):void");
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                k12 k12Var = (k12) obj;
                return Float.valueOf(this.c.X1);
            default:
                s12 s12Var = (s12) obj;
                return Float.valueOf(0.0f);
        }
    }
}
