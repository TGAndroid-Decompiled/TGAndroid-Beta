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
public abstract class ed1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public qfe G0;
    public final Paint H;
    public qfe H0;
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
    public final zua O;
    public int O0;
    public final n46 P;
    public final sn P0;
    public ad1 Q;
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
    public wie a;
    public xn0 a0;
    public final FrameLayout b;
    public int b0;
    public final xlb c;
    public boolean c0;
    public final xlb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final zc1 f;
    public int f0;
    public final xc1 g0;
    public final Drawable h;
    public boolean h0;
    public final l61 i0;
    public ObjectAnimator j0;
    public kn0 k0;
    public in0 l0;
    public d8f m0;
    public final vo2 n;
    public d8f n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final xc1 q0;
    public final bd1 r;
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

    public ed1(Context context, FrameLayout frameLayout, zua zuaVar, FrameLayout frameLayout2, wie wieVar, tn0 tn0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        xlb xlbVar = new xlb();
        this.c = xlbVar;
        xlb xlbVar2 = new xlb();
        this.d = xlbVar2;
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
        this.b0 = b6f.w0;
        this.g0 = new xc1(this, (byte) 0);
        this.i0 = new l61(this, 1.0f, 3.0f);
        this.q0 = new xc1(this, (byte) 1);
        h63 h63Var = h63.h;
        this.y0 = new sn(this, 0L, 300L, h63Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new sn(500L, this, h63Var);
        this.a = wieVar;
        this.N = frameLayout;
        this.O = zuaVar;
        this.b = frameLayout2;
        this.S = tn0Var;
        this.V = new xn0(tn0Var, this, 0, !g());
        this.W = new xn0(tn0Var, this, 8, false);
        this.U = new xn0(tn0Var, this, 9, false);
        xlbVar.l = true;
        int i8 = aje.X5;
        xlbVar.a = new yc1(wieVar, i8, 0.0f, (byte) 0);
        xlbVar.a();
        xlbVar.g.setColor(0);
        xlbVar.invalidateSelf();
        xlbVar2.l = true;
        xlbVar2.a = new yc1(wieVar, i8, 0.0f, (byte) 1);
        xlbVar2.a();
        xlbVar2.g.setColor(0);
        xlbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.P = new n46(frameLayout, false, new mg2(this, (byte) 10));
        zc1 zc1Var = new zc1(this, context, zuaVar, getEditTextStyle(), new x73(), wieVar, tn0Var);
        this.f = zc1Var;
        zc1Var.d0 = true;
        zc1Var.getEditText().addTextChangedListener(new rj());
        zc1Var.setFocusable(true);
        zc1Var.setFocusableInTouchMode(true);
        zc1Var.getEditText().u0 = true;
        zc1Var.getEditText().w0 = new d(this, (byte) 22);
        zc1Var.getEditText().setSupportRtlHint(true);
        nx3 editText = zc1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.T = new xn0(tn0Var, editText, i, false);
        zc1Var.getEditText().setHintColor(-1);
        zc1Var.getEditText().s(ki6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        zc1Var.getEditText().setTranslationX(nm.M(-26.0f));
        boolean z = this instanceof zj8;
        if (z) {
            zc1Var.getEditText().setGravity(48);
        }
        zc1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = zc1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(nm.M(f));
        zc1Var.setTranslationY(nm.M(z ? 1.0f : -1.0f));
        zc1Var.getEditText().addTextChangedListener(new rj(this, (byte) 1));
        zc1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(zc1Var, nqh.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        bd1 bd1Var = new bd1(context);
        this.r = bd1Var;
        cxh.b(bd1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231511).mutate();
        this.h = mutate;
        cke.x(this, mutate, aje.O5, null, PorterDuff.Mode.SRC_IN);
        vo2 vo2Var = new vo2(aje.I(nm.M(18.0f), aje.u0(aje.ig, wieVar)), mutate, 0, nm.M(1.0f));
        this.n = vo2Var;
        int M = nm.M(36.0f);
        int M2 = nm.M(36.0f);
        vo2Var.h = M;
        vo2Var.n = M2;
        bd1Var.setImageDrawable(vo2Var);
        bd1Var.setScaleType(ImageView.ScaleType.CENTER);
        bd1Var.setContentDescription(ki6.M0(2131751277, null));
        bd1Var.setAlpha(0.0f);
        bd1Var.setVisibility(8);
        bd1Var.setOnClickListener(new o81(this, (byte) 5));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(bd1Var, nqh.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        vo voVar = new vo(context, false, true, true);
        this.w = voVar;
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(-1);
        voVar.b(0.4f, 320L, h63Var);
        voVar.setTypeface(nm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(nm.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(voVar, nqh.e(52, 16, i4 | 5));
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
        addView(frameLayout3, nqh.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                l61 l61Var = this.i0;
                if (action == 0 && !this.s0) {
                    if ((this instanceof od1) && ((od1) this).R1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        zc1 zc1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && zc1Var != childAt) {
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
                            zc1Var.getEditText().setForceCursorEnd(true);
                            zc1Var.getEditText().requestFocus();
                            tx3 tx3Var = zc1Var.a;
                            tx3Var.requestFocus();
                            yx3 yx3Var = zc1Var.T;
                            if (yx3Var != null) {
                                ((v22) ((pp6) yx3Var).b).v(tx3Var);
                            } else {
                                nm.J3(tx3Var);
                            }
                            zc1Var.getEditText().setScrollY(0);
                            l61Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        l61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zc1 zc1Var;
        float max;
        RectF rectF = this.D0;
        if (view == this.f) {
            if (this instanceof zj8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.r0) * Math.max(0, (zc1Var.getHeight() - nm.M(82.0f)) - zc1Var.getScrollY());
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
        if (b6f.h(this.b0).p()) {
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
        zc1 zc1Var = this.f;
        if (zc1Var != null && zc1Var.getEditText() != null) {
            try {
                return zc1Var.getEditText().getSelectionEnd() - zc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                tg4.g(e, true);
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
        zc1 zc1Var = this.f;
        zc1Var.getEditText().invalidate();
        zc1Var.getEmojiButton().invalidate();
        ad1 ad1Var = this.Q;
        if (ad1Var != null) {
            ad1Var.invalidate();
        }
        if (zc1Var.getEmojiView() != null && g()) {
            zc1Var.getEmojiView().invalidate();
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
            String M0 = ki6.M0(2131754447, null);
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
        zc1 zc1Var = this.f;
        boolean z = zc1Var.y;
        n46 n46Var = this.P;
        if (z && zc1Var.getEmojiView() != null) {
            if (n46Var.c()) {
                zc1Var.getEmojiView().y();
                return true;
            }
            ux3 ux3Var = zc1Var.d;
            if (ux3Var != null) {
                ux3Var.y();
                zc1Var.d.r(false);
            }
            return true;
        } else if (zc1Var.e) {
            zc1Var.m(true);
            return true;
        } else if ((!zc1Var.w && !n46Var.c()) || n46Var.d) {
            return false;
        } else {
            zc1Var.l();
            zc1Var.m(true);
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
        ad1 ad1Var = this.Q;
        if (ad1Var != null) {
            ad1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(d8f d8fVar) {
        this.m0 = d8fVar;
    }

    public void setOnKeyboardOpen(d8f d8fVar) {
        this.n0 = d8fVar;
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
        this.G0 = new qfe(spannableStringBuilder, 14.0f, nm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new qfe(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof od1;
    }

    public void x(int i) {
        int bottomPadding;
        zua zuaVar = this.O;
        if (zuaVar != null) {
            zuaVar.K();
        }
        zc1 zc1Var = this.f;
        boolean z = false;
        if (zc1Var.e) {
            i = Math.max(0, zc1Var.getEmojiPadding() + a());
        } else if (zc1Var.Q) {
            i = Math.max(0, zc1Var.getKeyboardHeight() + a());
        }
        if (zuaVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = zuaVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof zj8)) {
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
                objectAnimator2.setInterpolator(h63.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        if (max > nm.M(20.0f)) {
            z = true;
        }
        this.p0 = z;
        xc1 xc1Var = this.q0;
        nm.r(xc1Var);
        nm.h3(xc1Var);
        if (max < nm.M(20.0f)) {
            zc1Var.getEditText().clearFocus();
            zc1Var.m(true);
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

    public void setUiBlurBitmap(f8f f8fVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
