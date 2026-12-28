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
public final class b06 extends dz0 {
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
    public final wz5 M1;
    public final e N1;
    public final qz5 O1;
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
    public i75 c2;
    public boolean d2;
    public boolean e2;
    public int f2;
    public final xzb k1;
    public final HashMap l1;
    public final vub m1;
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

    public b06(final Context context, final xzb xzbVar, final vub vubVar, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        boolean z3;
        float f;
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.d2 = true;
        this.e2 = false;
        this.k1 = xzbVar;
        this.l1 = hashMap;
        this.N1 = eVar;
        this.m1 = vubVar;
        this.Z1 = j;
        this.U1 = z;
        this.a2 = z2;
        int i = aje.U6;
        p0(aje.u0(i, this.K0));
        F(i);
        this.f2 = this.I0;
        this.d0 = -1;
        if (hashMap == null) {
            this.l1 = new HashMap();
        }
        this.b2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        fc2 fc2Var = new fc2(this, context);
        this.b = fc2Var;
        fc2Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M(48.0f);
        View view = new View(context);
        this.R1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        qz5 qz5Var = new qz5((byte) 0, context, this);
        this.O1 = qz5Var;
        qz5Var.z1();
        qz5Var.setTag(14);
        getContext();
        tb6 tb6Var = new tb6(1, false);
        qz5Var.setLayoutManager(tb6Var);
        wz5 wz5Var = new wz5(this);
        this.M1 = wz5Var;
        qz5Var.setAdapter(wz5Var);
        qz5Var.setVerticalScrollBarEnabled(false);
        qz5Var.setClipToPadding(false);
        qz5Var.setNestedScrollingEnabled(true);
        qz5Var.setOnScrollListener(new rk1(this, tb6Var, (byte) 4));
        qz5Var.setOnItemClickListener(new ye9() {
            @Override
            public final void f(int r24, android.view.View r25) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.lz5.f(int, android.view.View):void");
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
            if (xzbVar.expired) {
                textView.setText(ki6.M0(2131750798, null));
            } else if (xzbVar.revoked) {
                textView.setText(ki6.M0(2131745575, null));
            } else {
                textView.setText(ki6.M0(2131748791, null));
            }
            this.V1 = true;
            z3 = true;
        } else {
            textView.setText(ki6.M0(2131748791, null));
            this.V1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(xzbVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xzbVar.title);
            nz3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(qz5Var, nqh.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, nqh.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        F0();
        A0();
        if (hashMap == null || hashMap.get(Long.valueOf(xzbVar.admin_id)) == null) {
            qbe qbeVar = new qbe();
            qbeVar.id.add(gj7.w1(b6f.w0).s1(xzbVar.admin_id));
            ConnectionsManager.getInstance(b6f.w0).sendRequest(qbeVar, new wj5(this, (byte) 1));
        }
        updateColors();
    }

    public static void C0(Context context, int i, long j, rqc rqcVar, ewb ewbVar, TLRPC.ChannelParticipant channelParticipant, wie wieVar) {
        ?? r16;
        Object obj;
        int i2;
        Object obj2;
        boolean z;
        String str;
        int i3;
        dz0 h = g59.h(1, wieVar, context, false);
        dz0[] dz0VarArr = new dz0[1];
        ?? j2 = g59.j(context, 1);
        j2.setPadding(nm.M(16.0f), nm.M(20.0f), nm.M(16.0f), nm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, nqh.t(-1, -2, 7, 0, 0, 0, 10));
        ?? cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(50.0f));
        sd0 sd0Var = new sd0((wie) null);
        if (j >= 0) {
            r16 = 0;
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            r16 = 0;
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
        frameLayout.addView(cg0Var, nqh.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232792);
        int i4 = aje.b5;
        int u0 = aje.u0(i4, wieVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232791);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        cke.x(imageView, drawable, i4, wieVar, mode);
        frameLayout.addView(imageView, nqh.e(28, 28, 17));
        imageView.setTranslationX(nm.M(34.0f));
        imageView.setTranslationY(nm.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, nqh.e(28, 28, 17));
        imageView2.setTranslationX(nm.M(34.0f));
        imageView2.setTranslationY(nm.M(35.0f));
        TextView textView = new TextView(context);
        rh4.w(textView, aje.d5, wieVar, 1, 20.0f);
        g59.p(textView, 17, null, 2131744424);
        TextView l = g59.l(j2, textView, nqh.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        int i5 = aje.v6;
        cke.X(l, i5, wieVar);
        int i6 = rqcVar.period;
        if (i6 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(rqcVar.amount);
            l.setText(s7b.j1(r16, ki6.a0(null, null, 2131744436, objArr), 0.8f, null));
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
            objArr2[z2 ? 1 : 0] = Long.valueOf(rqcVar.amount);
            objArr2[1] = obj;
            l.setText(s7b.j1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView l2 = g59.l(j2, l, nqh.t(-1, -2, 17, 20, 0, 20, 4), context);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        cke.X(l2, i2, wieVar);
        int i7 = rqcVar.period;
        if (i7 == 2592000) {
            l2.setText(ki6.a0(null, null, 2131744511, ck0.h().e((int) ((rqcVar.amount / 1000.0d) * gj7.w1(i).r4.I3.i), "USD")));
        } else {
            if (i7 != 300) {
                obj2 = "min";
            } else {
                obj2 = "5min";
            }
            l2.setText(String.format(Locale.US, "appx. %1$s per %2$s", ck0.h().e((int) (gj7.w1(i).r4.I3.i * (rqcVar.amount / 1000.0d)), "USD"), obj2));
        }
        j2.addView(l2, nqh.t(-1, -2, 17, 20, 0, 20, 4));
        ?? neeVar = new nee(context, wieVar);
        ?? kd6Var = new kd6(context, wieVar);
        kd6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        kd6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i8 = aje.Rc;
        cke.X(kd6Var, i8, wieVar);
        cke.G(kd6Var, i8, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setSingleLine(true);
        kd6Var.setDisablePaddingsOffsetY(true);
        fe0 fe0Var = new fe0(24.0f, i, kd6Var);
        qzc b22 = gj7.w1(i).b2(Long.valueOf(ewbVar.user_id));
        if (b22 == null) {
            z = true;
        } else {
            z = false;
        }
        String r = n6f.r(b22);
        fe0Var.e(b22);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new rz5(dz0VarArr, ewbVar), 3, spannableStringBuilder.length(), 33);
        kd6Var.setText(spannableStringBuilder);
        if (!z) {
            str = null;
            neeVar.m(kd6Var, ki6.M0(2131744512, null));
        } else {
            str = null;
        }
        neeVar.g(ki6.M0(2131744507, str), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date(ewbVar.date * 1000)), ki6.D0().o0().format(new Date(ewbVar.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            if (channelParticipant.subscription_until_date > currentTime) {
                i3 = 2131744508;
            } else {
                i3 = 2131744510;
            }
            neeVar.g(ki6.M0(i3, null), ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), ki6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(neeVar, nqh.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        kd6 kd6Var2 = new kd6(context, wieVar);
        cke.X(kd6Var2, aje.t6, wieVar);
        cke.G(kd6Var2, i8, wieVar);
        kd6Var2.setTextSize(1, 14.0f);
        kd6Var2.setText(nm.S2(ki6.M0(2131744379, null), -1, 0, new qh1(context, (byte) 4), null));
        kd6Var2.setGravity(17);
        j2.addView(kd6Var2, nqh.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.i(ki6.M0(2131747396, null), false, true);
        j2.addView(v61Var, nqh.o(-1, 48));
        v61Var.setOnClickListener(new g5(dz0VarArr, (byte) 2));
        h.Q = j2;
        dz0VarArr[0] = h;
        h.U0 = false;
        h.D();
        dz0VarArr[0].show();
    }

    public static void D0(View view) {
        if (view instanceof zl5) {
            ((zl5) view).getTextView().setTextColor(aje.v0(null, aje.F6, false));
        } else if (view instanceof fc6) {
            ((fc6) view).h();
        } else if (view instanceof jge) {
            cke.X(((jge) view).getTextView(), aje.v6, null);
        } else if (view instanceof y5f) {
            ((y5f) view).i(0);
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
            xzb xzbVar = this.k1;
            int i = xzbVar.usage;
            ArrayList arrayList2 = this.W1;
            if (i > arrayList2.size()) {
                z = true;
            } else {
                z = false;
            }
            int i2 = xzbVar.subscription_expired;
            ArrayList arrayList3 = this.X1;
            if (i2 > arrayList3.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = xzbVar.request_needed;
            ArrayList arrayList4 = this.Y1;
            if (z6 && xzbVar.requested > arrayList4.size()) {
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
            tLMethod.link = xzbVar.link;
            tLMethod.peer = gj7.w1(b6f.w0).n1(-this.Z1);
            tLMethod.requested = z5;
            tLMethod.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tLMethod.offset_user = new TLObject();
            } else {
                ewb ewbVar = (ewb) arrayList.get(arrayList.size() - 1);
                tLMethod.offset_user = gj7.w1(this.a).u1((qzc) this.l1.get(Long.valueOf(ewbVar.user_id)));
                tLMethod.offset_date = ewbVar.date;
            }
            this.J1 = true;
            ConnectionsManager.getInstance(b6f.w0).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final b06 b06Var = b06.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.pz5.run():void");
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
        this.Q1.addListener(new vl4(this, z, (byte) 7));
        this.Q1.start();
    }

    public final void E0() {
        qz5 qz5Var = this.O1;
        int childCount = qz5Var.getChildCount();
        View view = this.R1;
        TextView textView = this.P1;
        if (childCount <= 0) {
            int paddingTop = qz5Var.getPaddingTop();
            this.S1 = paddingTop;
            qz5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.S1);
            view.setTranslationY(this.S1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = qz5Var.getChildAt(0);
        ue9 ue9Var = (ue9) qz5Var.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && ue9Var != null && ue9Var.b() == 0) {
            B0(false);
            i = top;
        } else {
            B0(true);
        }
        if (this.S1 != i) {
            this.S1 = i;
            qz5Var.setTopGlowOffset(i);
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
        boolean z2;
        boolean z3 = false;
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
        boolean z4 = true;
        if (!this.U1) {
            this.A1 = 0;
            this.L1 = 2;
            this.B1 = 1;
            i = 2;
        } else {
            i = 0;
        }
        xzb xzbVar = this.k1;
        if (xzbVar.subscription_pricing != null) {
            int i2 = i + 1;
            this.n1 = i;
            i += 2;
            this.L1 = i;
            this.o1 = i2;
        }
        this.p1 = i;
        this.L1 = i + 2;
        this.q1 = i + 1;
        int i3 = xzbVar.usage;
        if (i3 <= 0 && xzbVar.usage_limit <= 0 && xzbVar.requested <= 0 && xzbVar.subscription_expired <= 0) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = this.W1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y1;
        ArrayList arrayList3 = this.X1;
        if (i3 <= size && xzbVar.subscription_expired <= arrayList3.size() && (!xzbVar.request_needed || xzbVar.requested <= arrayList2.size())) {
            z2 = false;
        } else {
            z2 = true;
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
            z3 = true;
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
            z3 = true;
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
            z4 = z3;
        }
        if ((z || z2) && !z4) {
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
            int u0 = aje.u0(aje.U6, this.K0);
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
            tg4.g(e, true);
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
            textView.setTextColor(aje.v0(null, aje.d5, false));
            textView.setLinkTextColor(aje.v0(null, aje.e5, false));
            textView.setHighlightColor(aje.v0(null, aje.f5, false));
            if (!this.V1) {
                textView.setBackgroundColor(aje.v0(null, aje.X5, false));
            }
        }
        int v0 = aje.v0(null, aje.u5, false);
        qz5 qz5Var = this.O1;
        qz5Var.setGlowColor(v0);
        this.R1.setBackgroundColor(aje.v0(null, aje.P5, false));
        p0(aje.v0(null, aje.U6, false));
        int hiddenChildCount = qz5Var.getHiddenChildCount();
        for (int i = 0; i < qz5Var.getChildCount(); i++) {
            D0(qz5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            D0(qz5Var.Z(i2));
        }
        int cachedChildCount = qz5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            D0(qz5Var.S(i3));
        }
        int attachedScrapChildCount = qz5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            D0(qz5Var.R(i4));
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
                textView.setTextColor(aje.v0(null, aje.d5, false));
                textView.setLinkTextColor(aje.v0(null, aje.e5, false));
                textView.setHighlightColor(aje.v0(null, aje.f5, false));
                if (!this.V1) {
                    textView.setBackgroundColor(aje.v0(null, aje.X5, false));
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        qz5 qz5Var = this.O1;
        if (qz5Var != null) {
            qz5Var.setGlowColor(aje.v0(null, aje.u5, false));
        }
        View view = this.R1;
        if (view != null) {
            view.setBackgroundColor(aje.v0(null, aje.P5, false));
        }
    }
}
