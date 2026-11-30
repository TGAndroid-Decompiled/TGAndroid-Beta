package defpackage;
public final class qc3 implements cib {
    public final byte a;
    public final Object b;

    public qc3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (y07) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    eu9.l(e);
                    return null;
                }
            case 1:
                return (nc3) obj;
            case 2:
                return (ud3) obj;
            case 3:
                return (xc3) obj;
            default:
                return (xt9) obj;
        }
    }
}
