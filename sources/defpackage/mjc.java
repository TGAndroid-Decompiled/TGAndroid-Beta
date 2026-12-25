package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateNotifySettings;
import org.telegram.ui.ActionBar.e;
public final class mjc extends e {
    public kjc a;
    public un9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 22));
        this.simpleActionBar.setTitle(uo6.M0(2131747477, null));
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        rh3 rh3Var = new rh3();
        rh3Var.C = false;
        rh3Var.m = false;
        this.b.setItemAnimator(rh3Var);
        this.b.setLayoutManager(new bi6());
        un9 un9Var2 = this.b;
        kjc kjcVar = new kjc(this);
        this.a = kjcVar;
        un9Var2.setAdapter(kjcVar);
        this.b.setOnItemClickListener(new jjc(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    public final void g0(int i) {
        i58 i58Var = getNotificationsController().k0;
        i58Var.getClass();
        String p = t48.p(this.c, i, true);
        SharedPreferences.Editor edit = i58Var.b().edit();
        SharedPreferences.Editor remove = edit.remove("notify2_" + p);
        SharedPreferences.Editor remove2 = remove.remove("custom_" + p);
        SharedPreferences.Editor remove3 = remove2.remove("notifyuntil_" + p);
        SharedPreferences.Editor remove4 = remove3.remove("content_preview_" + p);
        SharedPreferences.Editor remove5 = remove4.remove("silent_" + p);
        remove5.remove("stories_" + p).apply();
        TLMethod_account_updateNotifySettings tLMethod_account_updateNotifySettings = new TLMethod_account_updateNotifySettings();
        tLMethod_account_updateNotifySettings.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().n1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        tLMethod_account_updateNotifySettings.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(tLMethod_account_updateNotifySettings, new jj2((byte) 0));
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (!this.isPaused && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new ljc(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList2.add(new ljc(2, (TLRPC.TL_forumTopic) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new ljc(3, null));
            arrayList2.add(new ljc(4, null));
        }
        arrayList2.add(new ljc(3, null));
        kjc kjcVar = this.a;
        if (kjcVar != null) {
            kjcVar.E(arrayList, arrayList2);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        h0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
