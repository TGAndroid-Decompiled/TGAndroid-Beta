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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class ip5 extends FrameLayout implements w6c {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final z6c Q;
    public final io R;
    public boolean S;
    public long T;
    public TL_account.requirementToContactPremium U;
    public boolean V;
    public d19 W;
    public final yg0 a;
    public Drawable a0;
    public final ai0 b;
    public Paint b0;
    public final q4b c;
    public int c0;
    public final dl2 d;
    public final le0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public ip5(int i, int i2, z6c z6cVar, Context context, boolean z, boolean z2) {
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
        this.x = yuc.w0;
        this.R = new io(this, 0L, 350L, k93.h);
        this.Q = z6cVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z3 = uo6.a0;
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
        addView(yg0Var, eff.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        ai0 ai0Var = new ai0(context, (byte) 2);
        this.b = ai0Var;
        v28.i(ai0Var);
        if (z2) {
            i4 = d7c.Wg;
        } else {
            i4 = d7c.A6;
        }
        f8c.W(ai0Var, i4, z6cVar);
        ai0Var.setTypeface(cn.o());
        ai0Var.setTextSize(16);
        if (uo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        ai0Var.setGravity(i5 | 48);
        boolean z4 = uo6.a0;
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
        addView(ai0Var, eff.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        q4bVar.setTextSize(14);
        if (uo6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        q4bVar.setGravity(i9 | 48);
        boolean z5 = uo6.a0;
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
        addView(q4bVar, eff.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.d = dl2Var;
            dl2Var.b(-1, d7c.X5, d7c.e7);
            dl2Var.setDrawUnchecked(false);
            dl2Var.setDrawBackgroundAsArc(3);
            boolean z6 = uo6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(dl2Var, eff.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static le0 a(boolean z) {
        float f;
        le0 le0Var = new le0((z6c) null);
        le0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        le0Var.p = f;
        le0Var.h(d7c.v0(null, d7c.N7, false), d7c.v0(null, d7c.U7, false));
        return le0Var;
    }

    public static qr2 b(Context context, boolean z) {
        qr2 qr2Var = new qr2(new rs5(new d19(d7c.vk, d7c.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(2131232377), 0, 0);
        if (z) {
            int M = cn.M(18.0f);
            int M2 = cn.M(18.0f);
            qr2Var.e = M;
            qr2Var.f = M2;
        }
        return qr2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        dl2 dl2Var = this.d;
        if (dl2Var != null) {
            dl2Var.a(z, z2);
        } else if (this.w == 2 && this.L != z) {
            this.L = z;
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.addUpdateListener(new lh4(this, (byte) 22));
                this.K.addListener(new qo4(this, (byte) 12));
                this.K.setDuration(180L);
                this.K.setInterpolator(k93.g);
                this.K.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.L) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                yg0 yg0Var = this.a;
                yg0Var.setScaleX(f);
                if (!this.L) {
                    f2 = 1.0f;
                }
                yg0Var.setScaleY(f2);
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
        d19 d19Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            yg0 yg0Var = this.a;
            float height = (yg0Var.getHeight() / 2.0f) + yg0Var.getY() + cn.M(18.0f);
            float width = (yg0Var.getWidth() / 2.0f) + yg0Var.getX() + cn.M(18.0f);
            canvas.save();
            Paint paint2 = d7c.q0;
            int i = d7c.X5;
            z6c z6cVar = this.Q;
            paint2.setColor(d7c.u0(i, z6cVar));
            canvas.drawCircle(width, height, cn.M(11.33f) * e, d7c.q0);
            if (this.U == null) {
                d19 d19Var2 = this.W;
                if (d19Var2 == null) {
                    d19 d19Var3 = new d19(d7c.uk, d7c.vk, -1, -1, this.Q);
                    this.W = d19Var3;
                    d19Var = d19Var3;
                } else {
                    d19Var = d19Var2;
                }
                d19Var.d((int) (width - cn.M(10.0f)), 0.0f, (int) (height - cn.M(10.0f)), (int) (cn.M(10.0f) + width), 0.0f, (int) (cn.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(d7c.u0(d7c.W7, z6cVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, cn.M(10.0f) * e, paint);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.V) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.U;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = cq7.w1(this.x).T2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.S == z && this.T == im3.j(requirementToContact)) {
            return;
        }
        this.S = z;
        this.T = im3.j(requirementToContact);
        this.R.g(this.S, true);
        invalidate();
    }

    public dl2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public q4b getStatusTextView() {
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
        z6c z6cVar = this.Q;
        if (i <= 0 && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = d7c.u0(d7c.Q6, z6cVar);
            Paint paint = this.N;
            paint.setColor(u0);
            yg0 yg0Var = this.a;
            canvas.drawCircle((yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft(), (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop(), (cn.M(4.0f) * this.M) + cn.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = uo6.a0;
            byte b = this.J;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = cn.M(f);
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - cn.M(f2);
            if (this.O) {
                d7c.i0.setColor(d7c.u0(d7c.Pg, z6cVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), d7c.i0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), d7c.V0(z6cVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        dl2 dl2Var = this.d;
        if (dl2Var != null) {
            z = dl2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        dl2 dl2Var = this.d;
        if (dl2Var != null) {
            dl2Var.setEnabled(z);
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
        q4b q4bVar = this.c;
        if (q4bVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = q4bVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    q4bVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        yg0 yg0Var = this.a;
        if (yg0Var != null) {
            yg0Var.invalidate();
        }
        try {
            if (this.s && yg0Var != null) {
                Drawable s = yg0Var.getImageReceiver().s();
                if (s instanceof le0) {
                    ((le0) s).h(d7c.v0(null, d7c.N7, false), d7c.v0(null, d7c.U7, false));
                    yg0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public ip5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
