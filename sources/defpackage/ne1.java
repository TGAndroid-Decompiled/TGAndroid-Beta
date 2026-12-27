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
public abstract class ne1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public eod G0;
    public final Paint H;
    public eod H0;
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
    public final b6b O;
    public int O0;
    public final ka6 P;
    public final go P0;
    public je1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final po0 S;
    public Paint S0;
    public final to0 T;
    public RadialGradient T0;
    public final to0 U;
    public Matrix U0;
    public final to0 V;
    public final to0 W;
    public krd a;
    public to0 a0;
    public final FrameLayout b;
    public int b0;
    public final lxb c;
    public boolean c0;
    public final lxb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final he1 f;
    public int f0;
    public final fe1 g0;
    public final Drawable h;
    public boolean h0;
    public final p71 i0;
    public ObjectAnimator j0;
    public go0 k0;
    public eo0 l0;
    public qhe m0;
    public final kr2 n;
    public qhe n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final fe1 q0;
    public final ke1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final ip w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final go y0;
    public int z0;

    public ne1(Context context, FrameLayout frameLayout, b6b b6bVar, FrameLayout frameLayout2, krd krdVar, po0 po0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        lxb lxbVar = new lxb();
        this.c = lxbVar;
        lxb lxbVar2 = new lxb();
        this.d = lxbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = mfe.w0;
        this.g0 = new fe1(this, (byte) 0);
        this.i0 = new p71(this, 1.0f, 3.0f);
        this.q0 = new fe1(this, (byte) 1);
        d93 d93Var = d93.h;
        this.y0 = new go(this, 0L, 300L, d93Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new go(500L, this, d93Var);
        this.a = krdVar;
        this.N = frameLayout;
        this.O = b6bVar;
        this.b = frameLayout2;
        this.S = po0Var;
        this.V = new to0(po0Var, this, 0, !g());
        this.W = new to0(po0Var, this, 8, false);
        this.U = new to0(po0Var, this, 9, false);
        lxbVar.l = true;
        int i8 = ord.X5;
        lxbVar.a = new ge1(krdVar, i8, 0.0f, (byte) 0);
        lxbVar.a();
        lxbVar.g.setColor(0);
        lxbVar.invalidateSelf();
        lxbVar2.l = true;
        lxbVar2.a = new ge1(krdVar, i8, 0.0f, (byte) 1);
        lxbVar2.a();
        lxbVar2.g.setColor(0);
        lxbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.P = new ka6(frameLayout, false, new yi2(this, (byte) 10));
        he1 he1Var = new he1(this, context, b6bVar, getEditTextStyle(), new ua3(), krdVar, po0Var);
        this.f = he1Var;
        he1Var.d0 = true;
        he1Var.getEditText().addTextChangedListener(new ak());
        he1Var.setFocusable(true);
        he1Var.setFocusableInTouchMode(true);
        he1Var.getEditText().u0 = true;
        he1Var.getEditText().w0 = new d(this, (byte) 22);
        he1Var.getEditText().setSupportRtlHint(true);
        o04 editText = he1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.T = new to0(po0Var, editText, i, false);
        he1Var.getEditText().setHintColor(-1);
        he1Var.getEditText().s(qo6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        he1Var.getEditText().setTranslationX(an.M(-26.0f));
        boolean z = this instanceof is8;
        if (z) {
            he1Var.getEditText().setGravity(48);
        }
        he1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = he1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(an.M(f));
        he1Var.setTranslationY(an.M(z ? 1.0f : -1.0f));
        he1Var.getEditText().addTextChangedListener(new ie1(this));
        he1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(he1Var, tzg.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        ke1 ke1Var = new ke1(context);
        this.r = ke1Var;
        m6h.b(ke1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231511).mutate();
        this.h = mutate;
        qsd.x(this, mutate, ord.O5, null, PorterDuff.Mode.SRC_IN);
        kr2 kr2Var = new kr2(ord.I(an.M(18.0f), ord.u0(ord.ig, krdVar)), mutate, 0, an.M(1.0f));
        this.n = kr2Var;
        int M = an.M(36.0f);
        int M2 = an.M(36.0f);
        kr2Var.h = M;
        kr2Var.n = M2;
        ke1Var.setImageDrawable(kr2Var);
        ke1Var.setScaleType(ImageView.ScaleType.CENTER);
        ke1Var.setContentDescription(qo6.M0(2131751277, null));
        ke1Var.setAlpha(0.0f);
        ke1Var.setVisibility(8);
        ke1Var.setOnClickListener(new t91(this, (byte) 5));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(ke1Var, tzg.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        ip ipVar = new ip(context, false, true, true);
        this.w = ipVar;
        ipVar.setGravity(17);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTextColor(-1);
        ipVar.b(0.4f, 320L, d93Var);
        ipVar.setTypeface(an.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(an.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(ipVar, tzg.e(52, 16, i4 | 5));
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
        addView(frameLayout3, tzg.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return an.n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                p71 p71Var = this.i0;
                if (action == 0 && !this.s0) {
                    if ((this instanceof xe1) && ((xe1) this).R1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        he1 he1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && he1Var != childAt) {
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
                            he1Var.getEditText().setForceCursorEnd(true);
                            he1Var.getEditText().requestFocus();
                            v04 v04Var = he1Var.a;
                            v04Var.requestFocus();
                            a14 a14Var = he1Var.T;
                            if (a14Var != null) {
                                ((t42) ((mgf) a14Var).b).v(v04Var);
                            } else {
                                an.J3(v04Var);
                            }
                            he1Var.getEditText().setScrollY(0);
                            p71Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        p71Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        he1 he1Var;
        float max;
        RectF rectF = this.D0;
        if (view == this.f) {
            if (this instanceof is8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.r0) * Math.max(0, (he1Var.getHeight() - an.M(82.0f)) - he1Var.getScrollY());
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
            canvas.drawRect(f, f2, rectF.right, an.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - an.M(10.0f), rectF.right, rectF.bottom, paint);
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
        if (mfe.h(this.b0).p()) {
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
        return Math.min(an.M(82.0f), this.f.getHeight());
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
        he1 he1Var = this.f;
        if (he1Var != null && he1Var.getEditText() != null) {
            try {
                return he1Var.getEditText().getSelectionEnd() - he1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(to0 to0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        he1 he1Var = this.f;
        he1Var.getEditText().invalidate();
        he1Var.getEmojiButton().invalidate();
        je1 je1Var = this.Q;
        if (je1Var != null) {
            je1Var.invalidate();
        }
        if (he1Var.getEmojiView() != null && g()) {
            he1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(an.M(16.0f));
            String M0 = qo6.M0(2131754447, null);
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
        he1 he1Var = this.f;
        boolean z = he1Var.y;
        ka6 ka6Var = this.P;
        if (z && he1Var.getEmojiView() != null) {
            if (ka6Var.c()) {
                he1Var.getEmojiView().y();
                return true;
            }
            w04 w04Var = he1Var.d;
            if (w04Var != null) {
                w04Var.y();
                he1Var.d.r(false);
            }
            return true;
        } else if (he1Var.e) {
            he1Var.m(true);
            return true;
        } else if ((!he1Var.w && !ka6Var.c()) || ka6Var.d) {
            return false;
        } else {
            he1Var.l();
            he1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(go0 go0Var) {
        this.k0 = go0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        je1 je1Var = this.Q;
        if (je1Var != null) {
            je1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(qhe qheVar) {
        this.m0 = qheVar;
    }

    public void setOnKeyboardOpen(qhe qheVar) {
        this.n0 = qheVar;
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
        this.G0 = new eod(spannableStringBuilder, 14.0f, an.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new eod(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof xe1;
    }

    public void x(int i) {
        int bottomPadding;
        b6b b6bVar = this.O;
        if (b6bVar != null) {
            b6bVar.K();
        }
        he1 he1Var = this.f;
        boolean z = false;
        if (he1Var.e) {
            i = Math.max(0, he1Var.getEmojiPadding() + a());
        } else if (he1Var.Q) {
            i = Math.max(0, he1Var.getKeyboardHeight() + a());
        }
        if (b6bVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = b6bVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof is8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = an.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(d93.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        if (max > an.M(20.0f)) {
            z = true;
        }
        this.p0 = z;
        fe1 fe1Var = this.q0;
        an.r(fe1Var);
        an.h3(fe1Var);
        if (max < an.M(20.0f)) {
            he1Var.getEditText().clearFocus();
            he1Var.m(true);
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

    public void setUiBlurBitmap(she sheVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
