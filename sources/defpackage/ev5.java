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
public final class ev5 extends nx0 {
    public static final int h2 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public int H1;
    public int I1;
    public int J1;
    public boolean K1;
    public boolean L1;
    public int M1;
    public final zu5 N1;
    public final e O1;
    public final ru5 P1;
    public final TextView Q1;
    public AnimatorSet R1;
    public final View S1;
    public int T1;
    public boolean U1;
    public final boolean V1;
    public final boolean W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final long a2;
    public final boolean b2;
    public final long c2;
    public nf1 d2;
    public boolean e2;
    public boolean f2;
    public int g2;
    public final TLRPC.TL_chatInviteExported l1;
    public final HashMap m1;
    public final TLRPC.ChatFull n1;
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

    public ev5(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
        super(context, false);
        float f;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        boolean z3 = true;
        this.e2 = true;
        this.f2 = false;
        this.l1 = tL_chatInviteExported;
        this.m1 = hashMap;
        this.O1 = eVar;
        this.n1 = chatFull;
        this.a2 = j;
        this.V1 = z;
        this.b2 = z2;
        int i = xrb.a7;
        t0(xrb.v0(i, this.J0));
        L(i);
        this.g2 = this.H0;
        this.b0 = -1;
        if (hashMap == null) {
            this.m1 = new HashMap();
        }
        this.c2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        qu5 qu5Var = new qu5(this, context);
        this.b = qu5Var;
        qu5Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hl.f1(), 51);
        layoutParams.topMargin = hl.M(48.0f);
        View view = new View(context);
        this.S1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        ru5 ru5Var = new ru5(this, context);
        this.P1 = ru5Var;
        ru5Var.u1();
        ru5Var.setTag(14);
        getContext();
        e76 e76Var = new e76(1, false);
        ru5Var.setLayoutManager(e76Var);
        zu5 zu5Var = new zu5(this);
        this.N1 = zu5Var;
        ru5Var.setAdapter(zu5Var);
        ru5Var.setVerticalScrollBarEnabled(false);
        ru5Var.setClipToPadding(false);
        ru5Var.setNestedScrollingEnabled(true);
        ru5Var.setOnScrollListener(new su5(this, e76Var));
        ru5Var.setOnItemClickListener(new fa9() {
            @Override
            public final void d(int r24, android.view.View r25) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.lu5.d(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.Q1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(hl.M(23.0f), 0, hl.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(hl.o());
        if (!z) {
            if (tL_chatInviteExported.expired) {
                textView.setText(xd6.M0(2131750832, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(xd6.M0(2131745733, null));
            } else {
                textView.setText(xd6.M0(2131748895, null));
            }
            this.W1 = true;
        } else {
            textView.setText(xd6.M0(2131748895, null));
            this.W1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            bw3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(ru5Var, rwe.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, rwe.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        K0();
        F0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
            tL_users_getUsers.id.add(ef7.s1(wec.t0).o1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(wec.t0).sendRequest(tL_users_getUsers, new o35(this, (byte) 4));
        }
        updateColors();
    }

    public static void H0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, trb trbVar) {
        ?? r16;
        int i2;
        String str;
        nx0 h = jl9.h(1, trbVar, context, false);
        nx0[] nx0VarArr = new nx0[1];
        ?? i3 = jl9.i(context, 1);
        i3.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(4.0f));
        i3.setClipChildren(false);
        i3.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        i3.addView(frameLayout, rwe.t(-1, -2, 7, 0, 0, 0, 10));
        ?? de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(50.0f));
        rb0 rb0Var = new rb0((trb) null);
        if (j >= 0) {
            r16 = 0;
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
        } else {
            r16 = 0;
            TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
        frameLayout.addView(de0Var, rwe.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232779);
        int i4 = xrb.h5;
        int v0 = xrb.v0(i4, trbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232778);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        vsb.x(imageView, drawable, i4, trbVar, mode);
        frameLayout.addView(imageView, rwe.e(28, 28, 17));
        imageView.setTranslationX(hl.M(34.0f));
        imageView.setTranslationY(hl.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, rwe.e(28, 28, 17));
        imageView2.setTranslationX(hl.M(34.0f));
        imageView2.setTranslationY(hl.M(35.0f));
        TextView textView = new TextView(context);
        se4.x(textView, xrb.j5, trbVar, 1, 20.0f);
        jl9.p(textView, 17, null, 2131744620);
        TextView m = tn8.m(i3, textView, rwe.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        int i5 = xrb.B6;
        vsb.X(m, i5, trbVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            m.setText(h3b.a1(r16, xd6.a0(null, null, 2131744632, objArr), 0.8f, null));
            i2 = i5;
        } else {
            boolean z = r16;
            String str2 = i6 == 300 ? "5min" : "min";
            Locale locale = Locale.US;
            i2 = i5;
            Object[] objArr2 = new Object[2];
            objArr2[z ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = str2;
            m.setText(h3b.a1(z, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView m2 = tn8.m(i3, m, rwe.t(-1, -2, 17, 20, 0, 20, 4), context);
        m2.setTextSize(1, 14.0f);
        m2.setGravity(17);
        vsb.X(m2, i2, trbVar);
        int i7 = tL_starsSubscriptionPricing.period;
        if (i7 == 2592000) {
            m2.setText(xd6.a0(null, null, 2131744707, di0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * ef7.s1(i).l4.B3.i), "USD")));
        } else {
            m2.setText(String.format(Locale.US, "appx. %1$s per %2$s", di0.h().e((int) (ef7.s1(i).l4.B3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), i7 == 300 ? "5min" : "min"));
        }
        i3.addView(m2, rwe.t(-1, -2, 17, 20, 0, 20, 4));
        ?? fnbVar = new fnb(context, trbVar);
        ?? v86Var = new v86(context, trbVar);
        v86Var.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
        v86Var.setEllipsize(TextUtils.TruncateAt.END);
        int i8 = xrb.Xc;
        vsb.X(v86Var, i8, trbVar);
        vsb.G(v86Var, i8, trbVar);
        v86Var.setTextSize(1, 14.0f);
        v86Var.setSingleLine(true);
        v86Var.setDisablePaddingsOffsetY(true);
        gc0 gc0Var = new gc0(24.0f, i, v86Var);
        TLRPC.User X12 = ef7.s1(i).X1(Long.valueOf(tL_chatInviteImporter.user_id));
        boolean z2 = X12 == null;
        String r = jfc.r(X12);
        gc0Var.e(X12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(gc0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new tu5(nx0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        v86Var.setText(spannableStringBuilder);
        if (z2) {
            str = null;
        } else {
            str = null;
            fnbVar.m(v86Var, xd6.M0(2131744708, null));
        }
        fnbVar.g(xd6.M0(2131744703, str), xd6.a0(null, null, 2131742333, xd6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), xd6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            fnbVar.g(xd6.M0(channelParticipant.subscription_until_date > currentTime ? 2131744704 : 2131744706, null), xd6.a0(null, null, 2131742333, xd6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), xd6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        i3.addView(fnbVar, rwe.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        v86 v86Var2 = new v86(context, trbVar);
        vsb.X(v86Var2, xrb.z6, trbVar);
        vsb.G(v86Var2, i8, trbVar);
        v86Var2.setTextSize(1, 14.0f);
        v86Var2.setText(hl.O2(xd6.M0(2131744575, null), -1, 0, new zf1(context, (byte) 4), null));
        v86Var2.setGravity(17);
        i3.addView(v86Var2, rwe.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.i(xd6.M0(2131747550, null), false, true);
        i3.addView(d51Var, rwe.o(-1, 48));
        d51Var.setOnClickListener(new g5(nx0VarArr, (byte) 2));
        h.O = i3;
        nx0VarArr[0] = h;
        h.T0 = false;
        h.J();
        nx0VarArr[0].show();
    }

    public static void I0(View view) {
        if (view instanceof oh5) {
            ((oh5) view).getTextView().setTextColor(xrb.w0(null, xrb.L6, false));
        } else if (view instanceof p76) {
            ((p76) view).f();
        } else if (view instanceof fpb) {
            vsb.X(((fpb) view).getTextView(), xrb.B6, null);
        } else if (view instanceof tec) {
            ((tec) view).i(0);
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0() {
        TextView textView = this.Q1;
        if (textView != null) {
            try {
                textView.setTextColor(xrb.w0(null, xrb.j5, false));
                textView.setLinkTextColor(xrb.w0(null, xrb.k5, false));
                textView.setHighlightColor(xrb.w0(null, xrb.l5, false));
                if (!this.W1) {
                    textView.setBackgroundColor(xrb.w0(null, xrb.d6, false));
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        ru5 ru5Var = this.P1;
        if (ru5Var != null) {
            ru5Var.setGlowColor(xrb.w0(null, xrb.A5, false));
        }
        View view = this.S1;
        if (view != null) {
            view.setBackgroundColor(xrb.w0(null, xrb.V5, false));
        }
    }

    public final void F0() {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        final boolean z5;
        final ArrayList arrayList;
        if (!this.K1) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.l1;
            int i = tL_chatInviteExported.usage;
            ArrayList arrayList2 = this.X1;
            if (i > arrayList2.size()) {
                z = true;
            } else {
                z = false;
            }
            int i2 = tL_chatInviteExported.subscription_expired;
            ArrayList arrayList3 = this.Y1;
            if (i2 > arrayList3.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = tL_chatInviteExported.request_needed;
            ArrayList arrayList4 = this.Z1;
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
            tL_messages_getChatInviteImporters.peer = ef7.s1(wec.t0).j1(-this.a2);
            tL_messages_getChatInviteImporters.requested = z5;
            tL_messages_getChatInviteImporters.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
            } else {
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(arrayList.size() - 1);
                tL_messages_getChatInviteImporters.offset_user = ef7.s1(this.a).q1((TLRPC.User) this.m1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
                tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
            }
            this.K1 = true;
            ConnectionsManager.getInstance(wec.t0).sendRequest(tL_messages_getChatInviteImporters, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final ev5 ev5Var = ev5.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    hl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.pu5.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void G0(boolean z) {
        Integer num;
        float f;
        View view = this.S1;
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
        TextView textView = this.Q1;
        if (z) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
        AnimatorSet animatorSet = this.R1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.R1 = animatorSet2;
        Property property = View.ALPHA;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, property, f));
        if (!this.W1) {
            AnimatorSet animatorSet3 = this.R1;
            if (z) {
                f2 = 1.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(textView, property, f2));
        }
        this.R1.setDuration(150L);
        this.R1.addListener(new jg4((byte) 8, this, z));
        this.R1.start();
    }

    public final void J0() {
        ru5 ru5Var = this.P1;
        int childCount = ru5Var.getChildCount();
        View view = this.S1;
        TextView textView = this.Q1;
        if (childCount <= 0) {
            int paddingTop = ru5Var.getPaddingTop();
            this.T1 = paddingTop;
            ru5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.T1);
            view.setTranslationY(this.T1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ru5Var.getChildAt(0);
        ba9 ba9Var = (ba9) ru5Var.H(childAt);
        int top = childAt.getTop();
        if (top >= 0 && ba9Var != null && ba9Var.b() == 0) {
            G0(false);
            i = top;
        } else {
            G0(true);
        }
        if (this.T1 != i) {
            this.T1 = i;
            ru5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.T1);
            }
            view.setTranslationY(this.T1);
            this.b.invalidate();
        }
    }

    public final void K0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3 = false;
        this.M1 = 0;
        this.s1 = -1;
        this.t1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.w1 = -1;
        this.x1 = -1;
        this.E1 = -1;
        this.F1 = -1;
        this.B1 = -1;
        this.C1 = -1;
        this.G1 = -1;
        this.H1 = -1;
        this.I1 = -1;
        this.J1 = -1;
        this.D1 = -1;
        this.o1 = -1;
        this.p1 = -1;
        this.y1 = -1;
        this.z1 = -1;
        this.A1 = -1;
        boolean z4 = true;
        if (!this.V1) {
            this.B1 = 0;
            this.M1 = 2;
            this.C1 = 1;
            i = 2;
        } else {
            i = 0;
        }
        TLRPC.TL_chatInviteExported tL_chatInviteExported = this.l1;
        if (tL_chatInviteExported.subscription_pricing != null) {
            int i2 = i + 1;
            this.o1 = i;
            i += 2;
            this.M1 = i;
            this.p1 = i2;
        }
        this.q1 = i;
        this.M1 = i + 2;
        this.r1 = i + 1;
        int i3 = tL_chatInviteExported.usage;
        if (i3 <= 0 && tL_chatInviteExported.usage_limit <= 0 && tL_chatInviteExported.requested <= 0 && tL_chatInviteExported.subscription_expired <= 0) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = this.X1;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Z1;
        ArrayList arrayList3 = this.Y1;
        if (i3 <= size && tL_chatInviteExported.subscription_expired <= arrayList3.size() && (!tL_chatInviteExported.request_needed || tL_chatInviteExported.requested <= arrayList2.size())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!arrayList.isEmpty()) {
            int i4 = this.M1;
            int i5 = i4 + 1;
            this.M1 = i5;
            this.v1 = i4;
            this.w1 = i5;
            int size2 = arrayList.size() + i5;
            this.M1 = size2;
            this.x1 = size2;
            z3 = true;
        }
        if (!arrayList3.isEmpty()) {
            int i6 = this.M1;
            int i7 = i6 + 1;
            this.M1 = i7;
            this.y1 = i6;
            this.z1 = i7;
            int size3 = arrayList3.size() + i7;
            this.M1 = size3;
            this.A1 = size3;
            z3 = true;
        }
        if (!arrayList2.isEmpty()) {
            int i8 = this.M1;
            int i9 = i8 + 1;
            this.M1 = i9;
            this.H1 = i8;
            this.I1 = i9;
            int size4 = arrayList2.size() + i9;
            this.M1 = size4;
            this.J1 = size4;
        } else {
            z4 = z3;
        }
        if ((z || z2) && !z4) {
            int i10 = this.M1;
            this.s1 = i10;
            this.D1 = i10 + 1;
            this.M1 = i10 + 3;
            this.E1 = i10 + 2;
        }
        this.N1.f();
    }

    @Override
    public final void q0() {
        int i;
        super.q0();
        try {
            int v0 = xrb.v0(xrb.a7, this.J0);
            if (this.s0 != null) {
                t0(v0);
            }
            if (this.G0 < 0 && (i = this.H0) == this.g2 && v0 != i) {
                this.H0 = v0;
                this.g2 = v0;
                y0(v0);
            }
            E0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        this.f2 = false;
    }

    public final void updateColors() {
        TextView textView = this.Q1;
        if (textView != null) {
            textView.setTextColor(xrb.w0(null, xrb.j5, false));
            textView.setLinkTextColor(xrb.w0(null, xrb.k5, false));
            textView.setHighlightColor(xrb.w0(null, xrb.l5, false));
            if (!this.W1) {
                textView.setBackgroundColor(xrb.w0(null, xrb.d6, false));
            }
        }
        int w0 = xrb.w0(null, xrb.A5, false);
        ru5 ru5Var = this.P1;
        ru5Var.setGlowColor(w0);
        this.S1.setBackgroundColor(xrb.w0(null, xrb.V5, false));
        t0(xrb.w0(null, xrb.a7, false));
        int hiddenChildCount = ru5Var.getHiddenChildCount();
        for (int i = 0; i < ru5Var.getChildCount(); i++) {
            I0(ru5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            I0(ru5Var.X(i2));
        }
        int cachedChildCount = ru5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            I0(ru5Var.Q(i3));
        }
        int attachedScrapChildCount = ru5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            I0(ru5Var.P(i4));
        }
        this.b.invalidate();
    }
}
