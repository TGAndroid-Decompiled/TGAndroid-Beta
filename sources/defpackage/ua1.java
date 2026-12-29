package defpackage;

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ua1 extends lj5 {
    public final e A0;
    public final int z0;

    public ua1(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override
    public final void z0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            k2d b2 = mk7.w1(i).b2((Long) hashSet.iterator().next());
            l2d c2 = mk7.w1(i).c2(b2.id);
            if (c2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.id = mk7.w1(i).s1(b2.id);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zi7(this, i, b2, (byte) 2));
                return;
            }
            ulf.m(b2, false, c2.video_calls_available, getParentActivity(), c2, j5.a(i));
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new zi7(i, hashSet, this.A0, (byte) 3));
        }
        finishFragment();
    }
}
