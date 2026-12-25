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
public final class hfd extends e {
    public byte a;
    public scd b;
    public LinearLayout c;
    public d81 d;
    public ImageView e;
    public ScrollView f;
    public tj6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public hfd() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder h0(String str) {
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
                    nm nmVar = new nm(false);
                    nmVar.b = 191;
                    spannableStringBuilder.setSpan(nmVar, i, spannableStringBuilder.length(), 33);
                }
                i = spannableStringBuilder.length();
                i2 = i5;
            }
        }
        return spannableStringBuilder;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        j5b j5bVar = new j5b(context, null);
        this.fragmentView = j5bVar;
        f8c.h(d7c.X5, this.resourceProvider, j5bVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, cn.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new tn1(this, (byte) 15));
        ((FrameLayout) this.fragmentView).addView(scrollView, eff.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, eff.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = d7c.A6;
        f8c.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231250);
        ImageView imageView3 = this.e;
        int i3 = d7c.c6;
        f8c.R(imageView3, d7c.d0(d7c.u0(i3, this.resourceProvider), 3, -1), null, f8c.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final hfd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hfd hfdVar = this.b;
                switch (b) {
                    case 0:
                        hfdVar.finishFragment();
                        return;
                    default:
                        hfdVar.j0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, eff.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setAspectFit(true);
        yg0Var.getImageReceiver().d = cn.u0();
        i57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        yg0Var.getImageReceiver().M(1);
        linearLayout.addView(yg0Var, eff.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        f8c.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742446;
        } else {
            i = 2131742537;
        }
        textView.setText(uo6.M0(i, null));
        linearLayout.addView(textView, eff.t(-1, -2, 1, 32, 0, 32, 10));
        tj6 tj6Var = new tj6(context, null);
        this.h = tj6Var;
        tj6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        f8c.X(this.h, d7c.t6, this.resourceProvider);
        f8c.G(this.h, d7c.Rc, this.resourceProvider);
        byte[] bArr = this.s;
        tj6 tj6Var2 = this.h;
        if (bArr != null) {
            tj6Var2.setText(cn.R2(uo6.M0(2131742568, null), -1, 0, new ffd(this, (byte) 0), null));
        } else {
            tj6Var2.setText(uo6.V(null, null, 2131742533, 12));
        }
        linearLayout.addView(this.h, eff.t(-1, -2, 1, 32, 0, 32, 8));
        scd scdVar = new scd(context, new CharSequence[]{uo6.G(12, "WalletPhraseWords", new Object[0]), uo6.G(24, "WalletPhraseWords", new Object[0])}, new p9d(this, (byte) 2), this.resourceProvider);
        this.b = scdVar;
        scdVar.e = true;
        scdVar.updateColors();
        this.b.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, eff.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, eff.t(-1, -2, 1, 0, 16, 0, 0));
        d81 d81Var = new d81(this.resourceProvider, context, true);
        this.d = d81Var;
        d81Var.f();
        this.d.setText(uo6.M0(2131742536, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final hfd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hfd hfdVar = this.b;
                switch (b) {
                    case 0:
                        hfdVar.finishFragment();
                        return;
                    default:
                        hfdVar.j0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, eff.t(-1, 48, 1, 0, 24, 0, 0));
        g0(context);
        k0();
        return this.fragmentView;
    }

    public final void g0(Context context) {
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((nhd) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            nhd nhdVar = new nhd(i3, this.resourceProvider, context, z);
            nhdVar.setOnTextChangedListener(new ffd(this, (byte) 1));
            nhdVar.setOnPasteListener(new twc(this, i3, (byte) 6));
            nhdVar.setOnNextListener(new vcc(this, i3, nhdVar, (byte) 8));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(nhdVar, eff.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(nhdVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((nhd) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void i0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                b61.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.A())) {
                new lf5(this.currentAccount, getParentActivity(), str).C();
            }
            cn.h3(new l9d(this, eVar, (byte) 19), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = uo6.M0(2131742525, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131742524, null);
        y50.v(null, 2131742505, alertDialog$Builder, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        byte[] bArr;
        String str;
        FrameLayout frameLayout;
        byte[] bytes;
        if (this.d.U) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((nhd) obj).getWord().toLowerCase().trim());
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
            ue5 ue5Var = new ue5(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(ue5Var);
                    } catch (Exception e) {
                        rk4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = uo6.M0(2131742525, null);
                        efVar.X = uo6.M0(2131742524, null);
                        alertDialog$Builder.j(uo6.M0(2131742505, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(ue5Var);
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            f8c.X(textView, d7c.A6, this.resourceProvider);
                            textView.setText(h0(str));
                            textView.setPadding(cn.M(10.0f), cn.M(12.0f), cn.M(10.0f), cn.M(12.0f));
                            textView.setTypeface(cn.r1("fonts/rmono.ttf"));
                            int M = cn.M(10.0f);
                            int i5 = d7c.U6;
                            ShapeDrawable Z = d7c.Z(M, d7c.u0(i5, this.resourceProvider));
                            b8c M2 = f8c.M(i5);
                            z6c z6cVar = this.resourceProvider;
                            textView.setBackground(Z);
                            f8c.j(textView, Z, M2, null, z6cVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, eff.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = uo6.M0(2131742303, null);
                        efVar2.X = uo6.M0(2131742302, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c F = c.F(this.currentAccount);
                        F.c.q(yuc.h(this.currentAccount).e(), bArr, ue5Var, new gfd(this, F, (byte) 0));
                    }
                } else {
                    this.d.setLoading(true);
                    c F2 = c.F(this.currentAccount);
                    e eVar = null;
                    String A = F2.A();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    F2.M(false, true, ue5Var, new fx0((Object) this, A, (Object) F2, (Object) eVar, (byte) 25));
                }
                ue5Var.close();
            } catch (Throwable th) {
                try {
                    ue5Var.close();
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

    public final void k0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((nhd) obj).getWord().isEmpty()) {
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
    public final void onInsets(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams;
        ScrollView scrollView = this.f;
        if (scrollView != null) {
            scrollView.setPadding(i, cn.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = cn.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final ipd onInsetsInternal(View view, ipd ipdVar) {
        this.n = ipdVar.a.f(8).d;
        return super.onInsetsInternal(view, ipdVar);
    }
}
