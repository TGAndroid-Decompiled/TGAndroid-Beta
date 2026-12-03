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
public final class s96 extends e {
    public frb E;
    public fj5 F;
    public n96 G;
    public frb H;
    public FrameLayout I;
    public nsb J;
    public x3a K;
    public n96 L;
    public frb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public r96 T;
    public pd U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public rsa c;
    public rsa d;
    public TLRPC.TL_chatInviteExported e;
    public p96 f;
    public frb h;
    public tqb n;
    public q96 r;
    public TextView s;
    public frb w;
    public TextView x;
    public fj5 y;

    public s96(int i, long j) {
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
        this.x.setText(of6.s(j, false));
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
            i2 = ig4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = of6.M0(2131747920, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = of6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = of6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = of6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = of6.M0(2131748274, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = of6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = of6.D0().B0().format(1000 * j);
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
            i3 = ig4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = of6.M0(2131747920, null);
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
                i = ig4.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", of6.M0(2131747920, null));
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
            this.simpleActionBar.setTitle(of6.M0(2131748015, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(of6.M0(2131751234, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 2));
        ara araVar = this.simpleActionBar;
        if (!z2) {
            i = 2131751710;
        } else {
            i = 2131745661;
        }
        araVar.B(1, of6.M0(i, null), null, null);
        m96 m96Var = new m96(this, context);
        x3a x3aVar = new x3a(context, m96Var, this.resourceProvider, true);
        this.K = x3aVar;
        x3aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        w91 w91Var = new w91((byte) 4, context, this);
        this.fragmentView = w91Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        j63 j63Var = j63.h;
        layoutTransition.setInterpolator(2, j63Var);
        layoutTransition.setInterpolator(0, j63Var);
        layoutTransition.setInterpolator(4, j63Var);
        layoutTransition.setInterpolator(1, j63Var);
        layoutTransition.setInterpolator(3, j63Var);
        m96Var.setLayoutTransition(layoutTransition);
        m96Var.setOrientation(1);
        m96Var.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), ol.M(91.0f));
        this.K.addView(m96Var);
        fj5 fj5Var = new fj5(context);
        this.y = fj5Var;
        fj5Var.setText(of6.M0(2131748725, null));
        m96Var.addView(this.y);
        rsa rsaVar = new rsa(context, null);
        this.d = rsaVar;
        m96Var.addView(rsaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(of6.M0(2131743778, null));
        this.x.setOnClickListener(new qz5(this, context, (byte) 4));
        this.d.setCallback(new i96(this, (byte) 2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i3 = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i3 >= iArr.length) {
                break;
            }
            i3 = ig4.g(iArr[i3], i3, 1, arrayList);
        }
        this.d.b(3, null, of6.G(1, "Hours", new Object[0]), of6.G(1, "Days", new Object[0]), of6.G(1, "Weeks", new Object[0]), of6.M0(2131747920, null));
        m96Var.addView(this.x, sye.o(-1, 50));
        frb frbVar = new frb(12, this.resourceProvider, context);
        this.E = frbVar;
        frbVar.setText(of6.M0(2131743779, null));
        m96Var.addView(this.E);
        fj5 fj5Var2 = new fj5(context);
        this.F = fj5Var2;
        fj5Var2.setText(of6.M0(2131748723, null));
        m96Var.addView(this.F);
        rsa rsaVar2 = new rsa(context, null);
        this.c = rsaVar2;
        rsaVar2.setCallback(new i96(this, (byte) 3));
        c0();
        m96Var.addView(this.c);
        n96 n96Var = new n96(context, (byte) 0);
        this.G = n96Var;
        n96Var.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(of6.M0(2131743261, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new o96(this, (byte) 0));
        m96Var.addView(this.G, sye.o(-1, 50));
        frb frbVar2 = new frb(12, this.resourceProvider, context);
        this.H = frbVar2;
        frbVar2.setText(of6.M0(2131743262, null));
        m96Var.addView(this.H);
        yg7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ne2.t0(M0) && !M0.join_request && !M0.join_to_send) {
            z = true;
        } else {
            z = false;
        }
        ?? tqbVar = new tqb(context);
        this.f = tqbVar;
        int i4 = wtb.d6;
        uub.h(i4, null, tqbVar);
        this.f.setTag(Integer.valueOf(i4));
        this.f.f(of6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new v6((byte) 4, this, z));
        m96Var.addView(this.f, sye.o(-1, 56));
        frb frbVar3 = new frb(12, this.resourceProvider, context);
        this.h = frbVar3;
        if (z) {
            this.f.setCheckBoxIcon(2131232533);
            this.h.setText(of6.M0(2131754166, null));
        } else {
            frbVar3.setText(of6.M0(2131754187, null));
        }
        m96Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = yg7.s1(this.currentAccount).N0(j);
            if ((this.e == null && ne2.V(yg7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                tqb tqbVar2 = new tqb(context);
                this.n = tqbVar2;
                uub.h(i4, null, tqbVar2);
                this.n.setDrawCheckRipple(true);
                this.n.f(of6.M0(2131745873, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(2131232533);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new qz5(this, new Runnable[1], (byte) 5));
                m96Var.addView(this.n, sye.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                uub.X(this.s, wtb.A6, null);
                if (getConnectionsManager().isTestBackend()) {
                    i2 = 2131745867;
                } else {
                    i2 = 2131745868;
                }
                q96 q96Var = new q96(this, context, of6.M0(i2, null), this.resourceProvider);
                this.r = q96Var;
                q96Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                uub.h(i4, getResourceProvider(), this.r);
                q96 q96Var2 = this.r;
                q96Var2.getClass();
                x82 x82Var = new x82(q96Var2, (byte) 1);
                aw3 aw3Var = q96Var2.d;
                aw3Var.setImeOptions(6);
                aw3Var.setOnEditorActionListener(new xy1(x82Var, (byte) 2));
                this.r.addView(this.s, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                q96 q96Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(2131232779).mutate();
                q96Var3.getClass();
                ImageView imageView = new ImageView(q96Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                q96Var3.addView(imageView, sye.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                aw3 aw3Var2 = q96Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aw3Var2.getLayoutParams();
                layoutParams.leftMargin = ol.M(24.0f);
                aw3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(ol.M(-1.0f));
                imageView.setTranslationX(ol.M(1.0f));
                m96Var.addView(this.r, sye.o(-1, 48));
                this.r.setVisibility(8);
                frb frbVar4 = new frb(12, this.resourceProvider, context);
                this.w = frbVar4;
                if (this.e != null) {
                    frbVar4.setText(of6.M0(2131745871, null));
                } else {
                    frbVar4.setText(ol.Y3(of6.M0(2131745872, null), new l96(this, (byte) 0)));
                }
                m96Var.addView(this.w, sye.o(-1, -2));
            }
        }
        n96 n96Var2 = new n96(context, (byte) 1);
        this.L = n96Var2;
        n96Var2.addTextChangedListener(new o96(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(of6.M0(2131748639, null));
        n96 n96Var3 = this.L;
        int i5 = wtb.y6;
        uub.D(n96Var3, i5, null);
        this.L.setLines(1);
        this.L.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        this.L.setSingleLine();
        n96 n96Var4 = this.L;
        int i6 = wtb.G6;
        uub.X(n96Var4, i6, null);
        this.L.setTextSize(1, 16.0f);
        m96Var.addView(this.L, sye.o(-1, 50));
        frb frbVar5 = new frb(12, this.resourceProvider, context);
        this.M = frbVar5;
        frbVar5.setText(of6.M0(2131748640, null));
        m96Var.addView(this.M);
        if (z2) {
            nsb nsbVar = new nsb(context);
            this.J = nsbVar;
            uub.h(i4, null, nsbVar);
            this.J.b(of6.M0(2131745737, null), false);
            uub.X(this.J.getTextView(), wtb.p7, null);
            this.J.setOnClickListener(new me5(this, (byte) 18));
            m96Var.addView(this.J);
        }
        w91Var.addView(this.K, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        uub.h(wtb.a7, getResourceProvider(), frameLayout);
        new m16(w91Var, false, new ym0((byte) 17));
        w91Var.addView(this.I, sye.e(-1, -2, 80));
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
        w91Var.setClipChildren(false);
        this.K.setClipChildren(false);
        m96Var.setClipChildren(false);
        return w91Var;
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
            p96 p96Var = this.f;
            if (p96Var != null) {
                uub.h(wtb.d6, null, p96Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            e0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                sx3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
                this.L.setText(spannableStringBuilder);
            }
            tqb tqbVar = this.n;
            if (tqbVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                tqbVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                p96 p96Var2 = this.f;
                if (p96Var2 != null) {
                    p96Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232533);
                }
                frb frbVar = this.h;
                if (frbVar != null) {
                    frbVar.setText(of6.M0(2131754186, null));
                }
            }
            q96 q96Var = this.r;
            if (q96Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                q96Var.setVisibility(i);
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
        fj5 fj5Var = this.F;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        fj5Var.setVisibility(i);
        rsa rsaVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        rsaVar.setVisibility(i2);
        n96 n96Var = this.G;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        n96Var.setVisibility(i3);
        frb frbVar = this.H;
        if (z) {
            i4 = 0;
        }
        frbVar.setVisibility(i4);
    }

    @Override
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override
    public final x3a getScrollViewForSimpleGlass() {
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
