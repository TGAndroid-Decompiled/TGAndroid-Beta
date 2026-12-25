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
public final class qz6 extends e implements t0b, yt4, r28 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public rw6 N;
    public final mb5[] O;
    public int P;
    public FrameLayout Q;
    public d81 R;
    public ep0 S;
    public View T;
    public jn7 U;
    public pz6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public s0b b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public c4b s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public qz6(Bundle bundle, s0b s0bVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new mb5[2];
        this.P = -1;
        this.b = s0bVar;
    }

    public static x26 g0(qz6 qz6Var) {
        return qz6Var.mSystemInsets;
    }

    public static int h0(qz6 qz6Var) {
        return qz6Var.classGuid;
    }

    @Override
    public final List I() {
        String str;
        Activity parentActivity = getParentActivity();
        ov3 ov3Var = wua.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new xt4(str.concat(" shape detector learning debug"), new mz6(this, (byte) 1)));
    }

    @Override
    public final void W() {
        s0b s0bVar;
        pz6 pz6Var = this.V;
        if (pz6Var != null && (s0bVar = this.b) != null) {
            pz6Var.setNewMediaCounts(s0bVar.c);
        }
        m0();
    }

    @Override
    public final boolean canBeginSlide() {
        if (!this.V.A0()) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final View createView(Context context) {
        zi0 zi0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 8));
        ff6 ff6Var = new ff6((byte) 4, context, this);
        this.fragmentView = ff6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        pz6 pz6Var = new pz6(this, context, this.e, this.b, this.c, this.d, this.W, this, new oz6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = pz6Var;
        pz6Var.setOnTopPanelShiftChanged(new mz6(this, (byte) 0));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        ff6Var.addView(this.V, eff.c(-1.0f, -1));
        if (k0()) {
            c4b a = this.simpleActionBar.F().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(uo6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, 2131232453, uo6.M0(2131748289, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final qz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    boolean z;
                    int i3;
                    u51 j;
                    byte b = r2;
                    sz0 sz0Var = sz0.APP_ERROR;
                    qz6 qz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = qz6Var.H;
                            if (z2 && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = qz6Var.x;
                            boolean z3 = !z2;
                            qz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            pz6 pz6Var2 = qz6Var.V;
                            boolean z4 = qz6Var.H;
                            boolean z5 = qz6Var.I;
                            kza kzaVar = pz6Var2.S;
                            if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                nobVar2.n = z4;
                                nobVar2.o = z5;
                                nobVar2.d(true);
                            }
                            mza mzaVar = pz6Var2.T;
                            if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                nobVar.n = z4;
                                nobVar.o = z5;
                                nobVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = qz6Var.I;
                            if (z6 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i5 = -qz6Var.J;
                                qz6Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = qz6Var.y;
                            boolean z7 = !z6;
                            qz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            pz6 pz6Var3 = qz6Var.V;
                            boolean z8 = qz6Var.H;
                            boolean z9 = qz6Var.I;
                            kza kzaVar2 = pz6Var3.S;
                            if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                nobVar4.n = z8;
                                nobVar4.o = z9;
                                nobVar4.d(true);
                            }
                            mza mzaVar2 = pz6Var3.T;
                            if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                nobVar3.n = z8;
                                nobVar3.o = z9;
                                nobVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            if (qz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < qz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7(qz6Var2, arrayList, z, (byte) 29);
                                ti5 ti5Var = new ti5(qz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = b61.b0(qz6Var2).L(2131623990, uo6.G(i3, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j();
                                } else {
                                    j = b61.b0(qz6Var2).J(2131623980, uo6.G(i3, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j();
                                }
                                j.w = new ht6(qz6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232454, uo6.M0(2131748288, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final qz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    boolean z;
                    int i3;
                    u51 j;
                    byte b = r2;
                    sz0 sz0Var = sz0.APP_ERROR;
                    qz6 qz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = qz6Var.H;
                            if (z2 && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = qz6Var.x;
                            boolean z3 = !z2;
                            qz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            pz6 pz6Var2 = qz6Var.V;
                            boolean z4 = qz6Var.H;
                            boolean z5 = qz6Var.I;
                            kza kzaVar = pz6Var2.S;
                            if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                nobVar2.n = z4;
                                nobVar2.o = z5;
                                nobVar2.d(true);
                            }
                            mza mzaVar = pz6Var2.T;
                            if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                nobVar.n = z4;
                                nobVar.o = z5;
                                nobVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = qz6Var.I;
                            if (z6 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i5 = -qz6Var.J;
                                qz6Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = qz6Var.y;
                            boolean z7 = !z6;
                            qz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            pz6 pz6Var3 = qz6Var.V;
                            boolean z8 = qz6Var.H;
                            boolean z9 = qz6Var.I;
                            kza kzaVar2 = pz6Var3.S;
                            if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                nobVar4.n = z8;
                                nobVar4.o = z9;
                                nobVar4.d(true);
                            }
                            mza mzaVar2 = pz6Var3.T;
                            if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                nobVar3.n = z8;
                                nobVar3.o = z9;
                                nobVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            if (qz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < qz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7(qz6Var2, arrayList, z, (byte) 29);
                                ti5 ti5Var = new ti5(qz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = b61.b0(qz6Var2).L(2131623990, uo6.G(i3, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j();
                                } else {
                                    j = b61.b0(qz6Var2).J(2131623980, uo6.G(i3, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j();
                                }
                                j.w = new ht6(qz6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232092, uo6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            c4b c4bVar = this.s;
            c8 d = c4bVar.d(6, 0, null, uo6.M0(2131748292, null), true, true, c4bVar.q0);
            this.x = d;
            d.setChecked(this.H);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final qz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    boolean z;
                    int i3;
                    u51 j;
                    byte b = r2;
                    sz0 sz0Var = sz0.APP_ERROR;
                    qz6 qz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = qz6Var.H;
                            if (z2 && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = qz6Var.x;
                            boolean z3 = !z2;
                            qz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            pz6 pz6Var2 = qz6Var.V;
                            boolean z4 = qz6Var.H;
                            boolean z5 = qz6Var.I;
                            kza kzaVar = pz6Var2.S;
                            if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                nobVar2.n = z4;
                                nobVar2.o = z5;
                                nobVar2.d(true);
                            }
                            mza mzaVar = pz6Var2.T;
                            if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                nobVar.n = z4;
                                nobVar.o = z5;
                                nobVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = qz6Var.I;
                            if (z6 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i5 = -qz6Var.J;
                                qz6Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = qz6Var.y;
                            boolean z7 = !z6;
                            qz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            pz6 pz6Var3 = qz6Var.V;
                            boolean z8 = qz6Var.H;
                            boolean z9 = qz6Var.I;
                            kza kzaVar2 = pz6Var3.S;
                            if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                nobVar4.n = z8;
                                nobVar4.o = z9;
                                nobVar4.d(true);
                            }
                            mza mzaVar2 = pz6Var3.T;
                            if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                nobVar3.n = z8;
                                nobVar3.o = z9;
                                nobVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            if (qz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < qz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7(qz6Var2, arrayList, z, (byte) 29);
                                ti5 ti5Var = new ti5(qz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = b61.b0(qz6Var2).L(2131623990, uo6.G(i3, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j();
                                } else {
                                    j = b61.b0(qz6Var2).J(2131623980, uo6.G(i3, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j();
                                }
                                j.w = new ht6(qz6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
            c4b c4bVar2 = this.s;
            c8 d2 = c4bVar2.d(7, 0, null, uo6.M0(2131748291, null), true, true, c4bVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final qz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    boolean z;
                    int i3;
                    u51 j;
                    byte b = r2;
                    sz0 sz0Var = sz0.APP_ERROR;
                    qz6 qz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = qz6Var.H;
                            if (z2 && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = qz6Var.x;
                            boolean z3 = !z2;
                            qz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            pz6 pz6Var2 = qz6Var.V;
                            boolean z4 = qz6Var.H;
                            boolean z5 = qz6Var.I;
                            kza kzaVar = pz6Var2.S;
                            if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                nobVar2.n = z4;
                                nobVar2.o = z5;
                                nobVar2.d(true);
                            }
                            mza mzaVar = pz6Var2.T;
                            if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                nobVar.n = z4;
                                nobVar.o = z5;
                                nobVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = qz6Var.I;
                            if (z6 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i5 = -qz6Var.J;
                                qz6Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = qz6Var.y;
                            boolean z7 = !z6;
                            qz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            pz6 pz6Var3 = qz6Var.V;
                            boolean z8 = qz6Var.H;
                            boolean z9 = qz6Var.I;
                            kza kzaVar2 = pz6Var3.S;
                            if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                nobVar4.n = z8;
                                nobVar4.o = z9;
                                nobVar4.d(true);
                            }
                            mza mzaVar2 = pz6Var3.T;
                            if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                nobVar3.n = z8;
                                nobVar3.o = z9;
                                nobVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            if (qz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < qz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7(qz6Var2, arrayList, z, (byte) 29);
                                ti5 ti5Var = new ti5(qz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = b61.b0(qz6Var2).L(2131623990, uo6.G(i3, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j();
                                } else {
                                    j = b61.b0(qz6Var2).J(2131623980, uo6.G(i3, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j();
                                }
                                j.w = new ht6(qz6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        mb5[] mb5VarArr = this.O;
        if (i3 == 1) {
            rw6 rw6Var = new rw6(context, getResourceProvider());
            this.N = rw6Var;
            rw6Var.setClipChildren(false);
            this.N.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
            mb5VarArr[0] = mb5.c(context, getResourceProvider(), lb5.V, 2131746215);
            mb5VarArr[1] = mb5.c(context, getResourceProvider(), lb5.W, 2131746191);
            for (int i4 = 0; i4 < mb5VarArr.length; i4++) {
                mb5VarArr[i4].setOnClickListener(new v0(this, i4, (byte) 12));
                this.N.addView(mb5VarArr[i4]);
                this.N.j(mb5VarArr[i4], true, false);
            }
            zi0Var = baseSimpleGlass;
            ho0 c = zi0Var.c.c(this.N, che.g(getResourceProvider()), false);
            k09.s(c, cn.M(28.0f), 7.666f);
            this.N.setBackground(c);
            ff6Var.addView(this.N, eff.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(cn.M(16.0f), cn.M(8.0f), cn.M(16.0f), cn.M(8.0f));
            d81 d81Var = new d81(getResourceProvider(), context, true);
            this.R = d81Var;
            d81Var.i(uo6.M0(2131745471, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            this.R.setOnClickListener(new View.OnClickListener(this) {
                public final qz6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    boolean z;
                    int i32;
                    u51 j;
                    byte b = r2;
                    sz0 sz0Var = sz0.APP_ERROR;
                    qz6 qz6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = qz6Var.H;
                            if (z2 && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i42 = -qz6Var.J;
                                qz6Var.J = i42;
                                cn.E3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = qz6Var.x;
                            boolean z3 = !z2;
                            qz6Var.H = z3;
                            c8Var2.setChecked(z3);
                            pz6 pz6Var2 = qz6Var.V;
                            boolean z4 = qz6Var.H;
                            boolean z5 = qz6Var.I;
                            kza kzaVar = pz6Var2.S;
                            if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                nobVar2.n = z4;
                                nobVar2.o = z5;
                                nobVar2.d(true);
                            }
                            mza mzaVar = pz6Var2.T;
                            if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                nobVar.n = z4;
                                nobVar.o = z5;
                                nobVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = qz6Var.I;
                            if (z6 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i5 = -qz6Var.J;
                                qz6Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = qz6Var.y;
                            boolean z7 = !z6;
                            qz6Var.I = z7;
                            c8Var4.setChecked(z7);
                            pz6 pz6Var3 = qz6Var.V;
                            boolean z8 = qz6Var.H;
                            boolean z9 = qz6Var.I;
                            kza kzaVar2 = pz6Var3.S;
                            if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                nobVar4.n = z8;
                                nobVar4.o = z9;
                                nobVar4.d(true);
                            }
                            mza mzaVar2 = pz6Var3.T;
                            if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                nobVar3.n = z8;
                                nobVar3.o = z9;
                                nobVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            if (qz6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < qz6Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7(qz6Var2, arrayList, z, (byte) 29);
                                ti5 ti5Var = new ti5(qz6Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = b61.b0(qz6Var2).L(2131623990, uo6.G(i32, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j();
                                } else {
                                    j = b61.b0(qz6Var2).J(2131623980, uo6.G(i32, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j();
                                }
                                j.w = new ht6(qz6Var2, zArr2, (byte) 12);
                                return;
                            }
                            return;
                    }
                }
            });
            this.Q.addView(this.R, eff.c(56.0f, -1));
            this.Q.setVisibility(4);
            ff6Var.addView(this.Q, eff.e(-1, 72, 80));
            this.S = new ep0(0, new gs6(this, (byte) 4), k93.h, 320L, false);
            setBulletinDelegate(new k00(this, (byte) 14));
        } else {
            zi0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(zi0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(zi0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        rw6 rw6Var2 = this.N;
        if (rw6Var2 != null) {
            childCount = ff6Var.indexOfChild(rw6Var2);
        } else {
            childCount = ff6Var.getChildCount();
        }
        ff6Var.addView(view4, childCount, eff.e(-1, 0, 80));
        zi0Var.k(ff6Var, this.simpleActionBar, getResourceProvider());
        zi0Var.p = new yi0(this, ff6Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        n0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(uo6.H(' ', "FoundStories", i));
        }
        i0();
        m0();
        if (this.a == 1) {
            if (this.W != 9) {
                i2 = 0;
            }
            rw6 rw6Var3 = this.N;
            if (rw6Var3 != null && this.P != i2) {
                this.P = i2;
                rw6Var3.r(mb5VarArr[i2], false);
            }
        }
        return ff6Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            pz6 pz6Var = this.V;
            if (pz6Var != null) {
                pz6Var.setUserInfo(userFull);
            }
        }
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
        arrayList.addAll(this.V.getThemeDescriptions());
        return arrayList;
    }

    public final void i0() {
        int i;
        if (this.V == null) {
            return;
        }
        int i2 = 0;
        if (this.N != null) {
            i = cn.M(72.0f);
        } else {
            i = 0;
        }
        pz6 pz6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = a1b.i2;
        pz6Var.o1(zi0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - cn.M(6.666f), zi0.g(this.mSystemInsets.b), zi0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + cn.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i3 < cn.M(40.0f) && i <= 0) {
                i2 = 8;
            }
            view2.setVisibility(i2);
            this.navigationBarFadeView.requestLayout();
        }
        j0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.V.A0()) {
            return false;
        }
        pz6 pz6Var = this.V;
        if (pz6Var.getSelectedTab() != pz6Var.z0.getFirstTabId()) {
            return false;
        }
        return true;
    }

    public final void j0() {
        int i;
        int i2;
        if (this.N == null) {
            return;
        }
        float f = this.S.e;
        float M = cn.M(72.0f) + this.mSystemInsets.d;
        this.N.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.N.setAlpha(f2);
        rw6 rw6Var = this.N;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        rw6Var.setVisibility(i2);
        this.Q.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.Q.setAlpha(f);
        FrameLayout frameLayout = this.Q;
        if (f > 0.0f) {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
    }

    public final boolean k0() {
        int i = this.a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final void l0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void m0() {
        String str;
        String str2;
        boolean z;
        int size;
        boolean z2;
        float f;
        float f2;
        int size2;
        int i;
        pz6 pz6Var = this.V;
        if (pz6Var != null && this.simpleActionBar != null) {
            int closestTab = pz6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = uo6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        l0(uo6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.V.getPhotosVideosTypeFilter() == 1) {
                                    l0(uo6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                                    l0(uo6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    l0(uo6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                l0(uo6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                l0(uo6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                l0(uo6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                l0(uo6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                l0(uo6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                l0(uo6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                dp7 N0 = cq7.w1(this.currentAccount).N0(this.e);
                                if (N0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = N0.b.size() + N0.c;
                                }
                                l0(uo6.G(size2, "Channels", new Object[0]));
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
                c8 c8Var = this.M;
                float f3 = 0.5f;
                if (c8Var != null) {
                    c8Var.setEnabled(this.V.t());
                    c8 c8Var2 = this.M;
                    if (c8Var2.isEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    c8Var2.setAlpha(f2);
                }
                c8 c8Var3 = this.L;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.V.s());
                    c8 c8Var4 = this.L;
                    if (c8Var4.isEnabled()) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    c8Var4.setAlpha(f);
                }
                int X = this.V.X(closestTab);
                if (this.a == 3) {
                    if (X > 0) {
                        l0(uo6.H(' ', "FoundStories", X));
                    }
                } else if (closestTab == 8) {
                    if (X > 0) {
                        str2 = uo6.G(X, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    l0(str2);
                } else {
                    if (X > 0) {
                        str = uo6.G(X, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    l0(str);
                }
                n0(true);
                c4b c4bVar = this.s;
                if (c4bVar != null) {
                    if (X > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c4bVar.Y(z2, true);
                }
                d81 d81Var = this.R;
                if (d81Var != null) {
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
                        d81Var.i(uo6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        d81Var.i(uo6.M0(2131745471, null), z, true);
                    }
                    this.Y = closestTab;
                }
                c8 c8Var5 = this.K;
                if (c8Var5 != null) {
                    if (X <= 0) {
                        z4 = false;
                    }
                    c8Var5.setEnabled(z4);
                    c8 c8Var6 = this.K;
                    if (z4) {
                        f3 = 1.0f;
                    }
                    c8Var6.setAlpha(f3);
                }
            }
        }
    }

    public final void n0(boolean z) {
        long j;
        String str;
        TLRPC.User user;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746198;
            if (i == 2) {
                str = uo6.M0(2131746198, null);
            } else if (i == 1) {
                pz6 pz6Var = this.V;
                if (pz6Var != null && pz6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746219;
                }
                str = uo6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = uo6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = uo6.M0(2131747937, null);
                } else if (im3.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    if (c1 != null) {
                        user = getMessagesController().b2(Long.valueOf(c1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = h03.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (im3.D(j)) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.self) {
                            str = uo6.M0(2131745463, null);
                        } else {
                            str = h03.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    str = null;
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = uo6.M0(2131744971, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        v3b v3bVar = this.simpleActionBar;
        if (z) {
            v3bVar.getClass();
            k93 k93Var = k93.h;
            if (!v3bVar.O()) {
                v3bVar.setTitle(str2);
                return;
            } else {
                v3bVar.c.f(str2, z3, 320L, k93Var);
                return;
            }
        }
        v3bVar.setTitle(str2);
    }

    public final void o0(boolean z, boolean z2) {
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
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else {
            pz6 pz6Var = this.V;
            if (pz6Var.r1) {
                if (z) {
                    pz6Var.E(false);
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
        getNotificationCenter().b(this, v28.G0);
        getNotificationCenter().b(this, v28.o5);
        getNotificationCenter().b(this, v28.c3);
        if (im3.D(this.e) && this.f == 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (lvc.D(b2)) {
                getMessagesController().t3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        s0b s0bVar = this.b;
        if (s0bVar == null) {
            s0bVar = new s0b(this);
            this.b = s0bVar;
        }
        s0bVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.G0);
        getNotificationCenter().n(this, v28.o5);
        getNotificationCenter().n(this, v28.c3);
        jn7 jn7Var = this.U;
        if (jn7Var != null) {
            this.U = null;
            cn.g3(jn7Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        i0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
