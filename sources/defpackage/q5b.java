package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class q5b extends e implements hq7 {
    public boolean A0;
    public boolean B0;
    public d5b C0;
    public s9b D0;
    public c5b E;
    public int E0;
    public c5b F;
    public final mqa F0;
    public c5b G;
    public nca G0;
    public m5b H;
    public PorterDuffColorFilter H0;
    public c5b I;
    public int I0;
    public c5b J;
    public c5b K;
    public c5b L;
    public c5b M;
    public c5b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public m82 S;
    public q4b T;
    public e76 U;
    public final iq V;
    public s59 W;
    public v4b X;
    public r4b Y;
    public p5b Z;
    public TLRPC.ChatFull a;
    public of0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public c5b d;
    public final boolean d0;
    public c5b e;
    public final boolean e0;
    public l5b f;
    public long f0;
    public long g0;
    public c5b h;
    public final id[] h0;
    public o4b i0;
    public vg1 j0;
    public kj1 k0;
    public View l0;
    public FrameLayout m0;
    public c5b n;
    public fm0 n0;
    public final boolean o0;
    public ql6 p0;
    public FrameLayout q0;
    public c5b r;
    public m15[] r0;
    public c5b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public c5b w;
    public final ArrayList w0;
    public c5b x;
    public final ArrayList x0;
    public c5b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public q5b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new iq(50);
        this.h0 = new id[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new mqa(this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.c0 = bundle.getBoolean("is_megagroup", false);
        this.d0 = bundle.getBoolean("start_from_boosts", false);
        this.e0 = bundle.getBoolean("start_from_monetization", false);
        this.o0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().N0(j);
    }

    public static e d0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull N0 = ef7.s1(wec.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new q5b(bundle);
        }
        return new lo0(-chat.id);
    }

    public static qk1 e0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new qk1(jSONObject);
        }
        if (i == 1) {
            return new qk1(jSONObject);
        }
        if (i == 2) {
            ?? qk1Var = new qk1(jSONObject);
            int length = ((pk1) qk1Var.d.get(0)).a.length;
            int size = qk1Var.d.size();
            qk1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = qk1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = qk1Var.l;
                        jArr2[i2] = jArr2[i2] + ((pk1) qk1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    qk1Var.m = new ao4(jArr);
                    return qk1Var;
                }
            }
        } else if (i == 4) {
            ?? qk1Var2 = new qk1(jSONObject);
            if (z) {
                long[] jArr3 = new long[qk1Var2.d.size()];
                int[] iArr = new int[qk1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < qk1Var2.d.size(); i4++) {
                    int length2 = qk1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((pk1) qk1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < qk1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > qk1Var2.a.length / 2.0f) {
                        arrayList.add((pk1) qk1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    qk1Var2.d.remove((pk1) obj);
                }
            }
            int length3 = ((pk1) qk1Var2.d.get(0)).a.length;
            int size3 = qk1Var2.d.size();
            qk1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = qk1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = qk1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((pk1) qk1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new ao4(jArr4);
                    return qk1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static c5b f0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        c5b c5bVar = new c5b(str, i);
        c5bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                qk1 e0 = e0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                c5bVar.d = e0;
                if (e0 != null) {
                    e0.h = statsGraph.rate;
                }
                c5bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (e0 == null || (jArr2 = e0.a) == null || jArr2.length < 2) {
                    c5bVar.l = true;
                }
                if (i == 4 && e0 != null && (jArr = e0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    c5bVar.e = new cua(e0, j);
                    c5bVar.c = j;
                    return c5bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            c5bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return c5bVar;
    }

    public static void m0(c5b c5bVar, ArrayList arrayList, wsb wsbVar) {
        qk1 qk1Var;
        int i;
        if (c5bVar != null && (qk1Var = c5bVar.d) != null) {
            ArrayList arrayList2 = qk1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                pk1 pk1Var = (pk1) obj;
                int i3 = pk1Var.g;
                if (i3 >= 0) {
                    if (!xrb.d1(i3)) {
                        int i4 = pk1Var.g;
                        if (xrb.I == xrb.J) {
                            i = pk1Var.i;
                        } else {
                            i = pk1Var.h;
                        }
                        xrb.y1(i4, i, false);
                        xrb.hm[pk1Var.g] = pk1Var.h;
                    }
                    arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, wsbVar, pk1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.p7));
        hashSet.add(Integer.valueOf(xrb.v6));
        hashSet.add(Integer.valueOf(xrb.u6));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.ik));
        hashSet.add(Integer.valueOf(xrb.x6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.h5));
        hashSet.add(Integer.valueOf(xrb.Uj));
        hashSet.add(Integer.valueOf(xrb.Tj));
        hashSet.add(Integer.valueOf(xrb.Sj));
        hashSet.add(Integer.valueOf(xrb.Rj));
        hashSet.add(Integer.valueOf(xrb.Qj));
        hashSet.add(Integer.valueOf(xrb.Pj));
        hashSet.add(Integer.valueOf(xrb.j5));
        hashSet.add(Integer.valueOf(xrb.A6));
    }

    public final void b0() {
        p5b p5bVar = this.Z;
        if (p5bVar != null) {
            p5bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof b5b) {
                ((b5b) childAt).b.u0.d(false, true);
            }
        }
    }

    public final void c0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = hl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            s0();
        }
        if (this.c) {
            i = hl.M(72.0f);
        } else {
            i = 0;
        }
        hl.w3(this.S.e, 0, ((a.getCurrentActionBarHeight() - hl.M(42.0f)) / 2) + this.mSystemInsets.b, hl.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        q4b q4bVar = this.T;
        if (q4bVar != null) {
            os5 os5Var = this.mSystemInsets;
            eg0.g(q4bVar, os5Var.b, os5Var.d, currentActionBarHeight, i);
        }
        vg1 vg1Var = this.j0;
        if (vg1Var != null) {
            ra9 ra9Var = vg1Var.G;
            os5 os5Var2 = this.mSystemInsets;
            eg0.g(ra9Var, os5Var2.b, os5Var2.d, currentActionBarHeight, i);
        }
        kj1 kj1Var = this.k0;
        if (kj1Var != null) {
            os5 os5Var3 = this.mSystemInsets;
            int i2 = os5Var3.b;
            int i3 = os5Var3.d;
            kj1Var.U0 = i2;
            kj1Var.V0 = i3;
            kj1Var.W0 = i;
            int y = b00.y(48.0f, i2, -hl.M(8.0f));
            int y2 = b00.y(48.0f, i3, -hl.M(8.0f));
            odc odcVar = kj1Var.X0;
            hl.w3(odcVar, 0, y, 0, y2);
            odcVar.setPadding(odcVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, odcVar.getPaddingRight(), (i3 + i) - y2);
            kj1Var.A(-y, -y2);
            kj1Var.C();
            kj1Var.requestLayout();
            kj1Var.invalidate();
        }
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        boolean z2;
        FrameLayout frameLayout;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        q5b q5bVar = this;
        q5bVar.setHasOwnBackground(true);
        q5bVar.a0 = new of0((trb) null);
        ef7 s1 = ef7.s1(q5bVar.currentAccount);
        long j = q5bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = ef7.s1(q5bVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = gd2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(m15.c(context, q5bVar.resourceProvider, l15.K, 2131744541));
        }
        arrayList.add(m15.c(context, q5bVar.resourceProvider, l15.Q, 2131753148));
        if (z2) {
            arrayList.add(m15.c(context, q5bVar.resourceProvider, l15.R, 2131748153));
        }
        q5bVar.r0 = (m15[]) arrayList.toArray(new m15[0]);
        ql6 ql6Var = new ql6(context, q5bVar.resourceProvider);
        q5bVar.p0 = ql6Var;
        ql6Var.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        q5bVar.p0.setMaxWidth(hl.M(344.0f));
        q5bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        q5bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new x00((byte) 1));
        q5bVar.q0.addView(q5bVar.p0, rwe.e(-1, 72, 81));
        q5bVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            m15[] m15VarArr = q5bVar.r0;
            if (i3 >= m15VarArr.length) {
                break;
            }
            m15 m15Var = m15VarArr[i3];
            m15Var.setOnClickListener(new w0(q5bVar, i3, (byte) 26));
            q5bVar.p0.addView(q5bVar.r0[i3]);
            q5bVar.p0.j(m15Var, true, false);
            i3++;
        }
        q5bVar.i0 = new o4b(q5bVar, q5bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            vg1 vg1Var = new vg1(q5bVar, -j, q5bVar.getResourceProvider());
            q5bVar.j0 = vg1Var;
            vg1Var.G.setCaptureSectionsDecoratorAllowed(true);
            q5bVar.glassEngine.b(q5bVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = q5bVar.getParentActivity();
            int i4 = q5bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            trb resourceProvider = q5bVar.getResourceProvider();
            n05 n05Var = q5bVar.glassEngine;
            if (gd2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            kj1 kj1Var = new kj1(parentActivity, q5bVar, i4, j2, resourceProvider, n05Var, z4, N0.can_view_stars_revenue);
            q5bVar = q5bVar;
            q5bVar.k0 = kj1Var;
            kj1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        q5bVar.i0.setAdapter(new p4b(q5bVar, z5, R, z2, frameLayout4));
        boolean z6 = q5bVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        q5bVar.c = z3;
        if (z3) {
            if (q5bVar.d0) {
                q5bVar.i0.setPosition(z5 ? 1 : 0);
            } else if (q5bVar.e0) {
                o4b o4bVar = q5bVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                o4bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        q5bVar.o0(q5bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(q5bVar.getParentActivity());
        frameLayout5.addView(q5bVar.i0, rwe.g());
        View view = new View(context);
        q5bVar.l0 = view;
        frameLayout5.addView(view, rwe.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        q5bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(q5bVar.m0, rwe.g());
        frameLayout5.addView(q5bVar.simpleActionBar);
        if (q5bVar.c) {
            q5bVar.setBulletinDelegate(new oy((byte) 12));
            q5bVar.q0.setBackground(q5bVar.getBaseSimpleGlass().b(q5bVar.q0));
            frameLayout5.addView(q5bVar.q0, rwe.e(i, -2, 80));
        }
        q5bVar.fragmentView = frameLayout5;
        q4b q4bVar = new q4b(q5bVar, context);
        q5bVar.T = q4bVar;
        q4bVar.setCaptureSectionsDecoratorAllowed(true);
        q5bVar.T.setSections(true);
        q5bVar.T.setClipToPadding(false);
        q5bVar.glassEngine.b(q5bVar.T);
        q5bVar.T.u1();
        LinearLayout linearLayout = new LinearLayout(context);
        q5bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        q5bVar.W = imageView;
        imageView.setAutoRepeat(true);
        q5bVar.W.f(2131624225, 120, 120, null);
        q5bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        int i5 = xrb.Fj;
        vsb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(xd6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = xrb.Gj;
        vsb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(xd6.M0(2131748522, null));
        textView2.setGravity(1);
        q5bVar.b0.addView(q5bVar.W, rwe.t(120, 120, 1, 0, 0, 0, 20));
        q5bVar.b0.addView(textView, rwe.t(-2, -2, 1, 0, 0, 0, 10));
        q5bVar.b0.addView(textView2, rwe.r(-2, -2, 1));
        frameLayout4.addView(q5bVar.b0, rwe.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        v4b v4bVar = q5bVar.X;
        if (v4bVar == null) {
            v4bVar = new v4b(q5bVar);
            q5bVar.X = v4bVar;
        }
        q5bVar.T.setAdapter(v4bVar);
        e76 e76Var = new e76();
        q5bVar.U = e76Var;
        q5bVar.T.setLayoutManager(e76Var);
        q5bVar.Y = new lc3();
        q5bVar.T.setItemAnimator(null);
        q5bVar.T.j(new jc8(q5bVar, (byte) 29));
        q5bVar.T.setOnItemClickListener(new h79(q5bVar, (byte) 15));
        q5bVar.T.setOnItemLongClickListener(new n4b(q5bVar));
        frameLayout4.addView(q5bVar.T);
        q5bVar.S = new m82(context, null, false, null);
        TLRPC.Chat M02 = q5bVar.getMessagesController().M0(Long.valueOf(j));
        q5bVar.S.setChatAvatar(M02);
        q5bVar.simpleActionBar.setBackButtonDrawable(new gd0(false));
        cpa cpaVar = q5bVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        cpaVar.setTitle(str);
        q5bVar.simpleActionBar.setActionBarMenuOnItemClick(new fr8(q5bVar, (byte) 17));
        q5bVar.S.i(xrb.w0(null, i5, false), xrb.w0(null, i6, false));
        boolean z7 = q5bVar.B0;
        mqa mqaVar = q5bVar.F0;
        if (z7) {
            q5bVar.b0.setAlpha(0.0f);
            hl.e3(mqaVar, 500L);
            q5bVar.b0.setVisibility(0);
            q5bVar.T.setVisibility(8);
        } else {
            hl.r(mqaVar);
            q5bVar.b0.setVisibility(8);
            q5bVar.T.setVisibility(0);
        }
        jl0 c = q5bVar.getBaseSimpleGlass().c.c(q5bVar.p0, cyd.g(q5bVar.resourceProvider), false);
        tn8.r(c, hl.M(28.0f), 7.666f);
        q5bVar.p0.setBackground(c);
        q5bVar.glassEngine.c(q5bVar.i0);
        eg0 baseSimpleGlass = q5bVar.getBaseSimpleGlass();
        o4b o4bVar2 = q5bVar.i0;
        cpa cpaVar2 = q5bVar.simpleActionBar;
        trb trbVar = q5bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = o4bVar2;
        baseSimpleGlass.a.c(o4bVar2);
        baseSimpleGlass.j(frameLayout5, cpaVar2, trbVar);
        q5bVar.n0 = new fm0(0, new n4b(q5bVar), v43.h, 380L, false);
        kj1 kj1Var2 = q5bVar.k0;
        if (kj1Var2 != null) {
            eg0 baseSimpleGlass2 = q5bVar.getBaseSimpleGlass();
            View view2 = kj1Var2.a1.d;
            jl0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(cyd.l(kj1Var2.n0));
            c2.r(hl.M(9.66f));
            c2.s(hl.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = q5bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            hl.C2(transactionTabs);
            q5bVar.m0.addView(transactionTabs, layoutParams);
            q5bVar.k0.setTabsPinnedChangedListener(new lqa(q5bVar, (byte) 17));
            q5bVar.n0.a(q5bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gs1(q5bVar, (byte) 6));
        q5bVar.getBaseSimpleGlass().o = new wh3(q5bVar, frameLayout5, new kd(frameLayout5, (byte) 2), (byte) 1);
        q5bVar.getBaseSimpleGlass().n = null;
        q5bVar.simpleActionBar.setBackground(null);
        q5bVar.l0.setBackground(q5bVar.getBaseSimpleGlass().a(q5bVar.l0));
        hl.C2(q5bVar.S.e);
        frameLayout5.addView(q5bVar.S.e, rwe.e(42, 42, 53));
        q5bVar.c0();
        q5bVar.fragmentView.setBackgroundColor(q5bVar.getThemedColor(xrb.a7));
        q5bVar.C0 = new d5b(q5bVar.X, q5bVar.U);
        return q5bVar.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == lq7.A5) {
            if (((s9b) objArr[0]) == this.D0) {
                l0();
                q0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == lq7.W2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) dp1.m(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof n92) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) dp1.m(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) dp1.m(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof cv1) {
                        ym0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    ym0.f(eVar2, chat, false);
                }
            }
        } else if (i == lq7.C) {
            if (((Integer) objArr[10]).intValue() == this.classGuid) {
                ArrayList arrayList2 = (ArrayList) objArr[2];
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (true) {
                    arrayList = this.v0;
                    if (i4 >= size) {
                        break;
                    }
                    a77 a77Var = (a77) arrayList2.get(i4);
                    int i5 = this.t0.get(a77Var.e1(), -1);
                    if (i5 >= 0 && ((n5b) arrayList.get(i5)).b() == a77Var.e1()) {
                        if (a77Var.Z) {
                            arrayList3.add((n5b) arrayList.get(i5));
                        } else {
                            ((n5b) arrayList.get(i5)).b = a77Var;
                        }
                    }
                    i4++;
                }
                arrayList.removeAll(arrayList3);
                ArrayList arrayList4 = this.w0;
                arrayList4.clear();
                int size2 = arrayList.size();
                while (true) {
                    if (i3 >= size2) {
                        break;
                    }
                    n5b n5bVar = (n5b) arrayList.get(i3);
                    if (n5bVar.b == null) {
                        this.s0 = n5bVar.b();
                        break;
                    } else {
                        arrayList4.add(n5bVar);
                        i3++;
                    }
                }
                if (arrayList4.size() < 20) {
                    j0();
                }
                q0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                k0();
            }
        }
    }

    public final void g0(c5b[] c5bVarArr) {
        v4b v4bVar = this.X;
        if (v4bVar != null) {
            v4bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            hl.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new gs9(this, (byte) 20));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (c5b c5bVar : c5bVarArr) {
                if (c5bVar != null && c5bVar.d == null && c5bVar.f != null) {
                    c5bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new xo1(this, c5bVar, (byte) 1));
                }
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        c5b c5bVar;
        c5b c5bVar2;
        t00 t00Var = new t00(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new xsb(this.T, 0, new Class[]{sk1.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    c5bVar2 = this.d;
                } else if (i == 1) {
                    c5bVar2 = this.I;
                } else if (i == 2) {
                    c5bVar2 = this.J;
                } else if (i == 3) {
                    c5bVar2 = this.K;
                } else if (i == 4) {
                    c5bVar2 = this.L;
                } else {
                    c5bVar2 = this.M;
                }
                m0(c5bVar2, arrayList, t00Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    c5bVar = this.d;
                } else if (i == 1) {
                    c5bVar = this.h;
                } else if (i == 2) {
                    c5bVar = this.n;
                } else if (i == 3) {
                    c5bVar = this.r;
                } else if (i == 4) {
                    c5bVar = this.s;
                } else if (i == 5) {
                    c5bVar = this.w;
                } else if (i == 6) {
                    c5bVar = this.y;
                } else if (i == 7) {
                    c5bVar = this.e;
                } else if (i == 8) {
                    c5bVar = this.x;
                } else if (i == 9) {
                    c5bVar = this.E;
                } else if (i == 10) {
                    c5bVar = this.F;
                } else {
                    c5bVar = this.G;
                }
                m0(c5bVar, arrayList, t00Var);
                i++;
            }
        }
        return arrayList;
    }

    public final void h0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new a77(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().k1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        hl.d3(new k4b(this, arrayList, (byte) 1));
    }

    public final void i0(TLObject tLObject) {
        final q5b q5bVar;
        ?? r10;
        String str;
        String str2;
        float abs;
        boolean z;
        float abs2;
        boolean z2;
        float abs3;
        boolean z3;
        float abs4;
        boolean z4;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        float abs5;
        boolean z5;
        float abs6;
        boolean z6;
        float abs7;
        boolean z7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final c5b[] c5bVarArr = {f0(tL_broadcastStats.iv_interactions_graph, xd6.M0(2131749019, "IVInteractionsChartTitle"), 1, false), f0(tL_broadcastStats.followers_graph, xd6.M0(2131750562, "FollowersChartTitle"), 0, false), f0(tL_broadcastStats.top_hours_graph, xd6.M0(2131743679, "TopHoursChartTitle"), 0, false), f0(tL_broadcastStats.interactions_graph, xd6.M0(2131743174, "ViewsAndSharesChartTitle"), 1, false), f0(tL_broadcastStats.growth_graph, xd6.M0(2131749121, "GrowthChartTitle"), 0, false), f0(tL_broadcastStats.views_by_source_graph, xd6.M0(2131743173, "ViewsBySourceChartTitle"), 2, false), f0(tL_broadcastStats.new_followers_by_source_graph, xd6.M0(2131748020, "NewFollowersBySourceChartTitle"), 2, false), f0(tL_broadcastStats.languages_graph, xd6.M0(2131748787, "LanguagesChartTitle"), 4, true), f0(tL_broadcastStats.mute_graph, xd6.M0(2131747639, "NotificationsChartTitle"), 0, false), f0(tL_broadcastStats.reactions_by_emotion_graph, xd6.M0(2131746104, "ReactionsByEmotionChartTitle"), 2, false), f0(tL_broadcastStats.story_interactions_graph, xd6.M0(2131744305, "StoryInteractionsChartTitle"), 1, false), f0(tL_broadcastStats.story_reactions_by_emotion_graph, xd6.M0(2131744150, "StoryReactionsByEmotionChartTitle"), 2, false)};
            c5b c5bVar = c5bVarArr[2];
            if (c5bVar != null) {
                c5bVar.n = true;
            }
            ?? obj = new Object();
            a3d a = l5b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = xd6.M0(2131746097, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.c;
            obj.r = ((Boolean) a.d).booleanValue();
            obj.s = ((Boolean) a.e).booleanValue();
            a3d a2 = l5b.a(tL_broadcastStats.reactions_per_story);
            obj.t = xd6.M0(2131746096, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.c;
            obj.w = ((Boolean) a2.d).booleanValue();
            obj.x = ((Boolean) a2.e).booleanValue();
            a3d a3 = l5b.a(tL_broadcastStats.views_per_story);
            obj.y = xd6.M0(2131743171, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.c;
            obj.B = ((Boolean) a3.d).booleanValue();
            obj.C = ((Boolean) a3.e).booleanValue();
            a3d a4 = l5b.a(tL_broadcastStats.shares_per_story);
            obj.D = xd6.M0(2131745117, "SharesPerStory");
            obj.E = (String) a4.b;
            obj.F = (String) a4.c;
            obj.G = ((Boolean) a4.d).booleanValue();
            obj.H = ((Boolean) a4.e).booleanValue();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev = tL_broadcastStats.followers;
            String str15 = "TopHoursChartTitle";
            double d = tL_statsAbsValueAndPrev.current;
            double d2 = tL_statsAbsValueAndPrev.previous;
            int i2 = (int) (d - d2);
            if (d2 == 0.0d) {
                abs5 = 0.0f;
            } else {
                abs5 = Math.abs((i2 / ((float) d2)) * 100.0f);
            }
            obj.a = xd6.M0(2131750562, "FollowersChartTitle");
            obj.b = hl.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + hl.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + hl.p0(i2, 0), Float.valueOf(abs5), "%");
                }
            } else {
                obj.c = "";
            }
            if (i2 >= 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            obj.d = z5;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev2 = tL_broadcastStats.shares_per_post;
            double d3 = tL_statsAbsValueAndPrev2.current;
            double d4 = tL_statsAbsValueAndPrev2.previous;
            int i4 = (int) (d3 - d4);
            if (d4 == 0.0d) {
                abs6 = 0.0f;
            } else {
                abs6 = Math.abs((i4 / ((float) d4)) * 100.0f);
            }
            obj.i = xd6.M0(2131745118, "SharesPerPost");
            obj.j = hl.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + hl.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + hl.p0(i4, 0), Float.valueOf(abs6), "%");
                }
            } else {
                obj.k = "";
            }
            if (i4 >= 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            obj.l = z6;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev3 = tL_broadcastStats.views_per_post;
            double d5 = tL_statsAbsValueAndPrev3.current;
            double d6 = tL_statsAbsValueAndPrev3.previous;
            int i6 = (int) (d5 - d6);
            if (d6 == 0.0d) {
                abs7 = 0.0f;
            } else {
                abs7 = Math.abs((i6 / ((float) d6)) * 100.0f);
            }
            obj.e = xd6.M0(2131743172, "ViewsPerPost");
            obj.f = hl.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + hl.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + hl.p0(i6, 0), Float.valueOf(abs7), "%");
                }
            } else {
                obj.g = "";
            }
            if (i6 >= 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            obj.h = z7;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tL_broadcastStats.enabled_notifications;
            float f = (float) ((tL_statsPercentValue.part / tL_statsPercentValue.total) * 100.0d);
            obj.m = xd6.M0(2131751100, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = dp1.n(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            q5bVar = this;
            q5bVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            q5bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            q5bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = q5bVar.v0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<TL_stats.PostInteractionCounters> arrayList5 = tL_broadcastStats.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                TL_stats.PostInteractionCounters postInteractionCounters = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<TL_stats.PostInteractionCounters> arrayList6 = arrayList5;
                TL_stats.PostInteractionCounters postInteractionCounters2 = postInteractionCounters;
                int i13 = size;
                ?? obj2 = new Object();
                obj2.a = postInteractionCounters2;
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersMessage) {
                    arrayList3.add(obj2);
                    str8 = str15;
                    q5bVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    q5bVar.x0.add(obj2);
                    q5bVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            hl.d3(new k4b(q5bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((n5b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                uh7 messagesStorage = q5bVar.getMessagesStorage();
                int i14 = q5bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.c(new ng7(messagesStorage, nwb.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -q5bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            hl.d3(new Runnable(q5bVar) {
                public final q5b b;

                {
                    this.b = q5bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    c5b[] c5bVarArr2 = c5bVarArr;
                    q5b q5bVar2 = this.b;
                    q5bVar2.getClass();
                    switch (b2) {
                        case 0:
                            q5bVar2.r = c5bVarArr2[0];
                            q5bVar2.h = c5bVarArr2[1];
                            q5bVar2.e = c5bVarArr2[2];
                            q5bVar2.n = c5bVarArr2[3];
                            q5bVar2.d = c5bVarArr2[4];
                            q5bVar2.s = c5bVarArr2[5];
                            q5bVar2.w = c5bVarArr2[6];
                            q5bVar2.x = c5bVarArr2[7];
                            q5bVar2.y = c5bVarArr2[8];
                            q5bVar2.E = c5bVarArr2[9];
                            q5bVar2.F = c5bVarArr2[10];
                            q5bVar2.G = c5bVarArr2[11];
                            q5bVar2.g0(c5bVarArr2);
                            return;
                        default:
                            q5bVar2.d = c5bVarArr2[0];
                            q5bVar2.I = c5bVarArr2[1];
                            q5bVar2.J = c5bVarArr2[2];
                            q5bVar2.K = c5bVarArr2[3];
                            q5bVar2.L = c5bVarArr2[4];
                            q5bVar2.M = c5bVarArr2[5];
                            q5bVar2.e = c5bVarArr2[6];
                            q5bVar2.N = c5bVarArr2[7];
                            q5bVar2.g0(c5bVarArr2);
                            return;
                    }
                }
            });
        } else {
            q5bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            c5b f0 = f0(tL_megagroupStats.growth_graph, xd6.M0(2131749121, "GrowthChartTitle"), r10, r10);
            c5b f02 = f0(tL_megagroupStats.members_graph, xd6.M0(2131749173, "GroupMembersChartTitle"), r10, r10);
            c5b f03 = f0(tL_megagroupStats.new_members_by_source_graph, xd6.M0(2131748017, "NewMembersBySourceChartTitle"), 2, r10);
            c5b f04 = f0(tL_megagroupStats.languages_graph, xd6.M0(2131748364, "MembersLanguageChartTitle"), 4, true);
            c5b f05 = f0(tL_megagroupStats.messages_graph, xd6.M0(2131748208, "MessagesChartTitle"), 2, r10);
            c5b f06 = f0(tL_megagroupStats.actions_graph, xd6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            c5b f07 = f0(tL_megagroupStats.top_hours_graph, xd6.M0(2131743679, str), r10, r10);
            c5b f08 = f0(tL_megagroupStats.weekdays_graph, xd6.M0(2131743680, "TopDaysOfWeekChartTitle"), 4, r10);
            final c5b[] c5bVarArr2 = new c5b[8];
            c5bVarArr2[r10] = f0;
            c5bVarArr2[1] = f02;
            c5bVarArr2[2] = f03;
            c5bVarArr2[3] = f04;
            c5bVarArr2[4] = f05;
            c5bVarArr2[5] = f06;
            c5bVarArr2[6] = f07;
            c5bVarArr2[7] = f08;
            c5b c5bVar2 = c5bVarArr2[6];
            if (c5bVar2 != null) {
                c5bVar2.n = true;
            }
            c5b c5bVar3 = c5bVarArr2[7];
            if (c5bVar3 != null) {
                c5bVar3.o = true;
            }
            ?? obj3 = new Object();
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev4 = tL_megagroupStats.members;
            double d7 = tL_statsAbsValueAndPrev4.current;
            double d8 = tL_statsAbsValueAndPrev4.previous;
            int i15 = (int) (d7 - d8);
            if (d8 == 0.0d) {
                abs = 0.0f;
            } else {
                abs = Math.abs((i15 / ((float) d8)) * 100.0f);
            }
            obj3.a = xd6.M0(2131748363, "MembersOverviewTitle");
            obj3.b = hl.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + hl.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + hl.p0(i15, 0), Float.valueOf(abs), "%");
                }
            } else {
                obj3.c = "";
            }
            if (i15 >= 0) {
                z = true;
            } else {
                z = false;
            }
            obj3.d = z;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev5 = tL_megagroupStats.viewers;
            double d9 = tL_statsAbsValueAndPrev5.current;
            double d10 = tL_statsAbsValueAndPrev5.previous;
            int i17 = (int) (d9 - d10);
            if (d10 == 0.0d) {
                abs2 = 0.0f;
            } else {
                abs2 = Math.abs((i17 / ((float) d10)) * 100.0f);
            }
            obj3.i = xd6.M0(2131743176, "ViewingMembers");
            obj3.j = hl.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + hl.p0(i17, 0);
            } else {
                obj3.k = "";
            }
            if (i17 >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            obj3.l = z2;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev6 = tL_megagroupStats.posters;
            double d11 = tL_statsAbsValueAndPrev6.current;
            double d12 = tL_statsAbsValueAndPrev6.previous;
            int i18 = (int) (d11 - d12);
            if (d12 == 0.0d) {
                abs3 = 0.0f;
            } else {
                abs3 = Math.abs((i18 / ((float) d12)) * 100.0f);
            }
            obj3.m = xd6.M0(2131746788, "PostingMembers");
            obj3.n = hl.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + hl.p0(i18, 0);
            } else {
                obj3.o = "";
            }
            if (i18 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj3.p = z3;
            TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev7 = tL_megagroupStats.messages;
            double d13 = tL_statsAbsValueAndPrev7.current;
            double d14 = tL_statsAbsValueAndPrev7.previous;
            int i19 = (int) (d13 - d14);
            if (d14 == 0.0d) {
                abs4 = 0.0f;
            } else {
                abs4 = Math.abs((i19 / ((float) d14)) * 100.0f);
            }
            obj3.e = xd6.M0(2131748199, "MessagesOverview");
            obj3.f = hl.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + hl.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            q5bVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            q5bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            q5bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = q5bVar.O;
                    arrayList2 = q5bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = j5b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(xd6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.a0("CharactersPerMessage", null, 2131752211, xd6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    obj4.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(obj4);
                    }
                    arrayList.add(obj4);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopAdmin> arrayList9 = tL_megagroupStats.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < tL_megagroupStats.top_admins.size(); i23++) {
                    TL_stats.TL_statsGroupTopAdmin tL_statsGroupTopAdmin = tL_megagroupStats.top_admins.get(i23);
                    ArrayList<TLRPC.User> arrayList10 = tL_megagroupStats.users;
                    ?? obj5 = new Object();
                    obj5.a = j5b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(xd6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(xd6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(xd6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    q5bVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = j5b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = xd6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    q5bVar.Q.add(obj6);
                }
            }
            hl.d3(new Runnable(q5bVar) {
                public final q5b b;

                {
                    this.b = q5bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    c5b[] c5bVarArr22 = c5bVarArr2;
                    q5b q5bVar2 = this.b;
                    q5bVar2.getClass();
                    switch (b2) {
                        case 0:
                            q5bVar2.r = c5bVarArr22[0];
                            q5bVar2.h = c5bVarArr22[1];
                            q5bVar2.e = c5bVarArr22[2];
                            q5bVar2.n = c5bVarArr22[3];
                            q5bVar2.d = c5bVarArr22[4];
                            q5bVar2.s = c5bVarArr22[5];
                            q5bVar2.w = c5bVarArr22[6];
                            q5bVar2.x = c5bVarArr22[7];
                            q5bVar2.y = c5bVarArr22[8];
                            q5bVar2.E = c5bVarArr22[9];
                            q5bVar2.F = c5bVarArr22[10];
                            q5bVar2.G = c5bVarArr22[11];
                            q5bVar2.g0(c5bVarArr22);
                            return;
                        default:
                            q5bVar2.d = c5bVarArr22[0];
                            q5bVar2.I = c5bVarArr22[1];
                            q5bVar2.J = c5bVarArr22[2];
                            q5bVar2.K = c5bVarArr22[3];
                            q5bVar2.L = c5bVarArr22[4];
                            q5bVar2.M = c5bVarArr22[5];
                            q5bVar2.e = c5bVarArr22[6];
                            q5bVar2.N = c5bVarArr22[7];
                            q5bVar2.g0(c5bVarArr22);
                            return;
                    }
                }
            });
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (fn2.h(xrb.w0(null, xrb.d6, false)) <= 0.699999988079071d) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        o4b o4bVar;
        if (motionEvent != null && this.k0 != null && (o4bVar = this.i0) != null) {
            View currentView = o4bVar.getCurrentView();
            kj1 kj1Var = this.k0;
            if (currentView == kj1Var && kj1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        o4b o4bVar2 = this.i0;
        if (o4bVar2 != null && (o4bVar2.b != 0 || o4bVar2.c != 1.0f)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0() {
        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
        tL_channels_getMessages.id = new ArrayList<>();
        ArrayList arrayList = this.v0;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = this.t0.get(this.s0); i2 < size; i2++) {
            if (((n5b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((n5b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = ef7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new j4b(this, (byte) 0));
    }

    public final void k0() {
        TL_stats.TL_getBroadcastStats tL_getBroadcastStats;
        if (this.o0) {
            return;
        }
        boolean z = this.c0;
        long j = this.b;
        if (z) {
            TL_stats.TL_getMegagroupStats tL_getMegagroupStats = new TL_stats.TL_getMegagroupStats();
            tL_getMegagroupStats.channel = ef7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = ef7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new j4b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void l0() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.x0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            n5b n5bVar = (n5b) obj;
            a77 f = this.D0.f(n5bVar.b());
            if (f != null) {
                n5bVar.b = f;
                arrayList.add(n5bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void n0(View view) {
        if (view instanceof b5b) {
            return;
        }
        if ((view instanceof kga) && !this.T.f1()) {
            Drawable background = view.getBackground();
            if (background instanceof jn2) {
                jn2 jn2Var = (jn2) background;
                if ((jn2Var.a instanceof ColorDrawable) && jn2Var.b != null) {
                    int w0 = xrb.w0(null, xrb.b7, false);
                    if (this.H0 == null || this.I0 != w0) {
                        this.I0 = w0;
                        this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) jn2Var.a).setColor(xrb.w0(null, xrb.a7, false));
                    jn2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            jn2 jn2Var2 = new jn2(new ColorDrawable(xrb.w0(null, xrb.a7, false)), xrb.W0(org.telegram.messenger.a.b, 2131231235, xrb.b7), 0, 0);
            jn2Var2.x = true;
            view.setBackground(jn2Var2);
        } else if (view instanceof sk1) {
            ((sk1) view).a();
        }
    }

    public final void o0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            m15[] m15VarArr = this.r0;
            if (i2 < m15VarArr.length) {
                m15 m15Var = m15VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m15Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        nca ncaVar = this.G0;
        if (ncaVar != null) {
            ncaVar.a();
            this.G0 = null;
        }
        lq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nca ncaVar2 = new nca(notificationCenter, this);
        ncaVar2.b(lq7.C);
        ncaVar2.b(lq7.T);
        ncaVar2.b(lq7.W2);
        ncaVar2.b(lq7.A5);
        this.G0 = ncaVar2;
        z9b O1 = getMessagesController().O1();
        long j = this.b;
        s9b z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            k0();
        } else {
            ef7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        nca ncaVar = this.G0;
        if (ncaVar != null) {
            ncaVar.a();
            this.G0 = null;
        }
        id[] idVarArr = this.h0;
        id idVar = idVarArr[0];
        if (idVar != null) {
            idVar.dismiss();
            idVarArr[0] = null;
        }
        s9b s9bVar = this.D0;
        if (s9bVar != null) {
            s9bVar.z(this.E0);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m82 m82Var = this.S;
            if (m82Var != null) {
                m82Var.i(xrb.w0(null, xrb.Fj, false), xrb.w0(null, xrb.Gj, false));
            }
            r0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            m15 m15Var = this.r0[i];
            m15Var.K = max;
            m15Var.J = z;
            m15Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void q0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new fh((byte) 4))));
    }

    public final void r0() {
        q4b q4bVar;
        q4b q4bVar2;
        q4b q4bVar3;
        q4b q4bVar4;
        q4b q4bVar5 = this.T;
        if (q4bVar5 != null) {
            int childCount = q4bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                q4bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                n0(q4bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = q4bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                q4bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                n0(q4bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = q4bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                q4bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                n0(q4bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = q4bVar3.getAttachedScrapChildCount();
            while (true) {
                q4bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                n0(q4bVar4.P(i));
                i++;
            }
            q4bVar4.getRecycledViewPool().a();
        }
        of0 of0Var = this.a0;
        if (of0Var != null) {
            of0Var.b = true;
        }
    }

    public final void s0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5b.s0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
