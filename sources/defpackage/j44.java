package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class j44 implements View.OnClickListener {
    public final boolean[] a;
    public final rjd b;
    public final h6 c;

    public j44(h6 h6Var, boolean[] zArr, rjd rjdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = rjdVar;
    }

    @Override
    public final void onClick(View view) {
        m44 m44Var = (m44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        de[] deVarArr = {new de(3, null, m44Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        m54 m54Var = m44Var.G;
        String str = m44Var.x;
        if (str == null) {
            str = m54Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        bm.g3(new ml7(this, deVarArr, ConnectionsManager.getInstance(m54Var.d1).sendRequest(tL_messages_getEmojiURL, new oo0(this, deVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
