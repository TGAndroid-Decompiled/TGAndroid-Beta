package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c06 extends dz0 {
    public static final int g2 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public boolean J1;
    public boolean K1;
    public int L1;
    public final xz5 M1;
    public final e N1;
    public final rz5 O1;
    public final TextView P1;
    public AnimatorSet Q1;
    public final View R1;
    public int S1;
    public boolean T1;
    public final boolean U1;
    public final boolean V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final long Z1;
    public final boolean a2;
    public final long b2;
    public j75 c2;
    public boolean d2;
    public boolean e2;
    public int f2;
    public final o2c k1;
    public final HashMap l1;
    public final dxb m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public int t1;
    public int u1;
    public int v1;
    public int w1;
    public int x1;
    public int y1;
    public int z1;

    public c06(final Context context, final o2c o2cVar, final dxb dxbVar, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        boolean z3;
        float f;
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.d2 = true;
        this.e2 = false;
        this.k1 = o2cVar;
        this.l1 = hashMap;
        this.N1 = eVar;
        this.m1 = dxbVar;
        this.Z1 = j;
        this.U1 = z;
        this.a2 = z2;
        int i = yle.U6;
        p0(yle.u0(i, this.K0));
        F(i);
        this.f2 = this.I0;
        this.d0 = -1;
        if (hashMap == null) {
            this.l1 = new HashMap();
        }
        this.b2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        gc2 gc2Var = new gc2(this, context);
        this.b = gc2Var;
        gc2Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M(48.0f);
        View view = new View(context);
        this.R1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        rz5 rz5Var = new rz5((byte) 0, context, this);
        this.O1 = rz5Var;
        rz5Var.z1();
        rz5Var.setTag(14);
        getContext();
        xb6 xb6Var = new xb6(1, false);
        rz5Var.setLayoutManager(xb6Var);
        xz5 xz5Var = new xz5(this);
        this.M1 = xz5Var;
        rz5Var.setAdapter(xz5Var);
        rz5Var.setVerticalScrollBarEnabled(false);
        rz5Var.setClipToPadding(false);
        rz5Var.setNestedScrollingEnabled(true);
        rz5Var.setOnScrollListener(new sk1(this, xb6Var, (byte) 4));
        rz5Var.setOnItemClickListener(new qg9() {
            @Override
            public final void f(int r25, android.view.View r26) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.f(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.P1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(nm.o());
        if (!z) {
            if (o2cVar.expired) {
                textView.setText(fj6.M0(2131750798, null));
            } else if (o2cVar.revoked) {
                textView.setText(fj6.M0(2131745542, null));
            } else {
                textView.setText(fj6.M0(2131748791, null));
            }
            this.V1 = true;
            z3 = true;
        } else {
            textView.setText(fj6.M0(2131748791, null));
            this.V1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(o2cVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o2cVar.title);
            oz3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(rz5Var, euh.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, euh.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        F0();
        A0();
        if (hashMap == null || hashMap.get(Long.valueOf(o2cVar.admin_id)) == null) {
            nee neeVar = new nee();
            neeVar.id.add(mk7.w1(t9f.w0).s1(o2cVar.admin_id));
            ConnectionsManager.getInstance(t9f.w0).sendRequest(neeVar, new yj5(this, (byte) 1));
        }
        updateColors();
    }

    public static void C0(Context context, int i, long j, jtc jtcVar, myb mybVar, TLRPC.ChannelParticipant channelParticipant, ule uleVar) {
        ?? r16;
        Object obj;
        int i2;
        Object obj2;
        boolean z;
        String str;
        int i3;
        dz0 h = y69.h(1, uleVar, context, false);
        dz0[] dz0VarArr = new dz0[1];
        ?? j2 = y69.j(context, 1);
        j2.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, euh.t(-1, -2, 7, 0, 0, 0, 10));
        ?? cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(50.0f));
        sd0 sd0Var = new sd0((ule) null);
        if (j >= 0) {
            r16 = 0;
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            r16 = 0;
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
        frameLayout.addView(cg0Var, euh.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232792);
        int i4 = yle.b5;
        int u0 = yle.u0(i4, uleVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232791);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        ane.x(imageView, drawable, i4, uleVar, mode);
        frameLayout.addView(imageView, euh.e(28, 28, 17));
        imageView.setTranslationX(nm.M(34.0f));
        imageView.setTranslationY(nm.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, euh.e(28, 28, 17));
        imageView2.setTranslationX(nm.M(34.0f));
        imageView2.setTranslationY(nm.M(35.0f));
        TextView textView = new TextView(context);
        sh4.w(textView, yle.d5, uleVar, 1, 20.0f);
        y69.p(textView, 17, null, 2131744391);
        TextView l = y69.l(j2, textView, euh.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        int i5 = yle.v6;
        ane.X(l, i5, uleVar);
        int i6 = jtcVar.period;
        if (i6 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(jtcVar.amount);
            l.setText(l9b.j1(r16, fj6.a0(null, null, 2131744403, objArr), 0.8f, null));
            i2 = i5;
        } else {
            boolean z2 = r16;
            if (i6 != 300) {
                obj = "min";
            } else {
                obj = "5min";
            }
            Locale locale = Locale.US;
            i2 = i5;
            Object[] objArr2 = new Object[2];
            objArr2[z2 ? 1 : 0] = Long.valueOf(jtcVar.amount);
            objArr2[1] = obj;
            l.setText(l9b.j1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView l2 = y69.l(j2, l, euh.t(-1, -2, 17, 20, 0, 20, 4), context);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        ane.X(l2, i2, uleVar);
        int i7 = jtcVar.period;
        if (i7 == 2592000) {
            l2.setText(fj6.a0(null, null, 2131744478, ck0.h().e((int) ((jtcVar.amount / 1000.0d) * mk7.w1(i).r4.K3.i), "USD")));
        } else {
            if (i7 != 300) {
                obj2 = "min";
            } else {
                obj2 = "5min";
            }
            l2.setText(String.format(Locale.US, "appx. %1$s per %2$s", ck0.h().e((int) (mk7.w1(i).r4.K3.i * (jtcVar.amount / 1000.0d)), "USD"), obj2));
        }
        j2.addView(l2, euh.t(-1, -2, 17, 20, 0, 20, 4));
        ?? jheVar = new jhe(context, uleVar);
        ?? od6Var = new od6(context, uleVar);
        od6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        od6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i8 = yle.Rc;
        ane.X(od6Var, i8, uleVar);
        ane.G(od6Var, i8, uleVar);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setSingleLine(true);
        od6Var.setDisablePaddingsOffsetY(true);
        fe0 fe0Var = new fe0(24.0f, i, od6Var);
        k2d b22 = mk7.w1(i).b2(Long.valueOf(mybVar.user_id));
        if (b22 == null) {
            z = true;
        } else {
            z = false;
        }
        String r = faf.r(b22);
        fe0Var.e(b22);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new sz5(dz0VarArr, mybVar), 3, spannableStringBuilder.length(), 33);
        od6Var.setText(spannableStringBuilder);
        if (!z) {
            str = null;
            jheVar.m(od6Var, fj6.M0(2131744479, null));
        } else {
            str = null;
        }
        jheVar.g(fj6.M0(2131744474, str), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date(mybVar.date * 1000)), fj6.D0().o0().format(new Date(mybVar.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            if (channelParticipant.subscription_until_date > currentTime) {
                i3 = 2131744475;
            } else {
                i3 = 2131744477;
            }
            jheVar.g(fj6.M0(i3, null), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), fj6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(jheVar, euh.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        od6 od6Var2 = new od6(context, uleVar);
        ane.X(od6Var2, yle.t6, uleVar);
        ane.G(od6Var2, i8, uleVar);
        od6Var2.setTextSize(1, 14.0f);
        od6Var2.setText(nm.S2(fj6.M0(2131744346, null), -1, 0, new rh1(context, (byte) 4), null));
        od6Var2.setGravity(17);
        j2.addView(od6Var2, euh.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.i(fj6.M0(2131747363, null), false, true);
        j2.addView(w61Var, euh.o(-1, 48));
        w61Var.setOnClickListener(new g5(dz0VarArr, (byte) 2));
        h.Q = j2;
        dz0VarArr[0] = h;
        h.U0 = false;
        h.D();
        dz0VarArr[0].show();
    }

    public static void D0(View view) {
        if (view instanceof bm5) {
            ((bm5) view).getTextView().setTextColor(yle.v0(null, yle.F6, false));
        } else if (view instanceof jc6) {
            ((jc6) view).h();
        } else if (view instanceof fje) {
            ane.X(((fje) view).getTextView(), yle.v6, null);
        } else if (view instanceof q9f) {
            ((q9f) view).i(0);
        }
    }

    public final void A0() {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        final ArrayList arrayList;
        if (!this.J1) {
            o2c o2cVar = this.k1;
            int i = o2cVar.usage;
            ArrayList arrayList2 = this.W1;
            if (i > arrayList2.size()) {
                z = true;
            } else {
                z = false;
            }
            int i2 = o2cVar.subscription_expired;
            ArrayList arrayList3 = this.X1;
            if (i2 > arrayList3.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = o2cVar.request_needed;
            ArrayList arrayList4 = this.Y1;
            if (z6 && o2cVar.requested > arrayList4.size()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                z5 = false;
                z4 = false;
            } else if (z2) {
                z5 = false;
                z4 = true;
            } else if (z3) {
                z4 = false;
                z5 = true;
            } else {
                return;
            }
            if (z5) {
                arrayList = arrayList4;
            } else if (z4) {
                arrayList = arrayList3;
            } else {
                arrayList = arrayList2;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.link = o2cVar.link;
            tLMethod.peer = mk7.w1(t9f.w0).n1(-this.Z1);
            tLMethod.requested = z5;
            tLMethod.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tLMethod.offset_user = new TLObject();
            } else {
                myb mybVar = (myb) arrayList.get(arrayList.size() - 1);
                tLMethod.offset_user = mk7.w1(this.a).u1((k2d) this.l1.get(Long.valueOf(mybVar.user_id)));
                tLMethod.offset_date = mybVar.date;
            }
            this.J1 = true;
            ConnectionsManager.getInstance(t9f.w0).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final c06 c06Var = c06.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.qz5.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void B0(boolean z) {
        Integer num;
        float f;
        View view = this.R1;
        Object tag = view.getTag();
        if (z) {
            if (tag != null) {
                num = null;
            } else {
                return;
            }
        } else if (tag == null) {
            num = 1;
        } else {
            return;
        }
        view.setTag(num);
        TextView textView = this.P1;
        if (z) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
        AnimatorSet animatorSet = this.Q1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Q1 = animatorSet2;
        Property property = View.ALPHA;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        if (!this.V1) {
            AnimatorSet animatorSet3 = this.Q1;
            if (z) {
                f2 = 1.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(textView, property, f2));
        }
        this.Q1.setDuration(150L);
        this.Q1.addListener(new wl4(this, z, (byte) 7));
        this.Q1.start();
    }

    public final void E0() {
        rz5 rz5Var = this.O1;
        int childCount = rz5Var.getChildCount();
        View view = this.R1;
        TextView textView = this.P1;
        if (childCount <= 0) {
            int paddingTop = rz5Var.getPaddingTop();
            this.S1 = paddingTop;
            rz5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.S1);
            view.setTranslationY(this.S1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = rz5Var.getChildAt(0);
        mg9 mg9Var = (mg9) rz5Var.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && mg9Var != null && mg9Var.b() == 0) {
            B0(false);
            i = top;
        } else {
            B0(true);
        }
        if (this.S1 != i) {
            this.S1 = i;
            rz5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.S1);
            }
            view.setTranslationY(this.S1);
            this.b.invalidate();
        }
    }

    public final void F0() {
        int i;
        boolean z;
        boolean z2 = false;
        this.L1 = 0;
        this.r1 = -1;
        this.s1 = -1;
        this.t1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        this.D1 = -1;
        this.E1 = -1;
        this.A1 = -1;
        this.B1 = -1;
        this.F1 = -1;
        this.G1 = -1;
        this.H1 = -1;
        this.I1 = -1;
        this.C1 = -1;
        this.n1 = -1;
        this.o1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.z1 = -1;
        boolean z3 = true;
        if (!this.U1) {
            this.A1 = 0;
            this.L1 = 2;
            this.B1 = 1;
            i = 2;
        } else {
            i = 0;
        }
        o2c o2cVar = this.k1;
        if (o2cVar.subscription_pricing != null) {
            int i2 = i + 1;
            this.n1 = i;
            i += 2;
            this.L1 = i;
            this.o1 = i2;
        }
        this.p1 = i;
        this.L1 = i + 2;
        this.q1 = i + 1;
        int i3 = o2cVar.usage;
        ArrayList arrayList = this.W1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y1;
        ArrayList arrayList3 = this.X1;
        if (i3 <= size && o2cVar.subscription_expired <= arrayList3.size() && (!o2cVar.request_needed || o2cVar.requested <= arrayList2.size())) {
            z = false;
        } else {
            z = true;
        }
        if (!arrayList.isEmpty()) {
            int i4 = this.L1;
            int i5 = i4 + 1;
            this.L1 = i5;
            this.u1 = i4;
            this.v1 = i5;
            int size2 = arrayList.size() + i5;
            this.L1 = size2;
            this.w1 = size2;
            z2 = true;
        }
        if (!arrayList3.isEmpty()) {
            int i6 = this.L1;
            int i7 = i6 + 1;
            this.L1 = i7;
            this.x1 = i6;
            this.y1 = i7;
            int size3 = arrayList3.size() + i7;
            this.L1 = size3;
            this.z1 = size3;
            z2 = true;
        }
        if (!arrayList2.isEmpty()) {
            int i8 = this.L1;
            int i9 = i8 + 1;
            this.L1 = i9;
            this.G1 = i8;
            this.H1 = i9;
            int size4 = arrayList2.size() + i9;
            this.L1 = size4;
            this.I1 = size4;
        } else {
            z3 = z2;
        }
        if (z && !z3) {
            int i10 = this.L1;
            this.r1 = i10;
            this.C1 = i10 + 1;
            this.L1 = i10 + 3;
            this.D1 = i10 + 2;
        }
        this.M1.f();
    }

    @Override
    public final void m0() {
        int i;
        super.m0();
        try {
            int u0 = yle.u0(yle.U6, this.K0);
            if (this.t0 != null) {
                p0(u0);
            }
            if (this.H0 < 0 && (i = this.I0) == this.f2 && u0 != i) {
                this.I0 = u0;
                this.f2 = u0;
                u0(u0);
            }
            z0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        this.e2 = false;
    }

    public final void updateColors() {
        TextView textView = this.P1;
        if (textView != null) {
            textView.setTextColor(yle.v0(null, yle.d5, false));
            textView.setLinkTextColor(yle.v0(null, yle.e5, false));
            textView.setHighlightColor(yle.v0(null, yle.f5, false));
            if (!this.V1) {
                textView.setBackgroundColor(yle.v0(null, yle.X5, false));
            }
        }
        int v0 = yle.v0(null, yle.u5, false);
        rz5 rz5Var = this.O1;
        rz5Var.setGlowColor(v0);
        this.R1.setBackgroundColor(yle.v0(null, yle.P5, false));
        p0(yle.v0(null, yle.U6, false));
        int hiddenChildCount = rz5Var.getHiddenChildCount();
        for (int i = 0; i < rz5Var.getChildCount(); i++) {
            D0(rz5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            D0(rz5Var.Z(i2));
        }
        int cachedChildCount = rz5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            D0(rz5Var.S(i3));
        }
        int attachedScrapChildCount = rz5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            D0(rz5Var.R(i4));
        }
        this.b.invalidate();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TextView textView = this.P1;
        if (textView != null) {
            try {
                textView.setTextColor(yle.v0(null, yle.d5, false));
                textView.setLinkTextColor(yle.v0(null, yle.e5, false));
                textView.setHighlightColor(yle.v0(null, yle.f5, false));
                if (!this.V1) {
                    textView.setBackgroundColor(yle.v0(null, yle.X5, false));
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        rz5 rz5Var = this.O1;
        if (rz5Var != null) {
            rz5Var.setGlowColor(yle.v0(null, yle.u5, false));
        }
        View view = this.R1;
        if (view != null) {
            view.setBackgroundColor(yle.v0(null, yle.P5, false));
        }
    }
}
