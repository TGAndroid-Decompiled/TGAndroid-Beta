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
public final class c5c extends e {
    public a5c a;
    public tb9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    public final void Y(int i) {
        du7 du7Var = getNotificationsController().h0;
        du7Var.getClass();
        String p = ot7.p(this.c, i, true);
        SharedPreferences.Editor edit = du7Var.b().edit();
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
        getConnectionsManager().sendRequest(updatenotifysettings, new ag2((byte) 0));
    }

    public final void Z() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (!this.isPaused && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new b5c(1, null));
        ArrayList l = getMessagesController().h4.l(-this.c);
        int i = 0;
        if (l != null) {
            int i2 = 0;
            while (i < l.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList2.add(new b5c(2, (TLRPC.TL_forumTopic) l.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new b5c(3, null));
            arrayList2.add(new b5c(4, null));
        }
        arrayList2.add(new b5c(3, null));
        a5c a5cVar = this.a;
        if (a5cVar != null) {
            a5cVar.E(arrayList, arrayList2);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 22));
        this.simpleActionBar.setTitle(ve6.M0(2131747631, null));
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        this.b.setSectionsDrawBackground(true);
        fd3 fd3Var = new fd3();
        fd3Var.C = false;
        fd3Var.m = false;
        this.b.setItemAnimator(fd3Var);
        this.b.setLayoutManager(new b86());
        tb9 tb9Var2 = this.b;
        a5c a5cVar = new a5c(this);
        this.a = a5cVar;
        tb9Var2.setAdapter(a5cVar);
        this.b.setOnItemClickListener(new z4c(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        Z();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
