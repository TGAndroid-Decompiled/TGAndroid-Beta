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
public final class v3d extends e {
    public byte a;
    public h1d b;
    public LinearLayout c;
    public o61 d;
    public ImageView e;
    public ScrollView f;
    public id6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public v3d() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder b0(String str) {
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

    public final void a0(Context context) {
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((a6d) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            a6d a6dVar = new a6d(i3, this.resourceProvider, context, z);
            a6dVar.setOnTextChangedListener(new t3d(this, (byte) 1));
            a6dVar.setOnPasteListener(new tmc(this, i3, (byte) 6));
            a6dVar.setOnNextListener(new o2c(this, i3, a6dVar, (byte) 7));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(a6dVar, l3f.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(a6dVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((a6d) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void c0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                m41.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.y())) {
                new s95(this.currentAccount, getParentActivity(), str).C();
            }
            bm.g3(new kwc(this, eVar, (byte) 19), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ki6.M0(2131742635, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131742634, null);
        o40.v(null, 2131742615, alertDialog$Builder, null);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        pwa pwaVar = new pwa(context, null);
        this.fragmentView = pwaVar;
        izb.h(gyb.X5, this.resourceProvider, pwaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, bm.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new bm1(this, (byte) 14));
        ((FrameLayout) this.fragmentView).addView(scrollView, l3f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, l3f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = gyb.A6;
        izb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231247);
        ImageView imageView3 = this.e;
        int i3 = gyb.c6;
        izb.R(imageView3, gyb.c0(gyb.u0(i3, this.resourceProvider), 3, -1), null, izb.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final v3d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v3d v3dVar = this.b;
                switch (b) {
                    case 0:
                        v3dVar.finishFragment();
                        return;
                    default:
                        v3dVar.d0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, l3f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        sy6.d0(bm.u0()).f2(mf0Var, "RestrictedEmoji", "📝", "100_100");
        mf0Var.getImageReceiver().N(1);
        linearLayout.addView(mf0Var, l3f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        izb.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742557;
        } else {
            i = 2131742647;
        }
        textView.setText(ki6.M0(i, null));
        linearLayout.addView(textView, l3f.t(-1, -2, 1, 32, 0, 32, 10));
        id6 id6Var = new id6(context, null);
        this.h = id6Var;
        id6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        izb.X(this.h, gyb.t6, this.resourceProvider);
        izb.G(this.h, gyb.Rc, this.resourceProvider);
        byte[] bArr = this.s;
        id6 id6Var2 = this.h;
        if (bArr != null) {
            id6Var2.setText(bm.Q2(ki6.M0(2131742678, null), -1, 0, new t3d(this, (byte) 0), null));
        } else {
            id6Var2.setText(ki6.V(null, null, 2131742643, 12));
        }
        linearLayout.addView(this.h, l3f.t(-1, -2, 1, 32, 0, 32, 8));
        h1d h1dVar = new h1d(context, new CharSequence[]{ki6.G(12, "WalletPhraseWords", new Object[0]), ki6.G(24, "WalletPhraseWords", new Object[0])}, new u3d(this, (byte) 0), this.resourceProvider);
        this.b = h1dVar;
        h1dVar.e = true;
        h1dVar.updateColors();
        this.b.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, l3f.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, l3f.t(-1, -2, 1, 0, 16, 0, 0));
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.d = o61Var;
        o61Var.f();
        this.d.setText(ki6.M0(2131742646, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final v3d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v3d v3dVar = this.b;
                switch (b) {
                    case 0:
                        v3dVar.finishFragment();
                        return;
                    default:
                        v3dVar.d0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, l3f.t(-1, 48, 1, 0, 24, 0, 0));
        a0(context);
        e0();
        return this.fragmentView;
    }

    public final void d0() {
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
            arrayList.add(((a6d) obj).getWord().toLowerCase().trim());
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
            b95 b95Var = new b95(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(b95Var);
                    } catch (Exception e) {
                        cg4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        de deVar = alertDialog$Builder.a;
                        deVar.S = ki6.M0(2131742635, null);
                        deVar.U = ki6.M0(2131742634, null);
                        alertDialog$Builder.j(ki6.M0(2131742615, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(b95Var);
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            izb.X(textView, gyb.A6, this.resourceProvider);
                            textView.setText(b0(str));
                            textView.setPadding(bm.M(10.0f), bm.M(12.0f), bm.M(10.0f), bm.M(12.0f));
                            textView.setTypeface(bm.q1("fonts/rmono.ttf"));
                            int M = bm.M(10.0f);
                            int i5 = gyb.U6;
                            ShapeDrawable Y = gyb.Y(M, gyb.u0(i5, this.resourceProvider));
                            ezb M2 = izb.M(i5);
                            cyb cybVar = this.resourceProvider;
                            textView.setBackground(Y);
                            izb.j(textView, Y, M2, null, cybVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, l3f.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = ki6.M0(2131742414, null);
                        deVar2.U = ki6.M0(2131742413, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(ki6.M0(2131747473, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c D = c.D(this.currentAccount);
                        D.c.q(ilc.h(this.currentAccount).e(), bArr, b95Var, new wo9(this, D, (byte) 25));
                    }
                } else {
                    this.d.setLoading(true);
                    c D2 = c.D(this.currentAccount);
                    e eVar = null;
                    String y = D2.y();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    D2.K(false, true, b95Var, new tv0((Object) this, y, (Object) D2, (Object) eVar, (byte) 23));
                }
                b95Var.close();
            } catch (Throwable th) {
                try {
                    b95Var.close();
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

    public final void e0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((a6d) obj).getWord().isEmpty()) {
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
    public final rdd onInsetsInternal(View view, rdd rddVar) {
        this.n = rddVar.a.f(8).d;
        return super.onInsetsInternal(view, rddVar);
    }
}
