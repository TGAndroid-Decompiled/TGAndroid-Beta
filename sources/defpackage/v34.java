package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class v34 implements View.OnClickListener {
    public final boolean[] a;
    public final xhd b;
    public final h6 c;

    public v34(h6 h6Var, boolean[] zArr, xhd xhdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = xhdVar;
    }

    @Override
    public final void onClick(View view) {
        y34 y34Var = (y34) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ce[] ceVarArr = {new ce(3, null, y34Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        y44 y44Var = y34Var.G;
        String str = y34Var.x;
        if (str == null) {
            str = y44Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        am.g3(new pk7(this, ceVarArr, ConnectionsManager.getInstance(y44Var.d1).sendRequest(tL_messages_getEmojiURL, new oo0(this, ceVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
