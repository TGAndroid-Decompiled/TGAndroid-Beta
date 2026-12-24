package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class g91 extends e {
    public e91 a;
    public uo9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public g91(Bundle bundle) {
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
        this.simpleActionBar.setTitle(xo6.M0(2131747474, null));
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        th3 th3Var = new th3();
        th3Var.C = false;
        th3Var.m = false;
        this.b.setItemAnimator(th3Var);
        this.b.setLayoutManager(new di6());
        uo9 uo9Var2 = this.b;
        e91 e91Var = new e91(this);
        this.a = e91Var;
        uo9Var2.setAdapter(e91Var);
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
        arrayList2.add(new f91(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new f91(2, (x81) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new f91(3, null));
            arrayList2.add(new f91(4, null));
        }
        arrayList2.add(new f91(3, null));
        e91 e91Var = this.a;
        if (e91Var != null) {
            if (arrayList != null) {
                e91Var.E(arrayList, arrayList2);
            } else {
                e91Var.f();
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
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
