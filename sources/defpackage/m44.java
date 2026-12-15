package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class m44 implements View.OnClickListener {
    public final boolean[] a;
    public final ekd b;
    public final h6 c;

    public m44(h6 h6Var, boolean[] zArr, ekd ekdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = ekdVar;
    }

    @Override
    public final void onClick(View view) {
        p44 p44Var = (p44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        de[] deVarArr = {new de(3, null, p44Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        p54 p54Var = p44Var.G;
        String str = p44Var.x;
        if (str == null) {
            str = p54Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        bm.g3(new sl7(this, deVarArr, ConnectionsManager.getInstance(p54Var.d1).sendRequest(tL_messages_getEmojiURL, new oo0(this, deVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
