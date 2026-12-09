package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class ei5 extends e implements zu7, ab4, View.OnClickListener, pad {
    public it4 E;
    public boolean F;
    public m91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public wn6 K;
    public final int L;
    public String M;
    public final int N;
    public final boolean O;
    public final boolean P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public boolean T;
    public boolean U;
    public final int V;
    public final boolean W;
    public final boolean X;
    public mi5 Y;
    public mi5 Z;
    public final byte a;
    public wn6 a0;
    public final bb4 b;
    public ArrayList b0;
    public final nn0 c;
    public mi5 c0;
    public ep4 d;
    public int d0;
    public k91 e;
    public qe8 e0;
    public bu4 f;
    public boolean f0;
    public final HashSet g0;
    public vh5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public hf9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final et3 q0;
    public ra6 r;
    public final v45 r0;
    public kbb s;
    public dqc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public ci5 w;
    public zh5 x;
    public yh5 y;

    public ei5(Bundle bundle) {
        super(bundle);
        byte b;
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        t63 t63Var = t63.h;
        this.b = new bb4(3, this, t63Var, 350L);
        this.c = new nn0(4, this, t63Var, 350L, false);
        this.a0 = new wn6();
        this.b0 = new ArrayList();
        this.g0 = new HashSet();
        this.m0 = -4;
        this.p0 = new Rect();
        ArrayList arrayList = new ArrayList(2);
        this.t0 = arrayList;
        RectF rectF = new RectF();
        this.u0 = rectF;
        RectF rectF2 = new RectF();
        this.v0 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        int i3 = bundle.getInt("chatType", 0);
        this.N = i3;
        this.O = bundle.getBoolean("forImport", false);
        boolean z = bundle.getBoolean("isAlwaysShare", false);
        this.P = z;
        boolean z2 = bundle.getBoolean("isNeverShare", false);
        this.Q = z2;
        boolean z3 = bundle.getBoolean("isCall", false);
        this.R = z3;
        boolean z4 = bundle.getBoolean("addToGroup", false);
        this.S = z4;
        this.V = bundle.getInt("chatAddType", 0);
        this.W = bundle.getBoolean("allowPremium", false);
        this.X = bundle.getBoolean("allowMiniapps", false);
        this.H = bundle.getLong("chatId");
        this.I = bundle.getLong("channelId");
        if (!z && !z2 && !z4) {
            if (z3) {
                this.L = getMessagesController().n4.H3.f() - 1;
            } else {
                if (i3 == 0) {
                    i = getMessagesController().S2;
                } else {
                    i = getMessagesController().R2;
                }
                this.L = i;
            }
        } else {
            this.L = 0;
        }
        if (i2 >= 31) {
            this.q0 = new et3(false);
            this.r0 = new v45(null);
            return;
        }
        this.q0 = null;
        this.r0 = null;
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.Qi));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.n6));
        hashSet.add(Integer.valueOf(nwb.Pi));
        hashSet.add(Integer.valueOf(nwb.Oi));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override
    public final a createActionBar(Context context) {
        a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        return createActionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        this.U = false;
        this.T = false;
        this.b0.clear();
        this.a0.b();
        this.c0 = null;
        boolean z = this.S;
        int i3 = this.N;
        if (i3 == 2) {
            this.F = true;
        } else {
            this.F = !z;
        }
        this.actionBar.setBackgroundColor(0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.M);
        boolean z2 = this.Q;
        boolean z3 = this.P;
        boolean z4 = this.R;
        if (!isEmpty) {
            this.actionBar.setTitle(this.M);
        } else if (i3 == 2) {
            this.actionBar.setTitle(kh6.M0(2131752500, null));
        } else if (z4) {
            this.actionBar.setTitle(kh6.M0(2131748023, null));
        } else if (z) {
            int i4 = (this.I > 0L ? 1 : (this.I == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(kh6.M0(2131752500, null));
            } else {
                aVar.setTitle(kh6.M0(2131749238, null));
            }
        } else {
            int i5 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(kh6.M0(2131750763, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(kh6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(kh6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(kh6.M0(2131750687, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(kh6.M0(2131748027, null));
                } else {
                    aVar3.setTitle(kh6.M0(2131748025, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131748008;
                } else {
                    i = 2131748024;
                }
                aVar4.setTitle(kh6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 23));
        this.f = new bu4(context, this.resourceProvider);
        kd kdVar = new kd((byte) 26, context, this);
        this.fragmentView = kdVar;
        kdVar.setFocusableInTouchMode(true);
        kdVar.setDescendantFocusability(131072);
        vh5 vh5Var = new vh5(this, context, this.currentAccount);
        this.h = vh5Var;
        vh5Var.setDelegate(new rh5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new sh5(this, (byte) 1));
        vh5 vh5Var2 = this.h;
        this.a0 = vh5Var2.b;
        this.b0 = vh5Var2.c;
        w0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 12));
        this.f.r.setOnKeyListener(new wh5(this, (byte) 0));
        this.f.r.addTextChangedListener(new d7(this, (byte) 27));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            t0(arrayList, this.k0, this.l0);
        }
        bo4 bo4Var = new bo4(context, null);
        bo4Var.setViewType(6);
        bo4Var.x = false;
        kbb kbbVar = new kbb(context, bo4Var, 1, null);
        this.s = kbbVar;
        kbbVar.addView(bo4Var);
        this.s.e(true, false);
        this.s.d.setText(kh6.M0(2131747837, null));
        this.r = new ra6(1, false);
        hf9 hf9Var = new hf9(context, null);
        this.n = hf9Var;
        hf9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        hf9 hf9Var2 = this.n;
        ci5 ci5Var = new ci5(this, context);
        this.w = ci5Var;
        hf9Var2.setAdapter(ci5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        hf9 hf9Var3 = this.n;
        if (kh6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        hf9Var3.setVerticalScrollbarPosition(i2);
        hf9 hf9Var4 = this.n;
        float f = -this.a;
        kdVar.addView(hf9Var4, k1f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        kdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new qq2(this, (byte) 19));
        hf9 hf9Var5 = this.n;
        hf9Var5.X1 = true;
        hf9Var5.Y1 = false;
        it4 it4Var = new it4(this.resourceProvider, context, false);
        this.E = it4Var;
        if (!z2 && !z3 && !z) {
            oe0 oe0Var = new oe0(false);
            oe0Var.l = (short) 180;
            oe0Var.invalidateSelf();
            this.E.c.setImageDrawable(oe0Var);
        } else {
            it4Var.c.setImageResource(2131231201);
        }
        if (!z4) {
            kdVar.addView(this.E, it4.b());
        }
        this.E.setOnClickListener(new sh5(this, (byte) 2));
        this.E.e(this.F, false);
        this.E.setContentDescription(kh6.M0(2131747920, null));
        if (z4) {
            this.G = new m91(this, context);
            View view = new View(context);
            lxb.h(nwb.d7, this.resourceProvider, view);
            this.G.addView(view, k1f.d(-1, 1.0f / bm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), bm.M(14.0f));
            this.G.addView(linearLayout, k1f.e(-1, -2, 87));
            l61 l61Var = new l61(this.resourceProvider, context, true);
            l61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new wo2(2131232648, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) kh6.M0(2131749219, null));
            l61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(l61Var, k1f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            l61Var.setOnClickListener(new sh5(this, (byte) 3));
            l61 l61Var2 = new l61(this.resourceProvider, context, true);
            l61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new wo2(2131232650, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) kh6.M0(2131749220, null));
            l61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(l61Var2, k1f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            l61Var2.setOnClickListener(new sh5(this, (byte) 4));
            kdVar.addView(this.G, k1f.e(-1, -2, 87));
            i0();
        }
        x0();
        ep4 ep4Var = new ep4(this, context);
        this.d = ep4Var;
        kdVar.addView(ep4Var, k1f.e(-1, 0, 48));
        kdVar.addView(this.actionBar);
        kdVar.addView(this.f, k1f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        kdVar.addView(this.h);
        hf9 hf9Var6 = this.n;
        Objects.requireNonNull(hf9Var6);
        this.s0 = new dqc(hf9Var6, kdVar, new uh5(hf9Var6, (byte) 0));
        this.n.H0(new th5(this, (byte) 3));
        k91 k91Var = new k91(context, this.parentLayout);
        this.e = k91Var;
        ((nn0) k91Var.c).a(false, false);
        kdVar.addView(this.e, k1f.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        rh5 rh5Var = new rh5(this, (byte) 3);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(view2, rh5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.N) {
            ci5 ci5Var = this.w;
            if (ci5Var != null) {
                ci5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = xi7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof ni5) {
                            ((ni5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == dv7.T) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        et3 et3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (et3Var = this.q0) != null) {
            int M = bm.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + bm.M(48.0f) + this.d0;
            RectF rectF = this.u0;
            rectF.set(0.0f, 0.0f, this.fragmentView.getMeasuredWidth(), measuredHeight);
            float f = -M;
            rectF.inset(0.0f, f);
            if (this.G != null) {
                RectF rectF2 = this.v0;
                rectF2.set(0.0f, this.fragmentView.getMeasuredHeight() - this.G.getMeasuredHeight(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                rectF2.inset(0.0f, f);
            }
            if (this.G != null && this.c.e > 0.0f) {
                i = 2;
            } else {
                i = 1;
            }
            et3Var.g(i, this.t0);
            et3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l7));
        arrayList.add(new nxb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m7));
        arrayList.add(new nxb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n7));
        arrayList.add(new nxb(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(this.n, 4, new Class[]{ni5.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.Pi));
        arrayList.add(new nxb(this.n, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.i7));
        arrayList.add(new nxb(this.n, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.j7));
        arrayList.add(new nxb(this.n, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.k7));
        arrayList.add(new nxb(this.h.getSpansContainer(), 0, new Class[]{mi5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ri));
        arrayList.add(new nxb(this.h.getSpansContainer(), 0, new Class[]{mi5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Si));
        arrayList.add(new nxb(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
        arrayList.add(new nxb(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.y6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final boolean h0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei5.h0(boolean):boolean");
    }

    public final void i0() {
        int i;
        m91 m91Var = this.G;
        if (m91Var == null) {
            return;
        }
        float f = this.c.e;
        m91Var.setTranslationY((1.0f - f) * bm.M(12.0f));
        this.G.setAlpha(f);
        m91 m91Var2 = this.G;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        m91Var2.setVisibility(i);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        it4 it4Var = this.E;
        if (it4Var != null) {
            it4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void k0() {
        if (this.n.e1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.n0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + bm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = j07.x(b, this.n.getMeasuredHeight(), (int) ((bm.M(76.0f) + i) * this.c.e));
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void l0() {
        int i;
        byte b;
        if (this.R) {
            i = bm.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + bm.M(b + 48) + ((int) this.b.f), 0, bm.M(this.a) + this.n0 + i);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void m0() {
        String M0;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        int childCount = this.n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof ni5) {
                ni5 ni5Var = (ni5) childAt;
                Object object = ni5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            if (this.Y != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ni5Var.c(z2, true);
                            ni5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.Z != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ni5Var.c(z, true);
                            ni5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    wn6 wn6Var = this.K;
                    if (wn6Var != null && wn6Var.h(j) >= 0) {
                        ni5Var.c(true, false);
                        ni5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.a0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ni5Var.c(z3, true);
                        ni5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof bb5) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    bb5 bb5Var = (bb5) childAt;
                    if (this.Y == null && this.a0.i()) {
                        M0 = "";
                    } else {
                        M0 = kh6.M0(2131751415, null);
                    }
                    bb5Var.a(M0, new sh5(this, (byte) 0));
                }
            }
        }
    }

    public final void n0(Canvas canvas, RectF rectF, Paint paint) {
        v45 v45Var;
        canvas.drawRect(rectF, paint);
        if (bna.f() && (v45Var = this.r0) != null) {
            v45Var.J(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    public final HashSet o0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a0.m(); i++) {
            hashSet.add(Long.valueOf(this.a0.j(i)));
        }
        return hashSet;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!h0(z)) {
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(View view) {
        mi5 mi5Var = (mi5) view;
        if (mi5Var.E) {
            this.c0 = null;
            this.h.c(mi5Var);
            x0();
            m0();
            return;
        }
        mi5 mi5Var2 = this.c0;
        if (mi5Var2 != null) {
            mi5Var2.a();
        }
        this.c0 = mi5Var;
        mi5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, dv7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            bu4 bu4Var = this.f;
            if (bu4Var != null) {
                bu4Var.updateColors();
            }
            it4 it4Var = this.E;
            if (it4Var != null) {
                it4Var.updateColors();
            }
            y0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void p(sbd sbdVar) {
        this.o0 = sbdVar.a.f(8).d;
        j0();
    }

    public final void p0(Context context, View view, int i) {
        long j;
        String str;
        e41 K;
        boolean z;
        ci5 ci5Var = this.w;
        if (i == ci5Var.x) {
            int i2 = this.currentAccount;
            iwb iwbVar = this.resourceProvider;
            th5 th5Var = new th5(this, (byte) 0);
            de deVar = new de(3, null, context);
            deVar.r(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new nv0(i2, deVar, context, iwbVar, th5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && ci5Var.G != 0 && !ci5Var.n) {
            TLRPC.ChatFull chatFull = this.J;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            qe8 qe8Var = new qe8(context, this, chatFull, this.H, z);
            this.e0 = qe8Var;
            showDialog(qe8Var);
        } else if (view instanceof ni5) {
            ni5 ni5Var = (ni5) view;
            if (ni5Var.r) {
                mi5 mi5Var = this.Y;
                if (mi5Var == null) {
                    mi5 mi5Var2 = new mi5(this.f.r.getContext(), "premium");
                    this.Y = mi5Var2;
                    this.h.a(mi5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(mi5Var);
                    this.Y = null;
                }
                m0();
            } else if (ni5Var.s) {
                mi5 mi5Var3 = this.Z;
                if (mi5Var3 == null) {
                    mi5 mi5Var4 = new mi5(this.f.r.getContext(), "miniapps");
                    this.Z = mi5Var4;
                    this.h.a(mi5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(mi5Var3);
                    this.Z = null;
                }
                m0();
            } else {
                Object object = ni5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                wn6 wn6Var = this.K;
                if (wn6Var == null || wn6Var.h(j) < 0) {
                    if (ni5Var.P) {
                        int i3 = -this.m0;
                        this.m0 = i3;
                        bm.D3(i3, ni5Var, null);
                        gy0.APP_ERROR.a();
                        if (j >= 0) {
                            str = bkc.r(xi7.s1(this.currentAccount).X1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (xi7.s1(this.currentAccount).N3()) {
                            K = m41.b0(this).Q(2131624214, 36, bm.V2(kh6.a0(null, null, 2131743348, str)));
                        } else {
                            K = m41.b0(this).K(2131624214, bm.V2(kh6.a0(null, null, 2131743348, str)), kh6.M0(2131743347, null), new th5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    mi5 mi5Var5 = (mi5) this.a0.f(j);
                    if (mi5Var5 != null) {
                        this.h.c(mi5Var5);
                    } else {
                        int i4 = this.L;
                        if (i4 == 0 || this.a0.m() != i4) {
                            if (this.N == 0 && this.a0.m() == getMessagesController().Q2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = kh6.M0(2131689472, null);
                                de deVar2 = alertDialog$Builder.a;
                                deVar2.S = M0;
                                deVar2.U = kh6.M0(2131744958, null);
                                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                showDialog(deVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.S && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                m41.b0(this).t(kh6.M0(2131753094, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = we2.w(4, M02);
                                        de deVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            deVar3.S = kh6.M0(2131754454, null);
                                            deVar3.U = kh6.M0(2131754453, null);
                                            alertDialog$Builder2.j(kh6.M0(2131754459, null), new g64(this, user, (byte) 6));
                                            alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                        } else {
                                            deVar3.U = kh6.M0(2131752540, null);
                                            alertDialog$Builder2.j(kh6.M0(2131747497, null), null);
                                        }
                                        showDialog(deVar3);
                                        return;
                                    }
                                }
                                getMessagesController().j4(user, !this.U, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().b4((TLRPC.Chat) object, !this.U);
                            }
                            mi5 mi5Var6 = new mi5(this.f.r.getContext(), object);
                            this.h.a(mi5Var6);
                            mi5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    x0();
                    if (!this.U && !this.T) {
                        m0();
                    } else {
                        bm.H3(this.f.r);
                    }
                    if (this.f.r.length() > 0) {
                        this.f.r.setText((CharSequence) null);
                    }
                }
            }
        }
    }

    public final void q0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.a0.j(i2))));
        }
        yh5 yh5Var = this.y;
        if (yh5Var != null) {
            yh5Var.h(i, arrayList);
        }
        finishFragment();
    }

    public final boolean s0() {
        boolean z;
        int M;
        int M2;
        boolean i = this.a0.i();
        boolean z2 = this.S;
        int i2 = this.N;
        boolean z3 = false;
        if (!i || i2 == 2 || !z2) {
            long j = this.H;
            if (z2) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String G = kh6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i3)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(sx2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    xi7 messagesController = getMessagesController();
                    if (j == 0) {
                        j = this.I;
                    }
                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                    String str = "";
                    if (this.a0.m() > 5) {
                        int m = this.a0.m();
                        if (M0 != null) {
                            str = M0.title;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(kh6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.a0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new pgc(bm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        deVar.U = spannableStringBuilder;
                    } else {
                        if (M0 != null) {
                            str = M0.title;
                        }
                        deVar.U = bm.V2(kh6.a0(null, null, 2131754392, sb, str));
                    }
                    ri2[] ri2VarArr = new ri2[1];
                    if (!we2.T(M0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ri2 ri2Var = new ri2(1, this.resourceProvider, getParentActivity());
                        ri2VarArr[0] = ri2Var;
                        ri2Var.setBackground(nwb.M0(false));
                        ri2VarArr[0].setMultiline(true);
                        if (this.a0.m() == 1) {
                            ri2VarArr[0].e(bm.V2(kh6.a0(null, null, 2131754386, bkc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                        } else {
                            ri2VarArr[0].e(kh6.M0(2131754391, null), "", true, false, false);
                        }
                        ri2 ri2Var2 = ri2VarArr[0];
                        if (kh6.a0) {
                            M = bm.M(16.0f);
                        } else {
                            M = bm.M(8.0f);
                        }
                        if (kh6.a0) {
                            M2 = bm.M(8.0f);
                        } else {
                            M2 = bm.M(16.0f);
                        }
                        ri2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(ri2VarArr[0], k1f.o(-1, -2));
                        ri2VarArr[0].setOnClickListener(new df(ri2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(kh6.M0(2131754479, null), new g64(this, ri2VarArr, (byte) 7));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    showDialog(deVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.a0.m(); i4++) {
                    arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.a0.j(i4)))));
                }
                xi7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                    tL_channels_inviteToChannel.channel = messagesController2.h1(j);
                    tL_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new pe7(messagesController2, tL_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(dv7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new kw1(bundle), true);
                return true;
            } else if (this.F) {
                if (z2) {
                    q0(0);
                    return true;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < this.a0.m(); i5++) {
                    arrayList2.add(Long.valueOf(this.a0.j(i5)));
                }
                if (!this.P && !this.Q) {
                    Bundle bundle2 = new Bundle();
                    int size = arrayList2.size();
                    long[] jArr = new long[size];
                    for (int i6 = 0; i6 < size; i6++) {
                        jArr[i6] = ((Long) arrayList2.get(i6)).longValue();
                    }
                    bundle2.putLongArray("result", jArr);
                    bundle2.putInt("chatType", i2);
                    bundle2.putBoolean("forImport", this.O);
                    presentFragment(new ki5(bundle2));
                    return true;
                }
                zh5 zh5Var = this.x;
                if (zh5Var != null) {
                    if (this.Y != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.Z != null) {
                        z3 = true;
                    }
                    zh5Var.a(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            l0();
            bu4 bu4Var = this.f;
            bb4 bb4Var2 = this.b;
            bu4Var.setTranslationY(bb4Var2.f);
            k0();
            this.e.setTranslationY(bm.M(48.0f) + bb4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((nn0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            i0();
            k0();
        }
    }

    public final void t0(ArrayList arrayList, boolean z, boolean z2) {
        Object X1;
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        vh5 vh5Var = this.h;
        if (vh5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        mi5 mi5Var = this.Y;
        if (z) {
            if (mi5Var == null) {
                mi5 mi5Var2 = new mi5(getParentActivity(), "premium");
                this.Y = mi5Var2;
                this.h.a(mi5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (mi5Var != null) {
            vh5Var.c(mi5Var);
            this.Y = null;
        }
        mi5 mi5Var3 = this.Z;
        if (z2) {
            if (mi5Var3 == null) {
                mi5 mi5Var4 = new mi5(getParentActivity(), "miniApps");
                this.Z = mi5Var4;
                this.h.a(mi5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (mi5Var3 != null) {
            this.h.c(mi5Var3);
            this.Z = null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            long longValue = l.longValue();
            if (longValue < 0) {
                X1 = getMessagesController().M0(Long.valueOf(-longValue));
            } else {
                X1 = getMessagesController().X1(l);
            }
            if (X1 != null) {
                mi5 mi5Var5 = new mi5(getParentActivity(), X1);
                this.h.a(mi5Var5);
                mi5Var5.setOnClickListener(this);
            }
        }
        eu4 eu4Var = this.h.d;
        AnimatorSet animatorSet = eu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            eu4Var.a.setupEndValues();
            eu4Var.a.cancel();
        }
        bm.Y3(this.n);
    }

    public final void u0(int i) {
        if (this.isPaused) {
            return;
        }
        bm.L(this.n, new v23(this, i, (byte) 17));
    }

    public final void v0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void w0() {
        ci5 ci5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.N == 2) {
            n7Var.setHint(kh6.M0(2131754389, null));
        } else if (!this.S && ((ci5Var = this.w) == null || ci5Var.H != 0)) {
            if (!this.P && !this.Q) {
                if (this.R) {
                    n7Var.setHint(kh6.M0(2131748022, null));
                    return;
                } else {
                    n7Var.setHint(kh6.M0(2131745259, null));
                    return;
                }
            }
            n7Var.setHint(kh6.M0(2131745432, null));
        } else {
            n7Var.setHint(kh6.M0(2131745433, null));
        }
    }

    public final void x0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(kh6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(kh6.a0(null, null, 2131748354, kh6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(kh6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
                }
            }
        }
        if (i != 2 && z2) {
            if (this.F && this.b0.isEmpty()) {
                this.E.e(false, true);
                this.F = false;
            } else if (!this.F && !this.b0.isEmpty()) {
                this.E.e(true, true);
                this.F = true;
            }
        }
    }

    public final void y0() {
        try {
            hf9 hf9Var = this.n;
            if (hf9Var != null) {
                hf9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            vh5 vh5Var = this.h;
            if (vh5Var != null && vh5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof mi5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void Q() {
    }

    public void r0(HashSet hashSet) {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void D(float f, int i) {
    }
}
