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
public class te5 extends e implements hq7, d94, View.OnClickListener, x5d {
    public br4 E;
    public boolean F;
    public c81 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public ik6 K;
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
    public bf5 Y;
    public bf5 Z;
    public final byte a;
    public ik6 a0;
    public final e94 b;
    public ArrayList b0;
    public final fm0 c;
    public bf5 c0;
    public xm4 d;
    public int d0;
    public b81 e;
    public ba8 e0;
    public tr4 f;
    public boolean f0;
    public final HashSet g0;
    public ke5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public ra9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final gr3 q0;
    public e76 r;
    public final j15 r0;
    public u6b s;
    public klc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public re5 w;
    public oe5 x;
    public ne5 y;

    public te5(Bundle bundle) {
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
        v43 v43Var = v43.h;
        this.b = new e94(3, this, v43Var, 350L);
        this.c = new fm0(4, this, v43Var, 350L, false);
        this.a0 = new ik6();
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
                this.L = getMessagesController().l4.F3.f() - 1;
            } else {
                if (i3 == 0) {
                    i = getMessagesController().Q2;
                } else {
                    i = getMessagesController().P2;
                }
                this.L = i;
            }
        } else {
            this.L = 0;
        }
        if (i2 >= 31) {
            this.q0 = new gr3(false);
            this.r0 = new j15(null);
            return;
        }
        this.q0 = null;
        this.r0 = null;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            k0();
            tr4 tr4Var = this.f;
            e94 e94Var2 = this.b;
            tr4Var.setTranslationY(e94Var2.f);
            j0();
            this.e.setTranslationY(hl.M(48.0f) + e94Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((fm0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            h0();
            j0();
        }
    }

    @Override
    public final View Q() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.Si));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.n6));
        hashSet.add(Integer.valueOf(xrb.Ri));
        hashSet.add(Integer.valueOf(xrb.Qi));
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override
    public final boolean canBeginSlide() {
        return g0(true);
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
            this.actionBar.setTitle(xd6.M0(2131752499, null));
        } else if (z4) {
            this.actionBar.setTitle(xd6.M0(2131748034, null));
        } else if (z) {
            int i4 = (this.I > 0L ? 1 : (this.I == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(xd6.M0(2131752499, null));
            } else {
                aVar.setTitle(xd6.M0(2131749246, null));
            }
        } else {
            int i5 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(xd6.M0(2131750762, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(xd6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(xd6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(xd6.M0(2131750686, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(xd6.M0(2131748038, null));
                } else {
                    aVar3.setTitle(xd6.M0(2131748036, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131748019;
                } else {
                    i = 2131748035;
                }
                aVar4.setTitle(xd6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 24));
        this.f = new tr4(context, this.resourceProvider);
        zc zcVar = new zc((byte) 25, context, this);
        this.fragmentView = zcVar;
        zcVar.setFocusableInTouchMode(true);
        zcVar.setDescendantFocusability(131072);
        ke5 ke5Var = new ke5(this, context, this.currentAccount);
        this.h = ke5Var;
        ke5Var.setDelegate(new ge5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new he5(this, (byte) 1));
        ke5 ke5Var2 = this.h;
        this.a0 = ke5Var2.b;
        this.b0 = ke5Var2.c;
        v0();
        this.f.r.setOnEditorActionListener(new j(this, (byte) 12));
        this.f.r.setOnKeyListener(new le5(this, (byte) 0));
        this.f.r.addTextChangedListener(new b7(this, (byte) 25));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            s0(arrayList, this.k0, this.l0);
        }
        ul4 ul4Var = new ul4(context, null);
        ul4Var.setViewType(6);
        ul4Var.x = false;
        u6b u6bVar = new u6b(context, ul4Var, 1, null);
        this.s = u6bVar;
        u6bVar.addView(ul4Var);
        this.s.e(true, false);
        this.s.d.setText(xd6.M0(2131747890, null));
        this.r = new e76(1, false);
        ra9 ra9Var = new ra9(context, null);
        this.n = ra9Var;
        ra9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        ra9 ra9Var2 = this.n;
        re5 re5Var = new re5(this, context);
        this.w = re5Var;
        ra9Var2.setAdapter(re5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        ra9 ra9Var3 = this.n;
        if (xd6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ra9Var3.setVerticalScrollbarPosition(i2);
        ra9 ra9Var4 = this.n;
        float f = -this.a;
        zcVar.addView(ra9Var4, rwe.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        zcVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new dp2(this, (byte) 17));
        ra9 ra9Var5 = this.n;
        ra9Var5.X1 = true;
        ra9Var5.Y1 = false;
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.E = br4Var;
        if (!z2 && !z3 && !z) {
            gd0 gd0Var = new gd0(false);
            gd0Var.l = (short) 180;
            gd0Var.invalidateSelf();
            this.E.c.setImageDrawable(gd0Var);
        } else {
            br4Var.c.setImageResource(2131231201);
        }
        if (!z4) {
            zcVar.addView(this.E, br4.b());
        }
        this.E.setOnClickListener(new he5(this, (byte) 2));
        this.E.e(this.F, false);
        this.E.setContentDescription(xd6.M0(2131747973, null));
        if (z4) {
            this.G = new c81(this, context);
            View view = new View(context);
            vsb.h(xrb.d7, this.resourceProvider, view);
            this.G.addView(view, rwe.d(-1, 1.0f / hl.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(hl.M(14.0f), hl.M(14.0f), hl.M(14.0f), hl.M(14.0f));
            this.G.addView(linearLayout, rwe.e(-1, -2, 87));
            d51 d51Var = new d51(this.resourceProvider, context, true);
            d51Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new gn2(2131232641, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131749227, null));
            d51Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(d51Var, rwe.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            d51Var.setOnClickListener(new he5(this, (byte) 3));
            d51 d51Var2 = new d51(this.resourceProvider, context, true);
            d51Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new gn2(2131232643, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) xd6.M0(2131749228, null));
            d51Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(d51Var2, rwe.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            d51Var2.setOnClickListener(new he5(this, (byte) 4));
            zcVar.addView(this.G, rwe.e(-1, -2, 87));
            h0();
        }
        w0();
        xm4 xm4Var = new xm4(this, context);
        this.d = xm4Var;
        zcVar.addView(xm4Var, rwe.e(-1, 0, 48));
        zcVar.addView(this.actionBar);
        zcVar.addView(this.f, rwe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        zcVar.addView(this.h);
        ra9 ra9Var6 = this.n;
        Objects.requireNonNull(ra9Var6);
        this.s0 = new klc(ra9Var6, zcVar, new je5(ra9Var6, (byte) 0));
        this.n.G0(new ie5(this, (byte) 3));
        b81 b81Var = new b81(context, this.parentLayout);
        this.e = b81Var;
        ((fm0) b81Var.c).a(false, false);
        zcVar.addView(this.e, rwe.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        ge5 ge5Var = new ge5(this, (byte) 3);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(view2, ge5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.N) {
            re5 re5Var = this.w;
            if (re5Var != null) {
                re5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = ef7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof df5) {
                            ((df5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == lq7.R) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void f0() {
        gr3 gr3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (gr3Var = this.q0) != null) {
            int M = hl.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + hl.M(48.0f) + this.d0;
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
            gr3Var.g(i, this.t0);
            gr3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public final boolean g0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te5.g0(boolean):boolean");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(this.n, 4, new Class[]{df5.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.Ri));
        arrayList.add(new xsb(this.n, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.i7));
        arrayList.add(new xsb(this.n, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.j7));
        arrayList.add(new xsb(this.n, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.k7));
        arrayList.add(new xsb(this.h.getSpansContainer(), 0, new Class[]{bf5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ti));
        arrayList.add(new xsb(this.h.getSpansContainer(), 0, new Class[]{bf5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ui));
        arrayList.add(new xsb(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
        arrayList.add(new xsb(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.y6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final void h0() {
        int i;
        c81 c81Var = this.G;
        if (c81Var == null) {
            return;
        }
        float f = this.c.e;
        c81Var.setTranslationY((1.0f - f) * hl.M(12.0f));
        this.G.setAlpha(f);
        c81 c81Var2 = this.G;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        c81Var2.setVisibility(i);
    }

    public final void i0() {
        br4 br4Var = this.E;
        if (br4Var != null) {
            br4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.n.c1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.n0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + hl.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int y = uv6.y(b, this.n.getMeasuredHeight(), (int) ((hl.M(76.0f) + i) * this.c.e));
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, y);
        this.n.setClipBounds(rect);
    }

    public final void k0() {
        int i;
        byte b;
        if (this.R) {
            i = hl.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + hl.M(b + 48) + ((int) this.b.f), 0, hl.M(this.a) + this.n0 + i);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void l0() {
        String M0;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        int childCount = this.n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof df5) {
                df5 df5Var = (df5) childAt;
                Object object = df5Var.getObject();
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
                            df5Var.c(z2, true);
                            df5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.Z != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            df5Var.c(z, true);
                            df5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    ik6 ik6Var = this.K;
                    if (ik6Var != null && ik6Var.h(j) >= 0) {
                        df5Var.c(true, false);
                        df5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.a0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        df5Var.c(z3, true);
                        df5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof p75) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    p75 p75Var = (p75) childAt;
                    if (this.Y == null && this.a0.i()) {
                        M0 = "";
                    } else {
                        M0 = xd6.M0(2131751414, null);
                    }
                    p75Var.a(M0, new he5(this, (byte) 0));
                }
            }
        }
    }

    public final void m0(Canvas canvas, RectF rectF, Paint paint) {
        j15 j15Var;
        canvas.drawRect(rectF, paint);
        if (Build.VERSION.SDK_INT >= 29 && qia.f() && (j15Var = this.r0) != null) {
            j15Var.e(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    public final HashSet n0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a0.m(); i++) {
            hashSet.add(Long.valueOf(this.a0.j(i)));
        }
        return hashSet;
    }

    @Override
    public final void o(a7d a7dVar) {
        this.o0 = a7dVar.a.f(8).d;
        i0();
    }

    public final void o0(Context context, View view, int i) {
        long j;
        String str;
        w21 K;
        boolean z;
        re5 re5Var = this.w;
        if (i == re5Var.x) {
            int i2 = this.currentAccount;
            trb trbVar = this.resourceProvider;
            ie5 ie5Var = new ie5(this, (byte) 0);
            id idVar = new id(3, null, context);
            idVar.q(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new eu0(i2, idVar, context, trbVar, ie5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && re5Var.G != 0 && !re5Var.n) {
            TLRPC.ChatFull chatFull = this.J;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            ba8 ba8Var = new ba8(context, this, chatFull, this.H, z);
            this.e0 = ba8Var;
            showDialog(ba8Var);
        } else if (view instanceof df5) {
            df5 df5Var = (df5) view;
            if (df5Var.r) {
                bf5 bf5Var = this.Y;
                if (bf5Var == null) {
                    bf5 bf5Var2 = new bf5(this.f.r.getContext(), "premium");
                    this.Y = bf5Var2;
                    this.h.a(bf5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(bf5Var);
                    this.Y = null;
                }
                l0();
            } else if (df5Var.s) {
                bf5 bf5Var3 = this.Z;
                if (bf5Var3 == null) {
                    bf5 bf5Var4 = new bf5(this.f.r.getContext(), "miniapps");
                    this.Z = bf5Var4;
                    this.h.a(bf5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(bf5Var3);
                    this.Z = null;
                }
                l0();
            } else {
                Object object = df5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                ik6 ik6Var = this.K;
                if (ik6Var == null || ik6Var.h(j) < 0) {
                    if (df5Var.P) {
                        int i3 = -this.m0;
                        this.m0 = i3;
                        hl.B3(i3, df5Var, null);
                        yw0.APP_ERROR.a();
                        if (j >= 0) {
                            str = jfc.r(ef7.s1(this.currentAccount).X1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (ef7.s1(this.currentAccount).M3()) {
                            K = e31.b0(this).Q(2131624213, 36, hl.T2(xd6.a0(null, null, 2131743407, str)));
                        } else {
                            K = e31.b0(this).K(2131624213, hl.T2(xd6.a0(null, null, 2131743407, str)), xd6.M0(2131743406, null), new ie5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    bf5 bf5Var5 = (bf5) this.a0.f(j);
                    if (bf5Var5 != null) {
                        this.h.c(bf5Var5);
                    } else {
                        int i4 = this.L;
                        if (i4 == 0 || this.a0.m() != i4) {
                            if (this.N == 0 && this.a0.m() == getMessagesController().O2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = xd6.M0(2131689472, null);
                                id idVar2 = alertDialog$Builder.a;
                                idVar2.S = M0;
                                idVar2.U = xd6.M0(2131745014, null);
                                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                showDialog(idVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.S && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                e31.b0(this).t(xd6.M0(2131753093, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                ed4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = gd2.w(4, M02);
                                        id idVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            idVar3.S = xd6.M0(2131754454, null);
                                            idVar3.U = xd6.M0(2131754453, null);
                                            alertDialog$Builder2.j(xd6.M0(2131754459, null), new g44(this, user, (byte) 6));
                                            alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                                        } else {
                                            idVar3.U = xd6.M0(2131752539, null);
                                            alertDialog$Builder2.j(xd6.M0(2131747550, null), null);
                                        }
                                        showDialog(idVar3);
                                        return;
                                    }
                                }
                                getMessagesController().i4(user, !this.U, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().a4((TLRPC.Chat) object, !this.U);
                            }
                            bf5 bf5Var6 = new bf5(this.f.r.getContext(), object);
                            this.h.a(bf5Var6);
                            bf5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    w0();
                    if (!this.U && !this.T) {
                        l0();
                    } else {
                        hl.F3(this.f.r);
                    }
                    if (this.f.r.length() > 0) {
                        this.f.r.setText((CharSequence) null);
                    }
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!g0(z)) {
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(View view) {
        bf5 bf5Var = (bf5) view;
        if (bf5Var.E) {
            this.c0 = null;
            this.h.c(bf5Var);
            w0();
            l0();
            return;
        }
        bf5 bf5Var2 = this.c0;
        if (bf5Var2 != null) {
            bf5Var2.a();
        }
        this.c0 = bf5Var;
        bf5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, lq7.R);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, lq7.R);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            tr4 tr4Var = this.f;
            if (tr4Var != null) {
                tr4Var.updateColors();
            }
            br4 br4Var = this.E;
            if (br4Var != null) {
                br4Var.updateColors();
            }
            x0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.a0.j(i2))));
        }
        ne5 ne5Var = this.y;
        if (ne5Var != null) {
            ne5Var.g(i, arrayList);
        }
        finishFragment();
    }

    public final boolean r0() {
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
                    String G = xd6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i3)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(wv2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    ef7 messagesController = getMessagesController();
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
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hl.T2(xd6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.a0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new xbc(hl.o()), indexOf, format.length() + indexOf, 33);
                        }
                        idVar.U = spannableStringBuilder;
                    } else {
                        if (M0 != null) {
                            str = M0.title;
                        }
                        idVar.U = hl.T2(xd6.a0(null, null, 2131754392, sb, str));
                    }
                    ch2[] ch2VarArr = new ch2[1];
                    if (!gd2.T(M0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ch2 ch2Var = new ch2(1, this.resourceProvider, getParentActivity());
                        ch2VarArr[0] = ch2Var;
                        ch2Var.setBackground(xrb.L0(false));
                        ch2VarArr[0].setMultiline(true);
                        if (this.a0.m() == 1) {
                            ch2VarArr[0].e(hl.T2(xd6.a0(null, null, 2131754386, jfc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                        } else {
                            ch2VarArr[0].e(xd6.M0(2131754391, null), "", true, false, false);
                        }
                        ch2 ch2Var2 = ch2VarArr[0];
                        if (xd6.a0) {
                            M = hl.M(16.0f);
                        } else {
                            M = hl.M(8.0f);
                        }
                        if (xd6.a0) {
                            M2 = hl.M(8.0f);
                        } else {
                            M2 = hl.M(16.0f);
                        }
                        ch2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(ch2VarArr[0], rwe.o(-1, -2));
                        ch2VarArr[0].setOnClickListener(new je(ch2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(xd6.M0(2131754479, null), new g44(this, ch2VarArr, (byte) 7));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    showDialog(idVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.a0.m(); i4++) {
                    arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.a0.j(i4)))));
                }
                ef7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                    tL_channels_inviteToChannel.channel = messagesController2.h1(j);
                    tL_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new za7(messagesController2, tL_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(lq7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new cv1(bundle), true);
                return true;
            } else if (this.F) {
                if (z2) {
                    p0(0);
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
                    presentFragment(new ze5(bundle2));
                    return true;
                }
                oe5 oe5Var = this.x;
                if (oe5Var != null) {
                    if (this.Y != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.Z != null) {
                        z3 = true;
                    }
                    oe5Var.a(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    public final void s0(ArrayList arrayList, boolean z, boolean z2) {
        Object X1;
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        ke5 ke5Var = this.h;
        if (ke5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        bf5 bf5Var = this.Y;
        if (z) {
            if (bf5Var == null) {
                bf5 bf5Var2 = new bf5(getParentActivity(), "premium");
                this.Y = bf5Var2;
                this.h.a(bf5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (bf5Var != null) {
            ke5Var.c(bf5Var);
            this.Y = null;
        }
        bf5 bf5Var3 = this.Z;
        if (z2) {
            if (bf5Var3 == null) {
                bf5 bf5Var4 = new bf5(getParentActivity(), "miniApps");
                this.Z = bf5Var4;
                this.h.a(bf5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (bf5Var3 != null) {
            this.h.c(bf5Var3);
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
                bf5 bf5Var5 = new bf5(getParentActivity(), X1);
                this.h.a(bf5Var5);
                bf5Var5.setOnClickListener(this);
            }
        }
        wr4 wr4Var = this.h.d;
        AnimatorSet animatorSet = wr4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            wr4Var.a.setupEndValues();
            wr4Var.a.cancel();
        }
        hl.W3(this.n);
    }

    public final void t0(int i) {
        if (this.isPaused) {
            return;
        }
        hl.L(this.n, new tl3(this, i, (byte) 15));
    }

    public final void u0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void v0() {
        re5 re5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.N == 2) {
            l7Var.setHint(xd6.M0(2131754389, null));
        } else if (!this.S && ((re5Var = this.w) == null || re5Var.H != 0)) {
            if (!this.P && !this.Q) {
                if (this.R) {
                    l7Var.setHint(xd6.M0(2131748033, null));
                    return;
                } else {
                    l7Var.setHint(xd6.M0(2131745315, null));
                    return;
                }
            }
            l7Var.setHint(xd6.M0(2131745488, null));
        } else {
            l7Var.setHint(xd6.M0(2131745489, null));
        }
    }

    public final void w0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(xd6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(xd6.a0(null, null, 2131748365, xd6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(xd6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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

    public final void x0() {
        try {
            ra9 ra9Var = this.n;
            if (ra9Var != null) {
                ra9Var.A1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            ke5 ke5Var = this.h;
            if (ke5Var != null && ke5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof bf5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void O() {
    }

    public void q0(HashSet hashSet) {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void X(float f, int i) {
    }
}
