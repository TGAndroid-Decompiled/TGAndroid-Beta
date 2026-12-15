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
public class ej5 extends e implements qv7, qb4, View.OnClickListener, ocd {
    public wt4 E;
    public boolean F;
    public p91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public wo6 K;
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
    public lj5 Y;
    public lj5 Z;
    public final byte a;
    public wo6 a0;
    public final rb4 b;
    public ArrayList b0;
    public final on0 c;
    public lj5 c0;
    public ls1 d;
    public int d0;
    public n91 e;
    public pf8 e0;
    public pu4 f;
    public boolean f0;
    public final HashSet g0;
    public vi5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public gg9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final tt3 q0;
    public qb6 r;
    public final p55 r0;
    public zcb s;
    public yrc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public cj5 w;
    public zi5 x;
    public yi5 y;

    public ej5(Bundle bundle) {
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
        f73 f73Var = f73.h;
        this.b = new rb4(3, this, f73Var, 350L);
        this.c = new on0(4, this, f73Var, 350L, false);
        this.a0 = new wo6();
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
                this.L = getMessagesController().n4.F3.f() - 1;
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
            this.q0 = new tt3(false);
            this.r0 = new p55(null);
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
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.Ki));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.h6));
        hashSet.add(Integer.valueOf(gyb.Ji));
        hashSet.add(Integer.valueOf(gyb.Ii));
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override
    public final boolean canBeginSlide() {
        return i0(true);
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
            this.actionBar.setTitle(ki6.M0(2131752501, null));
        } else if (z4) {
            this.actionBar.setTitle(ki6.M0(2131747999, null));
        } else if (z) {
            int i4 = (this.I > 0L ? 1 : (this.I == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(ki6.M0(2131752501, null));
            } else {
                aVar.setTitle(ki6.M0(2131749221, null));
            }
        } else {
            int i5 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(ki6.M0(2131750764, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(ki6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(ki6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(ki6.M0(2131750688, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(ki6.M0(2131748003, null));
                } else {
                    aVar3.setTitle(ki6.M0(2131748001, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131747984;
                } else {
                    i = 2131748000;
                }
                aVar4.setTitle(ki6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 24));
        this.f = new pu4(context, this.resourceProvider);
        kd kdVar = new kd((byte) 26, context, this);
        this.fragmentView = kdVar;
        kdVar.setFocusableInTouchMode(true);
        kdVar.setDescendantFocusability(131072);
        vi5 vi5Var = new vi5(this, context, this.currentAccount);
        this.h = vi5Var;
        vi5Var.setDelegate(new ri5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new si5(this, (byte) 1));
        vi5 vi5Var2 = this.h;
        this.a0 = vi5Var2.b;
        this.b0 = vi5Var2.c;
        x0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 13));
        this.f.r.setOnKeyListener(new wi5(this, (byte) 0));
        this.f.r.addTextChangedListener(new d7(this, (byte) 26));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            u0(arrayList, this.k0, this.l0);
        }
        ro4 ro4Var = new ro4(context, null);
        ro4Var.setViewType(6);
        ro4Var.x = false;
        zcb zcbVar = new zcb(context, ro4Var, 1, null);
        this.s = zcbVar;
        zcbVar.addView(ro4Var);
        this.s.e(true, false);
        this.s.d.setText(ki6.M0(2131747813, null));
        this.r = new qb6(1, false);
        gg9 gg9Var = new gg9(context, null);
        this.n = gg9Var;
        gg9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        gg9 gg9Var2 = this.n;
        cj5 cj5Var = new cj5(this, context);
        this.w = cj5Var;
        gg9Var2.setAdapter(cj5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        gg9 gg9Var3 = this.n;
        if (ki6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        gg9Var3.setVerticalScrollbarPosition(i2);
        gg9 gg9Var4 = this.n;
        float f = -this.a;
        kdVar.addView(gg9Var4, l3f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        kdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new br2(this, (byte) 19));
        gg9 gg9Var5 = this.n;
        gg9Var5.X1 = true;
        gg9Var5.Y1 = false;
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.E = wt4Var;
        if (!z2 && !z3 && !z) {
            pe0 pe0Var = new pe0(false);
            pe0Var.l = (short) 180;
            pe0Var.invalidateSelf();
            this.E.c.setImageDrawable(pe0Var);
        } else {
            wt4Var.c.setImageResource(2131231201);
        }
        if (!z4) {
            kdVar.addView(this.E, wt4.b());
        }
        this.E.setOnClickListener(new si5(this, (byte) 2));
        this.E.e(this.F, false);
        this.E.setContentDescription(ki6.M0(2131747896, null));
        if (z4) {
            this.G = new p91(this, context);
            View view = new View(context);
            izb.h(gyb.X6, this.resourceProvider, view);
            this.G.addView(view, l3f.d(-1, 1.0f / bm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(bm.M(14.0f), bm.M(14.0f), bm.M(14.0f), bm.M(14.0f));
            this.G.addView(linearLayout, l3f.e(-1, -2, 87));
            o61 o61Var = new o61(this.resourceProvider, context, true);
            o61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new ip2(2131232648, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749202, null));
            o61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(o61Var, l3f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            o61Var.setOnClickListener(new si5(this, (byte) 3));
            o61 o61Var2 = new o61(this.resourceProvider, context, true);
            o61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new ip2(2131232650, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131749203, null));
            o61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(o61Var2, l3f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            o61Var2.setOnClickListener(new si5(this, (byte) 4));
            kdVar.addView(this.G, l3f.e(-1, -2, 87));
            j0();
        }
        y0();
        ls1 ls1Var = new ls1(this, context);
        this.d = ls1Var;
        kdVar.addView(ls1Var, l3f.e(-1, 0, 48));
        kdVar.addView(this.actionBar);
        kdVar.addView(this.f, l3f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        kdVar.addView(this.h);
        gg9 gg9Var6 = this.n;
        Objects.requireNonNull(gg9Var6);
        this.s0 = new yrc(gg9Var6, kdVar, new ui5(gg9Var6, (byte) 0));
        this.n.I0(new ti5(this, (byte) 3));
        n91 n91Var = new n91(context, this.parentLayout);
        this.e = n91Var;
        ((on0) n91Var.c).a(false, false);
        kdVar.addView(this.e, l3f.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        ri5 ri5Var = new ri5(this, (byte) 3);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(view2, ri5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.N) {
            cj5 cj5Var = this.w;
            if (cj5Var != null) {
                cj5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = oj7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof mj5) {
                            ((mj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == uv7.T) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f7));
        arrayList.add(new kzb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.g7));
        arrayList.add(new kzb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.h7));
        arrayList.add(new kzb(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        arrayList.add(new kzb(this.n, 4, new Class[]{mj5.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.Ji));
        arrayList.add(new kzb(this.n, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.c7));
        arrayList.add(new kzb(this.n, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.d7));
        arrayList.add(new kzb(this.n, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.e7));
        arrayList.add(new kzb(this.h.getSpansContainer(), 0, new Class[]{lj5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Li));
        arrayList.add(new kzb(this.h.getSpansContainer(), 0, new Class[]{lj5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Mi));
        arrayList.add(new kzb(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.A6));
        arrayList.add(new kzb(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.s6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final void h0() {
        tt3 tt3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (tt3Var = this.q0) != null) {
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
            tt3Var.g(i, this.t0);
            tt3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public final boolean i0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej5.i0(boolean):boolean");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i;
        p91 p91Var = this.G;
        if (p91Var == null) {
            return;
        }
        float f = this.c.e;
        p91Var.setTranslationY((1.0f - f) * bm.M(12.0f));
        this.G.setAlpha(f);
        p91 p91Var2 = this.G;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        p91Var2.setVisibility(i);
    }

    public final void k0() {
        wt4 wt4Var = this.E;
        if (wt4Var != null) {
            wt4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void l0() {
        if (this.n.e1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.n0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + bm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = g37.x(b, this.n.getMeasuredHeight(), (int) ((bm.M(76.0f) + i) * this.c.e));
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void m0() {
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

    public final void n0() {
        String M0;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        int childCount = this.n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof mj5) {
                mj5 mj5Var = (mj5) childAt;
                Object object = mj5Var.getObject();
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
                            mj5Var.c(z2, true);
                            mj5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.Z != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mj5Var.c(z, true);
                            mj5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    wo6 wo6Var = this.K;
                    if (wo6Var != null && wo6Var.h(j) >= 0) {
                        mj5Var.c(true, false);
                        mj5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.a0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        mj5Var.c(z3, true);
                        mj5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof yb5) {
                this.n.getClass();
                if (RecyclerView.T(childAt) == this.w.w) {
                    yb5 yb5Var = (yb5) childAt;
                    if (this.Y == null && this.a0.i()) {
                        M0 = "";
                    } else {
                        M0 = ki6.M0(2131751416, null);
                    }
                    yb5Var.a(M0, new si5(this, (byte) 0));
                }
            }
        }
    }

    public final void o0(Canvas canvas, RectF rectF, Paint paint) {
        p55 p55Var;
        canvas.drawRect(rectF, paint);
        if (joa.f() && (p55Var = this.r0) != null) {
            p55Var.J(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!i0(z)) {
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(View view) {
        lj5 lj5Var = (lj5) view;
        if (lj5Var.E) {
            this.c0 = null;
            this.h.c(lj5Var);
            y0();
            n0();
            return;
        }
        lj5 lj5Var2 = this.c0;
        if (lj5Var2 != null) {
            lj5Var2.a();
        }
        this.c0 = lj5Var;
        lj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, uv7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, uv7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, uv7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, uv7.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            pu4 pu4Var = this.f;
            if (pu4Var != null) {
                pu4Var.updateColors();
            }
            wt4 wt4Var = this.E;
            if (wt4Var != null) {
                wt4Var.updateColors();
            }
            z0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void p(rdd rddVar) {
        this.o0 = rddVar.a.f(8).d;
        k0();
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
        e41 K;
        boolean z;
        cj5 cj5Var = this.w;
        if (i == cj5Var.x) {
            int i2 = this.currentAccount;
            cyb cybVar = this.resourceProvider;
            ti5 ti5Var = new ti5(this, (byte) 0);
            de deVar = new de(3, null, context);
            deVar.r(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new nv0(i2, deVar, context, cybVar, ti5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && cj5Var.G != 0 && !cj5Var.n) {
            TLRPC.ChatFull chatFull = this.J;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            pf8 pf8Var = new pf8(context, this, chatFull, this.H, z);
            this.e0 = pf8Var;
            showDialog(pf8Var);
        } else if (view instanceof mj5) {
            mj5 mj5Var = (mj5) view;
            if (mj5Var.r) {
                lj5 lj5Var = this.Y;
                if (lj5Var == null) {
                    lj5 lj5Var2 = new lj5(this.f.r.getContext(), "premium");
                    this.Y = lj5Var2;
                    this.h.a(lj5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(lj5Var);
                    this.Y = null;
                }
                n0();
            } else if (mj5Var.s) {
                lj5 lj5Var3 = this.Z;
                if (lj5Var3 == null) {
                    lj5 lj5Var4 = new lj5(this.f.r.getContext(), "miniapps");
                    this.Z = lj5Var4;
                    this.h.a(lj5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(lj5Var3);
                    this.Z = null;
                }
                n0();
            } else {
                Object object = mj5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                wo6 wo6Var = this.K;
                if (wo6Var == null || wo6Var.h(j) < 0) {
                    if (mj5Var.P) {
                        int i3 = -this.m0;
                        this.m0 = i3;
                        bm.D3(i3, mj5Var, null);
                        gy0.APP_ERROR.a();
                        if (j >= 0) {
                            str = wlc.r(oj7.s1(this.currentAccount).X1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (oj7.s1(this.currentAccount).N3()) {
                            K = m41.b0(this).Q(2131624214, 36, bm.V2(ki6.a0(null, null, 2131743318, str)));
                        } else {
                            K = m41.b0(this).K(2131624214, bm.V2(ki6.a0(null, null, 2131743318, str)), ki6.M0(2131743317, null), new ti5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    lj5 lj5Var5 = (lj5) this.a0.f(j);
                    if (lj5Var5 != null) {
                        this.h.c(lj5Var5);
                    } else {
                        int i4 = this.L;
                        if (i4 == 0 || this.a0.m() != i4) {
                            if (this.N == 0 && this.a0.m() == getMessagesController().Q2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = ki6.M0(2131689472, null);
                                de deVar2 = alertDialog$Builder.a;
                                deVar2.S = M0;
                                deVar2.U = ki6.M0(2131744928, null);
                                alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                                showDialog(deVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.S && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                m41.b0(this).t(ki6.M0(2131753095, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = bf2.w(4, M02);
                                        de deVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            deVar3.S = ki6.M0(2131754454, null);
                                            deVar3.U = ki6.M0(2131754453, null);
                                            alertDialog$Builder2.j(ki6.M0(2131754459, null), new v64(this, user, (byte) 7));
                                            alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                                        } else {
                                            deVar3.U = ki6.M0(2131752541, null);
                                            alertDialog$Builder2.j(ki6.M0(2131747473, null), null);
                                        }
                                        showDialog(deVar3);
                                        return;
                                    }
                                }
                                getMessagesController().j4(user, !this.U, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().b4((TLRPC.Chat) object, !this.U);
                            }
                            lj5 lj5Var6 = new lj5(this.f.r.getContext(), object);
                            this.h.a(lj5Var6);
                            lj5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    y0();
                    if (!this.U && !this.T) {
                        n0();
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

    public final void r0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.a0.j(i2))));
        }
        yi5 yi5Var = this.y;
        if (yi5Var != null) {
            yi5Var.f(i, arrayList);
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
                    String G = ki6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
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
                            sb.append(by2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    oj7 messagesController = getMessagesController();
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
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(ki6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.a0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new hic(bm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        deVar.U = spannableStringBuilder;
                    } else {
                        if (M0 != null) {
                            str = M0.title;
                        }
                        deVar.U = bm.V2(ki6.a0(null, null, 2131754392, sb, str));
                    }
                    dj2[] dj2VarArr = new dj2[1];
                    if (!bf2.T(M0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        dj2 dj2Var = new dj2(1, this.resourceProvider, getParentActivity());
                        dj2VarArr[0] = dj2Var;
                        dj2Var.setBackground(gyb.K0(false));
                        dj2VarArr[0].setMultiline(true);
                        if (this.a0.m() == 1) {
                            dj2VarArr[0].e(bm.V2(ki6.a0(null, null, 2131754386, wlc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                        } else {
                            dj2VarArr[0].e(ki6.M0(2131754391, null), "", true, false, false);
                        }
                        dj2 dj2Var2 = dj2VarArr[0];
                        if (ki6.a0) {
                            M = bm.M(16.0f);
                        } else {
                            M = bm.M(8.0f);
                        }
                        if (ki6.a0) {
                            M2 = bm.M(8.0f);
                        } else {
                            M2 = bm.M(16.0f);
                        }
                        dj2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(dj2VarArr[0], l3f.o(-1, -2));
                        dj2VarArr[0].setOnClickListener(new df(dj2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(ki6.M0(2131754479, null), new v64(this, dj2VarArr, (byte) 8));
                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    showDialog(deVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.a0.m(); i4++) {
                    arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.a0.j(i4)))));
                }
                oj7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                    tL_channels_inviteToChannel.channel = messagesController2.h1(j);
                    tL_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new gf7(messagesController2, tL_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(uv7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new gw1(bundle), true);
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
                    presentFragment(new jj5(bundle2));
                    return true;
                }
                zi5 zi5Var = this.x;
                if (zi5Var != null) {
                    if (this.Y != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.Z != null) {
                        z3 = true;
                    }
                    zi5Var.b(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            m0();
            pu4 pu4Var = this.f;
            rb4 rb4Var2 = this.b;
            pu4Var.setTranslationY(rb4Var2.f);
            l0();
            this.e.setTranslationY(bm.M(48.0f) + rb4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((on0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            j0();
            l0();
        }
    }

    public final void u0(ArrayList arrayList, boolean z, boolean z2) {
        Object X1;
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        vi5 vi5Var = this.h;
        if (vi5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        lj5 lj5Var = this.Y;
        if (z) {
            if (lj5Var == null) {
                lj5 lj5Var2 = new lj5(getParentActivity(), "premium");
                this.Y = lj5Var2;
                this.h.a(lj5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (lj5Var != null) {
            vi5Var.c(lj5Var);
            this.Y = null;
        }
        lj5 lj5Var3 = this.Z;
        if (z2) {
            if (lj5Var3 == null) {
                lj5 lj5Var4 = new lj5(getParentActivity(), "miniApps");
                this.Z = lj5Var4;
                this.h.a(lj5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (lj5Var3 != null) {
            this.h.c(lj5Var3);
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
                lj5 lj5Var5 = new lj5(getParentActivity(), X1);
                this.h.a(lj5Var5);
                lj5Var5.setOnClickListener(this);
            }
        }
        su4 su4Var = this.h.d;
        AnimatorSet animatorSet = su4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            su4Var.a.setupEndValues();
            su4Var.a.cancel();
        }
        bm.Y3(this.n);
    }

    public final void v0(int i) {
        if (this.isPaused) {
            return;
        }
        bm.L(this.n, new f33(this, i, (byte) 17));
    }

    public final void w0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void x0() {
        cj5 cj5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.N == 2) {
            n7Var.setHint(ki6.M0(2131754389, null));
        } else if (!this.S && ((cj5Var = this.w) == null || cj5Var.H != 0)) {
            if (!this.P && !this.Q) {
                if (this.R) {
                    n7Var.setHint(ki6.M0(2131747998, null));
                    return;
                } else {
                    n7Var.setHint(ki6.M0(2131745229, null));
                    return;
                }
            }
            n7Var.setHint(ki6.M0(2131745408, null));
        } else {
            n7Var.setHint(ki6.M0(2131745409, null));
        }
    }

    public final void y0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(ki6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(ki6.a0(null, null, 2131748337, ki6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(ki6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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
            gg9 gg9Var = this.n;
            if (gg9Var != null) {
                gg9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            vi5 vi5Var = this.h;
            if (vi5Var != null && vi5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof lj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void Q() {
    }

    public void s0(HashSet hashSet) {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void E(float f, int i) {
    }
}
