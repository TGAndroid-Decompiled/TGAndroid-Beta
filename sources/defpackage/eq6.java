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
public final class eq6 extends e implements noa, xn4, as7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public in6 K;
    public final f35[] L;
    public int M;
    public FrameLayout N;
    public b61 O;
    public dn0 P;
    public View Q;
    public ie7 R;
    public dq6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public moa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public ira s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public eq6(Bundle bundle, moa moaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new f35[2];
        this.M = -1;
        this.b = moaVar;
    }

    public static int a0(eq6 eq6Var) {
        return eq6Var.classGuid;
    }

    @Override
    public final List E() {
        String str;
        Activity parentActivity = getParentActivity();
        wq3 wq3Var = lia.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new wn4(str.concat(" shape detector learning debug"), new zp6(this, (byte) 1)));
    }

    @Override
    public final void R() {
        moa moaVar;
        dq6 dq6Var = this.S;
        if (dq6Var != null && (moaVar = this.b) != null) {
            dq6Var.setNewMediaCounts(moaVar.c);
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
            i = pl.M(72.0f);
        } else {
            i = 0;
        }
        dq6 dq6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = uoa.v2;
        dq6Var.m1(dh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - pl.M(6.666f), dh0.g(this.mSystemInsets.b), dh0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + pl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i3 < pl.M(40.0f) && i <= 0) {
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
        float M = pl.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        in6 in6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        in6Var.setVisibility(i2);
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
        if (!this.S.y0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        dh0 dh0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 8));
        b66 b66Var = new b66((byte) 4, context, this);
        this.fragmentView = b66Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        dq6 dq6Var = new dq6(this, context, this.e, this.b, this.c, this.d, this.T, this, new cq6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = dq6Var;
        dq6Var.setOnTopPanelShiftChanged(new zp6(this, (byte) 0));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        b66Var.addView(this.S, sye.c(-1.0f, -1));
        if (d0()) {
            ira a = this.simpleActionBar.C().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(qf6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, 2131232446, qf6.M0(2131748393, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final eq6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    boolean z;
                    int i3;
                    u31 j;
                    byte b = r2;
                    wx0 wx0Var = wx0.APP_ERROR;
                    eq6 eq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = eq6Var.S.T1(null, null);
                            if (T1 != null) {
                                eq6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = eq6Var.S.U1(null, null);
                            if (U1 != null) {
                                eq6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = eq6Var.E;
                            if (z2 && !eq6Var.F) {
                                wx0Var.a();
                                a8 a8Var = eq6Var.x;
                                int i4 = -eq6Var.G;
                                eq6Var.G = i4;
                                pl.C3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = eq6Var.x;
                            boolean z3 = !z2;
                            eq6Var.E = z3;
                            a8Var2.setChecked(z3);
                            dq6 dq6Var2 = eq6Var.S;
                            boolean z4 = eq6Var.E;
                            boolean z5 = eq6Var.F;
                            ena enaVar = dq6Var2.f0;
                            if (enaVar != null && (qbbVar2 = enaVar.s) != null) {
                                qbbVar2.n = z4;
                                qbbVar2.o = z5;
                                qbbVar2.d(true);
                            }
                            qla qlaVar = dq6Var2.h0;
                            if (qlaVar != null && (qbbVar = qlaVar.s) != null) {
                                qbbVar.n = z4;
                                qbbVar.o = z5;
                                qbbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = eq6Var.F;
                            if (z6 && !eq6Var.E) {
                                wx0Var.a();
                                a8 a8Var3 = eq6Var.y;
                                int i5 = -eq6Var.G;
                                eq6Var.G = i5;
                                pl.C3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = eq6Var.y;
                            boolean z7 = !z6;
                            eq6Var.F = z7;
                            a8Var4.setChecked(z7);
                            dq6 dq6Var3 = eq6Var.S;
                            boolean z8 = eq6Var.E;
                            boolean z9 = eq6Var.F;
                            ena enaVar2 = dq6Var3.f0;
                            if (enaVar2 != null && (qbbVar4 = enaVar2.s) != null) {
                                qbbVar4.n = z8;
                                qbbVar4.o = z9;
                                qbbVar4.d(true);
                            }
                            qla qlaVar2 = dq6Var3.h0;
                            if (qlaVar2 != null && (qbbVar3 = qlaVar2.s) != null) {
                                qbbVar3.n = z8;
                                qbbVar3.o = z9;
                                qbbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            eq6 eq6Var2 = this.b;
                            ie7 ie7Var = eq6Var2.R;
                            if (ie7Var != null) {
                                ie7Var.run();
                                eq6Var2.R = null;
                            }
                            u31.e();
                            if (eq6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (eq6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < eq6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((u87) eq6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            eq6Var2.S.F(false);
                            if (z) {
                                eq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                eq6Var2.getMessagesController().O1().q0(eq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                eq6Var2.R = new ie7(eq6Var2, arrayList, z, (byte) 28);
                                aa5 aa5Var = new aa5(eq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = c41.b0(eq6Var2).L(2131623990, qf6.G(i3, "StorySavedTitle", new Object[0]), qf6.M0(2131744121, null), qf6.M0(2131743525, null), aa5Var).j();
                                } else {
                                    j = c41.b0(eq6Var2).J(2131623980, qf6.G(i3, "StoryArchived", new Object[0]), qf6.M0(2131743525, null), 5000, false, aa5Var).j();
                                }
                                j.w = new y96(eq6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e2 = this.s.e(9, 2131232447, qf6.M0(2131748392, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final eq6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    boolean z;
                    int i3;
                    u31 j;
                    byte b = r2;
                    wx0 wx0Var = wx0.APP_ERROR;
                    eq6 eq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = eq6Var.S.T1(null, null);
                            if (T1 != null) {
                                eq6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = eq6Var.S.U1(null, null);
                            if (U1 != null) {
                                eq6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = eq6Var.E;
                            if (z2 && !eq6Var.F) {
                                wx0Var.a();
                                a8 a8Var = eq6Var.x;
                                int i4 = -eq6Var.G;
                                eq6Var.G = i4;
                                pl.C3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = eq6Var.x;
                            boolean z3 = !z2;
                            eq6Var.E = z3;
                            a8Var2.setChecked(z3);
                            dq6 dq6Var2 = eq6Var.S;
                            boolean z4 = eq6Var.E;
                            boolean z5 = eq6Var.F;
                            ena enaVar = dq6Var2.f0;
                            if (enaVar != null && (qbbVar2 = enaVar.s) != null) {
                                qbbVar2.n = z4;
                                qbbVar2.o = z5;
                                qbbVar2.d(true);
                            }
                            qla qlaVar = dq6Var2.h0;
                            if (qlaVar != null && (qbbVar = qlaVar.s) != null) {
                                qbbVar.n = z4;
                                qbbVar.o = z5;
                                qbbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = eq6Var.F;
                            if (z6 && !eq6Var.E) {
                                wx0Var.a();
                                a8 a8Var3 = eq6Var.y;
                                int i5 = -eq6Var.G;
                                eq6Var.G = i5;
                                pl.C3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = eq6Var.y;
                            boolean z7 = !z6;
                            eq6Var.F = z7;
                            a8Var4.setChecked(z7);
                            dq6 dq6Var3 = eq6Var.S;
                            boolean z8 = eq6Var.E;
                            boolean z9 = eq6Var.F;
                            ena enaVar2 = dq6Var3.f0;
                            if (enaVar2 != null && (qbbVar4 = enaVar2.s) != null) {
                                qbbVar4.n = z8;
                                qbbVar4.o = z9;
                                qbbVar4.d(true);
                            }
                            qla qlaVar2 = dq6Var3.h0;
                            if (qlaVar2 != null && (qbbVar3 = qlaVar2.s) != null) {
                                qbbVar3.n = z8;
                                qbbVar3.o = z9;
                                qbbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            eq6 eq6Var2 = this.b;
                            ie7 ie7Var = eq6Var2.R;
                            if (ie7Var != null) {
                                ie7Var.run();
                                eq6Var2.R = null;
                            }
                            u31.e();
                            if (eq6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (eq6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < eq6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((u87) eq6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            eq6Var2.S.F(false);
                            if (z) {
                                eq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                eq6Var2.getMessagesController().O1().q0(eq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                eq6Var2.R = new ie7(eq6Var2, arrayList, z, (byte) 28);
                                aa5 aa5Var = new aa5(eq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = c41.b0(eq6Var2).L(2131623990, qf6.G(i3, "StorySavedTitle", new Object[0]), qf6.M0(2131744121, null), qf6.M0(2131743525, null), aa5Var).j();
                                } else {
                                    j = c41.b0(eq6Var2).J(2131623980, qf6.G(i3, "StoryArchived", new Object[0]), qf6.M0(2131743525, null), 5000, false, aa5Var).j();
                                }
                                j.w = new y96(eq6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e3 = this.s.e(10, 2131232085, qf6.M0(2131752615, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            ira iraVar = this.s;
            a8 d = iraVar.d(6, 0, null, qf6.M0(2131748396, null), true, true, iraVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final eq6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    boolean z;
                    int i3;
                    u31 j;
                    byte b = r2;
                    wx0 wx0Var = wx0.APP_ERROR;
                    eq6 eq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = eq6Var.S.T1(null, null);
                            if (T1 != null) {
                                eq6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = eq6Var.S.U1(null, null);
                            if (U1 != null) {
                                eq6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = eq6Var.E;
                            if (z2 && !eq6Var.F) {
                                wx0Var.a();
                                a8 a8Var = eq6Var.x;
                                int i4 = -eq6Var.G;
                                eq6Var.G = i4;
                                pl.C3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = eq6Var.x;
                            boolean z3 = !z2;
                            eq6Var.E = z3;
                            a8Var2.setChecked(z3);
                            dq6 dq6Var2 = eq6Var.S;
                            boolean z4 = eq6Var.E;
                            boolean z5 = eq6Var.F;
                            ena enaVar = dq6Var2.f0;
                            if (enaVar != null && (qbbVar2 = enaVar.s) != null) {
                                qbbVar2.n = z4;
                                qbbVar2.o = z5;
                                qbbVar2.d(true);
                            }
                            qla qlaVar = dq6Var2.h0;
                            if (qlaVar != null && (qbbVar = qlaVar.s) != null) {
                                qbbVar.n = z4;
                                qbbVar.o = z5;
                                qbbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = eq6Var.F;
                            if (z6 && !eq6Var.E) {
                                wx0Var.a();
                                a8 a8Var3 = eq6Var.y;
                                int i5 = -eq6Var.G;
                                eq6Var.G = i5;
                                pl.C3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = eq6Var.y;
                            boolean z7 = !z6;
                            eq6Var.F = z7;
                            a8Var4.setChecked(z7);
                            dq6 dq6Var3 = eq6Var.S;
                            boolean z8 = eq6Var.E;
                            boolean z9 = eq6Var.F;
                            ena enaVar2 = dq6Var3.f0;
                            if (enaVar2 != null && (qbbVar4 = enaVar2.s) != null) {
                                qbbVar4.n = z8;
                                qbbVar4.o = z9;
                                qbbVar4.d(true);
                            }
                            qla qlaVar2 = dq6Var3.h0;
                            if (qlaVar2 != null && (qbbVar3 = qlaVar2.s) != null) {
                                qbbVar3.n = z8;
                                qbbVar3.o = z9;
                                qbbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            eq6 eq6Var2 = this.b;
                            ie7 ie7Var = eq6Var2.R;
                            if (ie7Var != null) {
                                ie7Var.run();
                                eq6Var2.R = null;
                            }
                            u31.e();
                            if (eq6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (eq6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < eq6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((u87) eq6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            eq6Var2.S.F(false);
                            if (z) {
                                eq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                eq6Var2.getMessagesController().O1().q0(eq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                eq6Var2.R = new ie7(eq6Var2, arrayList, z, (byte) 28);
                                aa5 aa5Var = new aa5(eq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = c41.b0(eq6Var2).L(2131623990, qf6.G(i3, "StorySavedTitle", new Object[0]), qf6.M0(2131744121, null), qf6.M0(2131743525, null), aa5Var).j();
                                } else {
                                    j = c41.b0(eq6Var2).J(2131623980, qf6.G(i3, "StoryArchived", new Object[0]), qf6.M0(2131743525, null), 5000, false, aa5Var).j();
                                }
                                j.w = new y96(eq6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            ira iraVar2 = this.s;
            a8 d2 = iraVar2.d(7, 0, null, qf6.M0(2131748395, null), true, true, iraVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final eq6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    boolean z;
                    int i3;
                    u31 j;
                    byte b = r2;
                    wx0 wx0Var = wx0.APP_ERROR;
                    eq6 eq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = eq6Var.S.T1(null, null);
                            if (T1 != null) {
                                eq6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = eq6Var.S.U1(null, null);
                            if (U1 != null) {
                                eq6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = eq6Var.E;
                            if (z2 && !eq6Var.F) {
                                wx0Var.a();
                                a8 a8Var = eq6Var.x;
                                int i4 = -eq6Var.G;
                                eq6Var.G = i4;
                                pl.C3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = eq6Var.x;
                            boolean z3 = !z2;
                            eq6Var.E = z3;
                            a8Var2.setChecked(z3);
                            dq6 dq6Var2 = eq6Var.S;
                            boolean z4 = eq6Var.E;
                            boolean z5 = eq6Var.F;
                            ena enaVar = dq6Var2.f0;
                            if (enaVar != null && (qbbVar2 = enaVar.s) != null) {
                                qbbVar2.n = z4;
                                qbbVar2.o = z5;
                                qbbVar2.d(true);
                            }
                            qla qlaVar = dq6Var2.h0;
                            if (qlaVar != null && (qbbVar = qlaVar.s) != null) {
                                qbbVar.n = z4;
                                qbbVar.o = z5;
                                qbbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = eq6Var.F;
                            if (z6 && !eq6Var.E) {
                                wx0Var.a();
                                a8 a8Var3 = eq6Var.y;
                                int i5 = -eq6Var.G;
                                eq6Var.G = i5;
                                pl.C3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = eq6Var.y;
                            boolean z7 = !z6;
                            eq6Var.F = z7;
                            a8Var4.setChecked(z7);
                            dq6 dq6Var3 = eq6Var.S;
                            boolean z8 = eq6Var.E;
                            boolean z9 = eq6Var.F;
                            ena enaVar2 = dq6Var3.f0;
                            if (enaVar2 != null && (qbbVar4 = enaVar2.s) != null) {
                                qbbVar4.n = z8;
                                qbbVar4.o = z9;
                                qbbVar4.d(true);
                            }
                            qla qlaVar2 = dq6Var3.h0;
                            if (qlaVar2 != null && (qbbVar3 = qlaVar2.s) != null) {
                                qbbVar3.n = z8;
                                qbbVar3.o = z9;
                                qbbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            eq6 eq6Var2 = this.b;
                            ie7 ie7Var = eq6Var2.R;
                            if (ie7Var != null) {
                                ie7Var.run();
                                eq6Var2.R = null;
                            }
                            u31.e();
                            if (eq6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (eq6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < eq6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((u87) eq6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            eq6Var2.S.F(false);
                            if (z) {
                                eq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                eq6Var2.getMessagesController().O1().q0(eq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                eq6Var2.R = new ie7(eq6Var2, arrayList, z, (byte) 28);
                                aa5 aa5Var = new aa5(eq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = c41.b0(eq6Var2).L(2131623990, qf6.G(i3, "StorySavedTitle", new Object[0]), qf6.M0(2131744121, null), qf6.M0(2131743525, null), aa5Var).j();
                                } else {
                                    j = c41.b0(eq6Var2).J(2131623980, qf6.G(i3, "StoryArchived", new Object[0]), qf6.M0(2131743525, null), 5000, false, aa5Var).j();
                                }
                                j.w = new y96(eq6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        f35[] f35VarArr = this.L;
        if (i3 == 1) {
            in6 in6Var = new in6(context, getResourceProvider());
            this.K = in6Var;
            in6Var.setClipChildren(false);
            this.K.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
            f35VarArr[0] = f35.c(context, getResourceProvider(), e35.S, 2131746365);
            f35VarArr[1] = f35.c(context, getResourceProvider(), e35.T, 2131746341);
            for (int i4 = 0; i4 < f35VarArr.length; i4++) {
                f35VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 11));
                this.K.addView(f35VarArr[i4]);
                this.K.j(f35VarArr[i4], true, false);
            }
            dh0Var = baseSimpleGlass;
            hm0 c = dh0Var.c.c(this.K, h0e.g(getResourceProvider()), false);
            op8.r(c, pl.M(28.0f), 7.666f);
            this.K.setBackground(c);
            b66Var.addView(this.K, sye.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(pl.M(16.0f), pl.M(8.0f), pl.M(16.0f), pl.M(8.0f));
            b61 b61Var = new b61(getResourceProvider(), context, true);
            this.O = b61Var;
            b61Var.i(qf6.M0(2131745621, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final eq6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    boolean z;
                    int i32;
                    u31 j;
                    byte b = r2;
                    wx0 wx0Var = wx0.APP_ERROR;
                    eq6 eq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean T1 = eq6Var.S.T1(null, null);
                            if (T1 != null) {
                                eq6Var.h0(true, T1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean U1 = eq6Var.S.U1(null, null);
                            if (U1 != null) {
                                eq6Var.h0(U1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = eq6Var.E;
                            if (z2 && !eq6Var.F) {
                                wx0Var.a();
                                a8 a8Var = eq6Var.x;
                                int i42 = -eq6Var.G;
                                eq6Var.G = i42;
                                pl.C3(i42, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = eq6Var.x;
                            boolean z3 = !z2;
                            eq6Var.E = z3;
                            a8Var2.setChecked(z3);
                            dq6 dq6Var2 = eq6Var.S;
                            boolean z4 = eq6Var.E;
                            boolean z5 = eq6Var.F;
                            ena enaVar = dq6Var2.f0;
                            if (enaVar != null && (qbbVar2 = enaVar.s) != null) {
                                qbbVar2.n = z4;
                                qbbVar2.o = z5;
                                qbbVar2.d(true);
                            }
                            qla qlaVar = dq6Var2.h0;
                            if (qlaVar != null && (qbbVar = qlaVar.s) != null) {
                                qbbVar.n = z4;
                                qbbVar.o = z5;
                                qbbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = eq6Var.F;
                            if (z6 && !eq6Var.E) {
                                wx0Var.a();
                                a8 a8Var3 = eq6Var.y;
                                int i5 = -eq6Var.G;
                                eq6Var.G = i5;
                                pl.C3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = eq6Var.y;
                            boolean z7 = !z6;
                            eq6Var.F = z7;
                            a8Var4.setChecked(z7);
                            dq6 dq6Var3 = eq6Var.S;
                            boolean z8 = eq6Var.E;
                            boolean z9 = eq6Var.F;
                            ena enaVar2 = dq6Var3.f0;
                            if (enaVar2 != null && (qbbVar4 = enaVar2.s) != null) {
                                qbbVar4.n = z8;
                                qbbVar4.o = z9;
                                qbbVar4.d(true);
                            }
                            qla qlaVar2 = dq6Var3.h0;
                            if (qlaVar2 != null && (qbbVar3 = qlaVar2.s) != null) {
                                qbbVar3.n = z8;
                                qbbVar3.o = z9;
                                qbbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            eq6 eq6Var2 = this.b;
                            ie7 ie7Var = eq6Var2.R;
                            if (ie7Var != null) {
                                ie7Var.run();
                                eq6Var2.R = null;
                            }
                            u31.e();
                            if (eq6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (eq6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < eq6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((u87) eq6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            eq6Var2.S.F(false);
                            if (z) {
                                eq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                eq6Var2.getMessagesController().O1().q0(eq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                eq6Var2.R = new ie7(eq6Var2, arrayList, z, (byte) 28);
                                aa5 aa5Var = new aa5(eq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = c41.b0(eq6Var2).L(2131623990, qf6.G(i32, "StorySavedTitle", new Object[0]), qf6.M0(2131744121, null), qf6.M0(2131743525, null), aa5Var).j();
                                } else {
                                    j = c41.b0(eq6Var2).J(2131623980, qf6.G(i32, "StoryArchived", new Object[0]), qf6.M0(2131743525, null), 5000, false, aa5Var).j();
                                }
                                j.w = new y96(eq6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, sye.c(56.0f, -1));
            this.N.setVisibility(4);
            b66Var.addView(this.N, sye.e(-1, 72, 80));
            this.P = new dn0(0, new bq6(this, (byte) 0), k63.h, 320L, false);
            setBulletinDelegate(new ty(this, (byte) 12));
        } else {
            dh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(dh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(dh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        in6 in6Var2 = this.K;
        if (in6Var2 != null) {
            childCount = b66Var.indexOfChild(in6Var2);
        } else {
            childCount = b66Var.getChildCount();
        }
        b66Var.addView(view4, childCount, sye.e(-1, 0, 80));
        dh0Var.k(b66Var, this.simpleActionBar, getResourceProvider());
        dh0Var.o = new ch0(this, b66Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(qf6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            in6 in6Var3 = this.K;
            if (in6Var3 != null && this.M != i2) {
                this.M = i2;
                in6Var3.r(f35VarArr[i2], false);
            }
        }
        return b66Var;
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
        if (i == es7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            dq6 dq6Var = this.S;
            if (dq6Var != null) {
                dq6Var.setUserInfo(userFull);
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
        dq6 dq6Var = this.S;
        if (dq6Var != null && this.simpleActionBar != null) {
            int closestTab = dq6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = qf6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        e0(qf6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    e0(qf6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    e0(qf6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    e0(qf6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                e0(qf6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                e0(qf6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                e0(qf6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                e0(qf6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                e0(qf6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                e0(qf6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                cg7 L0 = ah7.s1(this.currentAccount).L0(this.e);
                                if (L0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = L0.b.size() + L0.c;
                                }
                                e0(qf6.G(size2, "Channels", new Object[0]));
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
                a8 a8Var = this.J;
                float f3 = 0.5f;
                if (a8Var != null) {
                    a8Var.setEnabled(this.S.w());
                    a8 a8Var2 = this.J;
                    if (a8Var2.isEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    a8Var2.setAlpha(f2);
                }
                a8 a8Var3 = this.I;
                if (a8Var3 != null) {
                    a8Var3.setEnabled(this.S.t());
                    a8 a8Var4 = this.I;
                    if (a8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    a8Var4.setAlpha(f);
                }
                int Y = this.S.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        e0(qf6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    if (Y > 0) {
                        str2 = qf6.G(Y, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    e0(str2);
                } else {
                    if (Y > 0) {
                        str = qf6.G(Y, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    e0(str);
                }
                g0(true);
                ira iraVar = this.s;
                if (iraVar != null) {
                    if (Y > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iraVar.Y(z2, true);
                }
                b61 b61Var = this.O;
                if (b61Var != null) {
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
                        b61Var.i(qf6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        b61Var.i(qf6.M0(2131745621, null), z, true);
                    }
                    this.V = closestTab;
                }
                a8 a8Var5 = this.H;
                if (a8Var5 != null) {
                    if (Y <= 0) {
                        z4 = false;
                    }
                    a8Var5.setEnabled(z4);
                    a8 a8Var6 = this.H;
                    if (z4) {
                        f3 = 1.0f;
                    }
                    a8Var6.setAlpha(f3);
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
            int i2 = 2131746348;
            if (i == 2) {
                str = qf6.M0(2131746348, null);
            } else if (i == 1) {
                dq6 dq6Var = this.S;
                if (dq6Var != null && dq6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746369;
                }
                str = qf6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = qf6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = qf6.M0(2131748046, null);
                } else if (vh3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    if (a1 != null) {
                        user = getMessagesController().X1(Long.valueOf(a1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = jx2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (vh3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.self) {
                            str = qf6.M0(2131745613, null);
                        } else {
                            str = jx2.m(0, X1.first_name, X1.last_name);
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
                    str = qf6.M0(2131745127, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        bra braVar = this.simpleActionBar;
        if (z) {
            braVar.getClass();
            k63 k63Var = k63.h;
            if (!braVar.N()) {
                braVar.setTitle(str2);
                return;
            } else {
                braVar.c.e(str2, z3, 320L, k63Var);
                return;
            }
        }
        braVar.setTitle(str2);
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
        if (!this.S.y0()) {
            return false;
        }
        dq6 dq6Var = this.S;
        if (dq6Var.getSelectedTab() != dq6Var.L0.getFirstTabId()) {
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
            dq6 dq6Var = this.S;
            if (dq6Var.F1) {
                if (z) {
                    dq6Var.F(false);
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
        getNotificationCenter().b(this, es7.E0);
        getNotificationCenter().b(this, es7.i5);
        getNotificationCenter().b(this, es7.a3);
        if (vh3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (mhc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        moa moaVar = this.b;
        if (moaVar == null) {
            moaVar = new moa(this);
            this.b = moaVar;
        }
        moaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.E0);
        getNotificationCenter().n(this, es7.i5);
        getNotificationCenter().n(this, es7.a3);
        ie7 ie7Var = this.R;
        if (ie7Var != null) {
            this.R = null;
            pl.e3(ie7Var);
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
