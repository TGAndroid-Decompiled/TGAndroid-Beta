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
public final class jh5 extends FrameLayout implements kvb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final nvb N;
    public final zm O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public wr8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final gf0 a;
    public final ig0 b;
    public final tta c;
    public final ii2 d;
    public final uc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public jh5(int i, int i2, nvb nvbVar, Context context, boolean z, boolean z2) {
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
        this.x = uic.t0;
        this.O = new zm(this, 0L, 350L, n63.h);
        this.N = nvbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(24.0f));
        boolean z3 = fg6.a0;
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
        addView(gf0Var, n0f.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        ig0 ig0Var = new ig0(context, (byte) 2);
        this.b = ig0Var;
        yt7.i(ig0Var);
        if (z2) {
            i4 = svb.ch;
        } else {
            i4 = svb.G6;
        }
        qwb.W(ig0Var, i4, nvbVar);
        ig0Var.setTypeface(ul.o());
        ig0Var.setTextSize(16);
        if (fg6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        ig0Var.setGravity(i5 | 48);
        boolean z4 = fg6.a0;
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
        addView(ig0Var, n0f.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        ttaVar.setTextSize(14);
        if (fg6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        ttaVar.setGravity(i9 | 48);
        boolean z5 = fg6.a0;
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
        addView(ttaVar, n0f.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.d = ii2Var;
            ii2Var.b(-1, svb.d6, svb.k7);
            ii2Var.setDrawUnchecked(false);
            ii2Var.setDrawBackgroundAsArc(3);
            boolean z6 = fg6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(ii2Var, n0f.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ul.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static uc0 a(boolean z) {
        float f;
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        uc0Var.p = f;
        uc0Var.h(svb.x0(null, svb.T7, false), svb.x0(null, svb.a8, false));
        return uc0Var;
    }

    public static uo2 b(Context context, boolean z) {
        uo2 uo2Var = new uo2(new tk5(new wr8(svb.Bk, svb.Ak, -1, -1, null), (byte) 4), context.getResources().getDrawable(2131232370), 0, 0);
        if (z) {
            int M = ul.M(18.0f);
            int M2 = ul.M(18.0f);
            uo2Var.e = M;
            uo2Var.f = M2;
        }
        return uo2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        ii2 ii2Var = this.d;
        if (ii2Var != null) {
            ii2Var.a(z, z2);
        } else if (this.w == 2 && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.addUpdateListener(new dc4(this, (byte) 17));
                this.H.addListener(new xw4(this, (byte) 6));
                this.H.setDuration(180L);
                this.H.setInterpolator(n63.g);
                this.H.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.I) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                gf0 gf0Var = this.a;
                gf0Var.setScaleX(f);
                if (!this.I) {
                    f2 = 1.0f;
                }
                gf0Var.setScaleY(f2);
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
        wr8 wr8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            gf0 gf0Var = this.a;
            float height = (gf0Var.getHeight() / 2.0f) + gf0Var.getY() + ul.M(18.0f);
            float width = (gf0Var.getWidth() / 2.0f) + gf0Var.getX() + ul.M(18.0f);
            canvas.save();
            Paint paint2 = svb.s0;
            int i = svb.d6;
            nvb nvbVar = this.N;
            paint2.setColor(svb.w0(i, nvbVar));
            canvas.drawCircle(width, height, ul.M(11.33f) * d, svb.s0);
            if (this.R == null) {
                wr8 wr8Var2 = this.T;
                if (wr8Var2 == null) {
                    wr8 wr8Var3 = new wr8(svb.Ak, svb.Bk, -1, -1, this.N);
                    this.T = wr8Var3;
                    wr8Var = wr8Var3;
                } else {
                    wr8Var = wr8Var2;
                }
                wr8Var.d((int) (width - ul.M(10.0f)), 0.0f, (int) (height - ul.M(10.0f)), (int) (ul.M(10.0f) + width), 0.0f, (int) (ul.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(svb.w0(svb.c8, nvbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, ul.M(10.0f) * d, paint);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = qh7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == ai3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = ai3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public ii2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public tta getStatusTextView() {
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
        nvb nvbVar = this.N;
        if (i <= 0 && this.w == 2 && (this.I || this.J > 0.0f)) {
            int w0 = svb.w0(svb.W6, nvbVar);
            Paint paint = this.K;
            paint.setColor(w0);
            gf0 gf0Var = this.a;
            canvas.drawCircle((gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft(), (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop(), (ul.M(4.0f) * this.J) + ul.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = fg6.a0;
            byte b = this.G;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = ul.M(f);
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - ul.M(f2);
            if (this.L) {
                svb.k0.setColor(svb.w0(svb.Vg, nvbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), svb.k0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), svb.V0("paintDivider", nvbVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ii2 ii2Var = this.d;
        if (ii2Var != null) {
            z = ii2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        ii2 ii2Var = this.d;
        if (ii2Var != null) {
            ii2Var.setEnabled(z);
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
        tta ttaVar = this.c;
        if (ttaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = ttaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    ttaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        gf0 gf0Var = this.a;
        if (gf0Var != null) {
            gf0Var.invalidate();
        }
        try {
            if (this.s && gf0Var != null) {
                Drawable t = gf0Var.getImageReceiver().t();
                if (t instanceof uc0) {
                    ((uc0) t).h(svb.x0(null, svb.T7, false), svb.x0(null, svb.a8, false));
                    gf0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public jh5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
