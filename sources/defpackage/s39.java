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
public final class s39 extends Dialog {
    public final RectF E;
    public final r45 F;
    public final tm0 G;
    public Bitmap H;
    public xv5 I;
    public float J;
    public float K;
    public boolean L;
    public final wo3 M;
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
    public final j09 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final q39 h;
    public final r39 n;
    public final tzc r;
    public final k1d s;
    public final dz8 w;
    public final TextView x;
    public final Paint y;

    public s39(final e eVar, j09 j09Var, TLRPC.User user, final TL_wallet.card cardVar) {
        super(eVar.getParentActivity(), 2131755352);
        String a0;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.E = new RectF();
        r45 r45Var = new r45();
        this.F = r45Var;
        this.I = xv5.e;
        this.M = new wo3((byte) 8);
        this.N = new RectF();
        this.O = new RectF();
        this.W = new int[2];
        this.a = eVar;
        this.b = j09Var;
        boolean z = user != null && user.id == djc.h(eVar.getCurrentAccount()).e();
        this.e = z;
        boolean z2 = (user == null || z || !li7.s1(eVar.getCurrentAccount()).n4.w0.f) ? false : true;
        this.c = z2;
        this.d = (user == null || z || z2) ? false : true;
        int[] iArr = new int[2];
        j09Var.getLocationOnScreen(iArr);
        rectF.set(j09Var.w);
        rectF.offset(iArr[0], iArr[1]);
        am.T(getWindow());
        q39 q39Var = new q39(this, getContext());
        this.h = q39Var;
        r39 r39Var = new r39(this, getContext());
        this.n = r39Var;
        r39Var.setAlpha(0.0f);
        q39Var.addView(r39Var, b1f.c(-1.0f, -1));
        q39Var.setClipChildren(false);
        q39Var.setClipToPadding(false);
        q39Var.setOnClickListener(new mt8(this, (byte) 7));
        e68 e68Var = new e68(this, (byte) 21);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(q39Var, e68Var);
        tzc tzcVar = new tzc(getContext());
        this.r = tzcVar;
        tzcVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = rjc.r(user);
        Locale locale = Locale.ROOT;
        tzcVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(cardVar.address)) {
            tzcVar.setCardNumber(tzc.d(cardVar.address.toUpperCase(locale)));
        }
        tzcVar.j(currentAccount, cardVar.balance);
        CharSequence q = c.D(currentAccount).q(cardVar.balance, false);
        if (!TextUtils.isEmpty(q)) {
            tzcVar.P.c(q, false, true);
        }
        tzcVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final s39 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                p98 p98Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                s39 s39Var = this.b;
                switch (b) {
                    case 0:
                        if (!s39Var.S) {
                            if (s39Var.e) {
                                hzc.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), s39Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = s39Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!s39Var.c) {
                                    p98Var = null;
                                } else {
                                    p98Var = new p98(s39Var, eVar2, cardVar2, (byte) 20);
                                }
                                hzc.Q0(context, currentAccount2, str, false, p98Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!s39Var.S) {
                            if (s39Var.e) {
                                s39Var.V = new c09(eVar2, (byte) 3);
                            } else if (s39Var.d) {
                                s39Var.V = new c09(eVar2, (byte) 4);
                            } else if (s39Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                s39Var.V = new m39(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            s39Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        tzcVar.setOnClickListener(new f20((byte) 1));
        tzcVar.setAlpha(0.0f);
        q39Var.addView(tzcVar, b1f.c(-2.0f, -2));
        k1d k1dVar = new k1d(eVar, tzcVar, null, cardVar);
        this.s = k1dVar;
        q39Var.addView(k1dVar, b1f.c(-1.0f, -1));
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.G = tm0Var;
        tm0Var.h = new frc(q39Var);
        tm0Var.i = q39Var;
        dz8 dz8Var = new dz8(getContext());
        this.w = dz8Var;
        rm0 c = tm0Var.c(dz8Var, new km0(jwb.d6, eVar.getResourceProvider()), false);
        c.r(am.M(8.0f));
        c.s(am.M(22.0f));
        dz8Var.setBackground(c);
        n7f.b(dz8Var, 0.02f, 1.2f);
        l61 l61Var = new l61(eVar.getResourceProvider(), getContext(), true);
        l61Var.setUseWrapContent(true);
        l61Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        l61Var.setRoundRadius(19);
        CharSequence M0 = jh6.M0(z ? 2131742611 : z2 ? 2131742567 : 2131749006, null);
        if (!z2) {
            l61Var.i(M0, false, true);
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            wo2 wo2Var = new wo2(2131231965, 0);
            wo2Var.c(am.M(20.0f));
            wo2Var.y = -1;
            append.setSpan(wo2Var, 0, 1, 33);
            l61Var.i(append, false, true);
        }
        l61Var.setStateListAnimator(null);
        dz8Var.addView(l61Var, b1f.e(-2, -1, 17));
        dz8Var.setContentDescription(M0);
        dz8Var.setOnClickListener(new View.OnClickListener(this) {
            public final s39 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                p98 p98Var;
                byte b = r4;
                TL_wallet.card cardVar2 = cardVar;
                e eVar2 = eVar;
                s39 s39Var = this.b;
                switch (b) {
                    case 0:
                        if (!s39Var.S) {
                            if (s39Var.e) {
                                hzc.P0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), s39Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(cardVar2.address)) {
                                Context context = s39Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = cardVar2.address;
                                if (!s39Var.c) {
                                    p98Var = null;
                                } else {
                                    p98Var = new p98(s39Var, eVar2, cardVar2, (byte) 20);
                                }
                                hzc.Q0(context, currentAccount2, str, false, p98Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!s39Var.S) {
                            if (s39Var.e) {
                                s39Var.V = new c09(eVar2, (byte) 3);
                            } else if (s39Var.d) {
                                s39Var.V = new c09(eVar2, (byte) 4);
                            } else if (s39Var.c && !TextUtils.isEmpty(cardVar2.address)) {
                                s39Var.V = new m39(eVar2, cardVar2, (byte) 1);
                            } else {
                                return;
                            }
                            s39Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        dz8Var.setAlpha(0.0f);
        dz8Var.setVisibility(c() ? 0 : 8);
        q39Var.addView(dz8Var, b1f.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        textView.setLineSpacing(am.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z) {
            textView.setText(jh6.M0(2131742593, null));
        } else if (user != null) {
            String k = rjc.k(user, true);
            if (new BigDecimal(c.t(cardVar.balance, false)).signum() == 0) {
                a0 = jh6.a0(null, null, 2131742595, k);
            } else {
                a0 = jh6.a0(null, null, 2131742596, k, c.x(tzc.e(cardVar.balance).toString()).toString().replace(' ', (char) 160));
            }
            textView.setText(xl5.b(a0, textView.getPaint()));
        }
        textView.setVisibility(user != null ? 0 : 8);
        q39Var.addView(textView, b1f.e(-2, -2, 49));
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
        tzc tzcVar = this.r;
        tzcVar.getClass();
        tzcVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
        this.P = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new n39(this, (byte) 1));
        this.P.addListener(new v7(this, f, (byte) 5));
        this.P.start();
    }

    public final void b() {
        if (!this.T) {
            this.T = true;
            this.r.setLayerType(0, null);
            this.b.setEjectProgress(0.0f);
            super.dismiss();
            this.s.p();
            this.F.b(null);
            this.H = null;
            if (this.V != null && this.a.getParentActivity() != null) {
                Runnable runnable = this.V;
                this.V = null;
                am.f3(runnable);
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
        boolean o = jwb.I.o();
        Bitmap bitmap = this.H;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            q39 q39Var = this.h;
            if (q39Var.getWidth() > 0 && q39Var.getHeight() > 0) {
                o = am.B(this.H.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) q39Var.getWidth())) * ((float) this.H.getWidth())), this.H.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) q39Var.getHeight())) * ((float) this.H.getHeight())), this.H.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(jwb.r1(0.41f, i));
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
        float interpolation = r63.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.J / 0.4f)));
        float h = ku2.h(this.J, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = r63.h.getInterpolation(h);
        if (this.L) {
            double d = 6.614378f * h;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * h)));
        } else {
            f = interpolation2;
        }
        tzc tzcVar = this.r;
        float width = tzcVar.getWidth();
        float height = tzcVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float U1 = am.U1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.W;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float U12 = am.U1(centerX, tzcVar.getLeft() + f5, f);
        float U13 = am.U1((f4 * interpolation) + (f3 - (f4 / 2.0f)), tzcVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - U12;
        float f10 = f3 - U13;
        float U14 = am.U1((((sin * f10) + (cos * f9)) / U1) + f5, f5, interpolation2);
        float U15 = am.U1((((cos * f10) + ((-sin) * f9)) / U1) + f6, f6, interpolation2);
        float f11 = U14 - f5;
        float f12 = U15 - f6;
        tzcVar.setPivotX(U14);
        tzcVar.setPivotY(U15);
        tzcVar.setScaleX(U1);
        tzcVar.setScaleY(U1);
        tzcVar.setRotation(f8);
        tzcVar.setRotationX(35.0f * f7);
        tzcVar.setTranslationX((((cos * f11) - (sin * f12)) * U1) + ((U12 - tzcVar.getLeft()) - U14));
        tzcVar.setTranslationY(kq1.i(cos, f12, sin * f11, U1, (U13 - tzcVar.getTop()) - U15));
        if (this.J > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        tzcVar.setAlpha(f2);
        tzcVar.setUseGyroscope(this.R * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.K = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.J);
        this.s.setAlpha(interpolation2);
        dz8 dz8Var = this.w;
        dz8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-am.M(8.0f)) * f13);
        dz8Var.setTranslationY(am.M(16.0f) * f13);
        dz8Var.setScaleX(am.U1(0.8f, 1.0f, interpolation2));
        dz8Var.setScaleY(am.U1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        q39 q39Var = this.h;
        setContentView(q39Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        q39Var.setSystemUiVisibility(1792);
        am.m3(q39Var, !jwb.I.o());
        am.q3(window, !jwb.I.o());
    }

    @Override
    public final void show() {
        if (!am.N1(getContext())) {
            return;
        }
        a2a.d(new cq8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = qpc.a;
        gpc.c(this.h);
    }
}
