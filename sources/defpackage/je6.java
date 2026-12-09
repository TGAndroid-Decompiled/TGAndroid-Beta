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
public final class je6 extends e {
    public FrameLayout a;
    public hf9 b;
    public ra6 c;
    public eb3 d;
    public e41 e;
    public int f;
    public final gm3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public je6() {
        super(null);
        this.h = new gm3(this, (byte) 23);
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
                if (((de6) arrayList.get(i2)).e == i) {
                    this.b.j1(new qh(this, i2, (byte) 11));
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
        arrayList2.add(new de6(1, 0, 0, 0, null));
        if (be6.c() <= 0) {
            a0 = kh6.M0(2131748606, null);
        } else if (be6.c() >= 100) {
            a0 = kh6.M0(2131748605, null);
        } else {
            a0 = kh6.a0(null, null, 2131748607, String.format("%d%%", Integer.valueOf(be6.c())));
        }
        arrayList2.add(new de6(2, 0, 0, 0, a0));
        arrayList2.add(new de6(0, 0, 0, 0, kh6.M0(2131748583, null)));
        arrayList2.add(de6.c(2131232048, 3, kh6.M0(2131748585, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(de6.b(1, kh6.M0(2131748597, null)));
            arrayList2.add(de6.b(2, kh6.M0(2131748599, null)));
        }
        arrayList2.add(de6.c(2131232046, 28700, kh6.M0(2131748590, null)));
        if (zArr[1]) {
            arrayList2.add(de6.b(16388, kh6.M0(2131748597, null)));
            arrayList2.add(de6.b(8200, kh6.M0(2131748596, null)));
            arrayList2.add(de6.b(4112, kh6.M0(2131748599, null)));
        }
        arrayList2.add(de6.c(2131232026, this.f, kh6.M0(2131748591, null)));
        if (zArr[2]) {
            arrayList2.add(de6.b(32, kh6.N0("LiteOptionsBackground")));
            if (!bm.R1()) {
                arrayList2.add(de6.b(64, kh6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(de6.b(128, kh6.N0("LiteOptionsSpoiler")));
            if (bna.e()) {
                arrayList2.add(de6.b(256, kh6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (bna.o() < 1) {
                    boolean z = o21.a;
                } else {
                    arrayList2.add(de6.b(262144, kh6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(de6.b(32768, kh6.N0("LiteOptionsScale")));
            if (vvb.c()) {
                arrayList2.add(de6.b(65536, kh6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(de6.c(2131232030, 512, kh6.M0(2131748592, null)));
        arrayList2.add(de6.c(2131232050, 1024, kh6.M0(2131748595, null)));
        arrayList2.add(de6.c(2131232037, 2048, kh6.M0(2131748598, null)));
        arrayList2.add(de6.c(2131232553, 131072, kh6.M0(2131748588, null)));
        arrayList2.add(new de6(2, 0, 0, 0, ""));
        arrayList2.add(new de6(5, 0, 0, 1, kh6.M0(2131748581, null)));
        arrayList2.add(new de6(2, 0, 0, 0, kh6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131746734, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 3));
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new FrameLayout(context);
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        hf9 hf9Var2 = this.b;
        ra6 ra6Var = new ra6();
        this.c = ra6Var;
        hf9Var2.setLayoutManager(ra6Var);
        hf9 hf9Var3 = this.b;
        eb3 eb3Var = new eb3(this, (byte) 1);
        this.d = eb3Var;
        hf9Var3.setAdapter(eb3Var);
        this.b.setSectionsDrawBackground(true);
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.b.setItemAnimator(je3Var);
        this.a.addView(this.b, k1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new c35(this, (byte) 26));
        this.fragmentView = this.a;
        if (bm.R1()) {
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
                            de6 de6Var = (de6) arrayList.get(S);
                            int i2 = de6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((he6) childAt).a();
                                }
                            } else {
                                ie6 ie6Var = (ie6) childAt;
                                ImageView imageView = ie6Var.e;
                                je6 je6Var = ie6Var.E;
                                int i3 = de6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    ie6Var.w = z;
                                    if (z) {
                                        ie6Var.c(de6Var, true);
                                        int Z = je6Var.Z(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (Z >= 0 && je6Var.n[Z]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        js8.t(animate.rotation(f), t63.h, 240L);
                                    }
                                    ie6Var.f.c(be6.e(i3), true);
                                } else {
                                    ie6Var.h.a(be6.e(i3), true);
                                }
                                ie6Var.b(be6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !be6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = be6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        be6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        be6.k();
        qm.t();
        nwb.u1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
