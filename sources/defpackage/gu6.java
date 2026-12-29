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
public final class gu6 extends e implements hsa, wp4, ax7 {
    public boolean H;
    public boolean I;
    public int J;
    public a8 K;
    public a8 L;
    public a8 M;
    public ar6 N;
    public final h75[] O;
    public int P;
    public FrameLayout Q;
    public w61 R;
    public fo0 S;
    public View T;
    public lh7 U;
    public fu6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public gsa b;
    public dxb c;
    public l2d d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public nva s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public gu6(Bundle bundle, gsa gsaVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new h75[2];
        this.P = -1;
        this.b = gsaVar;
    }

    public static int i0(gu6 gu6Var) {
        return gu6Var.classGuid;
    }

    @Override
    public final List J() {
        String str;
        Activity parentActivity = getParentActivity();
        ks3 ks3Var = ana.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new vp4(str.concat(" shape detector learning debug"), new cu6(this, (byte) 1)));
    }

    @Override
    public final void Y() {
        gsa gsaVar;
        fu6 fu6Var = this.V;
        if (fu6Var != null && (gsaVar = this.b) != null) {
            fu6Var.setNewMediaCounts(gsaVar.c);
        }
        n0();
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.V.B0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        di0 di0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 8));
        tx5 tx5Var = new tx5((byte) 7, context, this);
        this.fragmentView = tx5Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        di0 baseSimpleGlass = getBaseSimpleGlass();
        fu6 fu6Var = new fu6(this, context, this.e, this.b, this.c, this.d, this.W, this, new eu6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = fu6Var;
        fu6Var.setOnTopPanelShiftChanged(new cu6(this, (byte) 0));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        tx5Var.addView(this.V, euh.c(-1.0f, -1));
        if (l0()) {
            nva a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(fj6.M0(2131754834, null));
            this.s.Z(false, false);
            a8 e = this.s.e(8, 2131232453, fj6.M0(2131748256, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final gu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    pfb pfbVar;
                    pfb pfbVar2;
                    pfb pfbVar3;
                    pfb pfbVar4;
                    boolean z;
                    int i3;
                    o41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    gu6 gu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = gu6Var.V.V1(null, null);
                            if (V1 != null) {
                                gu6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = gu6Var.V.W1(null, null);
                            if (W1 != null) {
                                gu6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = gu6Var.H;
                            if (z2 && !gu6Var.I) {
                                oy0Var.a();
                                a8 a8Var = gu6Var.x;
                                int i4 = -gu6Var.J;
                                gu6Var.J = i4;
                                nm.F3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = gu6Var.x;
                            boolean z3 = !z2;
                            gu6Var.H = z3;
                            a8Var2.setChecked(z3);
                            fu6 fu6Var2 = gu6Var.V;
                            boolean z4 = gu6Var.H;
                            boolean z5 = gu6Var.I;
                            ara araVar = fu6Var2.S;
                            if (araVar != null && (pfbVar2 = araVar.s) != null) {
                                pfbVar2.n = z4;
                                pfbVar2.o = z5;
                                pfbVar2.d(true);
                            }
                            ara araVar2 = fu6Var2.T;
                            if (araVar2 != null && (pfbVar = araVar2.s) != null) {
                                pfbVar.n = z4;
                                pfbVar.o = z5;
                                pfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = gu6Var.I;
                            if (z6 && !gu6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = gu6Var.y;
                                int i5 = -gu6Var.J;
                                gu6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = gu6Var.y;
                            boolean z7 = !z6;
                            gu6Var.I = z7;
                            a8Var4.setChecked(z7);
                            fu6 fu6Var3 = gu6Var.V;
                            boolean z8 = gu6Var.H;
                            boolean z9 = gu6Var.I;
                            ara araVar3 = fu6Var3.S;
                            if (araVar3 != null && (pfbVar4 = araVar3.s) != null) {
                                pfbVar4.n = z8;
                                pfbVar4.o = z9;
                                pfbVar4.d(true);
                            }
                            ara araVar4 = fu6Var3.T;
                            if (araVar4 != null && (pfbVar3 = araVar4.s) != null) {
                                pfbVar3.n = z8;
                                pfbVar3.o = z9;
                                pfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            gu6 gu6Var2 = this.b;
                            lh7 lh7Var = gu6Var2.U;
                            if (lh7Var != null) {
                                lh7Var.run();
                                gu6Var2.U = null;
                            }
                            o41.e();
                            if (gu6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (gu6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < gu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((dc7) gu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            gu6Var2.V.E(false);
                            if (z) {
                                gu6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                gu6Var2.getMessagesController().S1().q0(gu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                gu6Var2.U = new lh7(gu6Var2, arrayList, z, (byte) 29);
                                me5 me5Var = new me5(gu6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = v41.b0(gu6Var2).L(2131623990, fj6.G(i3, "StorySavedTitle", new Object[0]), fj6.M0(2131743900, null), fj6.M0(2131743302, null), me5Var).j();
                                } else {
                                    j = v41.b0(gu6Var2).J(2131623980, fj6.G(i3, "StoryArchived", new Object[0]), fj6.M0(2131743302, null), 5000, false, me5Var).j();
                                }
                                j.w = new dn6(gu6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e2 = this.s.e(9, 2131232454, fj6.M0(2131748255, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final gu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    pfb pfbVar;
                    pfb pfbVar2;
                    pfb pfbVar3;
                    pfb pfbVar4;
                    boolean z;
                    int i3;
                    o41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    gu6 gu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = gu6Var.V.V1(null, null);
                            if (V1 != null) {
                                gu6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = gu6Var.V.W1(null, null);
                            if (W1 != null) {
                                gu6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = gu6Var.H;
                            if (z2 && !gu6Var.I) {
                                oy0Var.a();
                                a8 a8Var = gu6Var.x;
                                int i4 = -gu6Var.J;
                                gu6Var.J = i4;
                                nm.F3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = gu6Var.x;
                            boolean z3 = !z2;
                            gu6Var.H = z3;
                            a8Var2.setChecked(z3);
                            fu6 fu6Var2 = gu6Var.V;
                            boolean z4 = gu6Var.H;
                            boolean z5 = gu6Var.I;
                            ara araVar = fu6Var2.S;
                            if (araVar != null && (pfbVar2 = araVar.s) != null) {
                                pfbVar2.n = z4;
                                pfbVar2.o = z5;
                                pfbVar2.d(true);
                            }
                            ara araVar2 = fu6Var2.T;
                            if (araVar2 != null && (pfbVar = araVar2.s) != null) {
                                pfbVar.n = z4;
                                pfbVar.o = z5;
                                pfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = gu6Var.I;
                            if (z6 && !gu6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = gu6Var.y;
                                int i5 = -gu6Var.J;
                                gu6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = gu6Var.y;
                            boolean z7 = !z6;
                            gu6Var.I = z7;
                            a8Var4.setChecked(z7);
                            fu6 fu6Var3 = gu6Var.V;
                            boolean z8 = gu6Var.H;
                            boolean z9 = gu6Var.I;
                            ara araVar3 = fu6Var3.S;
                            if (araVar3 != null && (pfbVar4 = araVar3.s) != null) {
                                pfbVar4.n = z8;
                                pfbVar4.o = z9;
                                pfbVar4.d(true);
                            }
                            ara araVar4 = fu6Var3.T;
                            if (araVar4 != null && (pfbVar3 = araVar4.s) != null) {
                                pfbVar3.n = z8;
                                pfbVar3.o = z9;
                                pfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            gu6 gu6Var2 = this.b;
                            lh7 lh7Var = gu6Var2.U;
                            if (lh7Var != null) {
                                lh7Var.run();
                                gu6Var2.U = null;
                            }
                            o41.e();
                            if (gu6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (gu6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < gu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((dc7) gu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            gu6Var2.V.E(false);
                            if (z) {
                                gu6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                gu6Var2.getMessagesController().S1().q0(gu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                gu6Var2.U = new lh7(gu6Var2, arrayList, z, (byte) 29);
                                me5 me5Var = new me5(gu6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = v41.b0(gu6Var2).L(2131623990, fj6.G(i3, "StorySavedTitle", new Object[0]), fj6.M0(2131743900, null), fj6.M0(2131743302, null), me5Var).j();
                                } else {
                                    j = v41.b0(gu6Var2).J(2131623980, fj6.G(i3, "StoryArchived", new Object[0]), fj6.M0(2131743302, null), 5000, false, me5Var).j();
                                }
                                j.w = new dn6(gu6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
            a8 e3 = this.s.e(10, 2131232092, fj6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            nva nvaVar = this.s;
            a8 d = nvaVar.d(6, 0, null, fj6.M0(2131748259, null), true, true, nvaVar.q0);
            this.x = d;
            d.setChecked(this.H);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final gu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    pfb pfbVar;
                    pfb pfbVar2;
                    pfb pfbVar3;
                    pfb pfbVar4;
                    boolean z;
                    int i3;
                    o41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    gu6 gu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = gu6Var.V.V1(null, null);
                            if (V1 != null) {
                                gu6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = gu6Var.V.W1(null, null);
                            if (W1 != null) {
                                gu6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = gu6Var.H;
                            if (z2 && !gu6Var.I) {
                                oy0Var.a();
                                a8 a8Var = gu6Var.x;
                                int i4 = -gu6Var.J;
                                gu6Var.J = i4;
                                nm.F3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = gu6Var.x;
                            boolean z3 = !z2;
                            gu6Var.H = z3;
                            a8Var2.setChecked(z3);
                            fu6 fu6Var2 = gu6Var.V;
                            boolean z4 = gu6Var.H;
                            boolean z5 = gu6Var.I;
                            ara araVar = fu6Var2.S;
                            if (araVar != null && (pfbVar2 = araVar.s) != null) {
                                pfbVar2.n = z4;
                                pfbVar2.o = z5;
                                pfbVar2.d(true);
                            }
                            ara araVar2 = fu6Var2.T;
                            if (araVar2 != null && (pfbVar = araVar2.s) != null) {
                                pfbVar.n = z4;
                                pfbVar.o = z5;
                                pfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = gu6Var.I;
                            if (z6 && !gu6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = gu6Var.y;
                                int i5 = -gu6Var.J;
                                gu6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = gu6Var.y;
                            boolean z7 = !z6;
                            gu6Var.I = z7;
                            a8Var4.setChecked(z7);
                            fu6 fu6Var3 = gu6Var.V;
                            boolean z8 = gu6Var.H;
                            boolean z9 = gu6Var.I;
                            ara araVar3 = fu6Var3.S;
                            if (araVar3 != null && (pfbVar4 = araVar3.s) != null) {
                                pfbVar4.n = z8;
                                pfbVar4.o = z9;
                                pfbVar4.d(true);
                            }
                            ara araVar4 = fu6Var3.T;
                            if (araVar4 != null && (pfbVar3 = araVar4.s) != null) {
                                pfbVar3.n = z8;
                                pfbVar3.o = z9;
                                pfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            gu6 gu6Var2 = this.b;
                            lh7 lh7Var = gu6Var2.U;
                            if (lh7Var != null) {
                                lh7Var.run();
                                gu6Var2.U = null;
                            }
                            o41.e();
                            if (gu6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (gu6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < gu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((dc7) gu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            gu6Var2.V.E(false);
                            if (z) {
                                gu6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                gu6Var2.getMessagesController().S1().q0(gu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                gu6Var2.U = new lh7(gu6Var2, arrayList, z, (byte) 29);
                                me5 me5Var = new me5(gu6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = v41.b0(gu6Var2).L(2131623990, fj6.G(i3, "StorySavedTitle", new Object[0]), fj6.M0(2131743900, null), fj6.M0(2131743302, null), me5Var).j();
                                } else {
                                    j = v41.b0(gu6Var2).J(2131623980, fj6.G(i3, "StoryArchived", new Object[0]), fj6.M0(2131743302, null), 5000, false, me5Var).j();
                                }
                                j.w = new dn6(gu6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
            nva nvaVar2 = this.s;
            a8 d2 = nvaVar2.d(7, 0, null, fj6.M0(2131748258, null), true, true, nvaVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final gu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    pfb pfbVar;
                    pfb pfbVar2;
                    pfb pfbVar3;
                    pfb pfbVar4;
                    boolean z;
                    int i3;
                    o41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    gu6 gu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = gu6Var.V.V1(null, null);
                            if (V1 != null) {
                                gu6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = gu6Var.V.W1(null, null);
                            if (W1 != null) {
                                gu6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = gu6Var.H;
                            if (z2 && !gu6Var.I) {
                                oy0Var.a();
                                a8 a8Var = gu6Var.x;
                                int i4 = -gu6Var.J;
                                gu6Var.J = i4;
                                nm.F3(i4, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = gu6Var.x;
                            boolean z3 = !z2;
                            gu6Var.H = z3;
                            a8Var2.setChecked(z3);
                            fu6 fu6Var2 = gu6Var.V;
                            boolean z4 = gu6Var.H;
                            boolean z5 = gu6Var.I;
                            ara araVar = fu6Var2.S;
                            if (araVar != null && (pfbVar2 = araVar.s) != null) {
                                pfbVar2.n = z4;
                                pfbVar2.o = z5;
                                pfbVar2.d(true);
                            }
                            ara araVar2 = fu6Var2.T;
                            if (araVar2 != null && (pfbVar = araVar2.s) != null) {
                                pfbVar.n = z4;
                                pfbVar.o = z5;
                                pfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = gu6Var.I;
                            if (z6 && !gu6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = gu6Var.y;
                                int i5 = -gu6Var.J;
                                gu6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = gu6Var.y;
                            boolean z7 = !z6;
                            gu6Var.I = z7;
                            a8Var4.setChecked(z7);
                            fu6 fu6Var3 = gu6Var.V;
                            boolean z8 = gu6Var.H;
                            boolean z9 = gu6Var.I;
                            ara araVar3 = fu6Var3.S;
                            if (araVar3 != null && (pfbVar4 = araVar3.s) != null) {
                                pfbVar4.n = z8;
                                pfbVar4.o = z9;
                                pfbVar4.d(true);
                            }
                            ara araVar4 = fu6Var3.T;
                            if (araVar4 != null && (pfbVar3 = araVar4.s) != null) {
                                pfbVar3.n = z8;
                                pfbVar3.o = z9;
                                pfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            gu6 gu6Var2 = this.b;
                            lh7 lh7Var = gu6Var2.U;
                            if (lh7Var != null) {
                                lh7Var.run();
                                gu6Var2.U = null;
                            }
                            o41.e();
                            if (gu6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (gu6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < gu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((dc7) gu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            gu6Var2.V.E(false);
                            if (z) {
                                gu6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                gu6Var2.getMessagesController().S1().q0(gu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                gu6Var2.U = new lh7(gu6Var2, arrayList, z, (byte) 29);
                                me5 me5Var = new me5(gu6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = v41.b0(gu6Var2).L(2131623990, fj6.G(i3, "StorySavedTitle", new Object[0]), fj6.M0(2131743900, null), fj6.M0(2131743302, null), me5Var).j();
                                } else {
                                    j = v41.b0(gu6Var2).J(2131623980, fj6.G(i3, "StoryArchived", new Object[0]), fj6.M0(2131743302, null), 5000, false, me5Var).j();
                                }
                                j.w = new dn6(gu6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        h75[] h75VarArr = this.O;
        if (i3 == 1) {
            ar6 ar6Var = new ar6(context, getResourceProvider());
            this.N = ar6Var;
            ar6Var.setClipChildren(false);
            this.N.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
            h75VarArr[0] = h75.c(context, getResourceProvider(), g75.V, 2131746182);
            h75VarArr[1] = h75.c(context, getResourceProvider(), g75.W, 2131746158);
            for (int i4 = 0; i4 < h75VarArr.length; i4++) {
                h75VarArr[i4].setOnClickListener(new v0(this, i4, (byte) 12));
                this.N.addView(h75VarArr[i4]);
                this.N.j(h75VarArr[i4], true, false);
            }
            di0Var = baseSimpleGlass;
            in0 c = di0Var.c.c(this.N, awg.g(getResourceProvider()), false);
            nu8.s(c, nm.M(28.0f), 7.666f);
            this.N.setBackground(c);
            tx5Var.addView(this.N, euh.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(nm.M(16.0f), nm.M(8.0f), nm.M(16.0f), nm.M(8.0f));
            w61 w61Var = new w61(getResourceProvider(), context, true);
            this.R = w61Var;
            w61Var.i(fj6.M0(2131745438, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            this.R.setOnClickListener(new View.OnClickListener(this) {
                public final gu6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    pfb pfbVar;
                    pfb pfbVar2;
                    pfb pfbVar3;
                    pfb pfbVar4;
                    boolean z;
                    int i32;
                    o41 j;
                    byte b = r2;
                    oy0 oy0Var = oy0.APP_ERROR;
                    gu6 gu6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = gu6Var.V.V1(null, null);
                            if (V1 != null) {
                                gu6Var.p0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = gu6Var.V.W1(null, null);
                            if (W1 != null) {
                                gu6Var.p0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = gu6Var.H;
                            if (z2 && !gu6Var.I) {
                                oy0Var.a();
                                a8 a8Var = gu6Var.x;
                                int i42 = -gu6Var.J;
                                gu6Var.J = i42;
                                nm.F3(i42, a8Var, null);
                                return;
                            }
                            a8 a8Var2 = gu6Var.x;
                            boolean z3 = !z2;
                            gu6Var.H = z3;
                            a8Var2.setChecked(z3);
                            fu6 fu6Var2 = gu6Var.V;
                            boolean z4 = gu6Var.H;
                            boolean z5 = gu6Var.I;
                            ara araVar = fu6Var2.S;
                            if (araVar != null && (pfbVar2 = araVar.s) != null) {
                                pfbVar2.n = z4;
                                pfbVar2.o = z5;
                                pfbVar2.d(true);
                            }
                            ara araVar2 = fu6Var2.T;
                            if (araVar2 != null && (pfbVar = araVar2.s) != null) {
                                pfbVar.n = z4;
                                pfbVar.o = z5;
                                pfbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = gu6Var.I;
                            if (z6 && !gu6Var.H) {
                                oy0Var.a();
                                a8 a8Var3 = gu6Var.y;
                                int i5 = -gu6Var.J;
                                gu6Var.J = i5;
                                nm.F3(i5, a8Var3, null);
                                return;
                            }
                            a8 a8Var4 = gu6Var.y;
                            boolean z7 = !z6;
                            gu6Var.I = z7;
                            a8Var4.setChecked(z7);
                            fu6 fu6Var3 = gu6Var.V;
                            boolean z8 = gu6Var.H;
                            boolean z9 = gu6Var.I;
                            ara araVar3 = fu6Var3.S;
                            if (araVar3 != null && (pfbVar4 = araVar3.s) != null) {
                                pfbVar4.n = z8;
                                pfbVar4.o = z9;
                                pfbVar4.d(true);
                            }
                            ara araVar4 = fu6Var3.T;
                            if (araVar4 != null && (pfbVar3 = araVar4.s) != null) {
                                pfbVar3.n = z8;
                                pfbVar3.o = z9;
                                pfbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            gu6 gu6Var2 = this.b;
                            lh7 lh7Var = gu6Var2.U;
                            if (lh7Var != null) {
                                lh7Var.run();
                                gu6Var2.U = null;
                            }
                            o41.e();
                            if (gu6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (gu6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < gu6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((dc7) gu6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            gu6Var2.V.E(false);
                            if (z) {
                                gu6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                gu6Var2.getMessagesController().S1().q0(gu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                gu6Var2.U = new lh7(gu6Var2, arrayList, z, (byte) 29);
                                me5 me5Var = new me5(gu6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = v41.b0(gu6Var2).L(2131623990, fj6.G(i32, "StorySavedTitle", new Object[0]), fj6.M0(2131743900, null), fj6.M0(2131743302, null), me5Var).j();
                                } else {
                                    j = v41.b0(gu6Var2).J(2131623980, fj6.G(i32, "StoryArchived", new Object[0]), fj6.M0(2131743302, null), 5000, false, me5Var).j();
                                }
                                j.w = new dn6(gu6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
            this.Q.addView(this.R, euh.c(56.0f, -1));
            this.Q.setVisibility(4);
            tx5Var.addView(this.Q, euh.e(-1, 72, 80));
            this.S = new fo0(0, new b96(this, (byte) 7), i63.h, 320L, false);
            setBulletinDelegate(new tz(this, (byte) 14));
        } else {
            di0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(di0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(di0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        ar6 ar6Var2 = this.N;
        if (ar6Var2 != null) {
            childCount = tx5Var.indexOfChild(ar6Var2);
        } else {
            childCount = tx5Var.getChildCount();
        }
        tx5Var.addView(view4, childCount, euh.e(-1, 0, 80));
        di0Var.k(tx5Var, this.simpleActionBar, getResourceProvider());
        di0Var.p = new ci0(this, tx5Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        o0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(fj6.H(' ', "FoundStories", i));
        }
        j0();
        n0();
        if (this.a == 1) {
            if (this.W != 9) {
                i2 = 0;
            }
            ar6 ar6Var3 = this.N;
            if (ar6Var3 != null && this.P != i2) {
                this.P = i2;
                ar6Var3.r(h75VarArr[i2], false);
            }
        }
        return tx5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            l2d l2dVar = (l2d) objArr[1];
            this.d = l2dVar;
            fu6 fu6Var = this.V;
            if (fu6Var != null) {
                fu6Var.setUserInfo(l2dVar);
            }
        }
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
        arrayList.addAll(this.V.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.V.B0()) {
            return false;
        }
        fu6 fu6Var = this.V;
        if (fu6Var.getSelectedTab() != fu6Var.z0.getFirstTabId()) {
            return false;
        }
        return true;
    }

    public final void j0() {
        int i;
        if (this.V == null) {
            return;
        }
        int i2 = 0;
        if (this.N != null) {
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        fu6 fu6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = nsa.i2;
        fu6Var.p1(di0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - nm.M(6.666f), di0.g(this.mSystemInsets.b), di0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + nm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.T.getLayoutParams().height != topPanelShift) {
                this.T.getLayoutParams().height = topPanelShift;
                this.T.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i3 = this.mSystemInsets.d;
            layoutParams.height = i3 + i;
            View view2 = this.navigationBarFadeView;
            if (i3 < nm.M(40.0f) && i <= 0) {
                i2 = 8;
            }
            view2.setVisibility(i2);
            this.navigationBarFadeView.requestLayout();
        }
        k0();
    }

    public final void k0() {
        int i;
        int i2;
        if (this.N == null) {
            return;
        }
        float f = this.S.e;
        float M = nm.M(72.0f) + this.mSystemInsets.d;
        this.N.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.N.setAlpha(f2);
        ar6 ar6Var = this.N;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ar6Var.setVisibility(i2);
        this.Q.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.Q.setAlpha(f);
        FrameLayout frameLayout = this.Q;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
    }

    public final boolean l0() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final void m0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void n0() {
        String str;
        String str2;
        boolean z;
        int size;
        boolean z2;
        float f;
        float f2;
        int size2;
        int i;
        fu6 fu6Var = this.V;
        if (fu6Var != null && this.simpleActionBar != null) {
            int closestTab = fu6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = fj6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        m0(fj6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.V.getPhotosVideosTypeFilter() == 1) {
                                    m0(fj6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                                    m0(fj6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    m0(fj6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                m0(fj6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                m0(fj6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                m0(fj6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                m0(fj6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                m0(fj6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                m0(fj6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                nj7 N0 = mk7.w1(this.currentAccount).N0(this.e);
                                if (N0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = N0.b.size() + N0.c;
                                }
                                m0(fj6.G(size2, "Channels", new Object[0]));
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
                a8 a8Var = this.M;
                float f3 = 0.5f;
                if (a8Var != null) {
                    a8Var.setEnabled(this.V.t());
                    a8 a8Var2 = this.M;
                    if (a8Var2.isEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    a8Var2.setAlpha(f2);
                }
                a8 a8Var3 = this.L;
                if (a8Var3 != null) {
                    a8Var3.setEnabled(this.V.s());
                    a8 a8Var4 = this.L;
                    if (a8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    a8Var4.setAlpha(f);
                }
                int Y = this.V.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        m0(fj6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    if (Y > 0) {
                        str2 = fj6.G(Y, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    m0(str2);
                } else {
                    if (Y > 0) {
                        str = fj6.G(Y, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    m0(str);
                }
                o0(true);
                nva nvaVar = this.s;
                if (nvaVar != null) {
                    if (Y > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nvaVar.Z(z2, true);
                }
                w61 w61Var = this.R;
                if (w61Var != null) {
                    if (!z3 && this.Y == closestTab) {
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
                        w61Var.i(fj6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        w61Var.i(fj6.M0(2131745438, null), z, true);
                    }
                    this.Y = closestTab;
                }
                a8 a8Var5 = this.K;
                if (a8Var5 != null) {
                    if (Y <= 0) {
                        z4 = false;
                    }
                    a8Var5.setEnabled(z4);
                    a8 a8Var6 = this.K;
                    if (z4) {
                        f3 = 1.0f;
                    }
                    a8Var6.setAlpha(f3);
                }
            }
        }
    }

    public final void o0(boolean z) {
        long j;
        String str;
        k2d k2dVar;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746165;
            if (i == 2) {
                str = fj6.M0(2131746165, null);
            } else if (i == 1) {
                fu6 fu6Var = this.V;
                if (fu6Var != null && fu6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746186;
                }
                str = fj6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = fj6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = fj6.M0(2131747904, null);
                } else if (gj3.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    if (c1 != null) {
                        k2dVar = getMessagesController().b2(Long.valueOf(c1.user_id));
                    } else {
                        k2dVar = null;
                    }
                    if (k2dVar != null) {
                        str = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                    }
                    str = null;
                } else if (gj3.D(j)) {
                    k2d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.self) {
                            str = fj6.M0(2131745430, null);
                        } else {
                            str = jx2.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    str = null;
                } else {
                    bxb O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = fj6.M0(2131744938, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        gva gvaVar = this.simpleActionBar;
        if (z) {
            gvaVar.getClass();
            i63 i63Var = i63.h;
            if (!gvaVar.O()) {
                gvaVar.setTitle(str2);
                return;
            } else {
                gvaVar.c.f(str2, z3, 320L, i63Var);
                return;
            }
        }
        gvaVar.setTitle(str2);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            fu6 fu6Var = this.V;
            if (fu6Var.r1) {
                if (z) {
                    fu6Var.E(false);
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
        this.W = getArguments().getInt("start_from", i);
        getNotificationCenter().b(this, ex7.G0);
        getNotificationCenter().b(this, ex7.o5);
        getNotificationCenter().b(this, ex7.c3);
        if (gj3.D(this.e) && this.f == 0) {
            k2d b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (faf.D(b2)) {
                getMessagesController().r3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        gsa gsaVar = this.b;
        if (gsaVar == null) {
            gsaVar = new gsa(this);
            this.b = gsaVar;
        }
        gsaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.G0);
        getNotificationCenter().n(this, ex7.o5);
        getNotificationCenter().n(this, ex7.c3);
        lh7 lh7Var = this.U;
        if (lh7Var != null) {
            this.U = null;
            nm.h3(lh7Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        j0();
    }

    public final void p0(boolean z, boolean z2) {
        float f;
        this.M.setEnabled(z);
        ViewPropertyAnimator animate = this.M.animate();
        float f2 = 0.5f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).start();
        this.L.setEnabled(z2);
        ViewPropertyAnimator animate2 = this.L.animate();
        if (z2) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).start();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
