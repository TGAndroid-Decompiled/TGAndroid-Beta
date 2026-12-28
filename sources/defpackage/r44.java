package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class r44 implements View.OnClickListener {
    public final boolean[] a;
    public final i75 b;
    public final g6 c;

    public r44(g6 g6Var, boolean[] zArr, i75 i75Var) {
        this.c = g6Var;
        this.a = zArr;
        this.b = i75Var;
    }

    @Override
    public final void onClick(View view) {
        u44 u44Var = (u44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ze[] zeVarArr = {new ze(3, null, u44Var.J.getContext())};
        ?? tLMethod = new TLMethod();
        t54 t54Var = u44Var.J;
        String str = u44Var.x;
        if (str == null) {
            str = t54Var.a1[0];
        }
        tLMethod.lang_code = str;
        nm.i3(new ll7(this, zeVarArr, ConnectionsManager.getInstance(t54Var.g1).sendRequest(tLMethod, new dp0(this, zeVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
