package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class o6f extends e {
    public i93 a;
    public rb9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 1));
        this.simpleActionBar.setTitle(rf6.M0(2131747444, null));
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        ad3 ad3Var = new ad3();
        ad3Var.C = false;
        ad3Var.m = false;
        this.b.setItemAnimator(ad3Var);
        this.b.setLayoutManager(new l86());
        rb9 rb9Var2 = this.b;
        i93 i93Var = new i93(this, (byte) 9);
        this.a = i93Var;
        rb9Var2.setAdapter(i93Var);
        this.b.setOnItemClickListener(new qf1(this, (byte) 3));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    public final void e0(int i) {
        jv7 jv7Var = getNotificationsController().k0;
        jv7Var.getClass();
        String r = vu7.r(this.c, i, true);
        SharedPreferences.Editor edit = jv7Var.b().edit();
        SharedPreferences.Editor remove = edit.remove("notify2_" + r);
        SharedPreferences.Editor remove2 = remove.remove("custom_" + r);
        SharedPreferences.Editor remove3 = remove2.remove("notifyuntil_" + r);
        SharedPreferences.Editor remove4 = remove3.remove("content_preview_" + r);
        SharedPreferences.Editor remove5 = remove4.remove("silent_" + r);
        remove5.remove("stories_" + r).apply();
        ?? tLMethod = new TLMethod();
        tLMethod.settings = new TLObject();
        ?? tLObject = new TLObject();
        tLObject.peer = getMessagesController().n1(this.c);
        tLObject.top_msg_id = i;
        tLMethod.peer = tLObject;
        getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
    }

    public final void f0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (!this.isPaused && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new n6f(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((fyb) m.get(i)).id))) {
                    arrayList2.add(new n6f(2, (fyb) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new n6f(3, null));
            arrayList2.add(new n6f(4, null));
        }
        arrayList2.add(new n6f(3, null));
        i93 i93Var = this.a;
        if (i93Var != null) {
            i93Var.E(arrayList, arrayList2);
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        f0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
