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
public final class d1d extends e {
    public byte a;
    public ryc b;
    public LinearLayout c;
    public g61 d;
    public ImageView e;
    public ScrollView f;
    public db6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public d1d() {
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
                    fl flVar = new fl(false);
                    flVar.b = 191;
                    spannableStringBuilder.setSpan(flVar, i, spannableStringBuilder.length(), 33);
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
            arrayList.add(((i3d) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            i3d i3dVar = new i3d(i3, this.resourceProvider, context, z);
            i3dVar.setOnTextChangedListener(new c1d(this, (byte) 1));
            i3dVar.setOnPasteListener(new lqc(this, i3, (byte) 5));
            i3dVar.setOnNextListener(new fjc(this, i3, i3dVar, (byte) 4));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(i3dVar, n0f.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(i3dVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((i3d) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void b0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                h41.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.y())) {
                new s75(this.currentAccount, getParentActivity(), str).C();
            }
            ul.f3(new pxc(this, eVar, (byte) 8), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = fg6.M0(2131742675, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131742674, null);
        f10.u(null, 2131742655, alertDialog$Builder, null);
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
            arrayList.add(((i3d) obj).getWord().toLowerCase().trim());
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
            b75 b75Var = new b75(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(b75Var);
                    } catch (Exception e) {
                        if4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = fg6.M0(2131742675, null);
                        wdVar.U = fg6.M0(2131742674, null);
                        alertDialog$Builder.j(fg6.M0(2131742655, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(b75Var);
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            qwb.X(textView, svb.G6, this.resourceProvider);
                            textView.setText(a0(str));
                            textView.setPadding(ul.M(10.0f), ul.M(12.0f), ul.M(10.0f), ul.M(12.0f));
                            textView.setTypeface(ul.p1("fonts/rmono.ttf"));
                            int M = ul.M(10.0f);
                            int i5 = svb.a7;
                            ShapeDrawable b0 = svb.b0(M, svb.w0(i5, this.resourceProvider));
                            mwb M2 = qwb.M(i5);
                            nvb nvbVar = this.resourceProvider;
                            textView.setBackground(b0);
                            qwb.j(textView, b0, M2, null, nvbVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, n0f.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        wd wdVar2 = alertDialog$Builder2.a;
                        wdVar2.S = fg6.M0(2131742457, null);
                        wdVar2.U = fg6.M0(2131742456, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(fg6.M0(2131747506, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c D = c.D(this.currentAccount);
                        D.c.q(uic.h(this.currentAccount).e(), bArr, b75Var, new iy9(this, D, (byte) 22));
                    }
                } else {
                    this.d.setLoading(true);
                    c D2 = c.D(this.currentAccount);
                    e eVar = null;
                    String y = D2.y();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    D2.K(false, true, b75Var, new ov0((Object) this, y, (Object) D2, (Object) eVar, (byte) 23));
                }
                b75Var.close();
            } catch (Throwable th) {
                try {
                    b75Var.close();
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
        kua kuaVar = new kua(context, null);
        this.fragmentView = kuaVar;
        qwb.h(svb.d6, this.resourceProvider, kuaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, ul.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new wl1(this, (byte) 13));
        ((FrameLayout) this.fragmentView).addView(scrollView, n0f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ul.M(36.0f), 0, ul.M(36.0f), ul.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, n0f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = svb.G6;
        qwb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231247);
        ImageView imageView3 = this.e;
        int i3 = svb.i6;
        qwb.R(imageView3, svb.f0(svb.w0(i3, this.resourceProvider), 3, -1), null, qwb.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final d1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                d1d d1dVar = this.b;
                switch (b) {
                    case 0:
                        d1dVar.finishFragment();
                        return;
                    default:
                        d1dVar.c0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, n0f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        gf0Var.setAspectFit(true);
        gf0Var.getImageReceiver().d = ul.u0();
        yw6.d0(ul.u0()).f2(gf0Var, "RestrictedEmoji", "📝", "100_100");
        gf0Var.getImageReceiver().N(1);
        linearLayout.addView(gf0Var, n0f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(1);
        qwb.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742597;
        } else {
            i = 2131742687;
        }
        textView.setText(fg6.M0(i, null));
        linearLayout.addView(textView, n0f.t(-1, -2, 1, 32, 0, 32, 10));
        db6 db6Var = new db6(context, null);
        this.h = db6Var;
        db6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        qwb.X(this.h, svb.z6, this.resourceProvider);
        qwb.G(this.h, svb.Xc, this.resourceProvider);
        byte[] bArr = this.s;
        db6 db6Var2 = this.h;
        if (bArr != null) {
            db6Var2.setText(ul.P2(fg6.M0(2131742718, null), -1, 0, new c1d(this, (byte) 0), null));
        } else {
            db6Var2.setText(fg6.V(null, null, 2131742683, 12));
        }
        linearLayout.addView(this.h, n0f.t(-1, -2, 1, 32, 0, 32, 8));
        ryc rycVar = new ryc(context, new CharSequence[]{fg6.G(12, "WalletPhraseWords", new Object[0]), fg6.G(24, "WalletPhraseWords", new Object[0])}, new ax9(this, (byte) 27), this.resourceProvider);
        this.b = rycVar;
        rycVar.e = true;
        rycVar.updateColors();
        this.b.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, n0f.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, n0f.t(-1, -2, 1, 0, 16, 0, 0));
        g61 g61Var = new g61(this.resourceProvider, context, true);
        this.d = g61Var;
        g61Var.f();
        this.d.setText(fg6.M0(2131742686, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final d1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                d1d d1dVar = this.b;
                switch (b) {
                    case 0:
                        d1dVar.finishFragment();
                        return;
                    default:
                        d1dVar.c0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, n0f.t(-1, 48, 1, 0, 24, 0, 0));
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
                if (((i3d) obj).getWord().isEmpty()) {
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
            scrollView.setPadding(i, ul.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = ul.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final zad onInsetsInternal(View view, zad zadVar) {
        this.n = zadVar.a.f(8).d;
        return super.onInsetsInternal(view, zadVar);
    }
}
