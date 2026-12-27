package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class nd8 extends zr9 {
    public final qub I;

    public nd8(qub qubVar, Context context, ce8 ce8Var, Bitmap bitmap, Bitmap bitmap2, po0 po0Var) {
        super(context, ce8Var, bitmap, bitmap2, po0Var);
        this.I = qubVar;
    }

    @Override
    public final void g(p31 p31Var) {
        int indexOf = p31.a.indexOf(p31Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        qub qubVar = this.I;
        qubVar.O0.b(indexOf);
        qubVar.s(p31Var);
    }
}
