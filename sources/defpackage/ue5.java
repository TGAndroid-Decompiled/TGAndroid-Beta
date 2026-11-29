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
public final class ue5 extends FrameLayout implements tqb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final wqb N;
    public final mn O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public mn8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final df0 a;
    public final fg0 b;
    public final yoa c;
    public final vh2 d;
    public final rc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public ue5(int i, int i2, wqb wqbVar, Context context, boolean z, boolean z2) {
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
        this.x = aec.t0;
        this.O = new mn(this, 0L, 350L, r53.h);
        this.N = wqbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(24.0f));
        boolean z3 = nd6.a0;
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
        addView(df0Var, dve.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        fg0 fg0Var = new fg0(context, (byte) 2);
        this.b = fg0Var;
        op7.i(fg0Var);
        if (z2) {
            i4 = brb.eh;
        } else {
            i4 = brb.G6;
        }
        asb.W(fg0Var, i4, wqbVar);
        fg0Var.setTypeface(hm.o());
        fg0Var.setTextSize(16);
        if (nd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        fg0Var.setGravity(i5 | 48);
        boolean z4 = nd6.a0;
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
        addView(fg0Var, dve.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        yoaVar.setTextSize(14);
        if (nd6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        yoaVar.setGravity(i9 | 48);
        boolean z5 = nd6.a0;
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
        addView(yoaVar, dve.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.d = vh2Var;
            vh2Var.b(-1, brb.d6, brb.k7);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            boolean z6 = nd6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(vh2Var, dve.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.L(2.0f));
        }
        setWillNotDraw(false);
    }

    public static rc0 a(boolean z) {
        float f;
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        rc0Var.p = f;
        rc0Var.h(brb.w0(null, brb.T7, false), brb.w0(null, brb.a8, false));
        return rc0Var;
    }

    public static go2 b(Context context, boolean z) {
        go2 go2Var = new go2(new di5(new mn8(brb.Dk, brb.Ck, -1, -1, null), (byte) 4), context.getResources().getDrawable(2131232368), 0, 0);
        if (z) {
            int L = hm.L(18.0f);
            int L2 = hm.L(18.0f);
            go2Var.e = L;
            go2Var.f = L2;
        }
        return go2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        vh2 vh2Var = this.d;
        if (vh2Var != null) {
            vh2Var.a(z, z2);
        } else if (this.w == 2 && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.addUpdateListener(new ah4(this, (byte) 11));
                this.H.addListener(new zb5(this, (byte) 2));
                this.H.setDuration(180L);
                this.H.setInterpolator(r53.g);
                this.H.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.I) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                df0 df0Var = this.a;
                df0Var.setScaleX(f);
                if (!this.I) {
                    f2 = 1.0f;
                }
                df0Var.setScaleY(f2);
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
        mn8 mn8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            df0 df0Var = this.a;
            float height = (df0Var.getHeight() / 2.0f) + df0Var.getY() + hm.L(18.0f);
            float width = (df0Var.getWidth() / 2.0f) + df0Var.getX() + hm.L(18.0f);
            canvas.save();
            Paint paint2 = brb.s0;
            int i = brb.d6;
            wqb wqbVar = this.N;
            paint2.setColor(brb.v0(i, wqbVar));
            canvas.drawCircle(width, height, hm.L(11.33f) * d, brb.s0);
            if (this.R == null) {
                mn8 mn8Var2 = this.T;
                if (mn8Var2 == null) {
                    mn8 mn8Var3 = new mn8(brb.Ck, brb.Dk, -1, -1, this.N);
                    this.T = mn8Var3;
                    mn8Var = mn8Var3;
                } else {
                    mn8Var = mn8Var2;
                }
                mn8Var.d((int) (width - hm.L(10.0f)), 0.0f, (int) (height - hm.L(10.0f)), (int) (hm.L(10.0f) + width), 0.0f, (int) (hm.L(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(brb.v0(brb.c8, wqbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, hm.L(10.0f) * d, paint);
            if (this.U == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232248).mutate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = ye7.t1(this.x).Q2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == fh3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = fh3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public vh2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public yoa getStatusTextView() {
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
        wqb wqbVar = this.N;
        if (i <= 0 && this.w == 2 && (this.I || this.J > 0.0f)) {
            int v0 = brb.v0(brb.W6, wqbVar);
            Paint paint = this.K;
            paint.setColor(v0);
            df0 df0Var = this.a;
            canvas.drawCircle((df0Var.getMeasuredWidth() / 2) + df0Var.getLeft(), (df0Var.getMeasuredHeight() / 2) + df0Var.getTop(), (hm.L(4.0f) * this.J) + hm.L(18.0f), paint);
        }
        if (this.F) {
            boolean z = nd6.a0;
            byte b = this.G;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int L = hm.L(f);
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                f2 = b + 72;
            }
            int L2 = measuredWidth - hm.L(f2);
            if (this.L) {
                brb.k0.setColor(brb.v0(brb.Xg, wqbVar));
                canvas.drawRect(L, getMeasuredHeight() - 1, L2, getMeasuredHeight(), brb.k0);
                return;
            }
            canvas.drawRect(L, getMeasuredHeight() - 1, L2, getMeasuredHeight(), brb.U0("paintDivider", wqbVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        vh2 vh2Var = this.d;
        if (vh2Var != null) {
            z = vh2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        vh2 vh2Var = this.d;
        if (vh2Var != null) {
            vh2Var.setEnabled(z);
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
        yoa yoaVar = this.c;
        if (yoaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = yoaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    yoaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        df0 df0Var = this.a;
        if (df0Var != null) {
            df0Var.invalidate();
        }
        try {
            if (this.s && df0Var != null) {
                Drawable t = df0Var.getImageReceiver().t();
                if (t instanceof rc0) {
                    ((rc0) t).h(brb.w0(null, brb.T7, false), brb.w0(null, brb.a8, false));
                    df0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public ue5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
