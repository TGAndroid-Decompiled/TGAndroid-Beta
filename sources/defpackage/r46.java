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
public final class r46 extends jz0 {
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
    public final m46 M1;
    public final e N1;
    public final e46 O1;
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
    public sh1 c2;
    public boolean d2;
    public boolean e2;
    public int f2;
    public final TLRPC.TL_chatInviteExported k1;
    public final HashMap l1;
    public final TLRPC.ChatFull m1;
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

    public r46(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        float f;
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        boolean z3 = true;
        this.d2 = true;
        this.e2 = false;
        this.k1 = tL_chatInviteExported;
        this.l1 = hashMap;
        this.N1 = eVar;
        this.m1 = chatFull;
        this.Z1 = j;
        this.U1 = z;
        this.a2 = z2;
        int i = j6c.U6;
        n0(j6c.u0(i, this.K0));
        G(i);
        this.f2 = this.I0;
        this.d0 = -1;
        if (hashMap == null) {
            this.l1 = new HashMap();
        }
        this.b2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        d46 d46Var = new d46(this, context);
        this.b = d46Var;
        d46Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.h1(), 51);
        layoutParams.topMargin = cm.M(48.0f);
        View view = new View(context);
        this.R1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        e46 e46Var = new e46(this, context);
        this.O1 = e46Var;
        e46Var.y1();
        e46Var.setTag(14);
        getContext();
        ug6 ug6Var = new ug6(1, false);
        e46Var.setLayoutManager(ug6Var);
        m46 m46Var = new m46(this);
        this.M1 = m46Var;
        e46Var.setAdapter(m46Var);
        e46Var.setVerticalScrollBarEnabled(false);
        e46Var.setClipToPadding(false);
        e46Var.setNestedScrollingEnabled(true);
        e46Var.setOnScrollListener(new f46(this, ug6Var));
        e46Var.setOnItemClickListener(new pm9() {
            @Override
            public final void d(int r24, android.view.View r25) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.z36.d(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.P1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(cm.M(23.0f), 0, cm.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(cm.o());
        if (!z) {
            if (tL_chatInviteExported.expired) {
                textView.setText(on6.M0(2131750834, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(on6.M0(2131745617, null));
            } else {
                textView.setText(on6.M0(2131748834, null));
            }
            this.V1 = true;
        } else {
            textView.setText(on6.M0(2131748834, null));
            this.V1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            m14.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(e46Var, zdf.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, zdf.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        E0();
        y0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
            tL_users_getUsers.id.add(ep7.s1(ztc.w0).o1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_users_getUsers, new ic5(this, (byte) 4));
        }
        updateColors();
    }

    public static void B0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, f6c f6cVar) {
        ?? r16;
        int i2;
        String str;
        jz0 i3 = le9.i(1, f6cVar, context, false);
        jz0[] jz0VarArr = new jz0[1];
        ?? k = le9.k(context, 1);
        k.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(4.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        k.addView(frameLayout, zdf.t(-1, -2, 7, 0, 0, 0, 10));
        ?? xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(50.0f));
        ld0 ld0Var = new ld0((f6c) null);
        if (j >= 0) {
            r16 = 0;
            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
        } else {
            r16 = 0;
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            ld0Var.p(M0);
            xf0Var.g(M0, ld0Var);
        }
        frameLayout.addView(xf0Var, zdf.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232791);
        int i4 = j6c.b5;
        int u0 = j6c.u0(i4, f6cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232790);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        m7c.x(imageView, drawable, i4, f6cVar, mode);
        frameLayout.addView(imageView, zdf.e(28, 28, 17));
        imageView.setTranslationX(cm.M(34.0f));
        imageView.setTranslationY(cm.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, zdf.e(28, 28, 17));
        imageView2.setTranslationX(cm.M(34.0f));
        imageView2.setTranslationY(cm.M(35.0f));
        TextView textView = new TextView(context);
        nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
        le9.q(textView, 17, null, 2131744495);
        TextView m = wz8.m(k, textView, zdf.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        int i5 = j6c.v6;
        m7c.X(m, i5, f6cVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            m.setText(fhb.j1(r16, on6.a0(null, null, 2131744507, objArr), 0.8f, null));
            i2 = i5;
        } else {
            boolean z = r16;
            String str2 = i6 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i5;
            Object[] objArr2 = new Object[2];
            objArr2[z ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = str2;
            m.setText(fhb.j1(z, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView m2 = wz8.m(k, m, zdf.t(-1, -2, 17, 20, 0, 20, 4), context);
        m2.setTextSize(1, 14.0f);
        m2.setGravity(17);
        m7c.X(m2, i2, f6cVar);
        int i7 = tL_starsSubscriptionPricing.period;
        if (i7 == 2592000) {
            m2.setText(on6.a0(null, null, 2131744582, yj0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * ep7.s1(i).q4.C3.i), "USD")));
        } else {
            m2.setText(String.format(Locale.US, "appx. %1$s per %2$s", yj0.h().e((int) (ep7.s1(i).q4.C3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), i7 == 300 ? "5min" : "min"));
        }
        k.addView(m2, zdf.t(-1, -2, 17, 20, 0, 20, 4));
        ?? q1cVar = new q1c(context, f6cVar);
        ?? mi6Var = new mi6(context, f6cVar);
        mi6Var.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
        mi6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i8 = j6c.Rc;
        m7c.X(mi6Var, i8, f6cVar);
        m7c.G(mi6Var, i8, f6cVar);
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setSingleLine(true);
        mi6Var.setDisablePaddingsOffsetY(true);
        ae0 ae0Var = new ae0(24.0f, i, mi6Var);
        TLRPC.User X12 = ep7.s1(i).X1(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z2 = X12 == null;
        String r = muc.r(X12);
        ae0Var.e(X12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new g46(jz0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        mi6Var.setText(spannableStringBuilder);
        if (z2) {
            str = null;
        } else {
            str = null;
            q1cVar.m(mi6Var, on6.M0(2131744583, null));
        }
        q1cVar.g(on6.M0(2131744578, str), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), on6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            q1cVar.g(on6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744579 : 2131744581, null), on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), on6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        k.addView(q1cVar, zdf.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        mi6 mi6Var2 = new mi6(context, f6cVar);
        m7c.X(mi6Var2, j6c.t6, f6cVar);
        m7c.G(mi6Var2, i8, f6cVar);
        mi6Var2.setTextSize(1, 14.0f);
        mi6Var2.setText(cm.Q2(on6.M0(2131744450, null), -1, 0, new di1(context, (byte) 4), null));
        mi6Var2.setGravity(17);
        k.addView(mi6Var2, zdf.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.i(on6.M0(2131747437, null), false, true);
        k.addView(f71Var, zdf.o(-1, 48));
        f71Var.setOnClickListener(new g5(jz0VarArr, (byte) 2));
        i3.Q = k;
        jz0VarArr[0] = i3;
        i3.U0 = false;
        i3.D();
        jz0VarArr[0].show();
    }

    public static void C0(View view) {
        if (view instanceof qq5) {
            ((qq5) view).getTextView().setTextColor(j6c.v0(null, j6c.F6, false));
        } else if (view instanceof gh6) {
            ((gh6) view).h();
        } else if (view instanceof r3c) {
            m7c.X(((r3c) view).getTextView(), j6c.v6, null);
        } else if (view instanceof wtc) {
            ((wtc) view).i(0);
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
        this.Q1.addListener(new ro4((byte) 7, this, z));
        this.Q1.start();
    }

    public final void D0() {
        e46 e46Var = this.O1;
        int childCount = e46Var.getChildCount();
        View view = this.R1;
        TextView textView = this.P1;
        if (childCount <= 0) {
            int paddingTop = e46Var.getPaddingTop();
            this.S1 = paddingTop;
            e46Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.S1);
            view.setTranslationY(this.S1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = e46Var.getChildAt(0);
        lm9 lm9Var = (lm9) e46Var.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && lm9Var != null && lm9Var.b() == 0) {
            A0(false);
            i = top;
        } else {
            A0(true);
        }
        if (this.S1 != i) {
            this.S1 = i;
            e46Var.setTopGlowOffset(i);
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
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.k1;
        if (tL_chatInviteExported.subscription_pricing != null) {
            int i2 = i + 1;
            this.n1 = i;
            i += 2;
            this.L1 = i;
            this.o1 = i2;
        }
        this.p1 = i;
        this.L1 = i + 2;
        this.q1 = i + 1;
        int i3 = tL_chatInviteExported.usage;
        if (i3 <= 0 && tL_chatInviteExported.usage_limit <= 0 && tL_chatInviteExported.requested <= 0 && tL_chatInviteExported.subscription_expired <= 0) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = this.W1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Y1;
        ArrayList arrayList3 = this.X1;
        if (i3 <= size && tL_chatInviteExported.subscription_expired <= arrayList3.size() && (!tL_chatInviteExported.request_needed || tL_chatInviteExported.requested <= arrayList2.size())) {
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
    public final void k0() {
        int i;
        super.k0();
        try {
            int u0 = j6c.u0(j6c.U6, this.K0);
            if (this.t0 != null) {
                n0(u0);
            }
            if (this.H0 < 0 && (i = this.I0) == this.f2 && u0 != i) {
                this.I0 = u0;
                this.f2 = u0;
                s0(u0);
            }
            x0();
        } catch (Exception e) {
            pj4.g(e, true);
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
            textView.setTextColor(j6c.v0(null, j6c.d5, false));
            textView.setLinkTextColor(j6c.v0(null, j6c.e5, false));
            textView.setHighlightColor(j6c.v0(null, j6c.f5, false));
            if (!this.V1) {
                textView.setBackgroundColor(j6c.v0(null, j6c.X5, false));
            }
        }
        int v0 = j6c.v0(null, j6c.u5, false);
        e46 e46Var = this.O1;
        e46Var.setGlowColor(v0);
        this.R1.setBackgroundColor(j6c.v0(null, j6c.P5, false));
        n0(j6c.v0(null, j6c.U6, false));
        int hiddenChildCount = e46Var.getHiddenChildCount();
        for (int i = 0; i < e46Var.getChildCount(); i++) {
            C0(e46Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            C0(e46Var.Z(i2));
        }
        int cachedChildCount = e46Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            C0(e46Var.S(i3));
        }
        int attachedScrapChildCount = e46Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            C0(e46Var.R(i4));
        }
        this.b.invalidate();
    }

    public final void x0() {
        TextView textView = this.P1;
        if (textView != null) {
            try {
                textView.setTextColor(j6c.v0(null, j6c.d5, false));
                textView.setLinkTextColor(j6c.v0(null, j6c.e5, false));
                textView.setHighlightColor(j6c.v0(null, j6c.f5, false));
                if (!this.V1) {
                    textView.setBackgroundColor(j6c.v0(null, j6c.X5, false));
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        e46 e46Var = this.O1;
        if (e46Var != null) {
            e46Var.setGlowColor(j6c.v0(null, j6c.u5, false));
        }
        View view = this.R1;
        if (view != null) {
            view.setBackgroundColor(j6c.v0(null, j6c.P5, false));
        }
    }

    public final void y0() {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        final ArrayList arrayList;
        if (!this.J1) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.k1;
            int i = tL_chatInviteExported.usage;
            ArrayList arrayList2 = this.W1;
            if (i > arrayList2.size()) {
                z = true;
            } else {
                z = false;
            }
            int i2 = tL_chatInviteExported.subscription_expired;
            ArrayList arrayList3 = this.X1;
            if (i2 > arrayList3.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = tL_chatInviteExported.request_needed;
            ArrayList arrayList4 = this.Y1;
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
            tL_messages_getChatInviteImporters.peer = ep7.s1(ztc.w0).j1(-this.Z1);
            tL_messages_getChatInviteImporters.requested = z5;
            tL_messages_getChatInviteImporters.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
            } else {
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(arrayList.size() - 1);
                tL_messages_getChatInviteImporters.offset_user = ep7.s1(this.a).q1((TLRPC.User) this.l1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
                tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
            }
            this.J1 = true;
            ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_messages_getChatInviteImporters, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final r46 r46Var = r46.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    cm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.c46.run():void");
                        }
                    });
                }
            });
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
