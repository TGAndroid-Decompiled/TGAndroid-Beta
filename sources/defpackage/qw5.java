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
public final class qw5 extends sy0 {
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
    public final lw5 M1;
    public final e N1;
    public final gw5 O1;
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
    public jt2 c2;
    public boolean d2;
    public boolean e2;
    public int f2;
    public final kxb k1;
    public final HashMap l1;
    public final lqb m1;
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

    public qw5(final Context context, final kxb kxbVar, final lqb lqbVar, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        boolean z3;
        float f;
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.d2 = true;
        this.e2 = false;
        this.k1 = kxbVar;
        this.l1 = hashMap;
        this.N1 = eVar;
        this.m1 = lqbVar;
        this.Z1 = j;
        this.U1 = z;
        this.a2 = z2;
        int i = ave.U6;
        o0(ave.u0(i, this.K0));
        F(i);
        this.f2 = this.I0;
        this.d0 = -1;
        if (hashMap == null) {
            this.l1 = new HashMap();
        }
        this.b2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        ya2 ya2Var = new ya2(this, context);
        this.b = ya2Var;
        ya2Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M(48.0f);
        View view = new View(context);
        this.R1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        gw5 gw5Var = new gw5((byte) 0, context, this);
        this.O1 = gw5Var;
        gw5Var.z1();
        gw5Var.setTag(14);
        getContext();
        l86 l86Var = new l86(1, false);
        gw5Var.setLayoutManager(l86Var);
        lw5 lw5Var = new lw5(this);
        this.M1 = lw5Var;
        gw5Var.setAdapter(lw5Var);
        gw5Var.setVerticalScrollBarEnabled(false);
        gw5Var.setClipToPadding(false);
        gw5Var.setNestedScrollingEnabled(true);
        gw5Var.setOnScrollListener(new ak1(this, l86Var, (byte) 4));
        gw5Var.setOnItemClickListener(new fb9() {
            @Override
            public final void f(int r25, android.view.View r26) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.cw5.f(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.P1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(pm.o());
        if (!z) {
            if (kxbVar.expired) {
                textView.setText(rf6.M0(2131750798, null));
            } else if (kxbVar.revoked) {
                textView.setText(rf6.M0(2131745542, null));
            } else {
                textView.setText(rf6.M0(2131748791, null));
            }
            this.V1 = true;
            z3 = true;
        } else {
            textView.setText(rf6.M0(2131748791, null));
            this.V1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(kxbVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kxbVar.title);
            wx3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(gw5Var, g2i.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, g2i.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        E0();
        z0();
        if (hashMap == null || hashMap.get(Long.valueOf(kxbVar.admin_id)) == null) {
            one oneVar = new one();
            oneVar.id.add(gg7.w1(zhf.w0).s1(kxbVar.admin_id));
            ConnectionsManager.getInstance(zhf.w0).sendRequest(oneVar, new zg5(this, (byte) 1));
        }
        updateColors();
    }

    public static void B0(Context context, int i, long j, gyc gycVar, csb csbVar, TLRPC.ChannelParticipant channelParticipant, wue wueVar) {
        ?? r16;
        int i2;
        String str;
        sy0 g = dd8.g(1, wueVar, context, false);
        sy0[] sy0VarArr = new sy0[1];
        ?? j2 = dd8.j(context, 1);
        j2.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, g2i.t(-1, -2, 7, 0, 0, 0, 10));
        ?? wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(50.0f));
        nd0 nd0Var = new nd0((wue) null);
        if (j >= 0) {
            r16 = 0;
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            nd0Var.p(b2);
            wf0Var.g(b2, nd0Var);
        } else {
            r16 = 0;
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            nd0Var.o(O0);
            wf0Var.g(O0, nd0Var);
        }
        frameLayout.addView(wf0Var, g2i.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232792);
        int i3 = ave.b5;
        int u0 = ave.u0(i3, wueVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232791);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        bwe.x(imageView, drawable, i3, wueVar, mode);
        frameLayout.addView(imageView, g2i.e(28, 28, 17));
        imageView.setTranslationX(pm.M(34.0f));
        imageView.setTranslationY(pm.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, g2i.e(28, 28, 17));
        imageView2.setTranslationX(pm.M(34.0f));
        imageView2.setTranslationY(pm.M(35.0f));
        TextView textView = new TextView(context);
        of4.x(textView, ave.d5, wueVar, 1, 20.0f);
        dd8.o(textView, 17, null, 2131744389);
        TextView l = dd8.l(j2, textView, g2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        int i4 = ave.v6;
        bwe.X(l, i4, wueVar);
        int i5 = gycVar.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(gycVar.amount);
            l.setText(n2b.j1(r16, rf6.a0(null, null, 2131744401, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z = r16;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z ? 1 : 0] = Long.valueOf(gycVar.amount);
            objArr2[1] = str2;
            l.setText(n2b.j1(z, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView l2 = dd8.l(j2, l, g2i.t(-1, -2, 17, 20, 0, 20, 4), context);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        bwe.X(l2, i2, wueVar);
        int i6 = gycVar.period;
        if (i6 == 2592000) {
            l2.setText(rf6.a0(null, null, 2131744476, wj0.h().e((int) ((gycVar.amount / 1000.0d) * gg7.w1(i).r4.K3.i), "USD")));
        } else {
            l2.setText(String.format(Locale.US, "appx. %1$s per %2$s", wj0.h().e((int) (gg7.w1(i).r4.K3.i * (gycVar.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(l2, g2i.t(-1, -2, 17, 20, 0, 20, 4));
        ?? mqeVar = new mqe(context, wueVar);
        ?? aa6Var = new aa6(context, wueVar);
        aa6Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        aa6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = ave.Rc;
        bwe.X(aa6Var, i7, wueVar);
        bwe.G(aa6Var, i7, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setSingleLine(true);
        aa6Var.setDisablePaddingsOffsetY(true);
        ae0 ae0Var = new ae0(24.0f, i, aa6Var);
        s8d b22 = gg7.w1(i).b2(Long.valueOf(csbVar.user_id));
        boolean z2 = b22 == null;
        String r = iif.r(b22);
        ae0Var.e(b22);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new hw5(sy0VarArr, csbVar), 3, spannableStringBuilder.length(), 33);
        aa6Var.setText(spannableStringBuilder);
        if (z2) {
            str = null;
        } else {
            str = null;
            mqeVar.m(aa6Var, rf6.M0(2131744477, null));
        }
        mqeVar.g(rf6.M0(2131744472, str), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(csbVar.date * 1000)), rf6.D0().o0().format(new Date(csbVar.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            mqeVar.g(rf6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744473 : 2131744475, null), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), rf6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(mqeVar, g2i.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        aa6 aa6Var2 = new aa6(context, wueVar);
        bwe.X(aa6Var2, ave.t6, wueVar);
        bwe.G(aa6Var2, i7, wueVar);
        aa6Var2.setTextSize(1, 14.0f);
        aa6Var2.setText(pm.S2(rf6.M0(2131744344, null), -1, 0, new ch1(context, (byte) 4), null));
        aa6Var2.setGravity(17);
        j2.addView(aa6Var2, g2i.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.i(rf6.M0(2131747363, null), false, true);
        j2.addView(k61Var, g2i.o(-1, 48));
        k61Var.setOnClickListener(new i5(sy0VarArr, (byte) 2));
        g.Q = j2;
        sy0VarArr[0] = g;
        g.U0 = false;
        g.D();
        sy0VarArr[0].show();
    }

    public static void C0(View view) {
        if (view instanceof xi5) {
            ((xi5) view).getTextView().setTextColor(ave.v0(null, ave.F6, false));
        } else if (view instanceof w86) {
            ((w86) view).h();
        } else if (view instanceof hse) {
            bwe.X(((hse) view).getTextView(), ave.v6, null);
        } else if (view instanceof whf) {
            ((whf) view).i(0);
        }
    }

    public final void A0(boolean z) {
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
        this.Q1.addListener(new ij4(this, z, (byte) 7));
        this.Q1.start();
    }

    public final void D0() {
        gw5 gw5Var = this.O1;
        int childCount = gw5Var.getChildCount();
        View view = this.R1;
        TextView textView = this.P1;
        if (childCount <= 0) {
            int paddingTop = gw5Var.getPaddingTop();
            this.S1 = paddingTop;
            gw5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.S1);
            view.setTranslationY(this.S1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = gw5Var.getChildAt(0);
        bb9 bb9Var = (bb9) gw5Var.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && bb9Var != null && bb9Var.b() == 0) {
            A0(false);
            i = top;
        } else {
            A0(true);
        }
        if (this.S1 != i) {
            this.S1 = i;
            gw5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.S1);
            }
            view.setTranslationY(this.S1);
            this.b.invalidate();
        }
    }

    public final void E0() {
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
        kxb kxbVar = this.k1;
        if (kxbVar.subscription_pricing != null) {
            int i2 = i + 1;
            this.n1 = i;
            i += 2;
            this.L1 = i;
            this.o1 = i2;
        }
        this.p1 = i;
        this.L1 = i + 2;
        this.q1 = i + 1;
        int i3 = kxbVar.usage;
        ArrayList arrayList = this.W1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y1;
        ArrayList arrayList3 = this.X1;
        if (i3 <= size && kxbVar.subscription_expired <= arrayList3.size() && (!kxbVar.request_needed || kxbVar.requested <= arrayList2.size())) {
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
    public final void l0() {
        int i;
        super.l0();
        try {
            int u0 = ave.u0(ave.U6, this.K0);
            if (this.t0 != null) {
                o0(u0);
            }
            if (this.H0 < 0 && (i = this.I0) == this.f2 && u0 != i) {
                this.I0 = u0;
                this.f2 = u0;
                t0(u0);
            }
            y0();
        } catch (Exception e) {
            qe4.g(e, true);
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
            textView.setTextColor(ave.v0(null, ave.d5, false));
            textView.setLinkTextColor(ave.v0(null, ave.e5, false));
            textView.setHighlightColor(ave.v0(null, ave.f5, false));
            if (!this.V1) {
                textView.setBackgroundColor(ave.v0(null, ave.X5, false));
            }
        }
        int v0 = ave.v0(null, ave.u5, false);
        gw5 gw5Var = this.O1;
        gw5Var.setGlowColor(v0);
        this.R1.setBackgroundColor(ave.v0(null, ave.P5, false));
        o0(ave.v0(null, ave.U6, false));
        int hiddenChildCount = gw5Var.getHiddenChildCount();
        for (int i = 0; i < gw5Var.getChildCount(); i++) {
            C0(gw5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            C0(gw5Var.Z(i2));
        }
        int cachedChildCount = gw5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            C0(gw5Var.S(i3));
        }
        int attachedScrapChildCount = gw5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            C0(gw5Var.R(i4));
        }
        this.b.invalidate();
    }

    public final void y0() {
        TextView textView = this.P1;
        if (textView != null) {
            try {
                textView.setTextColor(ave.v0(null, ave.d5, false));
                textView.setLinkTextColor(ave.v0(null, ave.e5, false));
                textView.setHighlightColor(ave.v0(null, ave.f5, false));
                if (!this.V1) {
                    textView.setBackgroundColor(ave.v0(null, ave.X5, false));
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        gw5 gw5Var = this.O1;
        if (gw5Var != null) {
            gw5Var.setGlowColor(ave.v0(null, ave.u5, false));
        }
        View view = this.R1;
        if (view != null) {
            view.setBackgroundColor(ave.v0(null, ave.P5, false));
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        final ArrayList arrayList;
        if (!this.J1) {
            kxb kxbVar = this.k1;
            int i = kxbVar.usage;
            ArrayList arrayList2 = this.W1;
            if (i > arrayList2.size()) {
                z = true;
            } else {
                z = false;
            }
            int i2 = kxbVar.subscription_expired;
            ArrayList arrayList3 = this.X1;
            if (i2 > arrayList3.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = kxbVar.request_needed;
            ArrayList arrayList4 = this.Y1;
            if (z6 && kxbVar.requested > arrayList4.size()) {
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
            tLMethod.link = kxbVar.link;
            tLMethod.peer = gg7.w1(zhf.w0).n1(-this.Z1);
            tLMethod.requested = z5;
            tLMethod.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tLMethod.offset_user = new TLObject();
            } else {
                csb csbVar = (csb) arrayList.get(arrayList.size() - 1);
                tLMethod.offset_user = gg7.w1(this.a).u1((s8d) this.l1.get(Long.valueOf(csbVar.user_id)));
                tLMethod.offset_date = csbVar.date;
            }
            this.J1 = true;
            ConnectionsManager.getInstance(zhf.w0).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    final qw5 qw5Var = qw5.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.fw5.run():void");
                        }
                    });
                }
            });
        }
    }
}
