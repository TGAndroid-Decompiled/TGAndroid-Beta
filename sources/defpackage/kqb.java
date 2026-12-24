package defpackage;
public final class kqb extends mqb {
    public final mqb c;
    public final mqb d;
    public final double[] e;
    public final mqb[] f;

    public kqb(mqb mqbVar, mqb mqbVar2, double[] dArr, mqb[] mqbVarArr) {
        this.c = mqbVar;
        this.d = mqbVar2;
        this.e = dArr;
        this.f = mqbVarArr;
    }

    @Override
    public final Object c(r15 r15Var) {
        float f = mqb.f(this.c.c(r15Var), 0.0f);
        mqb mqbVar = this.d;
        int i = 0;
        while (true) {
            double[] dArr = this.e;
            if (i >= dArr.length || f < dArr[i]) {
                break;
            }
            mqbVar = this.f[i];
            i++;
        }
        return mqbVar.c(r15Var);
    }
}
