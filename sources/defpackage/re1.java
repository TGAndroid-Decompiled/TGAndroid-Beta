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
public abstract class re1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public t3c G0;
    public final Paint H;
    public t3c H0;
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
    public final j5b O;
    public int O0;
    public final pa6 P;
    public final io P0;
    public ne1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final so0 S;
    public Paint S0;
    public final wo0 T;
    public RadialGradient T0;
    public final wo0 U;
    public Matrix U0;
    public final wo0 V;
    public final wo0 W;
    public z6c a;
    public wo0 a0;
    public final FrameLayout b;
    public int b0;
    public final uwb c;
    public boolean c0;
    public final uwb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final le1 f;
    public int f0;
    public final je1 g0;
    public final Drawable h;
    public boolean h0;
    public final t71 i0;
    public ObjectAnimator j0;
    public jo0 k0;
    public ho0 l0;
    public cxc m0;
    public final qr2 n;
    public cxc n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final je1 q0;
    public final oe1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final kp w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final io y0;
    public int z0;

    public re1(Context context, FrameLayout frameLayout, j5b j5bVar, FrameLayout frameLayout2, z6c z6cVar, so0 so0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        uwb uwbVar = new uwb();
        this.c = uwbVar;
        uwb uwbVar2 = new uwb();
        this.d = uwbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = yuc.w0;
        this.g0 = new je1(this, (byte) 0);
        this.i0 = new t71(this, 1.0f, 3.0f);
        this.q0 = new je1(this, (byte) 1);
        k93 k93Var = k93.h;
        this.y0 = new io(this, 0L, 300L, k93Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new io(500L, this, k93Var);
        this.a = z6cVar;
        this.N = frameLayout;
        this.O = j5bVar;
        this.b = frameLayout2;
        this.S = so0Var;
        this.V = new wo0(so0Var, this, 0, !g());
        this.W = new wo0(so0Var, this, 8, false);
        this.U = new wo0(so0Var, this, 9, false);
        uwbVar.l = true;
        int i8 = d7c.X5;
        uwbVar.a = new ke1(z6cVar, i8, 0.0f, (byte) 0);
        uwbVar.a();
        uwbVar.g.setColor(0);
        uwbVar.invalidateSelf();
        uwbVar2.l = true;
        uwbVar2.a = new ke1(z6cVar, i8, 0.0f, (byte) 1);
        uwbVar2.a();
        uwbVar2.g.setColor(0);
        uwbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.P = new pa6(frameLayout, false, new fj2(this, (byte) 10));
        le1 le1Var = new le1(this, context, j5bVar, getEditTextStyle(), new ab3(), z6cVar, so0Var);
        this.f = le1Var;
        le1Var.d0 = true;
        le1Var.getEditText().addTextChangedListener(new bk());
        le1Var.setFocusable(true);
        le1Var.setFocusableInTouchMode(true);
        le1Var.getEditText().u0 = true;
        le1Var.getEditText().w0 = new c(this, (byte) 22);
        le1Var.getEditText().setSupportRtlHint(true);
        r04 editText = le1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.T = new wo0(so0Var, editText, i, false);
        le1Var.getEditText().setHintColor(-1);
        le1Var.getEditText().s(uo6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        le1Var.getEditText().setTranslationX(cn.M(-26.0f));
        boolean z = this instanceof nr8;
        if (z) {
            le1Var.getEditText().setGravity(48);
        }
        le1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = le1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(cn.M(f));
        le1Var.setTranslationY(cn.M(z ? 1.0f : -1.0f));
        le1Var.getEditText().addTextChangedListener(new me1(this));
        le1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(le1Var, eff.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        oe1 oe1Var = new oe1(context);
        this.r = oe1Var;
        slf.b(oe1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231511).mutate();
        this.h = mutate;
        f8c.x(this, mutate, d7c.O5, null, PorterDuff.Mode.SRC_IN);
        qr2 qr2Var = new qr2(d7c.I(cn.M(18.0f), d7c.u0(d7c.ig, z6cVar)), mutate, 0, cn.M(1.0f));
        this.n = qr2Var;
        int M = cn.M(36.0f);
        int M2 = cn.M(36.0f);
        qr2Var.h = M;
        qr2Var.n = M2;
        oe1Var.setImageDrawable(qr2Var);
        oe1Var.setScaleType(ImageView.ScaleType.CENTER);
        oe1Var.setContentDescription(uo6.M0(2131751277, null));
        oe1Var.setAlpha(0.0f);
        oe1Var.setVisibility(8);
        oe1Var.setOnClickListener(new x91(this, (byte) 5));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(oe1Var, eff.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        kp kpVar = new kp(context, false, true, true);
        this.w = kpVar;
        kpVar.setGravity(17);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTextColor(-1);
        kpVar.b(0.4f, 320L, k93Var);
        kpVar.setTypeface(cn.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(cn.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(kpVar, eff.e(52, 16, i4 | 5));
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
        addView(frameLayout3, eff.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return cn.n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                t71 t71Var = this.i0;
                if (action == 0 && !this.s0) {
                    if ((this instanceof bf1) && ((bf1) this).R1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        le1 le1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && le1Var != childAt) {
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
                            le1Var.getEditText().setForceCursorEnd(true);
                            le1Var.getEditText().requestFocus();
                            y04 y04Var = le1Var.a;
                            y04Var.requestFocus();
                            d14 d14Var = le1Var.T;
                            if (d14Var != null) {
                                ((y42) ((wvd) d14Var).b).v(y04Var);
                            } else {
                                cn.I3(y04Var);
                            }
                            le1Var.getEditText().setScrollY(0);
                            t71Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        t71Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        le1 le1Var;
        float max;
        RectF rectF = this.D0;
        if (view == this.f) {
            if (this instanceof nr8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.r0) * Math.max(0, (le1Var.getHeight() - cn.M(82.0f)) - le1Var.getScrollY());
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
            canvas.drawRect(f, f2, rectF.right, cn.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - cn.M(10.0f), rectF.right, rectF.bottom, paint);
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
        if (yuc.h(this.b0).p()) {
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
        return Math.min(cn.M(82.0f), this.f.getHeight());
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
        le1 le1Var = this.f;
        if (le1Var != null && le1Var.getEditText() != null) {
            try {
                return le1Var.getEditText().getSelectionEnd() - le1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(wo0 wo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        le1 le1Var = this.f;
        le1Var.getEditText().invalidate();
        le1Var.getEmojiButton().invalidate();
        ne1 ne1Var = this.Q;
        if (ne1Var != null) {
            ne1Var.invalidate();
        }
        if (le1Var.getEmojiView() != null && g()) {
            le1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(cn.M(16.0f));
            String M0 = uo6.M0(2131754447, null);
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
        le1 le1Var = this.f;
        boolean z = le1Var.y;
        pa6 pa6Var = this.P;
        if (z && le1Var.getEmojiView() != null) {
            if (pa6Var.c()) {
                le1Var.getEmojiView().z();
                return true;
            }
            z04 z04Var = le1Var.d;
            if (z04Var != null) {
                z04Var.z();
                le1Var.d.r(false);
            }
            return true;
        } else if (le1Var.e) {
            le1Var.m(true);
            return true;
        } else if ((!le1Var.w && !pa6Var.c()) || pa6Var.d) {
            return false;
        } else {
            le1Var.l();
            le1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(jo0 jo0Var) {
        this.k0 = jo0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        ne1 ne1Var = this.Q;
        if (ne1Var != null) {
            ne1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(cxc cxcVar) {
        this.m0 = cxcVar;
    }

    public void setOnKeyboardOpen(cxc cxcVar) {
        this.n0 = cxcVar;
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
        this.G0 = new t3c(spannableStringBuilder, 14.0f, cn.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new t3c(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof bf1;
    }

    public void x(int i) {
        int bottomPadding;
        j5b j5bVar = this.O;
        if (j5bVar != null) {
            j5bVar.K();
        }
        le1 le1Var = this.f;
        boolean z = false;
        if (le1Var.e) {
            i = Math.max(0, le1Var.getEmojiPadding() + a());
        } else if (le1Var.Q) {
            i = Math.max(0, le1Var.getKeyboardHeight() + a());
        }
        if (j5bVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = j5bVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof nr8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = cn.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(k93.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        if (max > cn.M(20.0f)) {
            z = true;
        }
        this.p0 = z;
        je1 je1Var = this.q0;
        cn.r(je1Var);
        cn.g3(je1Var);
        if (max < cn.M(20.0f)) {
            le1Var.getEditText().clearFocus();
            le1Var.m(true);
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

    public void setUiBlurBitmap(exc excVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
