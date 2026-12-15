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
public final class fac extends e {
    public dac a;
    public dg9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    public final void a0(int i) {
        dy7 dy7Var = getNotificationsController().h0;
        dy7Var.getClass();
        String p = px7.p(this.c, i, true);
        SharedPreferences.Editor edit = dy7Var.b().edit();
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
        getConnectionsManager().sendRequest(updatenotifysettings, new eh2((byte) 0));
    }

    public final void b0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (!this.isPaused && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new eac(1, null));
        ArrayList l = getMessagesController().j4.l(-this.c);
        int i = 0;
        if (l != null) {
            int i2 = 0;
            while (i < l.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList2.add(new eac(2, (TLRPC.TL_forumTopic) l.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new eac(3, null));
            arrayList2.add(new eac(4, null));
        }
        arrayList2.add(new eac(3, null));
        dac dacVar = this.a;
        if (dacVar != null) {
            dacVar.E(arrayList, arrayList2);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 22));
        this.simpleActionBar.setTitle(hi6.M0(2131747554, null));
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.C = false;
        ve3Var.m = false;
        this.b.setItemAnimator(ve3Var);
        this.b.setLayoutManager(new nb6());
        dg9 dg9Var2 = this.b;
        dac dacVar = new dac(this);
        this.a = dacVar;
        dg9Var2.setAdapter(dacVar);
        this.b.setOnItemClickListener(new cac(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        b0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
