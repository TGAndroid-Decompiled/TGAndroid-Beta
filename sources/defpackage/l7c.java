package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class l7c extends e {
    public j7c a;
    public td9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    public final void Z(int i) {
        ew7 ew7Var = getNotificationsController().h0;
        ew7Var.getClass();
        String p = qv7.p(this.c, i, true);
        SharedPreferences.Editor edit = ew7Var.b().edit();
        SharedPreferences.Editor remove = edit.remove("notify2_" + p);
        SharedPreferences.Editor remove2 = remove.remove("custom_" + p);
        SharedPreferences.Editor remove3 = remove2.remove("notifyuntil_" + p);
        SharedPreferences.Editor remove4 = remove3.remove("content_preview_" + p);
        SharedPreferences.Editor remove5 = remove4.remove("silent_" + p);
        remove5.remove("stories_" + p).apply();
        TL_account.updateNotifySettings updatenotifysettings = new TL_account.updateNotifySettings();
        updatenotifysettings.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().j1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        updatenotifysettings.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(updatenotifysettings, new ng2((byte) 0));
    }

    public final void a0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (!this.isPaused && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new k7c(1, null));
        ArrayList l = getMessagesController().j4.l(-this.c);
        int i = 0;
        if (l != null) {
            int i2 = 0;
            while (i < l.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList2.add(new k7c(2, (TLRPC.TL_forumTopic) l.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new k7c(3, null));
            arrayList2.add(new k7c(4, null));
        }
        arrayList2.add(new k7c(3, null));
        j7c j7cVar = this.a;
        if (j7cVar != null) {
            j7cVar.E(arrayList, arrayList2);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 22));
        this.simpleActionBar.setTitle(ag6.M0(2131747586, null));
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        this.b.setSectionsDrawBackground(true);
        yd3 yd3Var = new yd3();
        yd3Var.C = false;
        yd3Var.m = false;
        this.b.setItemAnimator(yd3Var);
        this.b.setLayoutManager(new g96());
        td9 td9Var2 = this.b;
        j7c j7cVar = new j7c(this);
        this.a = j7cVar;
        td9Var2.setAdapter(j7cVar);
        this.b.setOnItemClickListener(new i7c(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        a0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
