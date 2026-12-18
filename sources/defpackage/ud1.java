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
public abstract class ud1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public y2c G0;
    public final Paint H;
    public y2c H0;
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
    public final l4b O;
    public int O0;
    public final k96 P;
    public final hn P0;
    public qd1 Q;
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
    public f6c a;
    public xn0 a0;
    public final FrameLayout b;
    public int b0;
    public final rvb c;
    public boolean c0;
    public final rvb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final od1 f;
    public int f0;
    public final md1 g0;
    public final Drawable h;
    public boolean h0;
    public final v61 i0;
    public ObjectAnimator j0;
    public jn0 k0;
    public hn0 l0;
    public yvc m0;
    public final pq2 n;
    public yvc n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final md1 q0;
    public final rd1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final ko w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final hn y0;
    public int z0;

    public ud1(Context context, FrameLayout frameLayout, l4b l4bVar, FrameLayout frameLayout2, f6c f6cVar, tn0 tn0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        rvb rvbVar = new rvb();
        this.c = rvbVar;
        rvb rvbVar2 = new rvb();
        this.d = rvbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = ztc.w0;
        this.g0 = new md1(this, (byte) 0);
        this.i0 = new v61(this, 1.0f, 3.0f);
        this.q0 = new md1(this, (byte) 1);
        i83 i83Var = i83.h;
        this.y0 = new hn(this, 0L, 300L, i83Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new hn(500L, this, i83Var);
        this.a = f6cVar;
        this.N = frameLayout;
        this.O = l4bVar;
        this.b = frameLayout2;
        this.S = tn0Var;
        this.V = new xn0(tn0Var, this, 0, !g());
        this.W = new xn0(tn0Var, this, 8, false);
        this.U = new xn0(tn0Var, this, 9, false);
        rvbVar.l = true;
        int i8 = j6c.X5;
        rvbVar.a = new nd1(f6cVar, i8, 0.0f, (byte) 0);
        rvbVar.a();
        rvbVar.g.setColor(0);
        rvbVar.invalidateSelf();
        rvbVar2.l = true;
        rvbVar2.a = new nd1(f6cVar, i8, 0.0f, (byte) 1);
        rvbVar2.a();
        rvbVar2.g.setColor(0);
        rvbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.P = new k96(frameLayout, false, new di2(this, (byte) 10));
        od1 od1Var = new od1(this, context, l4bVar, getEditTextStyle(), new y93(), f6cVar, tn0Var);
        this.f = od1Var;
        od1Var.d0 = true;
        od1Var.getEditText().addTextChangedListener(new bj());
        od1Var.setFocusable(true);
        od1Var.setFocusableInTouchMode(true);
        od1Var.getEditText().u0 = true;
        od1Var.getEditText().w0 = new c(this, (byte) 22);
        od1Var.getEditText().setSupportRtlHint(true);
        lz3 editText = od1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.T = new xn0(tn0Var, editText, i, false);
        od1Var.getEditText().setHintColor(-1);
        od1Var.getEditText().s(on6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        od1Var.getEditText().setTranslationX(cm.M(-26.0f));
        boolean z = this instanceof zq8;
        if (z) {
            od1Var.getEditText().setGravity(48);
        }
        od1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = od1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(cm.M(f));
        od1Var.setTranslationY(cm.M(z ? 1.0f : -1.0f));
        od1Var.getEditText().addTextChangedListener(new pd1(this));
        od1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(od1Var, zdf.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        rd1 rd1Var = new rd1(context);
        this.r = rd1Var;
        nkf.b(rd1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231510).mutate();
        this.h = mutate;
        m7c.x(this, mutate, j6c.O5, null, PorterDuff.Mode.SRC_IN);
        pq2 pq2Var = new pq2(j6c.H(cm.M(18.0f), j6c.u0(j6c.ig, f6cVar)), mutate, 0, cm.M(1.0f));
        this.n = pq2Var;
        int M = cm.M(36.0f);
        int M2 = cm.M(36.0f);
        pq2Var.h = M;
        pq2Var.n = M2;
        rd1Var.setImageDrawable(pq2Var);
        rd1Var.setScaleType(ImageView.ScaleType.CENTER);
        rd1Var.setContentDescription(on6.M0(2131751313, null));
        rd1Var.setAlpha(0.0f);
        rd1Var.setVisibility(8);
        rd1Var.setOnClickListener(new o91(this, (byte) 4));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(rd1Var, zdf.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        ko koVar = new ko(context, false, true, true);
        this.w = koVar;
        koVar.setGravity(17);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setTextColor(-1);
        koVar.b(0.4f, 320L, i83Var);
        koVar.setTypeface(cm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(cm.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(koVar, zdf.e(52, 16, i4 | 5));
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
        addView(frameLayout3, zdf.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return cm.n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                v61 v61Var = this.i0;
                if (action == 0 && !this.s0) {
                    if ((this instanceof de1) && ((de1) this).R1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        od1 od1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && od1Var != childAt) {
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
                            od1Var.getEditText().setForceCursorEnd(true);
                            od1Var.getEditText().requestFocus();
                            sz3 sz3Var = od1Var.a;
                            sz3Var.requestFocus();
                            xz3 xz3Var = od1Var.T;
                            if (xz3Var != null) {
                                ((d42) ((sud) xz3Var).b).v(sz3Var);
                            } else {
                                cm.H3(sz3Var);
                            }
                            od1Var.getEditText().setScrollY(0);
                            v61Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        v61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        od1 od1Var;
        float max;
        RectF rectF = this.D0;
        if (view == this.f) {
            if (this instanceof zq8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.r0) * Math.max(0, (od1Var.getHeight() - cm.M(82.0f)) - od1Var.getScrollY());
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
            canvas.drawRect(f, f2, rectF.right, cm.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - cm.M(10.0f), rectF.right, rectF.bottom, paint);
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
        if (ztc.h(this.b0).p()) {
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
        return Math.min(cm.M(82.0f), this.f.getHeight());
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
        od1 od1Var = this.f;
        if (od1Var != null && od1Var.getEditText() != null) {
            try {
                return od1Var.getEditText().getSelectionEnd() - od1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                pj4.g(e, true);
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
        od1 od1Var = this.f;
        od1Var.getEditText().invalidate();
        od1Var.getEmojiButton().invalidate();
        qd1 qd1Var = this.Q;
        if (qd1Var != null) {
            qd1Var.invalidate();
        }
        if (od1Var.getEmojiView() != null && g()) {
            od1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(cm.M(16.0f));
            String M0 = on6.M0(2131754447, null);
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
        od1 od1Var = this.f;
        boolean z = od1Var.y;
        k96 k96Var = this.P;
        if (z && od1Var.getEmojiView() != null) {
            if (k96Var.c()) {
                od1Var.getEmojiView().y();
                return true;
            }
            tz3 tz3Var = od1Var.d;
            if (tz3Var != null) {
                tz3Var.y();
                od1Var.d.r(false);
            }
            return true;
        } else if (od1Var.e) {
            od1Var.m(true);
            return true;
        } else if ((!od1Var.w && !k96Var.c()) || k96Var.d) {
            return false;
        } else {
            od1Var.l();
            od1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(jn0 jn0Var) {
        this.k0 = jn0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        qd1 qd1Var = this.Q;
        if (qd1Var != null) {
            qd1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(yvc yvcVar) {
        this.m0 = yvcVar;
    }

    public void setOnKeyboardOpen(yvc yvcVar) {
        this.n0 = yvcVar;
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
        this.G0 = new y2c(spannableStringBuilder, 14.0f, cm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new y2c(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof de1;
    }

    public void x(int i) {
        int bottomPadding;
        l4b l4bVar = this.O;
        if (l4bVar != null) {
            l4bVar.K();
        }
        od1 od1Var = this.f;
        boolean z = false;
        if (od1Var.e) {
            i = Math.max(0, od1Var.getEmojiPadding() + a());
        } else if (od1Var.Q) {
            i = Math.max(0, od1Var.getKeyboardHeight() + a());
        }
        if (l4bVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = l4bVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof zq8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = cm.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(i83.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        if (max > cm.M(20.0f)) {
            z = true;
        }
        this.p0 = z;
        md1 md1Var = this.q0;
        cm.r(md1Var);
        cm.f3(md1Var);
        if (max < cm.M(20.0f)) {
            od1Var.getEditText().clearFocus();
            od1Var.m(true);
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

    public void setUiBlurBitmap(awc awcVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
