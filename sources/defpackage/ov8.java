package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class ov8 extends e implements nu7 {
    public final boolean E;
    public ye9 a;
    public pa6 b;
    public nv8 c;
    public l54 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public ov8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void a0(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        uz5 K = uz5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(jwb.x0(null, jwb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, jh6.M0(2131743485, null), new bk8(this, l, (byte) 16), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232425;
        }
        K.m(i, new km6(this, l), jh6.M0(2131745979, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.v6));
        hashSet.add(Integer.valueOf(jwb.u6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b0() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().A0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.E;
            if (z) {
                this.e = i + 2;
                this.h = i2;
                int size = getMessagesController().z0.size();
                if (size != 0) {
                    if (z) {
                        int i3 = this.e;
                        this.e = i3 + 1;
                        this.n = i3;
                    }
                    int i4 = this.e;
                    this.r = i4;
                    int i5 = i4 + size;
                    this.s = i5;
                    int i6 = i5 + 1;
                    this.e = i6;
                    this.w = i5;
                    if (!z) {
                        this.e = i5 + 2;
                        this.x = i6;
                    }
                } else {
                    this.n = -1;
                    this.r = -1;
                    this.s = -1;
                    this.w = -1;
                    this.x = -1;
                }
            } else {
                throw null;
            }
        }
        nv8 nv8Var = this.c;
        if (nv8Var != null) {
            nv8Var.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        qta qtaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            qtaVar.setTitle(jh6.M0(2131753667, null));
        } else if (z) {
            qtaVar.setTitle(jh6.M0(2131750688, null));
        } else {
            qtaVar.setTitle(jh6.M0(2131748017, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l54 l54Var = new l54(context, null);
        this.d = l54Var;
        if (z) {
            l54Var.setText(jh6.M0(2131747901, null));
        } else {
            l54Var.setText(jh6.M0(2131747885, null));
        }
        ye9 ye9Var = new ye9(context, null);
        this.a = ye9Var;
        ye9Var.y1();
        this.a.setItemSelectorColorProvider(new lv8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        ye9 ye9Var2 = this.a;
        pa6 pa6Var = new pa6(1, false);
        this.b = pa6Var;
        ye9Var2.setLayoutManager(pa6Var);
        this.a.setVerticalScrollBarEnabled(false);
        ye9 ye9Var3 = this.a;
        nv8 nv8Var = new nv8(this, context);
        this.c = nv8Var;
        ye9Var3.setAdapter(nv8Var);
        ye9 ye9Var4 = this.a;
        if (jh6.a0) {
            i = 1;
        }
        ye9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        frameLayout.addView(this.d, b1f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new lk4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new lv8(this));
        if (z) {
            this.a.setOnScrollListener(new ao7(this, (byte) 9));
            int i2 = getMessagesController().A0;
            l54 l54Var2 = this.d;
            if (i2 < 0) {
                l54Var2.b();
            } else {
                l54Var2.c();
            }
        }
        b0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ye9 ye9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = li7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (ye9Var = this.a) != null) {
                int childCount = ye9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof ip6) {
                        ((ip6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == ru7.i0) {
            this.d.c();
            b0();
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 6);
        arrayList.add(new jxb(this.a, 16, new Class[]{ip6.class, fp6.class, yk5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
        arrayList.add(new jxb(this.a, 0, new Class[]{ip6.class}, new String[]{"statusColor"}, (Drawable[]) null, ac2Var, jwb.y6));
        arrayList.add(new jxb(this.a, 0, new Class[]{ip6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ru7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            ru7.f(this.currentAccount).b(this, ru7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            ru7.f(this.currentAccount).n(this, ru7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        nv8 nv8Var = this.c;
        if (nv8Var != null) {
            nv8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            l54 l54Var = this.d;
            if (l54Var != null) {
                l54Var.setProgressBarColor(jwb.x0(null, jwb.h6, false));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
