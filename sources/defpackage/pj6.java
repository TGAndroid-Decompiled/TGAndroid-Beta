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
public final class pj6 extends FrameLayout {
    public static oo4 y;
    public final jo a;
    public final jo b;
    public final mf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final rxb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public pj6(Context context, rxb rxbVar) {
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
        this.f = rxbVar;
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        ShapeDrawable H = vxb.H(bm.M(42.0f), -1);
        this.d = H;
        mf0Var.setBackground(H);
        mf0Var.u(bm.M(30.0f), bm.M(30.0f));
        boolean z = fi6.a0;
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
        addView(mf0Var, x2f.d(42, 42.0f, i8, f, 11.0f, f2, 0.0f));
        jo joVar = new jo(context, true, true, true);
        this.a = joVar;
        f73 f73Var = f73.h;
        joVar.b(0.4f, 350L, f73Var);
        joVar.setScaleProperty(0.6f);
        joVar.setTextSize(bm.M(16.0f));
        joVar.setEllipsizeByGradient(true);
        xyb.U(joVar, vxb.A6, rxbVar);
        joVar.setTypeface(bm.o());
        if (fi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        joVar.setGravity(i2);
        joVar.getDrawable().N = bm.q.x;
        ov7.i(joVar);
        boolean z2 = fi6.a0;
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
        addView(joVar, x2f.d(-1, 22.0f, i9, f3, 10.0f, i5, 0.0f));
        jo joVar2 = new jo(context, true, true, true);
        this.b = joVar2;
        joVar2.setScaleProperty(0.6f);
        joVar2.b(0.4f, 350L, f73Var);
        joVar2.setTextSize(bm.M(14.0f));
        joVar2.setEllipsizeByGradient(true);
        xyb.U(joVar2, vxb.u6, rxbVar);
        if (fi6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        joVar2.setGravity(i6);
        boolean z3 = fi6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            i7 = 16;
        } else {
            i7 = 73;
        }
        addView(joVar2, x2f.d(-1, 20.0f, i10, i7, 35.0f, z3 ? 73 : 16, 0.0f));
        mf0Var.setAlpha(this.w);
        joVar.setAlpha(this.w);
        joVar2.setAlpha(this.w);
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
        jo joVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = oy3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), joVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            if (this.h && !fi6.a0 && z2) {
                z6 = true;
            } else {
                z6 = false;
            }
            joVar.c(charSequence, z6, true);
        }
        jo joVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            String str4 = tL_messageMediaVenue.address;
            if (this.h && !fi6.a0 && z2) {
                z5 = true;
            } else {
                z5 = false;
            }
            joVar2.c(str4, z5, true);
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
        mf0 mf0Var = this.c;
        if (tL_messageMediaVenue != null && (str3 = tL_messageMediaVenue.icon) != null) {
            if (!"pin".equals(str3) && !"city".equals(tL_messageMediaVenue.icon) && !"country".equals(tL_messageMediaVenue.icon) && !tL_messageMediaVenue.icon.startsWith("emoji")) {
                mf0Var.p(tL_messageMediaVenue.icon, null, null);
            } else {
                if ("city".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231645;
                } else if ("country".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231646;
                } else {
                    i3 = 2131232565;
                }
                Drawable mutate = getResources().getDrawable(i3).mutate();
                xyb.x(this, mutate, vxb.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                lp2 lp2Var = new lp2(vxb.H(bm.M(42.0f), 0), mutate);
                int M = bm.M(42.0f);
                int M2 = bm.M(42.0f);
                lp2Var.h = M;
                lp2Var.n = M2;
                int M3 = bm.M(24.0f);
                int M4 = bm.M(24.0f);
                lp2Var.e = M3;
                lp2Var.f = M4;
                mf0Var.setImageDrawable(lp2Var);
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
                float U1 = bm.U1(f2, f3, f4);
                pj6 pj6Var = pj6.this;
                pj6Var.w = U1;
                pj6Var.c.setAlpha(U1);
                pj6Var.a.setAlpha(pj6Var.w);
                pj6Var.b.setAlpha(pj6Var.w);
                pj6Var.invalidate();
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
        mf0Var.setAlpha(f2);
        joVar.setAlpha(f2);
        joVar2.setAlpha(f2);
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

    public mf0 getImageView() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Paint c;
        float M;
        float width;
        oo4 oo4Var = y;
        rxb rxbVar = this.f;
        if (oo4Var == null) {
            oo4 oo4Var2 = new oo4(getContext(), rxbVar);
            y = oo4Var2;
            oo4Var2.setIsSingleCell(true);
        }
        if (getParent() instanceof ViewGroup) {
            i = ((ViewGroup) getParent()).indexOfChild(this);
        } else {
            i = 0;
        }
        oo4 oo4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M2 = bm.M(56.0f);
        oo4Var3.P = measuredWidth;
        oo4Var3.Q = measuredHeight;
        oo4Var3.R = M2 * (-i);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(bm.M(2.0f), zs8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            if (rxbVar == null) {
                c = null;
            } else {
                c = rxbVar.c("paintDivider");
            }
            if (c == null) {
                c = vxb.h0;
            }
            Paint paint = c;
            if (fi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(72.0f);
            }
            float height = getHeight() - 1;
            if (fi6.a0) {
                width = getWidth() - bm.M(72.0f);
            } else {
                width = getWidth();
            }
            canvas.drawLine(M, height, width, getHeight() - 1, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.e ? 1 : 0), 1073741824));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
