package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public final class hta extends UndoView {
    public final SessionsActivity n0;

    public hta(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.n0 = sessionsActivity;
    }

    @Override
    public final void d(int i, boolean z) {
        int i2;
        if (!z && getCurrentInfoObject() != null) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) getCurrentInfoObject();
            ?? tLMethod = new TLMethod();
            tLMethod.hash = tL_authorization.hash;
            i2 = ((e) this.n0).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new pk7(this, tL_authorization, (byte) 24));
        }
        super.d(i, z);
    }
}
