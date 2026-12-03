package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class o34 implements View.OnClickListener {
    public final boolean[] a;
    public final rfd b;
    public final g6 c;

    public o34(g6 g6Var, boolean[] zArr, rfd rfdVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = rfdVar;
    }

    @Override
    public final void onClick(View view) {
        r34 r34Var = (r34) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        pd[] pdVarArr = {new pd(3, null, r34Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        r44 r44Var = r34Var.G;
        String str = r34Var.x;
        if (str == null) {
            str = r44Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        ol.e3(new ej7(this, pdVarArr, ConnectionsManager.getInstance(r44Var.d1).sendRequest(tL_messages_getEmojiURL, new co0(this, pdVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
