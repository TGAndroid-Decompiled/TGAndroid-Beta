package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class g81 extends e {
    public e81 a;
    public bn9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public g81(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 14));
        this.simpleActionBar.setTitle(on6.M0(2131747518, null));
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setSectionsDrawBackground(true);
        pg3 pg3Var = new pg3();
        pg3Var.C = false;
        pg3Var.m = false;
        this.b.setItemAnimator(pg3Var);
        this.b.setLayoutManager(new ug6());
        bn9 bn9Var2 = this.b;
        e81 e81Var = new e81(this);
        this.a = e81Var;
        bn9Var2.setAdapter(e81Var);
        this.b.setOnItemClickListener(new xh0(this, (byte) 20));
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
        arrayList2.add(new f81(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new f81(2, (x71) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new f81(3, null));
            arrayList2.add(new f81(4, null));
        }
        arrayList2.add(new f81(3, null));
        e81 e81Var = this.a;
        if (e81Var != null) {
            if (arrayList != null) {
                e81Var.E(arrayList, arrayList2);
            } else {
                e81Var.f();
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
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
