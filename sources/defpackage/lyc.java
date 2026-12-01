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
public final class lyc extends e {
    public byte a;
    public xvc b;
    public LinearLayout c;
    public o51 d;
    public ImageView e;
    public ScrollView f;
    public t96 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public lyc() {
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
                    rk rkVar = new rk(false);
                    rkVar.b = 191;
                    spannableStringBuilder.setSpan(rkVar, i, spannableStringBuilder.length(), 33);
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
            arrayList.add(((p0d) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            p0d p0dVar = new p0d(i3, this.resourceProvider, context, z);
            p0dVar.setOnTextChangedListener(new jyc(this, (byte) 1));
            p0dVar.setOnPasteListener(new kyc(this, i3, (byte) 0));
            p0dVar.setOnNextListener(new uuc(this, i3, p0dVar, (byte) 3));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(p0dVar, uxe.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(p0dVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((p0d) arrayList2.get(i4)).setText((String) arrayList.get(i4));
            }
        }
    }

    public final void a0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if (!"WRONG_CONTRACT".equalsIgnoreCase(str2) && !"INVALID_PHRASE".equalsIgnoreCase(str2)) {
            if (str2 != null) {
                p31.b0(this).f0(str2, false);
                return;
            }
            if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.y())) {
                new j65(this.currentAccount, getParentActivity(), str).C();
            }
            gl.e3(new roc(this, eVar, (byte) 26), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ve6.M0(2131742725, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131742724, null);
        m00.u(null, 2131742705, alertDialog$Builder, null);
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
            arrayList.add(((p0d) obj).getWord().toLowerCase().trim());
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
            s55 s55Var = new s55(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(s55Var);
                    } catch (Exception e) {
                        ae4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = ve6.M0(2131742725, null);
                        hdVar.U = ve6.M0(2131742724, null);
                        alertDialog$Builder.j(ve6.M0(2131742705, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(s55Var);
                        } catch (Exception e2) {
                            ae4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            aub.X(textView, ctb.G6, this.resourceProvider);
                            textView.setText(Z(str));
                            textView.setPadding(gl.M(10.0f), gl.M(12.0f), gl.M(10.0f), gl.M(12.0f));
                            textView.setTypeface(gl.o1("fonts/rmono.ttf"));
                            int M = gl.M(10.0f);
                            int i5 = ctb.a7;
                            ShapeDrawable b0 = ctb.b0(M, ctb.v0(i5, this.resourceProvider));
                            wtb M2 = aub.M(i5);
                            ysb ysbVar = this.resourceProvider;
                            textView.setBackground(b0);
                            aub.j(textView, b0, M2, null, ysbVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, uxe.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.S = ve6.M0(2131742507, null);
                        hdVar2.U = ve6.M0(2131742506, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(ve6.M0(2131747550, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c D = c.D(this.currentAccount);
                        D.c.q(bgc.h(this.currentAccount).e(), bArr, s55Var, new yv9(this, D, (byte) 22));
                    }
                } else {
                    this.d.setLoading(true);
                    c D2 = c.D(this.currentAccount);
                    e eVar = null;
                    String y = D2.y();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    D2.K(false, true, s55Var, new wu0((Object) this, y, (Object) D2, (Object) eVar, (byte) 22));
                }
                s55Var.close();
            } catch (Throwable th) {
                try {
                    s55Var.close();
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
                if (((p0d) obj).getWord().isEmpty()) {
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
        vra vraVar = new vra(context, null);
        this.fragmentView = vraVar;
        aub.h(ctb.d6, this.resourceProvider, vraVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, gl.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new dl1(this, (byte) 11));
        ((FrameLayout) this.fragmentView).addView(scrollView, uxe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, uxe.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = ctb.G6;
        aub.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231247);
        ImageView imageView3 = this.e;
        int i3 = ctb.i6;
        aub.R(imageView3, ctb.f0(ctb.v0(i3, this.resourceProvider), 3, -1), null, aub.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final lyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lyc lycVar = this.b;
                switch (b) {
                    case 0:
                        lycVar.finishFragment();
                        return;
                    default:
                        lycVar.b0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, uxe.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.setAspectFit(true);
        ne0Var.getImageReceiver().d = gl.u0();
        ov6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        ne0Var.getImageReceiver().N(1);
        linearLayout.addView(ne0Var, uxe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        aub.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742647;
        } else {
            i = 2131742737;
        }
        textView.setText(ve6.M0(i, null));
        linearLayout.addView(textView, uxe.t(-1, -2, 1, 32, 0, 32, 10));
        t96 t96Var = new t96(context, null);
        this.h = t96Var;
        t96Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        aub.X(this.h, ctb.z6, this.resourceProvider);
        aub.G(this.h, ctb.Xc, this.resourceProvider);
        byte[] bArr = this.s;
        t96 t96Var2 = this.h;
        if (bArr != null) {
            t96Var2.setText(gl.O2(ve6.M0(2131742768, null), -1, 0, new jyc(this, (byte) 0), null));
        } else {
            t96Var2.setText(ve6.V(null, null, 2131742733, 12));
        }
        linearLayout.addView(this.h, uxe.t(-1, -2, 1, 32, 0, 32, 8));
        xvc xvcVar = new xvc(context, new CharSequence[]{ve6.G(12, "WalletPhraseWords", new Object[0]), ve6.G(24, "WalletPhraseWords", new Object[0])}, new km9(this, (byte) 28), this.resourceProvider);
        this.b = xvcVar;
        xvcVar.e = true;
        xvcVar.updateColors();
        this.b.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, uxe.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, uxe.t(-1, -2, 1, 0, 16, 0, 0));
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.d = o51Var;
        o51Var.f();
        this.d.setText(ve6.M0(2131742736, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final lyc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lyc lycVar = this.b;
                switch (b) {
                    case 0:
                        lycVar.finishFragment();
                        return;
                    default:
                        lycVar.b0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, uxe.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, gl.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = gl.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final e8d onInsetsInternal(View view, e8d e8dVar) {
        this.n = e8dVar.a.f(8).d;
        return super.onInsetsInternal(view, e8dVar);
    }
}
