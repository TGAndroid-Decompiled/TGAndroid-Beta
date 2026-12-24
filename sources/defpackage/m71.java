package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class m71 extends e {
    public k71 a;
    public bi9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public m71(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public final void Z() {
        ArrayList arrayList;
        boolean z = this.isPaused;
        ArrayList arrayList2 = this.c;
        if (!z && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new l71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new l71(2, (d71) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new l71(3, null));
            arrayList2.add(new l71(4, null));
        }
        arrayList2.add(new l71(3, null));
        k71 k71Var = this.a;
        if (k71Var != null) {
            if (arrayList != null) {
                k71Var.E(arrayList, arrayList2);
            } else {
                k71Var.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 14));
        this.simpleActionBar.setTitle(wi6.M0(2131747505, null));
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        this.b.setLayoutManager(new cc6());
        bi9 bi9Var2 = this.b;
        k71 k71Var = new k71(this);
        this.a = k71Var;
        bi9Var2.setAdapter(k71Var);
        this.b.setOnItemClickListener(new mh0(this, (byte) 20));
        frameLayout.addView(this.b);
        Z();
        return this.fragmentView;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt("type");
        Z();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
