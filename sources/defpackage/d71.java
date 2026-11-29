package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class d71 extends e {
    public b71 a;
    public u99 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public d71(Bundle bundle) {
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
        arrayList2.add(new c71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new c71(2, (u61) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new c71(3, null));
            arrayList2.add(new c71(4, null));
        }
        arrayList2.add(new c71(3, null));
        b71 b71Var = this.a;
        if (b71Var != null) {
            if (arrayList != null) {
                b71Var.E(arrayList, arrayList2);
            } else {
                b71Var.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 13));
        this.simpleActionBar.setTitle(nd6.M0(2131747607, null));
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setSectionsDrawBackground(true);
        hd3 hd3Var = new hd3();
        hd3Var.C = false;
        hd3Var.m = false;
        this.b.setItemAnimator(hd3Var);
        this.b.setLayoutManager(new v66());
        u99 u99Var2 = this.b;
        b71 b71Var = new b71(this);
        this.a = b71Var;
        u99Var2.setAdapter(b71Var);
        this.b.setOnItemClickListener(new zg0(this, (byte) 21));
        frameLayout.addView(this.b);
        Z();
        return this.fragmentView;
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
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
