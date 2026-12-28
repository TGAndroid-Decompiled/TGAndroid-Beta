package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ave extends e {
    public yue a;
    public kf9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 26));
        this.simpleActionBar.setTitle(ki6.M0(2131747477, null));
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        this.b.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.b;
        yue yueVar = new yue(this);
        this.a = yueVar;
        kf9Var2.setAdapter(yueVar);
        this.b.setOnItemClickListener(new xue(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        ly7 ly7Var = getNotificationsController().k0;
        ly7Var.getClass();
        String p = xx7.p(this.c, i, true);
        SharedPreferences.Editor edit = ly7Var.b().edit();
        SharedPreferences.Editor remove = edit.remove("notify2_" + p);
        SharedPreferences.Editor remove2 = remove.remove("custom_" + p);
        SharedPreferences.Editor remove3 = remove2.remove("notifyuntil_" + p);
        SharedPreferences.Editor remove4 = remove3.remove("content_preview_" + p);
        SharedPreferences.Editor remove5 = remove4.remove("silent_" + p);
        remove5.remove("stories_" + p).apply();
        ?? tLMethod = new TLMethod();
        tLMethod.settings = new TLObject();
        ?? tLObject = new TLObject();
        tLObject.peer = getMessagesController().n1(this.c);
        tLObject.top_msg_id = i;
        tLMethod.peer = tLObject;
        getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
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
        arrayList2.add(new zue(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList2.add(new zue(2, (TLRPC.TL_forumTopic) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new zue(3, null));
            arrayList2.add(new zue(4, null));
        }
        arrayList2.add(new zue(3, null));
        yue yueVar = this.a;
        if (yueVar != null) {
            yueVar.E(arrayList, arrayList2);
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
