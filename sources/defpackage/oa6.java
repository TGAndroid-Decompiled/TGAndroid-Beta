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
public final class oa6 extends e {
    public FrameLayout a;
    public u99 b;
    public v66 c;
    public da3 d;
    public v31 e;
    public int f;
    public final gl3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public oa6() {
        super(null);
        this.h = new gl3(this, (byte) 23);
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
                if (((ia6) arrayList.get(i2)).e == i) {
                    this.b.h1(new wh(this, i2, (byte) 11), 700, true);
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
        arrayList2.add(new ia6(1, 0, 0, 0, null));
        if (ga6.c() <= 0) {
            a0 = nd6.M0(2131748593, null);
        } else if (ga6.c() >= 100) {
            a0 = nd6.M0(2131748592, null);
        } else {
            a0 = nd6.a0(null, null, 2131748594, String.format("%d%%", Integer.valueOf(ga6.c())));
        }
        arrayList2.add(new ia6(2, 0, 0, 0, a0));
        arrayList2.add(new ia6(0, 0, 0, 0, nd6.M0(2131748570, null)));
        arrayList2.add(ia6.c(2131232044, 3, nd6.M0(2131748572, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(ia6.b(1, nd6.M0(2131748584, null)));
            arrayList2.add(ia6.b(2, nd6.M0(2131748586, null)));
        }
        arrayList2.add(ia6.c(2131232042, 28700, nd6.M0(2131748577, null)));
        if (zArr[1]) {
            arrayList2.add(ia6.b(16388, nd6.M0(2131748584, null)));
            arrayList2.add(ia6.b(8200, nd6.M0(2131748583, null)));
            arrayList2.add(ia6.b(4112, nd6.M0(2131748586, null)));
        }
        arrayList2.add(ia6.c(2131232022, this.f, nd6.M0(2131748578, null)));
        if (zArr[2]) {
            arrayList2.add(ia6.b(32, nd6.N0("LiteOptionsBackground")));
            if (!hm.O1()) {
                arrayList2.add(ia6.b(64, nd6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(ia6.b(128, nd6.N0("LiteOptionsSpoiler")));
            if (rha.o() < 1) {
                boolean z = f21.a;
            } else {
                arrayList2.add(ia6.b(256, nd6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (rha.o() < 1) {
                    boolean z2 = f21.a;
                } else {
                    arrayList2.add(ia6.b(262144, nd6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(ia6.b(32768, nd6.N0("LiteOptionsScale")));
            if (iqb.c()) {
                arrayList2.add(ia6.b(65536, nd6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(ia6.c(2131232026, 512, nd6.M0(2131748579, null)));
        arrayList2.add(ia6.c(2131232046, 1024, nd6.M0(2131748582, null)));
        arrayList2.add(ia6.c(2131232033, 2048, nd6.M0(2131748585, null)));
        arrayList2.add(ia6.c(2131232544, 131072, nd6.M0(2131748575, null)));
        arrayList2.add(new ia6(2, 0, 0, 0, ""));
        arrayList2.add(new ia6(5, 0, 0, 1, nd6.M0(2131748568, null)));
        arrayList2.add(new ia6(2, 0, 0, 0, nd6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131746763, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 4));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231245);
        }
        this.a = new FrameLayout(context);
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        u99 u99Var2 = this.b;
        v66 v66Var = new v66();
        this.c = v66Var;
        u99Var2.setLayoutManager(v66Var);
        u99 u99Var3 = this.b;
        da3 da3Var = new da3(this, (byte) 1);
        this.d = da3Var;
        u99Var3.setAdapter(da3Var);
        this.b.setSectionsDrawBackground(true);
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.b.setItemAnimator(hd3Var);
        this.a.addView(this.b, dve.c(-1.0f, -1));
        this.b.setOnItemClickListener(new ux4(this, (byte) 28));
        this.fragmentView = this.a;
        if (hm.O1()) {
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
                    int S = RecyclerView.S(childAt);
                    if (S >= 0) {
                        ArrayList arrayList = this.s;
                        if (S < arrayList.size()) {
                            ia6 ia6Var = (ia6) arrayList.get(S);
                            int i2 = ia6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((ma6) childAt).a();
                                }
                            } else {
                                na6 na6Var = (na6) childAt;
                                ImageView imageView = na6Var.e;
                                oa6 oa6Var = na6Var.E;
                                int i3 = ia6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    na6Var.w = z;
                                    if (z) {
                                        na6Var.c(ia6Var, true);
                                        int Z = oa6Var.Z(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (Z >= 0 && oa6Var.n[Z]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        um8.t(animate.rotation(f), r53.h, 240L);
                                    }
                                    na6Var.f.c(ga6.e(i3), true);
                                } else {
                                    na6Var.h.a(ga6.e(i3), true);
                                }
                                na6Var.b(ga6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !ga6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = ga6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ga6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ga6.k();
        wm.t();
        brb.s1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
