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
public final class hxc extends e {
    public byte a;
    public uuc b;
    public LinearLayout c;
    public d51 d;
    public ImageView e;
    public ScrollView f;
    public v86 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public hxc() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder Z(String str) {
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
                    sk skVar = new sk(false);
                    skVar.b = 191;
                    spannableStringBuilder.setSpan(skVar, i, spannableStringBuilder.length(), 33);
                }
                i = spannableStringBuilder.length();
                i2 = i5;
            }
        }
        return spannableStringBuilder;
    }

    public final void Y(Context context) {
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((mzc) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            mzc mzcVar = new mzc(i3, this.resourceProvider, context, z);
            mzcVar.setOnTextChangedListener(new fxc(this, (byte) 1));
            mzcVar.setOnPasteListener(new gxc(this, i3, (byte) 0));
            mzcVar.setOnNextListener(new rtc(this, i3, mzcVar, (byte) 3));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(mzcVar, rwe.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(mzcVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((mzc) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void a0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                e31.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.y())) {
                new l55(this.currentAccount, getParentActivity(), str).C();
            }
            hl.e3(new nnc(this, eVar, (byte) 26), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = xd6.M0(2131742725, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131742724, null);
        b00.u(null, 2131742705, alertDialog$Builder, null);
    }

    public final void b0() {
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
            arrayList.add(((mzc) obj).getWord().toLowerCase().trim());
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
            u45 u45Var = new u45(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(u45Var);
                    } catch (Exception e) {
                        ed4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        id idVar = alertDialog$Builder.a;
                        idVar.S = xd6.M0(2131742725, null);
                        idVar.U = xd6.M0(2131742724, null);
                        alertDialog$Builder.j(xd6.M0(2131742705, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(u45Var);
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            vsb.X(textView, xrb.G6, this.resourceProvider);
                            textView.setText(Z(str));
                            textView.setPadding(hl.M(10.0f), hl.M(12.0f), hl.M(10.0f), hl.M(12.0f));
                            textView.setTypeface(hl.o1("fonts/rmono.ttf"));
                            int M = hl.M(10.0f);
                            int i5 = xrb.a7;
                            ShapeDrawable b0 = xrb.b0(M, xrb.v0(i5, this.resourceProvider));
                            rsb M2 = vsb.M(i5);
                            trb trbVar = this.resourceProvider;
                            textView.setBackground(b0);
                            vsb.j(textView, b0, M2, null, trbVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, rwe.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        id idVar2 = alertDialog$Builder2.a;
                        idVar2.S = xd6.M0(2131742507, null);
                        idVar2.U = xd6.M0(2131742506, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(xd6.M0(2131747550, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c D = c.D(this.currentAccount);
                        D.c.q(wec.h(this.currentAccount).e(), bArr, u45Var, new wu9(this, D, (byte) 22));
                    }
                } else {
                    this.d.setLoading(true);
                    c D2 = c.D(this.currentAccount);
                    e eVar = null;
                    String y = D2.y();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    D2.K(false, true, u45Var, new ku0((Object) this, y, (Object) D2, (Object) eVar, (byte) 22));
                }
                u45Var.close();
            } catch (Throwable th) {
                try {
                    u45Var.close();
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

    public final void c0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((mzc) obj).getWord().isEmpty()) {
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
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        rqa rqaVar = new rqa(context, null);
        this.fragmentView = rqaVar;
        vsb.h(xrb.d6, this.resourceProvider, rqaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, hl.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new rk1(this, (byte) 10));
        ((FrameLayout) this.fragmentView).addView(scrollView, rwe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(36.0f), 0, hl.M(36.0f), hl.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, rwe.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = xrb.G6;
        vsb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231247);
        ImageView imageView3 = this.e;
        int i3 = xrb.i6;
        vsb.R(imageView3, xrb.f0(xrb.v0(i3, this.resourceProvider), 3, -1), null, vsb.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final hxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hxc hxcVar = this.b;
                switch (b) {
                    case 0:
                        hxcVar.finishFragment();
                        return;
                    default:
                        hxcVar.b0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, rwe.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setAspectFit(true);
        de0Var.getImageReceiver().d = hl.u0();
        qu6.d0(hl.u0()).f2(de0Var, "RestrictedEmoji", "📝", "100_100");
        de0Var.getImageReceiver().N(1);
        linearLayout.addView(de0Var, rwe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        vsb.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742647;
        } else {
            i = 2131742737;
        }
        textView.setText(xd6.M0(i, null));
        linearLayout.addView(textView, rwe.t(-1, -2, 1, 32, 0, 32, 10));
        v86 v86Var = new v86(context, null);
        this.h = v86Var;
        v86Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        vsb.X(this.h, xrb.z6, this.resourceProvider);
        vsb.G(this.h, xrb.Xc, this.resourceProvider);
        byte[] bArr = this.s;
        v86 v86Var2 = this.h;
        if (bArr != null) {
            v86Var2.setText(hl.O2(xd6.M0(2131742768, null), -1, 0, new fxc(this, (byte) 0), null));
        } else {
            v86Var2.setText(xd6.V(null, null, 2131742733, 12));
        }
        linearLayout.addView(this.h, rwe.t(-1, -2, 1, 32, 0, 32, 8));
        uuc uucVar = new uuc(context, new CharSequence[]{xd6.G(12, "WalletPhraseWords", new Object[0]), xd6.G(24, "WalletPhraseWords", new Object[0])}, new hl9(this, (byte) 28), this.resourceProvider);
        this.b = uucVar;
        uucVar.e = true;
        uucVar.updateColors();
        this.b.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, rwe.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, rwe.t(-1, -2, 1, 0, 16, 0, 0));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.d = d51Var;
        d51Var.f();
        this.d.setText(xd6.M0(2131742736, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final hxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hxc hxcVar = this.b;
                switch (b) {
                    case 0:
                        hxcVar.finishFragment();
                        return;
                    default:
                        hxcVar.b0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, rwe.t(-1, 48, 1, 0, 24, 0, 0));
        Y(context);
        c0();
        return this.fragmentView;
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
            scrollView.setPadding(i, hl.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = hl.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final a7d onInsetsInternal(View view, a7d a7dVar) {
        this.n = a7dVar.a.f(8).d;
        return super.onInsetsInternal(view, a7dVar);
    }
}
