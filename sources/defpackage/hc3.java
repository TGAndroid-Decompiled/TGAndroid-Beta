package defpackage;
public final class hc3 implements af6 {
    public final byte a = 1;
    public final ahf b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ahf ahfVar = this.b;
                ((bl) obj).n(ahfVar);
                int i = ahfVar.a;
                return;
            default:
                ((fq8) obj).e(this.b);
                return;
        }
    }

    public hc3(ahf ahfVar) {
        this.b = ahfVar;
    }
}
