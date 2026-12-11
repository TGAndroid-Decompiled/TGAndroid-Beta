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
public final class ti6 extends FrameLayout {
    public static ao4 y;
    public final io a;
    public final io b;
    public final lf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final ewb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public ti6(Context context, ewb ewbVar) {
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
        this.f = ewbVar;
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        ShapeDrawable K = jwb.K(am.M(42.0f), -1);
        this.d = K;
        lf0Var.setBackground(K);
        lf0Var.u(am.M(30.0f), am.M(30.0f));
        boolean z = jh6.a0;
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
        addView(lf0Var, b1f.d(42, 42.0f, i8, f, 11.0f, f2, 0.0f));
        io ioVar = new io(context, true, true, true);
        this.a = ioVar;
        r63 r63Var = r63.h;
        ioVar.b(0.4f, 350L, r63Var);
        ioVar.setScaleProperty(0.6f);
        ioVar.setTextSize(am.M(16.0f));
        ioVar.setEllipsizeByGradient(true);
        hxb.U(ioVar, jwb.G6, ewbVar);
        ioVar.setTypeface(am.o());
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ioVar.setGravity(i2);
        ioVar.getDrawable().N = am.q.x;
        ru7.i(ioVar);
        boolean z2 = jh6.a0;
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
        addView(ioVar, b1f.d(-1, 22.0f, i9, f3, 10.0f, i5, 0.0f));
        io ioVar2 = new io(context, true, true, true);
        this.b = ioVar2;
        ioVar2.setScaleProperty(0.6f);
        ioVar2.b(0.4f, 350L, r63Var);
        ioVar2.setTextSize(am.M(14.0f));
        ioVar2.setEllipsizeByGradient(true);
        hxb.U(ioVar2, jwb.A6, ewbVar);
        if (jh6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        ioVar2.setGravity(i6);
        boolean z3 = jh6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            i7 = 16;
        } else {
            i7 = 73;
        }
        addView(ioVar2, b1f.d(-1, 20.0f, i10, i7, 35.0f, z3 ? 73 : 16, 0.0f));
        lf0Var.setAlpha(this.w);
        ioVar.setAlpha(this.w);
        ioVar2.setAlpha(this.w);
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
        io ioVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = ay3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), ioVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            if (this.h && !jh6.a0 && z2) {
                z6 = true;
            } else {
                z6 = false;
            }
            ioVar.c(charSequence, z6, true);
        }
        io ioVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            String str4 = tL_messageMediaVenue.address;
            if (this.h && !jh6.a0 && z2) {
                z5 = true;
            } else {
                z5 = false;
            }
            ioVar2.c(str4, z5, true);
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
        lf0 lf0Var = this.c;
        if (tL_messageMediaVenue != null && (str3 = tL_messageMediaVenue.icon) != null) {
            if (!"pin".equals(str3) && !"city".equals(tL_messageMediaVenue.icon) && !"country".equals(tL_messageMediaVenue.icon) && !tL_messageMediaVenue.icon.startsWith("emoji")) {
                lf0Var.p(tL_messageMediaVenue.icon, null, null);
            } else {
                if ("city".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231645;
                } else if ("country".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231646;
                } else {
                    i3 = 2131232565;
                }
                Drawable mutate = getResources().getDrawable(i3).mutate();
                hxb.x(this, mutate, jwb.cj, this.f, PorterDuff.Mode.MULTIPLY);
                zo2 zo2Var = new zo2(jwb.K(am.M(42.0f), 0), mutate);
                int M = am.M(42.0f);
                int M2 = am.M(42.0f);
                zo2Var.h = M;
                zo2Var.n = M2;
                int M3 = am.M(24.0f);
                int M4 = am.M(24.0f);
                zo2Var.e = M3;
                zo2Var.f = M4;
                lf0Var.setImageDrawable(zo2Var);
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
                float U1 = am.U1(f2, f3, f4);
                ti6 ti6Var = ti6.this;
                ti6Var.w = U1;
                ti6Var.c.setAlpha(U1);
                ti6Var.a.setAlpha(ti6Var.w);
                ti6Var.b.setAlpha(ti6Var.w);
                ti6Var.invalidate();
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
        lf0Var.setAlpha(f2);
        ioVar.setAlpha(f2);
        ioVar2.setAlpha(f2);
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

    public lf0 getImageView() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Paint e;
        float M;
        float width;
        ao4 ao4Var = y;
        ewb ewbVar = this.f;
        if (ao4Var == null) {
            ao4 ao4Var2 = new ao4(getContext(), ewbVar);
            y = ao4Var2;
            ao4Var2.setIsSingleCell(true);
        }
        if (getParent() instanceof ViewGroup) {
            i = ((ViewGroup) getParent()).indexOfChild(this);
        } else {
            i = 0;
        }
        ao4 ao4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M2 = am.M(56.0f);
        ao4Var3.P = measuredWidth;
        ao4Var3.Q = measuredHeight;
        ao4Var3.R = M2 * (-i);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(am.M(2.0f), zr8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            if (ewbVar == null) {
                e = null;
            } else {
                e = ewbVar.e("paintDivider");
            }
            if (e == null) {
                e = jwb.j0;
            }
            Paint paint = e;
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(72.0f);
            }
            float height = getHeight() - 1;
            if (jh6.a0) {
                width = getWidth() - am.M(72.0f);
            } else {
                width = getWidth();
            }
            canvas.drawLine(M, height, width, getHeight() - 1, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + (this.e ? 1 : 0), 1073741824));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
