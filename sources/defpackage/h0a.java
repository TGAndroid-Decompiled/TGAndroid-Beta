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
public abstract class h0a extends xlc implements ei4, kp7, sk5 {
    public e0a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public sy9 J0;
    public final int K0;
    public boolean L0;
    public final bl3 M0;
    public String N0;
    public uh4 O0;
    public final fi4 P0;
    public int Q0;
    public boolean R0;
    public final jcd S0;
    public final rpa T0;
    public final int U0;
    public int V0;
    public final bo0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public nba Z0;
    public final FrameLayout a0;
    public lm0 a1;
    public final az9 b0;
    public final uz9 c0;
    public final hd3 d0;
    public final a0a e0;
    public final v66 f0;
    public final x89 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final uz9 j0;
    public final v66 k0;
    public final u99 l0;
    public final c0a m0;
    public final FrameLayout n0;
    public final uz9 o0;
    public final v66 p0;
    public final u99 q0;
    public final vz9 r0;
    public final yl8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final uz9 v0;
    public final v66 w0;
    public final u99 x0;
    public final yz9 y0;
    public ImageView z0;

    public h0a(Activity activity, bl3 bl3Var, int i, int i2, int i3, long j, jcd jcdVar) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = aec.t0;
        this.K0 = i8;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = bl3Var;
        this.S0 = jcdVar;
        hd3 hd3Var = new hd3();
        this.d0 = hd3Var;
        hd3Var.c = (short) 150;
        hd3Var.e = (short) 350;
        hd3Var.f = (short) 0;
        hd3Var.g = (short) 0;
        hd3Var.d = (short) 0;
        hd3Var.i = new OvershootInterpolator(1.1f);
        hd3Var.o = r53.h;
        hk3 hk3Var = (hk3) this;
        this.e0 = new a0a(hk3Var, activity, bl3Var, i, i2, hd3Var, bl3Var.G, bl3Var, activity);
        if (i2 == 15) {
            ArrayList o3 = bl3Var.o3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < o3.size(); i9 = m2f.c(i9, 1, ((TLRPC.Dialog) o3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (rpa) bl3Var.getFragmentView();
        az9 az9Var = new az9((byte) 1, activity, hk3Var);
        this.b0 = az9Var;
        az9Var.setItemAnimator(this.d0);
        az9Var.setPivotY(0.0f);
        az9Var.setClipToPadding(false);
        az9Var.setAdapter(this.e0);
        az9Var.setVerticalScrollBarEnabled(true);
        az9Var.setInstantClick(true);
        if (nd6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        az9Var.setVerticalScrollbarPosition(i4);
        v66 v66Var = new v66(1, false);
        this.f0 = v66Var;
        az9Var.setLayoutManager(v66Var);
        az9Var.X1 = true;
        az9Var.Y1 = false;
        az9Var.setOnScrollListener(new wz9(hk3Var, bl3Var, (byte) 2));
        az9Var.F0(new xy9(hk3Var, (byte) 1));
        fi4 fi4Var = new fi4(this.M0);
        this.P0 = fi4Var;
        fv fvVar = fi4Var.b;
        fvVar.setClipToPadding(false);
        fvVar.j(new zz9(hk3Var, (byte) 1));
        fvVar.F0(new xy9(hk3Var, (byte) 1));
        fi4Var.setUiCallback(this);
        fi4Var.setVisibility(8);
        fi4Var.setChatPreviewDelegate(jcdVar);
        xl4 xl4Var = new xl4(activity, null);
        xl4Var.setViewType(1);
        uz9 uz9Var = new uz9(hk3Var, activity, xl4Var, (byte) 2);
        this.c0 = uz9Var;
        uz9Var.d.setText(nd6.M0(2131747866, null));
        uz9Var.e.setVisibility(8);
        uz9Var.setVisibility(8);
        uz9Var.addView(xl4Var, 0);
        uz9Var.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(uz9Var);
        frameLayout.addView(az9Var);
        frameLayout.addView(fi4Var);
        az9Var.setEmptyView(uz9Var);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        b0a b0aVar = new b0a(hk3Var);
        b0aVar.m = false;
        b0aVar.C = false;
        r53 r53Var = r53.h;
        b0aVar.o(r53Var);
        b0aVar.n(350L);
        u99 u99Var = new u99(activity, null);
        this.l0 = u99Var;
        u99Var.setItemAnimator(b0aVar);
        u99Var.setPivotY(0.0f);
        u99Var.setVerticalScrollBarEnabled(true);
        u99Var.setInstantClick(true);
        if (nd6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        u99Var.setVerticalScrollbarPosition(i5);
        v66 v66Var2 = new v66(1, false);
        this.k0 = v66Var2;
        u99Var.setLayoutManager(v66Var2);
        u99Var.X1 = true;
        u99Var.Y1 = false;
        u99Var.setClipToPadding(false);
        xl4 xl4Var2 = new xl4(activity, null);
        xl4Var2.setViewType(1);
        uz9 uz9Var2 = new uz9(hk3Var, activity, xl4Var2, (byte) 3);
        this.j0 = uz9Var2;
        uz9Var2.d.setText(nd6.M0(2131747866, null));
        uz9Var2.e.setVisibility(8);
        uz9Var2.setVisibility(8);
        uz9Var2.addView(xl4Var2, 0);
        uz9Var2.e(true, false);
        frameLayout2.addView(uz9Var2);
        frameLayout2.addView(u99Var);
        u99Var.setEmptyView(uz9Var2);
        c0a c0aVar = new c0a(hk3Var, u99Var, activity, this.K0, i3, bl3Var);
        this.m0 = c0aVar;
        u99Var.setAdapter(c0aVar);
        u99Var.setOnScrollListener(new wz9(hk3Var, bl3Var, (byte) 3));
        u99Var.F0(new xy9(hk3Var, (byte) 1));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        tz9 tz9Var = new tz9(hk3Var);
        tz9Var.m = false;
        tz9Var.C = false;
        tz9Var.o(r53Var);
        tz9Var.n(350L);
        u99 u99Var2 = new u99(activity, null);
        this.q0 = u99Var2;
        u99Var2.setItemAnimator(tz9Var);
        u99Var2.setPivotY(0.0f);
        u99Var2.setClipToPadding(false);
        u99Var2.setVerticalScrollBarEnabled(true);
        u99Var2.setInstantClick(true);
        if (nd6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        u99Var2.setVerticalScrollbarPosition(i6);
        v66 v66Var3 = new v66(1, false);
        this.p0 = v66Var3;
        u99Var2.setLayoutManager(v66Var3);
        u99Var2.X1 = true;
        u99Var2.Y1 = false;
        xl4 xl4Var3 = new xl4(activity, null);
        xl4Var3.setViewType(1);
        uz9 uz9Var3 = new uz9(hk3Var, activity, xl4Var3, (byte) 0);
        this.o0 = uz9Var3;
        uz9Var3.d.setText(nd6.M0(2131747866, null));
        uz9Var3.e.setVisibility(8);
        uz9Var3.setVisibility(8);
        uz9Var3.addView(xl4Var3, 0);
        uz9Var3.e(true, false);
        frameLayout3.addView(uz9Var3);
        frameLayout3.addView(u99Var2);
        u99Var2.setEmptyView(uz9Var3);
        vz9 vz9Var = new vz9(hk3Var, u99Var2, activity, this.K0, i3);
        this.r0 = vz9Var;
        u99Var2.setAdapter(vz9Var);
        u99Var2.setOnScrollListener(new wz9(hk3Var, bl3Var, (byte) 0));
        u99Var2.F0(new xy9(hk3Var, (byte) 1));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        xz9 xz9Var = new xz9(hk3Var);
        xz9Var.m = false;
        xz9Var.C = false;
        xz9Var.o(r53Var);
        xz9Var.n(350L);
        u99 u99Var3 = new u99(activity, null);
        this.x0 = u99Var3;
        u99Var3.setItemAnimator(xz9Var);
        u99Var3.setPivotY(0.0f);
        u99Var3.setVerticalScrollBarEnabled(true);
        u99Var3.setInstantClick(true);
        if (nd6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        u99Var3.setVerticalScrollbarPosition(i7);
        v66 v66Var4 = new v66(1, false);
        this.w0 = v66Var4;
        u99Var3.setLayoutManager(v66Var4);
        u99Var3.X1 = true;
        u99Var3.Y1 = false;
        u99Var3.setClipToPadding(false);
        xl4 xl4Var4 = new xl4(activity, null);
        xl4Var4.setViewType(1);
        uz9 uz9Var4 = new uz9(hk3Var, activity, xl4Var4, (byte) 1);
        this.v0 = uz9Var4;
        uz9Var4.d.setText(nd6.M0(2131747866, null));
        uz9Var4.e.setVisibility(8);
        uz9Var4.setVisibility(8);
        uz9Var4.addView(xl4Var4, 0);
        uz9Var4.e(true, false);
        frameLayout4.addView(uz9Var4);
        frameLayout4.addView(u99Var3);
        u99Var3.setEmptyView(uz9Var4);
        yz9 yz9Var = new yz9(hk3Var, u99Var3, activity, this.K0);
        this.y0 = yz9Var;
        u99Var3.setAdapter(yz9Var);
        u99Var3.setOnScrollListener(new wz9(hk3Var, bl3Var, (byte) 1));
        u99Var3.F0(new xy9(hk3Var, (byte) 1));
        this.g0 = new x89(az9Var, true);
        yl8 yl8Var = new yl8(activity, bl3Var);
        this.s0 = yl8Var;
        scc sccVar = yl8Var.c;
        sccVar.setClipToPadding(false);
        sccVar.j(new zz9(hk3Var, (byte) 0));
        sccVar.F0(new xy9(hk3Var, (byte) 1));
        bo0 bo0Var = new bo0(hk3Var);
        this.W = bo0Var;
        setAdapter(bo0Var);
    }

    public static zv1 N(int i, s67 s67Var) {
        Bundle bundle = new Bundle();
        long B0 = s67.B0(s67Var.k);
        if (fh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (fh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat N0 = ye7.t1(k5.a(i).a).N0(Long.valueOf(-B0));
            if (N0 != null && N0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -N0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", s67Var.e1());
        return new zv1(bundle);
    }

    public static void R(FrameLayout frameLayout, u99 u99Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            u99Var.s1(0, i, 0, i2);
        } else {
            u99Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) u99Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void M() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            T();
            nlc nlcVar = this.N;
            if (nlcVar != null && nlcVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            a0a a0aVar = this.e0;
            if (a0aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((vi4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                a0aVar.T(i, str);
            }
        }
    }

    public final int O(int i) {
        int i2 = 0;
        while (true) {
            bo0 bo0Var = this.W;
            ArrayList arrayList = (ArrayList) bo0Var.b;
            if (i2 < ((ArrayList) bo0Var.b).size()) {
                if (((g0a) arrayList.get(i2)).a == 3 && ((g0a) arrayList.get(i2)).b == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean P() {
        int i = this.K0;
        if (!aec.h(i).p() && !ye7.t1(i).N3()) {
            for (s67 s67Var : this.C0.values()) {
                if (s67Var.F0() != null && s67Var.F0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void Q(View view, int i, String str, boolean z) {
        long j;
        long j2;
        boolean z2;
        boolean z3;
        uz9 uz9Var;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        uz9 uz9Var2 = this.c0;
        if (isEmpty) {
            uz9Var2.e.setVisibility(8);
        } else {
            uz9Var2.e.setVisibility(0);
            uz9Var2.e.setText(nd6.a0(null, null, 2131747864, str));
        }
        a0a a0aVar = this.e0;
        jk3 jk3Var = a0aVar.V;
        if (jk3Var != null) {
            j = jk3Var.a();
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
            vi4 vi4Var = (vi4) arrayList.get(i2);
            byte b = vi4Var.d;
            if (b == 4) {
                TLObject tLObject = vi4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !de2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) vi4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                ti4 ti4Var = vi4Var.g;
                long j6 = ti4Var.b;
                j5 = ti4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        yz9 yz9Var = this.y0;
        yz9Var.getClass();
        if (xg5.Y(str, null) == null) {
            M();
        }
        if (view == this.i0) {
            ye7.t1(this.K0).M0(0L);
            c0a c0aVar = this.m0;
            u99 u99Var = c0aVar.d;
            ArrayList arrayList2 = c0aVar.T;
            ArrayList arrayList3 = c0aVar.U;
            ArrayList arrayList4 = c0aVar.V;
            ke3 ke3Var = c0aVar.f0;
            c0aVar.X();
            if (!TextUtils.equals(str, c0aVar.e0)) {
                c0aVar.e0 = str;
                hm.r(ke3Var);
                boolean isEmpty2 = TextUtils.isEmpty(c0aVar.e0);
                ArrayList arrayList5 = c0aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    c0aVar.O(true);
                    c0aVar.d0++;
                    z9 = false;
                    c0aVar.Z = false;
                    c0aVar.a0 = false;
                    c0aVar.b0 = false;
                    c0aVar.c0 = 0;
                    if (u99Var != null) {
                        u99Var.x0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    hm.d3(ke3Var, 1000L);
                    c0aVar.Z = true;
                    c0aVar.a0 = true;
                    c0aVar.O(true);
                    if (u99Var != null) {
                        z9 = false;
                        u99Var.x0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            vz9 vz9Var = this.r0;
            u99 u99Var2 = vz9Var.d;
            ol3 ol3Var = vz9Var.i0;
            if (TextUtils.equals(str, vz9Var.h0)) {
                z8 = false;
            } else {
                vz9Var.h0 = str;
                hm.r(ol3Var);
                boolean isEmpty3 = TextUtils.isEmpty(vz9Var.h0);
                ArrayList arrayList6 = vz9Var.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    vz9Var.O(true);
                    vz9Var.g0++;
                    z8 = false;
                    vz9Var.c0 = false;
                    vz9Var.d0 = false;
                    vz9Var.e0 = false;
                    vz9Var.f0 = 0;
                    if (u99Var2 != null) {
                        u99Var2.x0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    hm.d3(ol3Var, 1000L);
                    vz9Var.c0 = true;
                    vz9Var.d0 = true;
                    vz9Var.O(true);
                    if (u99Var2 != null) {
                        u99Var2.x0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                vz9Var.W();
            }
        } else {
            yl8 yl8Var = this.s0;
            if (view == yl8Var) {
                scc sccVar = yl8Var.c;
                ArrayList arrayList7 = yl8Var.n;
                if (!TextUtils.equals(yl8Var.x, str)) {
                    if (yl8Var.L >= 0) {
                        ConnectionsManager.getInstance(yl8Var.b).cancelRequest(yl8Var.L, true);
                        yl8Var.L = -1;
                    }
                    yl8Var.w = false;
                    yl8Var.I.setLoading(false);
                    yl8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        yl8Var.r = 0;
                        z7 = true;
                        yl8Var.M++;
                        yl8Var.s = false;
                        arrayList7.clear();
                        yl8Var.a(false);
                    } else {
                        z7 = true;
                        yl8Var.b(str);
                        yl8Var.r = 0;
                        yl8Var.M++;
                        yl8Var.s = false;
                        arrayList7.clear();
                    }
                    yl8Var.d();
                    sccVar.x0(0);
                    sccVar.g3.O(z7);
                }
            } else if (view == this.u0) {
                if (xg5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    yz9Var.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                fi4 fi4Var = this.P0;
                if ((i4 == 0 && this.W0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    a0aVar.T(i3, str);
                    a0aVar.B0 = this.O0;
                    fi4Var.animate().setListener(null).cancel();
                    fi4Var.i(null, false);
                    if (z) {
                        if (a0aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        uz9Var2.e(!z5, false);
                        if (a0aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        uz9Var2.e(z6, false);
                    } else if (!a0aVar.M()) {
                        if (a0aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        uz9Var2.e(z4, true);
                    }
                    if (z) {
                        fi4Var.setVisibility(8);
                    } else if (fi4Var.getVisibility() != 8) {
                        fi4Var.animate().alpha(0.0f).setListener(new z89(this, (byte) 5)).setDuration(150L).start();
                    }
                    fi4Var.setTag(null);
                    uz9Var = uz9Var2;
                } else {
                    boolean z10 = true;
                    fi4Var.setTag(1);
                    fi4Var.i(this.O0, false);
                    fi4Var.animate().setListener(null).cancel();
                    if (z) {
                        fi4Var.setVisibility(0);
                        fi4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (fi4Var.getVisibility() != 0) {
                            fi4Var.setVisibility(0);
                            fi4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        fi4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    uz9Var = uz9Var2;
                    this.P0.h(j2, this.W0, j4, j5, null, i3, str, z3);
                    uz9Var.setVisibility(8);
                }
                uz9Var.b(this.Q0, false);
                fi4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof fi4) {
                    fi4 fi4Var2 = (fi4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fi4Var2.setUseFromUserAsAvatar(z2);
                    fi4Var2.c.b(this.Q0, false);
                    fi4Var2.h(j2, this.W0, j7, j8, xi4.k3[((g0a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof sy9) {
                    sy9 sy9Var = (sy9) view;
                    sy9Var.a.b(this.Q0, false);
                    sy9Var.L = str;
                    sy9Var.d(false);
                }
            }
        }
    }

    public final void S(boolean z) {
        t99 t99Var;
        t99 t99Var2;
        t99 t99Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        jk3 jk3Var;
        int i4;
        if (this.B0 != z) {
            bl3 bl3Var = this.M0;
            if (z) {
                if (!bl3Var.getActionBar().z()) {
                    if (!bl3Var.getActionBar().f("search_view_pager")) {
                        this.I0 = bl3Var.getActionBar().r("search_view_pager");
                        if (bl3Var.X) {
                            ImageView imageView = new ImageView(getContext());
                            this.z0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.z0.setImageDrawable(new ge0(true));
                            asb.s(this.z0, brb.y8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = brb.z8;
                            asb.R(imageView2, brb.f0(brb.w0(null, i5, false), 1, -1), null, asb.M(i5), null);
                            this.z0.setOnClickListener(new uo8(this, (byte) 21));
                            this.I0.addView(this.z0, dve.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(hm.o());
                        e0a e0aVar = this.A0;
                        int i6 = brb.y8;
                        ou9 ou9Var = new ou9((byte) 14);
                        ou9 ou9Var2 = new ou9((byte) 15);
                        int P = asb.P(i6, -1, 0, 0.0f, null);
                        ou9Var2.a(P, e0aVar);
                        urb w = asb.w(101, e0aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = ou9Var;
                        w.o = ou9Var2;
                        w.m = false;
                        w.g = P;
                        r6 r6Var = this.I0;
                        e0a e0aVar2 = this.A0;
                        if (bl3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        r6Var.addView(e0aVar2, dve.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new a12((byte) 23));
                        r7 h = this.I0.h(203, 2131230880, hm.L(54.0f), nd6.M0(2131754796, null));
                        this.E0 = h;
                        if (h.getIconView() != null) {
                            asb.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.h(200, 2131232230, hm.L(54.0f), nd6.M0(2131754873, null));
                        this.G0 = this.I0.h(201, 2131232171, hm.L(54.0f), nd6.M0(2131750515, null));
                        this.H0 = this.I0.h(202, 2131232114, hm.L(54.0f), nd6.M0(2131751531, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                a0a a0aVar = this.e0;
                if (a0aVar != null && (jk3Var = a0aVar.V) != null && jk3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A0.getLayoutParams();
                if (bl3Var.X) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = hm.L(i2 + i3);
                e0a e0aVar3 = this.A0;
                e0aVar3.setLayoutParams(e0aVar3.getLayoutParams());
            }
            if (bl3Var.getActionBar().getBackButton() != null && (bl3Var.getActionBar().getBackButton().getDrawable() instanceof f47)) {
                ge0 ge0Var = new ge0(false);
                bl3Var.getActionBar().setBackButtonDrawable(ge0Var);
                ge0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                hm.t1(bl3Var.getParentActivity().getCurrentFocus());
                bl3Var.getActionBar().S(null, null);
                this.A0.a(hashMap.size(), false);
                r7 r7Var = this.E0;
                if (P()) {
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
            bl3Var.getActionBar().y();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof fi4) && (t99Var3 = ((fi4) getChildAt(i7)).d) != null) {
                    t99Var3.f();
                }
                if (getChildAt(i7) instanceof sy9) {
                    ((sy9) getChildAt(i7)).d(true);
                }
            }
            fi4 fi4Var = this.P0;
            if (fi4Var != null && (t99Var2 = fi4Var.d) != null) {
                t99Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof fi4) && (t99Var = ((fi4) view).d) != null) {
                    t99Var.f();
                }
            }
        }
    }

    public final void T() {
        this.W.l();
        m(false);
        nlc nlcVar = this.N;
        if (nlcVar != null) {
            nlcVar.y.f();
        }
    }

    @Override
    public final void a(rhb rhbVar, RectF rectF) {
        rhbVar.b = true;
    }

    @Override
    public final boolean d(wh4 wh4Var) {
        return this.C0.containsKey(wh4Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.g3;
        boolean z = false;
        c0a c0aVar = this.m0;
        if (i == i3) {
            if (ye7.t1(this.K0).M0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            c0aVar.X();
            c0aVar.O(true);
        } else if (i != op7.y1 && i != op7.r) {
            if (i == op7.V0) {
                this.r0.O(true);
            } else if (i == op7.A5) {
                Object obj = objArr[0];
                yz9 yz9Var = this.y0;
                if (obj == yz9Var.T) {
                    yz9Var.O(true);
                }
            }
        } else {
            c0aVar.X();
            c0aVar.O(true);
        }
    }

    @Override
    public final void e() {
        S(true);
    }

    @Override
    public final void g(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                u99 u99Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        u99Var = this.b0;
                    } else if (view == this.i0) {
                        u99Var = this.l0;
                    } else if (view == this.n0) {
                        u99Var = this.q0;
                    } else if (view == this.u0) {
                        u99Var = this.x0;
                    } else {
                        sy9 sy9Var = this.J0;
                        if (view == sy9Var) {
                            u99Var = sy9Var.b;
                        } else {
                            yl8 yl8Var = this.s0;
                            if (view == yl8Var) {
                                u99Var = yl8Var.c;
                            } else if (view instanceof fi4) {
                                u99Var = ((fi4) view).b;
                            }
                        }
                    }
                }
                if (u99Var != null) {
                    ul0.a(u99Var, canvas, rectF, u99Var, this);
                }
                if (view == frameLayout) {
                    fi4 fi4Var = this.P0;
                    if (fi4Var.getVisibility() == 0) {
                        fv fvVar = fi4Var.b;
                        ul0.a(fvVar, canvas, rectF, fvVar, this);
                    }
                }
            }
        }
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<vi4> getCurrentSearchFilters() {
        return this.D0;
    }

    public sy9 getDownloadsContainer() {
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

    public wlc getTabsView() {
        return this.N;
    }

    @Override
    public final void h(s67 s67Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        wh4 wh4Var = new wh4(s67Var.e1(), s67.B0(s67Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(wh4Var)) {
            hashMap.remove(wh4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(wh4Var, s67Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            S(false);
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
                boolean P = P();
                if (P) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    asb.x(this, animatedVectorDrawable, brb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (P) {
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
                        if (!((s67) hashMap.get((wh4) it.next())).Q) {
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
        if (view instanceof tha) {
            ((tha) view).b(hashMap.containsKey(wh4Var), true);
        } else if (view instanceof ema) {
            ((ema) view).b(i, hashMap.containsKey(wh4Var), true);
        } else if (view instanceof wha) {
            ((wha) view).f(hashMap.containsKey(wh4Var), true);
        } else if (view instanceof pha) {
            ((pha) view).e(hashMap.containsKey(wh4Var), true);
        } else if (view instanceof by2) {
            ((by2) view).c(hashMap.containsKey(wh4Var), true);
        } else if (view instanceof xg3) {
            ((xg3) view).e0(hashMap.containsKey(wh4Var), true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nba nbaVar = this.Z0;
        if (nbaVar != null) {
            nbaVar.a();
            this.Z0 = null;
        }
        nba nbaVar2 = new nba(op7.f(this.K0), this);
        nbaVar2.b(op7.g3);
        nbaVar2.b(op7.y1);
        nbaVar2.b(op7.r);
        nbaVar2.b(op7.V0);
        nbaVar2.b(op7.A5);
        this.Z0 = nbaVar2;
        this.h0 = true;
        c0a c0aVar = this.m0;
        if (c0aVar != null) {
            c0aVar.O(false);
        }
        vz9 vz9Var = this.r0;
        if (vz9Var != null) {
            vz9Var.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        nba nbaVar = this.Z0;
        if (nbaVar != null) {
            nbaVar.a();
            this.Z0 = null;
        }
    }

    @Override
    public final void q() {
        this.T0.K();
    }

    @Override
    public final void r(s67 s67Var) {
        this.M0.presentFragment(N(this.K0, s67Var));
        S(false);
    }

    public void setBlurredBackgroundDrawableFactory(lm0 lm0Var) {
        this.a1 = lm0Var;
    }

    public void setFilteredSearchViewDelegate(uh4 uh4Var) {
        this.O0 = uh4Var;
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
            if (getChildAt(i2) instanceof fi4) {
                ((fi4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof sy9) {
                ((sy9) getChildAt(i2)).a.b(i, z);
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
        nlc nlcVar = this.N;
        if (nlcVar != null) {
            nlcVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        boolean z;
        a0a a0aVar = this.e0;
        fi4 fi4Var = this.P0;
        if (i == 0) {
            if (fi4Var.getVisibility() == 0) {
                fi4Var.i(this.O0, false);
                a0aVar.B0 = null;
            } else {
                fi4Var.i(null, false);
                uh4 uh4Var = this.O0;
                a0aVar.B0 = uh4Var;
                if (uh4Var != null) {
                    ((gi3) uh4Var).g(false, null, a0aVar.z0, a0aVar.A0);
                }
            }
        } else if (view instanceof fi4) {
            if (i2 == 0 && fi4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((fi4) view).i(this.O0, z);
        }
        if (view2 instanceof fi4) {
            ((fi4) view2).i(null, false);
            return;
        }
        a0aVar.B0 = null;
        fi4Var.i(null, false);
    }

    @Override
    public final boolean u() {
        return this.B0;
    }
}
