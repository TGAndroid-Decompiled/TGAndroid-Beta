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
public final class uj6 extends FrameLayout {
    public static kp4 y;
    public final vo a;
    public final vo b;
    public final cg0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final wie f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public uj6(Context context, wie wieVar) {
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
        this.f = wieVar;
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        ShapeDrawable I = aje.I(nm.M(42.0f), -1);
        this.d = I;
        cg0Var.setBackground(I);
        cg0Var.u(nm.M(30.0f), nm.M(30.0f));
        boolean z = ki6.a0;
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
        addView(cg0Var, nqh.d(42, 42.0f, i8, f, 11.0f, f2, 0.0f));
        vo voVar = new vo(context, true, true, true);
        this.a = voVar;
        h63 h63Var = h63.h;
        voVar.b(0.4f, 350L, h63Var);
        voVar.setScaleProperty(0.6f);
        voVar.setTextSize(nm.M(16.0f));
        voVar.setEllipsizeByGradient(true);
        cke.U(voVar, aje.A6, wieVar);
        voVar.setTypeface(nm.o());
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        voVar.setGravity(i2);
        voVar.getDrawable().N = nm.q.x;
        yv7.i(voVar);
        boolean z2 = ki6.a0;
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
        addView(voVar, nqh.d(-1, 22.0f, i9, f3, 10.0f, i5, 0.0f));
        vo voVar2 = new vo(context, true, true, true);
        this.b = voVar2;
        voVar2.setScaleProperty(0.6f);
        voVar2.b(0.4f, 350L, h63Var);
        voVar2.setTextSize(nm.M(14.0f));
        voVar2.setEllipsizeByGradient(true);
        cke.U(voVar2, aje.u6, wieVar);
        if (ki6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        voVar2.setGravity(i6);
        boolean z3 = ki6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            i7 = 16;
        } else {
            i7 = 73;
        }
        addView(voVar2, nqh.d(-1, 20.0f, i10, i7, 35.0f, z3 ? 73 : 16, 0.0f));
        cg0Var.setAlpha(this.w);
        voVar.setAlpha(this.w);
        voVar2.setAlpha(this.w);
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
        vo voVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = nz3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), voVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            if (this.h && !ki6.a0 && z2) {
                z6 = true;
            } else {
                z6 = false;
            }
            voVar.c(charSequence, z6, true);
        }
        vo voVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            String str4 = tL_messageMediaVenue.address;
            if (this.h && !ki6.a0 && z2) {
                z5 = true;
            } else {
                z5 = false;
            }
            voVar2.c(str4, z5, true);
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
        cg0 cg0Var = this.c;
        if (tL_messageMediaVenue != null && (str3 = tL_messageMediaVenue.icon) != null) {
            if (!"pin".equals(str3) && !"city".equals(tL_messageMediaVenue.icon) && !"country".equals(tL_messageMediaVenue.icon) && !tL_messageMediaVenue.icon.startsWith("emoji")) {
                cg0Var.p(tL_messageMediaVenue.icon, null, null);
            } else {
                if ("city".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231648;
                } else if ("country".equals(tL_messageMediaVenue.icon)) {
                    i3 = 2131231649;
                } else {
                    i3 = 2131232570;
                }
                Drawable mutate = getResources().getDrawable(i3).mutate();
                cke.x(this, mutate, aje.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                vo2 vo2Var = new vo2(aje.I(nm.M(42.0f), 0), mutate);
                int M = nm.M(42.0f);
                int M2 = nm.M(42.0f);
                vo2Var.h = M;
                vo2Var.n = M2;
                int M3 = nm.M(24.0f);
                int M4 = nm.M(24.0f);
                vo2Var.e = M3;
                vo2Var.f = M4;
                cg0Var.setImageDrawable(vo2Var);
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
                float V1 = nm.V1(f2, f3, f4);
                uj6 uj6Var = uj6.this;
                uj6Var.w = V1;
                uj6Var.c.setAlpha(V1);
                uj6Var.a.setAlpha(uj6Var.w);
                uj6Var.b.setAlpha(uj6Var.w);
                uj6Var.invalidate();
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
        cg0Var.setAlpha(f2);
        voVar.setAlpha(f2);
        voVar2.setAlpha(f2);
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

    public cg0 getImageView() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Paint c;
        float M;
        float width;
        kp4 kp4Var = y;
        wie wieVar = this.f;
        if (kp4Var == null) {
            kp4 kp4Var2 = new kp4(getContext(), wieVar);
            y = kp4Var2;
            kp4Var2.setIsSingleCell(true);
        }
        if (getParent() instanceof ViewGroup) {
            i = ((ViewGroup) getParent()).indexOfChild(this);
        } else {
            i = 0;
        }
        kp4 kp4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M2 = nm.M(56.0f);
        kp4Var3.S = measuredWidth;
        kp4Var3.T = measuredHeight;
        kp4Var3.U = M2 * (-i);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(nm.M(2.0f), vs8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            if (wieVar == null) {
                c = null;
            } else {
                c = wieVar.c("paintDivider");
            }
            if (c == null) {
                c = aje.h0;
            }
            Paint paint = c;
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(72.0f);
            }
            float height = getHeight() - 1;
            if (ki6.a0) {
                width = getWidth() - nm.M(72.0f);
            } else {
                width = getWidth();
            }
            canvas.drawLine(M, height, width, getHeight() - 1, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.e ? 1 : 0), 1073741824));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
