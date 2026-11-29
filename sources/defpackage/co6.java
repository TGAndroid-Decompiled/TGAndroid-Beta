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
public final class co6 extends e implements sla, im4, kp7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public hl6 K;
    public final n15[] L;
    public int M;
    public FrameLayout N;
    public c61 O;
    public fn0 P;
    public View Q;
    public ec7 R;
    public bo6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public rla b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public moa s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public co6(Bundle bundle, rla rlaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new n15[2];
        this.M = -1;
        this.b = rlaVar;
    }

    public static int a0(co6 co6Var) {
        return co6Var.classGuid;
    }

    @Override
    public final List D() {
        String str;
        Activity parentActivity = getParentActivity();
        bq3 bq3Var = qfa.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new hm4(str.concat(" shape detector learning debug"), new yn6(this, (byte) 1)));
    }

    @Override
    public final void Q() {
        rla rlaVar;
        bo6 bo6Var = this.S;
        if (bo6Var != null && (rlaVar = this.b) != null) {
            bo6Var.setNewMediaCounts(rlaVar.c);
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
            i = hm.L(72.0f);
        } else {
            i = 0;
        }
        bo6 bo6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = zla.t2;
        bo6Var.i1(fh0.f(currentActionBarHeight - a.getCurrentActionBarHeight()) - hm.L(6.666f), fh0.e(this.mSystemInsets.b), fh0.e(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + hm.L(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i3 < hm.L(40.0f) && i <= 0) {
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
        float L = hm.L(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((L * f) + (-i));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        hl6 hl6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        hl6Var.setVisibility(i2);
        this.N.setTranslationY((L * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        FrameLayout frameLayout = this.N;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.S.u0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        fh0 fh0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 9));
        a46 a46Var = new a46((byte) 4, context, this);
        this.fragmentView = a46Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().G1().b && getMessagesController().G1().e()) {
            this.T = 11;
        }
        fh0 baseSimpleGlass = getBaseSimpleGlass();
        bo6 bo6Var = new bo6(this, context, this.e, this.b, this.c, this.d, this.T, this, new ao6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = bo6Var;
        bo6Var.setOnTopPanelShiftChanged(new yn6(this, (byte) 0));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        a46Var.addView(this.S, dve.c(-1.0f, -1));
        if (d0()) {
            moa a = this.simpleActionBar.v().a(0, 2131231248);
            this.s = a;
            a.setContentDescription(nd6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, 2131232444, nd6.M0(2131748372, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final co6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    boolean z;
                    int i3;
                    v31 j;
                    byte b = r2;
                    xx0 xx0Var = xx0.APP_ERROR;
                    co6 co6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = co6Var.E;
                            if (z2 && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = co6Var.x;
                            boolean z3 = !z2;
                            co6Var.E = z3;
                            a8Var2.setChecked(z3);
                            bo6 bo6Var2 = co6Var.S;
                            boolean z4 = co6Var.E;
                            boolean z5 = co6Var.F;
                            jka jkaVar = bo6Var2.f0;
                            if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                s8bVar2.n = z4;
                                s8bVar2.o = z5;
                                s8bVar2.d(true);
                            }
                            via viaVar = bo6Var2.h0;
                            if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                s8bVar.n = z4;
                                s8bVar.o = z5;
                                s8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = co6Var.F;
                            if (z6 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i5 = -co6Var.G;
                                co6Var.G = i5;
                                hm.A3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = co6Var.y;
                            boolean z7 = !z6;
                            co6Var.F = z7;
                            a8Var4.setChecked(z7);
                            bo6 bo6Var3 = co6Var.S;
                            boolean z8 = co6Var.E;
                            boolean z9 = co6Var.F;
                            jka jkaVar2 = bo6Var3.f0;
                            if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                s8bVar4.n = z8;
                                s8bVar4.o = z9;
                                s8bVar4.d(true);
                            }
                            via viaVar2 = bo6Var3.h0;
                            if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                s8bVar3.n = z8;
                                s8bVar3.o = z9;
                                s8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            if (co6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < co6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7(co6Var2, arrayList, z, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = d41.b0(co6Var2).L(2131623990, nd6.G(i3, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j();
                                } else {
                                    j = d41.b0(co6Var2).J(2131623980, nd6.G(i3, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j();
                                }
                                j.w = new x56(co6Var2, zArr2, (byte) 29);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e2 = this.s.e(9, 2131232445, nd6.M0(2131748371, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final co6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    boolean z;
                    int i3;
                    v31 j;
                    byte b = r2;
                    xx0 xx0Var = xx0.APP_ERROR;
                    co6 co6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = co6Var.E;
                            if (z2 && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = co6Var.x;
                            boolean z3 = !z2;
                            co6Var.E = z3;
                            a8Var2.setChecked(z3);
                            bo6 bo6Var2 = co6Var.S;
                            boolean z4 = co6Var.E;
                            boolean z5 = co6Var.F;
                            jka jkaVar = bo6Var2.f0;
                            if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                s8bVar2.n = z4;
                                s8bVar2.o = z5;
                                s8bVar2.d(true);
                            }
                            via viaVar = bo6Var2.h0;
                            if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                s8bVar.n = z4;
                                s8bVar.o = z5;
                                s8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = co6Var.F;
                            if (z6 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i5 = -co6Var.G;
                                co6Var.G = i5;
                                hm.A3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = co6Var.y;
                            boolean z7 = !z6;
                            co6Var.F = z7;
                            a8Var4.setChecked(z7);
                            bo6 bo6Var3 = co6Var.S;
                            boolean z8 = co6Var.E;
                            boolean z9 = co6Var.F;
                            jka jkaVar2 = bo6Var3.f0;
                            if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                s8bVar4.n = z8;
                                s8bVar4.o = z9;
                                s8bVar4.d(true);
                            }
                            via viaVar2 = bo6Var3.h0;
                            if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                s8bVar3.n = z8;
                                s8bVar3.o = z9;
                                s8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            if (co6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < co6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7(co6Var2, arrayList, z, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = d41.b0(co6Var2).L(2131623990, nd6.G(i3, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j();
                                } else {
                                    j = d41.b0(co6Var2).J(2131623980, nd6.G(i3, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j();
                                }
                                j.w = new x56(co6Var2, zArr2, (byte) 29);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e3 = this.s.e(10, 2131232083, nd6.M0(2131752591, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            moa moaVar = this.s;
            a8 d = moaVar.d(6, 0, null, nd6.M0(2131748375, null), true, true, moaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final co6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    boolean z;
                    int i3;
                    v31 j;
                    byte b = r2;
                    xx0 xx0Var = xx0.APP_ERROR;
                    co6 co6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = co6Var.E;
                            if (z2 && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = co6Var.x;
                            boolean z3 = !z2;
                            co6Var.E = z3;
                            a8Var2.setChecked(z3);
                            bo6 bo6Var2 = co6Var.S;
                            boolean z4 = co6Var.E;
                            boolean z5 = co6Var.F;
                            jka jkaVar = bo6Var2.f0;
                            if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                s8bVar2.n = z4;
                                s8bVar2.o = z5;
                                s8bVar2.d(true);
                            }
                            via viaVar = bo6Var2.h0;
                            if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                s8bVar.n = z4;
                                s8bVar.o = z5;
                                s8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = co6Var.F;
                            if (z6 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i5 = -co6Var.G;
                                co6Var.G = i5;
                                hm.A3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = co6Var.y;
                            boolean z7 = !z6;
                            co6Var.F = z7;
                            a8Var4.setChecked(z7);
                            bo6 bo6Var3 = co6Var.S;
                            boolean z8 = co6Var.E;
                            boolean z9 = co6Var.F;
                            jka jkaVar2 = bo6Var3.f0;
                            if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                s8bVar4.n = z8;
                                s8bVar4.o = z9;
                                s8bVar4.d(true);
                            }
                            via viaVar2 = bo6Var3.h0;
                            if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                s8bVar3.n = z8;
                                s8bVar3.o = z9;
                                s8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            if (co6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < co6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7(co6Var2, arrayList, z, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = d41.b0(co6Var2).L(2131623990, nd6.G(i3, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j();
                                } else {
                                    j = d41.b0(co6Var2).J(2131623980, nd6.G(i3, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j();
                                }
                                j.w = new x56(co6Var2, zArr2, (byte) 29);
                                return;
                            }
                            return;
                    }
                }
            });
            moa moaVar2 = this.s;
            a8 d2 = moaVar2.d(7, 0, null, nd6.M0(2131748374, null), true, true, moaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final co6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    boolean z;
                    int i3;
                    v31 j;
                    byte b = r2;
                    xx0 xx0Var = xx0.APP_ERROR;
                    co6 co6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = co6Var.E;
                            if (z2 && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = co6Var.x;
                            boolean z3 = !z2;
                            co6Var.E = z3;
                            a8Var2.setChecked(z3);
                            bo6 bo6Var2 = co6Var.S;
                            boolean z4 = co6Var.E;
                            boolean z5 = co6Var.F;
                            jka jkaVar = bo6Var2.f0;
                            if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                s8bVar2.n = z4;
                                s8bVar2.o = z5;
                                s8bVar2.d(true);
                            }
                            via viaVar = bo6Var2.h0;
                            if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                s8bVar.n = z4;
                                s8bVar.o = z5;
                                s8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = co6Var.F;
                            if (z6 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i5 = -co6Var.G;
                                co6Var.G = i5;
                                hm.A3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = co6Var.y;
                            boolean z7 = !z6;
                            co6Var.F = z7;
                            a8Var4.setChecked(z7);
                            bo6 bo6Var3 = co6Var.S;
                            boolean z8 = co6Var.E;
                            boolean z9 = co6Var.F;
                            jka jkaVar2 = bo6Var3.f0;
                            if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                s8bVar4.n = z8;
                                s8bVar4.o = z9;
                                s8bVar4.d(true);
                            }
                            via viaVar2 = bo6Var3.h0;
                            if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                s8bVar3.n = z8;
                                s8bVar3.o = z9;
                                s8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            if (co6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < co6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7(co6Var2, arrayList, z, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = d41.b0(co6Var2).L(2131623990, nd6.G(i3, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j();
                                } else {
                                    j = d41.b0(co6Var2).J(2131623980, nd6.G(i3, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j();
                                }
                                j.w = new x56(co6Var2, zArr2, (byte) 29);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        n15[] n15VarArr = this.L;
        if (i3 == 1) {
            hl6 hl6Var = new hl6(context, getResourceProvider());
            this.K = hl6Var;
            hl6Var.setClipChildren(false);
            this.K.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
            n15VarArr[0] = n15.c(context, getResourceProvider(), m15.S, 2131746346);
            n15VarArr[1] = n15.c(context, getResourceProvider(), m15.T, 2131746322);
            for (int i4 = 0; i4 < n15VarArr.length; i4++) {
                n15VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 11));
                this.K.addView(n15VarArr[i4]);
                this.K.j(n15VarArr[i4], true, false);
            }
            fh0Var = baseSimpleGlass;
            jm0 c = fh0Var.c.c(this.K, swd.g(getResourceProvider()), false);
            um8.r(c, hm.L(28.0f), 7.666f);
            this.K.setBackground(c);
            a46Var.addView(this.K, dve.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(hm.L(16.0f), hm.L(8.0f), hm.L(16.0f), hm.L(8.0f));
            c61 c61Var = new c61(getResourceProvider(), context, true);
            this.O = c61Var;
            c61Var.i(nd6.M0(2131745605, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final co6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    boolean z;
                    int i32;
                    v31 j;
                    byte b = r2;
                    xx0 xx0Var = xx0.APP_ERROR;
                    co6 co6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = co6Var.E;
                            if (z2 && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i42 = -co6Var.G;
                                co6Var.G = i42;
                                hm.A3(i42, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = co6Var.x;
                            boolean z3 = !z2;
                            co6Var.E = z3;
                            a8Var2.setChecked(z3);
                            bo6 bo6Var2 = co6Var.S;
                            boolean z4 = co6Var.E;
                            boolean z5 = co6Var.F;
                            jka jkaVar = bo6Var2.f0;
                            if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                s8bVar2.n = z4;
                                s8bVar2.o = z5;
                                s8bVar2.d(true);
                            }
                            via viaVar = bo6Var2.h0;
                            if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                s8bVar.n = z4;
                                s8bVar.o = z5;
                                s8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = co6Var.F;
                            if (z6 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i5 = -co6Var.G;
                                co6Var.G = i5;
                                hm.A3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = co6Var.y;
                            boolean z7 = !z6;
                            co6Var.F = z7;
                            a8Var4.setChecked(z7);
                            bo6 bo6Var3 = co6Var.S;
                            boolean z8 = co6Var.E;
                            boolean z9 = co6Var.F;
                            jka jkaVar2 = bo6Var3.f0;
                            if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                s8bVar4.n = z8;
                                s8bVar4.o = z9;
                                s8bVar4.d(true);
                            }
                            via viaVar2 = bo6Var3.h0;
                            if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                s8bVar3.n = z8;
                                s8bVar3.o = z9;
                                s8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            if (co6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < co6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7(co6Var2, arrayList, z, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = d41.b0(co6Var2).L(2131623990, nd6.G(i32, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j();
                                } else {
                                    j = d41.b0(co6Var2).J(2131623980, nd6.G(i32, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j();
                                }
                                j.w = new x56(co6Var2, zArr2, (byte) 29);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, dve.c(56.0f, -1));
            this.N.setVisibility(4);
            a46Var.addView(this.N, dve.e(-1, 72, 80));
            this.P = new fn0(0, new lh6(this, (byte) 3), r53.h, 320L, false);
            setBulletinDelegate(new s20(this, (byte) 12));
        } else {
            fh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.e(view);
        View view2 = this.Q;
        view2.setBackground(fh0Var.a(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(fh0Var.b(view3));
        View view4 = this.navigationBarFadeView;
        hl6 hl6Var2 = this.K;
        if (hl6Var2 != null) {
            childCount = a46Var.indexOfChild(hl6Var2);
        } else {
            childCount = a46Var.getChildCount();
        }
        a46Var.addView(view4, childCount, dve.e(-1, 0, 80));
        fh0Var.i(a46Var, this.simpleActionBar, getResourceProvider());
        fh0Var.o = new eh0(this, a46Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(nd6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            hl6 hl6Var3 = this.K;
            if (hl6Var3 != null && this.M != i2) {
                this.M = i2;
                hl6Var3.r(n15VarArr[i2], false);
            }
        }
        return a46Var;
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
        if (i == op7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            bo6 bo6Var = this.S;
            if (bo6Var != null) {
                bo6Var.setUserInfo(userFull);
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
        bo6 bo6Var = this.S;
        if (bo6Var != null && this.simpleActionBar != null) {
            int closestTab = bo6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = nd6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        e0(nd6.G(getMessagesController().G1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    e0(nd6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    e0(nd6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    e0(nd6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                e0(nd6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                e0(nd6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                e0(nd6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                e0(nd6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                e0(nd6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                e0(nd6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                ae7 M0 = ye7.t1(this.currentAccount).M0(this.e);
                                if (M0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = M0.b.size() + M0.c;
                                }
                                e0(nd6.G(size2, "Channels", new Object[0]));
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
                    a8Var.setEnabled(this.S.t());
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
                    a8Var3.setEnabled(this.S.s());
                    a8 a8Var4 = this.I;
                    if (a8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    a8Var4.setAlpha(f);
                }
                int W = this.S.W(closestTab);
                if (this.a == 3) {
                    if (W > 0) {
                        e0(nd6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    if (W > 0) {
                        str2 = nd6.G(W, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    e0(str2);
                } else {
                    if (W > 0) {
                        str = nd6.G(W, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    e0(str);
                }
                g0(true);
                moa moaVar = this.s;
                if (moaVar != null) {
                    if (W > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    moaVar.Y(z2, true);
                }
                c61 c61Var = this.O;
                if (c61Var != null) {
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
                        c61Var.i(nd6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        c61Var.i(nd6.M0(2131745605, null), z, true);
                    }
                    this.V = closestTab;
                }
                a8 a8Var5 = this.H;
                if (a8Var5 != null) {
                    if (W <= 0) {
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
            int i2 = 2131746329;
            if (i == 2) {
                str = nd6.M0(2131746329, null);
            } else if (i == 1) {
                bo6 bo6Var = this.S;
                if (bo6Var != null && bo6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746350;
                }
                str = nd6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = nd6.M0(2131754213, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = nd6.M0(2131748025, null);
                } else if (fh3.B(j)) {
                    TLRPC.EncryptedChat b1 = getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L)));
                    if (b1 != null) {
                        user = getMessagesController().Y1(Long.valueOf(b1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = rw2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (fh3.D(j)) {
                    TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
                    if (Y1 != null) {
                        if (Y1.self) {
                            str = nd6.M0(2131745597, null);
                        } else {
                            str = rw2.m(0, Y1.first_name, Y1.last_name);
                        }
                    }
                    str = null;
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                    if (N0 != null) {
                        str = N0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = nd6.M0(2131745111, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        eoa eoaVar = this.simpleActionBar;
        if (z) {
            eoaVar.getClass();
            eoaVar.L(str2, z3, 320L, r53.h);
            return;
        }
        eoaVar.setTitle(str2);
    }

    @Override
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        if (getLastStoryViewer() != null && getLastStoryViewer().y()) {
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
        if (!this.S.u0()) {
            return false;
        }
        bo6 bo6Var = this.S;
        if (bo6Var.getSelectedTab() != bo6Var.L0.getFirstTabId()) {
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
            bo6 bo6Var = this.S;
            if (bo6Var.F1) {
                if (z) {
                    bo6Var.E(false);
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
        getNotificationCenter().b(this, op7.E0);
        getNotificationCenter().b(this, op7.i5);
        getNotificationCenter().b(this, op7.a3);
        if (fh3.D(this.e) && this.f == 0) {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e));
            if (nec.D(Y1)) {
                getMessagesController().p3(this.classGuid, Y1, false);
                this.d = getMessagesController().Z1(this.e);
            }
        }
        rla rlaVar = this.b;
        if (rlaVar == null) {
            rlaVar = new rla(this);
            this.b = rlaVar;
        }
        rlaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.E0);
        getNotificationCenter().n(this, op7.i5);
        getNotificationCenter().n(this, op7.a3);
        ec7 ec7Var = this.R;
        if (ec7Var != null) {
            this.R = null;
            hm.c3(ec7Var);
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
