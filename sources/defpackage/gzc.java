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
public final class gzc extends e {
    public byte a;
    public swc b;
    public LinearLayout c;
    public a61 d;
    public ImageView e;
    public ScrollView f;
    public ma6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public gzc() {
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
                    zk zkVar = new zk(false);
                    zkVar.b = 191;
                    spannableStringBuilder.setSpan(zkVar, i, spannableStringBuilder.length(), 33);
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
            arrayList.add(((k1d) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            k1d k1dVar = new k1d(i3, this.resourceProvider, context, z);
            k1dVar.setOnTextChangedListener(new fzc(this, (byte) 1));
            k1dVar.setOnPasteListener(new zwc(this, i3, (byte) 2));
            k1dVar.setOnNextListener(new ihc(this, i3, k1dVar, (byte) 4));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(k1dVar, sye.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(k1dVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((k1d) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void b0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                b41.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.y())) {
                new c75(this.currentAccount, getParentActivity(), str).C();
            }
            ol.e3(new imc(this, eVar, (byte) 27), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = of6.M0(2131742719, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131742718, null);
        z00.u(null, 2131742699, alertDialog$Builder, null);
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
            arrayList.add(((k1d) obj).getWord().toLowerCase().trim());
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
            l65 l65Var = new l65(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(l65Var);
                    } catch (Exception e) {
                        ue4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = of6.M0(2131742719, null);
                        pdVar.U = of6.M0(2131742718, null);
                        alertDialog$Builder.j(of6.M0(2131742699, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(l65Var);
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            uub.X(textView, wtb.G6, this.resourceProvider);
                            textView.setText(a0(str));
                            textView.setPadding(ol.M(10.0f), ol.M(12.0f), ol.M(10.0f), ol.M(12.0f));
                            textView.setTypeface(ol.o1("fonts/rmono.ttf"));
                            int M = ol.M(10.0f);
                            int i5 = wtb.a7;
                            ShapeDrawable b0 = wtb.b0(M, wtb.v0(i5, this.resourceProvider));
                            qub M2 = uub.M(i5);
                            rtb rtbVar = this.resourceProvider;
                            textView.setBackground(b0);
                            uub.j(textView, b0, M2, null, rtbVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, sye.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        pd pdVar2 = alertDialog$Builder2.a;
                        pdVar2.S = of6.M0(2131742501, null);
                        pdVar2.U = of6.M0(2131742500, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(of6.M0(2131747545, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c D = c.D(this.currentAccount);
                        D.c.q(xgc.h(this.currentAccount).e(), bArr, l65Var, new ow9(this, D, (byte) 22));
                    }
                } else {
                    this.d.setLoading(true);
                    c D2 = c.D(this.currentAccount);
                    e eVar = null;
                    String y = D2.y();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    D2.K(false, true, l65Var, new iv0((Object) this, y, (Object) D2, (Object) eVar, (byte) 22));
                }
                l65Var.close();
            } catch (Throwable th) {
                try {
                    l65Var.close();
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
        osa osaVar = new osa(context, null);
        this.fragmentView = osaVar;
        uub.h(wtb.d6, this.resourceProvider, osaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, ol.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new ql1(this, (byte) 11));
        ((FrameLayout) this.fragmentView).addView(scrollView, sye.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(36.0f), 0, ol.M(36.0f), ol.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, sye.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = wtb.G6;
        uub.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231247);
        ImageView imageView3 = this.e;
        int i3 = wtb.i6;
        uub.R(imageView3, wtb.f0(wtb.v0(i3, this.resourceProvider), 3, -1), null, uub.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final gzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gzc gzcVar = this.b;
                switch (b) {
                    case 0:
                        gzcVar.finishFragment();
                        return;
                    default:
                        gzcVar.c0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, sye.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        af0 af0Var = new af0(context);
        af0Var.setAspectFit(true);
        af0Var.getImageReceiver().d = ol.u0();
        gw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        af0Var.getImageReceiver().N(1);
        linearLayout.addView(af0Var, sye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        uub.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742641;
        } else {
            i = 2131742731;
        }
        textView.setText(of6.M0(i, null));
        linearLayout.addView(textView, sye.t(-1, -2, 1, 32, 0, 32, 10));
        ma6 ma6Var = new ma6(context, null);
        this.h = ma6Var;
        ma6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        uub.X(this.h, wtb.z6, this.resourceProvider);
        uub.G(this.h, wtb.Xc, this.resourceProvider);
        byte[] bArr = this.s;
        ma6 ma6Var2 = this.h;
        if (bArr != null) {
            ma6Var2.setText(ol.O2(of6.M0(2131742762, null), -1, 0, new fzc(this, (byte) 0), null));
        } else {
            ma6Var2.setText(of6.V(null, null, 2131742727, 12));
        }
        linearLayout.addView(this.h, sye.t(-1, -2, 1, 32, 0, 32, 8));
        swc swcVar = new swc(context, new CharSequence[]{of6.G(12, "WalletPhraseWords", new Object[0]), of6.G(24, "WalletPhraseWords", new Object[0])}, new an9(this, (byte) 28), this.resourceProvider);
        this.b = swcVar;
        swcVar.e = true;
        swcVar.updateColors();
        this.b.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, sye.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, sye.t(-1, -2, 1, 0, 16, 0, 0));
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.d = a61Var;
        a61Var.f();
        this.d.setText(of6.M0(2131742730, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final gzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gzc gzcVar = this.b;
                switch (b) {
                    case 0:
                        gzcVar.finishFragment();
                        return;
                    default:
                        gzcVar.c0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, sye.t(-1, 48, 1, 0, 24, 0, 0));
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
                if (((k1d) obj).getWord().isEmpty()) {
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
            scrollView.setPadding(i, ol.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = ol.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final d9d onInsetsInternal(View view, d9d d9dVar) {
        this.n = d9dVar.a.f(8).d;
        return super.onInsetsInternal(view, d9dVar);
    }
}
