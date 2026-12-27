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
public final class ql6 extends e {
    public FrameLayout a;
    public oo9 b;
    public xh6 c;
    public sd3 d;
    public q51 e;
    public int f;
    public final eq3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public ql6() {
        super(null);
        this.h = new eq3(this, (byte) 25);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131746632, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 3));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new FrameLayout(context);
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        oo9 oo9Var2 = this.b;
        xh6 xh6Var = new xh6();
        this.c = xh6Var;
        oo9Var2.setLayoutManager(xh6Var);
        oo9 oo9Var3 = this.b;
        sd3 sd3Var = new sd3(this, (byte) 1);
        this.d = sd3Var;
        oo9Var3.setAdapter(sd3Var);
        this.b.setSectionsDrawBackground(true);
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.b.setItemAnimator(lh3Var);
        this.a.addView(this.b, tzg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t55(this, (byte) 29));
        this.fragmentView = this.a;
        if (an.S1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        k0();
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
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
                if (((kl6) arrayList.get(i2)).e == i) {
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
        arrayList2.add(new kl6(1, 0, 0, 0, null));
        if (il6.c() <= 0) {
            a0 = qo6.M0(2131748510, null);
        } else if (il6.c() >= 100) {
            a0 = qo6.M0(2131748509, null);
        } else {
            a0 = qo6.a0(null, null, 2131748511, String.format("%d%%", Integer.valueOf(il6.c())));
        }
        arrayList2.add(new kl6(2, 0, 0, 0, a0));
        arrayList2.add(new kl6(0, 0, 0, 0, qo6.M0(2131748487, null)));
        arrayList2.add(kl6.c(2131232053, 3, qo6.M0(2131748489, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(kl6.b(1, qo6.M0(2131748501, null)));
            arrayList2.add(kl6.b(2, qo6.M0(2131748503, null)));
        }
        arrayList2.add(kl6.c(2131232051, 28700, qo6.M0(2131748494, null)));
        if (zArr[1]) {
            arrayList2.add(kl6.b(16388, qo6.M0(2131748501, null)));
            arrayList2.add(kl6.b(8200, qo6.M0(2131748500, null)));
            arrayList2.add(kl6.b(4112, qo6.M0(2131748503, null)));
        }
        arrayList2.add(kl6.c(2131232031, this.f, qo6.M0(2131748495, null)));
        if (zArr[2]) {
            arrayList2.add(kl6.b(32, qo6.N0("LiteOptionsBackground")));
            if (!an.S1()) {
                arrayList2.add(kl6.b(64, qo6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(kl6.b(128, qo6.N0("LiteOptionsSpoiler")));
            if (pxa.e()) {
                arrayList2.add(kl6.b(256, qo6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (pxa.o() < 1) {
                    boolean z = a41.a;
                } else {
                    arrayList2.add(kl6.b(262144, qo6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(kl6.b(32768, qo6.N0("LiteOptionsScale")));
            if (xqd.c()) {
                arrayList2.add(kl6.b(65536, qo6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(kl6.c(2131232035, 512, qo6.M0(2131748496, null)));
        arrayList2.add(kl6.c(2131232055, 1024, qo6.M0(2131748499, null)));
        arrayList2.add(kl6.c(2131232042, 2048, qo6.M0(2131748502, null)));
        arrayList2.add(kl6.c(2131232558, 131072, qo6.M0(2131748492, null)));
        arrayList2.add(new kl6(2, 0, 0, 0, ""));
        arrayList2.add(new kl6(5, 0, 0, 1, qo6.M0(2131748485, null)));
        arrayList2.add(new kl6(2, 0, 0, 0, qo6.N0("LiteSmoothTransitionsInfo")));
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
                            kl6 kl6Var = (kl6) arrayList.get(U);
                            int i2 = kl6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((ol6) childAt).a();
                                }
                            } else {
                                pl6 pl6Var = (pl6) childAt;
                                ImageView imageView = pl6Var.e;
                                ql6 ql6Var = pl6Var.H;
                                int i3 = kl6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    pl6Var.w = z;
                                    if (z) {
                                        pl6Var.c(kl6Var, true);
                                        int h0 = ql6Var.h0(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (h0 >= 0 && ql6Var.n[h0]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        g19.u(animate.rotation(f), d93.h, 240L);
                                    }
                                    pl6Var.f.c(il6.e(i3), true);
                                } else {
                                    pl6Var.h.a(il6.e(i3), true);
                                }
                                pl6Var.b(il6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !il6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = il6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        il6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        il6.k();
        pn.s();
        ord.t1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
