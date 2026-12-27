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
public final class gd9 extends Dialog {
    public final RectF H;
    public final ab5 I;
    public final go0 J;
    public Bitmap K;
    public t26 L;
    public float M;
    public float N;
    public boolean O;
    public final t63 P;
    public final RectF Q;
    public final RectF R;
    public ValueAnimator S;
    public ValueAnimator T;
    public float U;
    public boolean V;
    public boolean W;
    public boolean X;
    public Runnable Y;
    public final int[] Z;
    public final e a;
    public final q99 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final ed9 h;
    public final fd9 n;
    public final cye r;
    public final uze s;
    public final k79 w;
    public final TextView x;
    public final Paint y;

    public gd9(final e eVar, q99 q99Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        boolean z;
        boolean z2;
        boolean z3;
        int[] iArr;
        long j;
        long j2;
        int i;
        final byte b;
        int i2;
        boolean z4;
        int i3;
        String a0;
        int i4;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        ab5 ab5Var = new ab5();
        this.I = ab5Var;
        this.L = t26.e;
        this.P = new t63((byte) 13);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = q99Var;
        if (user != null && user.id == mfe.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (user != null && !z && kq7.w1(eVar.getCurrentAccount()).r4.D0.f) {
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
        q99Var.getLocationOnScreen(new int[2]);
        rectF.set(q99Var.w);
        rectF.offset(iArr[0], iArr[1]);
        an.T(getWindow());
        ed9 ed9Var = new ed9(this, getContext());
        this.h = ed9Var;
        fd9 fd9Var = new fd9(this, getContext());
        this.n = fd9Var;
        fd9Var.setAlpha(0.0f);
        ed9Var.addView(fd9Var, tzg.c(-1.0f, -1));
        ed9Var.setClipChildren(false);
        ed9Var.setClipToPadding(false);
        ed9Var.setOnClickListener(new pz8(this, (byte) 10));
        ha8 ha8Var = new ha8(this, (byte) 26);
        WeakHashMap weakHashMap = sne.a;
        kne.i(ed9Var, ha8Var);
        cye cyeVar = new cye(getContext());
        this.r = cyeVar;
        cyeVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = zfe.r(user);
        Locale locale = Locale.ROOT;
        cyeVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            cyeVar.setCardNumber(cye.d(cardVar.address.toUpperCase(locale)));
        }
        long j3 = cardVar.totalBalance();
        cyeVar.j(currentAccount, j3);
        CharSequence s = c.F(currentAccount).s(j3, false);
        if (!TextUtils.isEmpty(s)) {
            cyeVar.S.c(s, false, true);
        }
        if (cardVar.hasStakedBalance()) {
            j = cardVar.staked_balance;
        } else {
            j = 0;
        }
        if (cardVar.hasStakedBalance() && cardVar.hasMonthlyProfit()) {
            j2 = Math.max(0L, cardVar.monthly_profit);
        } else {
            j2 = 0;
        }
        cyeVar.k(j, j2);
        cyeVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final gd9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zc9 zc9Var;
                byte b2 = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                gd9 gd9Var = this.b;
                switch (b2) {
                    case 0:
                        if (!gd9Var.V) {
                            if (gd9Var.e) {
                                pxe.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), gd9Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = gd9Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!gd9Var.c) {
                                    zc9Var = null;
                                } else {
                                    zc9Var = new zc9(gd9Var, eVar2, cardVar2, (byte) 0);
                                }
                                pxe.Z0(context, currentAccount2, str, false, zc9Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!gd9Var.V) {
                            if (gd9Var.e) {
                                gd9Var.Y = new k99(eVar2, (byte) 3);
                            } else if (gd9Var.d) {
                                gd9Var.Y = new k99(eVar2, (byte) 4);
                            } else if (gd9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                gd9Var.Y = new ad9(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            gd9Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        cyeVar.setOnClickListener(new o30((byte) 1));
        cyeVar.setAlpha(0.0f);
        ed9Var.addView(cyeVar, tzg.c(-2.0f, -2));
        uze uzeVar = new uze(eVar, cyeVar, null, cardVar);
        this.s = uzeVar;
        ed9Var.addView(uzeVar, tzg.c(-1.0f, -1));
        go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
        this.J = go0Var;
        go0Var.h = new ipe(ed9Var);
        go0Var.i = ed9Var;
        k79 k79Var = new k79(getContext());
        this.w = k79Var;
        eo0 c = go0Var.c(k79Var, new xn0(ord.X5, eVar.getResourceProvider()), false);
        c.r(an.M(8.0f));
        c.s(an.M(22.0f));
        k79Var.setBackground(c);
        m6h.b(k79Var, 0.02f, 1.2f);
        z71 z71Var = new z71(eVar.getResourceProvider(), getContext(), true);
        z71Var.setUseWrapContent(true);
        z71Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        z71Var.setRoundRadius(19);
        if (z) {
            i = 2131742484;
        } else if (z2) {
            i = 2131742439;
        } else {
            i = 2131748918;
        }
        CharSequence M0 = qo6.M0(i, null);
        if (!z2) {
            z71Var.i(M0, false, true);
            b = 1;
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            hr2 hr2Var = new hr2(2131231970, 0);
            hr2Var.c(an.M(20.0f));
            hr2Var.y = -1;
            b = 1;
            append.setSpan(hr2Var, 0, 1, 33);
            z71Var.i(append, false, true);
        }
        z71Var.setStateListAnimator(null);
        k79Var.addView(z71Var, tzg.e(-2, -1, 17));
        k79Var.setContentDescription(M0);
        k79Var.setOnClickListener(new View.OnClickListener(this) {
            public final gd9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                zc9 zc9Var;
                byte b2 = b;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                gd9 gd9Var = this.b;
                switch (b2) {
                    case 0:
                        if (!gd9Var.V) {
                            if (gd9Var.e) {
                                pxe.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), gd9Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = gd9Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!gd9Var.c) {
                                    zc9Var = null;
                                } else {
                                    zc9Var = new zc9(gd9Var, eVar2, cardVar2, (byte) 0);
                                }
                                pxe.Z0(context, currentAccount2, str, false, zc9Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!gd9Var.V) {
                            if (gd9Var.e) {
                                gd9Var.Y = new k99(eVar2, (byte) 3);
                            } else if (gd9Var.d) {
                                gd9Var.Y = new k99(eVar2, (byte) 4);
                            } else if (gd9Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                gd9Var.Y = new ad9(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            gd9Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        k79Var.setAlpha(0.0f);
        if (c()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        k79Var.setVisibility(i2);
        ed9Var.addView(k79Var, tzg.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setLineSpacing(an.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(qo6.M0(2131742465, null));
        } else if (user != null) {
            String k = zfe.k(user, true);
            long j4 = cardVar.totalBalance();
            if (new BigDecimal(c.v(j4, false)).signum() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            String replace = c.z(cye.e(j4).toString()).toString().replace(' ', (char) 160);
            if (z4) {
                a0 = cardVar.hasStakedBalance() ? qo6.a0(null, null, 2131742467, k) : null;
                i3 = 0;
            } else {
                if (cardVar.hasStakedBalance()) {
                    long j5 = cardVar.staked_balance;
                    if (j5 > 0) {
                        i3 = 0;
                        a0 = qo6.a0(null, null, 2131742468, k, replace, c.z(u1f.d(j5)).toString().replace(' ', (char) 160));
                    }
                }
                i3 = 0;
                a0 = qo6.a0(null, null, 2131742469, k, replace);
            }
            if (a0 != null) {
                textView.setText(ns5.b(a0, textView.getPaint()));
            }
            if (user == null && !TextUtils.isEmpty(textView.getText())) {
                i4 = i3;
            } else {
                i4 = 8;
            }
            textView.setVisibility(i4);
            ed9Var.addView(textView, tzg.e(-2, -2, 49));
        }
        i3 = 0;
        if (user == null) {
        }
        i4 = 8;
        textView.setVisibility(i4);
        ed9Var.addView(textView, tzg.e(-2, -2, 49));
    }

    public final void a(float f) {
        boolean z;
        long j;
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i == 0) {
            if (this.X) {
                return;
            }
            this.X = true;
            z = true;
        } else {
            z = false;
        }
        this.O = z;
        cye cyeVar = this.r;
        cyeVar.getClass();
        cyeVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new bd9(this, (byte) 1));
        this.S.addListener(new v7(this, f, (byte) 5));
        this.S.start();
    }

    public final void b() {
        if (!this.W) {
            this.W = true;
            this.r.setLayerType(0, null);
            this.b.setEjectProgress(0.0f);
            super.dismiss();
            this.s.p();
            this.I.b(null);
            this.K = null;
            if (this.Y != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.Y;
                this.Y = null;
                an.h3(runnable);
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
        boolean o = ord.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            ed9 ed9Var = this.h;
            if (ed9Var.getWidth() > 0 && ed9Var.getHeight() > 0) {
                o = an.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) ed9Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) ed9Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(ord.q1(0.41f, i));
    }

    @Override
    public final void dismiss() {
        if (!this.W && !this.V) {
            this.V = true;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.w.setEnabled(false);
            if (this.h.isAttachedToWindow() && this.M != 0.0f) {
                a(0.0f);
            } else {
                b();
            }
        }
    }

    public final void e() {
        float f;
        float f2;
        float interpolation = d93.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = sw2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = d93.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        cye cyeVar = this.r;
        float width = cyeVar.getWidth();
        float height = cyeVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float V1 = an.V1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float V12 = an.V1(centerX, cyeVar.getLeft() + f5, f);
        float V13 = an.V1((f4 * interpolation) + (f3 - (f4 / 2.0f)), cyeVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - V12;
        float f10 = f3 - V13;
        float V14 = an.V1((((sin * f10) + (cos * f9)) / V1) + f5, f5, interpolation2);
        float V15 = an.V1((((cos * f10) + ((-sin) * f9)) / V1) + f6, f6, interpolation2);
        float f11 = V14 - f5;
        float f12 = V15 - f6;
        cyeVar.setPivotX(V14);
        cyeVar.setPivotY(V15);
        cyeVar.setScaleX(V1);
        cyeVar.setScaleY(V1);
        cyeVar.setRotation(f8);
        cyeVar.setRotationX(35.0f * f7);
        cyeVar.setTranslationX((((cos * f11) - (sin * f12)) * V1) + ((V12 - cyeVar.getLeft()) - V14));
        cyeVar.setTranslationY(xr1.g(cos, f12, sin * f11, V1, (V13 - cyeVar.getTop()) - V15));
        if (this.M > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        cyeVar.setAlpha(f2);
        cyeVar.setUseGyroscope(this.U * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        k79 k79Var = this.w;
        k79Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-an.M(8.0f)) * f13);
        k79Var.setTranslationY(an.M(16.0f) * f13);
        k79Var.setScaleX(an.V1(0.8f, 1.0f, interpolation2));
        k79Var.setScaleY(an.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ed9 ed9Var = this.h;
        setContentView(ed9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ed9Var.setSystemUiVisibility(1792);
        an.o3(ed9Var, !ord.I.o());
        an.s3(window, !ord.I.o());
    }

    @Override
    public final void show() {
        if (!an.O1(getContext())) {
            return;
        }
        ica.d(new hz8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = sne.a;
        ine.c(this.h);
    }
}
