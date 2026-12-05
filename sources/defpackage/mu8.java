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
public final class mu8 extends e implements nt7 {
    public final boolean E;
    public td9 a;
    public g96 b;
    public lu8 c;
    public f54 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public mu8() {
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
        ny5 K = ny5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(lvb.w0(null, lvb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, ag6.M0(2131743507, null), new ro8(this, l, (byte) 13), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232423;
        }
        K.m(i, new cl6(this, l), ag6.M0(2131745995, null), z2, true);
        K.i0 = 190;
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
        lu8 lu8Var = this.c;
        if (lu8Var != null) {
            lu8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.v6));
        hashSet.add(Integer.valueOf(lvb.u6));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        nsa nsaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            nsaVar.setTitle(ag6.M0(2131753666, null));
        } else if (z) {
            nsaVar.setTitle(ag6.M0(2131750686, null));
        } else {
            nsaVar.setTitle(ag6.M0(2131748033, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.d = f54Var;
        if (z) {
            f54Var.setText(ag6.M0(2131747917, null));
        } else {
            f54Var.setText(ag6.M0(2131747901, null));
        }
        td9 td9Var = new td9(context, null);
        this.a = td9Var;
        td9Var.x1();
        this.a.setItemSelectorColorProvider(new ju8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        td9 td9Var2 = this.a;
        g96 g96Var = new g96(1, false);
        this.b = g96Var;
        td9Var2.setLayoutManager(g96Var);
        this.a.setVerticalScrollBarEnabled(false);
        td9 td9Var3 = this.a;
        lu8 lu8Var = new lu8(this, context);
        this.c = lu8Var;
        td9Var3.setAdapter(lu8Var);
        td9 td9Var4 = this.a;
        if (ag6.a0) {
            i = 1;
        }
        td9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
        frameLayout.addView(this.d, j0f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new fk4(this, (byte) 25));
        this.a.setOnItemLongClickListener(new ju8(this));
        if (z) {
            this.a.setOnScrollListener(new qr7(this, (byte) 8));
            int i2 = getMessagesController().A0;
            f54 f54Var2 = this.d;
            if (i2 < 0) {
                f54Var2.b();
            } else {
                f54Var2.c();
            }
        }
        a0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        td9 td9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kh7.u5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (td9Var = this.a) != null) {
                int childCount = td9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof wn6) {
                        ((wn6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == rt7.i0) {
            this.d.c();
            a0();
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 6);
        arrayList.add(new lwb(this.a, 16, new Class[]{wn6.class, tn6.class, pj5.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        arrayList.add(new lwb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h6));
        arrayList.add(new lwb(this.a, 0, new Class[]{wn6.class}, new String[]{"statusColor"}, (Drawable[]) null, sb2Var, lvb.y6));
        arrayList.add(new lwb(this.a, 0, new Class[]{wn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, lvb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        rt7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            rt7.f(this.currentAccount).b(this, rt7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            rt7.f(this.currentAccount).n(this, rt7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        lu8 lu8Var = this.c;
        if (lu8Var != null) {
            lu8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            f54 f54Var = this.d;
            if (f54Var != null) {
                f54Var.setProgressBarColor(lvb.w0(null, lvb.h6, false));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
