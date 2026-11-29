package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class q24 implements View.OnClickListener {
    public final boolean[] a;
    public final jcd b;
    public final g6 c;

    public q24(g6 g6Var, boolean[] zArr, jcd jcdVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = jcdVar;
    }

    @Override
    public final void onClick(View view) {
        t24 t24Var = (t24) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ie[] ieVarArr = {new ie(3, null, t24Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        t34 t34Var = t24Var.G;
        String str = t24Var.x;
        if (str == null) {
            str = t34Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        hm.d3(new eh7(this, ieVarArr, ConnectionsManager.getInstance(t34Var.d1).sendRequest(tL_messages_getEmojiURL, new fo0(this, ieVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
