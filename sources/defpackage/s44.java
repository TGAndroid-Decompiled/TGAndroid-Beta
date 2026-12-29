package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class s44 implements View.OnClickListener {
    public final boolean[] a;
    public final j75 b;
    public final g6 c;

    public s44(g6 g6Var, boolean[] zArr, j75 j75Var) {
        this.c = g6Var;
        this.a = zArr;
        this.b = j75Var;
    }

    @Override
    public final void onClick(View view) {
        v44 v44Var = (v44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ze[] zeVarArr = {new ze(3, null, v44Var.J.getContext())};
        ?? tLMethod = new TLMethod();
        u54 u54Var = v44Var.J;
        String str = v44Var.x;
        if (str == null) {
            str = u54Var.a1[0];
        }
        tLMethod.lang_code = str;
        nm.i3(new qm7(this, zeVarArr, ConnectionsManager.getInstance(u54Var.g1).sendRequest(tLMethod, new dp0(this, zeVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
