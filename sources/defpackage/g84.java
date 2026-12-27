package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class g84 implements View.OnClickListener {
    public final boolean[] a;
    public final mgf b;
    public final h6 c;

    public g84(h6 h6Var, boolean[] zArr, mgf mgfVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = mgfVar;
    }

    @Override
    public final void onClick(View view) {
        j84 j84Var = (j84) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        df[] dfVarArr = {new df(3, null, j84Var.J.getContext())};
        ?? tLMethod = new TLMethod();
        j94 j94Var = j84Var.J;
        String str = j84Var.x;
        if (str == null) {
            str = j94Var.a1[0];
        }
        tLMethod.lang_code = str;
        an.i3(new ps7(this, dfVarArr, ConnectionsManager.getInstance(j94Var.g1).sendRequest(tLMethod, new aq0(this, dfVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
