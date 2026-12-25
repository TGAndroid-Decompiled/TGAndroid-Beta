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
public final class ul6 extends e {
    public FrameLayout a;
    public un9 b;
    public bi6 c;
    public yd3 d;
    public u51 e;
    public int f;
    public final jq3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ul6() {
        super(null);
        this.h = new jq3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131746632, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 3));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new FrameLayout(context);
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        un9 un9Var2 = this.b;
        bi6 bi6Var = new bi6();
        this.c = bi6Var;
        un9Var2.setLayoutManager(bi6Var);
        un9 un9Var3 = this.b;
        yd3 yd3Var = new yd3(this, (byte) 1);
        this.d = yd3Var;
        un9Var3.setAdapter(yd3Var);
        this.b.setSectionsDrawBackground(true);
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.b.setItemAnimator(rh3Var);
        this.a.addView(this.b, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new w55(this, (byte) 29));
        this.fragmentView = this.a;
        if (cn.S1()) {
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
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((ol6) arrayList.get(i2)).e == i) {
                    this.b.k1(new ri(this, i2, (byte) 11));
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
        arrayList2.add(new ol6(1, 0, 0, 0, null));
        if (ml6.c() <= 0) {
            a0 = uo6.M0(2131748510, null);
        } else if (ml6.c() >= 100) {
            a0 = uo6.M0(2131748509, null);
        } else {
            a0 = uo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(ml6.c())));
        }
        arrayList2.add(new ol6(2, 0, 0, 0, a0));
        arrayList2.add(new ol6(0, 0, 0, 0, uo6.M0(2131748487, null)));
        arrayList2.add(ol6.c(2131232053, 3, uo6.M0(2131748489, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(ol6.b(1, uo6.M0(2131748501, null)));
            arrayList2.add(ol6.b(2, uo6.M0(2131748503, null)));
        }
        arrayList2.add(ol6.c(2131232051, 28700, uo6.M0(2131748494, null)));
        if (zArr[1]) {
            arrayList2.add(ol6.b(16388, uo6.M0(2131748501, null)));
            arrayList2.add(ol6.b(8200, uo6.M0(2131748500, null)));
            arrayList2.add(ol6.b(4112, uo6.M0(2131748503, null)));
        }
        arrayList2.add(ol6.c(2131232031, this.f, uo6.M0(2131748495, null)));
        if (zArr[2]) {
            arrayList2.add(ol6.b(32, uo6.N0("LiteOptionsBackground")));
            if (!cn.S1()) {
                arrayList2.add(ol6.b(64, uo6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(ol6.b(128, uo6.N0("LiteOptionsSpoiler")));
            if (xwa.e()) {
                arrayList2.add(ol6.b(256, uo6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (xwa.o() < 1) {
                    boolean z = e41.a;
                } else {
                    arrayList2.add(ol6.b(262144, uo6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(ol6.b(32768, uo6.N0("LiteOptionsScale")));
            if (m6c.c()) {
                arrayList2.add(ol6.b(65536, uo6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(ol6.c(2131232035, 512, uo6.M0(2131748496, null)));
        arrayList2.add(ol6.c(2131232055, 1024, uo6.M0(2131748499, null)));
        arrayList2.add(ol6.c(2131232042, 2048, uo6.M0(2131748502, null)));
        arrayList2.add(ol6.c(2131232558, 131072, uo6.M0(2131748492, null)));
        arrayList2.add(new ol6(2, 0, 0, 0, ""));
        arrayList2.add(new ol6(5, 0, 0, 1, uo6.M0(2131748485, null)));
        arrayList2.add(new ol6(2, 0, 0, 0, uo6.N0("LiteSmoothTransitionsInfo")));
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
                            ol6 ol6Var = (ol6) arrayList.get(U);
                            int i2 = ol6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((sl6) childAt).a();
                                }
                            } else {
                                tl6 tl6Var = (tl6) childAt;
                                ImageView imageView = tl6Var.e;
                                ul6 ul6Var = tl6Var.H;
                                int i3 = ol6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    tl6Var.w = z;
                                    if (z) {
                                        tl6Var.c(ol6Var, true);
                                        int g0 = ul6Var.g0(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (g0 >= 0 && ul6Var.n[g0]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        k09.u(animate.rotation(f), k93.h, 240L);
                                    }
                                    tl6Var.f.c(ml6.e(i3), true);
                                } else {
                                    tl6Var.h.a(ml6.e(i3), true);
                                }
                                tl6Var.b(ml6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !ml6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = ml6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ml6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ml6.k();
        rn.s();
        d7c.t1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
