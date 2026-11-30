package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class e61 extends e {
    public c61 a;
    public ra9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public e61(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public final void Y() {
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
        arrayList2.add(new d61(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new d61(2, (v51) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new d61(3, null));
            arrayList2.add(new d61(4, null));
        }
        arrayList2.add(new d61(3, null));
        c61 c61Var = this.a;
        if (c61Var != null) {
            if (arrayList != null) {
                c61Var.E(arrayList, arrayList2);
            } else {
                c61Var.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 13));
        this.simpleActionBar.setTitle(xd6.M0(2131747631, null));
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setSectionsDrawBackground(true);
        lc3 lc3Var = new lc3();
        lc3Var.C = false;
        lc3Var.m = false;
        this.b.setItemAnimator(lc3Var);
        this.b.setLayoutManager(new e76());
        ra9 ra9Var2 = this.b;
        c61 c61Var = new c61(this);
        this.a = c61Var;
        ra9Var2.setAdapter(c61Var);
        this.b.setOnItemClickListener(new tg0(this, (byte) 19));
        frameLayout.addView(this.b);
        Y();
        return this.fragmentView;
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt("type");
        Y();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
