package defpackage;
public final class eyb extends gyb {
    public final gyb c;
    public final gyb d;
    public final double[] e;
    public final gyb[] f;

    public eyb(gyb gybVar, gyb gybVar2, double[] dArr, gyb[] gybVarArr) {
        this.c = gybVar;
        this.d = gybVar2;
        this.e = dArr;
        this.f = gybVarArr;
    }

    @Override
    public final Object c(s65 s65Var) {
        float f = gyb.f(this.c.c(s65Var), 0.0f);
        gyb gybVar = this.d;
        int i = 0;
        while (true) {
            double[] dArr = this.e;
            if (i >= dArr.length || f < dArr[i]) {
                break;
            }
            gybVar = this.f[i];
            i++;
        }
        return gybVar.c(s65Var);
    }
}
