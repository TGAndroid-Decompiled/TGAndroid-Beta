package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class h71 extends e {
    public f71 a;
    public ce9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public h71(Bundle bundle) {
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
        arrayList2.add(new g71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new g71(2, (y61) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new g71(3, null));
            arrayList2.add(new g71(4, null));
        }
        arrayList2.add(new g71(3, null));
        f71 f71Var = this.a;
        if (f71Var != null) {
            if (arrayList != null) {
                f71Var.E(arrayList, arrayList2);
            } else {
                f71Var.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 13));
        this.simpleActionBar.setTitle(fg6.M0(2131747587, null));
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setSectionsDrawBackground(true);
        ee3 ee3Var = new ee3();
        ee3Var.C = false;
        ee3Var.m = false;
        this.b.setItemAnimator(ee3Var);
        this.b.setLayoutManager(new l96());
        ce9 ce9Var2 = this.b;
        f71 f71Var = new f71(this);
        this.a = f71Var;
        ce9Var2.setAdapter(f71Var);
        this.b.setOnItemClickListener(new wh0(this, (byte) 19));
        frameLayout.addView(this.b);
        Z();
        return this.fragmentView;
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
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
