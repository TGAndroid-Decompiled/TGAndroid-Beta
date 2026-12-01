package defpackage;

import android.content.Context;
public final class a89 extends sm4 {
    public final f89 V;

    public a89(f89 f89Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.V = f89Var;
    }

    @Override
    public final int getAdditionalHeight() {
        v67 v67Var;
        f89 f89Var = this.V;
        if (!f89Var.I.isEmpty() && (v67Var = f89Var.K) != null) {
            return gl.M(8.0f) + v67Var.getMeasuredHeight();
        }
        return 0;
    }
}
