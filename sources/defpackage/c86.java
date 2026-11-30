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
public final class c86 extends e {
    public fpb E;
    public oh5 F;
    public x76 G;
    public fpb H;
    public FrameLayout I;
    public oqb J;
    public f2a K;
    public x76 L;
    public fpb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public b86 T;
    public id U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public uqa c;
    public uqa d;
    public TLRPC.TL_chatInviteExported e;
    public z76 f;
    public fpb h;
    public tob n;
    public a86 r;
    public TextView s;
    public fpb w;
    public TextView x;
    public oh5 y;

    public c86(int i, long j) {
        super(null);
        this.N = -3;
        this.P = new ArrayList();
        this.Q = new int[]{3600, 86400, 604800};
        this.R = new ArrayList();
        this.S = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    public final void Z(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(xd6.s(j, false));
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
            i2 = se4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = xd6.M0(2131747925, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = xd6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = xd6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = xd6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = xd6.M0(2131748277, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = xd6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = xd6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    public final void a0(int i) {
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
            i3 = se4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = xd6.M0(2131747925, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.Hi));
        hashSet.add(Integer.valueOf(xrb.Fi));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.L6));
    }

    public final void b0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i < iArr.length) {
                i = se4.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", xd6.M0(2131747925, null));
                return;
            }
        }
    }

    public final void c0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        this.e = tL_chatInviteExported;
        if (this.fragmentView != null && tL_chatInviteExported != null) {
            int i2 = tL_chatInviteExported.expire_date;
            if (i2 > 0) {
                Z(i2);
                this.W = ((Integer) this.P.get(this.d.getSelectedIndex())).intValue();
            } else {
                this.W = 0;
            }
            int i3 = tL_chatInviteExported.usage_limit;
            if (i3 > 0) {
                a0(i3);
                this.G.setText(Integer.toString(tL_chatInviteExported.usage_limit));
            }
            z76 z76Var = this.f;
            if (z76Var != null) {
                vsb.h(xrb.d6, null, z76Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            d0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                bw3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
                this.L.setText(spannableStringBuilder);
            }
            tob tobVar = this.n;
            if (tobVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                tobVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                z76 z76Var2 = this.f;
                if (z76Var2 != null) {
                    z76Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232532);
                }
                fpb fpbVar = this.h;
                if (fpbVar != null) {
                    fpbVar.setText(xd6.M0(2131754186, null));
                }
            }
            a86 a86Var = this.r;
            if (a86Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                a86Var.setVisibility(i);
                this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
                this.r.d.setClickable(false);
                this.r.d.setFocusable(false);
                this.r.d.setFocusableInTouchMode(false);
                this.r.d.setLongClickable(false);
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
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        if (!z2) {
            this.simpleActionBar.setTitle(xd6.M0(2131748018, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(xd6.M0(2131751234, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 3));
        cpa cpaVar = this.simpleActionBar;
        if (!z2) {
            i = 2131751710;
        } else {
            i = 2131745666;
        }
        cpaVar.t(xd6.M0(i, null));
        w76 w76Var = new w76(this, context);
        f2a f2aVar = new f2a(context, w76Var, this.resourceProvider, true);
        this.K = f2aVar;
        f2aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        y81 y81Var = new y81((byte) 4, context, this);
        this.fragmentView = y81Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        v43 v43Var = v43.h;
        layoutTransition.setInterpolator(2, v43Var);
        layoutTransition.setInterpolator(0, v43Var);
        layoutTransition.setInterpolator(4, v43Var);
        layoutTransition.setInterpolator(1, v43Var);
        layoutTransition.setInterpolator(3, v43Var);
        w76Var.setLayoutTransition(layoutTransition);
        w76Var.setOrientation(1);
        w76Var.setPadding(hl.M(12.0f), hl.M(4.0f), hl.M(12.0f), hl.M(91.0f));
        this.K.addView(w76Var);
        oh5 oh5Var = new oh5(context);
        this.y = oh5Var;
        oh5Var.setText(xd6.M0(2131748728, null));
        w76Var.addView(this.y);
        uqa uqaVar = new uqa(context, null);
        this.d = uqaVar;
        w76Var.addView(uqaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(hl.M(22.0f), 0, hl.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(xd6.M0(2131743784, null));
        this.x.setOnClickListener(new yx5(this, context, (byte) 4));
        this.d.setCallback(new s76(this, (byte) 2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i3 = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i3 >= iArr.length) {
                break;
            }
            i3 = se4.g(iArr[i3], i3, 1, arrayList);
        }
        this.d.b(3, null, xd6.G(1, "Hours", new Object[0]), xd6.G(1, "Days", new Object[0]), xd6.G(1, "Weeks", new Object[0]), xd6.M0(2131747925, null));
        w76Var.addView(this.x, rwe.o(-1, 50));
        fpb fpbVar = new fpb(12, this.resourceProvider, context);
        this.E = fpbVar;
        fpbVar.setText(xd6.M0(2131743785, null));
        w76Var.addView(this.E);
        oh5 oh5Var2 = new oh5(context);
        this.F = oh5Var2;
        oh5Var2.setText(xd6.M0(2131748726, null));
        w76Var.addView(this.F);
        uqa uqaVar2 = new uqa(context, null);
        this.c = uqaVar2;
        uqaVar2.setCallback(new s76(this, (byte) 3));
        b0();
        w76Var.addView(this.c);
        x76 x76Var = new x76(context, (byte) 0);
        this.G = x76Var;
        x76Var.setPadding(hl.M(22.0f), 0, hl.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(xd6.M0(2131743267, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new y76(this, (byte) 0));
        w76Var.addView(this.G, rwe.o(-1, 50));
        fpb fpbVar2 = new fpb(12, this.resourceProvider, context);
        this.H = fpbVar2;
        fpbVar2.setText(xd6.M0(2131743268, null));
        w76Var.addView(this.H);
        ef7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (gd2.t0(M0) && !M0.join_request && !M0.join_to_send) {
            z = true;
        } else {
            z = false;
        }
        ?? tobVar = new tob(context);
        this.f = tobVar;
        int i4 = xrb.d6;
        vsb.h(i4, null, tobVar);
        this.f.setTag(Integer.valueOf(i4));
        this.f.f(xd6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new v6((byte) 4, this, z));
        w76Var.addView(this.f, rwe.o(-1, 56));
        fpb fpbVar3 = new fpb(12, this.resourceProvider, context);
        this.h = fpbVar3;
        if (z) {
            this.f.setCheckBoxIcon(2131232532);
            this.h.setText(xd6.M0(2131754166, null));
        } else {
            fpbVar3.setText(xd6.M0(2131754187, null));
        }
        w76Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = ef7.s1(this.currentAccount).N0(j);
            if ((this.e == null && gd2.V(ef7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                tob tobVar2 = new tob(context);
                this.n = tobVar2;
                vsb.h(i4, null, tobVar2);
                this.n.setDrawCheckRipple(true);
                this.n.f(xd6.M0(2131745878, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(2131232532);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new yx5(this, new Runnable[1], (byte) 5));
                w76Var.addView(this.n, rwe.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                vsb.X(this.s, xrb.A6, null);
                if (getConnectionsManager().isTestBackend()) {
                    i2 = 2131745872;
                } else {
                    i2 = 2131745873;
                }
                a86 a86Var = new a86(this, context, xd6.M0(i2, null), this.resourceProvider);
                this.r = a86Var;
                a86Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                vsb.h(i4, getResourceProvider(), this.r);
                a86 a86Var2 = this.r;
                a86Var2.getClass();
                p72 p72Var = new p72(a86Var2, (byte) 1);
                mu3 mu3Var = a86Var2.d;
                mu3Var.setImeOptions(6);
                mu3Var.setOnEditorActionListener(new yx1(p72Var, (byte) 2));
                this.r.addView(this.s, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                a86 a86Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(2131232778).mutate();
                a86Var3.getClass();
                ImageView imageView = new ImageView(a86Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                a86Var3.addView(imageView, rwe.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                mu3 mu3Var2 = a86Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mu3Var2.getLayoutParams();
                layoutParams.leftMargin = hl.M(24.0f);
                mu3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(hl.M(-1.0f));
                imageView.setTranslationX(hl.M(1.0f));
                w76Var.addView(this.r, rwe.o(-1, 48));
                this.r.setVisibility(8);
                fpb fpbVar4 = new fpb(12, this.resourceProvider, context);
                this.w = fpbVar4;
                if (this.e != null) {
                    fpbVar4.setText(xd6.M0(2131745876, null));
                } else {
                    fpbVar4.setText(hl.Y3(xd6.M0(2131745877, null), new v76(this, (byte) 0)));
                }
                w76Var.addView(this.w, rwe.o(-1, -2));
            }
        }
        x76 x76Var2 = new x76(context, (byte) 1);
        this.L = x76Var2;
        x76Var2.addTextChangedListener(new y76(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(xd6.M0(2131748642, null));
        x76 x76Var3 = this.L;
        int i5 = xrb.y6;
        vsb.D(x76Var3, i5, null);
        this.L.setLines(1);
        this.L.setPadding(hl.M(22.0f), 0, hl.M(22.0f), 0);
        this.L.setSingleLine();
        x76 x76Var4 = this.L;
        int i6 = xrb.G6;
        vsb.X(x76Var4, i6, null);
        this.L.setTextSize(1, 16.0f);
        w76Var.addView(this.L, rwe.o(-1, 50));
        fpb fpbVar5 = new fpb(12, this.resourceProvider, context);
        this.M = fpbVar5;
        fpbVar5.setText(xd6.M0(2131748643, null));
        w76Var.addView(this.M);
        if (z2) {
            oqb oqbVar = new oqb(context);
            this.J = oqbVar;
            vsb.h(i4, null, oqbVar);
            this.J.b(xd6.M0(2131745742, null), false);
            vsb.X(this.J.getTextView(), xrb.p7, null);
            this.J.setOnClickListener(new uc5(this, (byte) 18));
            w76Var.addView(this.J);
        }
        y81Var.addView(this.K, rwe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        vsb.h(xrb.a7, getResourceProvider(), frameLayout);
        new vz5(y81Var, false, new bm0((byte) 17));
        y81Var.addView(this.I, rwe.e(-1, -2, 80));
        vsb.h(i4, null, this.y);
        vsb.h(i4, null, this.d);
        vsb.h(i4, null, this.x);
        vsb.h(i4, null, this.F);
        vsb.h(i4, null, this.c);
        vsb.h(i4, null, this.G);
        vsb.h(i4, null, this.L);
        vsb.X(this.G, i6, null);
        vsb.D(this.G, i5, null);
        vsb.X(this.x, i6, null);
        vsb.D(this.x, i5, null);
        this.G.setCursorVisible(false);
        c0(this.e);
        y81Var.setClipChildren(false);
        this.K.setClipChildren(false);
        w76Var.setClipChildren(false);
        return y81Var;
    }

    public final void d0(boolean z) {
        int i;
        int i2;
        int i3;
        oh5 oh5Var = this.F;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        oh5Var.setVisibility(i);
        uqa uqaVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        uqaVar.setVisibility(i2);
        x76 x76Var = this.G;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        x76Var.setVisibility(i3);
        fpb fpbVar = this.H;
        if (z) {
            i4 = 0;
        }
        fpbVar.setVisibility(i4);
    }

    @Override
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override
    public final f2a getScrollViewForSimpleGlass() {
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
