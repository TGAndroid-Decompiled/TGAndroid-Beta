package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class bq6 extends FrameLayout {
    public static it4 y;
    public final ip a;
    public final ip b;
    public final vg0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final krd f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public bq6(Context context, krd krdVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        this.w = 0.0f;
        this.f = krdVar;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        ShapeDrawable I = ord.I(an.M(42.0f), -1);
        this.d = I;
        vg0Var.setBackground(I);
        vg0Var.u(an.M(30.0f), an.M(30.0f));
        boolean z = qo6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i8 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 15.0f;
        }
        if (z) {
            f2 = 15.0f;
        } else {
            f2 = 0.0f;
        }
        addView(vg0Var, tzg.d(42, 42.0f, i8, f, 11.0f, f2, 0.0f));
        ip ipVar = new ip(context, true, true, true);
        this.a = ipVar;
        d93 d93Var = d93.h;
        ipVar.b(0.4f, 350L, d93Var);
        ipVar.setScaleProperty(0.6f);
        ipVar.setTextSize(an.M(16.0f));
        ipVar.setEllipsizeByGradient(true);
        qsd.U(ipVar, ord.A6, krdVar);
        ipVar.setTypeface(an.o());
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ipVar.setGravity(i2);
        ipVar.getDrawable().N = an.q.x;
        e38.i(ipVar);
        boolean z2 = qo6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i9 = i3 | 48;
        if (z2) {
            i4 = 16;
        } else {
            i4 = 73;
        }
        float f3 = i4;
        if (z2) {
            i5 = 73;
        } else {
            i5 = 16;
        }
        addView(ipVar, tzg.d(-1, 22.0f, i9, f3, 10.0f, i5, 0.0f));
        ip ipVar2 = new ip(context, true, true, true);
        this.b = ipVar2;
        ipVar2.setScaleProperty(0.6f);
        ipVar2.b(0.4f, 350L, d93Var);
        ipVar2.setTextSize(an.M(14.0f));
        ipVar2.setEllipsizeByGradient(true);
        qsd.U(ipVar2, ord.u6, krdVar);
        if (qo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        ipVar2.setGravity(i6);
        boolean z3 = qo6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            i7 = 16;
        } else {
            i7 = 73;
        }
        addView(ipVar2, tzg.d(-1, 20.0f, i10, i7, 35.0f, z3 ? 73 : 16, 0.0f));
        vg0Var.setAlpha(this.w);
        ipVar.setAlpha(this.w);
        ipVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        int i2;
        boolean z3;
        boolean z4;
        float f;
        long j;
        String str;
        String str2;
        String str3;
        int i3;
        boolean z5;
        CharSequence charSequence;
        boolean z6;
        this.e = z;
        ip ipVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = p24.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), ipVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            if (this.h && !qo6.a0 && z2) {
                z6 = true;
            } else {
                z6 = false;
            }
            ipVar.c(charSequence, z6, true);
        }
        ip ipVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            String str4 = tL_messageMediaVenue.address;
            if (this.h && !qo6.a0 && z2) {
                z5 = true;
            } else {
                z5 = false;
            }
            ipVar2.c(str4, z5, true);
        }
        int i4 = i % 7;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            if (i4 != 5) {
                                i2 = -1285237;
                            } else {
                                i2 = -12338729;
                            }
                        } else {
                            i2 = -7900675;
                        }
                    } else {
                        i2 = -13187226;
                    }
                } else {
                    i2 = -12214795;
                }
            } else {
                i2 = -868277;
            }
        } else {
            i2 = -1351584;
        }
        vg0 vg0Var = this.c;
        if (tL_messageMediaVenue != null && (str3 = tL_messageMediaVenue.icon) != null) {
            if (!"pin".equals(str3) && !"city".equals(tL_messageMediaVenue.icon) && !"country".equals(tL_messageMediaVenue.icon) && !tL_messageMediaVenue.icon.startsWith("emoji")) {
                vg0Var.p(tL_messageMediaVenue.icon, null, null);
            } else {
                if ("city".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231648;
                } else if ("country".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231649;
                } else {
                    i3 = 2131232570;
                }
                Drawable mutate = getResources().getDrawable(i3).mutate();
                qsd.x(this, mutate, ord.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                kr2 kr2Var = new kr2(ord.I(an.M(42.0f), 0), mutate);
                int M = an.M(42.0f);
                int M2 = an.M(42.0f);
                kr2Var.h = M;
                kr2Var.n = M2;
                int M3 = an.M(24.0f);
                int M4 = an.M(24.0f);
                kr2Var.e = M3;
                kr2Var.f = M4;
                vg0Var.setImageDrawable(kr2Var);
            }
        }
        this.d.getPaint().setColor(i2);
        setWillNotDraw(false);
        if (tL_messageMediaVenue == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        setClickable(z3);
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (tL_messageMediaVenue == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        final float f2 = this.w;
        if (z4) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        final float f3 = f;
        final long abs = Math.abs(f2 - f3) * 150.0f;
        this.x = ValueAnimator.ofFloat(f2, f3);
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = (float) (SystemClock.elapsedRealtime() - elapsedRealtime);
                long j2 = abs;
                float f4 = 1.0f;
                float min = Math.min(Math.max(elapsedRealtime2 / ((float) j2), 0.0f), 1.0f);
                if (j2 > 0) {
                    f4 = min;
                }
                float V1 = an.V1(f2, f3, f4);
                bq6 bq6Var = bq6.this;
                bq6Var.w = V1;
                bq6Var.c.setAlpha(V1);
                bq6Var.a.setAlpha(bq6Var.w);
                bq6Var.b.setAlpha(bq6Var.w);
                bq6Var.invalidate();
            }
        });
        ValueAnimator valueAnimator2 = this.x;
        if (z4) {
            j = Long.MAX_VALUE;
        } else {
            j = abs;
        }
        valueAnimator2.setDuration(j);
        this.x.start();
        vg0Var.setAlpha(f2);
        ipVar.setAlpha(f2);
        ipVar2.setAlpha(f2);
        try {
            try {
                if (tL_messageMediaVenue == null) {
                    setContentDescription(null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (tL_messageMediaVenue != null && !TextUtils.isEmpty(tL_messageMediaVenue.title)) {
                        sb.append(tL_messageMediaVenue.title);
                    }
                    if (tL_messageMediaVenue != null) {
                        str = tL_messageMediaVenue.address;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append((CharSequence) str);
                    }
                    if (sb.length() > 0) {
                        str2 = sb.toString();
                    } else {
                        str2 = null;
                    }
                    setContentDescription(str2);
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            setContentDescription(null);
        }
        invalidate();
    }

    public vg0 getImageView() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Paint c;
        float M;
        float width;
        it4 it4Var = y;
        krd krdVar = this.f;
        if (it4Var == null) {
            it4 it4Var2 = new it4(getContext(), krdVar);
            y = it4Var2;
            it4Var2.setIsSingleCell(true);
        }
        if (getParent() instanceof ViewGroup) {
            i = ((ViewGroup) getParent()).indexOfChild(this);
        } else {
            i = 0;
        }
        it4 it4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M2 = an.M(56.0f);
        it4Var3.S = measuredWidth;
        it4Var3.T = measuredHeight;
        it4Var3.U = M2 * (-i);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(an.M(2.0f), g19.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            if (krdVar == null) {
                c = null;
            } else {
                c = krdVar.c("paintDivider");
            }
            if (c == null) {
                c = ord.h0;
            }
            Paint paint = c;
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(72.0f);
            }
            float height = getHeight() - 1;
            if (qo6.a0) {
                width = getWidth() - an.M(72.0f);
            } else {
                width = getWidth();
            }
            canvas.drawLine(M, height, width, getHeight() - 1, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.e ? 1 : 0), 1073741824));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
