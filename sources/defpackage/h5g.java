package defpackage;

import android.content.Context;
public final class h5g extends x63 {
    public final bu7 b;

    public h5g(bu7 bu7Var) {
        super((byte) 4);
        this.b = bu7Var;
    }

    @Override
    public final Object a(Object obj) {
        nnf k61Var;
        qy5 qy5Var = (qy5) obj;
        Context b = this.b.b();
        xb5.b.getClass();
        if (rc5.a(b) >= 204700000) {
            k61Var = new jve(b, qy5Var);
        } else {
            k61Var = new k61(b, qy5Var);
        }
        return new eog(qy5Var, k61Var, fhh.b());
    }
}
