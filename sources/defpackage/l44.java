package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class l44 implements View.OnClickListener {
    public final boolean[] a;
    public final akd b;
    public final h6 c;

    public l44(h6 h6Var, boolean[] zArr, akd akdVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = akdVar;
    }

    @Override
    public final void onClick(View view) {
        o44 o44Var = (o44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        de[] deVarArr = {new de(3, null, o44Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        o54 o54Var = o44Var.G;
        String str = o44Var.x;
        if (str == null) {
            str = o54Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        bm.g3(new pl7(this, deVarArr, ConnectionsManager.getInstance(o54Var.d1).sendRequest(tL_messages_getEmojiURL, new oo0(this, deVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
