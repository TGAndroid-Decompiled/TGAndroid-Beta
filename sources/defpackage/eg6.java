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
public final class eg6 extends FrameLayout {
    public static rm4 y;
    public final hn a;
    public final hn b;
    public final ne0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final atb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public eg6(Context context, atb atbVar) {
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
        this.f = atbVar;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ShapeDrawable K = etb.K(gl.M(42.0f), -1);
        this.d = K;
        ne0Var.setBackground(K);
        ne0Var.u(gl.M(30.0f), gl.M(30.0f));
        boolean z = ue6.a0;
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
        addView(ne0Var, vxe.d(42, 42.0f, i8, f, 11.0f, f2, 0.0f));
        hn hnVar = new hn(context, true, true, true);
        this.a = hnVar;
        q53 q53Var = q53.h;
        hnVar.b(0.4f, 350L, q53Var);
        hnVar.setScaleProperty(0.6f);
        hnVar.setTextSize(gl.M(16.0f));
        hnVar.setEllipsizeByGradient(true);
        cub.U(hnVar, etb.G6, atbVar);
        hnVar.setTypeface(gl.o());
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        hnVar.setGravity(i2);
        hnVar.getDrawable().N = gl.q.x;
        or7.i(hnVar);
        boolean z2 = ue6.a0;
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
        addView(hnVar, vxe.d(-1, 22.0f, i9, f3, 10.0f, i5, 0.0f));
        hn hnVar2 = new hn(context, true, true, true);
        this.b = hnVar2;
        hnVar2.setScaleProperty(0.6f);
        hnVar2.b(0.4f, 350L, q53Var);
        hnVar2.setTextSize(gl.M(14.0f));
        hnVar2.setEllipsizeByGradient(true);
        cub.U(hnVar2, etb.A6, atbVar);
        if (ue6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        hnVar2.setGravity(i6);
        boolean z3 = ue6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            i7 = 16;
        } else {
            i7 = 73;
        }
        addView(hnVar2, vxe.d(-1, 20.0f, i10, i7, 35.0f, z3 ? 73 : 16, 0.0f));
        ne0Var.setAlpha(this.w);
        hnVar.setAlpha(this.w);
        hnVar2.setAlpha(this.w);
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
        hn hnVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = yw3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), hnVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            if (this.h && !ue6.a0 && z2) {
                z6 = true;
            } else {
                z6 = false;
            }
            hnVar.c(charSequence, z6, true);
        }
        hn hnVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            String str4 = tL_messageMediaVenue.address;
            if (this.h && !ue6.a0 && z2) {
                z5 = true;
            } else {
                z5 = false;
            }
            hnVar2.c(str4, z5, true);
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
        ne0 ne0Var = this.c;
        if (tL_messageMediaVenue != null && (str3 = tL_messageMediaVenue.icon) != null) {
            if (!"pin".equals(str3) && !"city".equals(tL_messageMediaVenue.icon) && !"country".equals(tL_messageMediaVenue.icon) && !tL_messageMediaVenue.icon.startsWith("emoji")) {
                ne0Var.p(tL_messageMediaVenue.icon, null, null);
            } else {
                if ("city".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231645;
                } else if ("country".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231646;
                } else {
                    i3 = 2131232559;
                }
                Drawable mutate = getResources().getDrawable(i3).mutate();
                cub.x(this, mutate, etb.ej, this.f, PorterDuff.Mode.MULTIPLY);
                co2 co2Var = new co2(etb.K(gl.M(42.0f), 0), mutate);
                int M = gl.M(42.0f);
                int M2 = gl.M(42.0f);
                co2Var.h = M;
                co2Var.n = M2;
                int M3 = gl.M(24.0f);
                int M4 = gl.M(24.0f);
                co2Var.e = M3;
                co2Var.f = M4;
                ne0Var.setImageDrawable(co2Var);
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
                float S1 = gl.S1(f2, f3, f4);
                eg6 eg6Var = eg6.this;
                eg6Var.w = S1;
                eg6Var.c.setAlpha(S1);
                eg6Var.a.setAlpha(eg6Var.w);
                eg6Var.b.setAlpha(eg6Var.w);
                eg6Var.invalidate();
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
        ne0Var.setAlpha(f2);
        hnVar.setAlpha(f2);
        hnVar2.setAlpha(f2);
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

    public ne0 getImageView() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Paint e;
        float M;
        float width;
        rm4 rm4Var = y;
        atb atbVar = this.f;
        if (rm4Var == null) {
            rm4 rm4Var2 = new rm4(getContext(), atbVar);
            y = rm4Var2;
            rm4Var2.setIsSingleCell(true);
        }
        if (getParent() instanceof ViewGroup) {
            i = ((ViewGroup) getParent()).indexOfChild(this);
        } else {
            i = 0;
        }
        rm4 rm4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M2 = gl.M(56.0f);
        rm4Var3.P = measuredWidth;
        rm4Var3.Q = measuredHeight;
        rm4Var3.R = M2 * (-i);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(gl.M(2.0f), zo8.D(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            if (atbVar == null) {
                e = null;
            } else {
                e = atbVar.e("paintDivider");
            }
            if (e == null) {
                e = etb.j0;
            }
            Paint paint = e;
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(72.0f);
            }
            float height = getHeight() - 1;
            if (ue6.a0) {
                width = getWidth() - gl.M(72.0f);
            } else {
                width = getWidth();
            }
            canvas.drawLine(M, height, width, getHeight() - 1, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.e ? 1 : 0), 1073741824));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
