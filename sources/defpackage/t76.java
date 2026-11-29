package defpackage;

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t76 extends e {
    public job E;
    public fh5 F;
    public o76 G;
    public job H;
    public FrameLayout I;
    public rpb J;
    public g1a K;
    public o76 L;
    public job M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public s76 T;
    public ie U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public upa c;
    public upa d;
    public TLRPC.TL_chatInviteExported e;
    public q76 f;
    public job h;
    public xnb n;
    public r76 r;
    public TextView s;
    public job w;
    public TextView x;
    public fh5 y;

    public t76(int i, long j) {
        super(null);
        this.N = -3;
        this.P = new ArrayList();
        this.Q = new int[]{3600, 86400, 604800};
        this.R = new ArrayList();
        this.S = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    public final void a0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(nd6.s(j, false));
        int currentTime = i - getConnectionsManager().getCurrentTime();
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            iArr = this.Q;
            if (i2 >= iArr.length) {
                break;
            }
            if (!z && currentTime < iArr[i2]) {
                arrayList.add(Integer.valueOf(currentTime));
                i3 = i2;
                z = true;
            }
            i2 = te4.g(iArr[i2], i2, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(currentTime));
            i3 = iArr.length;
        }
        int size = arrayList.size();
        int i4 = size + 1;
        String[] strArr = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 == size) {
                strArr[i5] = nd6.M0(2131747901, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = nd6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = nd6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = nd6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = nd6.M0(2131748253, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = nd6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = nd6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.Hi));
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.L6));
    }

    public final void b0(int i) {
        int[] iArr;
        int i2;
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.S;
            if (i3 >= iArr.length) {
                break;
            }
            if (!z && i <= (i2 = iArr[i3])) {
                if (i != i2) {
                    arrayList.add(Integer.valueOf(i));
                }
                i4 = i3;
                z = true;
            }
            i3 = te4.g(iArr[i3], i3, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(i));
            i4 = iArr.length;
        }
        int size = arrayList.size();
        int i5 = size + 1;
        String[] strArr = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 == size) {
                strArr[i6] = nd6.M0(2131747901, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    public final void c0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i < iArr.length) {
                i = te4.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", nd6.M0(2131747901, null));
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        boolean z2 = this.a;
        if (!z2) {
            this.simpleActionBar.setTitle(nd6.M0(2131747994, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(nd6.M0(2131751210, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 3));
        eoa eoaVar = this.simpleActionBar;
        if (!z2) {
            i = 2131751686;
        } else {
            i = 2131745642;
        }
        eoaVar.u(nd6.M0(i, null));
        n76 n76Var = new n76(this, context);
        g1a g1aVar = new g1a(context, n76Var, this.resourceProvider, true);
        this.K = g1aVar;
        g1aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        y91 y91Var = new y91((byte) 4, context, this);
        this.fragmentView = y91Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        r53 r53Var = r53.h;
        layoutTransition.setInterpolator(2, r53Var);
        layoutTransition.setInterpolator(0, r53Var);
        layoutTransition.setInterpolator(4, r53Var);
        layoutTransition.setInterpolator(1, r53Var);
        layoutTransition.setInterpolator(3, r53Var);
        n76Var.setLayoutTransition(layoutTransition);
        n76Var.setOrientation(1);
        n76Var.setPadding(hm.L(12.0f), hm.L(4.0f), hm.L(12.0f), hm.L(91.0f));
        this.K.addView(n76Var);
        fh5 fh5Var = new fh5(context);
        this.y = fh5Var;
        fh5Var.setText(nd6.M0(2131748704, null));
        n76Var.addView(this.y);
        upa upaVar = new upa(context, null);
        this.d = upaVar;
        n76Var.addView(upaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(nd6.M0(2131743760, null));
        this.x.setOnClickListener(new qx5(this, context, (byte) 4));
        this.d.setCallback(new j76(this, (byte) 2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i3 = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i3 >= iArr.length) {
                break;
            }
            i3 = te4.g(iArr[i3], i3, 1, arrayList);
        }
        this.d.b(3, null, nd6.G(1, "Hours", new Object[0]), nd6.G(1, "Days", new Object[0]), nd6.G(1, "Weeks", new Object[0]), nd6.M0(2131747901, null));
        n76Var.addView(this.x, dve.o(-1, 50));
        job jobVar = new job(12, this.resourceProvider, context);
        this.E = jobVar;
        jobVar.setText(nd6.M0(2131743761, null));
        n76Var.addView(this.E);
        fh5 fh5Var2 = new fh5(context);
        this.F = fh5Var2;
        fh5Var2.setText(nd6.M0(2131748702, null));
        n76Var.addView(this.F);
        upa upaVar2 = new upa(context, null);
        this.c = upaVar2;
        upaVar2.setCallback(new j76(this, (byte) 3));
        c0();
        n76Var.addView(this.c);
        o76 o76Var = new o76(context, (byte) 0);
        this.G = o76Var;
        o76Var.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(nd6.M0(2131743243, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new p76(this, (byte) 0));
        n76Var.addView(this.G, dve.o(-1, 50));
        job jobVar2 = new job(12, this.resourceProvider, context);
        this.H = jobVar2;
        jobVar2.setText(nd6.M0(2131743244, null));
        n76Var.addView(this.H);
        ye7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        if (de2.t0(N0) && !N0.join_request && !N0.join_to_send) {
            z = true;
        } else {
            z = false;
        }
        ?? xnbVar = new xnb(context);
        this.f = xnbVar;
        int i4 = brb.d6;
        asb.h(i4, null, xnbVar);
        this.f.setTag(Integer.valueOf(i4));
        this.f.f(nd6.M0(2131754168, null), false, false);
        this.f.setOnClickListener(new v6((byte) 4, this, z));
        n76Var.addView(this.f, dve.o(-1, 56));
        job jobVar3 = new job(12, this.resourceProvider, context);
        this.h = jobVar3;
        if (z) {
            this.f.setCheckBoxIcon(2131232530);
            this.h.setText(nd6.M0(2131754142, null));
        } else {
            jobVar3.setText(nd6.M0(2131754163, null));
        }
        n76Var.addView(this.h);
        if (N0 == null || N0.username == null) {
            TLRPC.ChatFull O0 = ye7.t1(this.currentAccount).O0(j);
            if ((this.e == null && de2.V(ye7.t1(this.currentAccount).N0(Long.valueOf(j))) && O0 != null && O0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                xnb xnbVar2 = new xnb(context);
                this.n = xnbVar2;
                asb.h(i4, null, xnbVar2);
                this.n.setDrawCheckRipple(true);
                this.n.f(nd6.M0(2131745854, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(2131232530);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new qx5(this, new Runnable[1], (byte) 5));
                n76Var.addView(this.n, dve.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                asb.X(this.s, brb.A6, null);
                if (getConnectionsManager().isTestBackend()) {
                    i2 = 2131745848;
                } else {
                    i2 = 2131745849;
                }
                r76 r76Var = new r76(this, context, nd6.M0(i2, null), this.resourceProvider);
                this.r = r76Var;
                r76Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                asb.h(i4, getResourceProvider(), this.r);
                r76 r76Var2 = this.r;
                r76Var2.getClass();
                r76Var2.d(new l82(r76Var2, (byte) 1));
                this.r.addView(this.s, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                r76 r76Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(2131232776).mutate();
                r76Var3.getClass();
                ImageView imageView = new ImageView(r76Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                r76Var3.addView(imageView, dve.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                hv3 hv3Var = r76Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hv3Var.getLayoutParams();
                layoutParams.leftMargin = hm.L(24.0f);
                hv3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(hm.L(-1.0f));
                imageView.setTranslationX(hm.L(1.0f));
                n76Var.addView(this.r, dve.o(-1, 48));
                this.r.setVisibility(8);
                job jobVar4 = new job(12, this.resourceProvider, context);
                this.w = jobVar4;
                if (this.e != null) {
                    jobVar4.setText(nd6.M0(2131745852, null));
                } else {
                    jobVar4.setText(hm.X3(nd6.M0(2131745853, null), new m76(this, (byte) 0)));
                }
                n76Var.addView(this.w, dve.o(-1, -2));
            }
        }
        o76 o76Var2 = new o76(context, (byte) 1);
        this.L = o76Var2;
        o76Var2.addTextChangedListener(new p76(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(nd6.M0(2131748618, null));
        o76 o76Var3 = this.L;
        int i5 = brb.y6;
        asb.D(o76Var3, i5, null);
        this.L.setLines(1);
        this.L.setPadding(hm.L(22.0f), 0, hm.L(22.0f), 0);
        this.L.setSingleLine();
        o76 o76Var4 = this.L;
        int i6 = brb.G6;
        asb.X(o76Var4, i6, null);
        this.L.setTextSize(1, 16.0f);
        n76Var.addView(this.L, dve.o(-1, 50));
        job jobVar5 = new job(12, this.resourceProvider, context);
        this.M = jobVar5;
        jobVar5.setText(nd6.M0(2131748619, null));
        n76Var.addView(this.M);
        if (z2) {
            rpb rpbVar = new rpb(context);
            this.J = rpbVar;
            asb.h(i4, null, rpbVar);
            this.J.b(nd6.M0(2131745718, null), false);
            asb.X(this.J.getTextView(), brb.p7, null);
            this.J.setOnClickListener(new fc5(this, (byte) 19));
            n76Var.addView(this.J);
        }
        y91Var.addView(this.K, dve.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        asb.h(brb.a7, getResourceProvider(), frameLayout);
        new nz5(y91Var, false, new bn0((byte) 17));
        y91Var.addView(this.I, dve.e(-1, -2, 80));
        asb.h(i4, null, this.y);
        asb.h(i4, null, this.d);
        asb.h(i4, null, this.x);
        asb.h(i4, null, this.F);
        asb.h(i4, null, this.c);
        asb.h(i4, null, this.G);
        asb.h(i4, null, this.L);
        asb.X(this.G, i6, null);
        asb.D(this.G, i5, null);
        asb.X(this.x, i6, null);
        asb.D(this.x, i5, null);
        this.G.setCursorVisible(false);
        d0(this.e);
        y91Var.setClipChildren(false);
        this.K.setClipChildren(false);
        n76Var.setClipChildren(false);
        return y91Var;
    }

    public final void d0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        this.e = tL_chatInviteExported;
        if (this.fragmentView != null && tL_chatInviteExported != null) {
            int i2 = tL_chatInviteExported.expire_date;
            if (i2 > 0) {
                a0(i2);
                this.W = ((Integer) this.P.get(this.d.getSelectedIndex())).intValue();
            } else {
                this.W = 0;
            }
            int i3 = tL_chatInviteExported.usage_limit;
            if (i3 > 0) {
                b0(i3);
                this.G.setText(Integer.toString(tL_chatInviteExported.usage_limit));
            }
            q76 q76Var = this.f;
            if (q76Var != null) {
                asb.h(brb.d6, null, q76Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            e0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                uw3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
                this.L.setText(spannableStringBuilder);
            }
            xnb xnbVar = this.n;
            if (xnbVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                xnbVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                q76 q76Var2 = this.f;
                if (q76Var2 != null) {
                    q76Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232530);
                }
                job jobVar = this.h;
                if (jobVar != null) {
                    jobVar.setText(nd6.M0(2131754162, null));
                }
            }
            r76 r76Var = this.r;
            if (r76Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                r76Var.setVisibility(i);
                this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
                this.r.d.setClickable(false);
                this.r.d.setFocusable(false);
                this.r.d.setFocusableInTouchMode(false);
                this.r.d.setLongClickable(false);
            }
        }
    }

    public final void e0(boolean z) {
        int i;
        int i2;
        int i3;
        fh5 fh5Var = this.F;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        fh5Var.setVisibility(i);
        upa upaVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        upaVar.setVisibility(i2);
        o76 o76Var = this.G;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        o76Var.setVisibility(i3);
        job jobVar = this.H;
        if (z) {
            i4 = 0;
        }
        jobVar.setVisibility(i4);
    }

    @Override
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override
    public final g1a getScrollViewForSimpleGlass() {
        return this.K;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
