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
public final class fo5 extends FrameLayout implements c6c {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final f6c Q;
    public final hn R;
    public boolean S;
    public long T;
    public TL_account.requirementToContactPremium U;
    public boolean V;
    public p09 W;
    public final xf0 a;
    public Drawable a0;
    public final zg0 b;
    public Paint b0;
    public final t3b c;
    public int c0;
    public final ck2 d;
    public final ld0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public fo5(int i, int i2, f6c f6cVar, Context context, boolean z, boolean z2) {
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
        this.x = ztc.w0;
        this.R = new hn(this, 0L, 350L, i83.h);
        this.Q = f6cVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(24.0f));
        boolean z3 = on6.a0;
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
        addView(xf0Var, zdf.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        zg0 zg0Var = new zg0(context, (byte) 2);
        this.b = zg0Var;
        v18.i(zg0Var);
        if (z2) {
            i4 = j6c.Wg;
        } else {
            i4 = j6c.A6;
        }
        m7c.W(zg0Var, i4, f6cVar);
        zg0Var.setTypeface(cm.o());
        zg0Var.setTextSize(16);
        if (on6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        zg0Var.setGravity(i5 | 48);
        boolean z4 = on6.a0;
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
        addView(zg0Var, zdf.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        t3bVar.setTextSize(14);
        if (on6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        t3bVar.setGravity(i9 | 48);
        boolean z5 = on6.a0;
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
        addView(t3bVar, zdf.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.d = ck2Var;
            ck2Var.b(-1, j6c.X5, j6c.e7);
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(3);
            boolean z6 = on6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(ck2Var, zdf.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static ld0 a(boolean z) {
        float f;
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        ld0Var.p = f;
        ld0Var.h(j6c.v0(null, j6c.N7, false), j6c.v0(null, j6c.U7, false));
        return ld0Var;
    }

    public static pq2 b(Context context, boolean z) {
        pq2 pq2Var = new pq2(new or5(new p09(j6c.vk, j6c.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(2131232376), 0, 0);
        if (z) {
            int M = cm.M(18.0f);
            int M2 = cm.M(18.0f);
            pq2Var.e = M;
            pq2Var.f = M2;
        }
        return pq2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        ck2 ck2Var = this.d;
        if (ck2Var != null) {
            ck2Var.a(z, z2);
        } else if (this.w == 2 && this.L != z) {
            this.L = z;
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.addUpdateListener(new kg4(this, (byte) 20));
                this.K.addListener(new g15(this, (byte) 10));
                this.K.setDuration(180L);
                this.K.setInterpolator(i83.g);
                this.K.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.L) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                xf0 xf0Var = this.a;
                xf0Var.setScaleX(f);
                if (!this.L) {
                    f2 = 1.0f;
                }
                xf0Var.setScaleY(f2);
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
        p09 p09Var;
        super.dispatchDraw(canvas);
        float d = this.R.d(this.S);
        if (d > 0.0f) {
            xf0 xf0Var = this.a;
            float height = (xf0Var.getHeight() / 2.0f) + xf0Var.getY() + cm.M(18.0f);
            float width = (xf0Var.getWidth() / 2.0f) + xf0Var.getX() + cm.M(18.0f);
            canvas.save();
            Paint paint2 = j6c.q0;
            int i = j6c.X5;
            f6c f6cVar = this.Q;
            paint2.setColor(j6c.u0(i, f6cVar));
            canvas.drawCircle(width, height, cm.M(11.33f) * d, j6c.q0);
            if (this.U == null) {
                p09 p09Var2 = this.W;
                if (p09Var2 == null) {
                    p09 p09Var3 = new p09(j6c.uk, j6c.vk, -1, -1, this.Q);
                    this.W = p09Var3;
                    p09Var = p09Var3;
                } else {
                    p09Var = p09Var2;
                }
                p09Var.d((int) (width - cm.M(10.0f)), 0.0f, (int) (height - cm.M(10.0f)), (int) (cm.M(10.0f) + width), 0.0f, (int) (cm.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(j6c.u0(j6c.W7, f6cVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, cm.M(10.0f) * d, paint);
            if (this.a0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232256).mutate();
                this.a0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            Drawable drawable = this.a0;
            drawable.setBounds((int) (width - (((drawable.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (height - (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.a0.getIntrinsicWidth() / 2.0f) * 0.875f * d) + width), (int) (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f * d) + height));
            this.a0.setAlpha((int) (d * 255.0f));
            this.a0.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.I = z;
    }

    public final void f(int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.V) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.U;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = ep7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.S == z && this.T == gl3.j(requirementToContact)) {
            return;
        }
        this.S = z;
        this.T = gl3.j(requirementToContact);
        this.R.f(this.S, true);
        invalidate();
    }

    public ck2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public t3b getStatusTextView() {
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
        int i = (this.R.d(this.S) > 0.0f ? 1 : (this.R.d(this.S) == 0.0f ? 0 : -1));
        f6c f6cVar = this.Q;
        if (i <= 0 && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = j6c.u0(j6c.Q6, f6cVar);
            Paint paint = this.N;
            paint.setColor(u0);
            xf0 xf0Var = this.a;
            canvas.drawCircle((xf0Var.getMeasuredWidth() / 2) + xf0Var.getLeft(), (xf0Var.getMeasuredHeight() / 2) + xf0Var.getTop(), (cm.M(4.0f) * this.M) + cm.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = on6.a0;
            byte b = this.J;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = cm.M(f);
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - cm.M(f2);
            if (this.O) {
                j6c.i0.setColor(j6c.u0(j6c.Pg, f6cVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), j6c.i0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), j6c.T0(f6cVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ck2 ck2Var = this.d;
        if (ck2Var != null) {
            z = ck2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        ck2 ck2Var = this.d;
        if (ck2Var != null) {
            ck2Var.setEnabled(z);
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
        t3b t3bVar = this.c;
        if (t3bVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = t3bVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    t3bVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        xf0 xf0Var = this.a;
        if (xf0Var != null) {
            xf0Var.invalidate();
        }
        try {
            if (this.s && xf0Var != null) {
                Drawable s = xf0Var.getImageReceiver().s();
                if (s instanceof ld0) {
                    ((ld0) s).h(j6c.v0(null, j6c.N7, false), j6c.v0(null, j6c.U7, false));
                    xf0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public fo5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
