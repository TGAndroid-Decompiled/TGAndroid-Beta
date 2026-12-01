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
public final class s6b extends e implements gr7 {
    public boolean A0;
    public boolean B0;
    public f6b C0;
    public tab D0;
    public e6b E;
    public int E0;
    public e6b F;
    public final woa F0;
    public e6b G;
    public oda G0;
    public o6b H;
    public PorterDuffColorFilter H0;
    public e6b I;
    public int I0;
    public e6b J;
    public e6b K;
    public e6b L;
    public e6b M;
    public e6b N;
    public final ArrayList O;
    public final ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public g92 S;
    public r5b T;
    public a86 U;
    public final hq V;
    public r69 W;
    public x5b X;
    public s5b Y;
    public r6b Z;
    public TLRPC.ChatFull a;
    public yf0 a0;
    public final long b;
    public LinearLayout b0;
    public boolean c;
    public final boolean c0;
    public e6b d;
    public final boolean d0;
    public e6b e;
    public final boolean e0;
    public n6b f;
    public long f0;
    public long g0;
    public e6b h;
    public final hd[] h0;
    public p5b i0;
    public hh1 j0;
    public wj1 k0;
    public View l0;
    public FrameLayout m0;
    public e6b n;
    public qm0 n0;
    public final boolean o0;
    public nm6 p0;
    public FrameLayout q0;
    public e6b r;
    public j25[] r0;
    public e6b s;
    public int s0;
    public final SparseIntArray t0;
    public final SparseIntArray u0;
    public final ArrayList v0;
    public e6b w;
    public final ArrayList w0;
    public e6b x;
    public final ArrayList x0;
    public e6b y;
    public final ArrayList y0;
    public final ArrayList z0;

    public s6b(Bundle bundle) {
        super(bundle);
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.V = new hq(50);
        this.h0 = new hd[1];
        this.s0 = -1;
        this.t0 = new SparseIntArray();
        this.u0 = new SparseIntArray();
        this.v0 = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.B0 = true;
        this.F0 = new woa(this, (byte) 4);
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
        TLRPC.ChatFull N0 = fg7.s1(yfc.t0).N0(chat.id);
        if (N0 != null && (N0.can_view_stats || N0.can_view_stars_revenue)) {
            return new s6b(bundle);
        }
        return new wo0(-chat.id);
    }

