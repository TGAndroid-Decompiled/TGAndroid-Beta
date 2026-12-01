package defpackage;

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class q91 extends sf5 {
    public final int w0;
    public final e x0;

    public q91(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.w0 = i;
        this.x0 = eVar;
    }

    @Override
    public final void q0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.w0;
        if (size == 1) {
            TLRPC.User X1 = fg7.s1(i).X1((Long) hashSet.iterator().next());
            TLRPC.UserFull Y1 = fg7.s1(i).Y1(X1.id);
            if (Y1 == null) {
                TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                tL_users_getFullUser.id = fg7.s1(i).o1(X1.id);
                ConnectionsManager.getInstance(i).sendRequest(tL_users_getFullUser, new se7(this, i, X1, (byte) 2));
                return;
            }
            dqc.m(X1, false, Y1.video_calls_available, getParentActivity(), Y1, k5.a(i));
        } else {
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(createconferencecall, new se7(i, hashSet, this.x0, (byte) 3));
        }
        finishFragment();
    }
}
