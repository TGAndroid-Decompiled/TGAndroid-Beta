package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
public abstract class fd1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public mie G0;
    public final Paint H;
    public mie H0;
    public final LinearGradient I;
    private Path I0;
    public final Matrix J;
    public Paint J0;
    public Bitmap K;
    private Path K0;
    public final TextPaint L;
    public float[] L0;
    public final Paint M;
    private final Path M0;
    public final FrameLayout N;
    public boolean N0;
    public final uwa O;
    public int O0;
    public final o46 P;
    public final sn P0;
    public bd1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final tn0 S;
    public Paint S0;
    public final xn0 T;
    public RadialGradient T0;
    public final xn0 U;
    public Matrix U0;
    public final xn0 V;
    public final xn0 W;
    public ule a;
    public xn0 a0;
    public final FrameLayout b;
    public int b0;
    public final xnb c;
    public boolean c0;
    public final xnb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final ad1 f;
    public int f0;
    public final yc1 g0;
    public final Drawable h;
    public boolean h0;
    public final m61 i0;
    public ObjectAnimator j0;
    public kn0 k0;
    public in0 l0;
    public ubf m0;
    public final wo2 n;
    public ubf n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final yc1 q0;
    public final cd1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final vo w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final sn y0;
    public int z0;

    public fd1(Context context, FrameLayout frameLayout, uwa uwaVar, FrameLayout frameLayout2, ule uleVar, tn0 tn0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        xnb xnbVar = new xnb();
        this.c = xnbVar;
        xnb xnbVar2 = new xnb();
        this.d = xnbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = t9f.w0;
        this.g0 = new yc1(this, (byte) 0);
        this.i0 = new m61(this, 1.0f, 3.0f);
        this.q0 = new yc1(this, (byte) 1);
        i63 i63Var = i63.h;
        this.y0 = new sn(this, 0L, 300L, i63Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new sn(500L, this, i63Var);
        this.a = uleVar;
        this.N = frameLayout;
        this.O = uwaVar;
        this.b = frameLayout2;
        this.S = tn0Var;
        this.V = new xn0(tn0Var, this, 0, !g());
        this.W = new xn0(tn0Var, this, 8, false);
        this.U = new xn0(tn0Var, this, 9, false);
        xnbVar.l = true;
        int i8 = yle.X5;
        xnbVar.a = new zc1(uleVar, i8, 0.0f, (byte) 0);
        xnbVar.a();
        xnbVar.g.setColor(0);
        xnbVar.invalidateSelf();
        xnbVar2.l = true;
        xnbVar2.a = new zc1(uleVar, i8, 0.0f, (byte) 1);
        xnbVar2.a();
        xnbVar2.g.setColor(0);
        xnbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.P = new o46(frameLayout, false, new ng2(this, (byte) 10));
        ad1 ad1Var = new ad1(this, context, uwaVar, getEditTextStyle(), new y73(), uleVar, tn0Var);
        this.f = ad1Var;
        ad1Var.d0 = true;
        ad1Var.getEditText().addTextChangedListener(new rj());
        ad1Var.setFocusable(true);
        ad1Var.setFocusableInTouchMode(true);
        ad1Var.getEditText().u0 = true;
        ad1Var.getEditText().w0 = new d(this, (byte) 22);
        ad1Var.getEditText().setSupportRtlHint(true);
        ox3 editText = ad1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.T = new xn0(tn0Var, editText, i, false);
        ad1Var.getEditText().setHintColor(-1);
        ad1Var.getEditText().s(fj6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        ad1Var.getEditText().setTranslationX(nm.M(-26.0f));
        boolean z = this instanceof rl8;
        if (z) {
            ad1Var.getEditText().setGravity(48);
        }
        ad1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = ad1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(nm.M(f));
        ad1Var.setTranslationY(nm.M(z ? 1.0f : -1.0f));
        ad1Var.getEditText().addTextChangedListener(new rj(this, (byte) 1));
        ad1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(ad1Var, euh.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        cd1 cd1Var = new cd1(context);
        this.r = cd1Var;
        u0i.b(cd1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231511).mutate();
        this.h = mutate;
        ane.x(this, mutate, yle.O5, null, PorterDuff.Mode.SRC_IN);
        wo2 wo2Var = new wo2(yle.I(nm.M(18.0f), yle.u0(yle.ig, uleVar)), mutate, 0, nm.M(1.0f));
        this.n = wo2Var;
        int M = nm.M(36.0f);
        int M2 = nm.M(36.0f);
        wo2Var.h = M;
        wo2Var.n = M2;
        cd1Var.setImageDrawable(wo2Var);
        cd1Var.setScaleType(ImageView.ScaleType.CENTER);
        cd1Var.setContentDescription(fj6.M0(2131751277, null));
        cd1Var.setAlpha(0.0f);
        cd1Var.setVisibility(8);
        cd1Var.setOnClickListener(new p81(this, (byte) 5));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(cd1Var, euh.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        vo voVar = new vo(context, false, true, true);
        this.w = voVar;
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(-1);
        voVar.b(0.4f, 320L, i63Var);
        voVar.setTypeface(nm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(nm.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(voVar, euh.e(52, 16, i4 | 5));
        if (z) {
            i5 = 48;
        } else {
            i5 = 80;
        }
        int i9 = i5 | 5;
        if (z) {
            i6 = 50;
        } else {
            i6 = 0;
        }
        float f2 = i6;
        if (z) {
            i7 = 0;
        } else {
            i7 = 50;
        }
        addView(frameLayout3, euh.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return nm.n;
    }

    public int b() {
        return 0;
    }

    public abstract void c(boolean z);

    @Override
    public final void clearFocus() {
        this.f.clearFocus();
    }

    public abstract void d(boolean z);

    @Override
    public void dispatchDraw(android.graphics.Canvas r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                m61 m61Var = this.i0;
                if (action == 0 && !this.s0) {
                    if ((this instanceof pd1) && ((pd1) this).R1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        ad1 ad1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && ad1Var != childAt) {
                                float x = childAt.getX();
                                float y = childAt.getY();
                                float x2 = childAt.getX() + childAt.getWidth();
                                float y2 = childAt.getY() + childAt.getHeight();
                                RectF rectF = this.C0;
                                rectF.set(x, y, x2, y2);
                                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                                    return super.dispatchTouchEvent(motionEvent);
                                }
                            }
                            i++;
                        } else {
                            this.P.b(false);
                            ad1Var.getEditText().setForceCursorEnd(true);
                            ad1Var.getEditText().requestFocus();
                            ux3 ux3Var = ad1Var.a;
                            ux3Var.requestFocus();
                            zx3 zx3Var = ad1Var.T;
                            if (zx3Var != null) {
                                ((w22) ((kq6) zx3Var).b).v(ux3Var);
                            } else {
                                nm.J3(ux3Var);
                            }
                            ad1Var.getEditText().setScrollY(0);
                            m61Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        m61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ad1 ad1Var;
        float max;
        RectF rectF = this.D0;
        if (view == this.f) {
            if (this instanceof rl8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.r0) * Math.max(0, (ad1Var.getHeight() - nm.M(82.0f)) - ad1Var.getScrollY());
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(0.0f, max);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            canvas.save();
            Matrix matrix = this.J;
            matrix.reset();
            matrix.postTranslate(0.0f, rectF.top - 1.0f);
            LinearGradient linearGradient = this.I;
            linearGradient.setLocalMatrix(matrix);
            float f = rectF.left;
            float f2 = rectF.top;
            Paint paint = this.H;
            canvas.drawRect(f, f2, rectF.right, nm.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - nm.M(10.0f), rectF.right, rectF.bottom, paint);
            canvas.restore();
            canvas.restore();
            return drawChild;
        } else if (f(view)) {
            canvas.save();
            canvas.clipRect(rectF);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public abstract boolean e();

    public boolean f(View view) {
        return true;
    }

    public boolean g() {
        return true;
    }

    public RectF getBounds() {
        return this.D0;
    }

    public int getCaptionDefaultLimit() {
        return 0;
    }

    public int getCaptionLimit() {
        if (t9f.h(this.b0).p()) {
            return getCaptionPremiumLimit();
        }
        return getCaptionDefaultLimit();
    }

    public int getCaptionPremiumLimit() {
        return 0;
    }

    public int getCodePointCount() {
        return this.x;
    }

    public int getEditTextHeight() {
        return (int) this.y0.c;
    }

    public int getEditTextHeightClosedKeyboard() {
        return Math.min(nm.M(82.0f), this.f.getHeight());
    }

    public int getEditTextLeft() {
        return 0;
    }

    public int getEditTextStyle() {
        return 2;
    }

    public float getOver2Alpha() {
        return this.P0.c;
    }

    public int getSelectionLength() {
        ad1 ad1Var = this.f;
        if (ad1Var != null && ad1Var.getEditText() != null) {
            try {
                return ad1Var.getEditText().getSelectionEnd() - ad1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        ad1 ad1Var = this.f;
        ad1Var.getEditText().invalidate();
        ad1Var.getEmojiButton().invalidate();
        bd1 bd1Var = this.Q;
        if (bd1Var != null) {
            bd1Var.invalidate();
        }
        if (ad1Var.getEmojiView() != null && g()) {
            ad1Var.getEmojiView().invalidate();
        }
    }

    public final boolean o() {
        if (getCodePointCount() > getCaptionLimit()) {
            return true;
        }
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            Bitmap bitmap = this.K;
            if (bitmap != null) {
                bitmap.recycle();
                this.K = null;
            }
            TextPaint textPaint = this.L;
            textPaint.setColor(-16777216);
            textPaint.setTextSize(nm.M(16.0f));
            String M0 = fj6.M0(2131754447, null);
            this.K = Bitmap.createBitmap((int) Math.ceil(textPaint.measureText(M0)), (int) Math.ceil(textPaint.getFontMetrics().descent - textPaint.getFontMetrics().ascent), Bitmap.Config.ARGB_8888);
            new Canvas(this.K).drawText(M0, 0.0f, -((int) textPaint.getFontMetrics().ascent), textPaint);
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.u0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.v0 = null;
        this.x0 = null;
        Bitmap bitmap2 = this.K;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.K = null;
        }
    }

    public final boolean p() {
        ad1 ad1Var = this.f;
        boolean z = ad1Var.y;
        o46 o46Var = this.P;
        if (z && ad1Var.getEmojiView() != null) {
            if (o46Var.c()) {
                ad1Var.getEmojiView().y();
                return true;
            }
            vx3 vx3Var = ad1Var.d;
            if (vx3Var != null) {
                vx3Var.y();
                ad1Var.d.r(false);
            }
            return true;
        } else if (ad1Var.e) {
            ad1Var.m(true);
            return true;
        } else if ((!ad1Var.w && !o46Var.c()) || o46Var.d) {
            return false;
        } else {
            ad1Var.l();
            ad1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(kn0 kn0Var) {
        this.k0 = kn0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        bd1 bd1Var = this.Q;
        if (bd1Var != null) {
            bd1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(ubf ubfVar) {
        this.m0 = ubfVar;
    }

    public void setOnKeyboardOpen(ubf ubfVar) {
        this.n0 = ubfVar;
    }

    @Override
    public void setPressed(boolean z) {
        boolean z2;
        super.setPressed(z);
        if (z && !this.s0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.i0.c(z2);
    }

    public void setText(CharSequence charSequence) {
        this.c0 = true;
        this.f.setText(charSequence);
    }

    public abstract void u(float f);

    public final void v(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        if (spannableStringBuilder == null && charSequence == null) {
            this.F0 = false;
            invalidate();
            return;
        }
        this.F0 = true;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = "";
        }
        this.G0 = new mie(spannableStringBuilder, 14.0f, nm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new mie(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof pd1;
    }

    public void x(int i) {
        int bottomPadding;
        uwa uwaVar = this.O;
        if (uwaVar != null) {
            uwaVar.K();
        }
        ad1 ad1Var = this.f;
        boolean z = false;
        if (ad1Var.e) {
            i = Math.max(0, ad1Var.getEmojiPadding() + a());
        } else if (ad1Var.Q) {
            i = Math.max(0, ad1Var.getKeyboardHeight() + a());
        }
        if (uwaVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = uwaVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof rl8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = nm.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(ib.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(i63.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        if (max > nm.M(20.0f)) {
            z = true;
        }
        this.p0 = z;
        yc1 yc1Var = this.q0;
        nm.r(yc1Var);
        nm.h3(yc1Var);
        if (max < nm.M(20.0f)) {
            ad1Var.getEditText().clearFocus();
            ad1Var.m(true);
        }
    }

    public void y() {
        if (this.Q != null) {
            float translationY = ((View) getParent()).getTranslationY() - this.y0.c;
            if (this.Q.getY() != translationY) {
                this.Q.setTranslationY(translationY);
                this.Q.invalidate();
            }
        }
    }

    public void n() {
    }

    public void t() {
    }

    public void q(boolean z) {
    }

    public void r(int i) {
    }

    public void setUiBlurBitmap(wbf wbfVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
