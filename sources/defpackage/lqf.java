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
public final class lqf extends e {
    public byte a;
    public wnf b;
    public LinearLayout c;
    public v61 d;
    public ImageView e;
    public ScrollView f;
    public kd6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public lqf() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder i0(String str) {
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
                    yl ylVar = new yl(false);
                    ylVar.b = 191;
                    spannableStringBuilder.setSpan(ylVar, i, spannableStringBuilder.length(), 33);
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
        zua zuaVar = new zua(context, null);
        this.fragmentView = zuaVar;
        cke.h(aje.X5, this.resourceProvider, zuaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, nm.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new em1(this, (byte) 15));
        ((FrameLayout) this.fragmentView).addView(scrollView, nqh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, nqh.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = aje.A6;
        cke.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231250);
        ImageView imageView3 = this.e;
        int i3 = aje.c6;
        cke.R(imageView3, aje.d0(aje.u0(i3, this.resourceProvider), 3, -1), null, cke.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final lqf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lqf lqfVar = this.b;
                switch (b) {
                    case 0:
                        lqfVar.finishFragment();
                        return;
                    default:
                        lqfVar.k0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, nqh.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setAspectFit(true);
        cg0Var.getImageReceiver().d = nm.u0();
        sy6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        cg0Var.getImageReceiver().M(1);
        linearLayout.addView(cg0Var, nqh.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        cke.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742446;
        } else {
            i = 2131742537;
        }
        textView.setText(ki6.M0(i, null));
        linearLayout.addView(textView, nqh.t(-1, -2, 1, 32, 0, 32, 10));
        kd6 kd6Var = new kd6(context, null);
        this.h = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        cke.X(this.h, aje.t6, this.resourceProvider);
        cke.G(this.h, aje.Rc, this.resourceProvider);
        byte[] bArr = this.s;
        kd6 kd6Var2 = this.h;
        if (bArr != null) {
            kd6Var2.setText(nm.S2(ki6.M0(2131742568, null), -1, 0, new jqf(this, (byte) 0), null));
        } else {
            kd6Var2.setText(ki6.V(null, null, 2131742533, 12));
        }
        linearLayout.addView(this.h, nqh.t(-1, -2, 1, 32, 0, 32, 8));
        wnf wnfVar = new wnf(context, new CharSequence[]{ki6.G(12, "WalletPhraseWords", new Object[0]), ki6.G(24, "WalletPhraseWords", new Object[0])}, new tkf(this, (byte) 2), this.resourceProvider);
        this.b = wnfVar;
        wnfVar.e = true;
        wnfVar.updateColors();
        this.b.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, nqh.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, nqh.t(-1, -2, 1, 0, 16, 0, 0));
        v61 v61Var = new v61(this.resourceProvider, context, true);
        this.d = v61Var;
        v61Var.f();
        this.d.setText(ki6.M0(2131742536, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final lqf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lqf lqfVar = this.b;
                switch (b) {
                    case 0:
                        lqfVar.finishFragment();
                        return;
                    default:
                        lqfVar.k0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, nqh.t(-1, 48, 1, 0, 24, 0, 0));
        h0(context);
        l0();
        return this.fragmentView;
    }

    public final void h0(Context context) {
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((psf) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            psf psfVar = new psf(i3, this.resourceProvider, context, z);
            psfVar.setOnTextChangedListener(new jqf(this, (byte) 1));
            psfVar.setOnPasteListener(new u7f(this, i3, (byte) 6));
            psfVar.setOnNextListener(new ame(this, i3, psfVar, (byte) 10));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(psfVar, nqh.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(psfVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((psf) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                u41.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.A())) {
                new db5(this.currentAccount, getParentActivity(), str).C();
            }
            nm.i3(new qkf(this, eVar, (byte) 18), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ki6.M0(2131742525, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131742524, null);
        h50.v(null, 2131742505, alertDialog$Builder, null);
    }

    public final void k0() {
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
            arrayList.add(((psf) obj).getWord().toLowerCase().trim());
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
            oa5 oa5Var = new oa5(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(oa5Var);
                    } catch (Exception e) {
                        tg4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = ki6.M0(2131742525, null);
                        zeVar.X = ki6.M0(2131742524, null);
                        alertDialog$Builder.j(ki6.M0(2131742505, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(oa5Var);
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            cke.X(textView, aje.A6, this.resourceProvider);
                            textView.setText(i0(str));
                            textView.setPadding(nm.M(10.0f), nm.M(12.0f), nm.M(10.0f), nm.M(12.0f));
                            textView.setTypeface(nm.r1("fonts/rmono.ttf"));
                            int M = nm.M(10.0f);
                            int i5 = aje.U6;
                            ShapeDrawable Z = aje.Z(M, aje.u0(i5, this.resourceProvider));
                            yje M2 = cke.M(i5);
                            wie wieVar = this.resourceProvider;
                            textView.setBackground(Z);
                            cke.j(textView, Z, M2, null, wieVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, nqh.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = ki6.M0(2131742303, null);
                        zeVar2.X = ki6.M0(2131742302, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c F = c.F(this.currentAccount);
                        F.c.q(b6f.h(this.currentAccount).e(), bArr, oa5Var, new kqf(this, F, (byte) 0));
                    }
                } else {
                    this.d.setLoading(true);
                    c F2 = c.F(this.currentAccount);
                    e eVar = null;
                    String A = F2.A();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    F2.M(false, true, oa5Var, new bw0((Object) this, A, (Object) F2, (Object) eVar, (byte) 25));
                }
                oa5Var.close();
            } catch (Throwable th) {
                try {
                    oa5Var.close();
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

    public final void l0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((psf) obj).getWord().isEmpty()) {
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
            scrollView.setPadding(i, nm.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = nm.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final g0g onInsetsInternal(View view, g0g g0gVar) {
        this.n = g0gVar.a.f(8).d;
        return super.onInsetsInternal(view, g0gVar);
    }
}
