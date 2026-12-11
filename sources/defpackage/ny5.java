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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class ny5 extends vy0 {
    public static final int d2 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public final iy5 J1;
    public final e K1;
    public final ay5 L1;
    public final TextView M1;
    public AnimatorSet N1;
    public final View O1;
    public int P1;
    public boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final long W1;
    public final boolean X1;
    public final long Y1;
    public ug1 Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public final TLRPC.TL_chatInviteExported h1;
    public final HashMap i1;
    public final TLRPC.ChatFull j1;
    public int k1;
    public int l1;
    public int m1;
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

    public ny5(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        float f;
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        boolean z3 = true;
        this.a2 = true;
        this.b2 = false;
        this.h1 = tL_chatInviteExported;
        this.i1 = hashMap;
        this.K1 = eVar;
        this.j1 = chatFull;
        this.W1 = j;
        this.R1 = z;
        this.X1 = z2;
        int i = jwb.a7;
        o0(jwb.w0(i, this.H0));
        H(i);
        this.c2 = this.F0;
        this.a0 = -1;
        if (hashMap == null) {
            this.i1 = new HashMap();
        }
        this.Y1 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        zx5 zx5Var = new zx5(this, context);
        this.b = zx5Var;
        zx5Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, am.h1(), 51);
        layoutParams.topMargin = am.M(48.0f);
        View view = new View(context);
        this.O1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        ay5 ay5Var = new ay5(this, context);
        this.L1 = ay5Var;
        ay5Var.y1();
        ay5Var.setTag(14);
        getContext();
        pa6 pa6Var = new pa6(1, false);
        ay5Var.setLayoutManager(pa6Var);
        iy5 iy5Var = new iy5(this);
        this.J1 = iy5Var;
        ay5Var.setAdapter(iy5Var);
        ay5Var.setVerticalScrollBarEnabled(false);
        ay5Var.setClipToPadding(false);
        ay5Var.setNestedScrollingEnabled(true);
        ay5Var.setOnScrollListener(new by5(this, pa6Var));
        ay5Var.setOnItemClickListener(new me9() {
            @Override
            public final void d(int r24, android.view.View r25) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vx5.d(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.M1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(am.M(23.0f), 0, am.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(am.o());
        if (!z) {
            if (tL_chatInviteExported.expired) {
                textView.setText(jh6.M0(2131750834, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(jh6.M0(2131745669, null));
            } else {
                textView.setText(jh6.M0(2131748879, null));
            }
            this.S1 = true;
        } else {
            textView.setText(jh6.M0(2131748879, null));
            this.S1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            ay3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(ay5Var, b1f.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, b1f.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        E0();
        z0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
            tL_users_getUsers.id.add(li7.s1(djc.t0).o1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(djc.t0).sendRequest(tL_users_getUsers, new z65(this, (byte) 4));
        }
        updateColors();
    }

    public static void B0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, ewb ewbVar) {
        ?? r16;
        int i2;
        String str;
        vy0 h = gp9.h(1, ewbVar, context, false);
        vy0[] vy0VarArr = new vy0[1];
        ?? j2 = gp9.j(context, 1);
        j2.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, b1f.t(-1, -2, 7, 0, 0, 0, 10));
        ?? lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(50.0f));
        zc0 zc0Var = new zc0((ewb) null);
        if (j >= 0) {
            r16 = 0;
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
        } else {
            r16 = 0;
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
        }
        frameLayout.addView(lf0Var, b1f.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232787);
        int i3 = jwb.h5;
        int w0 = jwb.w0(i3, ewbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232786);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        hxb.x(imageView, drawable, i3, ewbVar, mode);
        frameLayout.addView(imageView, b1f.e(28, 28, 17));
        imageView.setTranslationX(am.M(34.0f));
        imageView.setTranslationY(am.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, b1f.e(28, 28, 17));
        imageView2.setTranslationX(am.M(34.0f));
        imageView2.setTranslationY(am.M(35.0f));
        TextView textView = new TextView(context);
        ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
        gp9.q(textView, 17, null, 2131744547);
        TextView m = zr8.m(j2, textView, b1f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        int i4 = jwb.B6;
        hxb.X(m, i4, ewbVar);
        int i5 = tL_starsSubscriptionPricing.period;
        if (i5 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            m.setText(t7b.c1(r16, jh6.a0(null, null, 2131744559, objArr), 0.8f, null));
            i2 = i4;
        } else {
            boolean z = r16;
            String str2 = i5 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i4;
            Object[] objArr2 = new Object[2];
            objArr2[z ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = str2;
            m.setText(t7b.c1(z, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView m2 = zr8.m(j2, m, b1f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m2.setTextSize(1, 14.0f);
        m2.setGravity(17);
        hxb.X(m2, i2, ewbVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            m2.setText(jh6.a0(null, null, 2131744634, mj0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * li7.s1(i).n4.C3.i), "USD")));
        } else {
            m2.setText(String.format(Locale.US, "appx. %1$s per %2$s", mj0.h().e((int) (li7.s1(i).n4.C3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), i6 == 300 ? "5min" : "min"));
        }
        j2.addView(m2, b1f.t(-1, -2, 17, 20, 0, 20, 4));
        ?? qrbVar = new qrb(context, ewbVar);
        ?? hc6Var = new hc6(context, ewbVar);
        hc6Var.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        hc6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i7 = jwb.Xc;
        hxb.X(hc6Var, i7, ewbVar);
        hxb.G(hc6Var, i7, ewbVar);
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setSingleLine(true);
        hc6Var.setDisablePaddingsOffsetY(true);
        od0 od0Var = new od0(24.0f, i, hc6Var);
        TLRPC.User X12 = li7.s1(i).X1(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z2 = X12 == null;
        String r = rjc.r(X12);
        od0Var.e(X12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new cy5(vy0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        hc6Var.setText(spannableStringBuilder);
        if (z2) {
            str = null;
        } else {
            str = null;
            qrbVar.m(hc6Var, jh6.M0(2131744635, null));
        }
        qrbVar.g(jh6.M0(2131744630, str), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), jh6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            qrbVar.g(jh6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744631 : 2131744633, null), jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), jh6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(qrbVar, b1f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        hc6 hc6Var2 = new hc6(context, ewbVar);
        hxb.X(hc6Var2, jwb.z6, ewbVar);
        hxb.G(hc6Var2, i7, ewbVar);
        hc6Var2.setTextSize(1, 14.0f);
        hc6Var2.setText(am.Q2(jh6.M0(2131744502, null), -1, 0, new gh1(context, (byte) 4), null));
        hc6Var2.setGravity(17);
        j2.addView(hc6Var2, b1f.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.i(jh6.M0(2131747489, null), false, true);
        j2.addView(l61Var, b1f.o(-1, 48));
        l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 2));
        h.N = j2;
        vy0VarArr[0] = h;
        h.R0 = false;
        h.F();
        vy0VarArr[0].show();
    }

    public static void C0(View view) {
        if (view instanceof yk5) {
            ((yk5) view).getTextView().setTextColor(jwb.x0(null, jwb.L6, false));
        } else if (view instanceof bb6) {
            ((bb6) view).h();
        } else if (view instanceof rtb) {
            hxb.X(((rtb) view).getTextView(), jwb.B6, null);
        } else if (view instanceof ajc) {
            ((ajc) view).i(0);
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        Integer num;
        float f;
        View view = this.O1;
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
        TextView textView = this.M1;
        if (z) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
        AnimatorSet animatorSet = this.N1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.N1 = animatorSet2;
        Property property = View.ALPHA;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        if (!this.S1) {
            AnimatorSet animatorSet3 = this.N1;
            if (z) {
                f2 = 1.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(textView, property, f2));
        }
        this.N1.setDuration(150L);
        this.N1.addListener(new ri4((byte) 8, this, z));
        this.N1.start();
    }

    public final void D0() {
        ay5 ay5Var = this.L1;
        int childCount = ay5Var.getChildCount();
        View view = this.O1;
        TextView textView = this.M1;
        if (childCount <= 0) {
            int paddingTop = ay5Var.getPaddingTop();
            this.P1 = paddingTop;
            ay5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.P1);
            view.setTranslationY(this.P1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ay5Var.getChildAt(0);
        ie9 ie9Var = (ie9) ay5Var.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && ie9Var != null && ie9Var.b() == 0) {
            A0(false);
            i = top;
        } else {
            A0(true);
        }
        if (this.P1 != i) {
            this.P1 = i;
            ay5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.P1);
            }
            view.setTranslationY(this.P1);
            this.b.invalidate();
        }
    }

    public final void E0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3 = false;
        this.I1 = 0;
        this.o1 = -1;
        this.p1 = -1;
        this.q1 = -1;
        this.r1 = -1;
        this.s1 = -1;
        this.t1 = -1;
        this.A1 = -1;
        this.B1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.C1 = -1;
        this.D1 = -1;
        this.E1 = -1;
        this.F1 = -1;
        this.z1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        boolean z4 = true;
        if (!this.R1) {
            this.x1 = 0;
            this.I1 = 2;
            this.y1 = 1;
            i = 2;
        } else {
            i = 0;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.h1;
        if (tL_chatInviteExported.subscription_pricing != null) {
            int i2 = i + 1;
            this.k1 = i;
            i += 2;
            this.I1 = i;
            this.l1 = i2;
        }
        this.m1 = i;
        this.I1 = i + 2;
        this.n1 = i + 1;
        int i3 = tL_chatInviteExported.usage;
        if (i3 <= 0 && tL_chatInviteExported.usage_limit <= 0 && tL_chatInviteExported.requested <= 0 && tL_chatInviteExported.subscription_expired <= 0) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = this.T1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = this.U1;
        if (i3 <= size && tL_chatInviteExported.subscription_expired <= arrayList3.size() && (!tL_chatInviteExported.request_needed || tL_chatInviteExported.requested <= arrayList2.size())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!arrayList.isEmpty()) {
            int i4 = this.I1;
            int i5 = i4 + 1;
            this.I1 = i5;
            this.r1 = i4;
            this.s1 = i5;
            int size2 = arrayList.size() + i5;
            this.I1 = size2;
            this.t1 = size2;
            z3 = true;
        }
        if (!arrayList3.isEmpty()) {
            int i6 = this.I1;
            int i7 = i6 + 1;
            this.I1 = i7;
            this.u1 = i6;
            this.v1 = i7;
            int size3 = arrayList3.size() + i7;
            this.I1 = size3;
            this.w1 = size3;
            z3 = true;
        }
        if (!arrayList2.isEmpty()) {
            int i8 = this.I1;
            int i9 = i8 + 1;
            this.I1 = i9;
            this.D1 = i8;
            this.E1 = i9;
            int size4 = arrayList2.size() + i9;
            this.I1 = size4;
            this.F1 = size4;
        } else {
            z4 = z3;
        }
        if ((z || z2) && !z4) {
            int i10 = this.I1;
            this.o1 = i10;
            this.z1 = i10 + 1;
            this.I1 = i10 + 3;
            this.A1 = i10 + 2;
        }
        this.J1.f();
    }

    @Override
    public final void l0() {
        int i;
        super.l0();
        try {
            int w0 = jwb.w0(jwb.a7, this.H0);
            if (this.q0 != null) {
                o0(w0);
            }
            if (this.E0 < 0 && (i = this.F0) == this.c2 && w0 != i) {
                this.F0 = w0;
                this.c2 = w0;
                t0(w0);
            }
            y0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        this.b2 = false;
    }

    public final void updateColors() {
        TextView textView = this.M1;
        if (textView != null) {
            textView.setTextColor(jwb.x0(null, jwb.j5, false));
            textView.setLinkTextColor(jwb.x0(null, jwb.k5, false));
            textView.setHighlightColor(jwb.x0(null, jwb.l5, false));
            if (!this.S1) {
                textView.setBackgroundColor(jwb.x0(null, jwb.d6, false));
            }
        }
        int x0 = jwb.x0(null, jwb.A5, false);
        ay5 ay5Var = this.L1;
        ay5Var.setGlowColor(x0);
        this.O1.setBackgroundColor(jwb.x0(null, jwb.V5, false));
        o0(jwb.x0(null, jwb.a7, false));
        int hiddenChildCount = ay5Var.getHiddenChildCount();
        for (int i = 0; i < ay5Var.getChildCount(); i++) {
            C0(ay5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            C0(ay5Var.X(i2));
        }
        int cachedChildCount = ay5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            C0(ay5Var.Q(i3));
        }
        int attachedScrapChildCount = ay5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            C0(ay5Var.P(i4));
        }
        this.b.invalidate();
    }

    public final void y0() {
        TextView textView = this.M1;
        if (textView != null) {
            try {
                textView.setTextColor(jwb.x0(null, jwb.j5, false));
                textView.setLinkTextColor(jwb.x0(null, jwb.k5, false));
                textView.setHighlightColor(jwb.x0(null, jwb.l5, false));
                if (!this.S1) {
                    textView.setBackgroundColor(jwb.x0(null, jwb.d6, false));
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        ay5 ay5Var = this.L1;
        if (ay5Var != null) {
            ay5Var.setGlowColor(jwb.x0(null, jwb.A5, false));
        }
        View view = this.O1;
        if (view != null) {
            view.setBackgroundColor(jwb.x0(null, jwb.V5, false));
        }
    }

    public final void z0() {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        final ArrayList arrayList;
        if (!this.G1) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.h1;
            int i = tL_chatInviteExported.usage;
            ArrayList arrayList2 = this.T1;
            if (i > arrayList2.size()) {
                z = true;
            } else {
                z = false;
            }
            int i2 = tL_chatInviteExported.subscription_expired;
            ArrayList arrayList3 = this.U1;
            if (i2 > arrayList3.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = tL_chatInviteExported.request_needed;
            ArrayList arrayList4 = this.V1;
            if (z6 && tL_chatInviteExported.requested > arrayList4.size()) {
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
            TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
            tL_messages_getChatInviteImporters.flags |= 2;
            tL_messages_getChatInviteImporters.link = tL_chatInviteExported.link;
            tL_messages_getChatInviteImporters.peer = li7.s1(djc.t0).j1(-this.W1);
            tL_messages_getChatInviteImporters.requested = z5;
            tL_messages_getChatInviteImporters.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
            } else {
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(arrayList.size() - 1);
                tL_messages_getChatInviteImporters.offset_user = li7.s1(this.a).q1((TLRPC.User) this.i1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
                tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
            }
            this.G1 = true;
            ConnectionsManager.getInstance(djc.t0).sendRequest(tL_messages_getChatInviteImporters, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final ny5 ny5Var = ny5.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    am.f3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.yx5.run():void");
                        }
                    });
                }
            });
        }
    }
}
