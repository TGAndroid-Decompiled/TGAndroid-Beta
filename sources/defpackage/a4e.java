package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a4e extends e {
    public y3e a;
    public oo9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 23));
        this.simpleActionBar.setTitle(qo6.M0(2131747477, null));
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        lh3 lh3Var = new lh3();
        lh3Var.C = false;
        lh3Var.m = false;
        this.b.setItemAnimator(lh3Var);
        this.b.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.b;
        y3e y3eVar = new y3e(this);
        this.a = y3eVar;
        oo9Var2.setAdapter(y3eVar);
        this.b.setOnItemClickListener(new x3e(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        r58 r58Var = getNotificationsController().k0;
        r58Var.getClass();
        String p = c58.p(this.c, i, true);
        SharedPreferences.Editor edit = r58Var.b().edit();
        SharedPreferences.Editor remove = edit.remove("notify2_" + p);
        SharedPreferences.Editor remove2 = remove.remove("custom_" + p);
        SharedPreferences.Editor remove3 = remove2.remove("notifyuntil_" + p);
        SharedPreferences.Editor remove4 = remove3.remove("content_preview_" + p);
        SharedPreferences.Editor remove5 = remove4.remove("silent_" + p);
        remove5.remove("stories_" + p).apply();
        ?? tLMethod = new TLMethod();
        tLMethod.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().n1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        tLMethod.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(tLMethod, new cj2((byte) 0));
    }

    public final void i0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (!this.isPaused && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new z3e(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList2.add(new z3e(2, (TLRPC.TL_forumTopic) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new z3e(3, null));
            arrayList2.add(new z3e(4, null));
        }
        arrayList2.add(new z3e(3, null));
        y3e y3eVar = this.a;
        if (y3eVar != null) {
            y3eVar.E(arrayList, arrayList2);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        i0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
