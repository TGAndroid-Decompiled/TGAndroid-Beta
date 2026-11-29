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
public class le5 extends e implements kp7, v94, View.OnClickListener, q4d {
    public br4 E;
    public boolean F;
    public d91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public zj6 K;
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
    public te5 Y;
    public te5 Z;
    public final byte a;
    public zj6 a0;
    public final w94 b;
    public ArrayList b0;
    public final fn0 c;
    public te5 c0;
    public zc d;
    public int d0;
    public b91 e;
    public f98 e0;
    public tr4 f;
    public boolean f0;
    public final HashSet g0;
    public ce5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public u99 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final as3 q0;
    public v66 r;
    public final k15 r0;
    public v5b s;
    public okc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public je5 w;
    public ge5 x;
    public fe5 y;

    public le5(Bundle bundle) {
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
        r53 r53Var = r53.h;
        this.b = new w94(3, this, r53Var, 350L);
        this.c = new fn0(4, this, r53Var, 350L, false);
        this.a0 = new zj6();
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
                this.L = getMessagesController().m4.E3.f() - 1;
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
            this.q0 = new as3(false);
            this.r0 = new k15(null);
            return;
        }
        this.q0 = null;
        this.r0 = null;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            l0();
            tr4 tr4Var = this.f;
            w94 w94Var2 = this.b;
            tr4Var.setTranslationY(w94Var2.f);
            k0();
            this.e.setTranslationY(hm.L(48.0f) + w94Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((fn0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            i0();
            k0();
        }
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.Si));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.n6));
        hashSet.add(Integer.valueOf(brb.Ri));
        hashSet.add(Integer.valueOf(brb.Qi));
        hashSet.add(Integer.valueOf(brb.e7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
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
        this.actionBar.setBackButtonImage(2131231244);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.M);
        boolean z2 = this.Q;
        boolean z3 = this.P;
        boolean z4 = this.R;
        if (!isEmpty) {
            this.actionBar.setTitle(this.M);
        } else if (i3 == 2) {
            this.actionBar.setTitle(nd6.M0(2131752475, null));
        } else if (z4) {
            this.actionBar.setTitle(nd6.M0(2131748010, null));
        } else if (z) {
            int i4 = (this.I > 0L ? 1 : (this.I == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(nd6.M0(2131752475, null));
            } else {
                aVar.setTitle(nd6.M0(2131749222, null));
            }
        } else {
            int i5 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(nd6.M0(2131750738, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(nd6.M0(2131754230, null));
                } else {
                    aVar2.setTitle(nd6.M0(2131754228, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(nd6.M0(2131750662, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(nd6.M0(2131748014, null));
                } else {
                    aVar3.setTitle(nd6.M0(2131748012, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131747995;
                } else {
                    i = 2131748011;
                }
                aVar4.setTitle(nd6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 24));
        this.f = new tr4(context, this.resourceProvider);
        zd zdVar = new zd((byte) 25, context, this);
        this.fragmentView = zdVar;
        zdVar.setFocusableInTouchMode(true);
        zdVar.setDescendantFocusability(131072);
        ce5 ce5Var = new ce5(this, context, this.currentAccount);
        this.h = ce5Var;
        ce5Var.setDelegate(new yd5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new zd5(this, (byte) 1));
        ce5 ce5Var2 = this.h;
        this.a0 = ce5Var2.b;
        this.b0 = ce5Var2.c;
        w0();
        this.f.r.setOnEditorActionListener(new j(this, (byte) 13));
        this.f.r.setOnKeyListener(new de5(this, (byte) 0));
        this.f.r.addTextChangedListener(new b7(this, (byte) 26));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            t0(arrayList, this.k0, this.l0);
        }
        xl4 xl4Var = new xl4(context, null);
        xl4Var.setViewType(6);
        xl4Var.x = false;
        v5b v5bVar = new v5b(context, xl4Var, 1, null);
        this.s = v5bVar;
        v5bVar.addView(xl4Var);
        this.s.e(true, false);
        this.s.d.setText(nd6.M0(2131747866, null));
        this.r = new v66(1, false);
        u99 u99Var = new u99(context, null);
        this.n = u99Var;
        u99Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        u99 u99Var2 = this.n;
        je5 je5Var = new je5(this, context);
        this.w = je5Var;
        u99Var2.setAdapter(je5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        u99 u99Var3 = this.n;
        if (nd6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        u99Var3.setVerticalScrollbarPosition(i2);
        u99 u99Var4 = this.n;
        float f = -this.a;
        zdVar.addView(u99Var4, dve.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        zdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new wp2(this, (byte) 18));
        u99 u99Var5 = this.n;
        u99Var5.X1 = true;
        u99Var5.Y1 = false;
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.E = br4Var;
        if (!z2 && !z3 && !z) {
            ge0 ge0Var = new ge0(false);
            ge0Var.l = (short) 180;
            ge0Var.invalidateSelf();
            this.E.c.setImageDrawable(ge0Var);
        } else {
            br4Var.c.setImageResource(2131231199);
        }
        if (!z4) {
            zdVar.addView(this.E, br4.b());
        }
        this.E.setOnClickListener(new zd5(this, (byte) 2));
        this.E.e(this.F, false);
        this.E.setContentDescription(nd6.M0(2131747949, null));
        if (z4) {
            this.G = new d91(this, context);
            View view = new View(context);
            asb.h(brb.d7, this.resourceProvider, view);
            this.G.addView(view, dve.d(-1, 1.0f / hm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(hm.L(14.0f), hm.L(14.0f), hm.L(14.0f), hm.L(14.0f));
            this.G.addView(linearLayout, dve.e(-1, -2, 87));
            c61 c61Var = new c61(this.resourceProvider, context, true);
            c61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new do2(2131232639, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131749203, null));
            c61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(c61Var, dve.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            c61Var.setOnClickListener(new zd5(this, (byte) 3));
            c61 c61Var2 = new c61(this.resourceProvider, context, true);
            c61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new do2(2131232641, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) nd6.M0(2131749204, null));
            c61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(c61Var2, dve.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            c61Var2.setOnClickListener(new zd5(this, (byte) 4));
            zdVar.addView(this.G, dve.e(-1, -2, 87));
            i0();
        }
        x0();
        zc zcVar = new zc(this, context);
        this.d = zcVar;
        zdVar.addView(zcVar, dve.e(-1, 0, 48));
        zdVar.addView(this.actionBar);
        zdVar.addView(this.f, dve.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        zdVar.addView(this.h);
        u99 u99Var6 = this.n;
        Objects.requireNonNull(u99Var6);
        this.s0 = new okc(u99Var6, zdVar, new be5(u99Var6, (byte) 0));
        this.n.F0(new ae5(this, (byte) 3));
        b91 b91Var = new b91(context, this.parentLayout);
        this.e = b91Var;
        ((fn0) b91Var.c).a(false, false);
        zdVar.addView(this.e, dve.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        yd5 yd5Var = new yd5(this, (byte) 3);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(view2, yd5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.N) {
            je5 je5Var = this.w;
            if (je5Var != null) {
                je5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = ye7.t5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof ue5) {
                            ((ue5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == op7.R) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        as3 as3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (as3Var = this.q0) != null) {
            int L = hm.L(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + hm.L(48.0f) + this.d0;
            RectF rectF = this.u0;
            rectF.set(0.0f, 0.0f, this.fragmentView.getMeasuredWidth(), measuredHeight);
            float f = -L;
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
            as3Var.g(i, this.t0);
            as3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l7));
        arrayList.add(new csb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.m7));
        arrayList.add(new csb(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.n7));
        arrayList.add(new csb(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
        arrayList.add(new csb(this.n, 4, new Class[]{ue5.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.Ri));
        arrayList.add(new csb(this.n, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.i7));
        arrayList.add(new csb(this.n, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.j7));
        arrayList.add(new csb(this.n, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.k7));
        arrayList.add(new csb(this.h.getSpansContainer(), 0, new Class[]{te5.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ti));
        arrayList.add(new csb(this.h.getSpansContainer(), 0, new Class[]{te5.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ui));
        arrayList.add(new csb(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G6));
        arrayList.add(new csb(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.y6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final boolean h0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le5.h0(boolean):boolean");
    }

    public final void i0() {
        int i;
        d91 d91Var = this.G;
        if (d91Var == null) {
            return;
        }
        float f = this.c.e;
        d91Var.setTranslationY((1.0f - f) * hm.L(12.0f));
        this.G.setAlpha(f);
        d91 d91Var2 = this.G;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        d91Var2.setVisibility(i);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        br4 br4Var = this.E;
        if (br4Var != null) {
            br4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void k0() {
        if (this.n.b1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.n0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + hm.L(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = ow6.x(b, this.n.getMeasuredHeight(), (int) ((hm.L(76.0f) + i) * this.c.e));
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void l0() {
        int i;
        byte b;
        if (this.R) {
            i = hm.L(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + hm.L(b + 48) + ((int) this.b.f), 0, hm.L(this.a) + this.n0 + i);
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
            if (childAt instanceof ue5) {
                ue5 ue5Var = (ue5) childAt;
                Object object = ue5Var.getObject();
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
                            ue5Var.c(z2, true);
                            ue5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.Z != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ue5Var.c(z, true);
                            ue5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    zj6 zj6Var = this.K;
                    if (zj6Var != null && zj6Var.h(j) >= 0) {
                        ue5Var.c(true, false);
                        ue5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.a0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ue5Var.c(z3, true);
                        ue5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof h75) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    h75 h75Var = (h75) childAt;
                    if (this.Y == null && this.a0.i()) {
                        M0 = "";
                    } else {
                        M0 = nd6.M0(2131751390, null);
                    }
                    h75Var.a(M0, new zd5(this, (byte) 0));
                }
            }
        }
    }

    public final void n0(Canvas canvas, RectF rectF, Paint paint) {
        k15 k15Var;
        canvas.drawRect(rectF, paint);
        if (Build.VERSION.SDK_INT >= 29 && rha.f() && (k15Var = this.r0) != null) {
            k15Var.e(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    @Override
    public final void o(t5d t5dVar) {
        this.o0 = t5dVar.a.f(8).d;
        j0();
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
        te5 te5Var = (te5) view;
        if (te5Var.E) {
            this.c0 = null;
            this.h.c(te5Var);
            x0();
            m0();
            return;
        }
        te5 te5Var2 = this.c0;
        if (te5Var2 != null) {
            te5Var2.a();
        }
        this.c0 = te5Var;
        te5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, op7.R);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.R);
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
            y0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void p0(Context context, View view, int i) {
        long j;
        String str;
        v31 K;
        boolean z;
        je5 je5Var = this.w;
        if (i == je5Var.x) {
            int i2 = this.currentAccount;
            wqb wqbVar = this.resourceProvider;
            ae5 ae5Var = new ae5(this, (byte) 0);
            ie ieVar = new ie(3, null, context);
            ieVar.q(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new ev0(i2, ieVar, context, wqbVar, ae5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && je5Var.G != 0 && !je5Var.n) {
            TLRPC.ChatFull chatFull = this.J;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            f98 f98Var = new f98(context, this, chatFull, this.H, z);
            this.e0 = f98Var;
            showDialog(f98Var);
        } else if (view instanceof ue5) {
            ue5 ue5Var = (ue5) view;
            if (ue5Var.r) {
                te5 te5Var = this.Y;
                if (te5Var == null) {
                    te5 te5Var2 = new te5(this.f.r.getContext(), "premium");
                    this.Y = te5Var2;
                    this.h.a(te5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(te5Var);
                    this.Y = null;
                }
                m0();
            } else if (ue5Var.s) {
                te5 te5Var3 = this.Z;
                if (te5Var3 == null) {
                    te5 te5Var4 = new te5(this.f.r.getContext(), "miniapps");
                    this.Z = te5Var4;
                    this.h.a(te5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(te5Var3);
                    this.Z = null;
                }
                m0();
            } else {
                Object object = ue5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                zj6 zj6Var = this.K;
                if (zj6Var == null || zj6Var.h(j) < 0) {
                    if (ue5Var.P) {
                        int i3 = -this.m0;
                        this.m0 = i3;
                        hm.A3(i3, ue5Var, null);
                        xx0.APP_ERROR.a();
                        if (j >= 0) {
                            str = nec.r(ye7.t1(this.currentAccount).Y1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (ye7.t1(this.currentAccount).N3()) {
                            K = d41.b0(this).Q(2131624211, 36, hm.S2(nd6.a0(null, null, 2131743383, str)));
                        } else {
                            K = d41.b0(this).K(2131624211, hm.S2(nd6.a0(null, null, 2131743383, str)), nd6.M0(2131743382, null), new ae5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    te5 te5Var5 = (te5) this.a0.f(j);
                    if (te5Var5 != null) {
                        this.h.c(te5Var5);
                    } else {
                        int i4 = this.L;
                        if (i4 == 0 || this.a0.m() != i4) {
                            if (this.N == 0 && this.a0.m() == getMessagesController().O2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = nd6.M0(2131689472, null);
                                ie ieVar2 = alertDialog$Builder.a;
                                ieVar2.S = M0;
                                ieVar2.U = nd6.M0(2131744990, null);
                                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                showDialog(ieVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.S && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                d41.b0(this).t(nd6.M0(2131753069, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = de2.w(4, N0);
                                        ie ieVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            ieVar3.S = nd6.M0(2131754454, null);
                                            ieVar3.U = nd6.M0(2131754453, null);
                                            alertDialog$Builder2.j(nd6.M0(2131754459, null), new z44(this, user, (byte) 6));
                                            alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                        } else {
                                            ieVar3.U = nd6.M0(2131752515, null);
                                            alertDialog$Builder2.j(nd6.M0(2131747526, null), null);
                                        }
                                        showDialog(ieVar3);
                                        return;
                                    }
                                }
                                getMessagesController().j4(user, !this.U, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().b4((TLRPC.Chat) object, !this.U);
                            }
                            te5 te5Var6 = new te5(this.f.r.getContext(), object);
                            this.h.a(te5Var6);
                            te5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    x0();
                    if (!this.U && !this.T) {
                        m0();
                    } else {
                        hm.E3(this.f.r);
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
            arrayList.add(getMessagesController().Y1(Long.valueOf(this.a0.j(i2))));
        }
        fe5 fe5Var = this.y;
        if (fe5Var != null) {
            fe5Var.g(i, arrayList);
        }
        finishFragment();
    }

    public final boolean s0() {
        boolean z;
        int L;
        int L2;
        boolean i = this.a0.i();
        boolean z2 = this.S;
        int i2 = this.N;
        boolean z3 = false;
        if (!i || i2 == 2 || !z2) {
            long j = this.H;
            if (z2) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String G = nd6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.a0.j(i3)));
                        if (Y1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(rw2.m(0, Y1.first_name, Y1.last_name));
                            sb.append("**");
                        }
                    }
                    ye7 messagesController = getMessagesController();
                    if (j == 0) {
                        j = this.I;
                    }
                    TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
                    String str = "";
                    if (this.a0.m() > 5) {
                        int m = this.a0.m();
                        if (N0 != null) {
                            str = N0.title;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.a0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new bbc(hm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        ieVar.U = spannableStringBuilder;
                    } else {
                        if (N0 != null) {
                            str = N0.title;
                        }
                        ieVar.U = hm.S2(nd6.a0(null, null, 2131754392, sb, str));
                    }
                    ai2[] ai2VarArr = new ai2[1];
                    if (!de2.T(N0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ai2 ai2Var = new ai2(1, this.resourceProvider, getParentActivity());
                        ai2VarArr[0] = ai2Var;
                        ai2Var.setBackground(brb.L0(false));
                        ai2VarArr[0].setMultiline(true);
                        if (this.a0.m() == 1) {
                            ai2VarArr[0].e(hm.S2(nd6.a0(null, null, 2131754386, nec.k(getMessagesController().Y1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                        } else {
                            ai2VarArr[0].e(nd6.M0(2131754391, null), "", true, false, false);
                        }
                        ai2 ai2Var2 = ai2VarArr[0];
                        if (nd6.a0) {
                            L = hm.L(16.0f);
                        } else {
                            L = hm.L(8.0f);
                        }
                        if (nd6.a0) {
                            L2 = hm.L(8.0f);
                        } else {
                            L2 = hm.L(16.0f);
                        }
                        ai2Var2.setPadding(L, 0, L2, 0);
                        linearLayout.addView(ai2VarArr[0], dve.o(-1, -2));
                        ai2VarArr[0].setOnClickListener(new kf(ai2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(nd6.M0(2131754479, null), new z44(this, ai2VarArr, (byte) 7));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    showDialog(ieVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.a0.m(); i4++) {
                    arrayList.add(getMessagesController().r1(getMessagesController().Y1(Long.valueOf(this.a0.j(i4)))));
                }
                ye7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                    tL_channels_inviteToChannel.channel = messagesController2.i1(j);
                    tL_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new ta7(messagesController2, tL_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(op7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new zv1(bundle), true);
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
                    presentFragment(new re5(bundle2));
                    return true;
                }
                ge5 ge5Var = this.x;
                if (ge5Var != null) {
                    if (this.Y != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.Z != null) {
                        z3 = true;
                    }
                    ge5Var.a(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    public final void t0(ArrayList arrayList, boolean z, boolean z2) {
        Object Y1;
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        ce5 ce5Var = this.h;
        if (ce5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        te5 te5Var = this.Y;
        if (z) {
            if (te5Var == null) {
                te5 te5Var2 = new te5(getParentActivity(), "premium");
                this.Y = te5Var2;
                this.h.a(te5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (te5Var != null) {
            ce5Var.c(te5Var);
            this.Y = null;
        }
        te5 te5Var3 = this.Z;
        if (z2) {
            if (te5Var3 == null) {
                te5 te5Var4 = new te5(getParentActivity(), "miniApps");
                this.Z = te5Var4;
                this.h.a(te5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (te5Var3 != null) {
            this.h.c(te5Var3);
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
                Y1 = getMessagesController().N0(Long.valueOf(-longValue));
            } else {
                Y1 = getMessagesController().Y1(l);
            }
            if (Y1 != null) {
                te5 te5Var5 = new te5(getParentActivity(), Y1);
                this.h.a(te5Var5);
                te5Var5.setOnClickListener(this);
            }
        }
        wr4 wr4Var = this.h.d;
        AnimatorSet animatorSet = wr4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            wr4Var.a.setupEndValues();
            wr4Var.a.cancel();
        }
        hm.V3(this.n);
    }

    public final void u0(int i) {
        if (this.isPaused) {
            return;
        }
        hm.K(this.n, new om3(this, i, (byte) 15));
    }

    public final void v0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void w0() {
        je5 je5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.N == 2) {
            l7Var.setHint(nd6.M0(2131754389, null));
        } else if (!this.S && ((je5Var = this.w) == null || je5Var.H != 0)) {
            if (!this.P && !this.Q) {
                if (this.R) {
                    l7Var.setHint(nd6.M0(2131748009, null));
                    return;
                } else {
                    l7Var.setHint(nd6.M0(2131745291, null));
                    return;
                }
            }
            l7Var.setHint(nd6.M0(2131745464, null));
        } else {
            l7Var.setHint(nd6.M0(2131745465, null));
        }
    }

    public final void x0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(nd6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(nd6.a0(null, null, 2131748341, nd6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(nd6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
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
            u99 u99Var = this.n;
            if (u99Var != null) {
                u99Var.z1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            ce5 ce5Var = this.h;
            if (ce5Var != null && ce5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof te5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void P() {
    }

    @Override
    public final void v() {
    }

    public void r0(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
