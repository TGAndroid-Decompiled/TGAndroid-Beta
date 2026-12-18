package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class f74 implements View.OnClickListener {
    public final boolean[] a;
    public final sud b;
    public final h6 c;

    public f74(h6 h6Var, boolean[] zArr, sud sudVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = sudVar;
    }

    @Override
    public final void onClick(View view) {
        i74 i74Var = (i74) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ee[] eeVarArr = {new ee(3, null, i74Var.J.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        i84 i84Var = i74Var.J;
        String str = i74Var.x;
        if (str == null) {
            str = i84Var.a1[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        cm.g3(new ir7(this, eeVarArr, ConnectionsManager.getInstance(i84Var.g1).sendRequest(tL_messages_getEmojiURL, new ep0(this, eeVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
