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
public final class iq6 extends FrameLayout {
    public static pt4 y;
    public final kp a;
    public final kp b;
    public final yg0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final h8c f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public iq6(Context context, h8c h8cVar) {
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
        this.f = h8cVar;
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        ShapeDrawable I = l8c.I(cn.M(42.0f), -1);
        this.d = I;
        yg0Var.setBackground(I);
        yg0Var.u(cn.M(30.0f), cn.M(30.0f));
        boolean z = xo6.a0;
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
        addView(yg0Var, mgf.d(42, 42.0f, i8, f, 11.0f, f2, 0.0f));
        kp kpVar = new kp(context, true, true, true);
        this.a = kpVar;
        m93 m93Var = m93.h;
        kpVar.b(0.4f, 350L, m93Var);
        kpVar.setScaleProperty(0.6f);
        kpVar.setTextSize(cn.M(16.0f));
        kpVar.setEllipsizeByGradient(true);
        n9c.U(kpVar, l8c.A6, h8cVar);
        kpVar.setTypeface(cn.o());
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kpVar.setGravity(i2);
        kpVar.getDrawable().N = cn.q.x;
        j38.i(kpVar);
        boolean z2 = xo6.a0;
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
        addView(kpVar, mgf.d(-1, 22.0f, i9, f3, 10.0f, i5, 0.0f));
        kp kpVar2 = new kp(context, true, true, true);
        this.b = kpVar2;
        kpVar2.setScaleProperty(0.6f);
        kpVar2.b(0.4f, 350L, m93Var);
        kpVar2.setTextSize(cn.M(14.0f));
        kpVar2.setEllipsizeByGradient(true);
        n9c.U(kpVar2, l8c.u6, h8cVar);
        if (xo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        kpVar2.setGravity(i6);
        boolean z3 = xo6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            i7 = 16;
        } else {
            i7 = 73;
        }
        addView(kpVar2, mgf.d(-1, 20.0f, i10, i7, 35.0f, z3 ? 73 : 16, 0.0f));
        yg0Var.setAlpha(this.w);
        kpVar.setAlpha(this.w);
        kpVar2.setAlpha(this.w);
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
        kp kpVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = u24.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), kpVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            if (this.h && !xo6.a0 && z2) {
                z6 = true;
            } else {
                z6 = false;
            }
            kpVar.c(charSequence, z6, true);
        }
        kp kpVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            String str4 = tL_messageMediaVenue.address;
            if (this.h && !xo6.a0 && z2) {
                z5 = true;
            } else {
                z5 = false;
            }
            kpVar2.c(str4, z5, true);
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
        yg0 yg0Var = this.c;
        if (tL_messageMediaVenue != null && (str3 = tL_messageMediaVenue.icon) != null) {
            if (!"pin".equals(str3) && !"city".equals(tL_messageMediaVenue.icon) && !"country".equals(tL_messageMediaVenue.icon) && !tL_messageMediaVenue.icon.startsWith("emoji")) {
                yg0Var.p(tL_messageMediaVenue.icon, null, null);
            } else {
                if ("city".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231648;
                } else if ("country".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231649;
                } else {
                    i3 = 2131232570;
                }
                Drawable mutate = getResources().getDrawable(i3).mutate();
                n9c.x(this, mutate, l8c.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                sr2 sr2Var = new sr2(l8c.I(cn.M(42.0f), 0), mutate);
                int M = cn.M(42.0f);
                int M2 = cn.M(42.0f);
                sr2Var.h = M;
                sr2Var.n = M2;
                int M3 = cn.M(24.0f);
                int M4 = cn.M(24.0f);
                sr2Var.e = M3;
                sr2Var.f = M4;
                yg0Var.setImageDrawable(sr2Var);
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
                float V1 = cn.V1(f2, f3, f4);
                iq6 iq6Var = iq6.this;
                iq6Var.w = V1;
                iq6Var.c.setAlpha(V1);
                iq6Var.a.setAlpha(iq6Var.w);
                iq6Var.b.setAlpha(iq6Var.w);
                iq6Var.invalidate();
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
        yg0Var.setAlpha(f2);
        kpVar.setAlpha(f2);
        kpVar2.setAlpha(f2);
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

    public yg0 getImageView() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Paint c;
        float M;
        float width;
        pt4 pt4Var = y;
        h8c h8cVar = this.f;
        if (pt4Var == null) {
            pt4 pt4Var2 = new pt4(getContext(), h8cVar);
            y = pt4Var2;
            pt4Var2.setIsSingleCell(true);
        }
        if (getParent() instanceof ViewGroup) {
            i = ((ViewGroup) getParent()).indexOfChild(this);
        } else {
            i = 0;
        }
        pt4 pt4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M2 = cn.M(56.0f);
        pt4Var3.S = measuredWidth;
        pt4Var3.T = measuredHeight;
        pt4Var3.U = M2 * (-i);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(cn.M(2.0f), j19.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            if (h8cVar == null) {
                c = null;
            } else {
                c = h8cVar.c("paintDivider");
            }
            if (c == null) {
                c = l8c.h0;
            }
            Paint paint = c;
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(72.0f);
            }
            float height = getHeight() - 1;
            if (xo6.a0) {
                width = getWidth() - cn.M(72.0f);
            } else {
                width = getWidth();
            }
            canvas.drawLine(M, height, width, getHeight() - 1, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.e ? 1 : 0), 1073741824));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
