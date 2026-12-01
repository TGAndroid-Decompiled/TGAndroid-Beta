package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.NumberTextView;
public abstract class f2a extends unc implements yi4, gr7, yl5 {
    public c2a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public r0a J0;
    public final int K0;
    public boolean L0;
    public final yk3 M0;
    public String N0;
    public pi4 O0;
    public final zi4 P0;
    public int Q0;
    public boolean R0;
    public final l25 S0;
    public final sra T0;
    public final int U0;
    public int V0;
    public final mn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public oda Z0;
    public final FrameLayout a0;
    public wl0 a1;
    public final y0a b0;
    public final s1a c0;
    public final fd3 d0;
    public final y1a e0;
    public final a86 f0;
    public final ua9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final s1a j0;
    public final a86 k0;
    public final qb9 l0;
    public final a2a m0;
    public final FrameLayout n0;
    public final s1a o0;
    public final a86 p0;
    public final qb9 q0;
    public final t1a r0;
    public final zn8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final s1a v0;
    public final a86 w0;
    public final qb9 x0;
    public final w1a y0;
    public ImageView z0;

    public f2a(Activity activity, yk3 yk3Var, int i, int i2, int i3, long j, l25 l25Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = yfc.t0;
        this.K0 = i8;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = yk3Var;
        this.S0 = l25Var;
        fd3 fd3Var = new fd3();
        this.d0 = fd3Var;
        fd3Var.c = (short) 150;
        fd3Var.e = (short) 350;
        fd3Var.f = (short) 0;
        fd3Var.g = (short) 0;
        fd3Var.d = (short) 0;
        fd3Var.i = new OvershootInterpolator(1.1f);
        fd3Var.o = q53.h;
        fk3 fk3Var = (fk3) this;
        this.e0 = new y1a(fk3Var, activity, yk3Var, i, i2, fd3Var, yk3Var.G, yk3Var, activity);
        if (i2 == 15) {
            ArrayList n3 = yk3Var.n3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < n3.size(); i9 = qte.c(i9, 1, ((TLRPC.Dialog) n3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (sra) yk3Var.getFragmentView();
        y0a y0aVar = new y0a((byte) 1, activity, fk3Var);
        this.b0 = y0aVar;
        y0aVar.setItemAnimator(this.d0);
        y0aVar.setPivotY(0.0f);
        y0aVar.setClipToPadding(false);
        y0aVar.setAdapter(this.e0);
        y0aVar.setVerticalScrollBarEnabled(true);
        y0aVar.setInstantClick(true);
        if (ue6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        y0aVar.setVerticalScrollbarPosition(i4);
        a86 a86Var = new a86(1, false);
        this.f0 = a86Var;
        y0aVar.setLayoutManager(a86Var);
        y0aVar.X1 = true;
        y0aVar.Y1 = false;
        y0aVar.setOnScrollListener(new u1a(fk3Var, yk3Var, (byte) 2));
        y0aVar.H0(new j0a(fk3Var, (byte) 4));
        zi4 zi4Var = new zi4(this.M0);
        this.P0 = zi4Var;
        eu euVar = zi4Var.b;
        euVar.setClipToPadding(false);
        euVar.j(new x1a(fk3Var, (byte) 1));
        euVar.H0(new j0a(fk3Var, (byte) 4));
        zi4Var.setUiCallback(this);
        zi4Var.setVisibility(8);
        zi4Var.setChatPreviewDelegate(l25Var);
        rm4 rm4Var = new rm4(activity, null);
        rm4Var.setViewType(1);
        s1a s1aVar = new s1a(fk3Var, activity, rm4Var, (byte) 2);
        this.c0 = s1aVar;
        s1aVar.d.setText(ue6.M0(2131747890, null));
        s1aVar.e.setVisibility(8);
        s1aVar.setVisibility(8);
        s1aVar.addView(rm4Var, 0);
        s1aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(s1aVar);
        frameLayout.addView(y0aVar);
        frameLayout.addView(zi4Var);
        y0aVar.setEmptyView(s1aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        z1a z1aVar = new z1a(fk3Var);
        z1aVar.m = false;
        z1aVar.C = false;
        q53 q53Var = q53.h;
        z1aVar.o(q53Var);
        z1aVar.n(350L);
        qb9 qb9Var = new qb9(activity, null);
        this.l0 = qb9Var;
        qb9Var.setItemAnimator(z1aVar);
        qb9Var.setPivotY(0.0f);
        qb9Var.setVerticalScrollBarEnabled(true);
        qb9Var.setInstantClick(true);
        if (ue6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        qb9Var.setVerticalScrollbarPosition(i5);
        a86 a86Var2 = new a86(1, false);
        this.k0 = a86Var2;
        qb9Var.setLayoutManager(a86Var2);
        qb9Var.X1 = true;
        qb9Var.Y1 = false;
        qb9Var.setClipToPadding(false);
        rm4 rm4Var2 = new rm4(activity, null);
        rm4Var2.setViewType(1);
        s1a s1aVar2 = new s1a(fk3Var, activity, rm4Var2, (byte) 3);
        this.j0 = s1aVar2;
        s1aVar2.d.setText(ue6.M0(2131747890, null));
        s1aVar2.e.setVisibility(8);
        s1aVar2.setVisibility(8);
        s1aVar2.addView(rm4Var2, 0);
        s1aVar2.e(true, false);
        frameLayout2.addView(s1aVar2);
        frameLayout2.addView(qb9Var);
        qb9Var.setEmptyView(s1aVar2);
        a2a a2aVar = new a2a(fk3Var, qb9Var, activity, this.K0, i3, yk3Var);
        this.m0 = a2aVar;
        qb9Var.setAdapter(a2aVar);
        qb9Var.setOnScrollListener(new u1a(fk3Var, yk3Var, (byte) 3));
        qb9Var.H0(new j0a(fk3Var, (byte) 4));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        r1a r1aVar = new r1a(fk3Var);
        r1aVar.m = false;
        r1aVar.C = false;
        r1aVar.o(q53Var);
        r1aVar.n(350L);
        qb9 qb9Var2 = new qb9(activity, null);
        this.q0 = qb9Var2;
        qb9Var2.setItemAnimator(r1aVar);
        qb9Var2.setPivotY(0.0f);
        qb9Var2.setClipToPadding(false);
        qb9Var2.setVerticalScrollBarEnabled(true);
        qb9Var2.setInstantClick(true);
        if (ue6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        qb9Var2.setVerticalScrollbarPosition(i6);
        a86 a86Var3 = new a86(1, false);
        this.p0 = a86Var3;
        qb9Var2.setLayoutManager(a86Var3);
        qb9Var2.X1 = true;
        qb9Var2.Y1 = false;
        rm4 rm4Var3 = new rm4(activity, null);
        rm4Var3.setViewType(1);
        s1a s1aVar3 = new s1a(fk3Var, activity, rm4Var3, (byte) 0);
        this.o0 = s1aVar3;
        s1aVar3.d.setText(ue6.M0(2131747890, null));
        s1aVar3.e.setVisibility(8);
        s1aVar3.setVisibility(8);
        s1aVar3.addView(rm4Var3, 0);
        s1aVar3.e(true, false);
        frameLayout3.addView(s1aVar3);
        frameLayout3.addView(qb9Var2);
        qb9Var2.setEmptyView(s1aVar3);
        t1a t1aVar = new t1a(fk3Var, qb9Var2, activity, this.K0, i3);
        this.r0 = t1aVar;
        qb9Var2.setAdapter(t1aVar);
        qb9Var2.setOnScrollListener(new u1a(fk3Var, yk3Var, (byte) 0));
        qb9Var2.H0(new j0a(fk3Var, (byte) 4));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        v1a v1aVar = new v1a(fk3Var);
        v1aVar.m = false;
        v1aVar.C = false;
        v1aVar.o(q53Var);
        v1aVar.n(350L);
        qb9 qb9Var3 = new qb9(activity, null);
        this.x0 = qb9Var3;
        qb9Var3.setItemAnimator(v1aVar);
        qb9Var3.setPivotY(0.0f);
        qb9Var3.setVerticalScrollBarEnabled(true);
        qb9Var3.setInstantClick(true);
        if (ue6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        qb9Var3.setVerticalScrollbarPosition(i7);
        a86 a86Var4 = new a86(1, false);
        this.w0 = a86Var4;
        qb9Var3.setLayoutManager(a86Var4);
        qb9Var3.X1 = true;
        qb9Var3.Y1 = false;
        qb9Var3.setClipToPadding(false);
        rm4 rm4Var4 = new rm4(activity, null);
        rm4Var4.setViewType(1);
        s1a s1aVar4 = new s1a(fk3Var, activity, rm4Var4, (byte) 1);
        this.v0 = s1aVar4;
        s1aVar4.d.setText(ue6.M0(2131747890, null));
        s1aVar4.e.setVisibility(8);
        s1aVar4.setVisibility(8);
        s1aVar4.addView(rm4Var4, 0);
        s1aVar4.e(true, false);
        frameLayout4.addView(s1aVar4);
        frameLayout4.addView(qb9Var3);
        qb9Var3.setEmptyView(s1aVar4);
        w1a w1aVar = new w1a(fk3Var, qb9Var3, activity, this.K0);
        this.y0 = w1aVar;
        qb9Var3.setAdapter(w1aVar);
        qb9Var3.setOnScrollListener(new u1a(fk3Var, yk3Var, (byte) 1));
        qb9Var3.H0(new j0a(fk3Var, (byte) 4));
        this.g0 = new ua9(y0aVar, true);
        zn8 zn8Var = new zn8(activity, yk3Var);
        this.s0 = zn8Var;
        qec qecVar = zn8Var.c;
        qecVar.setClipToPadding(false);
        qecVar.j(new x1a(fk3Var, (byte) 0));
        qecVar.H0(new j0a(fk3Var, (byte) 4));
        mn0 mn0Var = new mn0(fk3Var);
        this.W = mn0Var;
        setAdapter(mn0Var);
    }

    public static ov1 M(int i, z77 z77Var) {
        Bundle bundle = new Bundle();
        long B0 = z77.B0(z77Var.k);
        if (bh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (bh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = fg7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", z77Var.e1());
        return new ov1(bundle);
    }

    public static void Q(FrameLayout frameLayout, qb9 qb9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            qb9Var.w1(0, i, 0, i2);
        } else {
            qb9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qb9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            knc kncVar = this.N;
            if (kncVar != null && kncVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            y1a y1aVar = this.e0;
            if (y1aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((qj4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                y1aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            mn0 mn0Var = this.W;
            ArrayList arrayList = (ArrayList) mn0Var.b;
            if (i2 < ((ArrayList) mn0Var.b).size()) {
                if (((e2a) arrayList.get(i2)).a == 3 && ((e2a) arrayList.get(i2)).b == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean O() {
        int i = this.K0;
        if (!yfc.h(i).p() && !fg7.s1(i).M3()) {
            for (z77 z77Var : this.C0.values()) {
                if (z77Var.F0() != null && z77Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void P(View view, int i, String str, boolean z) {
        long j;
        long j2;
        boolean z2;
        boolean z3;
        s1a s1aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        s1a s1aVar2 = this.c0;
        if (isEmpty) {
            s1aVar2.e.setVisibility(8);
        } else {
            s1aVar2.e.setVisibility(0);
            s1aVar2.e.setText(ue6.a0(null, null, 2131747888, str));
        }
        y1a y1aVar = this.e0;
        hk3 hk3Var = y1aVar.V;
        if (hk3Var != null) {
            j = hk3Var.a();
        } else {
            j = 0;
        }
        if (i == 0) {
            j2 = 0;
        } else {
            j2 = j;
        }
        int i2 = 0;
        int i3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i2 >= arrayList.size()) {
                break;
            }
            qj4 qj4Var = (qj4) arrayList.get(i2);
            byte b = qj4Var.d;
            if (b == 4) {
                TLObject tLObject = qj4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !ae2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) qj4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                oj4 oj4Var = qj4Var.g;
                long j6 = oj4Var.b;
                j5 = oj4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        w1a w1aVar = this.y0;
        w1aVar.getClass();
        if (di5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            fg7.s1(this.K0).L0(0L);
            a2a a2aVar = this.m0;
            qb9 qb9Var = a2aVar.d;
            ArrayList arrayList2 = a2aVar.T;
            ArrayList arrayList3 = a2aVar.U;
            ArrayList arrayList4 = a2aVar.V;
            ie3 ie3Var = a2aVar.f0;
            a2aVar.X();
            if (!TextUtils.equals(str, a2aVar.e0)) {
                a2aVar.e0 = str;
                gl.r(ie3Var);
                boolean isEmpty2 = TextUtils.isEmpty(a2aVar.e0);
                ArrayList arrayList5 = a2aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    a2aVar.O(true);
                    a2aVar.d0++;
                    z9 = false;
                    a2aVar.Z = false;
                    a2aVar.a0 = false;
                    a2aVar.b0 = false;
                    a2aVar.c0 = 0;
                    if (qb9Var != null) {
                        qb9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    gl.e3(ie3Var, 1000L);
                    a2aVar.Z = true;
                    a2aVar.a0 = true;
                    a2aVar.O(true);
                    if (qb9Var != null) {
                        z9 = false;
                        qb9Var.z0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            t1a t1aVar = this.r0;
            qb9 qb9Var2 = t1aVar.d;
            ll3 ll3Var = t1aVar.i0;
            if (TextUtils.equals(str, t1aVar.h0)) {
                z8 = false;
            } else {
                t1aVar.h0 = str;
                gl.r(ll3Var);
                boolean isEmpty3 = TextUtils.isEmpty(t1aVar.h0);
                ArrayList arrayList6 = t1aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    t1aVar.O(true);
                    t1aVar.g0++;
                    z8 = false;
                    t1aVar.c0 = false;
                    t1aVar.d0 = false;
                    t1aVar.e0 = false;
                    t1aVar.f0 = 0;
                    if (qb9Var2 != null) {
                        qb9Var2.z0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    gl.e3(ll3Var, 1000L);
                    t1aVar.c0 = true;
                    t1aVar.d0 = true;
                    t1aVar.O(true);
                    if (qb9Var2 != null) {
                        qb9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                t1aVar.W();
            }
        } else {
            zn8 zn8Var = this.s0;
            if (view == zn8Var) {
                qec qecVar = zn8Var.c;
                ArrayList arrayList7 = zn8Var.n;
                if (!TextUtils.equals(zn8Var.x, str)) {
                    if (zn8Var.L >= 0) {
                        ConnectionsManager.getInstance(zn8Var.b).cancelRequest(zn8Var.L, true);
                        zn8Var.L = -1;
                    }
                    zn8Var.w = false;
                    zn8Var.I.setLoading(false);
                    zn8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        zn8Var.r = 0;
                        z7 = true;
                        zn8Var.M++;
                        zn8Var.s = false;
                        arrayList7.clear();
                        zn8Var.a(false);
                    } else {
                        z7 = true;
                        zn8Var.b(str);
                        zn8Var.r = 0;
                        zn8Var.M++;
                        zn8Var.s = false;
                        arrayList7.clear();
                    }
                    zn8Var.d();
                    qecVar.z0(0);
                    qecVar.g3.O(z7);
                }
            } else if (view == this.u0) {
                if (di5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    w1aVar.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                zi4 zi4Var = this.P0;
                if ((i4 == 0 && this.W0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    y1aVar.T(i3, str);
                    y1aVar.B0 = this.O0;
                    zi4Var.animate().setListener(null).cancel();
                    zi4Var.i(null, false);
                    if (z) {
                        if (y1aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        s1aVar2.e(!z5, false);
                        if (y1aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        s1aVar2.e(z6, false);
                    } else if (!y1aVar.M()) {
                        if (y1aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        s1aVar2.e(z4, true);
                    }
                    if (z) {
                        zi4Var.setVisibility(8);
                    } else if (zi4Var.getVisibility() != 8) {
                        zi4Var.animate().alpha(0.0f).setListener(new va9(this, (byte) 5)).setDuration(150L).start();
                    }
                    zi4Var.setTag(null);
                    s1aVar = s1aVar2;
                } else {
                    boolean z10 = true;
                    zi4Var.setTag(1);
                    zi4Var.i(this.O0, false);
                    zi4Var.animate().setListener(null).cancel();
                    if (z) {
                        zi4Var.setVisibility(0);
                        zi4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (zi4Var.getVisibility() != 0) {
                            zi4Var.setVisibility(0);
                            zi4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        zi4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    s1aVar = s1aVar2;
                    this.P0.h(j2, this.W0, j4, j5, null, i3, str, z3);
                    s1aVar.setVisibility(8);
                }
                s1aVar.b(this.Q0, false);
                zi4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof zi4) {
                    zi4 zi4Var2 = (zi4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zi4Var2.setUseFromUserAsAvatar(z2);
                    zi4Var2.c.b(this.Q0, false);
                    zi4Var2.h(j2, this.W0, j7, j8, sj4.k3[((e2a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof r0a) {
                    r0a r0aVar = (r0a) view;
                    r0aVar.a.b(this.Q0, false);
                    r0aVar.L = str;
                    r0aVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        pb9 pb9Var;
        pb9 pb9Var2;
        pb9 pb9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        hk3 hk3Var;
        int i4;
        if (this.B0 != z) {
            yk3 yk3Var = this.M0;
            if (z) {
                if (!yk3Var.getActionBar().C()) {
                    if (!yk3Var.getActionBar().f("search_view_pager")) {
                        this.I0 = yk3Var.getActionBar().t("search_view_pager");
                        if (yk3Var.X) {
                            ImageView imageView = new ImageView(getContext());
                            this.z0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.z0.setImageDrawable(new qd0(true));
                            xtb.s(this.z0, zsb.y8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = zsb.z8;
                            xtb.R(imageView2, zsb.f0(zsb.w0(null, i5, false), 1, -1), null, xtb.M(i5), null);
                            this.z0.setOnClickListener(new ds8(this, (byte) 18));
                            this.I0.addView(this.z0, rxe.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(gl.o());
                        c2a c2aVar = this.A0;
                        int i6 = zsb.y8;
                        aw9 aw9Var = new aw9((byte) 19);
                        aw9 aw9Var2 = new aw9((byte) 20);
                        int P = xtb.P(i6, -1, 0, 0.0f, null);
                        aw9Var2.a(P, c2aVar);
                        rtb w = xtb.w(101, c2aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = aw9Var;
                        w.o = aw9Var2;
                        w.m = false;
                        w.g = P;
                        r6 r6Var = this.I0;
                        c2a c2aVar2 = this.A0;
                        if (yk3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        r6Var.addView(c2aVar2, rxe.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new q02((byte) 23));
                        r7 h = this.I0.h(203, 2131230882, gl.M(54.0f), ue6.M0(2131754796, null));
                        this.E0 = h;
                        if (h.getIconView() != null) {
                            xtb.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.h(200, 2131232232, gl.M(54.0f), ue6.M0(2131754873, null));
                        this.G0 = this.I0.h(201, 2131232173, gl.M(54.0f), ue6.M0(2131750539, null));
                        this.H0 = this.I0.h(202, 2131232116, gl.M(54.0f), ue6.M0(2131751555, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                y1a y1aVar = this.e0;
                if (y1aVar != null && (hk3Var = y1aVar.V) != null && hk3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A0.getLayoutParams();
                if (yk3Var.X) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = gl.M(i2 + i3);
                c2a c2aVar3 = this.A0;
                c2aVar3.setLayoutParams(c2aVar3.getLayoutParams());
            }
            if (yk3Var.getActionBar().getBackButton() != null && (yk3Var.getActionBar().getBackButton().getDrawable() instanceof l57)) {
                qd0 qd0Var = new qd0(false);
                yk3Var.getActionBar().setBackButtonDrawable(qd0Var);
                qd0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                gl.u1(yk3Var.getParentActivity().getCurrentFocus());
                yk3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                r7 r7Var = this.E0;
                if (O()) {
                    i = 0;
                } else {
                    i = 8;
                }
                r7Var.setVisibility(i);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            yk3Var.getActionBar().B();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof zi4) && (pb9Var3 = ((zi4) getChildAt(i7)).d) != null) {
                    pb9Var3.f();
                }
                if (getChildAt(i7) instanceof r0a) {
                    ((r0a) getChildAt(i7)).d(true);
                }
            }
            zi4 zi4Var = this.P0;
            if (zi4Var != null && (pb9Var2 = zi4Var.d) != null) {
                pb9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof zi4) && (pb9Var = ((zi4) view).d) != null) {
                    pb9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        l(false);
        knc kncVar = this.N;
        if (kncVar != null) {
            kncVar.y.f();
        }
    }

    @Override
    public final void a(qjb qjbVar, RectF rectF) {
        qjbVar.b = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.g3;
        boolean z = false;
        a2a a2aVar = this.m0;
        if (i == i3) {
            if (fg7.s1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            a2aVar.X();
            a2aVar.O(true);
        } else if (i != kr7.y1 && i != kr7.r) {
            if (i == kr7.V0) {
                this.r0.O(true);
            } else if (i == kr7.A5) {
                Object obj = objArr[0];
                w1a w1aVar = this.y0;
                if (obj == w1aVar.T) {
                    w1aVar.O(true);
                }
            }
        } else {
            a2aVar.X();
            a2aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                qb9 qb9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        qb9Var = this.b0;
                    } else if (view == this.i0) {
                        qb9Var = this.l0;
                    } else if (view == this.n0) {
                        qb9Var = this.q0;
                    } else if (view == this.u0) {
                        qb9Var = this.x0;
                    } else {
                        r0a r0aVar = this.J0;
                        if (view == r0aVar) {
                            qb9Var = r0aVar.b;
                        } else {
                            zn8 zn8Var = this.s0;
                            if (view == zn8Var) {
                                qb9Var = zn8Var.c;
                            } else if (view instanceof zi4) {
                                qb9Var = ((zi4) view).b;
                            }
                        }
                    }
                }
                if (qb9Var != null) {
                    fl0.a(qb9Var, canvas, rectF, qb9Var, this);
                }
                if (view == frameLayout) {
                    zi4 zi4Var = this.P0;
                    if (zi4Var.getVisibility() == 0) {
                        eu euVar = zi4Var.b;
                        fl0.a(euVar, canvas, rectF, euVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final boolean f(ri4 ri4Var) {
        return this.C0.containsKey(ri4Var);
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<qj4> getCurrentSearchFilters() {
        return this.D0;
    }

    public r0a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.U0;
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.E0;
    }

    public tnc getTabsView() {
        return this.N;
    }

    @Override
    public final void i() {
        R(true);
    }

    @Override
    public final boolean j0() {
        return this.B0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        oda odaVar = this.Z0;
        if (odaVar != null) {
            odaVar.a();
            this.Z0 = null;
        }
        oda odaVar2 = new oda(kr7.f(this.K0), this);
        odaVar2.b(kr7.g3);
        odaVar2.b(kr7.y1);
        odaVar2.b(kr7.r);
        odaVar2.b(kr7.V0);
        odaVar2.b(kr7.A5);
        this.Z0 = odaVar2;
        this.h0 = true;
        a2a a2aVar = this.m0;
        if (a2aVar != null) {
            a2aVar.O(false);
        }
        t1a t1aVar = this.r0;
        if (t1aVar != null) {
            t1aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        oda odaVar = this.Z0;
        if (odaVar != null) {
            odaVar.a();
            this.Z0 = null;
        }
    }

    @Override
    public final void p() {
        this.T0.K();
    }

    @Override
    public final void r(View view, View view2, int i, int i2) {
        boolean z;
        y1a y1aVar = this.e0;
        zi4 zi4Var = this.P0;
        if (i == 0) {
            if (zi4Var.getVisibility() == 0) {
                zi4Var.i(this.O0, false);
                y1aVar.B0 = null;
            } else {
                zi4Var.i(null, false);
                pi4 pi4Var = this.O0;
                y1aVar.B0 = pi4Var;
                if (pi4Var != null) {
                    ((di3) pi4Var).i(false, null, y1aVar.z0, y1aVar.A0);
                }
            }
        } else if (view instanceof zi4) {
            if (i2 == 0 && zi4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((zi4) view).i(this.O0, z);
        }
        if (view2 instanceof zi4) {
            ((zi4) view2).i(null, false);
            return;
        }
        y1aVar.B0 = null;
        zi4Var.i(null, false);
    }

    @Override
    public final void s(z77 z77Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        ri4 ri4Var = new ri4(z77Var.e1(), z77.B0(z77Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(ri4Var)) {
            hashMap.remove(ri4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(ri4Var, z77Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            R(false);
        } else {
            this.A0.a(hashMap.size(), true);
            r7 r7Var = this.F0;
            if (r7Var != null) {
                if (hashMap.size() == 1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                r7Var.setVisibility(i3);
            }
            if (this.E0 != null) {
                boolean O = O();
                if (O) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    xtb.x(this, animatedVectorDrawable, zsb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (O) {
                        animatedVectorDrawable.start();
                    } else {
                        animatedVectorDrawable.reset();
                    }
                }
            }
            if (this.H0 != null) {
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((z77) hashMap.get((ri4) it.next())).Q) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                r7 r7Var2 = this.H0;
                if (!z) {
                    i4 = 8;
                }
                r7Var2.setVisibility(i4);
            }
        }
        if (view instanceof uja) {
            ((uja) view).b(hashMap.containsKey(ri4Var), true);
        } else if (view instanceof goa) {
            ((goa) view).b(i, hashMap.containsKey(ri4Var), true);
        } else if (view instanceof xja) {
            ((xja) view).f(hashMap.containsKey(ri4Var), true);
        } else if (view instanceof qja) {
            ((qja) view).e(hashMap.containsKey(ri4Var), true);
        } else if (view instanceof zx2) {
            ((zx2) view).c(hashMap.containsKey(ri4Var), true);
        } else if (view instanceof tg3) {
            ((tg3) view).d0(hashMap.containsKey(ri4Var), true);
        }
    }

    public void setBlurredBackgroundDrawableFactory(wl0 wl0Var) {
        this.a1 = wl0Var;
    }

    public void setFilteredSearchViewDelegate(pi4 pi4Var) {
        this.O0 = pi4Var;
    }

    public void setKeyboardHeight(int i) {
        boolean z;
        this.Q0 = i;
        if (getVisibility() == 0 && getAlpha() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof zi4) {
                ((zi4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof r0a) {
                ((r0a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        knc kncVar = this.N;
        if (kncVar != null) {
            kncVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void w(z77 z77Var) {
        this.M0.presentFragment(M(this.K0, z77Var));
        R(false);
    }
}
