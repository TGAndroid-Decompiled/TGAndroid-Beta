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
public final class f07 extends e implements t1b, au4, f38 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public uw6 N;
    public final ob5[] O;
    public int P;
    public FrameLayout Q;
    public f81 R;
    public fp0 S;
    public View T;
    public xn7 U;
    public e07 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public s1b b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public c5b s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public f07(Bundle bundle, s1b s1bVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new ob5[2];
        this.P = -1;
        this.b = s1bVar;
    }

    public static b36 g0(f07 f07Var) {
        return f07Var.mSystemInsets;
    }

    public static int h0(f07 f07Var) {
        return f07Var.classGuid;
    }

    @Override
    public final List I() {
        String str;
        Activity parentActivity = getParentActivity();
        qv3 qv3Var = wva.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new zt4(str.concat(" shape detector learning debug"), new b07(this, (byte) 1)));
    }

    @Override
    public final void W() {
        s1b s1bVar;
        e07 e07Var = this.V;
        if (e07Var != null && (s1bVar = this.b) != null) {
            e07Var.setNewMediaCounts(s1bVar.c);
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 8));
        if6 if6Var = new if6((byte) 4, context, this);
        this.fragmentView = if6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().I1().b && getMessagesController().I1().e()) {
            this.W = 11;
        }
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        e07 e07Var = new e07(this, context, this.e, this.b, this.c, this.d, this.W, this, new d07(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = e07Var;
        e07Var.setOnTopPanelShiftChanged(new b07(this, (byte) 0));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        if6Var.addView(this.V, mgf.c(-1.0f, -1));
        if (k0()) {
            c5b a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(xo6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, 2131232453, xo6.M0(2131748286, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final f07 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    mpb mpbVar;
                    mpb mpbVar2;
                    mpb mpbVar3;
                    mpb mpbVar4;
                    boolean z;
                    int i3;
                    w51 j;
                    byte b = r2;
                    tz0 tz0Var = tz0.APP_ERROR;
                    f07 f07Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = f07Var.V.U1(null, null);
                            if (U1 != null) {
                                f07Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = f07Var.V.V1(null, null);
                            if (V1 != null) {
                                f07Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = f07Var.H;
                            if (z2 && !f07Var.I) {
                                tz0Var.a();
                                c8 c8Var = f07Var.x;
                                int i4 = -f07Var.J;
                                f07Var.J = i4;
                                cn.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = f07Var.x;
                            boolean z3 = !z2;
                            f07Var.H = z3;
                            c8Var2.setChecked(z3);
                            e07 e07Var2 = f07Var.V;
                            boolean z4 = f07Var.H;
                            boolean z5 = f07Var.I;
                            k0b k0bVar = e07Var2.S;
                            if (k0bVar != null && (mpbVar2 = k0bVar.s) != null) {
                                mpbVar2.n = z4;
                                mpbVar2.o = z5;
                                mpbVar2.d(true);
                            }
                            m0b m0bVar = e07Var2.T;
                            if (m0bVar != null && (mpbVar = m0bVar.s) != null) {
                                mpbVar.n = z4;
                                mpbVar.o = z5;
                                mpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = f07Var.I;
                            if (z6 && !f07Var.H) {
                                tz0Var.a();
                                c8 c8Var3 = f07Var.y;
                                int i5 = -f07Var.J;
                                f07Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = f07Var.y;
                            boolean z7 = !z6;
                            f07Var.I = z7;
                            c8Var4.setChecked(z7);
                            e07 e07Var3 = f07Var.V;
                            boolean z8 = f07Var.H;
                            boolean z9 = f07Var.I;
                            k0b k0bVar2 = e07Var3.S;
                            if (k0bVar2 != null && (mpbVar4 = k0bVar2.s) != null) {
                                mpbVar4.n = z8;
                                mpbVar4.o = z9;
                                mpbVar4.d(true);
                            }
                            m0b m0bVar2 = e07Var3.T;
                            if (m0bVar2 != null && (mpbVar3 = m0bVar2.s) != null) {
                                mpbVar3.n = z8;
                                mpbVar3.o = z9;
                                mpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            f07 f07Var2 = this.b;
                            xn7 xn7Var = f07Var2.U;
                            if (xn7Var != null) {
                                xn7Var.run();
                                f07Var2.U = null;
                            }
                            w51.e();
                            if (f07Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (f07Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < f07Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fi7) f07Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            f07Var2.V.E(false);
                            if (z) {
                                f07Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                f07Var2.getMessagesController().R1().q0(f07Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                f07Var2.U = new xn7(f07Var2, arrayList, z, (byte) 29);
                                xi5 xi5Var = new xi5(f07Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = d61.b0(f07Var2).L(2131623990, xo6.G(i3, "StorySavedTitle", new Object[0]), xo6.M0(2131743931, null), xo6.M0(2131743333, null), xi5Var).j();
                                } else {
                                    j = d61.b0(f07Var2).J(2131623980, xo6.G(i3, "StoryArchived", new Object[0]), xo6.M0(2131743333, null), 5000, false, xi5Var).j();
                                }
                                j.w = new kt6(f07Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232454, xo6.M0(2131748285, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final f07 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    mpb mpbVar;
                    mpb mpbVar2;
                    mpb mpbVar3;
                    mpb mpbVar4;
                    boolean z;
                    int i3;
                    w51 j;
                    byte b = r2;
                    tz0 tz0Var = tz0.APP_ERROR;
                    f07 f07Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = f07Var.V.U1(null, null);
                            if (U1 != null) {
                                f07Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = f07Var.V.V1(null, null);
                            if (V1 != null) {
                                f07Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = f07Var.H;
                            if (z2 && !f07Var.I) {
                                tz0Var.a();
                                c8 c8Var = f07Var.x;
                                int i4 = -f07Var.J;
                                f07Var.J = i4;
                                cn.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = f07Var.x;
                            boolean z3 = !z2;
                            f07Var.H = z3;
                            c8Var2.setChecked(z3);
                            e07 e07Var2 = f07Var.V;
                            boolean z4 = f07Var.H;
                            boolean z5 = f07Var.I;
                            k0b k0bVar = e07Var2.S;
                            if (k0bVar != null && (mpbVar2 = k0bVar.s) != null) {
                                mpbVar2.n = z4;
                                mpbVar2.o = z5;
                                mpbVar2.d(true);
                            }
                            m0b m0bVar = e07Var2.T;
                            if (m0bVar != null && (mpbVar = m0bVar.s) != null) {
                                mpbVar.n = z4;
                                mpbVar.o = z5;
                                mpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = f07Var.I;
                            if (z6 && !f07Var.H) {
                                tz0Var.a();
                                c8 c8Var3 = f07Var.y;
                                int i5 = -f07Var.J;
                                f07Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = f07Var.y;
                            boolean z7 = !z6;
                            f07Var.I = z7;
                            c8Var4.setChecked(z7);
                            e07 e07Var3 = f07Var.V;
                            boolean z8 = f07Var.H;
                            boolean z9 = f07Var.I;
                            k0b k0bVar2 = e07Var3.S;
                            if (k0bVar2 != null && (mpbVar4 = k0bVar2.s) != null) {
                                mpbVar4.n = z8;
                                mpbVar4.o = z9;
                                mpbVar4.d(true);
                            }
                            m0b m0bVar2 = e07Var3.T;
                            if (m0bVar2 != null && (mpbVar3 = m0bVar2.s) != null) {
                                mpbVar3.n = z8;
                                mpbVar3.o = z9;
                                mpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            f07 f07Var2 = this.b;
                            xn7 xn7Var = f07Var2.U;
                            if (xn7Var != null) {
                                xn7Var.run();
                                f07Var2.U = null;
                            }
                            w51.e();
                            if (f07Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (f07Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < f07Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fi7) f07Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            f07Var2.V.E(false);
                            if (z) {
                                f07Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                f07Var2.getMessagesController().R1().q0(f07Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                f07Var2.U = new xn7(f07Var2, arrayList, z, (byte) 29);
                                xi5 xi5Var = new xi5(f07Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = d61.b0(f07Var2).L(2131623990, xo6.G(i3, "StorySavedTitle", new Object[0]), xo6.M0(2131743931, null), xo6.M0(2131743333, null), xi5Var).j();
                                } else {
                                    j = d61.b0(f07Var2).J(2131623980, xo6.G(i3, "StoryArchived", new Object[0]), xo6.M0(2131743333, null), 5000, false, xi5Var).j();
                                }
                                j.w = new kt6(f07Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232092, xo6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            c5b c5bVar = this.s;
            c8 d = c5bVar.d(6, 0, null, xo6.M0(2131748289, null), true, true, c5bVar.q0);
            this.x = d;
            d.setChecked(this.H);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final f07 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    mpb mpbVar;
                    mpb mpbVar2;
                    mpb mpbVar3;
                    mpb mpbVar4;
                    boolean z;
                    int i3;
                    w51 j;
                    byte b = r2;
                    tz0 tz0Var = tz0.APP_ERROR;
                    f07 f07Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = f07Var.V.U1(null, null);
                            if (U1 != null) {
                                f07Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = f07Var.V.V1(null, null);
                            if (V1 != null) {
                                f07Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = f07Var.H;
                            if (z2 && !f07Var.I) {
                                tz0Var.a();
                                c8 c8Var = f07Var.x;
                                int i4 = -f07Var.J;
                                f07Var.J = i4;
                                cn.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = f07Var.x;
                            boolean z3 = !z2;
                            f07Var.H = z3;
                            c8Var2.setChecked(z3);
                            e07 e07Var2 = f07Var.V;
                            boolean z4 = f07Var.H;
                            boolean z5 = f07Var.I;
                            k0b k0bVar = e07Var2.S;
                            if (k0bVar != null && (mpbVar2 = k0bVar.s) != null) {
                                mpbVar2.n = z4;
                                mpbVar2.o = z5;
                                mpbVar2.d(true);
                            }
                            m0b m0bVar = e07Var2.T;
                            if (m0bVar != null && (mpbVar = m0bVar.s) != null) {
                                mpbVar.n = z4;
                                mpbVar.o = z5;
                                mpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = f07Var.I;
                            if (z6 && !f07Var.H) {
                                tz0Var.a();
                                c8 c8Var3 = f07Var.y;
                                int i5 = -f07Var.J;
                                f07Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = f07Var.y;
                            boolean z7 = !z6;
                            f07Var.I = z7;
                            c8Var4.setChecked(z7);
                            e07 e07Var3 = f07Var.V;
                            boolean z8 = f07Var.H;
                            boolean z9 = f07Var.I;
                            k0b k0bVar2 = e07Var3.S;
                            if (k0bVar2 != null && (mpbVar4 = k0bVar2.s) != null) {
                                mpbVar4.n = z8;
                                mpbVar4.o = z9;
                                mpbVar4.d(true);
                            }
                            m0b m0bVar2 = e07Var3.T;
                            if (m0bVar2 != null && (mpbVar3 = m0bVar2.s) != null) {
                                mpbVar3.n = z8;
                                mpbVar3.o = z9;
                                mpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            f07 f07Var2 = this.b;
                            xn7 xn7Var = f07Var2.U;
                            if (xn7Var != null) {
                                xn7Var.run();
                                f07Var2.U = null;
                            }
                            w51.e();
                            if (f07Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (f07Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < f07Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fi7) f07Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            f07Var2.V.E(false);
                            if (z) {
                                f07Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                f07Var2.getMessagesController().R1().q0(f07Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                f07Var2.U = new xn7(f07Var2, arrayList, z, (byte) 29);
                                xi5 xi5Var = new xi5(f07Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = d61.b0(f07Var2).L(2131623990, xo6.G(i3, "StorySavedTitle", new Object[0]), xo6.M0(2131743931, null), xo6.M0(2131743333, null), xi5Var).j();
                                } else {
                                    j = d61.b0(f07Var2).J(2131623980, xo6.G(i3, "StoryArchived", new Object[0]), xo6.M0(2131743333, null), 5000, false, xi5Var).j();
                                }
                                j.w = new kt6(f07Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
            c5b c5bVar2 = this.s;
            c8 d2 = c5bVar2.d(7, 0, null, xo6.M0(2131748288, null), true, true, c5bVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final f07 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    mpb mpbVar;
                    mpb mpbVar2;
                    mpb mpbVar3;
                    mpb mpbVar4;
                    boolean z;
                    int i3;
                    w51 j;
                    byte b = r2;
                    tz0 tz0Var = tz0.APP_ERROR;
                    f07 f07Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = f07Var.V.U1(null, null);
                            if (U1 != null) {
                                f07Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = f07Var.V.V1(null, null);
                            if (V1 != null) {
                                f07Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = f07Var.H;
                            if (z2 && !f07Var.I) {
                                tz0Var.a();
                                c8 c8Var = f07Var.x;
                                int i4 = -f07Var.J;
                                f07Var.J = i4;
                                cn.E3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = f07Var.x;
                            boolean z3 = !z2;
                            f07Var.H = z3;
                            c8Var2.setChecked(z3);
                            e07 e07Var2 = f07Var.V;
                            boolean z4 = f07Var.H;
                            boolean z5 = f07Var.I;
                            k0b k0bVar = e07Var2.S;
                            if (k0bVar != null && (mpbVar2 = k0bVar.s) != null) {
                                mpbVar2.n = z4;
                                mpbVar2.o = z5;
                                mpbVar2.d(true);
                            }
                            m0b m0bVar = e07Var2.T;
                            if (m0bVar != null && (mpbVar = m0bVar.s) != null) {
                                mpbVar.n = z4;
                                mpbVar.o = z5;
                                mpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = f07Var.I;
                            if (z6 && !f07Var.H) {
                                tz0Var.a();
                                c8 c8Var3 = f07Var.y;
                                int i5 = -f07Var.J;
                                f07Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = f07Var.y;
                            boolean z7 = !z6;
                            f07Var.I = z7;
                            c8Var4.setChecked(z7);
                            e07 e07Var3 = f07Var.V;
                            boolean z8 = f07Var.H;
                            boolean z9 = f07Var.I;
                            k0b k0bVar2 = e07Var3.S;
                            if (k0bVar2 != null && (mpbVar4 = k0bVar2.s) != null) {
                                mpbVar4.n = z8;
                                mpbVar4.o = z9;
                                mpbVar4.d(true);
                            }
                            m0b m0bVar2 = e07Var3.T;
                            if (m0bVar2 != null && (mpbVar3 = m0bVar2.s) != null) {
                                mpbVar3.n = z8;
                                mpbVar3.o = z9;
                                mpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            f07 f07Var2 = this.b;
                            xn7 xn7Var = f07Var2.U;
                            if (xn7Var != null) {
                                xn7Var.run();
                                f07Var2.U = null;
                            }
                            w51.e();
                            if (f07Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (f07Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < f07Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fi7) f07Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            f07Var2.V.E(false);
                            if (z) {
                                f07Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                f07Var2.getMessagesController().R1().q0(f07Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                f07Var2.U = new xn7(f07Var2, arrayList, z, (byte) 29);
                                xi5 xi5Var = new xi5(f07Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = d61.b0(f07Var2).L(2131623990, xo6.G(i3, "StorySavedTitle", new Object[0]), xo6.M0(2131743931, null), xo6.M0(2131743333, null), xi5Var).j();
                                } else {
                                    j = d61.b0(f07Var2).J(2131623980, xo6.G(i3, "StoryArchived", new Object[0]), xo6.M0(2131743333, null), 5000, false, xi5Var).j();
                                }
                                j.w = new kt6(f07Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        ob5[] ob5VarArr = this.O;
        if (i3 == 1) {
            uw6 uw6Var = new uw6(context, getResourceProvider());
            this.N = uw6Var;
            uw6Var.setClipChildren(false);
            this.N.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
            ob5VarArr[0] = ob5.c(context, getResourceProvider(), nb5.V, 2131746212);
            ob5VarArr[1] = ob5.c(context, getResourceProvider(), nb5.W, 2131746188);
            for (int i4 = 0; i4 < ob5VarArr.length; i4++) {
                ob5VarArr[i4].setOnClickListener(new v0(this, i4, (byte) 12));
                this.N.addView(ob5VarArr[i4]);
                this.N.j(ob5VarArr[i4], true, false);
            }
            zi0Var = baseSimpleGlass;
            io0 c = zi0Var.c.c(this.N, fie.g(getResourceProvider()), false);
            j19.s(c, cn.M(28.0f), 7.666f);
            this.N.setBackground(c);
            if6Var.addView(this.N, mgf.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(cn.M(16.0f), cn.M(8.0f), cn.M(16.0f), cn.M(8.0f));
            f81 f81Var = new f81(getResourceProvider(), context, true);
            this.R = f81Var;
            f81Var.i(xo6.M0(2131745468, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            this.R.setOnClickListener(new View.OnClickListener(this) {
                public final f07 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    mpb mpbVar;
                    mpb mpbVar2;
                    mpb mpbVar3;
                    mpb mpbVar4;
                    boolean z;
                    int i32;
                    w51 j;
                    byte b = r2;
                    tz0 tz0Var = tz0.APP_ERROR;
                    f07 f07Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean U1 = f07Var.V.U1(null, null);
                            if (U1 != null) {
                                f07Var.o0(true, U1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean V1 = f07Var.V.V1(null, null);
                            if (V1 != null) {
                                f07Var.o0(V1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = f07Var.H;
                            if (z2 && !f07Var.I) {
                                tz0Var.a();
                                c8 c8Var = f07Var.x;
                                int i42 = -f07Var.J;
                                f07Var.J = i42;
                                cn.E3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = f07Var.x;
                            boolean z3 = !z2;
                            f07Var.H = z3;
                            c8Var2.setChecked(z3);
                            e07 e07Var2 = f07Var.V;
                            boolean z4 = f07Var.H;
                            boolean z5 = f07Var.I;
                            k0b k0bVar = e07Var2.S;
                            if (k0bVar != null && (mpbVar2 = k0bVar.s) != null) {
                                mpbVar2.n = z4;
                                mpbVar2.o = z5;
                                mpbVar2.d(true);
                            }
                            m0b m0bVar = e07Var2.T;
                            if (m0bVar != null && (mpbVar = m0bVar.s) != null) {
                                mpbVar.n = z4;
                                mpbVar.o = z5;
                                mpbVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = f07Var.I;
                            if (z6 && !f07Var.H) {
                                tz0Var.a();
                                c8 c8Var3 = f07Var.y;
                                int i5 = -f07Var.J;
                                f07Var.J = i5;
                                cn.E3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = f07Var.y;
                            boolean z7 = !z6;
                            f07Var.I = z7;
                            c8Var4.setChecked(z7);
                            e07 e07Var3 = f07Var.V;
                            boolean z8 = f07Var.H;
                            boolean z9 = f07Var.I;
                            k0b k0bVar2 = e07Var3.S;
                            if (k0bVar2 != null && (mpbVar4 = k0bVar2.s) != null) {
                                mpbVar4.n = z8;
                                mpbVar4.o = z9;
                                mpbVar4.d(true);
                            }
                            m0b m0bVar2 = e07Var3.T;
                            if (m0bVar2 != null && (mpbVar3 = m0bVar2.s) != null) {
                                mpbVar3.n = z8;
                                mpbVar3.o = z9;
                                mpbVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            f07 f07Var2 = this.b;
                            xn7 xn7Var = f07Var2.U;
                            if (xn7Var != null) {
                                xn7Var.run();
                                f07Var2.U = null;
                            }
                            w51.e();
                            if (f07Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (f07Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < f07Var2.w.size(); i6++) {
                                    TL_stories.StoryItem storyItem = ((fi7) f07Var2.w.valueAt(i6)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            f07Var2.V.E(false);
                            if (z) {
                                f07Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i7);
                                    zArr[i7] = storyItem2.pinned;
                                    storyItem2.pinned = z;
                                }
                                f07Var2.getMessagesController().R1().q0(f07Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                f07Var2.U = new xn7(f07Var2, arrayList, z, (byte) 29);
                                xi5 xi5Var = new xi5(f07Var2, zArr2, arrayList, zArr, (byte) 21);
                                if (z) {
                                    j = d61.b0(f07Var2).L(2131623990, xo6.G(i32, "StorySavedTitle", new Object[0]), xo6.M0(2131743931, null), xo6.M0(2131743333, null), xi5Var).j();
                                } else {
                                    j = d61.b0(f07Var2).J(2131623980, xo6.G(i32, "StoryArchived", new Object[0]), xo6.M0(2131743333, null), 5000, false, xi5Var).j();
                                }
                                j.w = new kt6(f07Var2, zArr2, (byte) 13);
                                return;
                            }
                            return;
                    }
                }
            });
            this.Q.addView(this.R, mgf.c(56.0f, -1));
            this.Q.setVisibility(4);
            if6Var.addView(this.Q, mgf.e(-1, 72, 80));
            this.S = new fp0(0, new xs6(this, (byte) 4), m93.h, 320L, false);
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
        uw6 uw6Var2 = this.N;
        if (uw6Var2 != null) {
            childCount = if6Var.indexOfChild(uw6Var2);
        } else {
            childCount = if6Var.getChildCount();
        }
        if6Var.addView(view4, childCount, mgf.e(-1, 0, 80));
        zi0Var.k(if6Var, this.simpleActionBar, getResourceProvider());
        zi0Var.p = new yi0(this, if6Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        n0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(xo6.H(' ', "FoundStories", i));
        }
        i0();
        m0();
        if (this.a == 1) {
            if (this.W != 9) {
                i2 = 0;
            }
            uw6 uw6Var3 = this.N;
            if (uw6Var3 != null && this.P != i2) {
                this.P = i2;
                uw6Var3.r(ob5VarArr[i2], false);
            }
        }
        return if6Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            e07 e07Var = this.V;
            if (e07Var != null) {
                e07Var.setUserInfo(userFull);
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
        e07 e07Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = a2b.i2;
        e07Var.o1(zi0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - cn.M(6.666f), zi0.g(this.mSystemInsets.b), zi0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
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
        e07 e07Var = this.V;
        if (e07Var.getSelectedTab() != e07Var.z0.getFirstTabId()) {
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
        uw6 uw6Var = this.N;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        uw6Var.setVisibility(i2);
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
        e07 e07Var = this.V;
        if (e07Var != null && this.simpleActionBar != null) {
            int closestTab = e07Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = xo6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        l0(xo6.G(getMessagesController().I1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.V.getPhotosVideosTypeFilter() == 1) {
                                    l0(xo6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                                    l0(xo6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    l0(xo6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                l0(xo6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                l0(xo6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                l0(xo6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                l0(xo6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                l0(xo6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                l0(xo6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                qp7 M0 = pq7.v1(this.currentAccount).M0(this.e);
                                if (M0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = M0.b.size() + M0.c;
                                }
                                l0(xo6.G(size2, "Channels", new Object[0]));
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
                        l0(xo6.H(' ', "FoundStories", X));
                    }
                } else if (closestTab == 8) {
                    if (X > 0) {
                        str2 = xo6.G(X, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    l0(str2);
                } else {
                    if (X > 0) {
                        str = xo6.G(X, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    l0(str);
                }
                n0(true);
                c5b c5bVar = this.s;
                if (c5bVar != null) {
                    if (X > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c5bVar.Y(z2, true);
                }
                f81 f81Var = this.R;
                if (f81Var != null) {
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
                        f81Var.i(xo6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        f81Var.i(xo6.M0(2131745468, null), z, true);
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
            int i2 = 2131746195;
            if (i == 2) {
                str = xo6.M0(2131746195, null);
            } else if (i == 1) {
                e07 e07Var = this.V;
                if (e07Var != null && e07Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746216;
                }
                str = xo6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = xo6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = xo6.M0(2131747934, null);
                } else if (km3.B(j)) {
                    TLRPC.EncryptedChat b1 = getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L)));
                    if (b1 != null) {
                        user = getMessagesController().a2(Long.valueOf(b1.user_id));
                    } else {
                        user = null;
                    }
                    if (user != null) {
                        str = j03.m(0, user.first_name, user.last_name);
                    }
                    str = null;
                } else if (km3.D(j)) {
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
                    if (a2 != null) {
                        if (a2.self) {
                            str = xo6.M0(2131745460, null);
                        } else {
                            str = j03.m(0, a2.first_name, a2.last_name);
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
                    str = xo6.M0(2131744968, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        v4b v4bVar = this.simpleActionBar;
        if (z) {
            v4bVar.getClass();
            m93 m93Var = m93.h;
            if (!v4bVar.N()) {
                v4bVar.setTitle(str2);
                return;
            } else {
                v4bVar.c.f(str2, z3, 320L, m93Var);
                return;
            }
        }
        v4bVar.setTitle(str2);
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
            e07 e07Var = this.V;
            if (e07Var.r1) {
                if (z) {
                    e07Var.E(false);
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
        getNotificationCenter().b(this, j38.G0);
        getNotificationCenter().b(this, j38.o5);
        getNotificationCenter().b(this, j38.c3);
        if (km3.D(this.e) && this.f == 0) {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.e));
            if (uwc.D(a2)) {
                getMessagesController().s3(this.classGuid, a2, false);
                this.d = getMessagesController().b2(this.e);
            }
        }
        s1b s1bVar = this.b;
        if (s1bVar == null) {
            s1bVar = new s1b(this);
            this.b = s1bVar;
        }
        s1bVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.G0);
        getNotificationCenter().n(this, j38.o5);
        getNotificationCenter().n(this, j38.c3);
        xn7 xn7Var = this.U;
        if (xn7Var != null) {
            this.U = null;
            cn.g3(xn7Var);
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
