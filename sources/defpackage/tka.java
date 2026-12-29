package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public final class tka extends UndoView {
    public final SessionsActivity n0;

    public tka(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.n0 = sessionsActivity;
    }

    @Override
    public final void d(int i, boolean z) {
        int i2;
        if (!z && getCurrentInfoObject() != null) {
            isb isbVar = (isb) getCurrentInfoObject();
            ?? tLMethod = new TLMethod();
            tLMethod.hash = isbVar.hash;
            i2 = ((e) this.n0).currentAccount;
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new se7(this, isbVar, (byte) 24));
        }
        super.d(i, z);
    }
}
