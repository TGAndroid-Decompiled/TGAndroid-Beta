package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class p61 extends e {
    public n61 a;
    public ub9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public p61(Bundle bundle) {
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
        arrayList2.add(new o61(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new o61(2, (g61) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new o61(3, null));
            arrayList2.add(new o61(4, null));
        }
        arrayList2.add(new o61(3, null));
        n61 n61Var = this.a;
        if (n61Var != null) {
            if (arrayList != null) {
                n61Var.E(arrayList, arrayList2);
            } else {
                n61Var.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 13));
        this.simpleActionBar.setTitle(ue6.M0(2131747626, null));
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.b.setSectionsDrawBackground(true);
        fd3 fd3Var = new fd3();
        fd3Var.C = false;
        fd3Var.m = false;
        this.b.setItemAnimator(fd3Var);
        this.b.setLayoutManager(new a86());
        ub9 ub9Var2 = this.b;
        n61 n61Var = new n61(this);
        this.a = n61Var;
        ub9Var2.setAdapter(n61Var);
        this.b.setOnItemClickListener(new ng0(this, (byte) 20));
        frameLayout.addView(this.b);
        Z();
        return this.fragmentView;
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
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
