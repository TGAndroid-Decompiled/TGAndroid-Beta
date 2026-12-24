package defpackage;

import org.telegram.tgnet.RequestTimeDelegate;
public final class mmd implements RequestTimeDelegate {
    public final omd a;
    public final nmd b;

    public mmd(omd omdVar, nmd nmdVar) {
        this.a = omdVar;
        this.b = nmdVar;
    }

    @Override
    public final void run(long j) {
        cn.g3(new wya(this.a, this.b, j, (byte) 20));
    }
}
