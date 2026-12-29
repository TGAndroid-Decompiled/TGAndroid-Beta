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
public final class of6 extends e {
    public FrameLayout a;
    public ch9 b;
    public xb6 c;
    public wa3 d;
    public o41 e;
    public int f;
    public final fn3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public of6() {
        super(null);
        this.h = new fn3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131746599, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 3));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new FrameLayout(context);
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        ch9 ch9Var2 = this.b;
        xb6 xb6Var = new xb6();
        this.c = xb6Var;
        ch9Var2.setLayoutManager(xb6Var);
        ch9 ch9Var3 = this.b;
        wa3 wa3Var = new wa3(this, (byte) 3);
        this.d = wa3Var;
        ch9Var3.setAdapter(wa3Var);
        this.b.setSectionsDrawBackground(true);
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.b.setItemAnimator(re3Var);
        this.a.addView(this.b, euh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new b96(this, (byte) 1));
        this.fragmentView = this.a;
        if (nm.S1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        k0();
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final int h0(int i) {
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

    public final void i0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((if6) arrayList.get(i2)).e == i) {
                    this.b.k1(new oi(this, i2, (byte) 11));
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
        int h0 = h0(i);
        if (h0 == -1) {
            return;
        }
        this.n[h0] = true;
        l0();
        k0();
    }

    public final void k0() {
        String a0;
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new if6(1, 0, 0, 0, null));
        if (tuh.c() <= 0) {
            a0 = fj6.M0(2131748507, null);
        } else if (tuh.c() >= 100) {
            a0 = fj6.M0(2131748506, null);
        } else {
            a0 = fj6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(tuh.c())));
        }
        arrayList2.add(new if6(2, 0, 0, 0, a0));
        arrayList2.add(new if6(0, 0, 0, 0, fj6.M0(2131748484, null)));
        arrayList2.add(if6.c(2131232053, 3, fj6.M0(2131748486, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(if6.b(1, fj6.M0(2131748498, null)));
            arrayList2.add(if6.b(2, fj6.M0(2131748500, null)));
        }
        arrayList2.add(if6.c(2131232051, 28700, fj6.M0(2131748491, null)));
        if (zArr[1]) {
            arrayList2.add(if6.b(16388, fj6.M0(2131748498, null)));
            arrayList2.add(if6.b(8200, fj6.M0(2131748497, null)));
            arrayList2.add(if6.b(4112, fj6.M0(2131748500, null)));
        }
        arrayList2.add(if6.c(2131232031, this.f, fj6.M0(2131748492, null)));
        if (zArr[2]) {
            arrayList2.add(if6.b(32, fj6.N0("LiteOptionsBackground")));
            if (!nm.S1()) {
                arrayList2.add(if6.b(64, fj6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(if6.b(128, fj6.N0("LiteOptionsSpoiler")));
            if (apa.e()) {
                arrayList2.add(if6.b(256, fj6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (apa.o() < 1) {
                    boolean z = z21.a;
                } else {
                    arrayList2.add(if6.b(262144, fj6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(if6.b(32768, fj6.N0("LiteOptionsScale")));
            if (hle.c()) {
                arrayList2.add(if6.b(65536, fj6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(if6.c(2131232035, 512, fj6.M0(2131748493, null)));
        arrayList2.add(if6.c(2131232055, 1024, fj6.M0(2131748496, null)));
        arrayList2.add(if6.c(2131232042, 2048, fj6.M0(2131748499, null)));
        arrayList2.add(if6.c(2131232558, 131072, fj6.M0(2131748489, null)));
        arrayList2.add(new if6(2, 0, 0, 0, ""));
        arrayList2.add(new if6(5, 0, 0, 1, fj6.M0(2131748482, null)));
        arrayList2.add(new if6(2, 0, 0, 0, fj6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void l0() {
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
                            if6 if6Var = (if6) arrayList.get(U);
                            int i2 = if6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((mf6) childAt).a();
                                }
                            } else {
                                nf6 nf6Var = (nf6) childAt;
                                ImageView imageView = nf6Var.e;
                                of6 of6Var = nf6Var.H;
                                int i3 = if6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    nf6Var.w = z;
                                    if (z) {
                                        nf6Var.c(if6Var, true);
                                        int h0 = of6Var.h0(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (h0 >= 0 && of6Var.n[h0]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        nu8.u(animate.rotation(f), i63.h, 240L);
                                    }
                                    nf6Var.f.c(tuh.e(i3), true);
                                } else {
                                    nf6Var.h.a(tuh.e(i3), true);
                                }
                                nf6Var.b(tuh.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !tuh.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = tuh.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        tuh.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        tuh.k();
        cn.s();
        yle.t1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
