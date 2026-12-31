package defpackage;
public final class sa3 implements mb6 {
    public final byte a = 0;
    public final dpf b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                dpf dpfVar = this.b;
                ((dl) obj).n(dpfVar);
                int i = dpfVar.a;
                return;
            default:
                ((ll8) obj).e(this.b);
                return;
        }
    }

    public sa3(dpf dpfVar) {
        this.b = dpfVar;
    }
}
