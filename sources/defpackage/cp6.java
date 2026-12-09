package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class cp6 extends zqc implements zu7, ab4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public ajc G;
    public z05 H;
    public FrameLayout I;
    public fp6 J;
    public qm0 K;
    public zo6 L;
    public Integer M;
    public bm3 N;
    public y45[] O;
    public int P;
    public int Q;
    public int R;
    public t7d S;
    public boolean T;
    public yl5 U;
    public boolean V;
    public final s45 W;
    public final v45 X;
    public final v45 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final nn0 F = new nn0(0, this, t63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final xo6 b0 = new xo6(this, (byte) 0);

    public cp6() {
        if (Build.VERSION.SDK_INT >= 31) {
            v45 v45Var = new v45(null);
            w41 w41Var = new w41(this, false);
            if (v45Var.c == null) {
                v45Var.c = new ji9(v45Var.b, w41Var);
            }
            this.X = v45Var;
            v45 v45Var2 = new v45(null);
            w41 w41Var2 = new w41(this, true);
            if (v45Var2.c == null) {
                v45Var2.c = new ji9(v45Var2.b, w41Var2);
            }
            this.Y = v45Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new s45();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        ez ezVar = new ez(this, (byte) 11);
        setBulletinDelegate(ezVar);
        e41.a(this.b, ezVar);
    }

    @Override
    public final e a0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new zs7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        } else if (i == 2) {
            if (this.x) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("needFinishFragment", false);
                bundle2.putBoolean("hasMainTabs", true);
                return new ta1(bundle2);
            }
            return new tja(lu2.k("hasMainTabs", true));
        } else if (i == z) {
            bm3 bm3Var = new bm3(lu2.k("hasMainTabs", true));
            this.N = bm3Var;
            bm3Var.K3 = new cv4(this);
            return bm3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", njc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.h5));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override
    public final boolean canBeginSlide() {
        e c02 = c0();
        if (c02 != null && c02.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        super.createView(context);
        fp6 fp6Var = new fp6(context, this.resourceProvider);
        this.J = fp6Var;
        fp6Var.setClipChildren(false);
        this.J.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.J.setMaxWidth(bm.M(344.0f));
        y45[] y45VarArr = new y45[6];
        this.O = y45VarArr;
        y45VarArr[0] = y45.c(context, this.resourceProvider, x45.r, 2131748442);
        this.O[1] = y45.c(context, this.resourceProvider, x45.h, 2131747932);
        this.O[2] = y45.c(context, this.resourceProvider, x45.f, 2131748441);
        this.O[3] = y45.c(context, this.resourceProvider, x45.s, 2131745159);
        this.O[4] = y45.c(context, this.resourceProvider, x45.n, 2131748443);
        y45[] y45VarArr2 = this.O;
        iwb iwbVar = this.resourceProvider;
        int i = this.currentAccount;
        y45 y45Var = new y45(context);
        y45Var.a.setText(kh6.M0(2131748440, null));
        y45Var.b.setVisibility(8);
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(njc.h(i).e()));
        zc0 zc0Var = new zc0(0, X1);
        lf0 lf0Var = new lf0(context);
        lf0Var.g(X1, zc0Var);
        lf0Var.setRoundRadius(bm.M(11.0f));
        y45Var.c = lf0Var;
        y45Var.addView(lf0Var, k1f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        y45Var.x = nwb.w0(nwb.Rl, iwbVar);
        y45Var.s = nwb.w0(nwb.Pl, iwbVar);
        y45Var.w = nwb.w0(nwb.Ql, iwbVar);
        y45Var.a();
        y45VarArr2[5] = y45Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final cp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                cp6 cp6Var = this.b;
                switch (b) {
                    case 0:
                        return cp6Var.s0(view);
                    case 1:
                        SparseArray sparseArray = cp6Var.a;
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null || !cp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((xqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof zs7) {
                                    zs7 zs7Var = (zs7) eVar;
                                    zs7Var.presentFragment(new xt7(new so4(zs7Var, (byte) 19)));
                                } else {
                                    i2++;
                                }
                            } else {
                                cp6Var.presentFragment(new xt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K = wz5.K(cp6Var, view);
                        K.b(2131232109, kh6.M0(2131748018, null), new xo6(cp6Var, (byte) 5), false);
                        K.b(2131232093, kh6.M0(2131743024, null), new xo6(cp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b0.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K2 = wz5.K(cp6Var, view);
                        K2.b(2131231778, kh6.M0(2131749228, null), new xo6(cp6Var, (byte) 3), false);
                        K2.b(2131232063, kh6.M0(2131749060, null), new xo6(cp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable b02 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b02.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        cp6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final cp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                cp6 cp6Var = this.b;
                switch (b) {
                    case 0:
                        return cp6Var.s0(view);
                    case 1:
                        SparseArray sparseArray = cp6Var.a;
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null || !cp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((xqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof zs7) {
                                    zs7 zs7Var = (zs7) eVar;
                                    zs7Var.presentFragment(new xt7(new so4(zs7Var, (byte) 19)));
                                } else {
                                    i2++;
                                }
                            } else {
                                cp6Var.presentFragment(new xt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K = wz5.K(cp6Var, view);
                        K.b(2131232109, kh6.M0(2131748018, null), new xo6(cp6Var, (byte) 5), false);
                        K.b(2131232093, kh6.M0(2131743024, null), new xo6(cp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b0.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K2 = wz5.K(cp6Var, view);
                        K2.b(2131231778, kh6.M0(2131749228, null), new xo6(cp6Var, (byte) 3), false);
                        K2.b(2131232063, kh6.M0(2131749060, null), new xo6(cp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable b02 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b02.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        cp6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final cp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                cp6 cp6Var = this.b;
                switch (b) {
                    case 0:
                        return cp6Var.s0(view);
                    case 1:
                        SparseArray sparseArray = cp6Var.a;
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null || !cp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((xqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof zs7) {
                                    zs7 zs7Var = (zs7) eVar;
                                    zs7Var.presentFragment(new xt7(new so4(zs7Var, (byte) 19)));
                                } else {
                                    i2++;
                                }
                            } else {
                                cp6Var.presentFragment(new xt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K = wz5.K(cp6Var, view);
                        K.b(2131232109, kh6.M0(2131748018, null), new xo6(cp6Var, (byte) 5), false);
                        K.b(2131232093, kh6.M0(2131743024, null), new xo6(cp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b0.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K2 = wz5.K(cp6Var, view);
                        K2.b(2131231778, kh6.M0(2131749228, null), new xo6(cp6Var, (byte) 3), false);
                        K2.b(2131232063, kh6.M0(2131749060, null), new xo6(cp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable b02 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b02.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        cp6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final cp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                cp6 cp6Var = this.b;
                switch (b) {
                    case 0:
                        return cp6Var.s0(view);
                    case 1:
                        SparseArray sparseArray = cp6Var.a;
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null || !cp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((xqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof zs7) {
                                    zs7 zs7Var = (zs7) eVar;
                                    zs7Var.presentFragment(new xt7(new so4(zs7Var, (byte) 19)));
                                } else {
                                    i2++;
                                }
                            } else {
                                cp6Var.presentFragment(new xt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K = wz5.K(cp6Var, view);
                        K.b(2131232109, kh6.M0(2131748018, null), new xo6(cp6Var, (byte) 5), false);
                        K.b(2131232093, kh6.M0(2131743024, null), new xo6(cp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b0.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K2 = wz5.K(cp6Var, view);
                        K2.b(2131231778, kh6.M0(2131749228, null), new xo6(cp6Var, (byte) 3), false);
                        K2.b(2131232063, kh6.M0(2131749060, null), new xo6(cp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable b02 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b02.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        cp6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final cp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                cp6 cp6Var = this.b;
                switch (b) {
                    case 0:
                        return cp6Var.s0(view);
                    case 1:
                        SparseArray sparseArray = cp6Var.a;
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null || !cp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((xqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof zs7) {
                                    zs7 zs7Var = (zs7) eVar;
                                    zs7Var.presentFragment(new xt7(new so4(zs7Var, (byte) 19)));
                                } else {
                                    i2++;
                                }
                            } else {
                                cp6Var.presentFragment(new xt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K = wz5.K(cp6Var, view);
                        K.b(2131232109, kh6.M0(2131748018, null), new xo6(cp6Var, (byte) 5), false);
                        K.b(2131232093, kh6.M0(2131743024, null), new xo6(cp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b0.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (cp6Var.getParentActivity() == null || cp6Var.getParentActivity() == null) {
                            return false;
                        }
                        wz5 K2 = wz5.K(cp6Var, view);
                        K2.b(2131231778, kh6.M0(2131749228, null), new xo6(cp6Var, (byte) 3), false);
                        K2.b(2131232063, kh6.M0(2131749060, null), new xo6(cp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable b02 = nwb.b0(bm.M(28.0f), cp6Var.getThemedColor(nwb.d6));
                        b02.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        cp6Var.r0(view);
                        return true;
                }
            }
        });
        this.J.Q.add(this.O[0]);
        this.J.Q.add(this.O[1]);
        this.J.Q.add(this.O[2]);
        this.J.Q.add(this.O[4]);
        this.J.Q.add(this.O[5]);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = c0[i2];
            y45 y45Var2 = this.O[i3];
            y45Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(y45Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(nwb.d6);
        s45 s45Var = this.W;
        s45Var.a(themedColor);
        prc prcVar = new prc(this.b);
        q45 q45Var = this.X;
        if (q45Var == null) {
            q45Var = s45Var;
        }
        q45 q45Var2 = this.Y;
        if (q45Var2 == null) {
            q45Var2 = s45Var;
        }
        sm0 sm0Var = new sm0(q45Var, q45Var2, s45Var);
        i46 i46Var = this.b;
        sm0Var.h = prcVar;
        sm0Var.i = i46Var;
        sm0Var.k = true;
        qm0 c = sm0Var.c(this.J, v2e.g(this.resourceProvider), false);
        this.K = c;
        c.s(bm.M(28.0f));
        this.K.r(bm.M(7.666f));
        this.J.setBackground(this.K);
        sm0 sm0Var2 = new sm0(s45Var, s45Var, s45Var);
        i46 i46Var2 = this.b;
        sm0Var2.h = prcVar;
        sm0Var2.i = i46Var2;
        this.L = new View(context);
        zm0 zm0Var = new zm0(sm0Var2.c(this.L, null, false));
        zm0Var.b(bm.M(60.0f), true);
        this.L.setBackground(zm0Var);
        this.b.addView(this.L, k1f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new g20((byte) 1));
        this.I.addView(this.J, k1f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, k1f.e(-1, -2, 80));
        z05 z05Var = new z05(context, (byte) 1);
        this.H = z05Var;
        this.b.addView(z05Var, k1f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        z05 z05Var2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        ajc ajcVar = new ajc(parentActivity, z05Var2);
        this.G = ajcVar;
        ajcVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        v45 v45Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (v45Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            f0();
            p45 f = y35.f();
            if (!f.a) {
                v45Var = null;
            } else if (!f.b || i < 33) {
                v45Var = this.Y;
            }
            if (v45Var != null) {
                v45Var.m(measuredWidth, measuredHeight);
                v45Var.c.a();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y45 y45Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != dv7.L4 && i != 2) {
            if (i == dv7.W4) {
                ajc ajcVar = this.G;
                if (ajcVar != null) {
                    ajcVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == dv7.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = bna.e1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == dv7.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = bna.e1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == dv7.Z1) {
                ajc ajcVar2 = this.G;
                if (ajcVar2 != null) {
                    ajcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == dv7.V4) {
                ajc ajcVar3 = this.G;
                if (ajcVar3 != null && (launchActivity = LaunchActivity.H1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    ajcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == dv7.y4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    xqc xqcVar = (xqc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && xqcVar != null) {
                        xqcVar.a.clearViews();
                    }
                }
                return;
            } else if (i == dv7.l0) {
                y45[] y45VarArr = this.O;
                if (y45VarArr != null && (y45Var = y45VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(njc.h(i5).e()));
                    y45Var.c.g(X1, new zc0(0, X1));
                    return;
                }
                return;
            } else if (i == dv7.U5) {
                g0();
                return;
            } else if (i != dv7.T3 && i != dv7.k5 && i != dv7.T5) {
                return;
            } else {
                h0();
                return;
            }
        }
        View view = this.fragmentView;
        m0((view == null || !view.isAttachedToWindow()) ? false : false);
    }

    public final void e0() {
        float f;
        int themedColor = getThemedColor(nwb.a7);
        int themedColor2 = getThemedColor(nwb.d6);
        yqc yqcVar = this.c;
        if (yqcVar != null) {
            f = yqcVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(vo2.f(f, themedColor, themedColor2));
        zo6 zo6Var = this.L;
        if (zo6Var != null) {
            zo6Var.invalidate();
        }
        qm0 qm0Var = this.K;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        d0();
        zo6 zo6Var2 = this.L;
        if (zo6Var2 != null) {
            zo6Var2.invalidate();
        }
        fp6 fp6Var = this.J;
        if (fp6Var != null) {
            fp6Var.invalidate();
        }
        y45[] y45VarArr = this.O;
        if (y45VarArr != null) {
            for (y45 y45Var : y45VarArr) {
                y45Var.g();
            }
        }
    }

    public final void f0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            z05 z05Var = this.H;
            if (z05Var != null && z05Var.a()) {
                i = bm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - bm.M(8.0f)) - bm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((xqc) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.a0;
                        rectF.set(0.0f, height2 - bm.M(1.0f), view.getWidth(), bm.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.b0);
                    }
                }
            }
        }
    }

    public final void g0() {
        y45 y45Var;
        if (this.J != null && (y45Var = this.O[2]) != null) {
            if (this.w) {
                y45Var.e(null, true, false);
                return;
            }
            boolean w = sx2.w();
            if (w) {
                xi7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (njc.h(this.currentAccount).V && !w && xi7.f1().getBoolean("askAboutContacts2", true)) {
                this.O[2].e("!", true, true);
            } else {
                this.O[2].e(null, true, true);
            }
        }
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e c02 = c0();
        if (c02 != null) {
            return c02.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final vv3 getEdgeToEdgeSupportMode() {
        return vv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        Object[] objArr;
        Object[] objArr2;
        int currentPosition;
        int i;
        yqc yqcVar;
        boolean F3 = getMessagesController().F3();
        boolean w = getMessagesController().w();
        if (F3 != this.w) {
            objArr = 1;
        } else {
            objArr = null;
        }
        if (w != this.x) {
            objArr2 = 1;
        } else {
            objArr2 = null;
        }
        if ((objArr == null && objArr2 == null) || this.T) {
            return;
        }
        if (objArr != null && this.fragmentView != null && (yqcVar = this.c) != null && (yqcVar.I || yqcVar.q())) {
            this.y = true;
            return;
        }
        this.w = F3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            xqc xqcVar = (xqc) sparseArray.get(0);
            xqc xqcVar2 = (xqc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (xqcVar != null) {
                sparseArray.put(1, xqcVar);
            }
            if (xqcVar2 != null) {
                sparseArray.put(0, xqcVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            yqc yqcVar2 = this.c;
            if (yqcVar2 != null && this.fragmentView != null && ((currentPosition = yqcVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                yqc yqcVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                yqcVar3.setPosition(i);
            }
            boolean z = zArr[0];
            zArr[0] = zArr[1];
            zArr[1] = z;
            zArr[!this.w ? 1 : 0] = true;
        }
        if (objArr2 != null) {
            zArr[2] = true;
        }
        View view = this.fragmentView;
        if (view != null && this.J != null) {
            k0(view.isAttachedToWindow());
            g0();
            if (objArr != null) {
                u0(this.c.getCurrentPosition(), false);
            }
        }
        i0(false);
    }

    public final void i0(boolean z) {
        yqc yqcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (yqcVar = this.c) != null) {
            if (!yqcVar.I && !yqcVar.q() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            b0(i);
                            zArr[i] = false;
                        } else if (z) {
                            bm.f3(new xo6(this, (byte) 8));
                        } else {
                            this.c.E(this.w ? 1 : 0);
                            u0(this.w ? 1 : 0, true);
                        }
                    }
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                b0(i2);
                zArr[i2] = false;
            }
        }
    }

    public final void j0() {
        int i;
        yqc yqcVar = this.c;
        if (yqcVar != null && this.L != null) {
            float a = 1.0f - r2f.a(Math.abs(3.0f - yqcVar.getPositionAnimated()), 0.0f, 1.0f);
            float U1 = (1.0f - ((1.0f - bm.U1(0.0f, 1.0f, bm.S0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(U1);
            this.L.setTranslationY(a * bm.M(48.0f));
            zo6 zo6Var = this.L;
            if (U1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            zo6Var.setVisibility(i);
        }
    }

    public final void k0(boolean z) {
        fp6 fp6Var = this.J;
        if (fp6Var != null) {
            fp6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void l0() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.H.a()) {
            i = bm.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.F.e;
        this.I.setTranslationY(bm.X1(f, bm.M(40.0f) + i3, i3));
        fp6 fp6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        fp6Var.setClickable(z);
        fp6 fp6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        fp6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        fp6 fp6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        fp6Var3.setVisibility(i2);
    }

    public final void m0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = ml7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(kh6.E(i, ','), false, z);
            return;
        }
        this.O[0].e(null, false, z);
    }

    public final int n0(int i) {
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3 || i == 4) {
                    return 2;
                }
                return 3;
            }
            return !this.w ? 1 : 0;
        }
        return this.w ? 1 : 0;
    }

    public final void o0(int i, wz5 wz5Var) {
        if (this.currentAccount != i) {
            wz5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (onBackPressed && this.c.getCurrentPosition() != (z2 = this.w)) {
            if (z) {
                this.c.E(z2 ? 1 : 0);
                return false;
            }
            return false;
        }
        return onBackPressed;
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        e c02 = c0();
        if (c02 != null) {
            c02.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        t7d t7dVar = new t7d(dv7.f(this.currentAccount), this);
        t7dVar.b(dv7.a2);
        t7dVar.b(dv7.Z1);
        t7dVar.b(dv7.b2);
        t7dVar.b(dv7.L4);
        t7dVar.b(2);
        t7dVar.b(dv7.l0);
        t7dVar.b(dv7.U5);
        t7dVar.b(dv7.T3);
        t7dVar.b(dv7.k5);
        t7dVar.b(dv7.T5);
        t7dVar.c(dv7.V4);
        t7dVar.c(dv7.W4);
        t7dVar.c(dv7.y4);
        this.S = t7dVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        e41.h(this.b);
        t7d t7dVar = this.S;
        if (t7dVar != null) {
            t7dVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        yl5 yl5Var = this.U;
        if (yl5Var != null) {
            yl5Var.f(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        e0();
        g0();
        m0(true);
        h0();
        i0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && am5.r.c()) {
            bm.g3(new xo6(this, (byte) 9), 1500L);
        }
        this.V = true;
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        e c02 = c0();
        if (c02 != null) {
            c02.onSlideProgress(z, f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!njc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!njc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new nn6(num.intValue()));
        } else if (!njc.n()) {
            showDialog(new fa6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e c02 = c0();
        if (c02 != null) {
            c02.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0() {
        njc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        dv7.f(this.currentAccount).k(dv7.T5, new Object[0]);
    }

    public final void r0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (njc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new we6((byte) 2));
        wz5 K = wz5.K(this, view);
        if (njc.c() < 4) {
            K.b(2131232054, kh6.M0(2131754477, null), new xo6(this, (byte) 2), false);
        }
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                int intValue = ((Integer) obj).intValue();
                if (this.currentAccount == intValue) {
                    z = 1;
                } else {
                    z = i;
                }
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(i);
                int i4 = nwb.i6;
                Drawable Y = nwb.Y(getThemedColor(i4), i, i);
                hxb M = lxb.M(i4);
                iwb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                lxb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = njc.h(intValue).f();
                zc0 zc0Var = new zc0((iwb) null);
                zc0Var.q(f);
                nl3 nl3Var = new nl3(this, getParentActivity(), z);
                linearLayout.addView(nl3Var, k1f.t(34, 34, 16, 12, 0, 0, 0));
                lf0 lf0Var = new lf0(getParentActivity());
                if (z != 0) {
                    lf0Var.setScaleX(0.833f);
                    lf0Var.setScaleY(0.833f);
                }
                lf0Var.setRoundRadius(bm.M(16.0f));
                lf0Var.getImageReceiver().d = intValue;
                lf0Var.g(f, zc0Var);
                nl3Var.addView(lf0Var, k1f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                lxb.X(textView, nwb.j5, getResourceProvider());
                textView.setText(bkc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, k1f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue(this, intValue, K, (byte) 9));
                K.r(linearLayout, k1f.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -bm.M(4.0f));
        ShapeDrawable b0 = nwb.b0(bm.M(28.0f), getThemedColor(nwb.d6));
        b0.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        am5.r.a();
    }

    public final boolean s0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cp6.s0(android.view.View):boolean");
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    public final bm3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        bm3 bm3Var = new bm3(bundle);
        this.N = bm3Var;
        bm3Var.K3 = new cv4(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new xqc(bm3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            y45[] y45VarArr = this.O;
            if (i2 < y45VarArr.length) {
                y45 y45Var = y45VarArr[i2];
                if (n0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y45Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            y45 y45Var = this.O[i];
            y45Var.K = max;
            y45Var.J = z;
            y45Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void D(float f, int i) {
    }
}
