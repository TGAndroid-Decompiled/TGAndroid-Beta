package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class u24 implements View.OnClickListener {
    public final boolean[] a;
    public final red b;
    public final g6 c;

    public u24(g6 g6Var, boolean[] zArr, red redVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = redVar;
    }

    @Override
    public final void onClick(View view) {
        x24 x24Var = (x24) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        hd[] hdVarArr = {new hd(3, null, x24Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        x34 x34Var = x24Var.G;
        String str = x24Var.x;
        if (str == null) {
            str = x34Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        gl.e3(new mi7(this, hdVarArr, ConnectionsManager.getInstance(x34Var.d1).sendRequest(tL_messages_getEmojiURL, new qn0(this, hdVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
