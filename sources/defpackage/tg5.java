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
public final class tg5 extends FrameLayout implements tue {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final wue Q;
    public final un R;
    public boolean S;
    public long T;
    public qrc U;
    public boolean V;
    public jq8 W;
    public final wf0 a;
    public Drawable a0;
    public final yg0 b;
    public Paint b0;
    public final kpa c;
    public int c0;
    public final xg2 d;
    public final nd0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public tg5(int i, int i2, wue wueVar, Context context, boolean z, boolean z2) {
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
        this.x = zhf.w0;
        this.R = new un(this, 0L, 350L, t43.h);
        this.Q = wueVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(24.0f));
        boolean z3 = rf6.a0;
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
        addView(wf0Var, g2i.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        yg0 yg0Var = new yg0(context, (byte) 2);
        this.b = yg0Var;
        ws7.i(yg0Var);
        if (z2) {
            i4 = ave.Wg;
        } else {
            i4 = ave.A6;
        }
        bwe.W(yg0Var, i4, wueVar);
        yg0Var.setTypeface(pm.o());
        yg0Var.setTextSize(16);
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        yg0Var.setGravity(i5 | 48);
        boolean z4 = rf6.a0;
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
        addView(yg0Var, g2i.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        kpaVar.setTextSize(14);
        if (rf6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        kpaVar.setGravity(i9 | 48);
        boolean z5 = rf6.a0;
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
        addView(kpaVar, g2i.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.d = xg2Var;
            xg2Var.b(-1, ave.X5, ave.e7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z6 = rf6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(xg2Var, g2i.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static nd0 a(boolean z) {
        float f;
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        nd0Var.p = f;
        nd0Var.h(ave.v0(null, ave.N7, false), ave.v0(null, ave.U7, false));
        return nd0Var;
    }

    public static in2 b(Context context, boolean z) {
        in2 in2Var = new in2(new vj5(new jq8(ave.vk, ave.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(2131232377), 0, 0);
        if (z) {
            int M = pm.M(18.0f);
            int M2 = pm.M(18.0f);
            in2Var.e = M;
            in2Var.f = M2;
        }
        return in2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.a(z, z2);
        } else if (this.w == 2 && this.L != z) {
            this.L = z;
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.addUpdateListener(new nb4(this, (byte) 22));
                this.K.addListener(new qg4(this, (byte) 13));
                this.K.setDuration(180L);
                this.K.setInterpolator(t43.g);
                this.K.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.L) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                wf0 wf0Var = this.a;
                wf0Var.setScaleX(f);
                if (!this.L) {
                    f2 = 1.0f;
                }
                wf0Var.setScaleY(f2);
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
        jq8 jq8Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            wf0 wf0Var = this.a;
            float height = (wf0Var.getHeight() / 2.0f) + wf0Var.getY() + pm.M(18.0f);
            float width = (wf0Var.getWidth() / 2.0f) + wf0Var.getX() + pm.M(18.0f);
            canvas.save();
            Paint paint2 = ave.q0;
            int i = ave.X5;
            wue wueVar = this.Q;
            paint2.setColor(ave.u0(i, wueVar));
            canvas.drawCircle(width, height, pm.M(11.33f) * e, ave.q0);
            if (this.U == null) {
                jq8 jq8Var2 = this.W;
                if (jq8Var2 == null) {
                    jq8 jq8Var3 = new jq8(ave.uk, ave.vk, -1, -1, this.Q);
                    this.W = jq8Var3;
                    jq8Var = jq8Var3;
                } else {
                    jq8Var = jq8Var2;
                }
                jq8Var.d((int) (width - pm.M(10.0f)), 0.0f, (int) (height - pm.M(10.0f)), (int) (pm.M(10.0f) + width), 0.0f, (int) (pm.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(ave.u0(ave.W7, wueVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, pm.M(10.0f) * e, paint);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg5.f(int):void");
    }

    public final void g() {
        nrc nrcVar = null;
        if (this.V) {
            qrc qrcVar = this.U;
            if (qrcVar != null) {
                nrcVar = qrcVar;
            } else if (this.f instanceof s8d) {
                nrcVar = gg7.w1(this.x).R2(((s8d) this.f).id);
            }
        }
        boolean z = nrcVar instanceof qrc;
        if (this.S == z && this.T == nth.j(nrcVar)) {
            return;
        }
        this.S = z;
        this.T = nth.j(nrcVar);
        this.R.g(this.S, true);
        invalidate();
    }

    public xg2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public kpa getStatusTextView() {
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
        wue wueVar = this.Q;
        if (i <= 0 && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = ave.u0(ave.Q6, wueVar);
            Paint paint = this.N;
            paint.setColor(u0);
            wf0 wf0Var = this.a;
            canvas.drawCircle((wf0Var.getMeasuredWidth() / 2) + wf0Var.getLeft(), (wf0Var.getMeasuredHeight() / 2) + wf0Var.getTop(), (pm.M(4.0f) * this.M) + pm.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = rf6.a0;
            byte b = this.J;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = pm.M(f);
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - pm.M(f2);
            if (this.O) {
                ave.i0.setColor(ave.u0(ave.Pg, wueVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), ave.i0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), ave.V0(wueVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            z = xg2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.setEnabled(z);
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
        kpa kpaVar = this.c;
        if (kpaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = kpaVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    kpaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        wf0 wf0Var = this.a;
        if (wf0Var != null) {
            wf0Var.invalidate();
        }
        try {
            if (this.s && wf0Var != null) {
                Drawable s = wf0Var.getImageReceiver().s();
                if (s instanceof nd0) {
                    ((nd0) s).h(ave.v0(null, ave.N7, false), ave.v0(null, ave.U7, false));
                    wf0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public tg5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
