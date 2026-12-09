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
public final class ni5 extends FrameLayout implements fwb {
    public int E;
    public boolean F;
    public final byte G;
    public ValueAnimator H;
    public boolean I;
    public float J;
    public final Paint K;
    public final boolean L;
    public final boolean M;
    public final iwb N;
    public final gn O;
    public boolean P;
    public long Q;
    public TL_account.requirementToContactPremium R;
    public boolean S;
    public bt8 T;
    public Drawable U;
    public Paint V;
    public int W;
    public final lf0 a;
    public final ng0 b;
    public final qua c;
    public final mi2 d;
    public final zc0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    public ni5(int i, int i2, iwb iwbVar, Context context, boolean z, boolean z2) {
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
        this.x = njc.t0;
        this.O = new gn(this, 0L, 350L, t63.h);
        this.N = iwbVar;
        this.w = i;
        this.L = z2;
        this.F = false;
        this.G = i2;
        this.M = z;
        this.e = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(24.0f));
        boolean z3 = kh6.a0;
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
        addView(lf0Var, k1f.d(46, 46.0f, i12, f, 6.0f, f2, 0.0f));
        ng0 ng0Var = new ng0(context, (byte) 2);
        this.b = ng0Var;
        dv7.i(ng0Var);
        if (z2) {
            i4 = nwb.ch;
        } else {
            i4 = nwb.G6;
        }
        lxb.W(ng0Var, i4, iwbVar);
        ng0Var.setTypeface(bm.o());
        ng0Var.setTextSize(16);
        if (kh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        ng0Var.setGravity(i5 | 48);
        boolean z4 = kh6.a0;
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
        addView(ng0Var, k1f.d(-1, 20.0f, i13, f4, 10.0f, i8 + i2, 0.0f));
        qua quaVar = new qua(context);
        this.c = quaVar;
        quaVar.setTextSize(14);
        if (kh6.a0) {
            i9 = 5;
        } else {
            i9 = 3;
        }
        quaVar.setGravity(i9 | 48);
        boolean z5 = kh6.a0;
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
        addView(quaVar, k1f.d(-1, 20.0f, i14, i11 + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.d = mi2Var;
            mi2Var.b(-1, nwb.d6, nwb.k7);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(3);
            boolean z6 = kh6.a0;
            int i15 = (z6 ? 5 : 3) | 48;
            if (z6) {
                f3 = 0.0f;
            } else {
                f3 = i2 + 40;
            }
            addView(mi2Var, k1f.d(24, 24.0f, i15, f3, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.K = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static zc0 a(boolean z) {
        float f;
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.f(8);
        if (z) {
            f = 0.8f;
        } else {
            f = 1.1f;
        }
        zc0Var.p = f;
        zc0Var.h(nwb.x0(null, nwb.T7, false), nwb.x0(null, nwb.a8, false));
        return zc0Var;
    }

    public static zo2 b(Context context, boolean z) {
        zo2 zo2Var = new zo2(new xl5(new bt8(nwb.Bk, nwb.Ak, -1, -1, null), (byte) 5), context.getResources().getDrawable(2131232372), 0, 0);
        if (z) {
            int M = bm.M(18.0f);
            int M2 = bm.M(18.0f);
            zo2Var.e = M;
            zo2Var.f = M2;
        }
        return zo2Var;
    }

    public final void c(boolean z, boolean z2) {
        float f;
        mi2 mi2Var = this.d;
        if (mi2Var != null) {
            mi2Var.a(z, z2);
        } else if (this.w == 2 && this.I != z) {
            this.I = z;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.addUpdateListener(new gc4(this, (byte) 21));
                this.H.addListener(new cx4(this, (byte) 8));
                this.H.setDuration(180L);
                this.H.setInterpolator(t63.g);
                this.H.start();
            } else {
                float f2 = 0.82f;
                float f3 = 1.0f;
                if (this.I) {
                    f = 0.82f;
                } else {
                    f = 1.0f;
                }
                lf0 lf0Var = this.a;
                lf0Var.setScaleX(f);
                if (!this.I) {
                    f2 = 1.0f;
                }
                lf0Var.setScaleY(f2);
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
        bt8 bt8Var;
        super.dispatchDraw(canvas);
        float d = this.O.d(this.P);
        if (d > 0.0f) {
            lf0 lf0Var = this.a;
            float height = (lf0Var.getHeight() / 2.0f) + lf0Var.getY() + bm.M(18.0f);
            float width = (lf0Var.getWidth() / 2.0f) + lf0Var.getX() + bm.M(18.0f);
            canvas.save();
            Paint paint2 = nwb.s0;
            int i = nwb.d6;
            iwb iwbVar = this.N;
            paint2.setColor(nwb.w0(i, iwbVar));
            canvas.drawCircle(width, height, bm.M(11.33f) * d, nwb.s0);
            if (this.R == null) {
                bt8 bt8Var2 = this.T;
                if (bt8Var2 == null) {
                    bt8 bt8Var3 = new bt8(nwb.Ak, nwb.Bk, -1, -1, this.N);
                    this.T = bt8Var3;
                    bt8Var = bt8Var3;
                } else {
                    bt8Var = bt8Var2;
                }
                bt8Var.d((int) (width - bm.M(10.0f)), 0.0f, (int) (height - bm.M(10.0f)), (int) (bm.M(10.0f) + width), 0.0f, (int) (bm.M(10.0f) + height));
                paint = this.T.f;
            } else {
                Paint paint3 = this.V;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.V = paint3;
                }
                paint3.setColor(nwb.w0(nwb.c8, iwbVar));
                paint = this.V;
            }
            canvas.drawCircle(width, height, bm.M(10.0f) * d, paint);
            if (this.U == null) {
                Drawable mutate = getContext().getResources().getDrawable(2131232252).mutate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni5.f(int):void");
    }

    public final void g() {
        TL_account.RequirementToContact requirementToContact = null;
        if (this.S) {
            TL_account.requirementToContactPremium requirementtocontactpremium = this.R;
            if (requirementtocontactpremium != null) {
                requirementToContact = requirementtocontactpremium;
            } else if (this.f instanceof TLRPC.User) {
                requirementToContact = xi7.s1(this.x).P2(((TLRPC.User) this.f).id);
            }
        }
        boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
        if (this.P == z && this.Q == gi3.j(requirementToContact)) {
            return;
        }
        this.P = z;
        this.Q = gi3.j(requirementToContact);
        this.O.f(this.P, true);
        invalidate();
    }

    public mi2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public qua getStatusTextView() {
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
        iwb iwbVar = this.N;
        if (i <= 0 && this.w == 2 && (this.I || this.J > 0.0f)) {
            int w0 = nwb.w0(nwb.W6, iwbVar);
            Paint paint = this.K;
            paint.setColor(w0);
            lf0 lf0Var = this.a;
            canvas.drawCircle((lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft(), (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop(), (bm.M(4.0f) * this.J) + bm.M(18.0f), paint);
        }
        if (this.F) {
            boolean z = kh6.a0;
            byte b = this.G;
            if (z) {
                f = 0.0f;
            } else {
                f = b + 72;
            }
            int M = bm.M(f);
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                f2 = b + 72;
            }
            int M2 = measuredWidth - bm.M(f2);
            if (this.L) {
                nwb.k0.setColor(nwb.w0(nwb.Vg, iwbVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), nwb.k0);
                return;
            }
            canvas.drawRect(M, getMeasuredHeight() - 1, M2, getMeasuredHeight(), nwb.V0("paintDivider", iwbVar));
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mi2 mi2Var = this.d;
        if (mi2Var != null) {
            z = mi2Var.a.q;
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }

    public void setCheckBoxEnabled(boolean z) {
        mi2 mi2Var = this.d;
        if (mi2Var != null) {
            mi2Var.setEnabled(z);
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
        qua quaVar = this.c;
        if (quaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = quaVar.getTextColor()) != this.W) {
                    this.W = textColor;
                    quaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        lf0 lf0Var = this.a;
        if (lf0Var != null) {
            lf0Var.invalidate();
        }
        try {
            if (this.s && lf0Var != null) {
                Drawable t = lf0Var.getImageReceiver().t();
                if (t instanceof zc0) {
                    ((zc0) t).h(nwb.x0(null, nwb.T7, false), nwb.x0(null, nwb.a8, false));
                    lf0Var.invalidate();
                }
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public ni5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
