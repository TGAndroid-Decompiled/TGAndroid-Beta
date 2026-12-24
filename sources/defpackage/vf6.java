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
public final class vf6 extends e {
    public FrameLayout a;
    public bi9 b;
    public cc6 c;
    public lb3 d;
    public b41 e;
    public int f;
    public final zh3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public vf6() {
        super(null);
        this.h = new zh3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    public final int Z(int i) {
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

    public final void a0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((pf6) arrayList.get(i2)).e == i) {
                    this.b.k1(new qh(this, i2, (byte) 9));
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void b0(int i) {
        int Z = Z(i);
        if (Z == -1) {
            return;
        }
        this.n[Z] = true;
        d0();
        c0();
    }

    public final void c0() {
        String a0;
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new pf6(1, 0, 0, 0, null));
        if (nf6.c() <= 0) {
            a0 = wi6.M0(2131748540, null);
        } else if (nf6.c() >= 100) {
            a0 = wi6.M0(2131748539, null);
        } else {
            a0 = wi6.a0(null, null, 2131748541, String.format("%d%%", Integer.valueOf(nf6.c())));
        }
        arrayList2.add(new pf6(2, 0, 0, 0, a0));
        arrayList2.add(new pf6(0, 0, 0, 0, wi6.M0(2131748517, null)));
        arrayList2.add(pf6.c(2131232052, 3, wi6.M0(2131748519, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(pf6.b(1, wi6.M0(2131748531, null)));
            arrayList2.add(pf6.b(2, wi6.M0(2131748533, null)));
        }
        arrayList2.add(pf6.c(2131232050, 28700, wi6.M0(2131748524, null)));
        if (zArr[1]) {
            arrayList2.add(pf6.b(16388, wi6.M0(2131748531, null)));
            arrayList2.add(pf6.b(8200, wi6.M0(2131748530, null)));
            arrayList2.add(pf6.b(4112, wi6.M0(2131748533, null)));
        }
        arrayList2.add(pf6.c(2131232030, this.f, wi6.M0(2131748525, null)));
        if (zArr[2]) {
            arrayList2.add(pf6.b(32, wi6.N0("LiteOptionsBackground")));
            if (!bm.S1()) {
                arrayList2.add(pf6.b(64, wi6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(pf6.b(128, wi6.N0("LiteOptionsSpoiler")));
            if (hqa.e()) {
                arrayList2.add(pf6.b(256, wi6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (hqa.o() < 1) {
                    boolean z = l21.a;
                } else {
                    arrayList2.add(pf6.b(262144, wi6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(pf6.b(32768, wi6.N0("LiteOptionsScale")));
            if (wzb.c()) {
                arrayList2.add(pf6.b(65536, wi6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(pf6.c(2131232034, 512, wi6.M0(2131748526, null)));
        arrayList2.add(pf6.c(2131232054, 1024, wi6.M0(2131748529, null)));
        arrayList2.add(pf6.c(2131232041, 2048, wi6.M0(2131748532, null)));
        arrayList2.add(pf6.c(2131232557, 131072, wi6.M0(2131748522, null)));
        arrayList2.add(new pf6(2, 0, 0, 0, ""));
        arrayList2.add(new pf6(5, 0, 0, 1, wi6.M0(2131748515, null)));
        arrayList2.add(new pf6(2, 0, 0, 0, wi6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131746660, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 3));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.a = new FrameLayout(context);
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        bi9 bi9Var2 = this.b;
        cc6 cc6Var = new cc6();
        this.c = cc6Var;
        bi9Var2.setLayoutManager(cc6Var);
        bi9 bi9Var3 = this.b;
        lb3 lb3Var = new lb3(this, (byte) 1);
        this.d = lb3Var;
        bi9Var3.setAdapter(lb3Var);
        this.b.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        this.a.addView(this.b, o6f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new c45(this, (byte) 26));
        this.fragmentView = this.a;
        if (bm.S1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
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
                            pf6 pf6Var = (pf6) arrayList.get(U);
                            int i2 = pf6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((tf6) childAt).a();
                                }
                            } else {
                                uf6 uf6Var = (uf6) childAt;
                                ImageView imageView = uf6Var.e;
                                vf6 vf6Var = uf6Var.E;
                                int i3 = pf6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    uf6Var.w = z;
                                    if (z) {
                                        uf6Var.c(pf6Var, true);
                                        int Z = vf6Var.Z(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (Z >= 0 && vf6Var.n[Z]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        vu8.u(animate.rotation(f), a73.h, 240L);
                                    }
                                    uf6Var.f.c(nf6.e(i3), true);
                                } else {
                                    uf6Var.h.a(nf6.e(i3), true);
                                }
                                uf6Var.b(nf6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !nf6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = nf6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        nf6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nf6.k();
        qm.s();
        p0c.s1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
