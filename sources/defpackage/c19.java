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
public final class c19 extends Dialog {
    public final RectF E;
    public final y25 F;
    public final jm0 G;
    public Bitmap H;
    public gu5 I;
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
    public final ux8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final a19 h;
    public final b19 n;
    public final lxc r;
    public final ezc s;
    public final sw8 w;
    public final TextView x;
    public final Paint y;

    public c19(final e eVar, ux8 ux8Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        boolean z;
        boolean z2;
        boolean z3;
        int[] iArr;
        int i;
        int i2;
        int i3;
        String a0;
        int i4;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        y25 y25Var = new y25();
        this.F = y25Var;
        this.I = gu5.e;
        this.M = new oo3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = ux8Var;
        if (user != null && user.id == ygc.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && ah7.s1(eVar.getCurrentAccount()).n4.w0.f) {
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
        ux8Var.getLocationOnScreen(new int[2]);
        rectF.set(ux8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        pl.T(getWindow());
        a19 a19Var = new a19(this, getContext());
        this.h = a19Var;
        b19 b19Var = new b19(this, getContext());
        this.n = b19Var;
        b19Var.setAlpha(0.0f);
        a19Var.addView(b19Var, sye.c(-1.0f, -1));
        a19Var.setClipChildren(false);
        a19Var.setClipToPadding(false);
        a19Var.setOnClickListener(new xs8(this, (byte) 3));
        i48 i48Var = new i48(this, (byte) 20);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(a19Var, i48Var);
        lxc lxcVar = new lxc(getContext());
        this.r = lxcVar;
        lxcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = mhc.r(user);
        Locale locale = Locale.ROOT;
        lxcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            lxcVar.setCardNumber(lxc.d(cardVar.address.toUpperCase(locale)));
        }
        lxcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            lxcVar.P.c(q, false, true);
        }
        lxcVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final c19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bb8 bb8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                c19 c19Var = this.b;
                switch (b) {
                    case 0:
                        if (!c19Var.S) {
                            if (c19Var.e) {
                                ywc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), c19Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = c19Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!c19Var.c) {
                                    bb8Var = null;
                                } else {
                                    bb8Var = new bb8(c19Var, eVar2, cardVar2, (byte) 18);
                                }
                                ywc.P0(context, currentAccount2, str, false, bb8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!c19Var.S) {
                            if (c19Var.e) {
                                c19Var.V = new ox8(eVar2, (byte) 2);
                            } else if (c19Var.d) {
                                c19Var.V = new ox8(eVar2, (byte) 3);
                            } else if (c19Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                c19Var.V = new w09(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            c19Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        lxcVar.setOnClickListener(new w10((byte) 1));
        lxcVar.setAlpha(0.0f);
        a19Var.addView(lxcVar, sye.c(-2.0f, -2));
        ezc ezcVar = new ezc(eVar, lxcVar, null, cardVar);
        this.s = ezcVar;
        a19Var.addView(ezcVar, sye.c(-1.0f, -1));
        jm0 jm0Var = new jm0(y25Var, y25Var, y25Var);
        this.G = jm0Var;
        jm0Var.h = new zoc(a19Var);
        jm0Var.i = a19Var;
        sw8 sw8Var = new sw8(getContext());
        this.w = sw8Var;
        hm0 c = jm0Var.c(sw8Var, new am0(wtb.d6, eVar.getResourceProvider()), false);
        c.r(pl.M(8.0f));
        c.s(pl.M(22.0f));
        sw8Var.setBackground(c);
        d5f.b(sw8Var, 0.02f, 1.2f);
        b61 b61Var = new b61(eVar.getResourceProvider(), getContext(), true);
        b61Var.setUseWrapContent(true);
        b61Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        b61Var.setRoundRadius(19);
        if (z) {
            i = 2131742676;
        } else if (z2) {
            i = 2131742632;
        } else {
            i = 2131749022;
        }
        CharSequence M0 = qf6.M0(i, null);
        if (!z2) {
            b61Var.i(M0, false, true);
            i2 = -1;
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            no2 no2Var = new no2(2131231963, 0);
            no2Var.c(pl.M(20.0f));
            i2 = -1;
            no2Var.y = -1;
            append.setSpan(no2Var, 0, 1, 33);
            b61Var.i(append, false, true);
        }
        b61Var.setStateListAnimator(null);
        sw8Var.addView(b61Var, sye.e(-2, i2, 17));
        sw8Var.setContentDescription(M0);
        sw8Var.setOnClickListener(new View.OnClickListener(this) {
            public final c19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                bb8 bb8Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                c19 c19Var = this.b;
                switch (b) {
                    case 0:
                        if (!c19Var.S) {
                            if (c19Var.e) {
                                ywc.O0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), c19Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = c19Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!c19Var.c) {
                                    bb8Var = null;
                                } else {
                                    bb8Var = new bb8(c19Var, eVar2, cardVar2, (byte) 18);
                                }
                                ywc.P0(context, currentAccount2, str, false, bb8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!c19Var.S) {
                            if (c19Var.e) {
                                c19Var.V = new ox8(eVar2, (byte) 2);
                            } else if (c19Var.d) {
                                c19Var.V = new ox8(eVar2, (byte) 3);
                            } else if (c19Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                c19Var.V = new w09(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            c19Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        sw8Var.setAlpha(0.0f);
        if (c()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        sw8Var.setVisibility(i3);
        a19Var.addView(sw8Var, sye.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setLineSpacing(pl.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(qf6.M0(2131742658, null));
        } else if (user != null) {
            String k = mhc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = qf6.a0(null, null, 2131742660, k);
            } else {
                a0 = qf6.a0(null, null, 2131742661, k, c.x(lxc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(gk5.b(a0, textView.getPaint()));
        }
        if (user != null) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        textView.setVisibility(i4);
        a19Var.addView(textView, sye.e(-2, -2, 49));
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
        lxc lxcVar = this.r;
        lxcVar.getClass();
        lxcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new x09(this, (byte) 1));
        this.P.addListener(new t7(this, f, (byte) 5));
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
        boolean o = wtb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            a19 a19Var = this.h;
            if (a19Var.getWidth() > 0 && a19Var.getHeight() > 0) {
                o = pl.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) a19Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) a19Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(wtb.p1(0.41f, i));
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
        float interpolation = k63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float max = Math.max(0.0f, Math.min(1.0f, (this.J - 0.3f) / 0.7f));
        float interpolation2 = k63.h.getInterpolation(max);
        if (this.L) {
            double d = 6.614378f * max;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * max)));
        } else {
            f = interpolation2;
        }
        lxc lxcVar = this.r;
        float width = lxcVar.getWidth();
        float height = lxcVar.getHeight();
        RectF rectF = this.f;
        float max2 = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float T1 = pl.T1(max2, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max2 * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float T12 = pl.T1(centerX, lxcVar.getLeft() + f5, f);
        float T13 = pl.T1((f4 * interpolation) + (f3 - (f4 / 2.0f)), lxcVar.getTop() + f6, f);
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
        lxcVar.setPivotX(T14);
        lxcVar.setPivotY(T15);
        lxcVar.setScaleX(T1);
        lxcVar.setScaleY(T1);
        lxcVar.setRotation(f8);
        lxcVar.setRotationX(35.0f * f7);
        lxcVar.setTranslationX((((cos * f11) - (sin * f12)) * T1) + ((T12 - lxcVar.getLeft()) - T14));
        lxcVar.setTranslationY(dq1.h(cos, f12, sin * f11, T1, (T13 - lxcVar.getTop()) - T15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        lxcVar.setAlpha(f2);
        lxcVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        sw8 sw8Var = this.w;
        sw8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-pl.M(8.0f)) * f13);
        sw8Var.setTranslationY(pl.M(16.0f) * f13);
        sw8Var.setScaleX(pl.T1(0.8f, 1.0f, interpolation2));
        sw8Var.setScaleY(pl.T1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        a19 a19Var = this.h;
        setContentView(a19Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        a19Var.setSystemUiVisibility(1792);
        pl.l3(a19Var, !wtb.I.o());
        pl.p3(window, !wtb.I.o());
    }

    @Override
    public final void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        wz9.d(new rn8(this, (byte) 6));
        super.show();
        WeakHashMap weakHashMap = knc.a;
        anc.c(this.h);
    }
}
