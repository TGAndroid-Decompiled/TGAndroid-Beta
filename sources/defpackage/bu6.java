package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class bu6 extends e implements dua, ap4, tw7 {
    public boolean E;
    public boolean F;
    public int G;
    public c8 H;
    public c8 I;
    public c8 J;
    public tq6 K;
    public final b65[] L;
    public int M;
    public FrameLayout N;
    public l61 O;
    public mn0 P;
    public View Q;
    public vh7 R;
    public au6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public cua b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public kxa s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public bu6(Bundle bundle, cua cuaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new b65[2];
        this.M = -1;
        this.b = cuaVar;
    }

    public static hx5 Z(bu6 bu6Var) {
        return bu6Var.mSystemInsets;
    }

    public static int a0(bu6 bu6Var) {
        return bu6Var.classGuid;
    }

    @Override
    public final List E() {
        String str;
        Activity parentActivity = getParentActivity();
        xr3 xr3Var = goa.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new zo4(str.concat(" shape detector learning debug"), new xt6(this, (byte) 1)));
    }

    @Override
    public final void Q() {
        cua cuaVar;
        au6 au6Var = this.S;
        if (au6Var != null && (cuaVar = this.b) != null) {
            au6Var.setNewMediaCounts(cuaVar.c);
        }
        f0();
    }

    public final void b0() {
        int i;
        if (this.S == null) {
            return;
        }
        int i2 = 0;
        if (this.K != null) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        au6 au6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = kua.f2;
        au6Var.o1(oh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - bm.M(6.666f), oh0.g(this.mSystemInsets.b), oh0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.Q.getLayoutParams().height != topPanelShift) {
                this.Q.getLayoutParams().height = topPanelShift;
                this.Q.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i3 = this.mSystemInsets.d;
            layoutParams.height = i3 + i;
            View view2 = this.navigationBarFadeView;
            if (i3 < bm.M(40.0f) && i <= 0) {
                i2 = 8;
            }
            view2.setVisibility(i2);
            this.navigationBarFadeView.requestLayout();
        }
        c0();
    }

    public final void c0() {
        int i;
        int i2;
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = bm.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        tq6 tq6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        tq6Var.setVisibility(i2);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        FrameLayout frameLayout = this.N;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.S.A0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        oh0 oh0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 8));
        bm6 bm6Var = new bm6((byte) 3, context, this);
        this.fragmentView = bm6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().H1().b && getMessagesController().H1().e()) {
            this.T = 11;
        }
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        au6 au6Var = new au6(this, context, this.e, this.b, this.c, this.d, this.T, this, new zt6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = au6Var;
        au6Var.setOnTopPanelShiftChanged(new xt6(this, (byte) 0));
        this.S.w0.setOpen(true);
        this.S.setPinnedToTop(true);
        bm6Var.addView(this.S, o6f.c(-1.0f, -1));
        if (d0()) {
            kxa a = this.simpleActionBar.D().a(0, 2131231252);
            this.s = a;
            a.setContentDescription(wi6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, 2131232452, wi6.M0(2131748319, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final bu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    boolean z;
                    int i3;
                    b41 j;
                    byte b = r2;
                    cy0 cy0Var = cy0.APP_ERROR;
                    bu6 bu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = bu6Var.E;
                            if (z2 && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = bu6Var.x;
                            boolean z3 = !z2;
                            bu6Var.E = z3;
                            c8Var2.setChecked(z3);
                            au6 au6Var2 = bu6Var.S;
                            boolean z4 = bu6Var.E;
                            boolean z5 = bu6Var.F;
                            tsa tsaVar = au6Var2.P;
                            if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                rhbVar2.n = z4;
                                rhbVar2.o = z5;
                                rhbVar2.d(true);
                            }
                            vsa vsaVar = au6Var2.Q;
                            if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                rhbVar.n = z4;
                                rhbVar.o = z5;
                                rhbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = bu6Var.F;
                            if (z6 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i5 = -bu6Var.G;
                                bu6Var.G = i5;
                                bm.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = bu6Var.y;
                            boolean z7 = !z6;
                            bu6Var.F = z7;
                            c8Var4.setChecked(z7);
                            au6 au6Var3 = bu6Var.S;
                            boolean z8 = bu6Var.E;
                            boolean z9 = bu6Var.F;
                            tsa tsaVar2 = au6Var3.P;
                            if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                rhbVar4.n = z8;
                                rhbVar4.o = z9;
                                rhbVar4.d(true);
                            }
                            vsa vsaVar2 = au6Var3.Q;
                            if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                rhbVar3.n = z8;
                                rhbVar3.o = z9;
                                rhbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            if (bu6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < bu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7(bu6Var2, arrayList, z, (byte) 28);
                                hd5 hd5Var = new hd5(bu6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = j41.b0(bu6Var2).L(2131623990, wi6.G(i3, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j();
                                } else {
                                    j = j41.b0(bu6Var2).J(2131623980, wi6.G(i3, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j();
                                }
                                j.w = new xo6(bu6Var2, zArr2, (byte) 5);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232453, wi6.M0(2131748318, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final bu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    boolean z;
                    int i3;
                    b41 j;
                    byte b = r2;
                    cy0 cy0Var = cy0.APP_ERROR;
                    bu6 bu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = bu6Var.E;
                            if (z2 && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = bu6Var.x;
                            boolean z3 = !z2;
                            bu6Var.E = z3;
                            c8Var2.setChecked(z3);
                            au6 au6Var2 = bu6Var.S;
                            boolean z4 = bu6Var.E;
                            boolean z5 = bu6Var.F;
                            tsa tsaVar = au6Var2.P;
                            if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                rhbVar2.n = z4;
                                rhbVar2.o = z5;
                                rhbVar2.d(true);
                            }
                            vsa vsaVar = au6Var2.Q;
                            if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                rhbVar.n = z4;
                                rhbVar.o = z5;
                                rhbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = bu6Var.F;
                            if (z6 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i5 = -bu6Var.G;
                                bu6Var.G = i5;
                                bm.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = bu6Var.y;
                            boolean z7 = !z6;
                            bu6Var.F = z7;
                            c8Var4.setChecked(z7);
                            au6 au6Var3 = bu6Var.S;
                            boolean z8 = bu6Var.E;
                            boolean z9 = bu6Var.F;
                            tsa tsaVar2 = au6Var3.P;
                            if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                rhbVar4.n = z8;
                                rhbVar4.o = z9;
                                rhbVar4.d(true);
                            }
                            vsa vsaVar2 = au6Var3.Q;
                            if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                rhbVar3.n = z8;
                                rhbVar3.o = z9;
                                rhbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            if (bu6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < bu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7(bu6Var2, arrayList, z, (byte) 28);
                                hd5 hd5Var = new hd5(bu6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = j41.b0(bu6Var2).L(2131623990, wi6.G(i3, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j();
                                } else {
                                    j = j41.b0(bu6Var2).J(2131623980, wi6.G(i3, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j();
                                }
                                j.w = new xo6(bu6Var2, zArr2, (byte) 5);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232091, wi6.M0(2131752617, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            kxa kxaVar = this.s;
            c8 d = kxaVar.d(6, 0, null, wi6.M0(2131748322, null), true, true, kxaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final bu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    boolean z;
                    int i3;
                    b41 j;
                    byte b = r2;
                    cy0 cy0Var = cy0.APP_ERROR;
                    bu6 bu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = bu6Var.E;
                            if (z2 && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = bu6Var.x;
                            boolean z3 = !z2;
                            bu6Var.E = z3;
                            c8Var2.setChecked(z3);
                            au6 au6Var2 = bu6Var.S;
                            boolean z4 = bu6Var.E;
                            boolean z5 = bu6Var.F;
                            tsa tsaVar = au6Var2.P;
                            if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                rhbVar2.n = z4;
                                rhbVar2.o = z5;
                                rhbVar2.d(true);
                            }
                            vsa vsaVar = au6Var2.Q;
                            if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                rhbVar.n = z4;
                                rhbVar.o = z5;
                                rhbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = bu6Var.F;
                            if (z6 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i5 = -bu6Var.G;
                                bu6Var.G = i5;
                                bm.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = bu6Var.y;
                            boolean z7 = !z6;
                            bu6Var.F = z7;
                            c8Var4.setChecked(z7);
                            au6 au6Var3 = bu6Var.S;
                            boolean z8 = bu6Var.E;
                            boolean z9 = bu6Var.F;
                            tsa tsaVar2 = au6Var3.P;
                            if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                rhbVar4.n = z8;
                                rhbVar4.o = z9;
                                rhbVar4.d(true);
                            }
                            vsa vsaVar2 = au6Var3.Q;
                            if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                rhbVar3.n = z8;
                                rhbVar3.o = z9;
                                rhbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            if (bu6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < bu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7(bu6Var2, arrayList, z, (byte) 28);
                                hd5 hd5Var = new hd5(bu6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = j41.b0(bu6Var2).L(2131623990, wi6.G(i3, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j();
                                } else {
                                    j = j41.b0(bu6Var2).J(2131623980, wi6.G(i3, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j();
                                }
                                j.w = new xo6(bu6Var2, zArr2, (byte) 5);
                                return;
                            }
                            return;
                    }
                }
            });
            kxa kxaVar2 = this.s;
            c8 d2 = kxaVar2.d(7, 0, null, wi6.M0(2131748321, null), true, true, kxaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final bu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    boolean z;
                    int i3;
                    b41 j;
                    byte b = r2;
                    cy0 cy0Var = cy0.APP_ERROR;
                    bu6 bu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = bu6Var.E;
                            if (z2 && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = bu6Var.x;
                            boolean z3 = !z2;
                            bu6Var.E = z3;
                            c8Var2.setChecked(z3);
                            au6 au6Var2 = bu6Var.S;
                            boolean z4 = bu6Var.E;
                            boolean z5 = bu6Var.F;
                            tsa tsaVar = au6Var2.P;
                            if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                rhbVar2.n = z4;
                                rhbVar2.o = z5;
                                rhbVar2.d(true);
                            }
                            vsa vsaVar = au6Var2.Q;
                            if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                rhbVar.n = z4;
                                rhbVar.o = z5;
                                rhbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = bu6Var.F;
                            if (z6 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i5 = -bu6Var.G;
                                bu6Var.G = i5;
                                bm.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = bu6Var.y;
                            boolean z7 = !z6;
                            bu6Var.F = z7;
                            c8Var4.setChecked(z7);
                            au6 au6Var3 = bu6Var.S;
                            boolean z8 = bu6Var.E;
                            boolean z9 = bu6Var.F;
                            tsa tsaVar2 = au6Var3.P;
                            if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                rhbVar4.n = z8;
                                rhbVar4.o = z9;
                                rhbVar4.d(true);
                            }
                            vsa vsaVar2 = au6Var3.Q;
                            if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                rhbVar3.n = z8;
                                rhbVar3.o = z9;
                                rhbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            if (bu6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < bu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7(bu6Var2, arrayList, z, (byte) 28);
                                hd5 hd5Var = new hd5(bu6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = j41.b0(bu6Var2).L(2131623990, wi6.G(i3, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j();
                                } else {
                                    j = j41.b0(bu6Var2).J(2131623980, wi6.G(i3, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j();
                                }
                                j.w = new xo6(bu6Var2, zArr2, (byte) 5);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        b65[] b65VarArr = this.L;
        if (i3 == 1) {
            tq6 tq6Var = new tq6(context, getResourceProvider());
            this.K = tq6Var;
            tq6Var.setClipChildren(false);
            this.K.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            b65VarArr[0] = b65.c(context, getResourceProvider(), a65.S, 2131746243);
            b65VarArr[1] = b65.c(context, getResourceProvider(), a65.T, 2131746219);
            for (int i4 = 0; i4 < b65VarArr.length; i4++) {
                b65VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 12));
                this.K.addView(b65VarArr[i4]);
                this.K.j(b65VarArr[i4], true, false);
            }
            oh0Var = baseSimpleGlass;
            qm0 c = oh0Var.c.c(this.K, v7e.g(getResourceProvider()), false);
            vu8.s(c, bm.M(28.0f), 7.666f);
            this.K.setBackground(c);
            bm6Var.addView(this.K, o6f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
            l61 l61Var = new l61(getResourceProvider(), context, true);
            this.O = l61Var;
            l61Var.i(wi6.M0(2131745499, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final bu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    boolean z;
                    int i32;
                    b41 j;
                    byte b = r2;
                    cy0 cy0Var = cy0.APP_ERROR;
                    bu6 bu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = bu6Var.E;
                            if (z2 && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i42 = -bu6Var.G;
                                bu6Var.G = i42;
                                bm.E3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = bu6Var.x;
                            boolean z3 = !z2;
                            bu6Var.E = z3;
                            c8Var2.setChecked(z3);
                            au6 au6Var2 = bu6Var.S;
                            boolean z4 = bu6Var.E;
                            boolean z5 = bu6Var.F;
                            tsa tsaVar = au6Var2.P;
                            if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                rhbVar2.n = z4;
                                rhbVar2.o = z5;
                                rhbVar2.d(true);
                            }
                            vsa vsaVar = au6Var2.Q;
                            if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                rhbVar.n = z4;
                                rhbVar.o = z5;
                                rhbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = bu6Var.F;
                            if (z6 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i5 = -bu6Var.G;
                                bu6Var.G = i5;
                                bm.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = bu6Var.y;
                            boolean z7 = !z6;
                            bu6Var.F = z7;
                            c8Var4.setChecked(z7);
                            au6 au6Var3 = bu6Var.S;
                            boolean z8 = bu6Var.E;
                            boolean z9 = bu6Var.F;
                            tsa tsaVar2 = au6Var3.P;
                            if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                rhbVar4.n = z8;
                                rhbVar4.o = z9;
                                rhbVar4.d(true);
                            }
                            vsa vsaVar2 = au6Var3.Q;
                            if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                rhbVar3.n = z8;
                                rhbVar3.o = z9;
                                rhbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            if (bu6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < bu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7(bu6Var2, arrayList, z, (byte) 28);
                                hd5 hd5Var = new hd5(bu6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = j41.b0(bu6Var2).L(2131623990, wi6.G(i32, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j();
                                } else {
                                    j = j41.b0(bu6Var2).J(2131623980, wi6.G(i32, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j();
                                }
                                j.w = new xo6(bu6Var2, zArr2, (byte) 5);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, o6f.c(56.0f, -1));
            this.N.setVisibility(4);
            bm6Var.addView(this.N, o6f.e(-1, 72, 80));
            this.P = new mn0(0, new rq6(this, (byte) 2), a73.h, 320L, false);
            setBulletinDelegate(new dz(this, (byte) 14));
        } else {
            oh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(oh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(oh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        tq6 tq6Var2 = this.K;
        if (tq6Var2 != null) {
            childCount = bm6Var.indexOfChild(tq6Var2);
        } else {
            childCount = bm6Var.getChildCount();
        }
        bm6Var.addView(view4, childCount, o6f.e(-1, 0, 80));
        oh0Var.k(bm6Var, this.simpleActionBar, getResourceProvider());
        oh0Var.p = new nh0(this, bm6Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(wi6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            tq6 tq6Var3 = this.K;
            if (tq6Var3 != null && this.M != i2) {
                this.M = i2;
                tq6Var3.r(b65VarArr[i2], false);
            }
        }
        return bm6Var;
    }

    public final boolean d0() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            au6 au6Var = this.S;
            if (au6Var != null) {
                au6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        String str;
        String str2;
        boolean z;
        int size;
        boolean z2;
        float f;
        float f2;
        int size2;
        int i;
        au6 au6Var = this.S;
        if (au6Var != null && this.simpleActionBar != null) {
            int closestTab = au6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = wi6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        e0(wi6.G(getMessagesController().H1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    e0(wi6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    e0(wi6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    e0(wi6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                e0(wi6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                e0(wi6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                e0(wi6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                e0(wi6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                e0(wi6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                e0(wi6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                qj7 L0 = pk7.u1(this.currentAccount).L0(this.e);
                                if (L0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = L0.b.size() + L0.c;
                                }
                                e0(wi6.G(size2, "Channels", new Object[0]));
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
                }
                c8 c8Var = this.J;
                float f3 = 0.5f;
                if (c8Var != null) {
                    c8Var.setEnabled(this.S.t());
                    c8 c8Var2 = this.J;
                    if (c8Var2.isEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    c8Var2.setAlpha(f2);
                }
                c8 c8Var3 = this.I;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.S.s());
                    c8 c8Var4 = this.I;
                    if (c8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    c8Var4.setAlpha(f);
                }
                int X = this.S.X(closestTab);
                if (this.a == 3) {
                    if (X > 0) {
                        e0(wi6.H(' ', "FoundStories", X));
                    }
                } else if (closestTab == 8) {
                    if (X > 0) {
                        str2 = wi6.G(X, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    e0(str2);
                } else {
                    if (X > 0) {
                        str = wi6.G(X, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    e0(str);
                }
                g0(true);
                kxa kxaVar = this.s;
                if (kxaVar != null) {
                    if (X > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kxaVar.Y(z2, true);
                }
                l61 l61Var = this.O;
                if (l61Var != null) {
                    if (!z3 && this.V == closestTab) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        if (sparseArray == null) {
                            size = 0;
                        } else {
                            size = sparseArray.size();
                        }
                        l61Var.i(wi6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        l61Var.i(wi6.M0(2131745499, null), z, true);
                    }
                    this.V = closestTab;
                }
                c8 c8Var5 = this.H;
                if (c8Var5 != null) {
                    if (X <= 0) {
                        z4 = false;
                    }
                    c8Var5.setEnabled(z4);
                    c8 c8Var6 = this.H;
                    if (z4) {
                        f3 = 1.0f;
                    }
                    c8Var6.setAlpha(f3);
                }
            }
        }
    }

    public final void g0(boolean z) {
        long j;
        String str;
        TLRPC.User user;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746226;
            if (i == 2) {
                str = wi6.M0(2131746226, null);
            } else if (i == 1) {
                au6 au6Var = this.S;
                if (au6Var != null && au6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746247;
                }
                str = wi6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = wi6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = wi6.M0(2131747965, null);
                } else if (qi3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    if (a1 != null) {
                        user = getMessagesController().Z1(Long.valueOf(a1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = yx2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (qi3.D(j)) {
                    TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j));
                    if (Z1 != null) {
                        if (Z1.self) {
                            str = wi6.M0(2131745491, null);
                        } else {
                            str = yx2.m(0, Z1.first_name, Z1.last_name);
                        }
                    }
                    str = null;
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                    if (M0 != null) {
                        str = M0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = wi6.M0(2131744999, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        dxa dxaVar = this.simpleActionBar;
        if (z) {
            dxaVar.getClass();
            a73 a73Var = a73.h;
            if (!dxaVar.M()) {
                dxaVar.setTitle(str2);
                return;
            } else {
                dxaVar.c.f(str2, z3, 320L, a73Var);
                return;
            }
        }
        dxaVar.setTitle(str2);
    }

    @Override
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        if (getLastStoryViewer() != null && getLastStoryViewer().w()) {
            return getLastStoryViewer().e(navigationBarColor);
        }
        return navigationBarColor;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.S.getThemeDescriptions());
        return arrayList;
    }

    public final void h0(boolean z, boolean z2) {
        float f;
        this.J.setEnabled(z);
        ViewPropertyAnimator animate = this.J.animate();
        float f2 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).start();
        this.I.setEnabled(z2);
        ViewPropertyAnimator animate2 = this.I.animate();
        if (z2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).start();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.S.A0()) {
            return false;
        }
        au6 au6Var = this.S;
        if (au6Var.getSelectedTab() != au6Var.w0.getFirstTabId()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            au6 au6Var = this.S;
            if (au6Var.o1) {
                if (z) {
                    au6Var.E(false);
                }
            } else {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        this.a = getArguments().getInt("type", 0);
        this.e = getArguments().getLong("dialog_id");
        this.f = getArguments().getLong("topic_id", 0L);
        this.h = getArguments().getString("hashtag", "");
        this.n = getArguments().getString("username", "");
        this.r = getArguments().getInt("storiesCount", -1);
        int i2 = this.a;
        if (i2 == 2) {
            i = 9;
        } else if (i2 == 1) {
            i = 8;
        } else {
            i = 0;
        }
        this.T = getArguments().getInt("start_from", i);
        getNotificationCenter().b(this, xw7.G0);
        getNotificationCenter().b(this, xw7.n5);
        getNotificationCenter().b(this, xw7.c3);
        if (qi3.D(this.e) && this.f == 0) {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.e));
            if (moc.D(Z1)) {
                getMessagesController().q3(this.classGuid, Z1, false);
                this.d = getMessagesController().a2(this.e);
            }
        }
        cua cuaVar = this.b;
        if (cuaVar == null) {
            cuaVar = new cua(this);
            this.b = cuaVar;
        }
        cuaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.G0);
        getNotificationCenter().n(this, xw7.n5);
        getNotificationCenter().n(this, xw7.c3);
        vh7 vh7Var = this.R;
        if (vh7Var != null) {
            this.R = null;
            bm.g3(vh7Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        b0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
