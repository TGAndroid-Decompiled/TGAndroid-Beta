package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getEmojiURL;
public final class m84 implements View.OnClickListener {
    public final boolean[] a;
    public final fxd b;
    public final h6 c;

    public m84(h6 h6Var, boolean[] zArr, fxd fxdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = fxdVar;
    }

    @Override
    public final void onClick(View view) {
        p84 p84Var = (p84) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ef[] efVarArr = {new ef(3, null, p84Var.J.getContext())};
        TLMethod_messages_getEmojiURL tLMethod_messages_getEmojiURL = new TLMethod_messages_getEmojiURL();
        p94 p94Var = p84Var.J;
        String str = p84Var.x;
        if (str == null) {
            str = p94Var.a1[0];
        }
        tLMethod_messages_getEmojiURL.lang_code = str;
        cn.h3(new us7(this, efVarArr, ConnectionsManager.getInstance(p94Var.g1).sendRequest(tLMethod_messages_getEmojiURL, new eq0(this, efVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
