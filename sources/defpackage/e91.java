package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class e91 extends e {
    public c91 a;
    public un9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public e91(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 14));
        this.simpleActionBar.setTitle(uo6.M0(2131747477, null));
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        rh3 rh3Var = new rh3();
        rh3Var.C = false;
        rh3Var.m = false;
        this.b.setItemAnimator(rh3Var);
        this.b.setLayoutManager(new bi6());
        un9 un9Var2 = this.b;
        c91 c91Var = new c91(this);
        this.a = c91Var;
        un9Var2.setAdapter(c91Var);
        this.b.setOnItemClickListener(new wg0(this, (byte) 22));
        frameLayout.addView(this.b);
        g0();
        return this.fragmentView;
    }

    public final void g0() {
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
        arrayList2.add(new d91(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new d91(2, (v81) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new d91(3, null));
            arrayList2.add(new d91(4, null));
        }
        arrayList2.add(new d91(3, null));
        c91 c91Var = this.a;
        if (c91Var != null) {
            if (arrayList != null) {
                c91Var.E(arrayList, arrayList2);
            } else {
                c91Var.f();
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt("type");
        g0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
