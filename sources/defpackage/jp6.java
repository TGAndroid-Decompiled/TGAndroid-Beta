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
public final class jp6 extends e implements yna, cn4, kr7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public nm6 K;
    public final j25[] L;
    public int M;
    public FrameLayout N;
    public o51 O;
    public qm0 P;
    public View Q;
    public kd7 R;
    public ip6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public xna b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public sqa s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public jp6(Bundle bundle, xna xnaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new j25[2];
        this.M = -1;
        this.b = xnaVar;
    }

    public static int a0(jp6 jp6Var) {
        return jp6Var.classGuid;
    }

    @Override
    public final List E() {
        String str;
        Activity parentActivity = getParentActivity();
        aq3 aq3Var = vha.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new bn4(str.concat(" shape detector learning debug"), new ep6(this, (byte) 1)));
    }

    @Override
    public final void R() {
        xna xnaVar;
        ip6 ip6Var = this.S;
        if (ip6Var != null && (xnaVar = this.b) != null) {
            ip6Var.setNewMediaCounts(xnaVar.c);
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
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        ip6 ip6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = foa.t2;
        ip6Var.i1(pg0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - gl.M(6.666f), pg0.g(this.mSystemInsets.b), pg0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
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
        c0();
    }

    public final void c0() {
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
        nm6 nm6Var = this.K;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        nm6Var.setVisibility(i2);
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
        if (!this.S.u0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        pg0 pg0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 8));
        f56 f56Var = new f56((byte) 4, context, this);
        this.fragmentView = f56Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        ip6 ip6Var = new ip6(this, context, this.e, this.b, this.c, this.d, this.T, this, new hp6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = ip6Var;
        ip6Var.setOnTopPanelShiftChanged(new ep6(this, (byte) 0));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        f56Var.addView(this.S, vxe.c(-1.0f, -1));
        if (d0()) {
            sqa a = this.simpleActionBar.F().a(0, 2131231250);
            this.s = a;
            a.setContentDescription(ue6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, 2131232446, ue6.M0(2131748393, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final jp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    boolean z;
                    int i3;
                    h31 j;
                    byte b = r2;
                    jx0 jx0Var = jx0.APP_ERROR;
                    jp6 jp6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jp6Var.E;
                            if (z2 && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jp6Var.x;
                            boolean z3 = !z2;
                            jp6Var.E = z3;
                            a8Var2.setChecked(z3);
                            ip6 ip6Var2 = jp6Var.S;
                            boolean z4 = jp6Var.E;
                            boolean z5 = jp6Var.F;
                            oma omaVar = ip6Var2.f0;
                            if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                xabVar2.n = z4;
                                xabVar2.o = z5;
                                xabVar2.d(true);
                            }
                            ala alaVar = ip6Var2.h0;
                            if (alaVar != null && (xabVar = alaVar.s) != null) {
                                xabVar.n = z4;
                                xabVar.o = z5;
                                xabVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jp6Var.F;
                            if (z6 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i5 = -jp6Var.G;
                                jp6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jp6Var.y;
                            boolean z7 = !z6;
                            jp6Var.F = z7;
                            a8Var4.setChecked(z7);
                            ip6 ip6Var3 = jp6Var.S;
                            boolean z8 = jp6Var.E;
                            boolean z9 = jp6Var.F;
                            oma omaVar2 = ip6Var3.f0;
                            if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                xabVar4.n = z8;
                                xabVar4.o = z9;
                                xabVar4.d(true);
                            }
                            ala alaVar2 = ip6Var3.h0;
                            if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                xabVar3.n = z8;
                                xabVar3.o = z9;
                                xabVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            if (jp6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jp6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z, (byte) 28);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = p31.b0(jp6Var2).L(2131623990, ue6.G(i3, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j();
                                } else {
                                    j = p31.b0(jp6Var2).J(2131623980, ue6.G(i3, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j();
                                }
                                j.w = new c96(jp6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e2 = this.s.e(9, 2131232447, ue6.M0(2131748392, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final jp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    boolean z;
                    int i3;
                    h31 j;
                    byte b = r2;
                    jx0 jx0Var = jx0.APP_ERROR;
                    jp6 jp6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jp6Var.E;
                            if (z2 && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jp6Var.x;
                            boolean z3 = !z2;
                            jp6Var.E = z3;
                            a8Var2.setChecked(z3);
                            ip6 ip6Var2 = jp6Var.S;
                            boolean z4 = jp6Var.E;
                            boolean z5 = jp6Var.F;
                            oma omaVar = ip6Var2.f0;
                            if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                xabVar2.n = z4;
                                xabVar2.o = z5;
                                xabVar2.d(true);
                            }
                            ala alaVar = ip6Var2.h0;
                            if (alaVar != null && (xabVar = alaVar.s) != null) {
                                xabVar.n = z4;
                                xabVar.o = z5;
                                xabVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jp6Var.F;
                            if (z6 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i5 = -jp6Var.G;
                                jp6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jp6Var.y;
                            boolean z7 = !z6;
                            jp6Var.F = z7;
                            a8Var4.setChecked(z7);
                            ip6 ip6Var3 = jp6Var.S;
                            boolean z8 = jp6Var.E;
                            boolean z9 = jp6Var.F;
                            oma omaVar2 = ip6Var3.f0;
                            if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                xabVar4.n = z8;
                                xabVar4.o = z9;
                                xabVar4.d(true);
                            }
                            ala alaVar2 = ip6Var3.h0;
                            if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                xabVar3.n = z8;
                                xabVar3.o = z9;
                                xabVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            if (jp6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jp6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z, (byte) 28);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = p31.b0(jp6Var2).L(2131623990, ue6.G(i3, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j();
                                } else {
                                    j = p31.b0(jp6Var2).J(2131623980, ue6.G(i3, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j();
                                }
                                j.w = new c96(jp6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e3 = this.s.e(10, 2131232085, ue6.M0(2131752615, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            sqa sqaVar = this.s;
            a8 d = sqaVar.d(6, 0, null, ue6.M0(2131748396, null), true, true, sqaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final jp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    boolean z;
                    int i3;
                    h31 j;
                    byte b = r2;
                    jx0 jx0Var = jx0.APP_ERROR;
                    jp6 jp6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jp6Var.E;
                            if (z2 && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jp6Var.x;
                            boolean z3 = !z2;
                            jp6Var.E = z3;
                            a8Var2.setChecked(z3);
                            ip6 ip6Var2 = jp6Var.S;
                            boolean z4 = jp6Var.E;
                            boolean z5 = jp6Var.F;
                            oma omaVar = ip6Var2.f0;
                            if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                xabVar2.n = z4;
                                xabVar2.o = z5;
                                xabVar2.d(true);
                            }
                            ala alaVar = ip6Var2.h0;
                            if (alaVar != null && (xabVar = alaVar.s) != null) {
                                xabVar.n = z4;
                                xabVar.o = z5;
                                xabVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jp6Var.F;
                            if (z6 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i5 = -jp6Var.G;
                                jp6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jp6Var.y;
                            boolean z7 = !z6;
                            jp6Var.F = z7;
                            a8Var4.setChecked(z7);
                            ip6 ip6Var3 = jp6Var.S;
                            boolean z8 = jp6Var.E;
                            boolean z9 = jp6Var.F;
                            oma omaVar2 = ip6Var3.f0;
                            if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                xabVar4.n = z8;
                                xabVar4.o = z9;
                                xabVar4.d(true);
                            }
                            ala alaVar2 = ip6Var3.h0;
                            if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                xabVar3.n = z8;
                                xabVar3.o = z9;
                                xabVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            if (jp6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jp6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z, (byte) 28);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = p31.b0(jp6Var2).L(2131623990, ue6.G(i3, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j();
                                } else {
                                    j = p31.b0(jp6Var2).J(2131623980, ue6.G(i3, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j();
                                }
                                j.w = new c96(jp6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            sqa sqaVar2 = this.s;
            a8 d2 = sqaVar2.d(7, 0, null, ue6.M0(2131748395, null), true, true, sqaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final jp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    boolean z;
                    int i3;
                    h31 j;
                    byte b = r2;
                    jx0 jx0Var = jx0.APP_ERROR;
                    jp6 jp6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jp6Var.E;
                            if (z2 && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jp6Var.x;
                            boolean z3 = !z2;
                            jp6Var.E = z3;
                            a8Var2.setChecked(z3);
                            ip6 ip6Var2 = jp6Var.S;
                            boolean z4 = jp6Var.E;
                            boolean z5 = jp6Var.F;
                            oma omaVar = ip6Var2.f0;
                            if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                xabVar2.n = z4;
                                xabVar2.o = z5;
                                xabVar2.d(true);
                            }
                            ala alaVar = ip6Var2.h0;
                            if (alaVar != null && (xabVar = alaVar.s) != null) {
                                xabVar.n = z4;
                                xabVar.o = z5;
                                xabVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jp6Var.F;
                            if (z6 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i5 = -jp6Var.G;
                                jp6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jp6Var.y;
                            boolean z7 = !z6;
                            jp6Var.F = z7;
                            a8Var4.setChecked(z7);
                            ip6 ip6Var3 = jp6Var.S;
                            boolean z8 = jp6Var.E;
                            boolean z9 = jp6Var.F;
                            oma omaVar2 = ip6Var3.f0;
                            if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                xabVar4.n = z8;
                                xabVar4.o = z9;
                                xabVar4.d(true);
                            }
                            ala alaVar2 = ip6Var3.h0;
                            if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                xabVar3.n = z8;
                                xabVar3.o = z9;
                                xabVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            if (jp6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jp6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z, (byte) 28);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = p31.b0(jp6Var2).L(2131623990, ue6.G(i3, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j();
                                } else {
                                    j = p31.b0(jp6Var2).J(2131623980, ue6.G(i3, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j();
                                }
                                j.w = new c96(jp6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        j25[] j25VarArr = this.L;
        if (i3 == 1) {
            nm6 nm6Var = new nm6(context, getResourceProvider());
            this.K = nm6Var;
            nm6Var.setClipChildren(false);
            this.K.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
            j25VarArr[0] = j25.c(context, getResourceProvider(), i25.S, 2131746365);
            j25VarArr[1] = j25.c(context, getResourceProvider(), i25.T, 2131746341);
            for (int i4 = 0; i4 < j25VarArr.length; i4++) {
                j25VarArr[i4].setOnClickListener(new w0(this, i4, (byte) 11));
                this.K.addView(j25VarArr[i4]);
                this.K.j(j25VarArr[i4], true, false);
            }
            pg0Var = baseSimpleGlass;
            ul0 c = pg0Var.c.c(this.K, izd.g(getResourceProvider()), false);
            zo8.r(c, gl.M(28.0f), 7.666f);
            this.K.setBackground(c);
            f56Var.addView(this.K, vxe.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(gl.M(16.0f), gl.M(8.0f), gl.M(16.0f), gl.M(8.0f));
            o51 o51Var = new o51(getResourceProvider(), context, true);
            this.O = o51Var;
            o51Var.i(ue6.M0(2131745624, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            this.O.setOnClickListener(new View.OnClickListener(this) {
                public final jp6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    boolean z;
                    int i32;
                    h31 j;
                    byte b = r2;
                    jx0 jx0Var = jx0.APP_ERROR;
                    jp6 jp6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jp6Var.E;
                            if (z2 && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i42 = -jp6Var.G;
                                jp6Var.G = i42;
                                gl.B3(i42, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = jp6Var.x;
                            boolean z3 = !z2;
                            jp6Var.E = z3;
                            a8Var2.setChecked(z3);
                            ip6 ip6Var2 = jp6Var.S;
                            boolean z4 = jp6Var.E;
                            boolean z5 = jp6Var.F;
                            oma omaVar = ip6Var2.f0;
                            if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                xabVar2.n = z4;
                                xabVar2.o = z5;
                                xabVar2.d(true);
                            }
                            ala alaVar = ip6Var2.h0;
                            if (alaVar != null && (xabVar = alaVar.s) != null) {
                                xabVar.n = z4;
                                xabVar.o = z5;
                                xabVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jp6Var.F;
                            if (z6 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i5 = -jp6Var.G;
                                jp6Var.G = i5;
                                gl.B3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = jp6Var.y;
                            boolean z7 = !z6;
                            jp6Var.F = z7;
                            a8Var4.setChecked(z7);
                            ip6 ip6Var3 = jp6Var.S;
                            boolean z8 = jp6Var.E;
                            boolean z9 = jp6Var.F;
                            oma omaVar2 = ip6Var3.f0;
                            if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                xabVar4.n = z8;
                                xabVar4.o = z9;
                                xabVar4.d(true);
                            }
                            ala alaVar2 = ip6Var3.h0;
                            if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                xabVar3.n = z8;
                                xabVar3.o = z9;
                                xabVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            if (jp6Var2.S.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < jp6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z, (byte) 28);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = p31.b0(jp6Var2).L(2131623990, ue6.G(i32, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j();
                                } else {
                                    j = p31.b0(jp6Var2).J(2131623980, ue6.G(i32, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j();
                                }
                                j.w = new c96(jp6Var2, zArr2, (byte) 28);
                                return;
                            }
                            return;
                    }
                }
            });
            this.N.addView(this.O, vxe.c(56.0f, -1));
            this.N.setVisibility(4);
            f56Var.addView(this.N, vxe.e(-1, 72, 80));
            this.P = new qm0(0, new gp6(this, (byte) 0), q53.h, 320L, false);
            setBulletinDelegate(new fy(this, (byte) 12));
        } else {
            pg0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.e(view);
        View view2 = this.Q;
        view2.setBackground(pg0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(pg0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        nm6 nm6Var2 = this.K;
        if (nm6Var2 != null) {
            childCount = f56Var.indexOfChild(nm6Var2);
        } else {
            childCount = f56Var.getChildCount();
        }
        f56Var.addView(view4, childCount, vxe.e(-1, 0, 80));
        pg0Var.k(f56Var, this.simpleActionBar, getResourceProvider());
        pg0Var.o = new og0(this, f56Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(ue6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            if (this.T != 9) {
                i2 = 0;
            }
            nm6 nm6Var3 = this.K;
            if (nm6Var3 != null && this.M != i2) {
                this.M = i2;
                nm6Var3.r(j25VarArr[i2], false);
            }
        }
        return f56Var;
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
        if (i == or7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            ip6 ip6Var = this.S;
            if (ip6Var != null) {
                ip6Var.setUserInfo(userFull);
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
        ip6 ip6Var = this.S;
        if (ip6Var != null && this.simpleActionBar != null) {
            int closestTab = ip6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = ue6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        e0(ue6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.S.getPhotosVideosTypeFilter() == 1) {
                                    e0(ue6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                                    e0(ue6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    e0(ue6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                e0(ue6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                e0(ue6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                e0(ue6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                e0(ue6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                e0(ue6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                e0(ue6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                hf7 L0 = fg7.s1(this.currentAccount).L0(this.e);
                                if (L0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = L0.b.size() + L0.c;
                                }
                                e0(ue6.G(size2, "Channels", new Object[0]));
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
                        e0(ue6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    if (W > 0) {
                        str2 = ue6.G(W, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    e0(str2);
                } else {
                    if (W > 0) {
                        str = ue6.G(W, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    e0(str);
                }
                g0(true);
                sqa sqaVar = this.s;
                if (sqaVar != null) {
                    if (W > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sqaVar.Y(z2, true);
                }
                o51 o51Var = this.O;
                if (o51Var != null) {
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
                        o51Var.i(ue6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        o51Var.i(ue6.M0(2131745624, null), z, true);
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
            int i2 = 2131746348;
            if (i == 2) {
                str = ue6.M0(2131746348, null);
            } else if (i == 1) {
                ip6 ip6Var = this.S;
                if (ip6Var != null && ip6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746369;
                }
                str = ue6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = ue6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = ue6.M0(2131748046, null);
                } else if (bh3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    if (a1 != null) {
                        user = getMessagesController().X1(Long.valueOf(a1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = pw2.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (bh3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        if (X1.self) {
                            str = ue6.M0(2131745616, null);
                        } else {
                            str = pw2.m(0, X1.first_name, X1.last_name);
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
                    str = ue6.M0(2131745130, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        lqa lqaVar = this.simpleActionBar;
        if (z) {
            lqaVar.getClass();
            q53 q53Var = q53.h;
            if (!lqaVar.O()) {
                lqaVar.setTitle(str2);
                return;
            } else {
                lqaVar.c.e(str2, z3, 320L, q53Var);
                return;
            }
        }
        lqaVar.setTitle(str2);
    }

    @Override
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        if (getLastStoryViewer() != null && getLastStoryViewer().x()) {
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
        ip6 ip6Var = this.S;
        if (ip6Var.getSelectedTab() != ip6Var.L0.getFirstTabId()) {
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
            ip6 ip6Var = this.S;
            if (ip6Var.F1) {
                if (z) {
                    ip6Var.E(false);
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
        getNotificationCenter().b(this, or7.E0);
        getNotificationCenter().b(this, or7.i5);
        getNotificationCenter().b(this, or7.a3);
        if (bh3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (rgc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        xna xnaVar = this.b;
        if (xnaVar == null) {
            xnaVar = new xna(this);
            this.b = xnaVar;
        }
        xnaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.E0);
        getNotificationCenter().n(this, or7.i5);
        getNotificationCenter().n(this, or7.a3);
        kd7 kd7Var = this.R;
        if (kd7Var != null) {
            this.R = null;
            gl.d3(kd7Var);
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
