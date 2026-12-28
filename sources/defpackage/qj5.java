package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
public final class qj5 extends FrameLayout implements tie {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final wie Q;
    public final sn R;
    public boolean S;
    public long T;
    public vlc U;
    public boolean V;
    public ot8 W;
    public final cg0 a;
    public Drawable a0;
    public final eh0 b;
    public Paint b0;
    public final hua c;
    public int c0;
    public final ji2 d;
    public final sd0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public qj5(int i, int i2, wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f3;
        this.x = b6f.w0;
        this.R = new sn(this, 0L, 350L, h63.h);
        this.Q = wieVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z3 = ki6.a0;
        if (z3) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i12 = i3 | 48;
        if (z3) {
            f = 0.0f;
        } else {
            f = i2 + 13;
        }
        if (z3) {
            f2 = i2 + 13;
        } else {
            f2 = 0.0f;
        }
        addView(cg0Var, nqh.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        eh0 eh0Var = new eh0(context, (byte) 2);
        this.b = eh0Var;
        yv7.i(eh0Var);
        if (z2) {
            i4 = aje.Wg;
        } else {
            i4 = aje.A6;
        }
        cke.W(eh0Var, i4, wieVar);
        eh0Var.setTypeface(nm.o());
        eh0Var.setTextSize(16);
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        eh0Var.setGravity(i5 | 48);
        boolean z4 = ki6.a0;
        if (z4) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i13 = i6 | 48;
        if (z4) {
            i7 = 28;
        } else {
            i7 = 72;
        }
        float f4 = i7 + i2;
        if (z4) {
            i8 = 72;
        } else {
            i8 = 28;
        }
        addView(eh0Var, nqh.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        hua huaVar = new hua(context);
        this.c = huaVar;
        huaVar.setTextSize(14);
        if (ki6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        huaVar.setGravity(i9 | 48);
        boolean z5 = ki6.a0;
        if (z5) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        int i14 = i10 | 48;
        if (z5) {
            i11 = 28;
        } else {
            i11 = 72;
        }
        addView(huaVar, nqh.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.d = ji2Var;
            ji2Var.b(-1, aje.X5, aje.e7);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            boolean z6 = ki6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(ji2Var, nqh.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(nm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static sd0 a(boolean z) {
        float f;
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        sd0Var.p = f;
        sd0Var.h(aje.v0(null, aje.N7, false), aje.v0(null, aje.U7, false));
        return sd0Var;
    }

    public static vo2 b(Context context, boolean z) {
        vo2 vo2Var = new vo2(new xm5(new ot8(aje.vk, aje.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(2131232377), 0, 0);
        if (z) {
            int M = nm.M(18.0f);
            int M2 = nm.M(18.0f);
            vo2Var.e = M;
            vo2Var.f = M2;
        }
        return vo2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        ji2 ji2Var = this.d;
        if (ji2Var != null) {
            ji2Var.a(z, z2);
        } else if (this.w == 2 && this.L != z) {
            this.L = z;
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.addUpdateListener(new nd4(this, (byte) 22));
                this.K.addListener(new ti4(this, (byte) 13));
                this.K.setDuration(180L);
                this.K.setInterpolator(h63.g);
                this.K.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.L) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                cg0 cg0Var = this.a;
                cg0Var.setScaleX(f);
                if (!this.L) {
                    f2 = 1.0f;
                }
                cg0Var.setScaleY(f2);
                if (!this.L) {
                    f3 = 0.0f;
                }
                this.M = f3;
            }
            invalidate();
        }
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2) {
        this.f = obj;
        this.n = charSequence2;
        this.h = charSequence;
        this.I = false;
        this.r = false;
        this.s = false;
        f(0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        ot8 ot8Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            cg0 cg0Var = this.a;
            float height = (cg0Var.getHeight() / 2.0f) + cg0Var.getY() + nm.M(18.0f);
            float width = (cg0Var.getWidth() / 2.0f) + cg0Var.getX() + nm.M(18.0f);
            canvas.save();
            Paint paint2 = aje.q0;
            int i = aje.X5;
            wie wieVar = this.Q;
            paint2.setColor(aje.u0(i, wieVar));
            canvas.drawCircle(width, height, nm.M(11.33f) * e, aje.q0);
            if (this.U == null) {
                ot8 ot8Var2 = this.W;
                if (ot8Var2 == null) {
                    ot8 ot8Var3 = new ot8(aje.uk, aje.vk, -1, -1, this.Q);
                    this.W = ot8Var3;
                    ot8Var = ot8Var3;
                } else {
                    ot8Var = ot8Var2;
                }
                ot8Var.d((int) (width - nm.M(10.0f)), 0.0f, (int) (height - nm.M(10.0f)), (int) (nm.M(10.0f) + width), 0.0f, (int) (nm.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(aje.u0(aje.W7, wieVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, nm.M(10.0f) * e, paint);
            if (this.a0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232257).mutate();
                this.a0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            Drawable drawable = this.a0;
            drawable.setBounds((int) (width - (((drawable.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (height - (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.a0.getIntrinsicWidth() / 2.0f) * 0.875f * e) + width), (int) (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f * e) + height));
            this.a0.setAlpha((int) (e * 255.0f));
            this.a0.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.I = z;
    }

    public final void f(int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj5.f(int):void");
    }

    public final void g() {
        slc slcVar = null;
        if (this.V) {
            vlc vlcVar = this.U;
            if (vlcVar != null) {
                slcVar = vlcVar;
            } else if (this.f instanceof qzc) {
                slcVar = gj7.w1(this.x).T2(((qzc) this.f).id);
            }
        }
        boolean z = slcVar instanceof vlc;
        if (this.S == z && this.T == fj3.j(slcVar)) {
            return;
        }
        this.S = z;
        this.T = fj3.j(slcVar);
        this.R.g(this.S, true);
        invalidate();
    }

    public ji2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public hua getStatusTextView() {
        return this.c;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        float f2 = 0.0f;
        int i = (this.R.e(this.S) > 0.0f ? 1 : (this.R.e(this.S) == 0.0f ? 0 : -1));
        wie wieVar = this.Q;
        if (i <= 0 && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = aje.u0(aje.Q6, wieVar);
            Paint paint = this.N;
            paint.setColor(u0);
            cg0 cg0Var = this.a;
            canvas.drawCircle((cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft(), (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop(), (nm.M(4.0f) * this.M) + nm.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = ki6.a0;
            byte b = this.J;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = nm.M(f);
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - nm.M(f2);
            if (this.O) {
                aje.i0.setColor(aje.u0(aje.Pg, wieVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), aje.i0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), aje.V0(wieVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ji2 ji2Var = this.d;
        if (ji2Var != null) {
            z = ji2Var.a.q;
        } else {
            z = this.L;
        }
        if (z) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        Object obj = this.f;
        if ((obj instanceof String) && !"premium".equalsIgnoreCase((String) obj) && !"miniapps".equalsIgnoreCase((String) this.f)) {
            f = 50.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        ji2 ji2Var = this.d;
        if (ji2Var != null) {
            ji2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override
    public final void updateColors() {
        int textColor;
        hua huaVar = this.c;
        if (huaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = huaVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    huaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        cg0 cg0Var = this.a;
        if (cg0Var != null) {
            cg0Var.invalidate();
        }
        try {
            if (this.s && cg0Var != null) {
                Drawable s = cg0Var.getImageReceiver().s();
                if (s instanceof sd0) {
                    ((sd0) s).h(aje.v0(null, aje.N7, false), aje.v0(null, aje.U7, false));
                    cg0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public qj5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
