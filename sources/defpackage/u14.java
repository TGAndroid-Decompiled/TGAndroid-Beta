package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class u14 implements View.OnClickListener {
    public final boolean[] a;
    public final wbd b;
    public final g6 c;

    public u14(g6 g6Var, boolean[] zArr, wbd wbdVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = wbdVar;
    }

    @Override
    public final void onClick(View view) {
        x14 x14Var = (x14) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        hd[] hdVarArr = {new hd(3, null, x14Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        x24 x24Var = x14Var.G;
        String str = x14Var.x;
        if (str == null) {
            str = x24Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        gl.e3(new ig7(this, hdVarArr, ConnectionsManager.getInstance(x24Var.d1).sendRequest(tL_messages_getEmojiURL, new fn0(this, hdVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
