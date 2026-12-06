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
public final class su8 extends e implements ut7 {
    public final boolean E;
    public ce9 a;
    public l96 b;
    public ru8 c;
    public j54 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public su8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void Z(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        sy5 K = sy5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(svb.x0(null, svb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, fg6.M0(2131743508, null), new yo8(this, l, (byte) 13), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232423;
        }
        K.m(i, new hl6(this, l), fg6.M0(2131745996, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    public final void a0() {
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
        ru8 ru8Var = this.c;
        if (ru8Var != null) {
            ru8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.v6));
        hashSet.add(Integer.valueOf(svb.u6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        ata ataVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            ataVar.setTitle(fg6.M0(2131753666, null));
        } else if (z) {
            ataVar.setTitle(fg6.M0(2131750687, null));
        } else {
            ataVar.setTitle(fg6.M0(2131748034, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.d = j54Var;
        if (z) {
            j54Var.setText(fg6.M0(2131747918, null));
        } else {
            j54Var.setText(fg6.M0(2131747902, null));
        }
        ce9 ce9Var = new ce9(context, null);
        this.a = ce9Var;
        ce9Var.y1();
        this.a.setItemSelectorColorProvider(new pu8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        ce9 ce9Var2 = this.a;
        l96 l96Var = new l96(1, false);
        this.b = l96Var;
        ce9Var2.setLayoutManager(l96Var);
        this.a.setVerticalScrollBarEnabled(false);
        ce9 ce9Var3 = this.a;
        ru8 ru8Var = new ru8(this, context);
        this.c = ru8Var;
        ce9Var3.setAdapter(ru8Var);
        ce9 ce9Var4 = this.a;
        if (fg6.a0) {
            i = 1;
        }
        ce9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        frameLayout.addView(this.d, n0f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new hk4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new pu8(this));
        if (z) {
            this.a.setOnScrollListener(new wr7(this, (byte) 8));
            int i2 = getMessagesController().A0;
            j54 j54Var2 = this.d;
            if (i2 < 0) {
                j54Var2.b();
            } else {
                j54Var2.c();
            }
        }
        a0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ce9 ce9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = qh7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (ce9Var = this.a) != null) {
                int childCount = ce9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof co6) {
                        ((co6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == yt7.i0) {
            this.d.c();
            a0();
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 6);
        arrayList.add(new swb(this.a, 16, new Class[]{co6.class, zn6.class, vj5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(this.a, 0, new Class[]{co6.class}, new String[]{"statusColor"}, (Drawable[]) null, xb2Var, svb.y6));
        arrayList.add(new swb(this.a, 0, new Class[]{co6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        yt7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            yt7.f(this.currentAccount).b(this, yt7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            yt7.f(this.currentAccount).n(this, yt7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ru8 ru8Var = this.c;
        if (ru8Var != null) {
            ru8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            j54 j54Var = this.d;
            if (j54Var != null) {
                j54Var.setProgressBarColor(svb.x0(null, svb.h6, false));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
