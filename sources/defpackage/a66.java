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
public final class a66 extends i01 {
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
    public final v56 M1;
    public final e N1;
    public final n56 O1;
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
    public qi1 c2;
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

    public a66(final Context context, final TLRPC.TL_chatInviteExported tL_chatInviteExported, final TLRPC.ChatFull chatFull, final HashMap hashMap, final e eVar, final long j, boolean z, boolean z2) {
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
        int i = l8c.U6;
        o0(l8c.u0(i, this.K0));
        H(i);
        this.f2 = this.I0;
        this.d0 = -1;
        if (hashMap == null) {
            this.l1 = new HashMap();
        }
        this.b2 = ConnectionsManager.getInstance(this.a).getCurrentTime() - (System.currentTimeMillis() / 1000);
        m56 m56Var = new m56(this, context);
        this.b = m56Var;
        m56Var.setWillNotDraw(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 51);
        layoutParams.topMargin = cn.M(48.0f);
        View view = new View(context);
        this.R1 = view;
        view.setAlpha(0.0f);
        view.setVisibility(4);
        view.setTag(1);
        this.b.addView(view, layoutParams);
        n56 n56Var = new n56(this, context);
        this.O1 = n56Var;
        n56Var.z1();
        n56Var.setTag(14);
        getContext();
        di6 di6Var = new di6(1, false);
        n56Var.setLayoutManager(di6Var);
        v56 v56Var = new v56(this);
        this.M1 = v56Var;
        n56Var.setAdapter(v56Var);
        n56Var.setVerticalScrollBarEnabled(false);
        n56Var.setClipToPadding(false);
        n56Var.setNestedScrollingEnabled(true);
        n56Var.setOnScrollListener(new o56(this, di6Var));
        n56Var.setOnItemClickListener(new io9() {
            @Override
            public final void d(int r24, android.view.View r25) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.h56.d(int, android.view.View):void");
            }
        });
        TextView textView = new TextView(context);
        this.P1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setTextSize(1, 20.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
        textView.setGravity(16);
        textView.setTypeface(cn.o());
        if (!z) {
            if (tL_chatInviteExported.expired) {
                textView.setText(xo6.M0(2131750798, null));
            } else if (tL_chatInviteExported.revoked) {
                textView.setText(xo6.M0(2131745572, null));
            } else {
                textView.setText(xo6.M0(2131748788, null));
            }
            this.V1 = true;
        } else {
            textView.setText(xo6.M0(2131748788, null));
            this.V1 = false;
            textView.setVisibility(4);
            textView.setAlpha(0.0f);
            z3 = false;
        }
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            u24.l(spannableStringBuilder, textView.getPaint().getFontMetricsInt(), false);
            textView.setText(spannableStringBuilder);
        }
        ViewGroup viewGroup = this.b;
        if (!z3) {
            f = 0.0f;
        } else {
            f = 44.0f;
        }
        viewGroup.addView(n56Var, mgf.d(-1, -1.0f, 51, 0.0f, f, 0.0f, 0.0f));
        this.b.addView(textView, mgf.d(-1, z3 ? 50.0f : 44.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        F0();
        A0();
        if (hashMap == null || hashMap.get(Long.valueOf(tL_chatInviteExported.admin_id)) == null) {
            TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
            tLMethod_users_getUsers.id.add(pq7.v1(hwc.w0).r1(tL_chatInviteExported.admin_id));
            ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_users_getUsers, new uk5(this, (byte) 2));
        }
        updateColors();
    }

