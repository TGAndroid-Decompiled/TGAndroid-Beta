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
public final class t96 extends e {
    public FrameLayout a;
    public l99 b;
    public a66 c;
    public e93 d;
    public w21 e;
    public int f;
    public final ik3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public t96() {
        super(null);
        this.h = new ik3(this, (byte) 23);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    public final int X(int i) {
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

    public final void Y(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((n96) arrayList.get(i2)).e == i) {
                    this.b.i1(new vg(this, i2, (byte) 11), 700, true);
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void Z(int i) {
        int X = X(i);
        if (X == -1) {
            return;
        }
        this.n[X] = true;
        b0();
        a0();
    }

    public final void a0() {
        String a0;
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new n96(1, 0, 0, 0, null));
        if (l96.c() <= 0) {
            a0 = sc6.M0(2131748617, null);
        } else if (l96.c() >= 100) {
            a0 = sc6.M0(2131748616, null);
        } else {
            a0 = sc6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(l96.c())));
        }
        arrayList2.add(new n96(2, 0, 0, 0, a0));
        arrayList2.add(new n96(0, 0, 0, 0, sc6.M0(2131748594, null)));
        arrayList2.add(n96.c(2131232046, 3, sc6.M0(2131748596, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(n96.b(1, sc6.M0(2131748608, null)));
            arrayList2.add(n96.b(2, sc6.M0(2131748610, null)));
        }
        arrayList2.add(n96.c(2131232044, 28700, sc6.M0(2131748601, null)));
        if (zArr[1]) {
            arrayList2.add(n96.b(16388, sc6.M0(2131748608, null)));
            arrayList2.add(n96.b(8200, sc6.M0(2131748607, null)));
            arrayList2.add(n96.b(4112, sc6.M0(2131748610, null)));
        }
        arrayList2.add(n96.c(2131232024, this.f, sc6.M0(2131748602, null)));
        if (zArr[2]) {
            arrayList2.add(n96.b(32, sc6.N0("LiteOptionsBackground")));
            if (!gl.P1()) {
                arrayList2.add(n96.b(64, sc6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(n96.b(128, sc6.N0("LiteOptionsSpoiler")));
            if (kha.o() < 1) {
                boolean z = g11.a;
            } else {
                arrayList2.add(n96.b(256, sc6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (kha.o() < 1) {
                    boolean z2 = g11.a;
                } else {
                    arrayList2.add(n96.b(262144, sc6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(n96.b(32768, sc6.N0("LiteOptionsScale")));
            if (xpb.c()) {
                arrayList2.add(n96.b(65536, sc6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(n96.c(2131232028, 512, sc6.M0(2131748603, null)));
        arrayList2.add(n96.c(2131232048, 1024, sc6.M0(2131748606, null)));
        arrayList2.add(n96.c(2131232035, 2048, sc6.M0(2131748609, null)));
        arrayList2.add(n96.c(2131232546, 131072, sc6.M0(2131748599, null)));
        arrayList2.add(new n96(2, 0, 0, 0, ""));
        arrayList2.add(new n96(5, 0, 0, 1, sc6.M0(2131748592, null)));
        arrayList2.add(new n96(2, 0, 0, 0, sc6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void b0() {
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
                            n96 n96Var = (n96) arrayList.get(S);
                            int i2 = n96Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((r96) childAt).a();
                                }
                            } else {
                                s96 s96Var = (s96) childAt;
                                ImageView imageView = s96Var.e;
                                t96 t96Var = s96Var.E;
                                int i3 = n96Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    s96Var.w = z;
                                    if (z) {
                                        s96Var.c(n96Var, true);
                                        int X = t96Var.X(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (X >= 0 && t96Var.n[X]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        km8.t(animate.rotation(f), t43.h, 240L);
                                    }
                                    s96Var.f.c(l96.e(i3), true);
                                } else {
                                    s96Var.h.a(l96.e(i3), true);
                                }
                                s96Var.b(l96.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !l96.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(sc6.M0(2131746787, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 4));
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new FrameLayout(context);
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        l99 l99Var2 = this.b;
        a66 a66Var = new a66();
        this.c = a66Var;
        l99Var2.setLayoutManager(a66Var);
        l99 l99Var3 = this.b;
        e93 e93Var = new e93(this, (byte) 1);
        this.d = e93Var;
        l99Var3.setAdapter(e93Var);
        this.b.setSectionsDrawBackground(true);
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        this.b.setItemAnimator(ic3Var);
        this.a.addView(this.b, que.c(-1.0f, -1));
        this.b.setOnItemClickListener(new b15(this, (byte) 25));
        this.fragmentView = this.a;
        if (gl.P1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        a0();
        return this.fragmentView;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = l96.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        l96.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        l96.k();
        vl.t();
        pqb.s1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
