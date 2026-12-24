package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.c;
public final class fp6 extends e {
    public o82 a;
    public bi9 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;

    public final void Z(int i) {
        Integer num = null;
        if (i == this.c) {
            int i2 = 0;
            for (int i3 = 3; i3 >= 0; i3--) {
                if (!znc.h(i3).o()) {
                    i2++;
                    if (num == null) {
                        num = Integer.valueOf(i3);
                    }
                }
            }
            if (!znc.n()) {
                i2--;
            }
            if (i2 > 0 && num != null) {
                presentFragment(new cp6(num.intValue()));
            } else if (!znc.n()) {
                showDialog(new qb6(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (i == this.d) {
            presentFragment(PasscodeActivity.n0());
        } else if (i == this.e) {
            presentFragment(new i81());
        } else if (i == this.f) {
            presentFragment(new x8(3));
        } else if (i == this.h) {
            showDialog(dk.R(this, null));
        } else if (i == this.r && getParentActivity() != null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(500L);
            int i4 = this.currentAccount;
            xo6 xo6Var = new xo6(this, deVar, (byte) 1);
            c[] cVarArr = c.U;
            if (!pk7.u1(i4).n4.B0.f) {
                xo6Var.run();
            } else {
                bm.g3(new d33(i4, xo6Var, (byte) 12));
            }
        }
    }

    public final void a0(defpackage.de r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp6.a0(de):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.j7));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final void b0() {
        pk7.u1(this.currentAccount).M3(1);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131748410, null));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 6));
        this.a = new o82(this, context, (byte) 6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new cc6(1, false));
        frameLayout.addView(this.b, o6f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ep6(this));
        this.b.z1();
        this.b.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ot3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        this.w = 1;
        if (znc.c() < 4) {
            int i = this.w;
            this.w = i + 1;
            this.c = i;
        } else {
            this.c = -1;
        }
        if (hqa.q.length() <= 0) {
            int i2 = this.w;
            this.w = i2 + 1;
            this.d = i2;
        } else {
            this.d = -1;
        }
        int i3 = this.w;
        this.e = i3;
        this.f = i3 + 1;
        this.h = i3 + 2;
        this.n = i3 + 3;
        this.r = i3 + 4;
        this.w = i3 + 6;
        this.s = i3 + 5;
        return true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.a;
        if (o82Var != null) {
            o82Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
