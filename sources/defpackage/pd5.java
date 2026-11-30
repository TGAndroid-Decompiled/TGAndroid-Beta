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
public class pd5 extends e implements ap7, b94, View.OnClickListener, f4d {
    public wq4 E;
    public boolean F;
    public c81 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public ej6 K;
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
    public xd5 Y;
    public xd5 Z;
    public final byte a;
    public ej6 a0;
    public final c94 b;
    public ArrayList b0;
    public final fm0 c;
    public xd5 c0;
    public sm4 d;
    public int d0;
    public b81 e;
    public u88 e0;
    public or4 f;
    public boolean f0;
    public final HashSet g0;
    public gd5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public l99 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final dr3 q0;
    public a66 r;
    public final o05 r0;
    public o5b s;
    public ckc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public nd5 w;
    public kd5 x;
    public jd5 y;

    public pd5(Bundle bundle) {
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
        t43 t43Var = t43.h;
        this.b = new c94(3, this, t43Var, 350L);
        this.c = new fm0(4, this, t43Var, 350L, false);
        this.a0 = new ej6();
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
                this.L = getMessagesController().l4.E3.f() - 1;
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
            this.q0 = new dr3(false);
            this.r0 = new o05(null);
            return;
        }
        this.q0 = null;
        this.r0 = null;
    }

    @Override
    public final View Q() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.Si));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.n6));
        hashSet.add(Integer.valueOf(pqb.Ri));
        hashSet.add(Integer.valueOf(pqb.Qi));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override
    public final boolean canBeginSlide() {
        return f0(true);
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
            this.actionBar.setTitle(sc6.M0(2131752499, null));
        } else if (z4) {
            this.actionBar.setTitle(sc6.M0(2131748034, null));
        } else if (z) {
            int i4 = (this.I > 0L ? 1 : (this.I == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(sc6.M0(2131752499, null));
            } else {
                aVar.setTitle(sc6.M0(2131749246, null));
            }
        } else {
            int i5 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(sc6.M0(2131750762, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(sc6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(sc6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(sc6.M0(2131750686, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(sc6.M0(2131748038, null));
                } else {
                    aVar3.setTitle(sc6.M0(2131748036, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131748019;
                } else {
                    i = 2131748035;
                }
                aVar4.setTitle(sc6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 24));
        this.f = new or4(context, this.resourceProvider);
        yc ycVar = new yc((byte) 25, context, this);
        this.fragmentView = ycVar;
        ycVar.setFocusableInTouchMode(true);
        ycVar.setDescendantFocusability(131072);
        gd5 gd5Var = new gd5(this, context, this.currentAccount);
        this.h = gd5Var;
        gd5Var.setDelegate(new cd5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new dd5(this, (byte) 1));
        gd5 gd5Var2 = this.h;
        this.a0 = gd5Var2.b;
        this.b0 = gd5Var2.c;
        u0();
        this.f.r.setOnEditorActionListener(new j(this, (byte) 12));
        this.f.r.setOnKeyListener(new hd5(this, (byte) 0));
        this.f.r.addTextChangedListener(new b7(this, (byte) 25));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            r0(arrayList, this.k0, this.l0);
        }
        pl4 pl4Var = new pl4(context, null);
        pl4Var.setViewType(6);
        pl4Var.x = false;
        o5b o5bVar = new o5b(context, pl4Var, 1, null);
        this.s = o5bVar;
        o5bVar.addView(pl4Var);
        this.s.e(true, false);
        this.s.d.setText(sc6.M0(2131747890, null));
        this.r = new a66(1, false);
        l99 l99Var = new l99(context, null);
        this.n = l99Var;
        l99Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        l99 l99Var2 = this.n;
        nd5 nd5Var = new nd5(this, context);
        this.w = nd5Var;
        l99Var2.setAdapter(nd5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        l99 l99Var3 = this.n;
        if (sc6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        l99Var3.setVerticalScrollbarPosition(i2);
        l99 l99Var4 = this.n;
        float f = -this.a;
        ycVar.addView(l99Var4, que.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        ycVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new cp2(this, (byte) 17));
        l99 l99Var5 = this.n;
        l99Var5.X1 = true;
        l99Var5.Y1 = false;
        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
        this.E = wq4Var;
        if (!z2 && !z3 && !z) {
            gd0 gd0Var = new gd0(false);
            gd0Var.l = (short) 180;
            gd0Var.invalidateSelf();
            this.E.c.setImageDrawable(gd0Var);
        } else {
            wq4Var.c.setImageResource(2131231201);
        }
        if (!z4) {
            ycVar.addView(this.E, wq4.b());
        }
        this.E.setOnClickListener(new dd5(this, (byte) 2));
        this.E.e(this.F, false);
        this.E.setContentDescription(sc6.M0(2131747973, null));
        if (z4) {
            this.G = new c81(this, context);
            View view = new View(context);
            nrb.h(pqb.d7, this.resourceProvider, view);
            this.G.addView(view, que.d(-1, 1.0f / gl.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(gl.M(14.0f), gl.M(14.0f), gl.M(14.0f), gl.M(14.0f));
            this.G.addView(linearLayout, que.e(-1, -2, 87));
            d51 d51Var = new d51(this.resourceProvider, context, true);
            d51Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new fn2(2131232641, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) sc6.M0(2131749227, null));
            d51Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(d51Var, que.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            d51Var.setOnClickListener(new dd5(this, (byte) 3));
            d51 d51Var2 = new d51(this.resourceProvider, context, true);
            d51Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new fn2(2131232643, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) sc6.M0(2131749228, null));
            d51Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(d51Var2, que.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            d51Var2.setOnClickListener(new dd5(this, (byte) 4));
            ycVar.addView(this.G, que.e(-1, -2, 87));
            g0();
        }
        w0();
        sm4 sm4Var = new sm4(this, context);
        this.d = sm4Var;
        ycVar.addView(sm4Var, que.e(-1, 0, 48));
        ycVar.addView(this.actionBar);
        ycVar.addView(this.f, que.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        ycVar.addView(this.h);
        l99 l99Var6 = this.n;
        Objects.requireNonNull(l99Var6);
        this.s0 = new ckc(l99Var6, ycVar, new fd5(l99Var6, (byte) 0));
        this.n.G0(new ed5(this, (byte) 3));
        b81 b81Var = new b81(context, this.parentLayout);
        this.e = b81Var;
        ((fm0) b81Var.c).a(false, false);
        ycVar.addView(this.e, que.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        cd5 cd5Var = new cd5(this, (byte) 3);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(view2, cd5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.N) {
            nd5 nd5Var = this.w;
            if (nd5Var != null) {
                nd5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = ce7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof zd5) {
                            ((zd5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ep7.R) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        dr3 dr3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (dr3Var = this.q0) != null) {
            int M = gl.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + gl.M(48.0f) + this.d0;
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
            dr3Var.g(i, this.t0);
            dr3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public final boolean f0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd5.f0(boolean):boolean");
    }

    public final void g0() {
        int i;
        c81 c81Var = this.G;
        if (c81Var == null) {
            return;
        }
        float f = this.c.e;
        c81Var.setTranslationY((1.0f - f) * gl.M(12.0f));
        this.G.setAlpha(f);
        c81 c81Var2 = this.G;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        c81Var2.setVisibility(i);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.n, 4, new Class[]{zd5.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.Ri));
        arrayList.add(new prb(this.n, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.i7));
        arrayList.add(new prb(this.n, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.j7));
        arrayList.add(new prb(this.n, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.k7));
        arrayList.add(new prb(this.h.getSpansContainer(), 0, new Class[]{xd5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ti));
        arrayList.add(new prb(this.h.getSpansContainer(), 0, new Class[]{xd5.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ui));
        arrayList.add(new prb(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
        arrayList.add(new prb(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.y6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final void h0() {
        wq4 wq4Var = this.E;
        if (wq4Var != null) {
            wq4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void i0() {
        if (this.n.c1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.n0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + gl.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = uv6.x(b, this.n.getMeasuredHeight(), (int) ((gl.M(76.0f) + i) * this.c.e));
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i;
        byte b;
        if (this.R) {
            i = gl.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + gl.M(b + 48) + ((int) this.b.f), 0, gl.M(this.a) + this.n0 + i);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void k0() {
        String M0;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        int childCount = this.n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof zd5) {
                zd5 zd5Var = (zd5) childAt;
                Object object = zd5Var.getObject();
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
                            zd5Var.c(z2, true);
                            zd5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.Z != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            zd5Var.c(z, true);
                            zd5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    ej6 ej6Var = this.K;
                    if (ej6Var != null && ej6Var.h(j) >= 0) {
                        zd5Var.c(true, false);
                        zd5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.a0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zd5Var.c(z3, true);
                        zd5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof m65) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    m65 m65Var = (m65) childAt;
                    if (this.Y == null && this.a0.i()) {
                        M0 = "";
                    } else {
                        M0 = sc6.M0(2131751414, null);
                    }
                    m65Var.a(M0, new dd5(this, (byte) 0));
                }
            }
        }
    }

    public final void l0(Canvas canvas, RectF rectF, Paint paint) {
        o05 o05Var;
        canvas.drawRect(rectF, paint);
        if (Build.VERSION.SDK_INT >= 29 && kha.f() && (o05Var = this.r0) != null) {
            o05Var.e(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    public final HashSet m0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a0.m(); i++) {
            hashSet.add(Long.valueOf(this.a0.j(i)));
        }
        return hashSet;
    }

    public final void n0(Context context, View view, int i) {
        long j;
        String str;
        w21 K;
        boolean z;
        nd5 nd5Var = this.w;
        if (i == nd5Var.x) {
            int i2 = this.currentAccount;
            kqb kqbVar = this.resourceProvider;
            ed5 ed5Var = new ed5(this, (byte) 0);
            hd hdVar = new hd(3, null, context);
            hdVar.q(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new eu0(i2, hdVar, context, kqbVar, ed5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && nd5Var.G != 0 && !nd5Var.n) {
            TLRPC.ChatFull chatFull = this.J;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            u88 u88Var = new u88(context, this, chatFull, this.H, z);
            this.e0 = u88Var;
            showDialog(u88Var);
        } else if (view instanceof zd5) {
            zd5 zd5Var = (zd5) view;
            if (zd5Var.r) {
                xd5 xd5Var = this.Y;
                if (xd5Var == null) {
                    xd5 xd5Var2 = new xd5(this.f.r.getContext(), "premium");
                    this.Y = xd5Var2;
                    this.h.a(xd5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(xd5Var);
                    this.Y = null;
                }
                k0();
            } else if (zd5Var.s) {
                xd5 xd5Var3 = this.Z;
                if (xd5Var3 == null) {
                    xd5 xd5Var4 = new xd5(this.f.r.getContext(), "miniapps");
                    this.Z = xd5Var4;
                    this.h.a(xd5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(xd5Var3);
                    this.Z = null;
                }
                k0();
            } else {
                Object object = zd5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                ej6 ej6Var = this.K;
                if (ej6Var == null || ej6Var.h(j) < 0) {
                    if (zd5Var.P) {
                        int i3 = -this.m0;
                        this.m0 = i3;
                        gl.B3(i3, zd5Var, null);
                        yw0.APP_ERROR.a();
                        if (j >= 0) {
                            str = cec.r(ce7.s1(this.currentAccount).X1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (ce7.s1(this.currentAccount).M3()) {
                            K = e31.b0(this).Q(2131624213, 36, gl.T2(sc6.a0(null, null, 2131743407, str)));
                        } else {
                            K = e31.b0(this).K(2131624213, gl.T2(sc6.a0(null, null, 2131743407, str)), sc6.M0(2131743406, null), new ed5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    xd5 xd5Var5 = (xd5) this.a0.f(j);
                    if (xd5Var5 != null) {
                        this.h.c(xd5Var5);
                    } else {
                        int i4 = this.L;
                        if (i4 == 0 || this.a0.m() != i4) {
                            if (this.N == 0 && this.a0.m() == getMessagesController().O2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = sc6.M0(2131689472, null);
                                hd hdVar2 = alertDialog$Builder.a;
                                hdVar2.S = M0;
                                hdVar2.U = sc6.M0(2131745014, null);
                                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                showDialog(hdVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.S && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                e31.b0(this).t(sc6.M0(2131753093, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = fd2.w(4, M02);
                                        hd hdVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            hdVar3.S = sc6.M0(2131754454, null);
                                            hdVar3.U = sc6.M0(2131754453, null);
                                            alertDialog$Builder2.j(sc6.M0(2131754459, null), new d44(this, user, (byte) 6));
                                            alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                        } else {
                                            hdVar3.U = sc6.M0(2131752539, null);
                                            alertDialog$Builder2.j(sc6.M0(2131747550, null), null);
                                        }
                                        showDialog(hdVar3);
                                        return;
                                    }
                                }
                                getMessagesController().i4(user, !this.U, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().a4((TLRPC.Chat) object, !this.U);
                            }
                            xd5 xd5Var6 = new xd5(this.f.r.getContext(), object);
                            this.h.a(xd5Var6);
                            xd5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    w0();
                    if (!this.U && !this.T) {
                        k0();
                    } else {
                        gl.F3(this.f.r);
                    }
                    if (this.f.r.length() > 0) {
                        this.f.r.setText((CharSequence) null);
                    }
                }
            }
        }
    }

    @Override
    public final void o(i5d i5dVar) {
        this.o0 = i5dVar.a.f(8).d;
        h0();
    }

    public final void o0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.a0.j(i2))));
        }
        jd5 jd5Var = this.y;
        if (jd5Var != null) {
            jd5Var.f(i, arrayList);
        }
        finishFragment();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!f0(z)) {
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(View view) {
        xd5 xd5Var = (xd5) view;
        if (xd5Var.E) {
            this.c0 = null;
            this.h.c(xd5Var);
            w0();
            k0();
            return;
        }
        xd5 xd5Var2 = this.c0;
        if (xd5Var2 != null) {
            xd5Var2.a();
        }
        this.c0 = xd5Var;
        xd5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ep7.R);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.R);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            or4 or4Var = this.f;
            if (or4Var != null) {
                or4Var.updateColors();
            }
            wq4 wq4Var = this.E;
            if (wq4Var != null) {
                wq4Var.updateColors();
            }
            x0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final boolean q0() {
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
                    String G = sc6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i3)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(uv2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    ce7 messagesController = getMessagesController();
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
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.T2(sc6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.a0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new qac(gl.o()), indexOf, format.length() + indexOf, 33);
                        }
                        hdVar.U = spannableStringBuilder;
                    } else {
                        if (M0 != null) {
                            str = M0.title;
                        }
                        hdVar.U = gl.T2(sc6.a0(null, null, 2131754392, sb, str));
                    }
                    bh2[] bh2VarArr = new bh2[1];
                    if (!fd2.T(M0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        bh2 bh2Var = new bh2(1, this.resourceProvider, getParentActivity());
                        bh2VarArr[0] = bh2Var;
                        bh2Var.setBackground(pqb.L0(false));
                        bh2VarArr[0].setMultiline(true);
                        if (this.a0.m() == 1) {
                            bh2VarArr[0].e(gl.T2(sc6.a0(null, null, 2131754386, cec.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                        } else {
                            bh2VarArr[0].e(sc6.M0(2131754391, null), "", true, false, false);
                        }
                        bh2 bh2Var2 = bh2VarArr[0];
                        if (sc6.a0) {
                            M = gl.M(16.0f);
                        } else {
                            M = gl.M(8.0f);
                        }
                        if (sc6.a0) {
                            M2 = gl.M(8.0f);
                        } else {
                            M2 = gl.M(16.0f);
                        }
                        bh2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(bh2VarArr[0], que.o(-1, -2));
                        bh2VarArr[0].setOnClickListener(new ie(bh2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(sc6.M0(2131754479, null), new d44(this, bh2VarArr, (byte) 7));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    showDialog(hdVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.a0.m(); i4++) {
                    arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.a0.j(i4)))));
                }
                ce7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                    tL_channels_inviteToChannel.channel = messagesController2.h1(j);
                    tL_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new w97(messagesController2, tL_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(ep7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new cv1(bundle), true);
                return true;
            } else if (this.F) {
                if (z2) {
                    o0(0);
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
                    presentFragment(new vd5(bundle2));
                    return true;
                }
                kd5 kd5Var = this.x;
                if (kd5Var != null) {
                    if (this.Y != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.Z != null) {
                        z3 = true;
                    }
                    kd5Var.a(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    public final void r0(ArrayList arrayList, boolean z, boolean z2) {
        Object X1;
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        gd5 gd5Var = this.h;
        if (gd5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        xd5 xd5Var = this.Y;
        if (z) {
            if (xd5Var == null) {
                xd5 xd5Var2 = new xd5(getParentActivity(), "premium");
                this.Y = xd5Var2;
                this.h.a(xd5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (xd5Var != null) {
            gd5Var.c(xd5Var);
            this.Y = null;
        }
        xd5 xd5Var3 = this.Z;
        if (z2) {
            if (xd5Var3 == null) {
                xd5 xd5Var4 = new xd5(getParentActivity(), "miniApps");
                this.Z = xd5Var4;
                this.h.a(xd5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (xd5Var3 != null) {
            this.h.c(xd5Var3);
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
                xd5 xd5Var5 = new xd5(getParentActivity(), X1);
                this.h.a(xd5Var5);
                xd5Var5.setOnClickListener(this);
            }
        }
        rr4 rr4Var = this.h.d;
        AnimatorSet animatorSet = rr4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            rr4Var.a.setupEndValues();
            rr4Var.a.cancel();
        }
        gl.W3(this.n);
    }

    public final void s0(int i) {
        if (this.isPaused) {
            return;
        }
        gl.L(this.n, new rl3(this, i, (byte) 15));
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            j0();
            or4 or4Var = this.f;
            c94 c94Var2 = this.b;
            or4Var.setTranslationY(c94Var2.f);
            i0();
            this.e.setTranslationY(gl.M(48.0f) + c94Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((fm0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            g0();
            i0();
        }
    }

    public final void t0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void u0() {
        nd5 nd5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.N == 2) {
            l7Var.setHint(sc6.M0(2131754389, null));
        } else if (!this.S && ((nd5Var = this.w) == null || nd5Var.H != 0)) {
            if (!this.P && !this.Q) {
                if (this.R) {
                    l7Var.setHint(sc6.M0(2131748033, null));
                    return;
                } else {
                    l7Var.setHint(sc6.M0(2131745315, null));
                    return;
                }
            }
            l7Var.setHint(sc6.M0(2131745488, null));
        } else {
            l7Var.setHint(sc6.M0(2131745489, null));
        }
    }

    public final void w0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(sc6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(sc6.a0(null, null, 2131748365, sc6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(sc6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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
            l99 l99Var = this.n;
            if (l99Var != null) {
                l99Var.A1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            gd5 gd5Var = this.h;
            if (gd5Var != null && gd5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof xd5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void O() {
    }

    @Override
    public final void w() {
    }

    public void p0(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
