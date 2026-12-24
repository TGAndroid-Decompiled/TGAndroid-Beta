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
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class pj5 extends e implements tw7, nb4, View.OnClickListener, xfd {
    public wt4 E;
    public boolean F;
    public m91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public kp6 K;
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
    public wj5 Y;
    public wj5 Z;
    public final byte a;
    public kp6 a0;
    public final ob4 b;
    public ArrayList b0;
    public final mn0 c;
    public wj5 c0;
    public es1 d;
    public int d0;
    public k91 e;
    public dh8 e0;
    public ou4 f;
    public boolean f0;
    public final HashSet g0;
    public gj5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public bi9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final wt3 q0;
    public cc6 r;
    public final y55 r0;
    public teb s;
    public fvc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public nj5 w;
    public kj5 x;
    public jj5 y;

    public pj5(Bundle bundle) {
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
        a73 a73Var = a73.h;
        this.b = new ob4(3, this, a73Var, 350L);
        this.c = new mn0(4, this, a73Var, 350L, false);
        this.a0 = new kp6();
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
                this.L = getMessagesController().n4.L3.f() - 1;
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
            this.q0 = new wt3(false);
            this.r0 = new y55(null);
            return;
        }
        this.q0 = null;
        this.r0 = null;
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.Ki));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.h6));
        hashSet.add(Integer.valueOf(p0c.Ji));
        hashSet.add(Integer.valueOf(p0c.Ii));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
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
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.M);
        boolean z2 = this.Q;
        boolean z3 = this.P;
        boolean z4 = this.R;
        if (!isEmpty) {
            this.actionBar.setTitle(this.M);
        } else if (i3 == 2) {
            this.actionBar.setTitle(wi6.M0(2131752501, null));
        } else if (z4) {
            this.actionBar.setTitle(wi6.M0(2131747950, null));
        } else if (z) {
            int i4 = (this.I > 0L ? 1 : (this.I == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(wi6.M0(2131752501, null));
            } else {
                aVar.setTitle(wi6.M0(2131749172, null));
            }
        } else {
            int i5 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(wi6.M0(2131750761, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(wi6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(wi6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(wi6.M0(2131750685, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(wi6.M0(2131747954, null));
                } else {
                    aVar3.setTitle(wi6.M0(2131747952, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131747935;
                } else {
                    i = 2131747951;
                }
                aVar4.setTitle(wi6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 24));
        this.f = new ou4(context, this.resourceProvider);
        kd kdVar = new kd((byte) 26, context, this);
        this.fragmentView = kdVar;
        kdVar.setFocusableInTouchMode(true);
        kdVar.setDescendantFocusability(131072);
        gj5 gj5Var = new gj5(this, context, this.currentAccount);
        this.h = gj5Var;
        gj5Var.setDelegate(new cj5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new dj5(this, (byte) 1));
        gj5 gj5Var2 = this.h;
        this.a0 = gj5Var2.b;
        this.b0 = gj5Var2.c;
        x0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 13));
        this.f.r.setOnKeyListener(new hj5(this, (byte) 0));
        this.f.r.addTextChangedListener(new d7(this, (byte) 26));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            u0(arrayList, this.k0, this.l0);
        }
        po4 po4Var = new po4(context, null);
        po4Var.setViewType(6);
        po4Var.x = false;
        teb tebVar = new teb(context, po4Var, 1, null);
        this.s = tebVar;
        tebVar.addView(po4Var);
        this.s.e(true, false);
        this.s.d.setText(wi6.M0(2131747764, null));
        this.r = new cc6(1, false);
        bi9 bi9Var = new bi9(context, null);
        this.n = bi9Var;
        bi9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        bi9 bi9Var2 = this.n;
        nj5 nj5Var = new nj5(this, context);
        this.w = nj5Var;
        bi9Var2.setAdapter(nj5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        bi9 bi9Var3 = this.n;
        if (wi6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        bi9Var3.setVerticalScrollbarPosition(i2);
        bi9 bi9Var4 = this.n;
        float f = -this.a;
        kdVar.addView(bi9Var4, n6f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        kdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new zq2(this, (byte) 19));
        bi9 bi9Var5 = this.n;
        bi9Var5.X1 = true;
        bi9Var5.Y1 = false;
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.E = wt4Var;
        if (!z2 && !z3 && !z) {
            pe0 pe0Var = new pe0(false);
            pe0Var.l = (short) 180;
            pe0Var.invalidateSelf();
            this.E.c.setImageDrawable(pe0Var);
        } else {
            wt4Var.c.setImageResource(2131231203);
        }
        if (!z4) {
            kdVar.addView(this.E, wt4.b());
        }
        this.E.setOnClickListener(new dj5(this, (byte) 2));
        this.E.e(this.F, false);
        this.E.setContentDescription(wi6.M0(2131747847, null));
        if (z4) {
            this.G = new m91(this, context);
            View view = new View(context);
            r1c.h(p0c.X6, this.resourceProvider, view);
            this.G.addView(view, n6f.d(-1, 1.0f / bm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), bm.M(14.0f));
            this.G.addView(linearLayout, n6f.e(-1, -2, 87));
            l61 l61Var = new l61(this.resourceProvider, context, true);
            l61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new gp2(2131232652, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) wi6.M0(2131749153, null));
            l61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(l61Var, n6f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            l61Var.setOnClickListener(new dj5(this, (byte) 3));
            l61 l61Var2 = new l61(this.resourceProvider, context, true);
            l61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new gp2(2131232654, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) wi6.M0(2131749154, null));
            l61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(l61Var2, n6f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            l61Var2.setOnClickListener(new dj5(this, (byte) 4));
            kdVar.addView(this.G, n6f.e(-1, -2, 87));
            i0();
        }
        y0();
        es1 es1Var = new es1(this, context);
        this.d = es1Var;
        kdVar.addView(es1Var, n6f.e(-1, 0, 48));
        kdVar.addView(this.actionBar);
        kdVar.addView(this.f, n6f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        kdVar.addView(this.h);
        bi9 bi9Var6 = this.n;
        Objects.requireNonNull(bi9Var6);
        this.s0 = new fvc(bi9Var6, kdVar, new fj5(bi9Var6, (byte) 0));
        this.n.J0(new ej5(this, (byte) 3));
        k91 k91Var = new k91(context, this.parentLayout);
        this.e = k91Var;
        ((mn0) k91Var.c).a(false, false);
        kdVar.addView(this.e, n6f.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        cj5 cj5Var = new cj5(this, (byte) 3);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(view2, cj5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.N) {
            nj5 nj5Var = this.w;
            if (nj5Var != null) {
                nj5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = pk7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof xj5) {
                            ((xj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == xw7.T) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        wt3 wt3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (wt3Var = this.q0) != null) {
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
            wt3Var.g(i, this.t0);
            wt3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(this.n, 4, new Class[]{xj5.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.Ji));
        arrayList.add(new t1c(this.n, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.c7));
        arrayList.add(new t1c(this.n, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.d7));
        arrayList.add(new t1c(this.n, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.e7));
        arrayList.add(new t1c(this.h.getSpansContainer(), 0, new Class[]{wj5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Li));
        arrayList.add(new t1c(this.h.getSpansContainer(), 0, new Class[]{wj5.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Mi));
        arrayList.add(new t1c(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
        arrayList.add(new t1c(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.s6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final boolean h0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj5.h0(boolean):boolean");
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
        wt4 wt4Var = this.E;
        if (wt4Var != null) {
            wt4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void k0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.n0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + bm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = j47.x(b, this.n.getMeasuredHeight(), (int) ((bm.M(76.0f) + i) * this.c.e));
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
            if (childAt instanceof xj5) {
                xj5 xj5Var = (xj5) childAt;
                Object object = xj5Var.getObject();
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
                            xj5Var.c(z2, true);
                            xj5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.Z != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            xj5Var.c(z, true);
                            xj5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    kp6 kp6Var = this.K;
                    if (kp6Var != null && kp6Var.h(j) >= 0) {
                        xj5Var.c(true, false);
                        xj5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.a0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        xj5Var.c(z3, true);
                        xj5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof ec5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    ec5 ec5Var = (ec5) childAt;
                    if (this.Y == null && this.a0.i()) {
                        M0 = "";
                    } else {
                        M0 = wi6.M0(2131751413, null);
                    }
                    ec5Var.a(M0, new dj5(this, (byte) 0));
                }
            }
        }
    }

    public final void n0(Canvas canvas, RectF rectF, Paint paint) {
        y55 y55Var;
        canvas.drawRect(rectF, paint);
        if (hqa.f() && (y55Var = this.r0) != null) {
            y55Var.f(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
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
        wj5 wj5Var = (wj5) view;
        if (wj5Var.E) {
            this.c0 = null;
            this.h.c(wj5Var);
            y0();
            m0();
            return;
        }
        wj5 wj5Var2 = this.c0;
        if (wj5Var2 != null) {
            wj5Var2.a();
        }
        this.c0 = wj5Var;
        wj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, xw7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ou4 ou4Var = this.f;
            if (ou4Var != null) {
                ou4Var.updateColors();
            }
            wt4 wt4Var = this.E;
            if (wt4Var != null) {
                wt4Var.updateColors();
            }
            z0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void p(bhd bhdVar) {
        this.o0 = bhdVar.a.f(8).d;
        j0();
    }

    public final HashSet p0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a0.m(); i++) {
            hashSet.add(Long.valueOf(this.a0.j(i)));
        }
        return hashSet;
    }

    public final void q0(Context context, View view, int i) {
        long j;
        String str;
        b41 K;
        boolean z;
        nj5 nj5Var = this.w;
        if (i == nj5Var.x) {
            int i2 = this.currentAccount;
            k0c k0cVar = this.resourceProvider;
            ej5 ej5Var = new ej5(this, (byte) 0);
            de deVar = new de(3, null, context);
            deVar.r(500L);
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_createConferenceCall, new jv0(i2, deVar, context, k0cVar, ej5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && nj5Var.G != 0 && !nj5Var.n) {
            TLRPC.ChatFull chatFull = this.J;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            dh8 dh8Var = new dh8(context, this, chatFull, this.H, z);
            this.e0 = dh8Var;
            showDialog(dh8Var);
        } else if (view instanceof xj5) {
            xj5 xj5Var = (xj5) view;
            if (xj5Var.r) {
                wj5 wj5Var = this.Y;
                if (wj5Var == null) {
                    wj5 wj5Var2 = new wj5(this.f.r.getContext(), "premium");
                    this.Y = wj5Var2;
                    this.h.a(wj5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(wj5Var);
                    this.Y = null;
                }
                m0();
            } else if (xj5Var.s) {
                wj5 wj5Var3 = this.Z;
                if (wj5Var3 == null) {
                    wj5 wj5Var4 = new wj5(this.f.r.getContext(), "miniapps");
                    this.Z = wj5Var4;
                    this.h.a(wj5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(wj5Var3);
                    this.Z = null;
                }
                m0();
            } else {
                Object object = xj5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                kp6 kp6Var = this.K;
                if (kp6Var == null || kp6Var.h(j) < 0) {
                    if (xj5Var.P) {
                        int i3 = -this.m0;
                        this.m0 = i3;
                        bm.E3(i3, xj5Var, null);
                        cy0.APP_ERROR.a();
                        if (j >= 0) {
                            str = moc.r(pk7.u1(this.currentAccount).Z1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (pk7.u1(this.currentAccount).P3()) {
                            K = j41.b0(this).Q(2131624215, 36, bm.W2(wi6.a0(null, null, 2131743237, str)));
                        } else {
                            K = j41.b0(this).K(2131624215, bm.W2(wi6.a0(null, null, 2131743237, str)), wi6.M0(2131743236, null), new ej5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    wj5 wj5Var5 = (wj5) this.a0.f(j);
                    if (wj5Var5 != null) {
                        this.h.c(wj5Var5);
                    } else {
                        int i4 = this.L;
                        if (i4 == 0 || this.a0.m() != i4) {
                            if (this.N == 0 && this.a0.m() == getMessagesController().Q2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = wi6.M0(2131689472, null);
                                de deVar2 = alertDialog$Builder.a;
                                deVar2.S = M0;
                                deVar2.U = wi6.M0(2131744849, null);
                                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                showDialog(deVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.S && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                j41.b0(this).t(wi6.M0(2131753095, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = bf2.w(4, M02);
                                        de deVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            deVar3.S = wi6.M0(2131754454, null);
                                            deVar3.U = wi6.M0(2131754453, null);
                                            alertDialog$Builder2.j(wi6.M0(2131754459, null), new t64(this, user, (byte) 7));
                                            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                        } else {
                                            deVar3.U = wi6.M0(2131752541, null);
                                            alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                                        }
                                        showDialog(deVar3);
                                        return;
                                    }
                                }
                                getMessagesController().l4(user, !this.U, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().d4((TLRPC.Chat) object, !this.U);
                            }
                            wj5 wj5Var6 = new wj5(this.f.r.getContext(), object);
                            this.h.a(wj5Var6);
                            wj5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    y0();
                    if (!this.U && !this.T) {
                        m0();
                    } else {
                        bm.I3(this.f.r);
                    }
                    if (this.f.r.length() > 0) {
                        this.f.r.setText((CharSequence) null);
                    }
                }
            }
        }
    }

    public final void r0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().Z1(Long.valueOf(this.a0.j(i2))));
        }
        jj5 jj5Var = this.y;
        if (jj5Var != null) {
            jj5Var.h(i, arrayList);
        }
        finishFragment();
    }

    public final boolean t0() {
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
                    String G = wi6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.a0.j(i3)));
                        if (Z1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(yx2.m(0, Z1.first_name, Z1.last_name));
                            sb.append("**");
                        }
                    }
                    pk7 messagesController = getMessagesController();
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
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.W2(wi6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.a0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new vkc(bm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        deVar.U = spannableStringBuilder;
                    } else {
                        if (M0 != null) {
                            str = M0.title;
                        }
                        deVar.U = bm.W2(wi6.a0(null, null, 2131754392, sb, str));
                    }
                    dj2[] dj2VarArr = new dj2[1];
                    if (!bf2.T(M0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        dj2 dj2Var = new dj2(1, this.resourceProvider, getParentActivity());
                        dj2VarArr[0] = dj2Var;
                        dj2Var.setBackground(p0c.L0(false));
                        dj2VarArr[0].setMultiline(true);
                        if (this.a0.m() == 1) {
                            dj2VarArr[0].e(bm.W2(wi6.a0(null, null, 2131754386, moc.k(getMessagesController().Z1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                        } else {
                            dj2VarArr[0].e(wi6.M0(2131754391, null), "", true, false, false);
                        }
                        dj2 dj2Var2 = dj2VarArr[0];
                        if (wi6.a0) {
                            M = bm.M(16.0f);
                        } else {
                            M = bm.M(8.0f);
                        }
                        if (wi6.a0) {
                            M2 = bm.M(8.0f);
                        } else {
                            M2 = bm.M(16.0f);
                        }
                        dj2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(dj2VarArr[0], n6f.o(-1, -2));
                        dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(wi6.M0(2131754479, null), new t64(this, dj2VarArr, (byte) 8));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    showDialog(deVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.a0.m(); i4++) {
                    arrayList.add(getMessagesController().s1(getMessagesController().Z1(Long.valueOf(this.a0.j(i4)))));
                }
                pk7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLMethod_channels_inviteToChannel tLMethod_channels_inviteToChannel = new TLMethod_channels_inviteToChannel();
                    tLMethod_channels_inviteToChannel.channel = messagesController2.h1(j);
                    tLMethod_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tLMethod_channels_inviteToChannel, new ig7(messagesController2, tLMethod_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(xw7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zv1(bundle), true);
                return true;
            } else if (this.F) {
                if (z2) {
                    r0(0);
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
                    presentFragment(new uj5(bundle2));
                    return true;
                }
                kj5 kj5Var = this.x;
                if (kj5Var != null) {
                    if (this.Y != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.Z != null) {
                        z3 = true;
                    }
                    kj5Var.b(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    public final void u0(ArrayList arrayList, boolean z, boolean z2) {
        Object Z1;
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        gj5 gj5Var = this.h;
        if (gj5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        wj5 wj5Var = this.Y;
        if (z) {
            if (wj5Var == null) {
                wj5 wj5Var2 = new wj5(getParentActivity(), "premium");
                this.Y = wj5Var2;
                this.h.a(wj5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (wj5Var != null) {
            gj5Var.c(wj5Var);
            this.Y = null;
        }
        wj5 wj5Var3 = this.Z;
        if (z2) {
            if (wj5Var3 == null) {
                wj5 wj5Var4 = new wj5(getParentActivity(), "miniApps");
                this.Z = wj5Var4;
                this.h.a(wj5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (wj5Var3 != null) {
            this.h.c(wj5Var3);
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
                Z1 = getMessagesController().M0(Long.valueOf(-longValue));
            } else {
                Z1 = getMessagesController().Z1(l);
            }
            if (Z1 != null) {
                wj5 wj5Var5 = new wj5(getParentActivity(), Z1);
                this.h.a(wj5Var5);
                wj5Var5.setOnClickListener(this);
            }
        }
        ru4 ru4Var = this.h.d;
        AnimatorSet animatorSet = ru4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ru4Var.a.setupEndValues();
            ru4Var.a.cancel();
        }
        bm.Z3(this.n);
    }

    public final void v0(int i) {
        if (this.isPaused) {
            return;
        }
        bm.L(this.n, new d33(this, i, (byte) 16));
    }

    public final void w0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void x0() {
        nj5 nj5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.N == 2) {
            n7Var.setHint(wi6.M0(2131754389, null));
        } else if (!this.S && ((nj5Var = this.w) == null || nj5Var.H != 0)) {
            if (!this.P && !this.Q) {
                if (this.R) {
                    n7Var.setHint(wi6.M0(2131747949, null));
                    return;
                } else {
                    n7Var.setHint(wi6.M0(2131745179, null));
                    return;
                }
            }
            n7Var.setHint(wi6.M0(2131745358, null));
        } else {
            n7Var.setHint(wi6.M0(2131745359, null));
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            l0();
            ou4 ou4Var = this.f;
            ob4 ob4Var2 = this.b;
            ou4Var.setTranslationY(ob4Var2.f);
            k0();
            this.e.setTranslationY(bm.M(48.0f) + ob4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((mn0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            i0();
            k0();
        }
    }

    public final void y0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(wi6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(wi6.a0(null, null, 2131748288, wi6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(wi6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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

    public final void z0() {
        try {
            bi9 bi9Var = this.n;
            if (bi9Var != null) {
                bi9Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            gj5 gj5Var = this.h;
            if (gj5Var != null && gj5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof wj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void P() {
    }

    @Override
    public final void w() {
    }

    public void s0(HashSet hashSet) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
