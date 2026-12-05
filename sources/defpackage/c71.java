package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class c71 extends e {
    public a71 a;
    public td9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public c71(Bundle bundle) {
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
        arrayList2.add(new b71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new b71(2, (t61) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new b71(3, null));
            arrayList2.add(new b71(4, null));
        }
        arrayList2.add(new b71(3, null));
        a71 a71Var = this.a;
        if (a71Var != null) {
            if (arrayList != null) {
                a71Var.E(arrayList, arrayList2);
            } else {
                a71Var.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 13));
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
        a71 a71Var = new a71(this);
        this.a = a71Var;
        td9Var2.setAdapter(a71Var);
        this.b.setOnItemClickListener(new bh0(this, (byte) 20));
        frameLayout.addView(this.b);
        Z();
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
        this.e = getArguments().getInt("type");
        Z();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
