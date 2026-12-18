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
public final class ced extends e {
    public byte a;
    public qbd b;
    public LinearLayout c;
    public f71 d;
    public ImageView e;
    public ScrollView f;
    public mi6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public ced() {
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
                    nl nlVar = new nl(false);
                    nlVar.b = 191;
                    spannableStringBuilder.setSpan(nlVar, i, spannableStringBuilder.length(), 33);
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
        l4b l4bVar = new l4b(context, null);
        this.fragmentView = l4bVar;
        m7c.h(j6c.X5, this.resourceProvider, l4bVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, cm.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new xm1(this, (byte) 14));
        ((FrameLayout) this.fragmentView).addView(scrollView, zdf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(36.0f), 0, cm.M(36.0f), cm.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, zdf.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = j6c.A6;
        m7c.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231249);
        ImageView imageView3 = this.e;
        int i3 = j6c.c6;
        m7c.R(imageView3, j6c.c0(j6c.u0(i3, this.resourceProvider), 3, -1), null, m7c.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final ced b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ced cedVar = this.b;
                switch (b) {
                    case 0:
                        cedVar.finishFragment();
                        return;
                    default:
                        cedVar.j0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, zdf.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setAspectFit(true);
        xf0Var.getImageReceiver().d = cm.u0();
        l47.d0(cm.u0()).f2(xf0Var, "RestrictedEmoji", "📝", "100_100");
        xf0Var.getImageReceiver().M(1);
        linearLayout.addView(xf0Var, zdf.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        m7c.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742519;
        } else {
            i = 2131742610;
        }
        textView.setText(on6.M0(i, null));
        linearLayout.addView(textView, zdf.t(-1, -2, 1, 32, 0, 32, 10));
        mi6 mi6Var = new mi6(context, null);
        this.h = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        m7c.X(this.h, j6c.t6, this.resourceProvider);
        m7c.G(this.h, j6c.Rc, this.resourceProvider);
        byte[] bArr = this.s;
        mi6 mi6Var2 = this.h;
        if (bArr != null) {
            mi6Var2.setText(cm.Q2(on6.M0(2131742641, null), -1, 0, new bed(this, (byte) 0), null));
        } else {
            mi6Var2.setText(on6.V(null, null, 2131742606, 12));
        }
        linearLayout.addView(this.h, zdf.t(-1, -2, 1, 32, 0, 32, 8));
        qbd qbdVar = new qbd(context, new CharSequence[]{on6.G(12, "WalletPhraseWords", new Object[0]), on6.G(24, "WalletPhraseWords", new Object[0])}, new pdd(this, (byte) 1), this.resourceProvider);
        this.b = qbdVar;
        qbdVar.e = true;
        qbdVar.updateColors();
        this.b.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, zdf.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, zdf.t(-1, -2, 1, 0, 16, 0, 0));
        f71 f71Var = new f71(this.resourceProvider, context, true);
        this.d = f71Var;
        f71Var.f();
        this.d.setText(on6.M0(2131742609, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final ced b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ced cedVar = this.b;
                switch (b) {
                    case 0:
                        cedVar.finishFragment();
                        return;
                    default:
                        cedVar.j0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, zdf.t(-1, 48, 1, 0, 24, 0, 0));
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
            arrayList.add(((igd) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            igd igdVar = new igd(i3, this.resourceProvider, context, z);
            igdVar.setOnTextChangedListener(new bed(this, (byte) 1));
            igdVar.setOnPasteListener(new pvc(this, i3, (byte) 6));
            igdVar.setOnNextListener(new xac(this, i3, igdVar, (byte) 8));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(igdVar, zdf.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(igdVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((igd) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void i0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                d51.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.y())) {
                new ge5(this.currentAccount, getParentActivity(), str).C();
            }
            cm.g3(new mad(this, eVar, (byte) 10), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = on6.M0(2131742598, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131742597, null);
        y40.v(null, 2131742578, alertDialog$Builder, null);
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
            arrayList.add(((igd) obj).getWord().toLowerCase().trim());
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
            pd5 pd5Var = new pd5(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(pd5Var);
                    } catch (Exception e) {
                        pj4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = on6.M0(2131742598, null);
                        eeVar.X = on6.M0(2131742597, null);
                        alertDialog$Builder.j(on6.M0(2131742578, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(pd5Var);
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            m7c.X(textView, j6c.A6, this.resourceProvider);
                            textView.setText(h0(str));
                            textView.setPadding(cm.M(10.0f), cm.M(12.0f), cm.M(10.0f), cm.M(12.0f));
                            textView.setTypeface(cm.q1("fonts/rmono.ttf"));
                            int M = cm.M(10.0f);
                            int i5 = j6c.U6;
                            ShapeDrawable Y = j6c.Y(M, j6c.u0(i5, this.resourceProvider));
                            i7c M2 = m7c.M(i5);
                            f6c f6cVar = this.resourceProvider;
                            textView.setBackground(Y);
                            m7c.j(textView, Y, M2, null, f6cVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, zdf.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.V = on6.M0(2131742376, null);
                        eeVar2.X = on6.M0(2131742375, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c D = c.D(this.currentAccount);
                        D.c.q(ztc.h(this.currentAccount).e(), bArr, pd5Var, new tv9(this, D, (byte) 25));
                    }
                } else {
                    this.d.setLoading(true);
                    c D2 = c.D(this.currentAccount);
                    e eVar = null;
                    String y = D2.y();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    D2.K(false, true, pd5Var, new hw0((Object) this, y, (Object) D2, (Object) eVar, (byte) 23));
                }
                pd5Var.close();
            } catch (Throwable th) {
                try {
                    pd5Var.close();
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
                if (((igd) obj).getWord().isEmpty()) {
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
            scrollView.setPadding(i, cm.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = cm.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final cod onInsetsInternal(View view, cod codVar) {
        this.n = codVar.a.f(8).d;
        return super.onInsetsInternal(view, codVar);
    }
}