    public static void C0(Context context, int i, long j, TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, TLRPC.ChannelParticipant channelParticipant, h8c h8cVar) {
        ?? r16;
        Object obj;
        int i2;
        Object obj2;
        boolean z;
        String str;
        int i3;
        i01 h = dg9.h(1, h8cVar, context, false);
        i01[] i01VarArr = new i01[1];
        ?? j2 = dg9.j(context, 1);
        j2.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        ?? frameLayout = new FrameLayout(context);
        j2.addView(frameLayout, mgf.t(-1, -2, 7, 0, 0, 0, 10));
        ?? yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(50.0f));
        le0 le0Var = new le0((h8c) null);
        if (j >= 0) {
            r16 = 0;
            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
        } else {
            r16 = 0;
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
            le0Var.p(N0);
            yg0Var.g(N0, le0Var);
        }
        frameLayout.addView(yg0Var, mgf.e(100, 100, 17));
        Drawable drawable = context.getResources().getDrawable(2131232792);
        int i4 = l8c.b5;
        int u0 = l8c.u0(i4, h8cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        Drawable drawable2 = context.getResources().getDrawable(2131232791);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(drawable);
        n9c.x(imageView, drawable, i4, h8cVar, mode);
        frameLayout.addView(imageView, mgf.e(28, 28, 17));
        imageView.setTranslationX(cn.M(34.0f));
        imageView.setTranslationY(cn.M(35.0f));
        imageView.setScaleX(1.1f);
        imageView.setScaleY(1.1f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageDrawable(drawable2);
        frameLayout.addView(imageView2, mgf.e(28, 28, 17));
        imageView2.setTranslationX(cn.M(34.0f));
        imageView2.setTranslationY(cn.M(35.0f));
        TextView textView = new TextView(context);
        rl4.w(textView, l8c.d5, h8cVar, 1, 20.0f);
        dg9.q(textView, 17, null, 2131744421);
        TextView l = dg9.l(j2, textView, mgf.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        int i5 = l8c.v6;
        n9c.X(l, i5, h8cVar);
        int i6 = tL_starsSubscriptionPricing.period;
        if (i6 == 2592000) {
            Object[] objArr = new Object[1];
            objArr[r16] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            l.setText(djb.j1(r16, xo6.a0(null, null, 2131744433, objArr), 0.8f, null));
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
            objArr2[z2 ? 1 : 0] = Long.valueOf(tL_starsSubscriptionPricing.amount);
            objArr2[1] = obj;
            l.setText(djb.j1(z2, String.format(locale, "⭐%1$d/%2$s", objArr2), 0.8f, null));
        }
        TextView l2 = dg9.l(j2, l, mgf.t(-1, -2, 17, 20, 0, 20, 4), context);
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        n9c.X(l2, i2, h8cVar);
        int i7 = tL_starsSubscriptionPricing.period;
        if (i7 == 2592000) {
            l2.setText(xo6.a0(null, null, 2131744508, yk0.h().e((int) ((tL_starsSubscriptionPricing.amount / 1000.0d) * pq7.v1(i).r4.H3.i), "USD")));
        } else {
            if (i7 != 300) {
                obj2 = "min";
            } else {
                obj2 = "5min";
            }
            l2.setText(String.format(Locale.US, "appx. %1$s per %2$s", yk0.h().e((int) (pq7.v1(i).r4.H3.i * (tL_starsSubscriptionPricing.amount / 1000.0d)), "USD"), obj2));
        }
        j2.addView(l2, mgf.t(-1, -2, 17, 20, 0, 20, 4));
        ?? r3cVar = new r3c(context, h8cVar);
        ?? vj6Var = new vj6(context, h8cVar);
        vj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        vj6Var.setEllipsize(TextUtils.TruncateAt.END);
        int i8 = l8c.Rc;
        n9c.X(vj6Var, i8, h8cVar);
        n9c.G(vj6Var, i8, h8cVar);
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setSingleLine(true);
        vj6Var.setDisablePaddingsOffsetY(true);
        af0 af0Var = new af0(24.0f, i, vj6Var);
        TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(tL_chatInviteImporter.user_id));
        if (a22 == null) {
            z = true;
        } else {
            z = false;
        }
        String r = uwc.r(a22);
        af0Var.e(a22);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) r));
        spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
        spannableStringBuilder.setSpan(new p56(i01VarArr, tL_chatInviteImporter), 3, spannableStringBuilder.length(), 33);
        vj6Var.setText(spannableStringBuilder);
        if (!z) {
            str = null;
            r3cVar.m(vj6Var, xo6.M0(2131744509, null));
        } else {
            str = null;
        }
        r3cVar.g(xo6.M0(2131744504, str), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date(tL_chatInviteImporter.date * 1000)), xo6.D0().o0().format(new Date(tL_chatInviteImporter.date * 1000))), null, null);
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (channelParticipant != null) {
            if (channelParticipant.subscription_until_date > currentTime) {
                i3 = 2131744505;
            } else {
                i3 = 2131744507;
            }
            r3cVar.g(xo6.M0(i3, null), xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date(channelParticipant.subscription_until_date * 1000)), xo6.D0().o0().format(new Date(channelParticipant.subscription_until_date * 1000))), null, null);
        }
        j2.addView(r3cVar, mgf.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
        vj6 vj6Var2 = new vj6(context, h8cVar);
        n9c.X(vj6Var2, l8c.t6, h8cVar);
        n9c.G(vj6Var2, i8, h8cVar);
        vj6Var2.setTextSize(1, 14.0f);
        vj6Var2.setText(cn.R2(xo6.M0(2131744376, null), -1, 0, new bj1(context, (byte) 4), null));
        vj6Var2.setGravity(17);
        j2.addView(vj6Var2, mgf.k(14.0f, 15.0f, 14.0f, 15.0f, -1, -2));
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.i(xo6.M0(2131747393, null), false, true);
        j2.addView(f81Var, mgf.o(-1, 48));
        f81Var.setOnClickListener(new g5(i01VarArr, (byte) 2));
        h.Q = j2;
        i01VarArr[0] = h;
        h.U0 = false;
        h.E();
        i01VarArr[0].show();
    }

    public static void D0(View view) {
        if (view instanceof xr5) {
            ((xr5) view).getTextView().setTextColor(l8c.v0(null, l8c.F6, false));
        } else if (view instanceof pi6) {
            ((pi6) view).h();
        } else if (view instanceof s5c) {
            n9c.X(((s5c) view).getTextView(), l8c.v6, null);
        } else if (view instanceof ewc) {
            ((ewc) view).i(0);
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
            TLMethod_messages_getChatInviteImporters tLMethod_messages_getChatInviteImporters = new TLMethod_messages_getChatInviteImporters();
            tLMethod_messages_getChatInviteImporters.link = tL_chatInviteExported.link;
            tLMethod_messages_getChatInviteImporters.peer = pq7.v1(hwc.w0).m1(-this.Z1);
            tLMethod_messages_getChatInviteImporters.requested = z5;
            tLMethod_messages_getChatInviteImporters.subscription_expired = z4;
            if (arrayList.isEmpty()) {
                tLMethod_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
            } else {
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(arrayList.size() - 1);
                tLMethod_messages_getChatInviteImporters.offset_user = pq7.v1(this.a).t1((TLRPC.User) this.l1.get(Long.valueOf(tL_chatInviteImporter.user_id)));
                tLMethod_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
            }
            this.J1 = true;
            ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_messages_getChatInviteImporters, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final a66 a66Var = a66.this;
                    final ArrayList arrayList5 = arrayList;
                    final boolean z7 = z5;
                    final boolean z8 = z4;
                    final boolean z9 = z3;
                    final boolean z10 = z2;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.l56.run():void");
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
        this.Q1.addListener(new yp4((byte) 7, this, z));
        this.Q1.start();
    }

    public final void E0() {
        n56 n56Var = this.O1;
        int childCount = n56Var.getChildCount();
        View view = this.R1;
        TextView textView = this.P1;
        if (childCount <= 0) {
            int paddingTop = n56Var.getPaddingTop();
            this.S1 = paddingTop;
            n56Var.setTopGlowOffset(paddingTop);
            textView.setTranslationY(this.S1);
            view.setTranslationY(this.S1);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = n56Var.getChildAt(0);
        eo9 eo9Var = (eo9) n56Var.J(childAt);
        int top = childAt.getTop();
        if (top >= 0 && eo9Var != null && eo9Var.b() == 0) {
            B0(false);
            i = top;
        } else {
            B0(true);
        }
        if (this.S1 != i) {
            this.S1 = i;
            n56Var.setTopGlowOffset(i);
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
    public final void l0() {
        int i;
        super.l0();
        try {
            int u0 = l8c.u0(l8c.U6, this.K0);
            if (this.t0 != null) {
                o0(u0);
            }
            if (this.H0 < 0 && (i = this.I0) == this.f2 && u0 != i) {
                this.I0 = u0;
                this.f2 = u0;
                t0(u0);
            }
            z0();
        } catch (Exception e) {
            tk4.g(e, true);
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
            textView.setTextColor(l8c.v0(null, l8c.d5, false));
            textView.setLinkTextColor(l8c.v0(null, l8c.e5, false));
            textView.setHighlightColor(l8c.v0(null, l8c.f5, false));
            if (!this.V1) {
                textView.setBackgroundColor(l8c.v0(null, l8c.X5, false));
            }
        }
        int v0 = l8c.v0(null, l8c.u5, false);
        n56 n56Var = this.O1;
        n56Var.setGlowColor(v0);
        this.R1.setBackgroundColor(l8c.v0(null, l8c.P5, false));
        o0(l8c.v0(null, l8c.U6, false));
        int hiddenChildCount = n56Var.getHiddenChildCount();
        for (int i = 0; i < n56Var.getChildCount(); i++) {
            D0(n56Var.getChildAt(i));
        }
        for (int i2 = 0; i2 < hiddenChildCount; i2++) {
            D0(n56Var.Z(i2));
        }
        int cachedChildCount = n56Var.getCachedChildCount();
        for (int i3 = 0; i3 < cachedChildCount; i3++) {
            D0(n56Var.S(i3));
        }
        int attachedScrapChildCount = n56Var.getAttachedScrapChildCount();
        for (int i4 = 0; i4 < attachedScrapChildCount; i4++) {
            D0(n56Var.R(i4));
        }
        this.b.invalidate();
    }

    public final void z0() {
        TextView textView = this.P1;
        if (textView != null) {
            try {
                textView.setTextColor(l8c.v0(null, l8c.d5, false));
                textView.setLinkTextColor(l8c.v0(null, l8c.e5, false));
                textView.setHighlightColor(l8c.v0(null, l8c.f5, false));
                if (!this.V1) {
                    textView.setBackgroundColor(l8c.v0(null, l8c.X5, false));
                }
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        n56 n56Var = this.O1;
        if (n56Var != null) {
            n56Var.setGlowColor(l8c.v0(null, l8c.u5, false));
        }
        View view = this.R1;
        if (view != null) {
            view.setBackgroundColor(l8c.v0(null, l8c.P5, false));
        }
    }
}
