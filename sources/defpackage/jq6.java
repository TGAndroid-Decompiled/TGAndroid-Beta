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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class jq6 extends e implements ola, kn4, ss7 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public jn6 N;
    public final n45[] O;
    public int P;
    public FrameLayout Q;
    public k61 R;
    public zn0 S;
    public View T;
    public kd7 U;
    public iq6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public nla b;
    public lqb c;
    public t8d d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public woa s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public jq6(Bundle bundle, nla nlaVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new n45[2];
        this.P = -1;
        this.b = nlaVar;
    }

    public static int f0(jq6 jq6Var) {
        return jq6Var.classGuid;
    }

    @Override
    public final List I() {
        String str;
        Activity parentActivity = getParentActivity();
        uq3 uq3Var = pga.m;
        if (parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false)) {
            str = "Disable";
        } else {
            str = "Enable";
        }
        return Arrays.asList(new jn4(str.concat(" shape detector learning debug"), new gq6(this, (byte) 1)));
    }

    @Override
    public final void X() {
        nla nlaVar;
        iq6 iq6Var = this.V;
        if (iq6Var != null && (nlaVar = this.b) != null) {
            iq6Var.setNewMediaCounts(nlaVar.c);
        }
        m0();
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
        xh0 xh0Var;
        int childCount;
        int i;
        int i2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 9));
        ju5 ju5Var = new ju5((byte) 7, context, this);
        this.fragmentView = ju5Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        iq6 iq6Var = new iq6(this, context, this.e, this.b, this.c, this.d, this.W, this, new bn3(this, (byte) 20), getResourceProvider(), baseSimpleGlass.c);
        this.V = iq6Var;
        iq6Var.setOnTopPanelShiftChanged(new gq6(this, (byte) 0));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        ju5Var.addView(this.V, g2i.c(-1.0f, -1));
        if (k0()) {
            woa a = this.simpleActionBar.E().a(0, 2131231253);
            this.s = a;
            a.setContentDescription(rf6.M0(2131754834, null));
            this.s.Z(false, false);
            c8 e = this.s.e(8, 2131232453, rf6.M0(2131748256, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) {
                public final jq6 b;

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
                    c41 j;
                    byte b = r2;
                    dy0 dy0Var = dy0.APP_ERROR;
                    jq6 jq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jq6Var.H;
                            if (z2 && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = jq6Var.x;
                            boolean z3 = !z2;
                            jq6Var.H = z3;
                            c8Var2.setChecked(z3);
                            iq6 iq6Var2 = jq6Var.V;
                            boolean z4 = jq6Var.H;
                            boolean z5 = jq6Var.I;
                            lka lkaVar = iq6Var2.S;
                            if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            lka lkaVar2 = iq6Var2.T;
                            if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jq6Var.I;
                            if (z6 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i5 = -jq6Var.J;
                                jq6Var.J = i5;
                                pm.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = jq6Var.y;
                            boolean z7 = !z6;
                            jq6Var.I = z7;
                            c8Var4.setChecked(z7);
                            iq6 iq6Var3 = jq6Var.V;
                            boolean z8 = jq6Var.H;
                            boolean z9 = jq6Var.I;
                            lka lkaVar3 = iq6Var3.S;
                            if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            lka lkaVar4 = iq6Var3.T;
                            if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            if (jq6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jq6Var2.w.size(); i6++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i6)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i7);
                                    zArr[i7] = e0dVar2.pinned;
                                    e0dVar2.pinned = z;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = j41.b0(jq6Var2).L(2131623990, rf6.G(i3, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j();
                                } else {
                                    j = j41.b0(jq6Var2).J(2131623980, rf6.G(i3, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j();
                                }
                                j.w = new mj6(jq6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e2 = this.s.e(9, 2131232454, rf6.M0(2131748255, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) {
                public final jq6 b;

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
                    c41 j;
                    byte b = r2;
                    dy0 dy0Var = dy0.APP_ERROR;
                    jq6 jq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jq6Var.H;
                            if (z2 && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = jq6Var.x;
                            boolean z3 = !z2;
                            jq6Var.H = z3;
                            c8Var2.setChecked(z3);
                            iq6 iq6Var2 = jq6Var.V;
                            boolean z4 = jq6Var.H;
                            boolean z5 = jq6Var.I;
                            lka lkaVar = iq6Var2.S;
                            if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            lka lkaVar2 = iq6Var2.T;
                            if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jq6Var.I;
                            if (z6 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i5 = -jq6Var.J;
                                jq6Var.J = i5;
                                pm.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = jq6Var.y;
                            boolean z7 = !z6;
                            jq6Var.I = z7;
                            c8Var4.setChecked(z7);
                            iq6 iq6Var3 = jq6Var.V;
                            boolean z8 = jq6Var.H;
                            boolean z9 = jq6Var.I;
                            lka lkaVar3 = iq6Var3.S;
                            if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            lka lkaVar4 = iq6Var3.T;
                            if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            if (jq6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jq6Var2.w.size(); i6++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i6)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i7);
                                    zArr[i7] = e0dVar2.pinned;
                                    e0dVar2.pinned = z;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = j41.b0(jq6Var2).L(2131623990, rf6.G(i3, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j();
                                } else {
                                    j = j41.b0(jq6Var2).J(2131623980, rf6.G(i3, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j();
                                }
                                j.w = new mj6(jq6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
            c8 e3 = this.s.e(10, 2131232092, rf6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            woa woaVar = this.s;
            c8 d = woaVar.d(6, 0, null, rf6.M0(2131748259, null), true, true, woaVar.q0);
            this.x = d;
            d.setChecked(this.H);
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final jq6 b;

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
                    c41 j;
                    byte b = r2;
                    dy0 dy0Var = dy0.APP_ERROR;
                    jq6 jq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jq6Var.H;
                            if (z2 && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = jq6Var.x;
                            boolean z3 = !z2;
                            jq6Var.H = z3;
                            c8Var2.setChecked(z3);
                            iq6 iq6Var2 = jq6Var.V;
                            boolean z4 = jq6Var.H;
                            boolean z5 = jq6Var.I;
                            lka lkaVar = iq6Var2.S;
                            if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            lka lkaVar2 = iq6Var2.T;
                            if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jq6Var.I;
                            if (z6 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i5 = -jq6Var.J;
                                jq6Var.J = i5;
                                pm.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = jq6Var.y;
                            boolean z7 = !z6;
                            jq6Var.I = z7;
                            c8Var4.setChecked(z7);
                            iq6 iq6Var3 = jq6Var.V;
                            boolean z8 = jq6Var.H;
                            boolean z9 = jq6Var.I;
                            lka lkaVar3 = iq6Var3.S;
                            if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            lka lkaVar4 = iq6Var3.T;
                            if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            if (jq6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jq6Var2.w.size(); i6++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i6)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i7);
                                    zArr[i7] = e0dVar2.pinned;
                                    e0dVar2.pinned = z;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = j41.b0(jq6Var2).L(2131623990, rf6.G(i3, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j();
                                } else {
                                    j = j41.b0(jq6Var2).J(2131623980, rf6.G(i3, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j();
                                }
                                j.w = new mj6(jq6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
            woa woaVar2 = this.s;
            c8 d2 = woaVar2.d(7, 0, null, rf6.M0(2131748258, null), true, true, woaVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final jq6 b;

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
                    c41 j;
                    byte b = r2;
                    dy0 dy0Var = dy0.APP_ERROR;
                    jq6 jq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jq6Var.H;
                            if (z2 && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = jq6Var.x;
                            boolean z3 = !z2;
                            jq6Var.H = z3;
                            c8Var2.setChecked(z3);
                            iq6 iq6Var2 = jq6Var.V;
                            boolean z4 = jq6Var.H;
                            boolean z5 = jq6Var.I;
                            lka lkaVar = iq6Var2.S;
                            if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            lka lkaVar2 = iq6Var2.T;
                            if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jq6Var.I;
                            if (z6 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i5 = -jq6Var.J;
                                jq6Var.J = i5;
                                pm.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = jq6Var.y;
                            boolean z7 = !z6;
                            jq6Var.I = z7;
                            c8Var4.setChecked(z7);
                            iq6 iq6Var3 = jq6Var.V;
                            boolean z8 = jq6Var.H;
                            boolean z9 = jq6Var.I;
                            lka lkaVar3 = iq6Var3.S;
                            if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            lka lkaVar4 = iq6Var3.T;
                            if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            if (jq6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i3 = 0;
                                for (int i6 = 0; i6 < jq6Var2.w.size(); i6++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i6)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i3++;
                                    }
                                }
                            } else {
                                i3 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i7);
                                    zArr[i7] = e0dVar2.pinned;
                                    e0dVar2.pinned = z;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = j41.b0(jq6Var2).L(2131623990, rf6.G(i3, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j();
                                } else {
                                    j = j41.b0(jq6Var2).J(2131623980, rf6.G(i3, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j();
                                }
                                j.w = new mj6(jq6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        int i3 = this.a;
        n45[] n45VarArr = this.O;
        if (i3 == 1) {
            jn6 jn6Var = new jn6(context, getResourceProvider());
            this.N = jn6Var;
            jn6Var.setClipChildren(false);
            this.N.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
            n45VarArr[0] = n45.c(context, getResourceProvider(), m45.V, 2131746182);
            n45VarArr[1] = n45.c(context, getResourceProvider(), m45.W, 2131746158);
            for (int i4 = 0; i4 < n45VarArr.length; i4++) {
                n45VarArr[i4].setOnClickListener(new v0(this, i4, (byte) 12));
                this.N.addView(n45VarArr[i4]);
                this.N.j(n45VarArr[i4], true, false);
            }
            xh0Var = baseSimpleGlass;
            cn0 c = xh0Var.c.c(this.N, u3h.g(getResourceProvider()), false);
            qp8.s(c, pm.M(28.0f), 7.666f);
            this.N.setBackground(c);
            ju5Var.addView(this.N, g2i.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(pm.M(16.0f), pm.M(8.0f), pm.M(16.0f), pm.M(8.0f));
            k61 k61Var = new k61(getResourceProvider(), context, true);
            this.R = k61Var;
            k61Var.i(rf6.M0(2131745438, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            this.R.setOnClickListener(new View.OnClickListener(this) {
                public final jq6 b;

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
                    c41 j;
                    byte b = r2;
                    dy0 dy0Var = dy0.APP_ERROR;
                    jq6 jq6Var = this.b;
                    switch (b) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                return;
                            }
                            return;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                return;
                            }
                            return;
                        case 2:
                            boolean z2 = jq6Var.H;
                            if (z2 && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i42 = -jq6Var.J;
                                jq6Var.J = i42;
                                pm.F3(i42, c8Var, null);
                                return;
                            }
                            c8 c8Var2 = jq6Var.x;
                            boolean z3 = !z2;
                            jq6Var.H = z3;
                            c8Var2.setChecked(z3);
                            iq6 iq6Var2 = jq6Var.V;
                            boolean z4 = jq6Var.H;
                            boolean z5 = jq6Var.I;
                            lka lkaVar = iq6Var2.S;
                            if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                l8bVar2.n = z4;
                                l8bVar2.o = z5;
                                l8bVar2.d(true);
                            }
                            lka lkaVar2 = iq6Var2.T;
                            if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                l8bVar.n = z4;
                                l8bVar.o = z5;
                                l8bVar.d(true);
                                return;
                            }
                            return;
                        case 3:
                            boolean z6 = jq6Var.I;
                            if (z6 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i5 = -jq6Var.J;
                                jq6Var.J = i5;
                                pm.F3(i5, c8Var3, null);
                                return;
                            }
                            c8 c8Var4 = jq6Var.y;
                            boolean z7 = !z6;
                            jq6Var.I = z7;
                            c8Var4.setChecked(z7);
                            iq6 iq6Var3 = jq6Var.V;
                            boolean z8 = jq6Var.H;
                            boolean z9 = jq6Var.I;
                            lka lkaVar3 = iq6Var3.S;
                            if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                l8bVar4.n = z8;
                                l8bVar4.o = z9;
                                l8bVar4.d(true);
                            }
                            lka lkaVar4 = iq6Var3.T;
                            if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                l8bVar3.n = z8;
                                l8bVar3.o = z9;
                                l8bVar3.d(true);
                                return;
                            }
                            return;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            if (jq6Var2.V.getClosestTab() == 9) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i32 = 0;
                                for (int i6 = 0; i6 < jq6Var2.w.size(); i6++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i6)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i32++;
                                    }
                                }
                            } else {
                                i32 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i7);
                                    zArr[i7] = e0dVar2.pinned;
                                    e0dVar2.pinned = z;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                if (z) {
                                    j = j41.b0(jq6Var2).L(2131623990, rf6.G(i32, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j();
                                } else {
                                    j = j41.b0(jq6Var2).J(2131623980, rf6.G(i32, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j();
                                }
                                j.w = new mj6(jq6Var2, zArr2, (byte) 15);
                                return;
                            }
                            return;
                    }
                }
            });
            this.Q.addView(this.R, g2i.c(56.0f, -1));
            this.Q.setVisibility(4);
            ju5Var.addView(this.Q, g2i.e(-1, 72, 80));
            this.S = new zn0(0, new q56(this, (byte) 8), t43.h, 320L, false);
            setBulletinDelegate(new pz(this, (byte) 14));
        } else {
            xh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(xh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(xh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        jn6 jn6Var2 = this.N;
        if (jn6Var2 != null) {
            childCount = ju5Var.indexOfChild(jn6Var2);
        } else {
            childCount = ju5Var.getChildCount();
        }
        ju5Var.addView(view4, childCount, g2i.e(-1, 0, 80));
        xh0Var.k(ju5Var, this.simpleActionBar, getResourceProvider());
        xh0Var.p = new wh0(this, ju5Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        n0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(rf6.H(' ', "FoundStories", i));
        }
        i0();
        m0();
        if (this.a == 1) {
            if (this.W != 9) {
                i2 = 0;
            }
            jn6 jn6Var3 = this.N;
            if (jn6Var3 != null && this.P != i2) {
                this.P = i2;
                jn6Var3.r(n45VarArr[i2], false);
            }
        }
        return ju5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            t8d t8dVar = (t8d) objArr[1];
            this.d = t8dVar;
            iq6 iq6Var = this.V;
            if (iq6Var != null) {
                iq6Var.setUserInfo(t8dVar);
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

    public final void i0() {
        int i;
        if (this.V == null) {
            return;
        }
        int i2 = 0;
        if (this.N != null) {
            i = pm.M(72.0f);
        } else {
            i = 0;
        }
        iq6 iq6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = tla.i2;
        iq6Var.p1(xh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - pm.M(6.666f), xh0.g(this.mSystemInsets.b), xh0.g(this.mSystemInsets.d + i), this.mSystemInsets.d + i);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + pm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i3 < pm.M(40.0f) && i <= 0) {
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
        if (!this.V.B0()) {
            return false;
        }
        iq6 iq6Var = this.V;
        if (iq6Var.getSelectedTab() != iq6Var.z0.getFirstTabId()) {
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
        float M = pm.M(72.0f) + this.mSystemInsets.d;
        this.N.setTranslationY((M * f) + (-i));
        float f2 = 1.0f - f;
        this.N.setAlpha(f2);
        jn6 jn6Var = this.N;
        int i3 = 4;
        if (f < 1.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        jn6Var.setVisibility(i2);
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
        iq6 iq6Var = this.V;
        if (iq6Var != null && this.simpleActionBar != null) {
            int closestTab = iq6Var.getClosestTab();
            if (this.a != 3 || closestTab == 8) {
                int[] iArr = this.b.c;
                boolean z3 = rf6.a0;
                boolean z4 = true;
                if (closestTab != 8 && closestTab != 9) {
                    if (closestTab == 11) {
                        l0(rf6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                        return;
                    } else if (closestTab >= 0) {
                        if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                            if (closestTab == 0) {
                                if (this.V.getPhotosVideosTypeFilter() == 1) {
                                    l0(rf6.G(iArr[6], "Photos", new Object[0]));
                                    return;
                                } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                                    l0(rf6.G(iArr[7], "Videos", new Object[0]));
                                    return;
                                } else {
                                    l0(rf6.G(iArr[0], "Media", new Object[0]));
                                    return;
                                }
                            } else if (closestTab == 1) {
                                l0(rf6.G(iArr[1], "Files", new Object[0]));
                                return;
                            } else if (closestTab == 2) {
                                l0(rf6.G(iArr[2], "Voice", new Object[0]));
                                return;
                            } else if (closestTab == 3) {
                                l0(rf6.G(iArr[3], "Links", new Object[0]));
                                return;
                            } else if (closestTab == 4) {
                                l0(rf6.G(iArr[4], "MusicFiles", new Object[0]));
                                return;
                            } else if (closestTab == 5) {
                                l0(rf6.G(iArr[5], "GIFs", new Object[0]));
                                return;
                            } else if (closestTab == 15 && (i = iArr[8]) >= 0) {
                                l0(rf6.G(i, "ProfilePollsCount", new Object[0]));
                                return;
                            } else if (closestTab == 10) {
                                hf7 N0 = gg7.w1(this.currentAccount).N0(this.e);
                                if (N0 == null) {
                                    size2 = 0;
                                } else {
                                    size2 = N0.b.size() + N0.c;
                                }
                                l0(rf6.G(size2, "Channels", new Object[0]));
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
                int Y = this.V.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        l0(rf6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    if (Y > 0) {
                        str2 = rf6.G(Y, "ProfileMyStoriesCount", new Object[0]);
                    } else {
                        str2 = null;
                    }
                    l0(str2);
                } else {
                    if (Y > 0) {
                        str = rf6.G(Y, "ProfileStoriesArchiveCount", new Object[0]);
                    } else {
                        str = null;
                    }
                    l0(str);
                }
                n0(true);
                woa woaVar = this.s;
                if (woaVar != null) {
                    if (Y > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    woaVar.Z(z2, true);
                }
                k61 k61Var = this.R;
                if (k61Var != null) {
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
                        k61Var.i(rf6.G(size, "ArchiveStories", new Object[0]), z, true);
                    } else {
                        k61Var.i(rf6.M0(2131745438, null), z, true);
                    }
                    this.Y = closestTab;
                }
                c8 c8Var5 = this.K;
                if (c8Var5 != null) {
                    if (Y <= 0) {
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
        s8d s8dVar;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            int i2 = 2131746165;
            if (i == 2) {
                str = rf6.M0(2131746165, null);
            } else if (i == 1) {
                iq6 iq6Var = this.V;
                if (iq6Var != null && iq6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                if (!z2) {
                    i2 = 2131746186;
                }
                str = rf6.M0(i2, null);
            } else {
                if (this.f != 0 && this.e == getUserConfig().e()) {
                    j = this.f;
                } else {
                    j = this.e;
                }
                if (j == 2666000) {
                    str = rf6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = rf6.M0(2131747904, null);
                } else if (nth.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    if (c1 != null) {
                        s8dVar = getMessagesController().b2(Long.valueOf(c1.user_id));
                    } else {
                        s8dVar = null;
                    }
                    if (s8dVar != null) {
                        str = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                    }
                    str = null;
                } else if (nth.D(j)) {
                    s8d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.self) {
                            str = rf6.M0(2131745430, null);
                        } else {
                            str = uv2.m(0, b2.first_name, b2.last_name);
                        }
                    }
                    str = null;
                } else {
                    iqb O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = rf6.M0(2131744938, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        poa poaVar = this.simpleActionBar;
        if (z) {
            poaVar.getClass();
            t43 t43Var = t43.h;
            if (!poaVar.N()) {
                poaVar.setTitle(str2);
                return;
            } else {
                poaVar.c.f(str2, z3, 320L, t43Var);
                return;
            }
        }
        poaVar.setTitle(str2);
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
            iq6 iq6Var = this.V;
            if (iq6Var.r1) {
                if (z) {
                    iq6Var.E(false);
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
        getNotificationCenter().b(this, ws7.G0);
        getNotificationCenter().b(this, ws7.o5);
        getNotificationCenter().b(this, ws7.c3);
        if (nth.D(this.e) && this.f == 0) {
            s8d b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (iif.D(b2)) {
                getMessagesController().r3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        nla nlaVar = this.b;
        if (nlaVar == null) {
            nlaVar = new nla(this);
            this.b = nlaVar;
        }
        nlaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.G0);
        getNotificationCenter().n(this, ws7.o5);
        getNotificationCenter().n(this, ws7.c3);
        kd7 kd7Var = this.U;
        if (kd7Var != null) {
            this.U = null;
            pm.h3(kd7Var);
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