    public static cl1 e0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new cl1(jSONObject);
        }
        if (i == 1) {
            return new cl1(jSONObject);
        }
        if (i == 2) {
            ?? cl1Var = new cl1(jSONObject);
            int length = ((bl1) cl1Var.d.get(0)).a.length;
            int size = cl1Var.d.size();
            cl1Var.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = cl1Var.l;
                if (i2 < length) {
                    jArr[i2] = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        long[] jArr2 = cl1Var.l;
                        jArr2[i2] = jArr2[i2] + ((bl1) cl1Var.d.get(i3)).a[i2];
                    }
                    i2++;
                } else {
                    cl1Var.m = new jl4(jArr);
                    return cl1Var;
                }
            }
        } else if (i == 4) {
            ?? cl1Var2 = new cl1(jSONObject);
            if (z) {
                long[] jArr3 = new long[cl1Var2.d.size()];
                int[] iArr = new int[cl1Var2.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < cl1Var2.d.size(); i4++) {
                    int length2 = cl1Var2.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((bl1) cl1Var2.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < cl1Var2.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > cl1Var2.a.length / 2.0f) {
                        arrayList.add((bl1) cl1Var2.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    cl1Var2.d.remove((bl1) obj);
                }
            }
            int length3 = ((bl1) cl1Var2.d.get(0)).a.length;
            int size3 = cl1Var2.d.size();
            cl1Var2.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = cl1Var2.l;
                if (i8 < length3) {
                    jArr4[i8] = 0;
                    for (int i9 = 0; i9 < size3; i9++) {
                        long[] jArr5 = cl1Var2.l;
                        jArr5[i8] = jArr5[i8] + ((bl1) cl1Var2.d.get(i9)).a[i8];
                    }
                    i8++;
                } else {
                    new jl4(jArr4);
                    return cl1Var2;
                }
            }
        } else {
            return null;
        }
    }

    public static e6b f0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        e6b e6bVar = new e6b(str, i);
        e6bVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                cl1 e0 = e0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                e6bVar.d = e0;
                if (e0 != null) {
                    e0.h = statsGraph.rate;
                }
                e6bVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (e0 == null || (jArr2 = e0.a) == null || jArr2.length < 2) {
                    e6bVar.l = true;
                }
                if (i == 4 && e0 != null && (jArr = e0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    e6bVar.e = new dva(e0, j);
                    e6bVar.c = j;
                    return e6bVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            e6bVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return e6bVar;
    }

    public static void m0(e6b e6bVar, ArrayList arrayList, ytb ytbVar) {
        cl1 cl1Var;
        int i;
        if (e6bVar != null && (cl1Var = e6bVar.d) != null) {
            ArrayList arrayList2 = cl1Var.d;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                bl1 bl1Var = (bl1) obj;
                int i3 = bl1Var.g;
                if (i3 >= 0) {
                    if (!zsb.d1(i3)) {
                        int i4 = bl1Var.g;
                        if (zsb.I == zsb.J) {
                            i = bl1Var.i;
                        } else {
                            i = bl1Var.h;
                        }
                        zsb.y1(i4, i, false);
                        zsb.hm[bl1Var.g] = bl1Var.h;
                    }
                    arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, ytbVar, bl1Var.g));
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.p7));
        hashSet.add(Integer.valueOf(zsb.v6));
        hashSet.add(Integer.valueOf(zsb.u6));
        hashSet.add(Integer.valueOf(zsb.m6));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.ik));
        hashSet.add(Integer.valueOf(zsb.x6));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.h5));
        hashSet.add(Integer.valueOf(zsb.Uj));
        hashSet.add(Integer.valueOf(zsb.Tj));
        hashSet.add(Integer.valueOf(zsb.Sj));
        hashSet.add(Integer.valueOf(zsb.Rj));
        hashSet.add(Integer.valueOf(zsb.Qj));
        hashSet.add(Integer.valueOf(zsb.Pj));
        hashSet.add(Integer.valueOf(zsb.j5));
        hashSet.add(Integer.valueOf(zsb.A6));
    }

    public final void b0() {
        r6b r6bVar = this.Z;
        if (r6bVar != null) {
            r6bVar.b = true;
        }
        int childCount = this.T.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.T.getChildAt(i);
            if (childAt instanceof d6b) {
                ((d6b) childAt).b.u0.d(false, true);
            }
        }
    }

    public final void c0() {
        int i;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.l0 != null) {
            int M = gl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.l0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.l0.setLayoutParams(layoutParams);
            }
            s0();
        }
        if (this.c) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        gl.w3(this.S.e, 0, ((a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
        this.q0.setPadding(0, 0, 0, this.mSystemInsets.d);
        r5b r5bVar = this.T;
        if (r5bVar != null) {
            kt5 kt5Var = this.mSystemInsets;
            pg0.i(r5bVar, kt5Var.b, kt5Var.d, currentActionBarHeight, i);
        }
        hh1 hh1Var = this.j0;
        if (hh1Var != null) {
            qb9 qb9Var = hh1Var.G;
            kt5 kt5Var2 = this.mSystemInsets;
            pg0.i(qb9Var, kt5Var2.b, kt5Var2.d, currentActionBarHeight, i);
        }
        wj1 wj1Var = this.k0;
        if (wj1Var != null) {
            kt5 kt5Var3 = this.mSystemInsets;
            int i2 = kt5Var3.b;
            int i3 = kt5Var3.d;
            wj1Var.U0 = i2;
            wj1Var.V0 = i3;
            wj1Var.W0 = i;
            int y = m00.y(48.0f, i2, -gl.M(8.0f));
            int y2 = m00.y(48.0f, i3, -gl.M(8.0f));
            qec qecVar = wj1Var.X0;
            gl.w3(qecVar, 0, y, 0, y2);
            qecVar.setPadding(qecVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i2) - y, qecVar.getPaddingRight(), (i3 + i) - y2);
            wj1Var.A(-y, -y2);
            wj1Var.C();
            wj1Var.requestLayout();
            wj1Var.invalidate();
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
        s6b s6bVar = this;
        s6bVar.setHasOwnBackground(true);
        s6bVar.a0 = new yf0((vsb) null);
        fg7 s1 = fg7.s1(s6bVar.currentAccount);
        long j = s6bVar.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
        TLRPC.ChatFull N0 = fg7.s1(s6bVar.currentAccount).N0(j);
        if (N0 != null && N0.can_view_stats) {
            z = true;
        } else {
            z = false;
        }
        boolean R = ae2.R(M0);
        if (N0 != null && (N0.can_view_revenue || N0.can_view_stars_revenue)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList(3);
        if (z) {
            arrayList.add(j25.c(context, s6bVar.resourceProvider, i25.K, 2131744541));
        }
        arrayList.add(j25.c(context, s6bVar.resourceProvider, i25.Q, 2131753148));
        if (z2) {
            arrayList.add(j25.c(context, s6bVar.resourceProvider, i25.R, 2131748153));
        }
        s6bVar.r0 = (j25[]) arrayList.toArray(new j25[0]);
        nm6 nm6Var = new nm6(context, s6bVar.resourceProvider);
        s6bVar.p0 = nm6Var;
        nm6Var.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        s6bVar.p0.setMaxWidth(gl.M(344.0f));
        s6bVar.p0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        s6bVar.q0 = frameLayout2;
        frameLayout2.setOnClickListener(new i10((byte) 1));
        s6bVar.q0.addView(s6bVar.p0, rxe.e(-1, 72, 81));
        s6bVar.q0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            j25[] j25VarArr = s6bVar.r0;
            if (i3 >= j25VarArr.length) {
                break;
            }
            j25 j25Var = j25VarArr[i3];
            j25Var.setOnClickListener(new w0(s6bVar, i3, (byte) 26));
            s6bVar.p0.addView(s6bVar.r0[i3]);
            s6bVar.p0.j(j25Var, true, false);
            i3++;
        }
        s6bVar.i0 = new p5b(s6bVar, s6bVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            hh1 hh1Var = new hh1(s6bVar, -j, s6bVar.getResourceProvider());
            s6bVar.j0 = hh1Var;
            hh1Var.G.setCaptureSectionsDecoratorAllowed(true);
            s6bVar.glassEngine.b(s6bVar.j0.G);
        }
        if (z2) {
            Activity parentActivity = s6bVar.getParentActivity();
            int i4 = s6bVar.currentAccount;
            long j2 = -j;
            frameLayout = frameLayout3;
            vsb resourceProvider = s6bVar.getResourceProvider();
            j15 j15Var = s6bVar.glassEngine;
            if (ae2.V(M0) && N0.can_view_revenue) {
                z4 = true;
            } else {
                z4 = false;
            }
            i = -1;
            wj1 wj1Var = new wj1(parentActivity, s6bVar, i4, j2, resourceProvider, j15Var, z4, N0.can_view_stars_revenue);
            s6bVar = s6bVar;
            s6bVar.k0 = wj1Var;
            wj1Var.X0.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z5 = z;
        FrameLayout frameLayout4 = frameLayout;
        s6bVar.i0.setAdapter(new q5b(s6bVar, z5, R, z2, frameLayout4));
        boolean z6 = s6bVar.o0;
        if (R && !z6) {
            z3 = true;
        } else {
            z3 = false;
        }
        s6bVar.c = z3;
        if (z3) {
            if (s6bVar.d0) {
                s6bVar.i0.setPosition(z5 ? 1 : 0);
            } else if (s6bVar.e0) {
                p5b p5bVar = s6bVar.i0;
                if (!z6 && R) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                p5bVar.setPosition(i2 + (z5 ? 1 : 0));
            }
        }
        s6bVar.o0(s6bVar.i0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(s6bVar.getParentActivity());
        frameLayout5.addView(s6bVar.i0, rxe.g());
        View view = new View(context);
        s6bVar.l0 = view;
        frameLayout5.addView(view, rxe.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        s6bVar.m0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(s6bVar.m0, rxe.g());
        frameLayout5.addView(s6bVar.simpleActionBar);
        if (s6bVar.c) {
            s6bVar.setBulletinDelegate(new az((byte) 13));
            s6bVar.q0.setBackground(s6bVar.getBaseSimpleGlass().d(s6bVar.q0));
            frameLayout5.addView(s6bVar.q0, rxe.e(i, -2, 80));
        }
        s6bVar.fragmentView = frameLayout5;
        r5b r5bVar = new r5b(s6bVar, context);
        s6bVar.T = r5bVar;
        r5bVar.setCaptureSectionsDecoratorAllowed(true);
        s6bVar.T.setSections(true);
        s6bVar.T.setClipToPadding(false);
        s6bVar.glassEngine.b(s6bVar.T);
        s6bVar.T.x1();
        LinearLayout linearLayout = new LinearLayout(context);
        s6bVar.b0 = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        s6bVar.W = imageView;
        imageView.setAutoRepeat(true);
        s6bVar.W.f(2131624225, 120, 120, null);
        s6bVar.W.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i5 = zsb.Fj;
        xtb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(ue6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = zsb.Gj;
        xtb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(ue6.M0(2131748522, null));
        textView2.setGravity(1);
        s6bVar.b0.addView(s6bVar.W, rxe.t(120, 120, 1, 0, 0, 0, 20));
        s6bVar.b0.addView(textView, rxe.t(-2, -2, 1, 0, 0, 0, 10));
        s6bVar.b0.addView(textView2, rxe.r(-2, -2, 1));
        frameLayout4.addView(s6bVar.b0, rxe.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        x5b x5bVar = s6bVar.X;
        if (x5bVar == null) {
            x5bVar = new x5b(s6bVar);
            s6bVar.X = x5bVar;
        }
        s6bVar.T.setAdapter(x5bVar);
        a86 a86Var = new a86();
        s6bVar.U = a86Var;
        s6bVar.T.setLayoutManager(a86Var);
        s6bVar.Y = new fd3();
        s6bVar.T.setItemAnimator(null);
        s6bVar.T.j(new t5b(s6bVar, (byte) 0));
        s6bVar.T.setOnItemClickListener(new h89(s6bVar, (byte) 15));
        s6bVar.T.setOnItemLongClickListener(new o5b(s6bVar));
        frameLayout4.addView(s6bVar.T);
        s6bVar.S = new g92(context, null, false, null);
        TLRPC.Chat M02 = s6bVar.getMessagesController().M0(Long.valueOf(j));
        s6bVar.S.setChatAvatar(M02);
        s6bVar.simpleActionBar.setBackButtonDrawable(new qd0(false));
        hqa hqaVar = s6bVar.simpleActionBar;
        if (M02 == null) {
            str = "";
        } else {
            str = M02.title;
        }
        hqaVar.setTitle(str);
        s6bVar.simpleActionBar.setActionBarMenuOnItemClick(new is8(s6bVar, (byte) 16));
        s6bVar.S.i(zsb.w0(null, i5, false), zsb.w0(null, i6, false));
        boolean z7 = s6bVar.B0;
        woa woaVar = s6bVar.F0;
        if (z7) {
            s6bVar.b0.setAlpha(0.0f);
            gl.e3(woaVar, 500L);
            s6bVar.b0.setVisibility(0);
            s6bVar.T.setVisibility(8);
        } else {
            gl.r(woaVar);
            s6bVar.b0.setVisibility(8);
            s6bVar.T.setVisibility(0);
        }
        ul0 c = s6bVar.getBaseSimpleGlass().c.c(s6bVar.p0, ezd.g(s6bVar.resourceProvider), false);
        vo8.r(c, gl.M(28.0f), 7.666f);
        s6bVar.p0.setBackground(c);
        s6bVar.glassEngine.c(s6bVar.i0);
        pg0 baseSimpleGlass = s6bVar.getBaseSimpleGlass();
        p5b p5bVar2 = s6bVar.i0;
        hqa hqaVar2 = s6bVar.simpleActionBar;
        vsb vsbVar = s6bVar.resourceProvider;
        baseSimpleGlass.m = frameLayout5;
        baseSimpleGlass.n = p5bVar2;
        baseSimpleGlass.a.c(p5bVar2);
        baseSimpleGlass.l(frameLayout5, hqaVar2, vsbVar);
        s6bVar.n0 = new qm0(0, new o5b(s6bVar), q53.h, 380L, false);
        wj1 wj1Var2 = s6bVar.k0;
        if (wj1Var2 != null) {
            pg0 baseSimpleGlass2 = s6bVar.getBaseSimpleGlass();
            View view2 = wj1Var2.a1.d;
            ul0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(ezd.l(wj1Var2.n0));
            c2.r(gl.M(9.66f));
            c2.s(gl.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = s6bVar.k0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            gl.C2(transactionTabs);
            s6bVar.m0.addView(transactionTabs, layoutParams);
            s6bVar.k0.setTabsPinnedChangedListener(new lna(s6bVar, (byte) 21));
            s6bVar.n0.a(s6bVar.k0.f0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new rs1(s6bVar, (byte) 7));
        s6bVar.getBaseSimpleGlass().o = new pi3(s6bVar, frameLayout5, new jd(frameLayout5, (byte) 2), (byte) 1);
        s6bVar.getBaseSimpleGlass().n = null;
        s6bVar.simpleActionBar.setBackground(null);
        s6bVar.l0.setBackground(s6bVar.getBaseSimpleGlass().b(s6bVar.l0));
        gl.C2(s6bVar.S.e);
        frameLayout5.addView(s6bVar.S.e, rxe.e(42, 42, 53));
        s6bVar.c0();
        s6bVar.fragmentView.setBackgroundColor(s6bVar.getThemedColor(zsb.a7));
        s6bVar.C0 = new f6b(s6bVar.X, s6bVar.U);
        return s6bVar.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        e eVar;
        e eVar2;
        e eVar3 = null;
        int i3 = 0;
        if (i == kr7.A5) {
            if (((tab) objArr[0]) == this.D0) {
                l0();
                q0();
                if (this.X != null) {
                    this.T.setItemAnimator(null);
                    this.C0.e();
                }
            }
        } else if (i == kr7.W2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                if (fragmentStack.size() >= 2) {
                    eVar = (e) pp1.m(2, fragmentStack);
                } else {
                    eVar = null;
                }
                if (eVar instanceof ha2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                if (fragmentStack2.size() >= 2) {
                    eVar2 = (e) pp1.m(2, fragmentStack2);
                } else {
                    eVar2 = null;
                }
                if (booleanValue) {
                    if (fragmentStack2.size() >= 3) {
                        eVar3 = (e) pp1.m(3, fragmentStack2);
                    }
                    if (eVar2 instanceof ProfileActivity) {
                        ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                    }
                    finishFragment();
                    if (eVar3 instanceof ov1) {
                        jn0.f(eVar3, chat, true);
                        return;
                    }
                    return;
                }
                finishFragment();
                if (eVar2 instanceof ProfileActivity) {
                    jn0.f(eVar2, chat, false);
                }
            }
        } else if (i == kr7.C) {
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
                    z77 z77Var = (z77) arrayList2.get(i4);
                    int i5 = this.t0.get(z77Var.e1(), -1);
                    if (i5 >= 0 && ((p6b) arrayList.get(i5)).b() == z77Var.e1()) {
                        if (z77Var.Z) {
                            arrayList3.add((p6b) arrayList.get(i5));
                        } else {
                            ((p6b) arrayList.get(i5)).b = z77Var;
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
                    p6b p6bVar = (p6b) arrayList.get(i3);
                    if (p6bVar.b == null) {
                        this.s0 = p6bVar.b();
                        break;
                    } else {
                        arrayList4.add(p6bVar);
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
        } else if (i == kr7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.b && this.a == null) {
                this.a = chatFull;
                k0();
            }
        }
    }

    public final void g0(e6b[] e6bVarArr) {
        x5b x5bVar = this.X;
        if (x5bVar != null) {
            x5bVar.E();
            this.T.setItemAnimator(null);
            this.X.f();
        }
        this.B0 = false;
        LinearLayout linearLayout = this.b0;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            gl.r(this.F0);
            this.b0.animate().alpha(0.0f).setDuration(230L).setListener(new va9(this, (byte) 22));
            this.T.setVisibility(0);
            this.T.setAlpha(0.0f);
            this.T.animate().alpha(1.0f).setDuration(230L).start();
            for (e6b e6bVar : e6bVarArr) {
                if (e6bVar != null && e6bVar.d == null && e6bVar.f != null) {
                    e6bVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new jp1(this, e6bVar, (byte) 1));
                }
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        e6b e6bVar;
        e6b e6bVar2;
        e10 e10Var = new e10(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new ztb(this.T, 0, new Class[]{el1.class}, new String[]{"textView"}, (Drawable[]) null, (ytb) null, zsb.j5));
        if (this.c0) {
            while (i < 6) {
                if (i == 0) {
                    e6bVar2 = this.d;
                } else if (i == 1) {
                    e6bVar2 = this.I;
                } else if (i == 2) {
                    e6bVar2 = this.J;
                } else if (i == 3) {
                    e6bVar2 = this.K;
                } else if (i == 4) {
                    e6bVar2 = this.L;
                } else {
                    e6bVar2 = this.M;
                }
                m0(e6bVar2, arrayList, e10Var);
                i++;
            }
        } else {
            while (i < 12) {
                if (i == 0) {
                    e6bVar = this.d;
                } else if (i == 1) {
                    e6bVar = this.h;
                } else if (i == 2) {
                    e6bVar = this.n;
                } else if (i == 3) {
                    e6bVar = this.r;
                } else if (i == 4) {
                    e6bVar = this.s;
                } else if (i == 5) {
                    e6bVar = this.w;
                } else if (i == 6) {
                    e6bVar = this.y;
                } else if (i == 7) {
                    e6bVar = this.e;
                } else if (i == 8) {
                    e6bVar = this.x;
                } else if (i == 9) {
                    e6bVar = this.E;
                } else if (i == 10) {
                    e6bVar = this.F;
                } else {
                    e6bVar = this.G;
                }
                m0(e6bVar, arrayList, e10Var);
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
                arrayList.add(new z77(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().k1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        gl.d3(new l5b(this, arrayList, (byte) 1));
    }

    public final void i0(TLObject tLObject) {
        final s6b s6bVar;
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
            final e6b[] e6bVarArr = {f0(tL_broadcastStats.iv_interactions_graph, ue6.M0(2131749019, "IVInteractionsChartTitle"), 1, false), f0(tL_broadcastStats.followers_graph, ue6.M0(2131750562, "FollowersChartTitle"), 0, false), f0(tL_broadcastStats.top_hours_graph, ue6.M0(2131743679, "TopHoursChartTitle"), 0, false), f0(tL_broadcastStats.interactions_graph, ue6.M0(2131743174, "ViewsAndSharesChartTitle"), 1, false), f0(tL_broadcastStats.growth_graph, ue6.M0(2131749121, "GrowthChartTitle"), 0, false), f0(tL_broadcastStats.views_by_source_graph, ue6.M0(2131743173, "ViewsBySourceChartTitle"), 2, false), f0(tL_broadcastStats.new_followers_by_source_graph, ue6.M0(2131748020, "NewFollowersBySourceChartTitle"), 2, false), f0(tL_broadcastStats.languages_graph, ue6.M0(2131748787, "LanguagesChartTitle"), 4, true), f0(tL_broadcastStats.mute_graph, ue6.M0(2131747639, "NotificationsChartTitle"), 0, false), f0(tL_broadcastStats.reactions_by_emotion_graph, ue6.M0(2131746104, "ReactionsByEmotionChartTitle"), 2, false), f0(tL_broadcastStats.story_interactions_graph, ue6.M0(2131744305, "StoryInteractionsChartTitle"), 1, false), f0(tL_broadcastStats.story_reactions_by_emotion_graph, ue6.M0(2131744150, "StoryReactionsByEmotionChartTitle"), 2, false)};
            e6b e6bVar = e6bVarArr[2];
            if (e6bVar != null) {
                e6bVar.n = true;
            }
            ?? obj = new Object();
            a4d a = n6b.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            obj.o = ue6.M0(2131746097, "ReactionsPerPost");
            obj.p = (String) a.b;
            obj.q = (String) a.c;
            obj.r = ((Boolean) a.d).booleanValue();
            obj.s = ((Boolean) a.e).booleanValue();
            a4d a2 = n6b.a(tL_broadcastStats.reactions_per_story);
            obj.t = ue6.M0(2131746096, "ReactionsPerStory");
            obj.u = (String) a2.b;
            obj.v = (String) a2.c;
            obj.w = ((Boolean) a2.d).booleanValue();
            obj.x = ((Boolean) a2.e).booleanValue();
            a4d a3 = n6b.a(tL_broadcastStats.views_per_story);
            obj.y = ue6.M0(2131743171, "ViewsPerStory");
            obj.z = (String) a3.b;
            obj.A = (String) a3.c;
            obj.B = ((Boolean) a3.d).booleanValue();
            obj.C = ((Boolean) a3.e).booleanValue();
            a4d a4 = n6b.a(tL_broadcastStats.shares_per_story);
            obj.D = ue6.M0(2131745117, "SharesPerStory");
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
            obj.a = ue6.M0(2131750562, "FollowersChartTitle");
            obj.b = gl.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 != 0 && abs5 != 0.0f) {
                int i3 = (int) abs5;
                if (abs5 == i3) {
                    Locale locale = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str14 = "";
                    } else {
                        str14 = str2;
                    }
                    obj.c = (str14 + gl.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    Locale locale2 = Locale.ENGLISH;
                    if (i2 <= 0) {
                        str13 = "";
                    } else {
                        str13 = str2;
                    }
                    obj.c = String.format(locale2, "%s (%.1f%s)", str13 + gl.p0(i2, 0), Float.valueOf(abs5), "%");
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
            obj.i = ue6.M0(2131745118, "SharesPerPost");
            obj.j = gl.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 != 0 && abs6 != 0.0f) {
                int i5 = (int) abs6;
                if (abs6 == i5) {
                    Locale locale3 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str12 = "";
                    } else {
                        str12 = str2;
                    }
                    obj.k = (str12 + gl.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    Locale locale4 = Locale.ENGLISH;
                    if (i4 <= 0) {
                        str11 = "";
                    } else {
                        str11 = str2;
                    }
                    obj.k = String.format(locale4, "%s (%.1f%s)", str11 + gl.p0(i4, 0), Float.valueOf(abs6), "%");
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
            obj.e = ue6.M0(2131743172, "ViewsPerPost");
            obj.f = gl.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 != 0 && abs7 != 0.0f) {
                int i7 = (int) abs7;
                if (abs7 == i7) {
                    Locale locale5 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str10 = "";
                    } else {
                        str10 = str2;
                    }
                    obj.g = (str10 + gl.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    Locale locale6 = Locale.ENGLISH;
                    if (i6 <= 0) {
                        str9 = "";
                    } else {
                        str9 = str2;
                    }
                    obj.g = String.format(locale6, "%s (%.1f%s)", str9 + gl.p0(i6, 0), Float.valueOf(abs7), "%");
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
            obj.m = ue6.M0(2131751100, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale7 = Locale.ENGLISH;
                obj.n = pp1.n(i8, "%");
            } else {
                obj.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            s6bVar = this;
            s6bVar.f = obj;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays = tL_broadcastStats.period;
            s6bVar.f0 = tL_statsDateRangeDays.max_date * 1000;
            s6bVar.g0 = tL_statsDateRangeDays.min_date * 1000;
            ArrayList arrayList3 = s6bVar.v0;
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
                    s6bVar.t0.put(obj2.b(), i9);
                    i9++;
                } else {
                    str8 = str15;
                }
                if (postInteractionCounters2 instanceof TL_stats.TL_postInteractionCountersStory) {
                    arrayList4.add(Integer.valueOf(obj2.b()));
                    s6bVar.x0.add(obj2);
                    s6bVar.u0.put(obj2.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str15 = str8;
            }
            str = str15;
            gl.d3(new l5b(s6bVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((p6b) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                ui7 messagesStorage = s6bVar.getMessagesStorage();
                int i14 = s6bVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.c(new oh7(messagesStorage, qxb.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, -s6bVar.b, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            gl.d3(new Runnable(s6bVar) {
                public final s6b b;

                {
                    this.b = s6bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    e6b[] e6bVarArr2 = e6bVarArr;
                    s6b s6bVar2 = this.b;
                    s6bVar2.getClass();
                    switch (b2) {
                        case 0:
                            s6bVar2.r = e6bVarArr2[0];
                            s6bVar2.h = e6bVarArr2[1];
                            s6bVar2.e = e6bVarArr2[2];
                            s6bVar2.n = e6bVarArr2[3];
                            s6bVar2.d = e6bVarArr2[4];
                            s6bVar2.s = e6bVarArr2[5];
                            s6bVar2.w = e6bVarArr2[6];
                            s6bVar2.x = e6bVarArr2[7];
                            s6bVar2.y = e6bVarArr2[8];
                            s6bVar2.E = e6bVarArr2[9];
                            s6bVar2.F = e6bVarArr2[10];
                            s6bVar2.G = e6bVarArr2[11];
                            s6bVar2.g0(e6bVarArr2);
                            return;
                        default:
                            s6bVar2.d = e6bVarArr2[0];
                            s6bVar2.I = e6bVarArr2[1];
                            s6bVar2.J = e6bVarArr2[2];
                            s6bVar2.K = e6bVarArr2[3];
                            s6bVar2.L = e6bVarArr2[4];
                            s6bVar2.M = e6bVarArr2[5];
                            s6bVar2.e = e6bVarArr2[6];
                            s6bVar2.N = e6bVarArr2[7];
                            s6bVar2.g0(e6bVarArr2);
                            return;
                    }
                }
            });
        } else {
            s6bVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof TL_stats.TL_megagroupStats) {
            TL_stats.TL_megagroupStats tL_megagroupStats = (TL_stats.TL_megagroupStats) tLObject;
            e6b f0 = f0(tL_megagroupStats.growth_graph, ue6.M0(2131749121, "GrowthChartTitle"), r10, r10);
            e6b f02 = f0(tL_megagroupStats.members_graph, ue6.M0(2131749173, "GroupMembersChartTitle"), r10, r10);
            e6b f03 = f0(tL_megagroupStats.new_members_by_source_graph, ue6.M0(2131748017, "NewMembersBySourceChartTitle"), 2, r10);
            e6b f04 = f0(tL_megagroupStats.languages_graph, ue6.M0(2131748364, "MembersLanguageChartTitle"), 4, true);
            e6b f05 = f0(tL_megagroupStats.messages_graph, ue6.M0(2131748208, "MessagesChartTitle"), 2, r10);
            e6b f06 = f0(tL_megagroupStats.actions_graph, ue6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            e6b f07 = f0(tL_megagroupStats.top_hours_graph, ue6.M0(2131743679, str), r10, r10);
            e6b f08 = f0(tL_megagroupStats.weekdays_graph, ue6.M0(2131743680, "TopDaysOfWeekChartTitle"), 4, r10);
            final e6b[] e6bVarArr2 = new e6b[8];
            e6bVarArr2[r10] = f0;
            e6bVarArr2[1] = f02;
            e6bVarArr2[2] = f03;
            e6bVarArr2[3] = f04;
            e6bVarArr2[4] = f05;
            e6bVarArr2[5] = f06;
            e6bVarArr2[6] = f07;
            e6bVarArr2[7] = f08;
            e6b e6bVar2 = e6bVarArr2[6];
            if (e6bVar2 != null) {
                e6bVar2.n = true;
            }
            e6b e6bVar3 = e6bVarArr2[7];
            if (e6bVar3 != null) {
                e6bVar3.o = true;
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
            obj3.a = ue6.M0(2131748363, "MembersOverviewTitle");
            obj3.b = gl.p0((int) tL_megagroupStats.members.current, 0);
            if (i15 != 0 && abs != 0.0f) {
                int i16 = (int) abs;
                if (abs == i16) {
                    Locale locale8 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str7 = "";
                    } else {
                        str7 = str2;
                    }
                    obj3.c = (str7 + gl.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    Locale locale9 = Locale.ENGLISH;
                    if (i15 <= 0) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    obj3.c = String.format(locale9, "%s (%.1f%s)", str6 + gl.p0(i15, 0), Float.valueOf(abs), "%");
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
            obj3.i = ue6.M0(2131743176, "ViewingMembers");
            obj3.j = gl.p0((int) tL_megagroupStats.viewers.current, 0);
            if (i17 != 0 && abs2 != 0.0f) {
                Locale locale10 = Locale.ENGLISH;
                if (i17 <= 0) {
                    str5 = "";
                } else {
                    str5 = str2;
                }
                obj3.k = str5 + gl.p0(i17, 0);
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
            obj3.m = ue6.M0(2131746788, "PostingMembers");
            obj3.n = gl.p0((int) tL_megagroupStats.posters.current, 0);
            if (i18 != 0 && abs3 != 0.0f) {
                Locale locale11 = Locale.ENGLISH;
                if (i18 <= 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                obj3.o = str4 + gl.p0(i18, 0);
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
            obj3.e = ue6.M0(2131748199, "MessagesOverview");
            obj3.f = gl.p0((int) tL_megagroupStats.messages.current, 0);
            if (i19 != 0 && abs4 != 0.0f) {
                Locale locale12 = Locale.ENGLISH;
                if (i19 <= 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                obj3.g = str3 + gl.p0(i19, 0);
            } else {
                obj3.g = "";
            }
            if (i19 >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            obj3.h = z4;
            s6bVar.H = obj3;
            TL_stats.TL_statsDateRangeDays tL_statsDateRangeDays2 = tL_megagroupStats.period;
            s6bVar.f0 = tL_statsDateRangeDays2.max_date * 1000;
            s6bVar.g0 = tL_statsDateRangeDays2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = tL_megagroupStats.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = tL_megagroupStats.top_posters.size();
                    arrayList = s6bVar.O;
                    arrayList2 = s6bVar.P;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = tL_megagroupStats.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = tL_megagroupStats.users;
                    ?? obj4 = new Object();
                    obj4.a = l6b.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(ue6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.a0("CharactersPerMessage", null, 2131752211, ue6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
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
                    obj5.a = l6b.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(ue6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ue6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(ue6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    obj5.b = sb2.toString();
                    s6bVar.R.add(obj5);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = tL_megagroupStats.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < tL_megagroupStats.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = tL_megagroupStats.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = tL_megagroupStats.users;
                    ?? obj6 = new Object();
                    obj6.a = l6b.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        obj6.b = ue6.G(i26, "Invitations", new Object[0]);
                    } else {
                        obj6.b = "";
                    }
                    s6bVar.Q.add(obj6);
                }
            }
            gl.d3(new Runnable(s6bVar) {
                public final s6b b;

                {
                    this.b = s6bVar;
                }

                @Override
                public final void run() {
                    byte b2 = r3;
                    e6b[] e6bVarArr22 = e6bVarArr2;
                    s6b s6bVar2 = this.b;
                    s6bVar2.getClass();
                    switch (b2) {
                        case 0:
                            s6bVar2.r = e6bVarArr22[0];
                            s6bVar2.h = e6bVarArr22[1];
                            s6bVar2.e = e6bVarArr22[2];
                            s6bVar2.n = e6bVarArr22[3];
                            s6bVar2.d = e6bVarArr22[4];
                            s6bVar2.s = e6bVarArr22[5];
                            s6bVar2.w = e6bVarArr22[6];
                            s6bVar2.x = e6bVarArr22[7];
                            s6bVar2.y = e6bVarArr22[8];
                            s6bVar2.E = e6bVarArr22[9];
                            s6bVar2.F = e6bVarArr22[10];
                            s6bVar2.G = e6bVarArr22[11];
                            s6bVar2.g0(e6bVarArr22);
                            return;
                        default:
                            s6bVar2.d = e6bVarArr22[0];
                            s6bVar2.I = e6bVarArr22[1];
                            s6bVar2.J = e6bVarArr22[2];
                            s6bVar2.K = e6bVarArr22[3];
                            s6bVar2.L = e6bVarArr22[4];
                            s6bVar2.M = e6bVarArr22[5];
                            s6bVar2.e = e6bVarArr22[6];
                            s6bVar2.N = e6bVarArr22[7];
                            s6bVar2.g0(e6bVarArr22);
                            return;
                    }
                }
            });
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (yn2.h(zsb.w0(null, zsb.d6, false)) <= 0.699999988079071d) {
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
        p5b p5bVar;
        if (motionEvent != null && this.k0 != null && (p5bVar = this.i0) != null) {
            View currentView = p5bVar.getCurrentView();
            wj1 wj1Var = this.k0;
            if (currentView == wj1Var && wj1Var.H((motionEvent.getX() - this.i0.getX()) - this.k0.getX(), (motionEvent.getY() - this.i0.getY()) - this.k0.getY())) {
                return false;
            }
        }
        p5b p5bVar2 = this.i0;
        if (p5bVar2 != null && (p5bVar2.b != 0 || p5bVar2.c != 1.0f)) {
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
            if (((p6b) arrayList.get(i2)).b == null) {
                tL_channels_getMessages.id.add(Integer.valueOf(((p6b) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        tL_channels_getMessages.channel = fg7.s1(this.currentAccount).h1(this.b);
        this.A0 = true;
        getConnectionsManager().sendRequest(tL_channels_getMessages, new k5b(this, (byte) 0));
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
            tL_getMegagroupStats.channel = fg7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getMegagroupStats;
        } else {
            TL_stats.TL_getBroadcastStats tL_getBroadcastStats2 = new TL_stats.TL_getBroadcastStats();
            tL_getBroadcastStats2.channel = fg7.s1(this.currentAccount).h1(j);
            tL_getBroadcastStats = tL_getBroadcastStats2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getBroadcastStats, new k5b(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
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
            p6b p6bVar = (p6b) obj;
            z77 f = this.D0.f(p6bVar.b());
            if (f != null) {
                p6bVar.b = f;
                arrayList.add(p6bVar);
            }
        }
        this.u0.clear();
        arrayList2.clear();
    }

    public final void n0(View view) {
        if (view instanceof d6b) {
            return;
        }
        if ((view instanceof lha) && !this.T.g1()) {
            Drawable background = view.getBackground();
            if (background instanceof co2) {
                co2 co2Var = (co2) background;
                if ((co2Var.a instanceof ColorDrawable) && co2Var.b != null) {
                    int w0 = zsb.w0(null, zsb.b7, false);
                    if (this.H0 == null || this.I0 != w0) {
                        this.I0 = w0;
                        this.H0 = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                    }
                    ((ColorDrawable) co2Var.a).setColor(zsb.w0(null, zsb.a7, false));
                    co2Var.b.setColorFilter(this.H0);
                    view.invalidate();
                    return;
                }
            }
            co2 co2Var2 = new co2(new ColorDrawable(zsb.w0(null, zsb.a7, false)), zsb.W0(org.telegram.messenger.a.b, 2131231235, zsb.b7), 0, 0);
            co2Var2.x = true;
            view.setBackground(co2Var2);
        } else if (view instanceof el1) {
            ((el1) view).a();
        }
    }

    public final void o0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            j25[] j25VarArr = this.r0;
            if (i2 < j25VarArr.length) {
                j25 j25Var = j25VarArr[i2];
                if (i2 == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                j25Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        oda odaVar = this.G0;
        if (odaVar != null) {
            odaVar.a();
            this.G0 = null;
        }
        kr7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        oda odaVar2 = new oda(notificationCenter, this);
        odaVar2.b(kr7.C);
        odaVar2.b(kr7.T);
        odaVar2.b(kr7.W2);
        odaVar2.b(kr7.A5);
        this.G0 = odaVar2;
        abb O1 = getMessagesController().O1();
        long j = this.b;
        tab z = O1.z(2, -1, -j, true);
        this.D0 = z;
        if (z != null) {
            this.E0 = z.o();
        }
        if (this.a != null) {
            k0();
        } else {
            fg7.s1(this.currentAccount).e3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        oda odaVar = this.G0;
        if (odaVar != null) {
            odaVar.a();
            this.G0 = null;
        }
        hd[] hdVarArr = this.h0;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
            hdVarArr[0] = null;
        }
        tab tabVar = this.D0;
        if (tabVar != null) {
            tabVar.z(this.E0);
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
            g92 g92Var = this.S;
            if (g92Var != null) {
                g92Var.i(zsb.w0(null, zsb.Fj, false), zsb.w0(null, zsb.Gj, false));
            }
            r0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(boolean z, float f) {
        for (int i = 0; i < this.r0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            j25 j25Var = this.r0[i];
            j25Var.K = max;
            j25Var.J = z;
            j25Var.invalidate();
        }
        this.p0.invalidate();
    }

    public final void q0() {
        ArrayList arrayList = this.z0;
        arrayList.clear();
        arrayList.addAll(this.w0);
        arrayList.addAll(this.y0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$CC.comparingLong(new eh((byte) 4))));
    }

    public final void r0() {
        r5b r5bVar;
        r5b r5bVar2;
        r5b r5bVar3;
        r5b r5bVar4;
        r5b r5bVar5 = this.T;
        if (r5bVar5 != null) {
            int childCount = r5bVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                r5bVar = this.T;
                if (i2 >= childCount) {
                    break;
                }
                n0(r5bVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = r5bVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                r5bVar2 = this.T;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                n0(r5bVar2.X(i3));
                i3++;
            }
            int cachedChildCount = r5bVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                r5bVar3 = this.T;
                if (i4 >= cachedChildCount) {
                    break;
                }
                n0(r5bVar3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = r5bVar3.getAttachedScrapChildCount();
            while (true) {
                r5bVar4 = this.T;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                n0(r5bVar4.P(i));
                i++;
            }
            r5bVar4.getRecycledViewPool().a();
        }
        yf0 yf0Var = this.a0;
        if (yf0Var != null) {
            yf0Var.b = true;
        }
    }

    public final void s0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s6b.s0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
