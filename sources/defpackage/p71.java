package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class p71 extends e {
    public n71 a;
    public eg9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public p71(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public final void a0() {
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
        arrayList2.add(new o71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new o71(2, (g71) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new o71(3, null));
            arrayList2.add(new o71(4, null));
        }
        arrayList2.add(new o71(3, null));
        n71 n71Var = this.a;
        if (n71Var != null) {
            if (arrayList != null) {
                n71Var.E(arrayList, arrayList2);
            } else {
                n71Var.f();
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
        this.simpleActionBar.setTitle(ii6.M0(2131747554, null));
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.C = false;
        ve3Var.m = false;
        this.b.setItemAnimator(ve3Var);
        this.b.setLayoutManager(new ob6());
        eg9 eg9Var2 = this.b;
        n71 n71Var = new n71(this);
        this.a = n71Var;
        eg9Var2.setAdapter(n71Var);
        this.b.setOnItemClickListener(new mh0(this, (byte) 20));
        frameLayout.addView(this.b);
        a0();
        return this.fragmentView;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt("type");
        a0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
