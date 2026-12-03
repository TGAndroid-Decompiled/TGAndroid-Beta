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
public final class u96 extends e {
    public grb E;
    public hj5 F;
    public p96 G;
    public grb H;
    public FrameLayout I;
    public osb J;
    public y3a K;
    public p96 L;
    public grb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public t96 T;
    public qd U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public ssa c;
    public ssa d;
    public TLRPC.TL_chatInviteExported e;
    public r96 f;
    public grb h;
    public uqb n;
    public s96 r;
    public TextView s;
    public grb w;
    public TextView x;
    public hj5 y;

    public u96(int i, long j) {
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
        this.x.setText(qf6.s(j, false));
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
            i2 = en4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = qf6.M0(2131747920, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = qf6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = qf6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = qf6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = qf6.M0(2131748274, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = qf6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = qf6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.Hi));
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.L6));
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
            i3 = en4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = qf6.M0(2131747920, null);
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
                i = en4.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", qf6.M0(2131747920, null));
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
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        if (!z2) {
            this.simpleActionBar.setTitle(qf6.M0(2131748015, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(qf6.M0(2131751234, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 2));
        bra braVar = this.simpleActionBar;
        if (!z2) {
            i = 2131751710;
        } else {
            i = 2131745659;
        }
        braVar.B(1, qf6.M0(i, null), null, null);
        o96 o96Var = new o96(this, context);
        y3a y3aVar = new y3a(context, o96Var, this.resourceProvider, true);
        this.K = y3aVar;
        y3aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        x91 x91Var = new x91((byte) 4, context, this);
        this.fragmentView = x91Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        k63 k63Var = k63.h;
        layoutTransition.setInterpolator(2, k63Var);
        layoutTransition.setInterpolator(0, k63Var);
        layoutTransition.setInterpolator(4, k63Var);
        layoutTransition.setInterpolator(1, k63Var);
        layoutTransition.setInterpolator(3, k63Var);
        o96Var.setLayoutTransition(layoutTransition);
        o96Var.setOrientation(1);
        o96Var.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), pl.M(91.0f));
        this.K.addView(o96Var);
        hj5 hj5Var = new hj5(context);
        this.y = hj5Var;
        hj5Var.setText(qf6.M0(2131748725, null));
        o96Var.addView(this.y);
        ssa ssaVar = new ssa(context, null);
        this.d = ssaVar;
        o96Var.addView(ssaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(qf6.M0(2131743776, null));
        this.x.setOnClickListener(new sz5(this, context, (byte) 4));
        this.d.setCallback(new k96(this, (byte) 2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i3 = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i3 >= iArr.length) {
                break;
            }
            i3 = en4.g(iArr[i3], i3, 1, arrayList);
        }
        this.d.b(3, null, qf6.G(1, "Hours", new Object[0]), qf6.G(1, "Days", new Object[0]), qf6.G(1, "Weeks", new Object[0]), qf6.M0(2131747920, null));
        o96Var.addView(this.x, sye.o(-1, 50));
        grb grbVar = new grb(12, this.resourceProvider, context);
        this.E = grbVar;
        grbVar.setText(qf6.M0(2131743777, null));
        o96Var.addView(this.E);
        hj5 hj5Var2 = new hj5(context);
        this.F = hj5Var2;
        hj5Var2.setText(qf6.M0(2131748723, null));
        o96Var.addView(this.F);
        ssa ssaVar2 = new ssa(context, null);
        this.c = ssaVar2;
        ssaVar2.setCallback(new k96(this, (byte) 3));
        c0();
        o96Var.addView(this.c);
        p96 p96Var = new p96(context, (byte) 0);
        this.G = p96Var;
        p96Var.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(qf6.M0(2131743259, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new q96(this, (byte) 0));
        o96Var.addView(this.G, sye.o(-1, 50));
        grb grbVar2 = new grb(12, this.resourceProvider, context);
        this.H = grbVar2;
        grbVar2.setText(qf6.M0(2131743260, null));
        o96Var.addView(this.H);
        ah7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (oe2.t0(M0) && !M0.join_request && !M0.join_to_send) {
            z = true;
        } else {
            z = false;
        }
        ?? uqbVar = new uqb(context);
        this.f = uqbVar;
        int i4 = wtb.d6;
        uub.h(i4, null, uqbVar);
        this.f.setTag(Integer.valueOf(i4));
        this.f.f(qf6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new v6((byte) 4, this, z));
        o96Var.addView(this.f, sye.o(-1, 56));
        grb grbVar3 = new grb(12, this.resourceProvider, context);
        this.h = grbVar3;
        if (z) {
            this.f.setCheckBoxIcon(2131232533);
            this.h.setText(qf6.M0(2131754166, null));
        } else {
            grbVar3.setText(qf6.M0(2131754187, null));
        }
        o96Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = ah7.s1(this.currentAccount).N0(j);
            if ((this.e == null && oe2.V(ah7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                uqb uqbVar2 = new uqb(context);
                this.n = uqbVar2;
                uub.h(i4, null, uqbVar2);
                this.n.setDrawCheckRipple(true);
                this.n.f(qf6.M0(2131745871, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(2131232533);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new sz5(this, new Runnable[1], (byte) 5));
                o96Var.addView(this.n, sye.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                uub.X(this.s, wtb.A6, null);
                if (getConnectionsManager().isTestBackend()) {
                    i2 = 2131745865;
                } else {
                    i2 = 2131745866;
                }
                s96 s96Var = new s96(this, context, qf6.M0(i2, null), this.resourceProvider);
                this.r = s96Var;
                s96Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                uub.h(i4, getResourceProvider(), this.r);
                s96 s96Var2 = this.r;
                s96Var2.getClass();
                y82 y82Var = new y82(s96Var2, (byte) 1);
                bw3 bw3Var = s96Var2.d;
                bw3Var.setImeOptions(6);
                bw3Var.setOnEditorActionListener(new yy1(y82Var, (byte) 2));
                this.r.addView(this.s, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                s96 s96Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(2131232779).mutate();
                s96Var3.getClass();
                ImageView imageView = new ImageView(s96Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                s96Var3.addView(imageView, sye.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                bw3 bw3Var2 = s96Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bw3Var2.getLayoutParams();
                layoutParams.leftMargin = pl.M(24.0f);
                bw3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(pl.M(-1.0f));
                imageView.setTranslationX(pl.M(1.0f));
                o96Var.addView(this.r, sye.o(-1, 48));
                this.r.setVisibility(8);
                grb grbVar4 = new grb(12, this.resourceProvider, context);
                this.w = grbVar4;
                if (this.e != null) {
                    grbVar4.setText(qf6.M0(2131745869, null));
                } else {
                    grbVar4.setText(pl.Z3(qf6.M0(2131745870, null), new n96(this, (byte) 0)));
                }
                o96Var.addView(this.w, sye.o(-1, -2));
            }
        }
        p96 p96Var2 = new p96(context, (byte) 1);
        this.L = p96Var2;
        p96Var2.addTextChangedListener(new q96(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(qf6.M0(2131748639, null));
        p96 p96Var3 = this.L;
        int i5 = wtb.y6;
        uub.D(p96Var3, i5, null);
        this.L.setLines(1);
        this.L.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        this.L.setSingleLine();
        p96 p96Var4 = this.L;
        int i6 = wtb.G6;
        uub.X(p96Var4, i6, null);
        this.L.setTextSize(1, 16.0f);
        o96Var.addView(this.L, sye.o(-1, 50));
        grb grbVar5 = new grb(12, this.resourceProvider, context);
        this.M = grbVar5;
        grbVar5.setText(qf6.M0(2131748640, null));
        o96Var.addView(this.M);
        if (z2) {
            osb osbVar = new osb(context);
            this.J = osbVar;
            uub.h(i4, null, osbVar);
            this.J.b(qf6.M0(2131745735, null), false);
            uub.X(this.J.getTextView(), wtb.p7, null);
            this.J.setOnClickListener(new oe5(this, (byte) 18));
            o96Var.addView(this.J);
        }
        x91Var.addView(this.K, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        uub.h(wtb.a7, getResourceProvider(), frameLayout);
        new o16(x91Var, false, new zm0((byte) 17));
        x91Var.addView(this.I, sye.e(-1, -2, 80));
        uub.h(i4, null, this.y);
        uub.h(i4, null, this.d);
        uub.h(i4, null, this.x);
        uub.h(i4, null, this.F);
        uub.h(i4, null, this.c);
        uub.h(i4, null, this.G);
        uub.h(i4, null, this.L);
        uub.X(this.G, i6, null);
        uub.D(this.G, i5, null);
        uub.X(this.x, i6, null);
        uub.D(this.x, i5, null);
        this.G.setCursorVisible(false);
        d0(this.e);
        x91Var.setClipChildren(false);
        this.K.setClipChildren(false);
        o96Var.setClipChildren(false);
        return x91Var;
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
            r96 r96Var = this.f;
            if (r96Var != null) {
                uub.h(wtb.d6, null, r96Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            e0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                tx3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
                this.L.setText(spannableStringBuilder);
            }
            uqb uqbVar = this.n;
            if (uqbVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                uqbVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                r96 r96Var2 = this.f;
                if (r96Var2 != null) {
                    r96Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232533);
                }
                grb grbVar = this.h;
                if (grbVar != null) {
                    grbVar.setText(qf6.M0(2131754186, null));
                }
            }
            s96 s96Var = this.r;
            if (s96Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                s96Var.setVisibility(i);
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
        hj5 hj5Var = this.F;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        hj5Var.setVisibility(i);
        ssa ssaVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        ssaVar.setVisibility(i2);
        p96 p96Var = this.G;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        p96Var.setVisibility(i3);
        grb grbVar = this.H;
        if (z) {
            i4 = 0;
        }
        grbVar.setVisibility(i4);
    }

    @Override
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override
    public final y3a getScrollViewForSimpleGlass() {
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
