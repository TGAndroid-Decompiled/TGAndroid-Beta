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
public abstract class qc1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public ore G0;
    public final Paint H;
    public ore H0;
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
    public final cqa O;
    public int O0;
    public final d16 P;
    public final un P0;
    public mc1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final nn0 S;
    public Paint S0;
    public final rn0 T;
    public RadialGradient T0;
    public final rn0 U;
    public Matrix U0;
    public final rn0 V;
    public final rn0 W;
    public wue a;
    public rn0 a0;
    public final FrameLayout b;
    public int b0;
    public final ogb c;
    public boolean c0;
    public final ogb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final lc1 f;
    public int f0;
    public final jc1 g0;
    public final Drawable h;
    public boolean h0;
    public final a61 i0;
    public ObjectAnimator j0;
    public en0 k0;
    public cn0 l0;
    public yjf m0;
    public final in2 n;
    public yjf n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final jc1 q0;
    public final nc1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final xo w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final un y0;
    public int z0;

    public qc1(Context context, FrameLayout frameLayout, cqa cqaVar, FrameLayout frameLayout2, wue wueVar, nn0 nn0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ogb ogbVar = new ogb();
        this.c = ogbVar;
        ogb ogbVar2 = new ogb();
        this.d = ogbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = zhf.w0;
        this.g0 = new jc1(this, (byte) 0);
        this.i0 = new a61(this, 1.0f, 3.0f);
        this.q0 = new jc1(this, (byte) 1);
        t43 t43Var = t43.h;
        this.y0 = new un(this, 0L, 300L, t43Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new un(500L, this, t43Var);
        this.a = wueVar;
        this.N = frameLayout;
        this.O = cqaVar;
        this.b = frameLayout2;
        this.S = nn0Var;
        this.V = new rn0(nn0Var, this, 0, !g());
        this.W = new rn0(nn0Var, this, 8, false);
        this.U = new rn0(nn0Var, this, 9, false);
        ogbVar.l = true;
        int i8 = ave.X5;
        ogbVar.a = new kc1(wueVar, i8, 0.0f, (byte) 0);
        ogbVar.a();
        ogbVar.g.setColor(0);
        ogbVar.invalidateSelf();
        ogbVar2.l = true;
        ogbVar2.a = new kc1(wueVar, i8, 0.0f, (byte) 1);
        ogbVar2.a();
        ogbVar2.g.setColor(0);
        ogbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.P = new d16(frameLayout, false, new af2(this, (byte) 10));
        lc1 lc1Var = new lc1(this, context, cqaVar, getEditTextStyle(), new j63(), wueVar, nn0Var);
        this.f = lc1Var;
        lc1Var.d0 = true;
        lc1Var.getEditText().addTextChangedListener(new tj());
        lc1Var.setFocusable(true);
        lc1Var.setFocusableInTouchMode(true);
        lc1Var.getEditText().u0 = true;
        lc1Var.getEditText().w0 = new d(this, (byte) 22);
        lc1Var.getEditText().setSupportRtlHint(true);
        xv3 editText = lc1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.T = new rn0(nn0Var, editText, i, false);
        lc1Var.getEditText().setHintColor(-1);
        lc1Var.getEditText().s(rf6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        lc1Var.getEditText().setTranslationX(pm.M(-26.0f));
        boolean z = this instanceof wg8;
        if (z) {
            lc1Var.getEditText().setGravity(48);
        }
        lc1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = lc1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(pm.M(f));
        lc1Var.setTranslationY(pm.M(z ? 1.0f : -1.0f));
        lc1Var.getEditText().addTextChangedListener(new tj(this, (byte) 1));
        lc1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(lc1Var, g2i.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        nc1 nc1Var = new nc1(context);
        this.r = nc1Var;
        u8i.b(nc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231511).mutate();
        this.h = mutate;
        bwe.x(this, mutate, ave.O5, null, PorterDuff.Mode.SRC_IN);
        in2 in2Var = new in2(ave.I(pm.M(18.0f), ave.u0(ave.ig, wueVar)), mutate, 0, pm.M(1.0f));
        this.n = in2Var;
        int M = pm.M(36.0f);
        int M2 = pm.M(36.0f);
        in2Var.h = M;
        in2Var.n = M2;
        nc1Var.setImageDrawable(in2Var);
        nc1Var.setScaleType(ImageView.ScaleType.CENTER);
        nc1Var.setContentDescription(rf6.M0(2131751277, null));
        nc1Var.setAlpha(0.0f);
        nc1Var.setVisibility(8);
        nc1Var.setOnClickListener(new d81(this, (byte) 5));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(nc1Var, g2i.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        xo xoVar = new xo(context, false, true, true);
        this.w = xoVar;
        xoVar.setGravity(17);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTextColor(-1);
        xoVar.b(0.4f, 320L, t43Var);
        xoVar.setTypeface(pm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(pm.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(xoVar, g2i.e(52, 16, i4 | 5));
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
        addView(frameLayout3, g2i.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return pm.n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                a61 a61Var = this.i0;
                if (action == 0 && !this.s0) {
                    if ((this instanceof ad1) && ((ad1) this).R1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        lc1 lc1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && lc1Var != childAt) {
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
                            lc1Var.getEditText().setForceCursorEnd(true);
                            lc1Var.getEditText().requestFocus();
                            dw3 dw3Var = lc1Var.a;
                            dw3Var.requestFocus();
                            iw3 iw3Var = lc1Var.T;
                            if (iw3Var != null) {
                                ((s12) ((jt2) iw3Var).b).v(dw3Var);
                            } else {
                                pm.J3(dw3Var);
                            }
                            lc1Var.getEditText().setScrollY(0);
                            a61Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        a61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lc1 lc1Var;
        float max;
        RectF rectF = this.D0;
        if (view == this.f) {
            if (this instanceof wg8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.r0) * Math.max(0, (lc1Var.getHeight() - pm.M(82.0f)) - lc1Var.getScrollY());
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
            canvas.drawRect(f, f2, rectF.right, pm.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - pm.M(10.0f), rectF.right, rectF.bottom, paint);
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
        if (zhf.h(this.b0).p()) {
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
        return Math.min(pm.M(82.0f), this.f.getHeight());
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
        lc1 lc1Var = this.f;
        if (lc1Var != null && lc1Var.getEditText() != null) {
            try {
                return lc1Var.getEditText().getSelectionEnd() - lc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(rn0 rn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        lc1 lc1Var = this.f;
        lc1Var.getEditText().invalidate();
        lc1Var.getEmojiButton().invalidate();
        mc1 mc1Var = this.Q;
        if (mc1Var != null) {
            mc1Var.invalidate();
        }
        if (lc1Var.getEmojiView() != null && g()) {
            lc1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(pm.M(16.0f));
            String M0 = rf6.M0(2131754447, null);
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
        lc1 lc1Var = this.f;
        boolean z = lc1Var.y;
        d16 d16Var = this.P;
        if (z && lc1Var.getEmojiView() != null) {
            if (d16Var.c()) {
                lc1Var.getEmojiView().y();
                return true;
            }
            ew3 ew3Var = lc1Var.d;
            if (ew3Var != null) {
                ew3Var.y();
                lc1Var.d.r(false);
            }
            return true;
        } else if (lc1Var.e) {
            lc1Var.m(true);
            return true;
        } else if ((!lc1Var.w && !d16Var.c()) || d16Var.d) {
            return false;
        } else {
            lc1Var.l();
            lc1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(en0 en0Var) {
        this.k0 = en0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        mc1 mc1Var = this.Q;
        if (mc1Var != null) {
            mc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(yjf yjfVar) {
        this.m0 = yjfVar;
    }

    public void setOnKeyboardOpen(yjf yjfVar) {
        this.n0 = yjfVar;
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
        this.G0 = new ore(spannableStringBuilder, 14.0f, pm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new ore(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof ad1;
    }

    public void x(int i) {
        int bottomPadding;
        cqa cqaVar = this.O;
        if (cqaVar != null) {
            cqaVar.K();
        }
        lc1 lc1Var = this.f;
        boolean z = false;
        if (lc1Var.e) {
            i = Math.max(0, lc1Var.getEmojiPadding() + a());
        } else if (lc1Var.Q) {
            i = Math.max(0, lc1Var.getKeyboardHeight() + a());
        }
        if (cqaVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = cqaVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof wg8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = pm.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(t43.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        if (max > pm.M(20.0f)) {
            z = true;
        }
        this.p0 = z;
        jc1 jc1Var = this.q0;
        pm.r(jc1Var);
        pm.h3(jc1Var);
        if (max < pm.M(20.0f)) {
            lc1Var.getEditText().clearFocus();
            lc1Var.m(true);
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

    public void setUiBlurBitmap(akf akfVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
