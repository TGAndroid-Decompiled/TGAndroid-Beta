package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class gwc extends e {
    public byte a;
    public ttc b;
    public LinearLayout c;
    public c61 d;
    public ImageView e;
    public ScrollView f;
    public n86 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public gwc() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder a0(String str) {
        char c;
        if (str == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (i3 > 0 && i3 % 4 == 0) {
                int i4 = i3 % 24;
                if (i4 == 0) {
                    c = '\n';
                } else {
                    c = ' ';
                }
                spannableStringBuilder.append(c);
                if (i4 == 0) {
                    i2++;
                }
                i = spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i3));
            if (i3 % 4 == 3) {
                int i5 = i2 + 1;
                if (i2 % 2 == 1) {
                    sl slVar = new sl(false);
                    slVar.b = 191;
                    spannableStringBuilder.setSpan(slVar, i, spannableStringBuilder.length(), 33);
                }
                i = spannableStringBuilder.length();
                i2 = i5;
            }
        }
        return spannableStringBuilder;
    }

    public final void Z(Context context) {
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((eyc) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            eyc eycVar = new eyc(i3, this.resourceProvider, context, z);
            eycVar.setOnTextChangedListener(new ewc(this, (byte) 1));
            eycVar.setOnPasteListener(new fwc(this, i3, (byte) 0));
            eycVar.setOnNextListener(new qsc(this, i3, eycVar, (byte) 3));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(eycVar, dve.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(eycVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((eyc) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void b0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                d41.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.x())) {
                new d55(this.currentAccount, getParentActivity(), str).C();
            }
            hm.d3(new xmc(this, eVar, (byte) 23), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = nd6.M0(2131742701, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131742700, null);
        b10.u(null, 2131742681, alertDialog$Builder, null);
    }

    public final void c0() {
        byte[] bArr;
        String str;
        FrameLayout frameLayout;
        byte[] bytes;
        if (this.d.R) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((eyc) obj).getWord().toLowerCase().trim());
        }
        int max = Math.max(0, arrayList.size() - 1);
        ArrayList arrayList3 = new ArrayList();
        try {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                arrayList3.add(((String) obj2).getBytes(StandardCharsets.UTF_8));
                long length = max + bytes.length;
                max = (int) length;
                if (length != max) {
                    throw new ArithmeticException();
                }
            }
            byte[] bArr2 = new byte[max];
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                if (i4 > 0) {
                    bArr2[i3] = 32;
                    i3++;
                }
                byte[] bArr3 = (byte[]) arrayList3.get(i4);
                System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
                i3 += bArr3.length;
            }
            v45 v45Var = new v45(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(v45Var);
                    } catch (Exception e) {
                        fd4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = nd6.M0(2131742701, null);
                        ieVar.U = nd6.M0(2131742700, null);
                        alertDialog$Builder.j(nd6.M0(2131742681, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(v45Var);
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            asb.X(textView, brb.G6, this.resourceProvider);
                            textView.setText(a0(str));
                            textView.setPadding(hm.L(10.0f), hm.L(12.0f), hm.L(10.0f), hm.L(12.0f));
                            textView.setTypeface(hm.n1("fonts/rmono.ttf"));
                            int L = hm.L(10.0f);
                            int i5 = brb.a7;
                            ShapeDrawable b0 = brb.b0(L, brb.v0(i5, this.resourceProvider));
                            wrb M = asb.M(i5);
                            wqb wqbVar = this.resourceProvider;
                            textView.setBackground(b0);
                            asb.j(textView, b0, M, null, wqbVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, dve.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ie ieVar2 = alertDialog$Builder2.a;
                        ieVar2.S = nd6.M0(2131742556, null);
                        ieVar2.U = nd6.M0(2131742555, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(nd6.M0(2131747526, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c C = c.C(this.currentAccount);
                        C.c.q(aec.h(this.currentAccount).e(), bArr, v45Var, new xt9(this, C, (byte) 22));
                    }
                } else {
                    this.d.setLoading(true);
                    c C2 = c.C(this.currentAccount);
                    e eVar = null;
                    String x = C2.x();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    C2.H(false, true, v45Var, new kv0((Object) this, x, (Object) C2, (Object) eVar, (byte) 22));
                }
                v45Var.close();
            } catch (Throwable th) {
                try {
                    v45Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } finally {
            int size3 = arrayList3.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList3.get(i6);
                i6++;
                Arrays.fill((byte[]) obj3, (byte) 0);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        rpa rpaVar = new rpa(context, null);
        this.fragmentView = rpaVar;
        asb.h(brb.d6, this.resourceProvider, rpaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, hm.L(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new pl1(this, (byte) 9));
        ((FrameLayout) this.fragmentView).addView(scrollView, dve.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(36.0f), 0, hm.L(36.0f), hm.L(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, dve.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = brb.G6;
        asb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231245);
        ImageView imageView3 = this.e;
        int i3 = brb.i6;
        asb.R(imageView3, brb.f0(brb.v0(i3, this.resourceProvider), 3, -1), null, asb.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final gwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gwc gwcVar = this.b;
                switch (b) {
                    case 0:
                        gwcVar.finishFragment();
                        return;
                    default:
                        gwcVar.c0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, dve.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context);
        df0Var.setAspectFit(true);
        df0Var.getImageReceiver().d = hm.t0();
        iu6.d0(hm.t0()).f2(df0Var, "RestrictedEmoji", "📝", "100_100");
        df0Var.getImageReceiver().N(1);
        linearLayout.addView(df0Var, dve.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        asb.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742623;
        } else {
            i = 2131742713;
        }
        textView.setText(nd6.M0(i, null));
        linearLayout.addView(textView, dve.t(-1, -2, 1, 32, 0, 32, 10));
        n86 n86Var = new n86(context, null);
        this.h = n86Var;
        n86Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        asb.X(this.h, brb.z6, this.resourceProvider);
        asb.G(this.h, brb.Xc, this.resourceProvider);
        byte[] bArr = this.s;
        n86 n86Var2 = this.h;
        if (bArr != null) {
            n86Var2.setText(hm.N2(nd6.M0(2131742744, null), -1, 0, new ewc(this, (byte) 0), null));
        } else {
            n86Var2.setText(nd6.V(null, null, 2131742709, 12));
        }
        linearLayout.addView(this.h, dve.t(-1, -2, 1, 32, 0, 32, 8));
        ttc ttcVar = new ttc(context, new CharSequence[]{nd6.G(12, "WalletPhraseWords", new Object[0]), nd6.G(24, "WalletPhraseWords", new Object[0])}, new kk9(this, (byte) 28), this.resourceProvider);
        this.b = ttcVar;
        ttcVar.e = true;
        ttcVar.updateColors();
        this.b.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, dve.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, dve.t(-1, -2, 1, 0, 16, 0, 0));
        c61 c61Var = new c61(this.resourceProvider, context, true);
        this.d = c61Var;
        c61Var.f();
        this.d.setText(nd6.M0(2131742712, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final gwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gwc gwcVar = this.b;
                switch (b) {
                    case 0:
                        gwcVar.finishFragment();
                        return;
                    default:
                        gwcVar.c0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, dve.t(-1, 48, 1, 0, 24, 0, 0));
        Z(context);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((eyc) obj).getWord().isEmpty()) {
                    break;
                }
            } else {
                z = true;
                break;
            }
        }
        this.d.setEnabled(z);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams;
        ScrollView scrollView = this.f;
        if (scrollView != null) {
            scrollView.setPadding(i, hm.L(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = hm.L(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final t5d onInsetsInternal(View view, t5d t5dVar) {
        this.n = t5dVar.a.f(8).d;
        return super.onInsetsInternal(view, t5dVar);
    }
}
