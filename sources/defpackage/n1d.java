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
public final class n1d extends e {
    public byte a;
    public czc b;
    public LinearLayout c;
    public l61 d;
    public ImageView e;
    public ScrollView f;
    public hc6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public n1d() {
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
                    ll llVar = new ll(false);
                    llVar.b = 191;
                    spannableStringBuilder.setSpan(llVar, i, spannableStringBuilder.length(), 33);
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
            arrayList.add(((t3d) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        for (int i3 = 0; i3 < this.a; i3++) {
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            t3d t3dVar = new t3d(i3, this.resourceProvider, context, z);
            t3dVar.setOnTextChangedListener(new m1d(this, (byte) 1));
            t3dVar.setOnPasteListener(new okc(this, i3, (byte) 6));
            t3dVar.setOnNextListener(new o1c(this, i3, t3dVar, (byte) 6));
            LinearLayout linearLayout = this.c;
            if (i3 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout.addView(t3dVar, b1f.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(t3dVar);
        }
        for (int i4 = 0; i4 < arrayList.size() && i4 < arrayList2.size(); i4++) {
            if (!((String) arrayList.get(i4)).isEmpty()) {
                ((t3d) arrayList2.get(i4)).setText((String) arrayList.get(i4));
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
                new w85(this.currentAccount, getParentActivity(), str).C();
            }
            am.g3(new xvc(this, eVar, (byte) 18), 300L);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = jh6.M0(2131742652, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131742651, null);
        j10.u(null, 2131742632, alertDialog$Builder, null);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        bva bvaVar = new bva(context, null);
        this.fragmentView = bvaVar;
        hxb.h(jwb.d6, this.resourceProvider, bvaVar);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, am.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new yl1(this, (byte) 15));
        ((FrameLayout) this.fragmentView).addView(scrollView, b1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(am.M(36.0f), 0, am.M(36.0f), am.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, b1f.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i2 = jwb.G6;
        hxb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(2131231247);
        ImageView imageView3 = this.e;
        int i3 = jwb.i6;
        hxb.R(imageView3, jwb.f0(jwb.w0(i3, this.resourceProvider), 3, -1), null, hxb.M(i3), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final n1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n1d n1dVar = this.b;
                switch (b) {
                    case 0:
                        n1dVar.finishFragment();
                        return;
                    default:
                        n1dVar.d0();
                        return;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, b1f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setAspectFit(true);
        lf0Var.getImageReceiver().d = am.u0();
        rx6.d0(am.u0()).f2(lf0Var, "RestrictedEmoji", "📝", "100_100");
        lf0Var.getImageReceiver().N(1);
        linearLayout.addView(lf0Var, b1f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(1);
        hxb.X(textView, i2, this.resourceProvider);
        if (this.s != null) {
            i = 2131742574;
        } else {
            i = 2131742664;
        }
        textView.setText(jh6.M0(i, null));
        linearLayout.addView(textView, b1f.t(-1, -2, 1, 32, 0, 32, 10));
        hc6 hc6Var = new hc6(context, null);
        this.h = hc6Var;
        hc6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        hxb.X(this.h, jwb.z6, this.resourceProvider);
        hxb.G(this.h, jwb.Xc, this.resourceProvider);
        byte[] bArr = this.s;
        hc6 hc6Var2 = this.h;
        if (bArr != null) {
            hc6Var2.setText(am.Q2(jh6.M0(2131742695, null), -1, 0, new m1d(this, (byte) 0), null));
        } else {
            hc6Var2.setText(jh6.V(null, null, 2131742660, 12));
        }
        linearLayout.addView(this.h, b1f.t(-1, -2, 1, 32, 0, 32, 8));
        czc czcVar = new czc(context, new CharSequence[]{jh6.G(12, "WalletPhraseWords", new Object[0]), jh6.G(24, "WalletPhraseWords", new Object[0])}, new ox9(this, (byte) 28), this.resourceProvider);
        this.b = czcVar;
        czcVar.e = true;
        czcVar.updateColors();
        this.b.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, b1f.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, b1f.t(-1, -2, 1, 0, 16, 0, 0));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.d = l61Var;
        l61Var.f();
        this.d.setText(jh6.M0(2131742663, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) {
            public final n1d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n1d n1dVar = this.b;
                switch (b) {
                    case 0:
                        n1dVar.finishFragment();
                        return;
                    default:
                        n1dVar.d0();
                        return;
                }
            }
        });
        linearLayout.addView(this.d, b1f.t(-1, 48, 1, 0, 24, 0, 0));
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
            arrayList.add(((t3d) obj).getWord().toLowerCase().trim());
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
            g85 g85Var = new g85(bArr2);
            Arrays.fill(bArr2, (byte) 0);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(g85Var);
                    } catch (Exception e) {
                        lf4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = jh6.M0(2131742652, null);
                        ceVar.U = jh6.M0(2131742651, null);
                        alertDialog$Builder.j(jh6.M0(2131742632, null), null);
                        alertDialog$Builder.o();
                    } else if (!Arrays.equals(bArr, this.s)) {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(g85Var);
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            str = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            hxb.X(textView, jwb.G6, this.resourceProvider);
                            textView.setText(b0(str));
                            textView.setPadding(am.M(10.0f), am.M(12.0f), am.M(10.0f), am.M(12.0f));
                            textView.setTypeface(am.q1("fonts/rmono.ttf"));
                            int M = am.M(10.0f);
                            int i5 = jwb.a7;
                            ShapeDrawable b0 = jwb.b0(M, jwb.w0(i5, this.resourceProvider));
                            dxb M2 = hxb.M(i5);
                            ewb ewbVar = this.resourceProvider;
                            textView.setBackground(b0);
                            hxb.j(textView, b0, M2, null, ewbVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, b1f.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        } else {
                            frameLayout = null;
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        ce ceVar2 = alertDialog$Builder2.a;
                        ceVar2.S = jh6.M0(2131742434, null);
                        ceVar2.U = jh6.M0(2131742433, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(jh6.M0(2131747489, null), null);
                        alertDialog$Builder2.o();
                    } else {
                        c D = c.D(this.currentAccount);
                        D.c.q(djc.h(this.currentAccount).e(), bArr, g85Var, new yn9(this, D, (byte) 23));
                    }
                } else {
                    this.d.setLoading(true);
                    c D2 = c.D(this.currentAccount);
                    e eVar = null;
                    String y = D2.y();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    D2.K(false, true, g85Var, new tv0((Object) this, y, (Object) D2, (Object) eVar, (byte) 23));
                }
                g85Var.close();
            } catch (Throwable th) {
                try {
                    g85Var.close();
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
                if (((t3d) obj).getWord().isEmpty()) {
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
            scrollView.setPadding(i, am.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView != null && (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) != null) {
            layoutParams.topMargin = am.M(12.0f) + i2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    @Override
    public final kbd onInsetsInternal(View view, kbd kbdVar) {
        this.n = kbdVar.a.f(8).d;
        return super.onInsetsInternal(view, kbdVar);
    }
}
