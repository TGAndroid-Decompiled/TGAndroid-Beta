package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class j29 extends Dialog {
    public final RectF E;
    public final g35 F;
    public final jm0 G;
    public Bitmap H;
    public nu5 I;
    public float J;
    public float K;
    public boolean L;
    public final oo3 M;
    public final RectF N;
    public final RectF O;
    public ValueAnimator P;
    public ValueAnimator Q;
    public float R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Runnable V;
    public final int[] W;
    public final e a;
    public final bz8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final h29 h;
    public final i29 n;
    public final czc r;
    public final t0d s;
    public final yx8 w;
    public final TextView x;
    public final Paint y;

    public j29(final e eVar, bz8 bz8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        boolean z;
        boolean z2;
        boolean z3;
        int[] iArr;
        int i;
        int i2;
        String a0;
        int i3;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        g35 g35Var = new g35();
        this.F = g35Var;
        this.I = nu5.e;
        this.M = new oo3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = bz8Var;
        if (user != null && user.id == nic.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && kh7.s1(eVar.getCurrentAccount()).n4.x0.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (user != null && !z && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = z3;
        bz8Var.getLocationOnScreen(new int[2]);
        rectF.set(bz8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        pl.T(getWindow());
        h29 h29Var = new h29(this, getContext());
        this.h = h29Var;
        i29 i29Var = new i29(this, getContext());
        this.n = i29Var;
        i29Var.setAlpha(0.0f);
        h29Var.addView(i29Var, j0f.c(-1.0f, -1));
        h29Var.setClipChildren(false);
        h29Var.setClipToPadding(false);
        h29Var.setOnClickListener(new au8(this, (byte) 4));
        r58 r58Var = new r58(this, (byte) 20);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(h29Var, r58Var);
        czc czcVar = new czc(getContext());
        this.r = czcVar;
        czcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = bjc.r(user);
        Locale locale = Locale.ROOT;
        czcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            czcVar.setCardNumber(czc.d(cardVar.address.toUpperCase(locale)));
        }
        czcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            czcVar.P.c(q, false, true);
        }
        czcVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final j29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bc8 bc8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                j29 j29Var = this.b;
                switch (b) {
                    case 0:
                        if (!j29Var.S) {
                            if (j29Var.e) {
                                pyc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), j29Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = j29Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!j29Var.c) {
                                    bc8Var = null;
                                } else {
                                    bc8Var = new bc8(j29Var, eVar2, cardVar2, (byte) 19);
                                }
                                pyc.P0(context, currentAccount2, str, false, bc8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!j29Var.S) {
                            if (j29Var.e) {
                                j29Var.V = new vy8(eVar2, (byte) 2);
                            } else if (j29Var.d) {
                                j29Var.V = new vy8(eVar2, (byte) 3);
                            } else if (j29Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                j29Var.V = new d29(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            j29Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        czcVar.setOnClickListener(new w10((byte) 1));
        czcVar.setAlpha(0.0f);
        h29Var.addView(czcVar, j0f.c(-2.0f, -2));
        t0d t0dVar = new t0d(eVar, czcVar, null, cardVar);
        this.s = t0dVar;
        h29Var.addView(t0dVar, j0f.c(-1.0f, -1));
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.G = jm0Var;
        jm0Var.h = new pqc(h29Var);
        jm0Var.i = h29Var;
        yx8 yx8Var = new yx8(getContext());
        this.w = yx8Var;
        hm0 c = jm0Var.c(yx8Var, new am0(lvb.d6, eVar.getResourceProvider()), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(22.0f));
        yx8Var.setBackground(c);
        x6f.b(yx8Var, 0.02f, 1.2f);
        b61 b61Var = new b61(eVar.getResourceProvider(), getContext(), true);
        b61Var.setUseWrapContent(true);
        b61Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        b61Var.setRoundRadius(19);
        if (z) {
            i = 2131742633;
        } else if (z2) {
            i = 2131742589;
        } else {
            i = 2131749022;
        }
        CharSequence M0 = ag6.M0(i, null);
        if (!z2) {
            b61Var.i(M0, false, true);
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            no2 no2Var = new no2(2131231963, 0);
            no2Var.c(pl.M(20.0f));
            no2Var.y = -1;
            append.setSpan(no2Var, 0, 1, 33);
            b61Var.i(append, false, true);
        }
        b61Var.setStateListAnimator(null);
        yx8Var.addView(b61Var, j0f.e(-2, -1, 17));
        yx8Var.setContentDescription(M0);
        yx8Var.setOnClickListener(new View.OnClickListener(this) {
            public final j29 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bc8 bc8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                j29 j29Var = this.b;
                switch (b) {
                    case 0:
                        if (!j29Var.S) {
                            if (j29Var.e) {
                                pyc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), j29Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = j29Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!j29Var.c) {
                                    bc8Var = null;
                                } else {
                                    bc8Var = new bc8(j29Var, eVar2, cardVar2, (byte) 19);
                                }
                                pyc.P0(context, currentAccount2, str, false, bc8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!j29Var.S) {
                            if (j29Var.e) {
                                j29Var.V = new vy8(eVar2, (byte) 2);
                            } else if (j29Var.d) {
                                j29Var.V = new vy8(eVar2, (byte) 3);
                            } else if (j29Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                j29Var.V = new d29(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            j29Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        yx8Var.setAlpha(0.0f);
        if (c()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        yx8Var.setVisibility(i2);
        h29Var.addView(yx8Var, j0f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setLineSpacing(pl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(ag6.M0(2131742615, null));
        } else if (user != null) {
            String k = bjc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = ag6.a0(null, null, 2131742617, k);
            } else {
                a0 = ag6.a0(null, null, 2131742618, k, c.x(czc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(ok5.b(a0, textView.getPaint()));
        }
        if (user != null) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        h29Var.addView(textView, j0f.e(-2, -2, 49));
    }

    public final void a(float f) {
        boolean z;
        long j;
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i == 0) {
            if (this.U) {
                return;
            }
            this.U = true;
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        czc czcVar = this.r;
        czcVar.getClass();
        czcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new e29(this, (byte) 1));
        this.P.addListener(new u7(this, f, (byte) 5));
        this.P.start();
    }

    public final void b() {
        if (!this.T) {
            this.T = true;
            this.r.setLayerType(0, null);
            this.b.setEjectProgress(0.0f);
            super.dismiss();
            this.s.p();
            this.F.a(null);
            this.H = null;
            if (this.V != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.V;
                this.V = null;
                pl.e3(runnable);
            }
        }
    }

    public final boolean c() {
        if (!this.c && !this.d && !this.e) {
            return false;
        }
        return true;
    }

    public final void d() {
        int i;
        boolean o = lvb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            h29 h29Var = this.h;
            if (h29Var.getWidth() > 0 && h29Var.getHeight() > 0) {
                o = pl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) h29Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) h29Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(lvb.p1(0.41f, i));
    }

    @Override
    public final void dismiss() {
        if (!this.T && !this.S) {
            this.S = true;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.w.setEnabled(false);
            if (this.h.isAttachedToWindow() && this.J != 0.0f) {
                a(0.0f);
            } else {
                b();
            }
        }
    }

    public final void e() {
        float f;
        float f2;
        float interpolation = j63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float i = zt2.i(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = j63.h.getInterpolation(i);
        if (this.L) {
            double d = 6.614378f * i;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * i)));
        } else {
            f = interpolation2;
        }
        czc czcVar = this.r;
        float width = czcVar.getWidth();
        float height = czcVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float T1 = pl.T1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float T12 = pl.T1(centerX, czcVar.getLeft() + f5, f);
        float T13 = pl.T1((f4 * interpolation) + (f3 - (f4 / 2.0f)), czcVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - T12;
        float f10 = f3 - T13;
        float T14 = pl.T1((((sin * f10) + (cos * f9)) / T1) + f5, f5, interpolation2);
        float T15 = pl.T1((((cos * f10) + ((-sin) * f9)) / T1) + f6, f6, interpolation2);
        float f11 = T14 - f5;
        float f12 = T15 - f6;
        czcVar.setPivotX(T14);
        czcVar.setPivotY(T15);
        czcVar.setScaleX(T1);
        czcVar.setScaleY(T1);
        czcVar.setRotation(f8);
        czcVar.setRotationX(35.0f * f7);
        czcVar.setTranslationX((((cos * f11) - (sin * f12)) * T1) + ((T12 - czcVar.getLeft()) - T14));
        czcVar.setTranslationY(cq1.h(cos, f12, sin * f11, T1, (T13 - czcVar.getTop()) - T15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        czcVar.setAlpha(f2);
        czcVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        yx8 yx8Var = this.w;
        yx8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-pl.M(8.0f)) * f13);
        yx8Var.setTranslationY(pl.M(16.0f) * f13);
        yx8Var.setScaleX(pl.T1(0.8f, 1.0f, interpolation2));
        yx8Var.setScaleY(pl.T1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        h29 h29Var = this.h;
        setContentView(h29Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        h29Var.setSystemUiVisibility(1792);
        pl.l3(h29Var, !lvb.I.o());
        pl.p3(window, !lvb.I.o());
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        d1a.d(new zo8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = zoc.a;
        poc.c(this.h);
    }
}
