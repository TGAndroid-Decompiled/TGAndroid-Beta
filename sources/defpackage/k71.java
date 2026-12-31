package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class k71 extends e {
    public i93 a;
    public rb9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public k71(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 14));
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
        i93 i93Var = new i93(this, (byte) 3);
        this.a = i93Var;
        rb9Var2.setAdapter(i93Var);
        this.b.setOnItemClickListener(new uf0(this, (byte) 22));
        frameLayout.addView(this.b);
        e0();
        return this.fragmentView;
    }

    public final void e0() {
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
        arrayList2.add(new j71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new j71(2, (c71) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new j71(3, null));
            arrayList2.add(new j71(4, null));
        }
        arrayList2.add(new j71(3, null));
        i93 i93Var = this.a;
        if (i93Var != null) {
            if (arrayList != null) {
                i93Var.E(arrayList, arrayList2);
            } else {
                i93Var.f();
            }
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
        this.e = getArguments().getInt("type");
        e0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
