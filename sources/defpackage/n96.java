package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class n96 extends mg5 {
    public n96(p96 p96Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, jxb jxbVar) {
        int i = 0;
        if (tLObject instanceof g8d) {
            g8d g8dVar = (g8d) tLObject;
            gg7.w1(this.currentAccount).o4(g8dVar.users, false);
            gg7.w1(this.currentAccount).h4(g8dVar.chats, false);
            ArrayList A0 = gg7.A0(g8dVar, i4d.class);
            int size = A0.size();
            tyb tybVar = null;
            while (i < size) {
                Object obj = A0.get(i);
                i++;
                tybVar = ((i4d) obj).call;
            }
            if (LaunchActivity.N1 != null && tybVar != null) {
                ?? tLObject2 = new TLObject();
                tLObject2.id = tybVar.id;
                tLObject2.access_hash = tybVar.access_hash;
                pei.g(LaunchActivity.N1, this.currentAccount, tLObject2, false, tybVar, hashSet);
            }
        } else if (tLObject instanceof csd) {
            csd csdVar = (csd) tLObject;
            gg7.w1(this.currentAccount).o4(csdVar.users, false);
            gg7.w1(this.currentAccount).h4(csdVar.chats, false);
            if (LaunchActivity.N1 != null) {
                ?? tLObject3 = new TLObject();
                tyb tybVar2 = csdVar.call;
                tLObject3.id = tybVar2.id;
                tLObject3.access_hash = tybVar2.access_hash;
                pei.g(LaunchActivity.N1, this.currentAccount, tLObject3, false, tybVar2, hashSet);
            }
        } else if (jxbVar != null) {
            p96.d().f0(jxbVar, false);
        }
    }

    @Override
    public final void y0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            s8d b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            t8d c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(tLMethod, new sy3(this, b2, (byte) 18));
                return;
            }
            pei.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new sy3(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}
