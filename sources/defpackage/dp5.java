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
public final class dp5 extends FrameLayout implements hrd {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final krd Q;
    public final go R;
    public boolean S;
    public long T;
    public TL_account.requirementToContactPremium U;
    public boolean V;
    public z19 W;
    public final vg0 a;
    public Drawable a0;
    public final xh0 b;
    public Paint b0;
    public final i5b c;
    public int c0;
    public final wk2 d;
    public final je0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public dp5(int i, int i2, krd krdVar, Context context, boolean z, boolean z2) {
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
        this.x = mfe.w0;
        this.R = new go(this, 0L, 350L, d93.h);
        this.Q = krdVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(24.0f));
        boolean z3 = qo6.a0;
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
        addView(vg0Var, tzg.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        xh0 xh0Var = new xh0(context, (byte) 2);
        this.b = xh0Var;
        e38.i(xh0Var);
        if (z2) {
            i4 = ord.Wg;
        } else {
            i4 = ord.A6;
        }
        qsd.W(xh0Var, i4, krdVar);
        xh0Var.setTypeface(an.o());
        xh0Var.setTextSize(16);
        if (qo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        xh0Var.setGravity(i5 | 48);
        boolean z4 = qo6.a0;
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
        addView(xh0Var, tzg.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        i5bVar.setTextSize(14);
        if (qo6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        i5bVar.setGravity(i9 | 48);
        boolean z5 = qo6.a0;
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
        addView(i5bVar, tzg.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.d = wk2Var;
            wk2Var.b(-1, ord.X5, ord.e7);
            wk2Var.setDrawUnchecked(false);
            wk2Var.setDrawBackgroundAsArc(3);
            boolean z6 = qo6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(wk2Var, tzg.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(an.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static je0 a(boolean z) {
        float f;
        je0 je0Var = new je0((krd) null);
        je0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        je0Var.p = f;
        je0Var.h(ord.v0(null, ord.N7, false), ord.v0(null, ord.U7, false));
        return je0Var;
    }

    public static kr2 b(Context context, boolean z) {
        kr2 kr2Var = new kr2(new ms5(new z19(ord.vk, ord.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(2131232377), 0, 0);
        if (z) {
            int M = an.M(18.0f);
            int M2 = an.M(18.0f);
            kr2Var.e = M;
            kr2Var.f = M2;
        }
        return kr2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        wk2 wk2Var = this.d;
        if (wk2Var != null) {
            wk2Var.a(z, z2);
        } else if (this.w == 2 && this.L != z) {
            this.L = z;
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.addUpdateListener(new gh4(this, (byte) 22));
                this.K.addListener(new jo4(this, (byte) 12));
                this.K.setDuration(180L);
                this.K.setInterpolator(d93.g);
                this.K.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.L) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                vg0 vg0Var = this.a;
                vg0Var.setScaleX(f);
                if (!this.L) {
                    f2 = 1.0f;
                }
                vg0Var.setScaleY(f2);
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
        z19 z19Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            vg0 vg0Var = this.a;
            float height = (vg0Var.getHeight() / 2.0f) + vg0Var.getY() + an.M(18.0f);
            float width = (vg0Var.getWidth() / 2.0f) + vg0Var.getX() + an.M(18.0f);
            canvas.save();
            Paint paint2 = ord.q0;
            int i = ord.X5;
            krd krdVar = this.Q;
            paint2.setColor(ord.u0(i, krdVar));
            canvas.drawCircle(width, height, an.M(11.33f) * e, ord.q0);
            if (this.U == null) {
                z19 z19Var2 = this.W;
                if (z19Var2 == null) {
                    z19 z19Var3 = new z19(ord.uk, ord.vk, -1, -1, this.Q);
                    this.W = z19Var3;
                    z19Var = z19Var3;
                } else {
                    z19Var = z19Var2;
                }
                z19Var.d((int) (width - an.M(10.0f)), 0.0f, (int) (height - an.M(10.0f)), (int) (an.M(10.0f) + width), 0.0f, (int) (an.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(ord.u0(ord.W7, krdVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, an.M(10.0f) * e, paint);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.V) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.U;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = kq7.w1(this.x).T2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.S == z && this.T == dm3.j(requirementToContact)) {
            return;
        }
        this.S = z;
        this.T = dm3.j(requirementToContact);
        this.R.g(this.S, true);
        invalidate();
    }

    public wk2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public i5b getStatusTextView() {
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
        krd krdVar = this.Q;
        if (i <= 0 && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = ord.u0(ord.Q6, krdVar);
            Paint paint = this.N;
            paint.setColor(u0);
            vg0 vg0Var = this.a;
            canvas.drawCircle((vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft(), (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop(), (an.M(4.0f) * this.M) + an.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = qo6.a0;
            byte b = this.J;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = an.M(f);
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - an.M(f2);
            if (this.O) {
                ord.i0.setColor(ord.u0(ord.Pg, krdVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), ord.i0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), ord.V0(krdVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        wk2 wk2Var = this.d;
        if (wk2Var != null) {
            z = wk2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(an.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        wk2 wk2Var = this.d;
        if (wk2Var != null) {
            wk2Var.setEnabled(z);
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
        i5b i5bVar = this.c;
        if (i5bVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = i5bVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    i5bVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        vg0 vg0Var = this.a;
        if (vg0Var != null) {
            vg0Var.invalidate();
        }
        try {
            if (this.s && vg0Var != null) {
                Drawable s = vg0Var.getImageReceiver().s();
                if (s instanceof je0) {
                    ((je0) s).h(ord.v0(null, ord.N7, false), ord.v0(null, ord.U7, false));
                    vg0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public dp5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
