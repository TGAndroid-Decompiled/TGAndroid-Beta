package defpackage;

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class hb1 extends xn5 {
    public final e A0;
    public final int z0;

    public hb1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override
    public final void y0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            TLRPC.User X1 = ep7.s1(i).X1((Long) hashSet.iterator().next());
            TLRPC.UserFull Y1 = ep7.s1(i).Y1(X1.id);
            if (Y1 == null) {
                TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                tL_users_getFullUser.id = ep7.s1(i).o1(X1.id);
                ConnectionsManager.getInstance(i).sendRequest(tL_users_getFullUser, new qn7(this, i, X1, (byte) 2));
                return;
            }
            u5d.m(X1, false, Y1.video_calls_available, getParentActivity(), Y1, k5.a(i));
        } else {
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(createconferencecall, new qn7(i, hashSet, this.A0, (byte) 3));
        }
        finishFragment();
    }
}
