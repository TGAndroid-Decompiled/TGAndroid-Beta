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
public final class ug5 extends FrameLayout implements otb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final rtb N;
    public final tm O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public fq8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final af0 a;
    public final cg0 b;
    public final tra c;
    public final di2 d;
    public final oc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public ug5(int i, int i2, rtb rtbVar, Context context, boolean z, boolean z2) {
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
        this.x = xgc.t0;
        this.O = new tm(this, 0L, 350L, j63.h);
        this.N = rtbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(24.0f));
        boolean z3 = of6.a0;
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
        addView(af0Var, sye.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        cg0 cg0Var = new cg0(context, (byte) 2);
        this.b = cg0Var;
        ds7.i(cg0Var);
        if (z2) {
            i4 = wtb.eh;
        } else {
            i4 = wtb.G6;
        }
        uub.W(cg0Var, i4, rtbVar);
        cg0Var.setTypeface(ol.o());
        cg0Var.setTextSize(16);
        if (of6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        cg0Var.setGravity(i5 | 48);
        boolean z4 = of6.a0;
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
        addView(cg0Var, sye.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        tra traVar = new tra(context);
        this.c = traVar;
        traVar.setTextSize(14);
        if (of6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        traVar.setGravity(i9 | 48);
        boolean z5 = of6.a0;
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
        addView(traVar, sye.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            di2 di2Var = new di2(21, rtbVar, context);
            this.d = di2Var;
            di2Var.b(-1, wtb.d6, wtb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z6 = of6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(di2Var, sye.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ol.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static oc0 a(boolean z) {
        float f;
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        oc0Var.p = f;
        oc0Var.h(wtb.w0(null, wtb.T7, false), wtb.w0(null, wtb.a8, false));
        return oc0Var;
    }

    public static po2 b(Context context, boolean z) {
        po2 po2Var = new po2(new dk5(new fq8(wtb.Dk, wtb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(2131232370), 0, 0);
        if (z) {
            int M = ol.M(18.0f);
            int M2 = ol.M(18.0f);
            po2Var.e = M;
            po2Var.f = M2;
        }
        return po2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        di2 di2Var = this.d;
        if (di2Var != null) {
            di2Var.a(z, z2);
        } else if (this.w == 2 && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.addUpdateListener(new xh4(this, (byte) 13));
                this.H.addListener(new zd5(this, (byte) 2));
                this.H.setDuration(180L);
                this.H.setInterpolator(j63.g);
                this.H.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.I) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                af0 af0Var = this.a;
                af0Var.setScaleX(f);
                if (!this.I) {
                    f2 = 1.0f;
                }
                af0Var.setScaleY(f2);
                if (!this.I) {
                    f3 = 0.0f;
                }
                this.J = f3;
            }
            invalidate();
        }
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2) {
        this.f = obj;
        this.n = charSequence2;
        this.h = charSequence;
        this.F = false;
        this.r = false;
        this.s = false;
        f(0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        fq8 fq8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            af0 af0Var = this.a;
            float height = (af0Var.getHeight() / 2.0f) + af0Var.getY() + ol.M(18.0f);
            float width = (af0Var.getWidth() / 2.0f) + af0Var.getX() + ol.M(18.0f);
            canvas.save();
            Paint paint2 = wtb.s0;
            int i = wtb.d6;
            rtb rtbVar = this.N;
            paint2.setColor(wtb.v0(i, rtbVar));
            canvas.drawCircle(width, height, ol.M(11.33f) * d, wtb.s0);
            if (this.R == null) {
                fq8 fq8Var2 = this.T;
                if (fq8Var2 == null) {
                    fq8 fq8Var3 = new fq8(wtb.Ck, wtb.Dk, -1, -1, this.N);
                    this.T = fq8Var3;
                    fq8Var = fq8Var3;
                } else {
                    fq8Var = fq8Var2;
                }
                fq8Var.d((int) (width - ol.M(10.0f)), 0.0f, (int) (height - ol.M(10.0f)), (int) (ol.M(10.0f) + width), 0.0f, (int) (ol.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(wtb.v0(wtb.c8, rtbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, ol.M(10.0f) * d, paint);
            if (this.U == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232250).mutate();
                this.U = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            Drawable drawable = this.U;
            drawable.setBounds((int) (width - (((drawable.getIntrinsicWidth() / 2.0f) * 0.875f) * d)), (int) (height - (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f) * d)), (int) (((this.U.getIntrinsicWidth() / 2.0f) * 0.875f * d) + width), (int) (((this.U.getIntrinsicHeight() / 2.0f) * 0.875f * d) + height));
            this.U.setAlpha((int) (d * 255.0f));
            this.U.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.F = z;
    }

    public final void f(int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = yg7.s1(this.x).O2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == uh3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = uh3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public di2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public tra getStatusTextView() {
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
        int i = (this.O.d(this.P) > 0.0f ? 1 : (this.O.d(this.P) == 0.0f ? 0 : -1));
        rtb rtbVar = this.N;
        if (i <= 0 && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = wtb.v0(wtb.W6, rtbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            af0 af0Var = this.a;
            canvas.drawCircle((af0Var.getMeasuredWidth() / 2) + af0Var.getLeft(), (af0Var.getMeasuredHeight() / 2) + af0Var.getTop(), (ol.M(4.0f) * this.J) + ol.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = of6.a0;
            byte b = this.G;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = ol.M(f);
            int measuredWidth = getMeasuredWidth();
            if (of6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - ol.M(f2);
            if (this.L) {
                wtb.k0.setColor(wtb.v0(wtb.Xg, rtbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), wtb.k0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), wtb.U0("paintDivider", rtbVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        di2 di2Var = this.d;
        if (di2Var != null) {
            z = di2Var.a.q;
        } else {
            z = this.I;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        di2 di2Var = this.d;
        if (di2Var != null) {
            di2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override
    public final void updateColors() {
        int textColor;
        tra traVar = this.c;
        if (traVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = traVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    traVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        af0 af0Var = this.a;
        if (af0Var != null) {
            af0Var.invalidate();
        }
        try {
            if (this.s && af0Var != null) {
                Drawable t = af0Var.getImageReceiver().t();
                if (t instanceof oc0) {
                    ((oc0) t).h(wtb.w0(null, wtb.T7, false), wtb.w0(null, wtb.a8, false));
                    af0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public ug5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
