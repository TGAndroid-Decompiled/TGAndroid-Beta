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
public class ei5 extends e implements nu7, za4, View.OnClickListener, had {
    public gt4 E;
    public boolean F;
    public m91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public vn6 K;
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
    public li5 Y;
    public li5 Z;
    public final byte a;
    public vn6 a0;
    public final ab4 b;
    public ArrayList b0;
    public final on0 c;
    public li5 c0;
    public cp4 d;
    public int d0;
    public k91 e;
    public he8 e0;
    public zt4 f;
    public boolean f0;
    public final HashSet g0;
    public vh5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public ye9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final ct3 q0;
    public pa6 r;
    public final v45 r0;
    public gbb s;
    public tpc s0;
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
        r63 r63Var = r63.h;
        this.b = new ab4(3, this, r63Var, 350L);
        this.c = new on0(4, this, r63Var, 350L, false);
        this.a0 = new vn6();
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
                this.L = getMessagesController().n4.G3.f() - 1;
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
            this.q0 = new ct3(false);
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
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.Qi));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.n6));
        hashSet.add(Integer.valueOf(jwb.Pi));
        hashSet.add(Integer.valueOf(jwb.Oi));
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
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
            this.actionBar.setTitle(jh6.M0(2131752501, null));
        } else if (z4) {
            this.actionBar.setTitle(jh6.M0(2131748015, null));
        } else if (z) {
            int i4 = (this.I > 0L ? 1 : (this.I == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(jh6.M0(2131752501, null));
            } else {
                aVar.setTitle(jh6.M0(2131749230, null));
            }
        } else {
            int i5 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(jh6.M0(2131750764, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(jh6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(jh6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(jh6.M0(2131750688, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(jh6.M0(2131748019, null));
                } else {
                    aVar3.setTitle(jh6.M0(2131748017, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131748000;
                } else {
                    i = 2131748016;
                }
                aVar4.setTitle(jh6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 24));
        this.f = new zt4(context, this.resourceProvider);
        jd jdVar = new jd((byte) 26, context, this);
        this.fragmentView = jdVar;
        jdVar.setFocusableInTouchMode(true);
        jdVar.setDescendantFocusability(131072);
        vh5 vh5Var = new vh5(this, context, this.currentAccount);
        this.h = vh5Var;
        vh5Var.setDelegate(new rh5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new sh5(this, (byte) 1));
        vh5 vh5Var2 = this.h;
        this.a0 = vh5Var2.b;
        this.b0 = vh5Var2.c;
        x0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 13));
        this.f.r.setOnKeyListener(new wh5(this, (byte) 0));
        this.f.r.addTextChangedListener(new d7(this, (byte) 26));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            u0(arrayList, this.k0, this.l0);
        }
        ao4 ao4Var = new ao4(context, null);
        ao4Var.setViewType(6);
        ao4Var.x = false;
        gbb gbbVar = new gbb(context, ao4Var, 1, null);
        this.s = gbbVar;
        gbbVar.addView(ao4Var);
        this.s.e(true, false);
        this.s.d.setText(jh6.M0(2131747829, null));
        this.r = new pa6(1, false);
        ye9 ye9Var = new ye9(context, null);
        this.n = ye9Var;
        ye9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        ye9 ye9Var2 = this.n;
        ci5 ci5Var = new ci5(this, context);
        this.w = ci5Var;
        ye9Var2.setAdapter(ci5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        ye9 ye9Var3 = this.n;
        if (jh6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ye9Var3.setVerticalScrollbarPosition(i2);
        ye9 ye9Var4 = this.n;
        float f = -this.a;
        jdVar.addView(ye9Var4, b1f.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        jdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new pq2(this, (byte) 19));
        ye9 ye9Var5 = this.n;
        ye9Var5.X1 = true;
        ye9Var5.Y1 = false;
        gt4 gt4Var = new gt4(this.resourceProvider, context, false);
        this.E = gt4Var;
        if (!z2 && !z3 && !z) {
            oe0 oe0Var = new oe0(false);
            oe0Var.l = (short) 180;
            oe0Var.invalidateSelf();
            this.E.c.setImageDrawable(oe0Var);
        } else {
            gt4Var.c.setImageResource(2131231201);
        }
        if (!z4) {
            jdVar.addView(this.E, gt4.b());
        }
        this.E.setOnClickListener(new sh5(this, (byte) 2));
        this.E.e(this.F, false);
        this.E.setContentDescription(jh6.M0(2131747912, null));
        if (z4) {
            this.G = new m91(this, context);
            View view = new View(context);
            hxb.h(jwb.d7, this.resourceProvider, view);
            this.G.addView(view, b1f.d(-1, 1.0f / am.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(am.M(14.0f), am.M(14.0f), am.M(14.0f), am.M(14.0f));
            this.G.addView(linearLayout, b1f.e(-1, -2, 87));
            l61 l61Var = new l61(this.resourceProvider, context, true);
            l61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new wo2(2131232648, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) jh6.M0(2131749211, null));
            l61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(l61Var, b1f.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            l61Var.setOnClickListener(new sh5(this, (byte) 3));
            l61 l61Var2 = new l61(this.resourceProvider, context, true);
            l61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new wo2(2131232650, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) jh6.M0(2131749212, null));
            l61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(l61Var2, b1f.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            l61Var2.setOnClickListener(new sh5(this, (byte) 4));
            jdVar.addView(this.G, b1f.e(-1, -2, 87));
            j0();
        }
        y0();
        cp4 cp4Var = new cp4(this, context);
        this.d = cp4Var;
        jdVar.addView(cp4Var, b1f.e(-1, 0, 48));
        jdVar.addView(this.actionBar);
        jdVar.addView(this.f, b1f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        jdVar.addView(this.h);
        ye9 ye9Var6 = this.n;
        Objects.requireNonNull(ye9Var6);
        this.s0 = new tpc(ye9Var6, jdVar, new uh5(ye9Var6, (byte) 0));
        this.n.H0(new th5(this, (byte) 3));
        k91 k91Var = new k91(context, this.parentLayout);
        this.e = k91Var;
        ((on0) k91Var.c).a(false, false);
        jdVar.addView(this.e, b1f.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        rh5 rh5Var = new rh5(this, (byte) 3);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(view2, rh5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.N) {
            ci5 ci5Var = this.w;
            if (ci5Var != null) {
                ci5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = li7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof mi5) {
                            ((mi5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ru7.T) {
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
        arrayList.add(new jxb(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l7));
        arrayList.add(new jxb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m7));
        arrayList.add(new jxb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n7));
        arrayList.add(new jxb(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
        arrayList.add(new jxb(this.n, 4, new Class[]{mi5.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.Pi));
        arrayList.add(new jxb(this.n, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.i7));
        arrayList.add(new jxb(this.n, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.j7));
        arrayList.add(new jxb(this.n, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.k7));
        arrayList.add(new jxb(this.h.getSpansContainer(), 0, new Class[]{li5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ri));
        arrayList.add(new jxb(this.h.getSpansContainer(), 0, new Class[]{li5.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Si));
        arrayList.add(new jxb(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G6));
        arrayList.add(new jxb(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.y6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final void h0() {
        ct3 ct3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (ct3Var = this.q0) != null) {
            int M = am.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + am.M(48.0f) + this.d0;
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
            ct3Var.g(i, this.t0);
            ct3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public final boolean i0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei5.i0(boolean):boolean");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i;
        m91 m91Var = this.G;
        if (m91Var == null) {
            return;
        }
        float f = this.c.e;
        m91Var.setTranslationY((1.0f - f) * am.M(12.0f));
        this.G.setAlpha(f);
        m91 m91Var2 = this.G;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        m91Var2.setVisibility(i);
    }

    public final void k0() {
        gt4 gt4Var = this.E;
        if (gt4Var != null) {
            gt4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void l0() {
        if (this.n.e1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.n0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + am.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = xz6.x(b, this.n.getMeasuredHeight(), (int) ((am.M(76.0f) + i) * this.c.e));
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void m0() {
        int i;
        byte b;
        if (this.R) {
            i = am.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + am.M(b + 48) + ((int) this.b.f), 0, am.M(this.a) + this.n0 + i);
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
            if (childAt instanceof mi5) {
                mi5 mi5Var = (mi5) childAt;
                Object object = mi5Var.getObject();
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
                            mi5Var.c(z2, true);
                            mi5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.Z != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mi5Var.c(z, true);
                            mi5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    vn6 vn6Var = this.K;
                    if (vn6Var != null && vn6Var.h(j) >= 0) {
                        mi5Var.c(true, false);
                        mi5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.a0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        mi5Var.c(z3, true);
                        mi5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof ab5) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    ab5 ab5Var = (ab5) childAt;
                    if (this.Y == null && this.a0.i()) {
                        M0 = "";
                    } else {
                        M0 = jh6.M0(2131751416, null);
                    }
                    ab5Var.a(M0, new sh5(this, (byte) 0));
                }
            }
        }
    }

    public final void o0(Canvas canvas, RectF rectF, Paint paint) {
        v45 v45Var;
        canvas.drawRect(rectF, paint);
        if (uma.f() && (v45Var = this.r0) != null) {
            v45Var.P(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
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
        li5 li5Var = (li5) view;
        if (li5Var.E) {
            this.c0 = null;
            this.h.c(li5Var);
            y0();
            n0();
            return;
        }
        li5 li5Var2 = this.c0;
        if (li5Var2 != null) {
            li5Var2.a();
        }
        this.c0 = li5Var;
        li5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ru7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ru7.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            zt4 zt4Var = this.f;
            if (zt4Var != null) {
                zt4Var.updateColors();
            }
            gt4 gt4Var = this.E;
            if (gt4Var != null) {
                gt4Var.updateColors();
            }
            z0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void p(kbd kbdVar) {
        this.o0 = kbdVar.a.f(8).d;
        k0();
    }

    public final HashSet p0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a0.m(); i++) {
            hashSet.add(Long.valueOf(this.a0.j(i)));
        }
        return hashSet;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            m0();
            zt4 zt4Var = this.f;
            ab4 ab4Var2 = this.b;
            zt4Var.setTranslationY(ab4Var2.f);
            l0();
            this.e.setTranslationY(am.M(48.0f) + ab4Var2.f);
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

    public final void q0(Context context, View view, int i) {
        long j;
        String str;
        e41 K;
        boolean z;
        ci5 ci5Var = this.w;
        if (i == ci5Var.x) {
            int i2 = this.currentAccount;
            ewb ewbVar = this.resourceProvider;
            th5 th5Var = new th5(this, (byte) 0);
            ce ceVar = new ce(3, null, context);
            ceVar.r(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new nv0(i2, ceVar, context, ewbVar, th5Var, (byte) 1));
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
            he8 he8Var = new he8(context, this, chatFull, this.H, z);
            this.e0 = he8Var;
            showDialog(he8Var);
        } else if (view instanceof mi5) {
            mi5 mi5Var = (mi5) view;
            if (mi5Var.r) {
                li5 li5Var = this.Y;
                if (li5Var == null) {
                    li5 li5Var2 = new li5(this.f.r.getContext(), "premium");
                    this.Y = li5Var2;
                    this.h.a(li5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(li5Var);
                    this.Y = null;
                }
                n0();
            } else if (mi5Var.s) {
                li5 li5Var3 = this.Z;
                if (li5Var3 == null) {
                    li5 li5Var4 = new li5(this.f.r.getContext(), "miniapps");
                    this.Z = li5Var4;
                    this.h.a(li5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(li5Var3);
                    this.Z = null;
                }
                n0();
            } else {
                Object object = mi5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                vn6 vn6Var = this.K;
                if (vn6Var == null || vn6Var.h(j) < 0) {
                    if (mi5Var.P) {
                        int i3 = -this.m0;
                        this.m0 = i3;
                        am.D3(i3, mi5Var, null);
                        gy0.APP_ERROR.a();
                        if (j >= 0) {
                            str = rjc.r(li7.s1(this.currentAccount).X1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (li7.s1(this.currentAccount).N3()) {
                            K = m41.b0(this).Q(2131624214, 36, am.V2(jh6.a0(null, null, 2131743334, str)));
                        } else {
                            K = m41.b0(this).K(2131624214, am.V2(jh6.a0(null, null, 2131743334, str)), jh6.M0(2131743333, null), new th5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    li5 li5Var5 = (li5) this.a0.f(j);
                    if (li5Var5 != null) {
                        this.h.c(li5Var5);
                    } else {
                        int i4 = this.L;
                        if (i4 == 0 || this.a0.m() != i4) {
                            if (this.N == 0 && this.a0.m() == getMessagesController().Q2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = jh6.M0(2131689472, null);
                                ce ceVar2 = alertDialog$Builder.a;
                                ceVar2.S = M0;
                                ceVar2.U = jh6.M0(2131744944, null);
                                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                showDialog(ceVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.S && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                m41.b0(this).t(jh6.M0(2131753095, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                lf4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = ve2.w(4, M02);
                                        ce ceVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            ceVar3.S = jh6.M0(2131754454, null);
                                            ceVar3.U = jh6.M0(2131754453, null);
                                            alertDialog$Builder2.j(jh6.M0(2131754459, null), new e64(this, user, (byte) 6));
                                            alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                        } else {
                                            ceVar3.U = jh6.M0(2131752541, null);
                                            alertDialog$Builder2.j(jh6.M0(2131747489, null), null);
                                        }
                                        showDialog(ceVar3);
                                        return;
                                    }
                                }
                                getMessagesController().j4(user, !this.U, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().b4((TLRPC.Chat) object, !this.U);
                            }
                            li5 li5Var6 = new li5(this.f.r.getContext(), object);
                            this.h.a(li5Var6);
                            li5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    y0();
                    if (!this.U && !this.T) {
                        n0();
                    } else {
                        am.H3(this.f.r);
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
        yh5 yh5Var = this.y;
        if (yh5Var != null) {
            yh5Var.h(i, arrayList);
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
                    String G = jh6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i3)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(px2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    li7 messagesController = getMessagesController();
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
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(am.V2(jh6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.a0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new dgc(am.o()), indexOf, format.length() + indexOf, 33);
                        }
                        ceVar.U = spannableStringBuilder;
                    } else {
                        if (M0 != null) {
                            str = M0.title;
                        }
                        ceVar.U = am.V2(jh6.a0(null, null, 2131754392, sb, str));
                    }
                    ri2[] ri2VarArr = new ri2[1];
                    if (!ve2.T(M0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ri2 ri2Var = new ri2(1, this.resourceProvider, getParentActivity());
                        ri2VarArr[0] = ri2Var;
                        ri2Var.setBackground(jwb.M0(false));
                        ri2VarArr[0].setMultiline(true);
                        if (this.a0.m() == 1) {
                            ri2VarArr[0].e(am.V2(jh6.a0(null, null, 2131754386, rjc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                        } else {
                            ri2VarArr[0].e(jh6.M0(2131754391, null), "", true, false, false);
                        }
                        ri2 ri2Var2 = ri2VarArr[0];
                        if (jh6.a0) {
                            M = am.M(16.0f);
                        } else {
                            M = am.M(8.0f);
                        }
                        if (jh6.a0) {
                            M2 = am.M(8.0f);
                        } else {
                            M2 = am.M(16.0f);
                        }
                        ri2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(ri2VarArr[0], b1f.o(-1, -2));
                        ri2VarArr[0].setOnClickListener(new cf(ri2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(jh6.M0(2131754479, null), new e64(this, ri2VarArr, (byte) 7));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    showDialog(ceVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.a0.m(); i4++) {
                    arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.a0.j(i4)))));
                }
                li7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                    tL_channels_inviteToChannel.channel = messagesController2.h1(j);
                    tL_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new de7(messagesController2, tL_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(ru7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new hw1(bundle), true);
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
                    presentFragment(new ji5(bundle2));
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

    public final void u0(ArrayList arrayList, boolean z, boolean z2) {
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
        li5 li5Var = this.Y;
        if (z) {
            if (li5Var == null) {
                li5 li5Var2 = new li5(getParentActivity(), "premium");
                this.Y = li5Var2;
                this.h.a(li5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (li5Var != null) {
            vh5Var.c(li5Var);
            this.Y = null;
        }
        li5 li5Var3 = this.Z;
        if (z2) {
            if (li5Var3 == null) {
                li5 li5Var4 = new li5(getParentActivity(), "miniApps");
                this.Z = li5Var4;
                this.h.a(li5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (li5Var3 != null) {
            this.h.c(li5Var3);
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
                li5 li5Var5 = new li5(getParentActivity(), X1);
                this.h.a(li5Var5);
                li5Var5.setOnClickListener(this);
            }
        }
        cu4 cu4Var = this.h.d;
        AnimatorSet animatorSet = cu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            cu4Var.a.setupEndValues();
            cu4Var.a.cancel();
        }
        am.Y3(this.n);
    }

    public final void v0(int i) {
        if (this.isPaused) {
            return;
        }
        am.L(this.n, new t23(this, i, (byte) 17));
    }

    public final void w0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void x0() {
        ci5 ci5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.N == 2) {
            n7Var.setHint(jh6.M0(2131754389, null));
        } else if (!this.S && ((ci5Var = this.w) == null || ci5Var.H != 0)) {
            if (!this.P && !this.Q) {
                if (this.R) {
                    n7Var.setHint(jh6.M0(2131748014, null));
                    return;
                } else {
                    n7Var.setHint(jh6.M0(2131745245, null));
                    return;
                }
            }
            n7Var.setHint(jh6.M0(2131745424, null));
        } else {
            n7Var.setHint(jh6.M0(2131745425, null));
        }
    }

    public final void y0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(jh6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(jh6.a0(null, null, 2131748346, jh6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(jh6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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
            ye9 ye9Var = this.n;
            if (ye9Var != null) {
                ye9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            vh5 vh5Var = this.h;
            if (vh5Var != null && vh5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof li5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
    public final void I(float f, int i) {
    }
}
