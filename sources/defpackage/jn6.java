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
public final class jn6 extends e implements lla, am4, ap7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public mk6 K;
    public final r05[] L;
    public int M;
    public FrameLayout N;
    public d51 O;
    public fm0 P;
    public View Q;
    public hb7 R;
    public in6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public kla b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public doa s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public jn6(Bundle bundle, kla klaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new r05[2];
        this.M = -1;
        this.b = klaVar;
    }

    public static int Y(jn6 jn6Var) {
        return jn6Var.classGuid;
    }

    @Override
    public final List D() {
        String str;
        Activity parentActivity = getParentActivity();
        ep3 ep3Var = kfa.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new zl4(str.concat(" shape detector learning debug"), new en6(this, (byte) 1)));
    }

    @Override
    public final void P() {
        kla klaVar;
        in6 in6Var = this.S;
        if (in6Var != null && (klaVar = this.b) != null) {
            in6Var.setNewMediaCounts(klaVar.c);
        }
        d0();
    }

    public final void Z() {
        int i;
        if (this.S == null) {
            return;
        }
        int i2 = 0;
        if (this.K != null) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        in6 in6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = sla.t2;
        in6Var.i1(eg0.f(currentActionBarHeight - a.getCurrentActionBarHeight()) - gl.M(6.666f), eg0.e(this.mSystemInsets.b), eg0.e(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + gl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i3 < gl.M(40.0f) && i <= 0) {
                i2 = 8;
            }
            view2.setVisibility(i2);
            this.navigationBarFadeView.requestLayout();
        }
        a0();
    }

    public final void a0() {
        int i;
        int i2;
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = gl.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        mk6 mk6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        mk6Var.setVisibility(i2);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        FrameLayout frameLayout = this.N;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
    }

    public final boolean b0() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final void c0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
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
        eg0 eg0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 9));
        f36 f36Var = new f36((byte) 4, context, this);
        this.fragmentView = f36Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        in6 in6Var = new in6(this, context, this.e, this.b, this.c, this.d, this.T, this, new hn6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = in6Var;
        in6Var.setOnTopPanelShiftChanged(new en6(this, (byte) 0));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        f36Var.addView(this.S, que.c(-1.0f, -1));
        if (b0()) {
            doa a = this.simpleActionBar.v().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(sc6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, 2131232446, sc6.M0(2131748396, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final jn6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    boolean z;
                    int i3;
                    w21 j;
                    byte b = r2;
                    yw0 yw0Var = yw0.APP_ERROR;
                    jn6 jn6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jn6Var.S.O1(null, null);
                            if (O1 != null) {
                                jn6Var.f0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jn6Var.S.P1(null, null);
                            if (P1 != null) {
                                jn6Var.f0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jn6Var.E;
                            if (z2 && !jn6Var.F) {
                                yw0Var.a();
                                a8 a8Var = jn6Var.x;
                                int i4 = -jn6Var.G;
                                jn6Var.G = i4;
                                gl.B3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jn6Var.x;
                            boolean z3 = !z2;
                            jn6Var.E = z3;
                            a8Var2.setChecked(z3);
                            in6 in6Var2 = jn6Var.S;
                            boolean z4 = jn6Var.E;
                            boolean z5 = jn6Var.F;
                            cka ckaVar = in6Var2.f0;
                            if (ckaVar != null && (l8bVar2 = ckaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            nia niaVar = in6Var2.h0;
                            if (niaVar != null && (l8bVar = niaVar.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jn6Var.F;
                            if (z6 && !jn6Var.E) {
                                yw0Var.a();
                                a8 a8Var3 = jn6Var.y;
                                int i5 = -jn6Var.G;
                                jn6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jn6Var.y;
                            boolean z7 = !z6;
                            jn6Var.F = z7;
                            a8Var4.setChecked(z7);
                            in6 in6Var3 = jn6Var.S;
                            boolean z8 = jn6Var.E;
                            boolean z9 = jn6Var.F;
                            cka ckaVar2 = in6Var3.f0;
                            if (ckaVar2 != null && (l8bVar4 = ckaVar2.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            nia niaVar2 = in6Var3.h0;
                            if (niaVar2 != null && (l8bVar3 = niaVar2.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jn6 jn6Var2 = this.b;
                            hb7 hb7Var = jn6Var2.R;
                            if (hb7Var != null) {
                                hb7Var.run();
                                jn6Var2.R = null;
                            }
                            w21.e();
                            if (jn6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jn6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jn6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((y57) jn6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jn6Var2.S.E(false);
                            if (z) {
                                jn6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jn6Var2.getMessagesController().O1().q0(jn6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jn6Var2.R = new hb7(jn6Var2, arrayList, z, (byte) 28);
                                d75 d75Var = new d75(jn6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = e31.b0(jn6Var2).L(2131623990, sc6.G(i3, "StorySavedTitle", new Object[0]), sc6.M0(2131744130, null), sc6.M0(2131743534, null), d75Var).j();
                                } else {
                                    j = e31.b0(jn6Var2).J(2131623980, sc6.G(i3, "StoryArchived", new Object[0]), sc6.M0(2131743534, null), 5000, false, d75Var).j();
                                }
                                j.w = new c76(jn6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e2 = this.s.e(9, 2131232447, sc6.M0(2131748395, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final jn6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    boolean z;
                    int i3;
                    w21 j;
                    byte b = r2;
                    yw0 yw0Var = yw0.APP_ERROR;
                    jn6 jn6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jn6Var.S.O1(null, null);
                            if (O1 != null) {
                                jn6Var.f0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jn6Var.S.P1(null, null);
                            if (P1 != null) {
                                jn6Var.f0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jn6Var.E;
                            if (z2 && !jn6Var.F) {
                                yw0Var.a();
                                a8 a8Var = jn6Var.x;
                                int i4 = -jn6Var.G;
                                jn6Var.G = i4;
                                gl.B3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jn6Var.x;
                            boolean z3 = !z2;
                            jn6Var.E = z3;
                            a8Var2.setChecked(z3);
                            in6 in6Var2 = jn6Var.S;
                            boolean z4 = jn6Var.E;
                            boolean z5 = jn6Var.F;
                            cka ckaVar = in6Var2.f0;
                            if (ckaVar != null && (l8bVar2 = ckaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            nia niaVar = in6Var2.h0;
                            if (niaVar != null && (l8bVar = niaVar.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jn6Var.F;
                            if (z6 && !jn6Var.E) {
                                yw0Var.a();
                                a8 a8Var3 = jn6Var.y;
                                int i5 = -jn6Var.G;
                                jn6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jn6Var.y;
                            boolean z7 = !z6;
                            jn6Var.F = z7;
                            a8Var4.setChecked(z7);
                            in6 in6Var3 = jn6Var.S;
                            boolean z8 = jn6Var.E;
                            boolean z9 = jn6Var.F;
                            cka ckaVar2 = in6Var3.f0;
                            if (ckaVar2 != null && (l8bVar4 = ckaVar2.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            nia niaVar2 = in6Var3.h0;
                            if (niaVar2 != null && (l8bVar3 = niaVar2.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jn6 jn6Var2 = this.b;
                            hb7 hb7Var = jn6Var2.R;
                            if (hb7Var != null) {
                                hb7Var.run();
                                jn6Var2.R = null;
                            }
                            w21.e();
                            if (jn6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jn6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jn6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((y57) jn6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jn6Var2.S.E(false);
                            if (z) {
                                jn6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jn6Var2.getMessagesController().O1().q0(jn6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jn6Var2.R = new hb7(jn6Var2, arrayList, z, (byte) 28);
                                d75 d75Var = new d75(jn6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = e31.b0(jn6Var2).L(2131623990, sc6.G(i3, "StorySavedTitle", new Object[0]), sc6.M0(2131744130, null), sc6.M0(2131743534, null), d75Var).j();
                                } else {
                                    j = e31.b0(jn6Var2).J(2131623980, sc6.G(i3, "StoryArchived", new Object[0]), sc6.M0(2131743534, null), 5000, false, d75Var).j();
                                }
                                j.w = new c76(jn6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e3 = this.s.e(10, 2131232085, sc6.M0(2131752615, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            doa doaVar = this.s;
            a8 d = doaVar.d(6, 0, null, sc6.M0(2131748399, null), true, true, doaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final jn6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    boolean z;
                    int i3;
                    w21 j;
                    byte b = r2;
                    yw0 yw0Var = yw0.APP_ERROR;
                    jn6 jn6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jn6Var.S.O1(null, null);
                            if (O1 != null) {
                                jn6Var.f0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jn6Var.S.P1(null, null);
                            if (P1 != null) {
                                jn6Var.f0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jn6Var.E;
                            if (z2 && !jn6Var.F) {
                                yw0Var.a();
                                a8 a8Var = jn6Var.x;
                                int i4 = -jn6Var.G;
                                jn6Var.G = i4;
                                gl.B3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jn6Var.x;
                            boolean z3 = !z2;
                            jn6Var.E = z3;
                            a8Var2.setChecked(z3);
                            in6 in6Var2 = jn6Var.S;
                            boolean z4 = jn6Var.E;
                            boolean z5 = jn6Var.F;
                            cka ckaVar = in6Var2.f0;
                            if (ckaVar != null && (l8bVar2 = ckaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            nia niaVar = in6Var2.h0;
                            if (niaVar != null && (l8bVar = niaVar.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jn6Var.F;
                            if (z6 && !jn6Var.E) {
                                yw0Var.a();
                                a8 a8Var3 = jn6Var.y;
                                int i5 = -jn6Var.G;
                                jn6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jn6Var.y;
                            boolean z7 = !z6;
                            jn6Var.F = z7;
                            a8Var4.setChecked(z7);
                            in6 in6Var3 = jn6Var.S;
                            boolean z8 = jn6Var.E;
                            boolean z9 = jn6Var.F;
                            cka ckaVar2 = in6Var3.f0;
                            if (ckaVar2 != null && (l8bVar4 = ckaVar2.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            nia niaVar2 = in6Var3.h0;
                            if (niaVar2 != null && (l8bVar3 = niaVar2.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jn6 jn6Var2 = this.b;
                            hb7 hb7Var = jn6Var2.R;
                            if (hb7Var != null) {
                                hb7Var.run();
                                jn6Var2.R = null;
                            }
                            w21.e();
                            if (jn6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jn6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jn6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((y57) jn6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jn6Var2.S.E(false);
                            if (z) {
                                jn6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jn6Var2.getMessagesController().O1().q0(jn6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jn6Var2.R = new hb7(jn6Var2, arrayList, z, (byte) 28);
                                d75 d75Var = new d75(jn6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = e31.b0(jn6Var2).L(2131623990, sc6.G(i3, "StorySavedTitle", new Object[0]), sc6.M0(2131744130, null), sc6.M0(2131743534, null), d75Var).j();
                                } else {
                                    j = e31.b0(jn6Var2).J(2131623980, sc6.G(i3, "StoryArchived", new Object[0]), sc6.M0(2131743534, null), 5000, false, d75Var).j();
                                }
                                j.w = new c76(jn6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            doa doaVar2 = this.s;
            a8 d2 = doaVar2.d(7, 0, null, sc6.M0(2131748398, null), true, true, doaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final jn6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    boolean z;
                    int i3;
                    w21 j;
                    byte b = r2;
                    yw0 yw0Var = yw0.APP_ERROR;
                    jn6 jn6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jn6Var.S.O1(null, null);
                            if (O1 != null) {
                                jn6Var.f0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jn6Var.S.P1(null, null);
                            if (P1 != null) {
                                jn6Var.f0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jn6Var.E;
                            if (z2 && !jn6Var.F) {
                                yw0Var.a();
                                a8 a8Var = jn6Var.x;
                                int i4 = -jn6Var.G;
                                jn6Var.G = i4;
                                gl.B3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jn6Var.x;
                            boolean z3 = !z2;
                            jn6Var.E = z3;
                            a8Var2.setChecked(z3);
                            in6 in6Var2 = jn6Var.S;
                            boolean z4 = jn6Var.E;
                            boolean z5 = jn6Var.F;
                            cka ckaVar = in6Var2.f0;
                            if (ckaVar != null && (l8bVar2 = ckaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            nia niaVar = in6Var2.h0;
                            if (niaVar != null && (l8bVar = niaVar.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jn6Var.F;
                            if (z6 && !jn6Var.E) {
                                yw0Var.a();
                                a8 a8Var3 = jn6Var.y;
                                int i5 = -jn6Var.G;
                                jn6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jn6Var.y;
                            boolean z7 = !z6;
                            jn6Var.F = z7;
                            a8Var4.setChecked(z7);
                            in6 in6Var3 = jn6Var.S;
                            boolean z8 = jn6Var.E;
                            boolean z9 = jn6Var.F;
                            cka ckaVar2 = in6Var3.f0;
                            if (ckaVar2 != null && (l8bVar4 = ckaVar2.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            nia niaVar2 = in6Var3.h0;
                            if (niaVar2 != null && (l8bVar3 = niaVar2.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jn6 jn6Var2 = this.b;
                            hb7 hb7Var = jn6Var2.R;
                            if (hb7Var != null) {
                                hb7Var.run();
                                jn6Var2.R = null;
                            }
                            w21.e();
                            if (jn6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jn6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jn6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((y57) jn6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jn6Var2.S.E(false);
                            if (z) {
                                jn6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jn6Var2.getMessagesController().O1().q0(jn6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jn6Var2.R = new hb7(jn6Var2, arrayList, z, (byte) 28);
                                d75 d75Var = new d75(jn6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = e31.b0(jn6Var2).L(2131623990, sc6.G(i3, "StorySavedTitle", new Object[0]), sc6.M0(2131744130, null), sc6.M0(2131743534, null), d75Var).j();
                                } else {
                                    j = e31.b0(jn6Var2).J(2131623980, sc6.G(i3, "StoryArchived", new Object[0]), sc6.M0(2131743534, null), 5000, false, d75Var).j();
                                }
                                j.w = new c76(jn6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        r05[] r05VarArr = this.L;
        if (i3 == 1) {
            mk6 mk6Var = new mk6(context, getResourceProvider());
            this.K = mk6Var;
            mk6Var.setClipChildren(false);
            this.K.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
            r05VarArr[0] = r05.c(context, getResourceProvider(), q05.S, 2131746370);
            r05VarArr[1] = r05.c(context, getResourceProvider(), q05.T, 2131746346);
            for (int i4 = 0; i4 < r05VarArr.length; i4++) {
                r05VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 11));
                this.K.addView(r05VarArr[i4]);
                this.K.j(r05VarArr[i4], true, false);
            }
            eg0Var = baseSimpleGlass;
            jl0 c = eg0Var.c.c(this.K, awd.g(getResourceProvider()), false);
            km8.r(c, gl.M(28.0f), 7.666f);
            this.K.setBackground(c);
            f36Var.addView(this.K, que.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(gl.M(16.0f), gl.M(8.0f), gl.M(16.0f), gl.M(8.0f));
            d51 d51Var = new d51(getResourceProvider(), context, true);
            this.O = d51Var;
            d51Var.i(sc6.M0(2131745629, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final jn6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    boolean z;
                    int i32;
                    w21 j;
                    byte b = r2;
                    yw0 yw0Var = yw0.APP_ERROR;
                    jn6 jn6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jn6Var.S.O1(null, null);
                            if (O1 != null) {
                                jn6Var.f0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jn6Var.S.P1(null, null);
                            if (P1 != null) {
                                jn6Var.f0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jn6Var.E;
                            if (z2 && !jn6Var.F) {
                                yw0Var.a();
                                a8 a8Var = jn6Var.x;
                                int i42 = -jn6Var.G;
                                jn6Var.G = i42;
                                gl.B3(i42, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jn6Var.x;
                            boolean z3 = !z2;
                            jn6Var.E = z3;
                            a8Var2.setChecked(z3);
                            in6 in6Var2 = jn6Var.S;
                            boolean z4 = jn6Var.E;
                            boolean z5 = jn6Var.F;
                            cka ckaVar = in6Var2.f0;
                            if (ckaVar != null && (l8bVar2 = ckaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            nia niaVar = in6Var2.h0;
                            if (niaVar != null && (l8bVar = niaVar.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jn6Var.F;
                            if (z6 && !jn6Var.E) {
                                yw0Var.a();
                                a8 a8Var3 = jn6Var.y;
                                int i5 = -jn6Var.G;
                                jn6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jn6Var.y;
                            boolean z7 = !z6;
                            jn6Var.F = z7;
                            a8Var4.setChecked(z7);
                            in6 in6Var3 = jn6Var.S;
                            boolean z8 = jn6Var.E;
                            boolean z9 = jn6Var.F;
                            cka ckaVar2 = in6Var3.f0;
                            if (ckaVar2 != null && (l8bVar4 = ckaVar2.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            nia niaVar2 = in6Var3.h0;
                            if (niaVar2 != null && (l8bVar3 = niaVar2.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jn6 jn6Var2 = this.b;
                            hb7 hb7Var = jn6Var2.R;
                            if (hb7Var != null) {
                                hb7Var.run();
                                jn6Var2.R = null;
                            }
                            w21.e();
                            if (jn6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jn6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < jn6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((y57) jn6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            jn6Var2.S.E(false);
                            if (z) {
                                jn6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jn6Var2.getMessagesController().O1().q0(jn6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jn6Var2.R = new hb7(jn6Var2, arrayList, z, (byte) 28);
                                d75 d75Var = new d75(jn6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = e31.b0(jn6Var2).L(2131623990, sc6.G(i32, "StorySavedTitle", new Object[0]), sc6.M0(2131744130, null), sc6.M0(2131743534, null), d75Var).j();
                                } else {
                                    j = e31.b0(jn6Var2).J(2131623980, sc6.G(i32, "StoryArchived", new Object[0]), sc6.M0(2131743534, null), 5000, false, d75Var).j();
                                }
                                j.w = new c76(jn6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, que.c(56.0f, -1));
            this.N.setVisibility(4);
            f36Var.addView(this.N, que.e(-1, 72, 80));
            this.P = new fm0(0, new gn6(this, (byte) 0), t43.h, 320L, false);
            setBulletinDelegate(new s10(this, (byte) 12));
        } else {
            eg0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.e(view);
        View view2 = this.Q;
        view2.setBackground(eg0Var.a(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(eg0Var.b(view3));
        View view4 = this.navigationBarFadeView;
        mk6 mk6Var2 = this.K;
        if (mk6Var2 != null) {
            childCount = f36Var.indexOfChild(mk6Var2);
        } else {
            childCount = f36Var.getChildCount();
        }
        f36Var.addView(view4, childCount, que.e(-1, 0, 80));
        eg0Var.i(f36Var, this.simpleActionBar, getResourceProvider());
        eg0Var.o = new dg0(this, f36Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        e0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(sc6.H(' ', "FoundStories", i));
        }
        Z();
        d0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            mk6 mk6Var3 = this.K;
            if (mk6Var3 != null && this.M != i2) {
                this.M = i2;
                mk6Var3.r(r05VarArr[i2], false);
            }
        }
        return f36Var;
    }

    public final void d0() {
        String str;
        String str2;
        boolean z;
        int size;
        boolean z2;
        float f;
        float f2;
        int size2;
        int i;
        in6 in6Var = this.S;
        if (in6Var != null && this.simpleActionBar != null) {
            int closestTab = in6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = sc6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        c0(sc6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    c0(sc6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    c0(sc6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    c0(sc6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                c0(sc6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                c0(sc6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                c0(sc6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                c0(sc6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                c0(sc6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                c0(sc6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                ed7 L0 = ce7.s1(this.currentAccount).L0(this.e);
                                if (L0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = L0.b.size() + L0.c;
                                }
                                c0(sc6.G(size2, "Channels", new Object[0]));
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
                        c0(sc6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    if (W > 0) {
                        str2 = sc6.G(W, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    c0(str2);
                } else {
                    if (W > 0) {
                        str = sc6.G(W, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    c0(str);
                }
                e0(true);
                doa doaVar = this.s;
                if (doaVar != null) {
                    if (W > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    doaVar.Y(z2, true);
                }
                d51 d51Var = this.O;
                if (d51Var != null) {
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
                        d51Var.i(sc6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        d51Var.i(sc6.M0(2131745629, null), z, true);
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

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            in6 in6Var = this.S;
            if (in6Var != null) {
                in6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(boolean z) {
        long j;
        String str;
        TLRPC.User user;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746353;
            if (i == 2) {
                str = sc6.M0(2131746353, null);
            } else if (i == 1) {
                in6 in6Var = this.S;
                if (in6Var != null && in6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746374;
                }
                str = sc6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = sc6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = sc6.M0(2131748049, null);
                } else if (fg3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    if (a1 != null) {
                        user = getMessagesController().X1(Long.valueOf(a1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = uv2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (fg3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.self) {
                            str = sc6.M0(2131745621, null);
                        } else {
                            str = uv2.m(0, X1.first_name, X1.last_name);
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
                    str = sc6.M0(2131745135, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        vna vnaVar = this.simpleActionBar;
        if (z) {
            vnaVar.getClass();
            vnaVar.K(str2, z3, 320L, t43.h);
            return;
        }
        vnaVar.setTitle(str2);
    }

    public final void f0(boolean z, boolean z2) {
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
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        if (getLastStoryViewer() != null && getLastStoryViewer().z()) {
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

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.S.u0()) {
            return false;
        }
        in6 in6Var = this.S;
        if (in6Var.getSelectedTab() != in6Var.L0.getFirstTabId()) {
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
            in6 in6Var = this.S;
            if (in6Var.F1) {
                if (z) {
                    in6Var.E(false);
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
        getNotificationCenter().b(this, ep7.E0);
        getNotificationCenter().b(this, ep7.i5);
        getNotificationCenter().b(this, ep7.b3);
        if (fg3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (cec.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        kla klaVar = this.b;
        if (klaVar == null) {
            klaVar = new kla(this);
            this.b = klaVar;
        }
        klaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.E0);
        getNotificationCenter().n(this, ep7.i5);
        getNotificationCenter().n(this, ep7.b3);
        hb7 hb7Var = this.R;
        if (hb7Var != null) {
            this.R = null;
            gl.d3(hb7Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        Z();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
