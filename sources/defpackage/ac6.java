package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class ac6 extends e {
    public FrameLayout a;
    public rb9 b;
    public l86 c;
    public i93 d;
    public c41 e;
    public int f;
    public final ol3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ac6() {
        super(null);
        this.h = new ol3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131746599, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 3));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new FrameLayout(context);
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        rb9 rb9Var2 = this.b;
        l86 l86Var = new l86();
        this.c = l86Var;
        rb9Var2.setLayoutManager(l86Var);
        rb9 rb9Var3 = this.b;
        i93 i93Var = new i93(this, (byte) 5);
        this.d = i93Var;
        rb9Var3.setAdapter(i93Var);
        this.b.setSectionsDrawBackground(true);
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.b.setItemAnimator(ad3Var);
        this.a.addView(this.b, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new q56(this, (byte) 1));
        this.fragmentView = this.a;
        if (pm.S1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        j0();
        return this.fragmentView;
    }

    public final int e0(int i) {
        if (i == 3) {
            return 0;
        }
        if (i == 28700) {
            return 1;
        }
        if (i == this.f) {
            return 2;
        }
        return -1;
    }

    public final void f0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((ub6) arrayList.get(i2)).e == i) {
                    this.b.k1(new qi(this, i2, (byte) 11));
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void i0(int i) {
        int e0 = e0(i);
        if (e0 == -1) {
            return;
        }
        this.n[e0] = true;
        k0();
        j0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        String a0;
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ub6(1, 0, 0, 0, null));
        if (a3i.c() <= 0) {
            a0 = rf6.M0(2131748507, null);
        } else if (a3i.c() >= 100) {
            a0 = rf6.M0(2131748506, null);
        } else {
            a0 = rf6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(a3i.c())));
        }
        arrayList2.add(new ub6(2, 0, 0, 0, a0));
        arrayList2.add(new ub6(0, 0, 0, 0, rf6.M0(2131748484, null)));
        arrayList2.add(ub6.c(2131232053, 3, rf6.M0(2131748486, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(ub6.b(1, rf6.M0(2131748498, null)));
            arrayList2.add(ub6.b(2, rf6.M0(2131748500, null)));
        }
        arrayList2.add(ub6.c(2131232051, 28700, rf6.M0(2131748491, null)));
        if (zArr[1]) {
            arrayList2.add(ub6.b(16388, rf6.M0(2131748498, null)));
            arrayList2.add(ub6.b(8200, rf6.M0(2131748497, null)));
            arrayList2.add(ub6.b(4112, rf6.M0(2131748500, null)));
        }
        arrayList2.add(ub6.c(2131232031, this.f, rf6.M0(2131748492, null)));
        if (zArr[2]) {
            arrayList2.add(ub6.b(32, rf6.N0("LiteOptionsBackground")));
            if (!pm.S1()) {
                arrayList2.add(ub6.b(64, rf6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(ub6.b(128, rf6.N0("LiteOptionsSpoiler")));
            if (oia.e()) {
                arrayList2.add(ub6.b(256, rf6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (oia.o() < 1) {
                    boolean z = n21.a;
                } else {
                    arrayList2.add(ub6.b(262144, rf6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(ub6.b(32768, rf6.N0("LiteOptionsScale")));
            if (jue.c()) {
                arrayList2.add(ub6.b(65536, rf6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(ub6.c(2131232035, 512, rf6.M0(2131748493, null)));
        arrayList2.add(ub6.c(2131232055, 1024, rf6.M0(2131748496, null)));
        arrayList2.add(ub6.c(2131232042, 2048, rf6.M0(2131748499, null)));
        arrayList2.add(ub6.c(2131232558, 131072, rf6.M0(2131748489, null)));
        arrayList2.add(new ub6(2, 0, 0, 0, ""));
        arrayList2.add(new ub6(5, 0, 0, 1, rf6.M0(2131748482, null)));
        arrayList2.add(new ub6(2, 0, 0, 0, rf6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void k0() {
        boolean z;
        float f;
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= 0) {
                        ArrayList arrayList = this.s;
                        if (U < arrayList.size()) {
                            ub6 ub6Var = (ub6) arrayList.get(U);
                            int i2 = ub6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((yb6) childAt).a();
                                }
                            } else {
                                zb6 zb6Var = (zb6) childAt;
                                ImageView imageView = zb6Var.e;
                                ac6 ac6Var = zb6Var.H;
                                int i3 = ub6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zb6Var.w = z;
                                    if (z) {
                                        zb6Var.c(ub6Var, true);
                                        int e0 = ac6Var.e0(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (e0 >= 0 && ac6Var.n[e0]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        qp8.u(animate.rotation(f), t43.h, 240L);
                                    }
                                    zb6Var.f.c(a3i.e(i3), true);
                                } else {
                                    zb6Var.h.a(a3i.e(i3), true);
                                }
                                zb6Var.b(a3i.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !a3i.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = a3i.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        a3i.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        a3i.k();
        en.s();
        ave.t1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
