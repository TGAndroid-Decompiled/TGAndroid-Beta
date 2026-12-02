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
public final class ub6 extends e {
    public FrameLayout a;
    public ub9 b;
    public a86 c;
    public ba3 d;
    public h31 e;
    public int f;
    public final dl3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ub6() {
        super(null);
        this.h = new dl3(this, (byte) 23);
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
                if (((ob6) arrayList.get(i2)).e == i) {
                    this.b.j1(new vg(this, i2, (byte) 11), 700, true);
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
        arrayList2.add(new ob6(1, 0, 0, 0, null));
        if (mb6.c() <= 0) {
            a0 = ue6.M0(2131748614, null);
        } else if (mb6.c() >= 100) {
            a0 = ue6.M0(2131748613, null);
        } else {
            a0 = ue6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(mb6.c())));
        }
        arrayList2.add(new ob6(2, 0, 0, 0, a0));
        arrayList2.add(new ob6(0, 0, 0, 0, ue6.M0(2131748591, null)));
        arrayList2.add(ob6.c(2131232046, 3, ue6.M0(2131748593, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(ob6.b(1, ue6.M0(2131748605, null)));
            arrayList2.add(ob6.b(2, ue6.M0(2131748607, null)));
        }
        arrayList2.add(ob6.c(2131232044, 28700, ue6.M0(2131748598, null)));
        if (zArr[1]) {
            arrayList2.add(ob6.b(16388, ue6.M0(2131748605, null)));
            arrayList2.add(ob6.b(8200, ue6.M0(2131748604, null)));
            arrayList2.add(ob6.b(4112, ue6.M0(2131748607, null)));
        }
        arrayList2.add(ob6.c(2131232024, this.f, ue6.M0(2131748599, null)));
        if (zArr[2]) {
            arrayList2.add(ob6.b(32, ue6.N0("LiteOptionsBackground")));
            if (!gl.P1()) {
                arrayList2.add(ob6.b(64, ue6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(ob6.b(128, ue6.N0("LiteOptionsSpoiler")));
            if (wja.o() < 1) {
                boolean z = r11.a;
            } else {
                arrayList2.add(ob6.b(256, ue6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (wja.o() < 1) {
                    boolean z2 = r11.a;
                } else {
                    arrayList2.add(ob6.b(262144, ue6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(ob6.b(32768, ue6.N0("LiteOptionsScale")));
            if (msb.c()) {
                arrayList2.add(ob6.b(65536, ue6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(ob6.c(2131232028, 512, ue6.M0(2131748600, null)));
        arrayList2.add(ob6.c(2131232048, 1024, ue6.M0(2131748603, null)));
        arrayList2.add(ob6.c(2131232035, 2048, ue6.M0(2131748606, null)));
        arrayList2.add(ob6.c(2131232547, 131072, ue6.M0(2131748596, null)));
        arrayList2.add(new ob6(2, 0, 0, 0, ""));
        arrayList2.add(new ob6(5, 0, 0, 1, ue6.M0(2131748589, null)));
        arrayList2.add(new ob6(2, 0, 0, 0, ue6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131746782, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 3));
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new FrameLayout(context);
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        ub9 ub9Var2 = this.b;
        a86 a86Var = new a86();
        this.c = a86Var;
        ub9Var2.setLayoutManager(a86Var);
        ub9 ub9Var3 = this.b;
        ba3 ba3Var = new ba3(this, (byte) 1);
        this.d = ba3Var;
        ub9Var3.setAdapter(ba3Var);
        this.b.setSectionsDrawBackground(true);
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.b.setItemAnimator(fd3Var);
        this.a.addView(this.b, vxe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t25(this, (byte) 25));
        this.fragmentView = this.a;
        if (gl.P1()) {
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
                            ob6 ob6Var = (ob6) arrayList.get(S);
                            int i2 = ob6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((sb6) childAt).a();
                                }
                            } else {
                                tb6 tb6Var = (tb6) childAt;
                                ImageView imageView = tb6Var.e;
                                ub6 ub6Var = tb6Var.E;
                                int i3 = ob6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    tb6Var.w = z;
                                    if (z) {
                                        tb6Var.c(ob6Var, true);
                                        int Z = ub6Var.Z(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (Z >= 0 && ub6Var.n[Z]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        zo8.t(animate.rotation(f), q53.h, 240L);
                                    }
                                    tb6Var.f.c(mb6.e(i3), true);
                                } else {
                                    tb6Var.h.a(mb6.e(i3), true);
                                }
                                tb6Var.b(mb6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !mb6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = mb6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        mb6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        mb6.k();
        vl.t();
        etb.s1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
