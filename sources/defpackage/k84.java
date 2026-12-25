package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getEmojiURL;
public final class k84 implements View.OnClickListener {
    public final boolean[] a;
    public final wvd b;
    public final h6 c;

    public k84(h6 h6Var, boolean[] zArr, wvd wvdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = wvdVar;
    }

    @Override
    public final void onClick(View view) {
        n84 n84Var = (n84) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ef[] efVarArr = {new ef(3, null, n84Var.J.getContext())};
        TLMethod_messages_getEmojiURL tLMethod_messages_getEmojiURL = new TLMethod_messages_getEmojiURL();
        n94 n94Var = n84Var.J;
        String str = n84Var.x;
        if (str == null) {
            str = n94Var.a1[0];
        }
        tLMethod_messages_getEmojiURL.lang_code = str;
        cn.h3(new gs7(this, efVarArr, ConnectionsManager.getInstance(n94Var.g1).sendRequest(tLMethod_messages_getEmojiURL, new dq0(this, efVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
