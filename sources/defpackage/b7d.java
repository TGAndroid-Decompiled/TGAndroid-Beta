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
public final class b7d extends e {
    public byte a;
    public n4d b;
    public LinearLayout c;
    public l61 d;
    public ImageView e;
    public ScrollView f;
    public ud6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public b7d() {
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
                    ml mlVar = new ml(false);
                    mlVar.b = 191;
                    spannableStringBuilder.setSpan(mlVar, i, spannableStringBuilder.length(), 33);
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
            arrayList.add(((h9d) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            h9d h9dVar = new h9d(i3, this.resourceProvider, context, z);
            h9dVar.setOnTextChangedListener(new z6d(this, (byte) 1));
            h9dVar.setOnPasteListener(new tpc(this, i3, (byte) 6));
            h9dVar.setOnNextListener(new h6c(this, i3, h9dVar, (byte) 7));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(h9dVar, o6f.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(h9dVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((h9d) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void b0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                j41.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.A())) {
                new y95(this.currentAccount, getParentActivity(), str).C();
            }
            bm.h3(new c5d(this, eVar, (byte) 5), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = wi6.M0(2131742553, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131742552, null);
        o40.v(null, 2131742533, alertDialog$Builder, null);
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
            arrayList.add(((h9d) obj).getWord().toLowerCase().trim());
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
            j95 j95Var = new j95(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(j95Var);
                    } catch (Exception e) {
                        zf4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        de deVar = alertDialog$Builder.a;
                        deVar.S = wi6.M0(2131742553, null);
                        deVar.U = wi6.M0(2131742552, null);
                        alertDialog$Builder.j(wi6.M0(2131742533, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(j95Var);
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            r1c.X(textView, p0c.A6, this.resourceProvider);
                            textView.setText(a0(str));
                            textView.setPadding(bm.M(10.0f), bm.M(12.0f), bm.M(10.0f), bm.M(12.0f));
                            textView.setTypeface(bm.r1("fonts/rmono.ttf"));
                            int M = bm.M(10.0f);
                            int i5 = p0c.U6;
                            ShapeDrawable Z = p0c.Z(M, p0c.u0(i5, this.resourceProvider));
                            n1c M2 = r1c.M(i5);
                            k0c k0cVar = this.resourceProvider;
                            textView.setBackground(Z);
                            r1c.j(textView, Z, M2, null, k0cVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, o6f.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = wi6.M0(2131742331, null);
                        deVar2.U = wi6.M0(2131742330, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c F = c.F(this.currentAccount);
                        F.c.q(znc.h(this.currentAccount).e(), bArr, j95Var, new a7d(this, F, (byte) 0));
                    }
                } else {
                    this.d.setLoading(true);
                    c F2 = c.F(this.currentAccount);
                    e eVar = null;
                    String A = F2.A();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    F2.M(false, true, j95Var, new pv0((Object) this, A, (Object) F2, (Object) eVar, (byte) 24));
                }
                j95Var.close();
            } catch (Throwable th) {
                try {
                    j95Var.close();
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
        oya oyaVar = new oya(context, null);
        this.fragmentView = oyaVar;
        r1c.h(p0c.X5, this.resourceProvider, oyaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, bm.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new yl1(this, (byte) 15));
        ((FrameLayout) this.fragmentView).addView(scrollView, o6f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, o6f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = p0c.A6;
        r1c.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231249);
        ImageView imageView3 = this.e;
        int i3 = p0c.c6;
        r1c.R(imageView3, p0c.d0(p0c.u0(i3, this.resourceProvider), 3, -1), null, r1c.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final b7d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b7d b7dVar = this.b;
                switch (b) {
                    case 0:
                        b7dVar.finishFragment();
                        return;
                    default:
                        b7dVar.c0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, o6f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        uz6.e0(bm.u0()).g2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        mf0Var.getImageReceiver().M(1);
        linearLayout.addView(mf0Var, o6f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        r1c.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742474;
        } else {
            i = 2131742565;
        }
        textView.setText(wi6.M0(i, null));
        linearLayout.addView(textView, o6f.t(-1, -2, 1, 32, 0, 32, 10));
        ud6 ud6Var = new ud6(context, null);
        this.h = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        r1c.X(this.h, p0c.t6, this.resourceProvider);
        r1c.G(this.h, p0c.Rc, this.resourceProvider);
        byte[] bArr = this.s;
        ud6 ud6Var2 = this.h;
        if (bArr != null) {
            ud6Var2.setText(bm.R2(wi6.M0(2131742596, null), -1, 0, new z6d(this, (byte) 0), null));
        } else {
            ud6Var2.setText(wi6.V(null, null, 2131742561, 12));
        }
        linearLayout.addView(this.h, o6f.t(-1, -2, 1, 32, 0, 32, 8));
        n4d n4dVar = new n4d(context, new CharSequence[]{wi6.G(12, "WalletPhraseWords", new Object[0]), wi6.G(24, "WalletPhraseWords", new Object[0])}, new wxc(this, (byte) 4), this.resourceProvider);
        this.b = n4dVar;
        n4dVar.e = true;
        n4dVar.updateColors();
        this.b.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, o6f.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, o6f.t(-1, -2, 1, 0, 16, 0, 0));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.d = l61Var;
        l61Var.f();
        this.d.setText(wi6.M0(2131742564, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final b7d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b7d b7dVar = this.b;
                switch (b) {
                    case 0:
                        b7dVar.finishFragment();
                        return;
                    default:
                        b7dVar.c0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, o6f.t(-1, 48, 1, 0, 24, 0, 0));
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
                if (((h9d) obj).getWord().isEmpty()) {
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
            scrollView.setPadding(i, bm.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = bm.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final bhd onInsetsInternal(View view, bhd bhdVar) {
        this.n = bhdVar.a.f(8).d;
        return super.onInsetsInternal(view, bhdVar);
    }
}
