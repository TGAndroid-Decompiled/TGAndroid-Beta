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
public final class nk6 extends e {
    public FrameLayout a;
    public bn9 b;
    public ug6 c;
    public wc3 d;
    public w41 e;
    public int f;
    public final gp3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public nk6() {
        super(null);
        this.h = new gp3(this, (byte) 24);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131746674, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 3));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.a = new FrameLayout(context);
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        bn9 bn9Var2 = this.b;
        ug6 ug6Var = new ug6();
        this.c = ug6Var;
        bn9Var2.setLayoutManager(ug6Var);
        bn9 bn9Var3 = this.b;
        wc3 wc3Var = new wc3(this, (byte) 1);
        this.d = wc3Var;
        bn9Var3.setAdapter(wc3Var);
        this.b.setSectionsDrawBackground(true);
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.b.setItemAnimator(pg3Var);
        this.a.addView(this.b, zdf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new qa5(this, (byte) 25));
        this.fragmentView = this.a;
        if (cm.R1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        j0();
        return this.fragmentView;
    }

    public final int g0(int i) {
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

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((hk6) arrayList.get(i2)).e == i) {
                    this.b.j1(new rh(this, i2, (byte) 12));
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void i0(int i) {
        int g0 = g0(i);
        if (g0 == -1) {
            return;
        }
        this.n[g0] = true;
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
        arrayList2.add(new hk6(1, 0, 0, 0, null));
        if (fk6.c() <= 0) {
            a0 = on6.M0(2131748553, null);
        } else if (fk6.c() >= 100) {
            a0 = on6.M0(2131748552, null);
        } else {
            a0 = on6.a0(null, null, 2131748554, String.format("%d%%", Integer.valueOf(fk6.c())));
        }
        arrayList2.add(new hk6(2, 0, 0, 0, a0));
        arrayList2.add(new hk6(0, 0, 0, 0, on6.M0(2131748530, null)));
        arrayList2.add(hk6.c(2131232052, 3, on6.M0(2131748532, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(hk6.b(1, on6.M0(2131748544, null)));
            arrayList2.add(hk6.b(2, on6.M0(2131748546, null)));
        }
        arrayList2.add(hk6.c(2131232050, 28700, on6.M0(2131748537, null)));
        if (zArr[1]) {
            arrayList2.add(hk6.b(16388, on6.M0(2131748544, null)));
            arrayList2.add(hk6.b(8200, on6.M0(2131748543, null)));
            arrayList2.add(hk6.b(4112, on6.M0(2131748546, null)));
        }
        arrayList2.add(hk6.c(2131232030, this.f, on6.M0(2131748538, null)));
        if (zArr[2]) {
            arrayList2.add(hk6.b(32, on6.N0("LiteOptionsBackground")));
            if (!cm.R1()) {
                arrayList2.add(hk6.b(64, on6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(hk6.b(128, on6.N0("LiteOptionsSpoiler")));
            if (hwa.e()) {
                arrayList2.add(hk6.b(256, on6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (hwa.o() < 1) {
                    boolean z = g31.a;
                } else {
                    arrayList2.add(hk6.b(262144, on6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(hk6.b(32768, on6.N0("LiteOptionsScale")));
            if (r5c.c()) {
                arrayList2.add(hk6.b(65536, on6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(hk6.c(2131232034, 512, on6.M0(2131748539, null)));
        arrayList2.add(hk6.c(2131232054, 1024, on6.M0(2131748542, null)));
        arrayList2.add(hk6.c(2131232041, 2048, on6.M0(2131748545, null)));
        arrayList2.add(hk6.c(2131232557, 131072, on6.M0(2131748535, null)));
        arrayList2.add(new hk6(2, 0, 0, 0, ""));
        arrayList2.add(new hk6(5, 0, 0, 1, on6.M0(2131748528, null)));
        arrayList2.add(new hk6(2, 0, 0, 0, on6.N0("LiteSmoothTransitionsInfo")));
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
                            hk6 hk6Var = (hk6) arrayList.get(U);
                            int i2 = hk6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((lk6) childAt).a();
                                }
                            } else {
                                mk6 mk6Var = (mk6) childAt;
                                ImageView imageView = mk6Var.e;
                                nk6 nk6Var = mk6Var.H;
                                int i3 = hk6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    mk6Var.w = z;
                                    if (z) {
                                        mk6Var.c(hk6Var, true);
                                        int g0 = nk6Var.g0(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (g0 >= 0 && nk6Var.n[g0]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        wz8.u(animate.rotation(f), i83.h, 240L);
                                    }
                                    mk6Var.f.c(fk6.e(i3), true);
                                } else {
                                    mk6Var.h.a(fk6.e(i3), true);
                                }
                                mk6Var.b(fk6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !fk6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = fk6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        fk6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        fk6.k();
        rm.s();
        j6c.s1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
