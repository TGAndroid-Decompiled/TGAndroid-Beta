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
public final class dye extends e {
    public bye a;
    public ch9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 27));
        this.simpleActionBar.setTitle(fj6.M0(2131747444, null));
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        re3 re3Var = new re3();
        re3Var.C = false;
        re3Var.m = false;
        this.b.setItemAnimator(re3Var);
        this.b.setLayoutManager(new xb6());
        ch9 ch9Var2 = this.b;
        bye byeVar = new bye(this);
        this.a = byeVar;
        ch9Var2.setAdapter(byeVar);
        this.b.setOnItemClickListener(new aye(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        rz7 rz7Var = getNotificationsController().k0;
        rz7Var.getClass();
        String p = dz7.p(this.c, i, true);
        SharedPreferences.Editor edit = rz7Var.b().edit();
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
        getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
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
        arrayList2.add(new cye(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList2.add(new cye(2, (TLRPC.TL_forumTopic) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new cye(3, null));
            arrayList2.add(new cye(4, null));
        }
        arrayList2.add(new cye(3, null));
        bye byeVar = this.a;
        if (byeVar != null) {
            byeVar.E(arrayList, arrayList2);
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
