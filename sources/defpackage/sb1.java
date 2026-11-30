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
public abstract class sb1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public enb D0;
    public final Paint E;
    public enb E0;
    public final LinearGradient F;
    private Path F0;
    public final Matrix G;
    public Paint G0;
    public Bitmap H;
    private Path H0;
    public final TextPaint I;
    public float[] I0;
    public final Paint J;
    private final Path J0;
    public final FrameLayout K;
    public boolean K0;
    public final jpa L;
    public int L0;
    public final sy5 M;
    public final lm M0;
    public ob1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final tl0 P;
    public Paint P0;
    public final xl0 Q;
    public RadialGradient Q0;
    public final xl0 R;
    public Matrix R0;
    public final xl0 S;
    public final xl0 T;
    public xl0 U;
    public int V;
    public boolean W;
    public kqb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final jgb c;
    public int c0;
    public final jgb d;
    public final jb1 d0;
    public final Paint e;
    public boolean e0;
    public final mb1 f;
    public final w41 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public ll0 h0;
    public jl0 i0;
    public gfc j0;
    public gfc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final in2 n;
    public final jb1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final pb1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final lm v0;
    public final hn w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public sb1(Context context, FrameLayout frameLayout, jpa jpaVar, FrameLayout frameLayout2, kqb kqbVar, tl0 tl0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        jgb jgbVar = new jgb();
        this.c = jgbVar;
        jgb jgbVar2 = new jgb();
        this.d = jgbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = pdc.t0;
        this.d0 = new jb1(this, (byte) 0);
        this.f0 = new w41(this, 1.0f, 3.0f);
        this.n0 = new jb1(this, (byte) 1);
        t43 t43Var = t43.h;
        this.v0 = new lm(this, 0L, 300L, t43Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new lm(500L, this, t43Var);
        this.a = kqbVar;
        this.K = frameLayout;
        this.L = jpaVar;
        this.b = frameLayout2;
        this.P = tl0Var;
        this.S = new xl0(tl0Var, this, 0, !g());
        this.T = new xl0(tl0Var, this, 8, false);
        this.R = new xl0(tl0Var, this, 9, false);
        jgbVar.l = true;
        int i8 = pqb.d6;
        jgbVar.a = new kb1(kqbVar, i8, 0.0f, (byte) 0);
        jgbVar.a();
        jgbVar.g.setColor(0);
        jgbVar.invalidateSelf();
        jgbVar2.l = true;
        jgbVar2.a = new kb1(kqbVar, i8, 0.0f, (byte) 1);
        jgbVar2.a();
        jgbVar2.g.setColor(0);
        jgbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.M = new sy5(frameLayout, false, new cf2(this, (byte) 11));
        mb1 mb1Var = new mb1(this, context, jpaVar, getEditTextStyle(), new g63(), kqbVar, tl0Var);
        this.f = mb1Var;
        mb1Var.T = true;
        mb1Var.getEditText().addTextChangedListener(new fi());
        mb1Var.setFocusable(true);
        mb1Var.setFocusableInTouchMode(true);
        mb1Var.getEditText().r0 = true;
        mb1Var.getEditText().t0 = new c(this, (byte) 22);
        mb1Var.getEditText().setSupportRtlHint(true);
        hu3 editText = mb1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.Q = new xl0(tl0Var, editText, i, false);
        mb1Var.getEditText().setHintColor(-1);
        mb1Var.getEditText().r(sc6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        mb1Var.getEditText().setTranslationX(gl.M(-26.0f));
        boolean z = this instanceof pd8;
        if (z) {
            mb1Var.getEditText().setGravity(48);
        }
        mb1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = mb1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(gl.M(f));
        mb1Var.setTranslationY(gl.M(z ? 1.0f : -1.0f));
        mb1Var.getEditText().addTextChangedListener(new nb1(this));
        mb1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(mb1Var, que.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        pb1 pb1Var = new pb1(context);
        this.r = pb1Var;
        g1f.b(pb1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231508).mutate();
        this.h = mutate;
        nrb.x(this, mutate, pqb.U5, null, PorterDuff.Mode.SRC_IN);
        in2 in2Var = new in2(pqb.K(gl.M(18.0f), pqb.v0(pqb.qg, kqbVar)), mutate, 0, gl.M(1.0f));
        this.n = in2Var;
        int M = gl.M(36.0f);
        int M2 = gl.M(36.0f);
        in2Var.h = M;
        in2Var.n = M2;
        pb1Var.setImageDrawable(in2Var);
        pb1Var.setScaleType(ImageView.ScaleType.CENTER);
        pb1Var.setContentDescription(sc6.M0(2131751311, null));
        pb1Var.setAlpha(0.0f);
        pb1Var.setVisibility(8);
        pb1Var.setOnClickListener(new t81(this, (byte) 3));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(pb1Var, que.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        hn hnVar = new hn(context, false, true, true);
        this.w = hnVar;
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTextColor(-1);
        hnVar.b(0.4f, 320L, t43Var);
        hnVar.setTypeface(gl.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(gl.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(hnVar, que.e(52, 16, i4 | 5));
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
        addView(frameLayout3, que.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return gl.n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                w41 w41Var = this.f0;
                if (action == 0 && !this.p0) {
                    if ((this instanceof bc1) && ((bc1) this).O1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        mb1 mb1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && mb1Var != childAt) {
                                float x = childAt.getX();
                                float y = childAt.getY();
                                float x2 = childAt.getX() + childAt.getWidth();
                                float y2 = childAt.getY() + childAt.getHeight();
                                RectF rectF = this.z0;
                                rectF.set(x, y, x2, y2);
                                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                                    return super.dispatchTouchEvent(motionEvent);
                                }
                            }
                            i++;
                        } else {
                            this.M.b(false);
                            mb1Var.getEditText().setForceCursorEnd(true);
                            mb1Var.getEditText().requestFocus();
                            mu3 mu3Var = mb1Var.a;
                            mu3Var.requestFocus();
                            gl.F3(mu3Var);
                            mb1Var.getEditText().setScrollY(0);
                            w41Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        w41Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mb1 mb1Var;
        float max;
        RectF rectF = this.A0;
        if (view == this.f) {
            if (this instanceof pd8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.o0) * Math.max(0, (mb1Var.getHeight() - gl.M(82.0f)) - mb1Var.getScrollY());
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(0.0f, max);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            canvas.save();
            Matrix matrix = this.G;
            matrix.reset();
            matrix.postTranslate(0.0f, rectF.top - 1.0f);
            LinearGradient linearGradient = this.F;
            linearGradient.setLocalMatrix(matrix);
            float f = rectF.left;
            float f2 = rectF.top;
            Paint paint = this.E;
            canvas.drawRect(f, f2, rectF.right, gl.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - gl.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return this.A0;
    }

    public int getCaptionDefaultLimit() {
        return 0;
    }

    public int getCaptionLimit() {
        if (pdc.h(this.V).p()) {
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
        return (int) this.v0.c;
    }

    public int getEditTextHeightClosedKeyboard() {
        return Math.min(gl.M(82.0f), this.f.getHeight());
    }

    public int getEditTextLeft() {
        return 0;
    }

    public int getEditTextStyle() {
        return 2;
    }

    public float getOver2Alpha() {
        return this.M0.c;
    }

    public int getSelectionLength() {
        mb1 mb1Var = this.f;
        if (mb1Var != null && mb1Var.getEditText() != null) {
            try {
                return mb1Var.getEditText().getSelectionEnd() - mb1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(xl0 xl0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        mb1 mb1Var = this.f;
        mb1Var.getEditText().invalidate();
        mb1Var.getEmojiButton().invalidate();
        ob1 ob1Var = this.N;
        if (ob1Var != null) {
            ob1Var.invalidate();
        }
        if (mb1Var.getEmojiView() != null && g()) {
            mb1Var.getEmojiView().invalidate();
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
            Bitmap bitmap = this.H;
            if (bitmap != null) {
                bitmap.recycle();
                this.H = null;
            }
            TextPaint textPaint = this.I;
            textPaint.setColor(-16777216);
            textPaint.setTextSize(gl.M(16.0f));
            String M0 = sc6.M0(2131754447, null);
            this.H = Bitmap.createBitmap((int) Math.ceil(textPaint.measureText(M0)), (int) Math.ceil(textPaint.getFontMetrics().descent - textPaint.getFontMetrics().ascent), Bitmap.Config.ARGB_8888);
            new Canvas(this.H).drawText(M0, 0.0f, -((int) textPaint.getFontMetrics().ascent), textPaint);
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.r0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.s0 = null;
        this.u0 = null;
        Bitmap bitmap2 = this.H;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.H = null;
        }
    }

    public final boolean p() {
        mb1 mb1Var = this.f;
        boolean z = mb1Var.y;
        sy5 sy5Var = this.M;
        if (z && mb1Var.getEmojiView() != null) {
            if (sy5Var.c()) {
                mb1Var.getEmojiView().z();
                return true;
            }
            nu3 nu3Var = mb1Var.d;
            if (nu3Var != null) {
                nu3Var.z();
                mb1Var.d.r(false);
            }
            return true;
        } else if (mb1Var.e) {
            mb1Var.k(true);
            return true;
        } else if ((!mb1Var.w && !sy5Var.c()) || sy5Var.d) {
            return false;
        } else {
            mb1Var.d();
            mb1Var.k(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(ll0 ll0Var) {
        this.h0 = ll0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        ob1 ob1Var = this.N;
        if (ob1Var != null) {
            ob1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(gfc gfcVar) {
        this.j0 = gfcVar;
    }

    public void setOnKeyboardOpen(gfc gfcVar) {
        this.k0 = gfcVar;
    }

    @Override
    public void setPressed(boolean z) {
        boolean z2;
        super.setPressed(z);
        if (z && !this.p0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f0.c(z2);
    }

    public void setText(CharSequence charSequence) {
        this.W = true;
        this.f.setText(charSequence);
    }

    public abstract void u(float f);

    public final void v(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        if (spannableStringBuilder == null && charSequence == null) {
            this.C0 = false;
            invalidate();
            return;
        }
        this.C0 = true;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = "";
        }
        this.D0 = new enb(spannableStringBuilder, 14.0f, gl.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new enb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof bc1;
    }

    public void x(int i) {
        int bottomPadding;
        jpa jpaVar = this.L;
        if (jpaVar != null) {
            jpaVar.R();
        }
        mb1 mb1Var = this.f;
        boolean z = false;
        if (mb1Var.e) {
            i = Math.max(0, mb1Var.getEmojiPadding() + a());
        } else if (mb1Var.O) {
            i = Math.max(0, mb1Var.getKeyboardHeight() + a());
        }
        if (jpaVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = jpaVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof pd8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = gl.M(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > M) {
                objectAnimator2.setInterpolator(gb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(t43.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        if (max > gl.M(20.0f)) {
            z = true;
        }
        this.m0 = z;
        jb1 jb1Var = this.n0;
        gl.r(jb1Var);
        gl.d3(jb1Var);
        if (max < gl.M(20.0f)) {
            mb1Var.getEditText().clearFocus();
            mb1Var.k(true);
        }
    }

    public void y() {
        if (this.N != null) {
            float translationY = ((View) getParent()).getTranslationY() - this.v0.c;
            if (this.N.getY() != translationY) {
                this.N.setTranslationY(translationY);
                this.N.invalidate();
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

    public void setUiBlurBitmap(ifc ifcVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
