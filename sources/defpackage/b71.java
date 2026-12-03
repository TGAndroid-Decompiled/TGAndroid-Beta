package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class b71 extends e {
    public z61 a;
    public lc9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public b71(Bundle bundle) {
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
        arrayList2.add(new a71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new a71(2, (s61) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new a71(3, null));
            arrayList2.add(new a71(4, null));
        }
        arrayList2.add(new a71(3, null));
        z61 z61Var = this.a;
        if (z61Var != null) {
            if (arrayList != null) {
                z61Var.E(arrayList, arrayList2);
            } else {
                z61Var.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 13));
        this.simpleActionBar.setTitle(of6.M0(2131747626, null));
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        yd3 yd3Var = new yd3();
        yd3Var.C = false;
        yd3Var.m = false;
        this.b.setItemAnimator(yd3Var);
        this.b.setLayoutManager(new u86());
        lc9 lc9Var2 = this.b;
        z61 z61Var = new z61(this);
        this.a = z61Var;
        lc9Var2.setAdapter(z61Var);
        this.b.setOnItemClickListener(new ah0(this, (byte) 20));
        frameLayout.addView(this.b);
        Z();
        return this.fragmentView;
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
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
