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
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class u09 extends Dialog {
    public final RectF H;
    public final f45 I;
    public final en0 J;
    public Bitmap K;
    public ut5 L;
    public float M;
    public float N;
    public boolean O;
    public final oh2 P;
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
    public final kx8 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final RectF f;
    public final ju5 h;
    public final ti8 n;
    public final i0g r;
    public final y1g s;
    public final yi8 w;
    public final TextView x;
    public final Paint y;

    public u09(final e eVar, kx8 kx8Var, s8d s8dVar, final oud oudVar) {
        super(eVar.getParentActivity(), 2131755352);
        boolean z;
        boolean z2;
        boolean z3;
        int[] iArr;
        long j;
        boolean z4;
        long j2;
        int i;
        int i2;
        long j3;
        final byte b;
        int i3;
        boolean z5;
        int i4;
        String a0;
        int i5;
        RectF rectF = new RectF();
        this.f = rectF;
        this.y = new Paint(3);
        this.H = new RectF();
        f45 f45Var = new f45();
        this.I = f45Var;
        this.L = ut5.e;
        this.P = new oh2((byte) 20);
        this.Q = new RectF();
        this.R = new RectF();
        this.Z = new int[2];
        this.a = eVar;
        this.b = kx8Var;
        if (s8dVar != null && s8dVar.id == zhf.h(eVar.getCurrentAccount()).e()) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (s8dVar != null && !z && gg7.w1(eVar.getCurrentAccount()).r4.D0.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (s8dVar != null && !z && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.d = z3;
        kx8Var.getLocationOnScreen(new int[2]);
        rectF.set(kx8Var.w);
        rectF.offset(iArr[0], iArr[1]);
        pm.T(getWindow());
        ju5 ju5Var = new ju5((byte) 20, getContext(), this);
        this.h = ju5Var;
        ti8 ti8Var = new ti8((byte) 4, getContext(), this);
        this.n = ti8Var;
        ti8Var.setAlpha(0.0f);
        ju5Var.addView(ti8Var, g2i.c(-1.0f, -1));
        ju5Var.setClipChildren(false);
        ju5Var.setClipToPadding(false);
        ju5Var.setOnClickListener(new bo8(this, (byte) 10));
        s09 s09Var = new s09(this, (byte) 0);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(ju5Var, s09Var);
        i0g i0gVar = new i0g(getContext());
        this.r = i0gVar;
        i0gVar.setDiamondOnCard(true);
        int currentAccount = eVar.getCurrentAccount();
        String r = iif.r(s8dVar);
        Locale locale = Locale.ROOT;
        i0gVar.setCardHolder(r.toUpperCase(locale));
        if (!TextUtils.isEmpty(oudVar.address)) {
            i0gVar.setCardNumber(i0g.d(oudVar.address.toUpperCase(locale)));
        }
        long a = dci.a(oudVar);
        i0gVar.j(currentAccount, a);
        CharSequence s = c.F(currentAccount).s(a, false);
        if (!TextUtils.isEmpty(s)) {
            i0gVar.S.c(s, false, true);
        }
        if (TLObject.hasFlag(oudVar.flags, 4)) {
            j = oudVar.staked_balance;
        } else {
            j = 0;
        }
        if (TLObject.hasFlag(oudVar.flags, 4) && TLObject.hasFlag(oudVar.flags, 8)) {
            z4 = z;
            j2 = Math.max(0L, oudVar.monthly_profit);
        } else {
            z4 = z;
            j2 = 0;
        }
        i0gVar.k(j, j2);
        i0gVar.setCardOnClickListener(new View.OnClickListener(this) {
            public final u09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yy8 yy8Var;
                byte b2 = r4;
                oud oudVar2 = oudVar;
                e eVar2 = eVar;
                u09 u09Var = this.b;
                switch (b2) {
                    case 0:
                        if (!u09Var.V) {
                            if (u09Var.e) {
                                wzf.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), u09Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(oudVar2.address)) {
                                Context context = u09Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = oudVar2.address;
                                if (!u09Var.c) {
                                    yy8Var = null;
                                } else {
                                    yy8Var = new yy8(u09Var, eVar2, oudVar2, (byte) 2);
                                }
                                wzf.Z0(context, currentAccount2, str, false, yy8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!u09Var.V) {
                            if (u09Var.e) {
                                u09Var.Y = new ex8(eVar2, (byte) 3);
                            } else if (u09Var.d) {
                                u09Var.Y = new ex8(eVar2, (byte) 4);
                            } else if (u09Var.c && !TextUtils.isEmpty(oudVar2.address)) {
                                u09Var.Y = new r09(eVar2, oudVar2, (byte) 1);
                            } else {
                                return;
                            }
                            u09Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        i0gVar.setOnClickListener(new u20((byte) 1));
        i0gVar.setAlpha(0.0f);
        ju5Var.addView(i0gVar, g2i.c(-2.0f, -2));
        y1g y1gVar = new y1g(eVar, i0gVar, null, oudVar);
        this.s = y1gVar;
        ju5Var.addView(y1gVar, g2i.c(-1.0f, -1));
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.J = en0Var;
        en0Var.h = new xrf(ju5Var);
        en0Var.i = ju5Var;
        yi8 yi8Var = new yi8(getContext());
        this.w = yi8Var;
        cn0 c = en0Var.c(yi8Var, new vm0(ave.X5, eVar.getResourceProvider()), false);
        c.r(pm.M(8.0f));
        c.s(pm.M(22.0f));
        yi8Var.setBackground(c);
        u8i.b(yi8Var, 0.02f, 1.2f);
        k61 k61Var = new k61(eVar.getResourceProvider(), getContext(), true);
        k61Var.setUseWrapContent(true);
        k61Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        k61Var.setRoundRadius(19);
        if (z4) {
            i = 2131742447;
        } else if (z2) {
            i = 2131742402;
        } else {
            i = 2131748918;
        }
        CharSequence M0 = rf6.M0(i, null);
        if (!z2) {
            k61Var.i(M0, false, true);
            j3 = 0;
            i2 = -1;
            b = 1;
        } else {
            SpannableStringBuilder append = new SpannableStringBuilder("G  ").append(M0);
            fn2 fn2Var = new fn2(2131231970, 0);
            fn2Var.c(pm.M(20.0f));
            i2 = -1;
            fn2Var.y = -1;
            j3 = 0;
            b = 1;
            append.setSpan(fn2Var, 0, 1, 33);
            k61Var.i(append, false, true);
        }
        k61Var.setStateListAnimator(null);
        yi8Var.addView(k61Var, g2i.e(-2, i2, 17));
        yi8Var.setContentDescription(M0);
        yi8Var.setOnClickListener(new View.OnClickListener(this) {
            public final u09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yy8 yy8Var;
                byte b2 = b;
                oud oudVar2 = oudVar;
                e eVar2 = eVar;
                u09 u09Var = this.b;
                switch (b2) {
                    case 0:
                        if (!u09Var.V) {
                            if (u09Var.e) {
                                wzf.Y0(eVar2.getCurrentAccount(), eVar2.getResourceProvider(), u09Var.getContext());
                                return;
                            } else if (!TextUtils.isEmpty(oudVar2.address)) {
                                Context context = u09Var.getContext();
                                int currentAccount2 = eVar2.getCurrentAccount();
                                String str = oudVar2.address;
                                if (!u09Var.c) {
                                    yy8Var = null;
                                } else {
                                    yy8Var = new yy8(u09Var, eVar2, oudVar2, (byte) 2);
                                }
                                wzf.Z0(context, currentAccount2, str, false, yy8Var, eVar2.getResourceProvider());
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    default:
                        if (!u09Var.V) {
                            if (u09Var.e) {
                                u09Var.Y = new ex8(eVar2, (byte) 3);
                            } else if (u09Var.d) {
                                u09Var.Y = new ex8(eVar2, (byte) 4);
                            } else if (u09Var.c && !TextUtils.isEmpty(oudVar2.address)) {
                                u09Var.Y = new r09(eVar2, oudVar2, (byte) 1);
                            } else {
                                return;
                            }
                            u09Var.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        yi8Var.setAlpha(0.0f);
        if (c()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        yi8Var.setVisibility(i3);
        ju5Var.addView(yi8Var, g2i.e(-2, 60, 81));
        TextView textView = new TextView(getContext());
        this.x = textView;
        textView.setTextSize(14.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(18.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
        d();
        textView.setAlpha(0.0f);
        if (z4) {
            textView.setText(rf6.M0(2131742428, null));
        } else if (s8dVar != null) {
            String k = iif.k(s8dVar, true);
            long a2 = dci.a(oudVar);
            if (new BigDecimal(c.v(a2, false)).signum() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            String replace = c.z(i0g.e(a2).toString()).toString().replace(' ', (char) 160);
            int i6 = oudVar.flags;
            if (z5) {
                a0 = TLObject.hasFlag(i6, 4) ? rf6.a0(null, null, 2131742430, k) : null;
                i4 = 0;
            } else {
                if (TLObject.hasFlag(i6, 4)) {
                    long j4 = oudVar.staked_balance;
                    if (j4 > j3) {
                        i4 = 0;
                        a0 = rf6.a0(null, null, 2131742431, k, replace, c.z(vei.d(j4)).toString().replace(' ', (char) 160));
                    }
                }
                i4 = 0;
                a0 = rf6.a0(null, null, 2131742432, k, replace);
            }
            if (a0 != null) {
                textView.setText(wj5.b(a0, textView.getPaint()));
            }
            if (s8dVar == null && !TextUtils.isEmpty(textView.getText())) {
                i5 = i4;
            } else {
                i5 = 8;
            }
            textView.setVisibility(i5);
            ju5Var.addView(textView, g2i.e(-2, -2, 49));
        }
        i4 = 0;
        if (s8dVar == null) {
        }
        i5 = 8;
        textView.setVisibility(i5);
        ju5Var.addView(textView, g2i.e(-2, -2, 49));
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
        i0g i0gVar = this.r;
        i0gVar.getClass();
        i0gVar.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.S = ofFloat;
        if (i == 0) {
            j = 650;
        } else {
            j = 380;
        }
        ofFloat.setDuration(j);
        this.S.setInterpolator(new LinearInterpolator());
        this.S.addUpdateListener(new p09(this, (byte) 0));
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
                pm.h3(runnable);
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
        boolean o = ave.I.o();
        Bitmap bitmap = this.K;
        TextView textView = this.x;
        if (bitmap != null && !bitmap.isRecycled()) {
            ju5 ju5Var = this.h;
            if (ju5Var.getWidth() > 0 && ju5Var.getHeight() > 0) {
                o = pm.B(this.K.getPixel(Utilities.j((int) (((((float) (textView.getRight() + textView.getLeft())) / 2.0f) / ((float) ju5Var.getWidth())) * ((float) this.K.getWidth())), this.K.getWidth() - 1, 0), Utilities.j((int) (((((float) (textView.getBottom() + textView.getTop())) / 2.0f) / ((float) ju5Var.getHeight())) * ((float) this.K.getHeight())), this.K.getHeight() - 1, 0))) < 0.5f;
            }
        }
        if (o) {
            i = -1;
        } else {
            i = -16777216;
        }
        textView.setTextColor(ave.q1(0.41f, i));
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
        float interpolation = t43.g.getInterpolation(Math.max(0.0f, Math.min(1.0f, this.M / 0.4f)));
        float j = os2.j(this.M, 0.3f, 0.7f, 1.0f, 0.0f);
        float interpolation2 = t43.h.getInterpolation(j);
        if (this.O) {
            double d = 6.614378f * j;
            f = 1.0f - (((1.1338935f * ((float) Math.sin(d))) + ((float) Math.cos(d))) * ((float) Math.exp((-7.5f) * j)));
        } else {
            f = interpolation2;
        }
        i0g i0gVar = this.r;
        float width = i0gVar.getWidth();
        float height = i0gVar.getHeight();
        RectF rectF = this.f;
        float max = Math.max(0.2f, Math.min(1.0f, rectF.width() / Math.max(1.0f, height)));
        float V1 = pm.V1(max, 1.0f, f);
        float centerY = rectF.centerY();
        int[] iArr = this.Z;
        float f3 = centerY - iArr[1];
        float f4 = max * width;
        float centerX = rectF.centerX() - iArr[0];
        float f5 = width / 2.0f;
        float f6 = height / 2.0f;
        float V12 = pm.V1(centerX, i0gVar.getLeft() + f5, f);
        float V13 = pm.V1((f4 * interpolation) + (f3 - (f4 / 2.0f)), i0gVar.getTop() + f6, f);
        float f7 = 1.0f - f;
        float f8 = (-90.0f) * f7;
        double d2 = f8;
        float cos = (float) Math.cos(Math.toRadians(d2));
        float sin = (float) Math.sin(Math.toRadians(d2));
        float f9 = centerX - V12;
        float f10 = f3 - V13;
        float V14 = pm.V1((((sin * f10) + (cos * f9)) / V1) + f5, f5, interpolation2);
        float V15 = pm.V1((((cos * f10) + ((-sin) * f9)) / V1) + f6, f6, interpolation2);
        float f11 = V14 - f5;
        float f12 = V15 - f6;
        i0gVar.setPivotX(V14);
        i0gVar.setPivotY(V15);
        i0gVar.setScaleX(V1);
        i0gVar.setScaleY(V1);
        i0gVar.setRotation(f8);
        i0gVar.setRotationX(35.0f * f7);
        i0gVar.setTranslationX((((cos * f11) - (sin * f12)) * V1) + ((V12 - i0gVar.getLeft()) - V14));
        i0gVar.setTranslationY(vp1.g(cos, f12, sin * f11, V1, (V13 - i0gVar.getTop()) - V15));
        if (this.M > 0.0f) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        i0gVar.setAlpha(f2);
        i0gVar.setUseGyroscope(this.U * interpolation2);
        float f13 = 1.0f - interpolation2;
        this.N = Math.max(0.0f, f3 * f13);
        this.b.setEjectProgress(interpolation);
        this.n.setAlpha(this.M);
        this.s.setAlpha(interpolation2);
        yi8 yi8Var = this.w;
        yi8Var.setAlpha(interpolation2);
        TextView textView = this.x;
        textView.setAlpha(interpolation2);
        textView.setTranslationY((-pm.M(8.0f)) * f13);
        yi8Var.setTranslationY(pm.M(16.0f) * f13);
        yi8Var.setScaleX(pm.V1(0.8f, 1.0f, interpolation2));
        yi8Var.setScaleY(pm.V1(0.8f, 1.0f, interpolation2));
        this.h.invalidate();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ju5 ju5Var = this.h;
        setContentView(ju5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.width = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.flags = (attributes.flags & (-3)) | (-2147286784);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ju5Var.setSystemUiVisibility(1792);
        pm.o3(ju5Var, !ave.I.o());
        pm.s3(window, !ave.I.o());
    }

    @Override
    public final void show() {
        if (!pm.O1(getContext())) {
            return;
        }
        ny9.d(new un8(this, (byte) 7));
        super.show();
        WeakHashMap weakHashMap = fqf.a;
        vpf.c(this.h);
    }
}
