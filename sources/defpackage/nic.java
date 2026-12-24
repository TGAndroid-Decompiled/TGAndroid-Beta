package defpackage;
public final class nic implements nya {
    public int a;
    public boolean b;
    public final oic c;

    public nic(oic oicVar) {
        this.c = oicVar;
    }

    @Override
    public final void L(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > bm.M(20.0f)) {
                oic oicVar = this.c;
                if (!oicVar.V) {
                    oicVar.f0.p0 = false;
                    oicVar.V = true;
                }
            }
        }
    }
}
