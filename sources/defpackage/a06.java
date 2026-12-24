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
import org.telegram.tlgen.TLMethod_messages_getChatInviteImporters;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.ActionBar.e;
public final class a06 extends ry0 {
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
    public final vz5 J1;
    public final e K1;
    public final mz5 L1;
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
    public vg1 Z1;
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

    public a06(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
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
        int i = p0c.U6;
        p0(p0c.u0(i, this.H0));
        H(i);
        this.c2 = this.F0;
        this.a0 = -1;
        if (hashMap == null) {
            this.i1 = new HashMap();
        }
        this.Y1 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        lz5 lz5Var = new lz5(this, context);
        this.b = lz5Var;
        lz5Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.i1(), 51);
        layoutParams.topMargin = bm.M(48.0f);
        View view = new View(context);
        this.O1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        mz5 mz5Var = new mz5(this, context);
        this.L1 = mz5Var;
        mz5Var.z1();
        mz5Var.setTag(14);
        getContext();
        cc6 cc6Var = new cc6(1, false);
        mz5Var.setLayoutManager(cc6Var);
        vz5 vz5Var = new vz5(this);
        this.J1 = vz5Var;
        mz5Var.setAdapter(vz5Var);
        mz5Var.setVerticalScrollBarEnabled(false);
        mz5Var.setClipToPadding(false);
        mz5Var.setNestedScrollingEnabled(true);
        mz5Var.setOnScrollListener(new nz5(this, cc6Var));
        mz5Var.setOnItemClickListener(new ph9() {
            @Override
            public final void e(int r24, android.view.View r25) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hz5.e(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.M1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(bm.o());
        if (!z) {
            if (tL_chatInviteExported.expired) {
                textView.setText(wi6.M0(2131750831, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(wi6.M0(2131745603, null));
            } else {
                textView.setText(wi6.M0(2131748821, null));
            }
            this.S1 = true;
        } else {
            textView.setText(wi6.M0(2131748821, null));
            this.S1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            sy3.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(mz5Var, o6f.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, o6f.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        F0();
        A0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
            tLMethod_users_getUsers.id.add(pk7.u1(znc.t0).q1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_users_getUsers, new ef5(this, (byte) 2));
        }
        updateColors();
    }

    public static void C0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, k0c k0cVar) {
        ?? r16;
        Object obj;
        int i2;
        Object obj2;
        boolean z;
        String str;
        int i3;
        ry0 g = nu9.g(1, k0cVar, context, false);
        ry0[] ry0VarArr = new ry0[1];
        ?? i4 = nu9.i(context, 1);
        i4.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(4.0f));
        i4.setClipChildren(false);
        i4.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        i4.addView(frameLayout, o6f.t(-1, -2, 7, 0, 0, 0, 10));
        ?? mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(50.0f));
        ad0 ad0Var = new ad0((k0c) null);
        if (j >= 0) {
            r16 = 0;
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            ad0Var.q(Z1);
            mf0Var.g(Z1, ad0Var);
        } else {
            r16 = 0;
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
        frameLayout.addView(mf0Var, o6f.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232791);
        int i5 = p0c.b5;
        int u0 = p0c.u0(i5, k0cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232790);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        r1c.x(imageView, drawable, i5, k0cVar, mode);
        frameLayout.addView(imageView, o6f.e(28, 28, 17));
        imageView.setTranslationX(bm.M(34.0f));
        imageView.setTranslationY(bm.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, o6f.e(28, 28, 17));
        imageView2.setTranslationX(bm.M(34.0f));
        imageView2.setTranslationY(bm.M(35.0f));
        TextView textView = new TextView(context);
        xu2.s(textView, p0c.d5, k0cVar, 1, 20.0f);
        nu9.q(textView, 17, null, 2131744452);
        TextView j2 = nu9.j(i4, textView, o6f.t(-1, -2, 17, 20, 0, 20, 4), context);
        j2.setTextSize(1, 14.0f);
        j2.setGravity(17);
        int i6 = p0c.v6;
        r1c.X(j2, i6, k0cVar);
        int i7 = tL_starsSubscriptionPricing.period;
        if (i7 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            j2.setText(fbb.c1(r16, wi6.a0(null, null, 2131744464, objArr), 0.8f, null));
            i2 = i6;
        } else {
            boolean z2 = r16;
            if (i7 != 300) {
                obj = "min";
            } else {
                obj = "5min";
            }
            Locale locale = Locale.US;
            i2 = i6;
            Object[] objArr2 = new Object[2];
            objArr2[z2 ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = obj;
            j2.setText(fbb.c1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView j3 = nu9.j(i4, j2, o6f.t(-1, -2, 17, 20, 0, 20, 4), context);
        j3.setTextSize(1, 14.0f);
        j3.setGravity(17);
        r1c.X(j3, i2, k0cVar);
        int i8 = tL_starsSubscriptionPricing.period;
        if (i8 == 2592000) {
            j3.setText(wi6.a0(null, null, 2131744539, mj0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * pk7.u1(i).n4.H3.i), "USD")));
        } else {
            if (i8 != 300) {
                obj2 = "min";
            } else {
                obj2 = "5min";
            }
            j3.setText(String.format(Locale.US, "appx. %1$s per %2$s", mj0.h().e((int) (pk7.u1(i).n4.H3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), obj2));
        }
        i4.addView(j3, o6f.t(-1, -2, 17, 20, 0, 20, 4));
        ?? vvbVar = new vvb(context, k0cVar);
        ?? ud6Var = new ud6(context, k0cVar);
        ud6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        ud6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i9 = p0c.Rc;
        r1c.X(ud6Var, i9, k0cVar);
        r1c.G(ud6Var, i9, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setSingleLine(true);
        ud6Var.setDisablePaddingsOffsetY(true);
        pd0 pd0Var = new pd0(24.0f, i, ud6Var);
        TLRPC.User Z12 = pk7.u1(i).Z1(Long.valueOf(tL_chatInviteImporter.user_id));
        if (Z12 == null) {
            z = true;
        } else {
            z = false;
        }
        String r = moc.r(Z12);
        pd0Var.e(Z12);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new oz5(ry0VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        ud6Var.setText(spannableStringBuilder);
        if (!z) {
            str = null;
            vvbVar.m(ud6Var, wi6.M0(2131744540, null));
        } else {
            str = null;
        }
        vvbVar.g(wi6.M0(2131744535, str), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), wi6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            if (channelParticipant.subscription_until_date > currentTime) {
                i3 = 2131744536;
            } else {
                i3 = 2131744538;
            }
            vvbVar.g(wi6.M0(i3, null), wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), wi6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        i4.addView(vvbVar, o6f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        ud6 ud6Var2 = new ud6(context, k0cVar);
        r1c.X(ud6Var2, p0c.t6, k0cVar);
        r1c.G(ud6Var2, i9, k0cVar);
        ud6Var2.setTextSize(1, 14.0f);
        ud6Var2.setText(bm.R2(wi6.M0(2131744407, null), -1, 0, new gh1(context, (byte) 4), null));
        ud6Var2.setGravity(17);
        i4.addView(ud6Var2, o6f.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.i(wi6.M0(2131747424, null), false, true);
        i4.addView(l61Var, o6f.o(-1, 48));
        l61Var.setOnClickListener(new g5(ry0VarArr, (byte) 2));
        g.N = i4;
        ry0VarArr[0] = g;
        g.R0 = false;
        g.F();
        ry0VarArr[0].show();
    }

    public static void D0(View view) {
        if (view instanceof jm5) {
            ((jm5) view).getTextView().setTextColor(p0c.v0(null, p0c.F6, false));
        } else if (view instanceof oc6) {
            ((oc6) view).h();
        } else if (view instanceof wxb) {
            r1c.X(((wxb) view).getTextView(), p0c.v6, null);
        } else if (view instanceof wnc) {
            ((wnc) view).i(0);
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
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
            TLMethod_messages_getChatInviteImporters tLMethod_messages_getChatInviteImporters = new TLMethod_messages_getChatInviteImporters();
            tLMethod_messages_getChatInviteImporters.link = tL_chatInviteExported.link;
            tLMethod_messages_getChatInviteImporters.peer = pk7.u1(znc.t0).l1(-this.W1);
            tLMethod_messages_getChatInviteImporters.requested = z5;
            tLMethod_messages_getChatInviteImporters.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tLMethod_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
            } else {
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(arrayList.size() - 1);
                tLMethod_messages_getChatInviteImporters.offset_user = pk7.u1(this.a).s1((TLRPC.User) this.i1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
                tLMethod_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
            }
            this.G1 = true;
            ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_messages_getChatInviteImporters, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final a06 a06Var = a06.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    bm.g3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.kz5.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void B0(boolean z) {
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
        this.N1.addListener(new xk4((byte) 7, this, z));
        this.N1.start();
    }

    public final void E0() {
        mz5 mz5Var = this.L1;
        int childCount = mz5Var.getChildCount();
        View view = this.O1;
        TextView textView = this.M1;
        if (childCount <= 0) {
            int paddingTop = mz5Var.getPaddingTop();
            this.P1 = paddingTop;
            mz5Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.P1);
            view.setTranslationY(this.P1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = mz5Var.getChildAt(0);
        lh9 lh9Var = (lh9) mz5Var.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && lh9Var != null && lh9Var.b() == 0) {
            B0(false);
            i = top;
        } else {
            B0(true);
        }
        if (this.P1 != i) {
            this.P1 = i;
            mz5Var.setTopGlowOffset(i);
            if (textView != null) {
                textView.setTranslationY(this.P1);
            }
            view.setTranslationY(this.P1);
            this.b.invalidate();
        }
    }

    public final void F0() {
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
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (this.q0 != null) {
                p0(u0);
            }
            if (this.E0 < 0 && (i = this.F0) == this.c2 && u0 != i) {
                this.F0 = u0;
                this.c2 = u0;
                u0(u0);
            }
            z0();
        } catch (Exception e) {
            zf4.g(e, true);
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
            textView.setTextColor(p0c.v0(null, p0c.d5, false));
            textView.setLinkTextColor(p0c.v0(null, p0c.e5, false));
            textView.setHighlightColor(p0c.v0(null, p0c.f5, false));
            if (!this.S1) {
                textView.setBackgroundColor(p0c.v0(null, p0c.X5, false));
            }
        }
        int v0 = p0c.v0(null, p0c.u5, false);
        mz5 mz5Var = this.L1;
        mz5Var.setGlowColor(v0);
        this.O1.setBackgroundColor(p0c.v0(null, p0c.P5, false));
        p0(p0c.v0(null, p0c.U6, false));
        int hiddenChildCount = mz5Var.getHiddenChildCount();
        for (int i = 0; i < mz5Var.getChildCount(); i++) {
            D0(mz5Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            D0(mz5Var.Z(i2));
        }
        int cachedChildCount = mz5Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            D0(mz5Var.S(i3));
        }
        int attachedScrapChildCount = mz5Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            D0(mz5Var.R(i4));
        }
        this.b.invalidate();
    }

    public final void z0() {
        TextView textView = this.M1;
        if (textView != null) {
            try {
                textView.setTextColor(p0c.v0(null, p0c.d5, false));
                textView.setLinkTextColor(p0c.v0(null, p0c.e5, false));
                textView.setHighlightColor(p0c.v0(null, p0c.f5, false));
                if (!this.S1) {
                    textView.setBackgroundColor(p0c.v0(null, p0c.X5, false));
                }
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        mz5 mz5Var = this.L1;
        if (mz5Var != null) {
            mz5Var.setGlowColor(p0c.v0(null, p0c.u5, false));
        }
        View view = this.O1;
        if (view != null) {
            view.setBackgroundColor(p0c.v0(null, p0c.P5, false));
        }
    }
}
