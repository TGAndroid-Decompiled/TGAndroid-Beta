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
public abstract class te1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public z4c G0;
    public final Paint H;
    public z4c H0;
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
    public final i6b O;
    public int O0;
    public final sa6 P;
    public final io P0;
    public pe1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final to0 S;
    public Paint S0;
    public final xo0 T;
    public RadialGradient T0;
    public final xo0 U;
    public Matrix U0;
    public final xo0 V;
    public final xo0 W;
    public h8c a;
    public xo0 a0;
    public final FrameLayout b;
    public int b0;
    public final sxb c;
    public boolean c0;
    public final sxb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final ne1 f;
    public int f0;
    public final le1 g0;
    public final Drawable h;
    public boolean h0;
    public final v71 i0;
    public ObjectAnimator j0;
    public ko0 k0;
    public io0 l0;
    public kyc m0;
    public final sr2 n;
    public kyc n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final le1 q0;
    public final qe1 r;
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

    public te1(Context context, FrameLayout frameLayout, i6b i6bVar, FrameLayout frameLayout2, h8c h8cVar, to0 to0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        sxb sxbVar = new sxb();
        this.c = sxbVar;
        sxb sxbVar2 = new sxb();
        this.d = sxbVar2;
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
        this.b0 = hwc.w0;
        this.g0 = new le1(this, (byte) 0);
        this.i0 = new v71(this, 1.0f, 3.0f);
        this.q0 = new le1(this, (byte) 1);
        m93 m93Var = m93.h;
        this.y0 = new io(this, 0L, 300L, m93Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new io(500L, this, m93Var);
        this.a = h8cVar;
        this.N = frameLayout;
        this.O = i6bVar;
        this.b = frameLayout2;
        this.S = to0Var;
        this.V = new xo0(to0Var, this, 0, !g());
        this.W = new xo0(to0Var, this, 8, false);
        this.U = new xo0(to0Var, this, 9, false);
        sxbVar.l = true;
        int i8 = l8c.X5;
        sxbVar.a = new me1(h8cVar, i8, 0.0f, (byte) 0);
        sxbVar.a();
        sxbVar.g.setColor(0);
        sxbVar.invalidateSelf();
        sxbVar2.l = true;
        sxbVar2.a = new me1(h8cVar, i8, 0.0f, (byte) 1);
        sxbVar2.a();
        sxbVar2.g.setColor(0);
        sxbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.P = new sa6(frameLayout, false, new hj2(this, (byte) 10));
        ne1 ne1Var = new ne1(this, context, i6bVar, getEditTextStyle(), new cb3(), h8cVar, to0Var);
        this.f = ne1Var;
        ne1Var.d0 = true;
        ne1Var.getEditText().addTextChangedListener(new bk());
        ne1Var.setFocusable(true);
        ne1Var.setFocusableInTouchMode(true);
        ne1Var.getEditText().u0 = true;
        ne1Var.getEditText().w0 = new c(this, (byte) 22);
        ne1Var.getEditText().setSupportRtlHint(true);
        t04 editText = ne1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.T = new xo0(to0Var, editText, i, false);
        ne1Var.getEditText().setHintColor(-1);
        ne1Var.getEditText().s(xo6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        ne1Var.getEditText().setTranslationX(cn.M(-26.0f));
        boolean z = this instanceof ns8;
        if (z) {
            ne1Var.getEditText().setGravity(48);
        }
        ne1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = ne1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(cn.M(f));
        ne1Var.setTranslationY(cn.M(z ? 1.0f : -1.0f));
        ne1Var.getEditText().addTextChangedListener(new oe1(this));
        ne1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(ne1Var, mgf.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        qe1 qe1Var = new qe1(context);
        this.r = qe1Var;
        anf.b(qe1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231511).mutate();
        this.h = mutate;
        n9c.x(this, mutate, l8c.O5, null, PorterDuff.Mode.SRC_IN);
        sr2 sr2Var = new sr2(l8c.I(cn.M(18.0f), l8c.u0(l8c.ig, h8cVar)), mutate, 0, cn.M(1.0f));
        this.n = sr2Var;
        int M = cn.M(36.0f);
        int M2 = cn.M(36.0f);
        sr2Var.h = M;
        sr2Var.n = M2;
        qe1Var.setImageDrawable(sr2Var);
        qe1Var.setScaleType(ImageView.ScaleType.CENTER);
        qe1Var.setContentDescription(xo6.M0(2131751277, null));
        qe1Var.setAlpha(0.0f);
        qe1Var.setVisibility(8);
        qe1Var.setOnClickListener(new z91(this, (byte) 5));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(qe1Var, mgf.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        kp kpVar = new kp(context, false, true, true);
        this.w = kpVar;
        kpVar.setGravity(17);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTextColor(-1);
        kpVar.b(0.4f, 320L, m93Var);
        kpVar.setTypeface(cn.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(cn.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(kpVar, mgf.e(52, 16, i4 | 5));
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
        addView(frameLayout3, mgf.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                v71 v71Var = this.i0;
                if (action == 0 && !this.s0) {
                    if ((this instanceof df1) && ((df1) this).R1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        ne1 ne1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && ne1Var != childAt) {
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
                            ne1Var.getEditText().setForceCursorEnd(true);
                            ne1Var.getEditText().requestFocus();
                            a14 a14Var = ne1Var.a;
                            a14Var.requestFocus();
                            f14 f14Var = ne1Var.T;
                            if (f14Var != null) {
                                ((a52) ((fxd) f14Var).b).v(a14Var);
                            } else {
                                cn.I3(a14Var);
                            }
                            ne1Var.getEditText().setScrollY(0);
                            v71Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        v71Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ne1 ne1Var;
        float max;
        RectF rectF = this.D0;
        if (view == this.f) {
            if (this instanceof ns8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.r0) * Math.max(0, (ne1Var.getHeight() - cn.M(82.0f)) - ne1Var.getScrollY());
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
        if (hwc.h(this.b0).p()) {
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
        ne1 ne1Var = this.f;
        if (ne1Var != null && ne1Var.getEditText() != null) {
            try {
                return ne1Var.getEditText().getSelectionEnd() - ne1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(xo0 xo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        ne1 ne1Var = this.f;
        ne1Var.getEditText().invalidate();
        ne1Var.getEmojiButton().invalidate();
        pe1 pe1Var = this.Q;
        if (pe1Var != null) {
            pe1Var.invalidate();
        }
        if (ne1Var.getEmojiView() != null && g()) {
            ne1Var.getEmojiView().invalidate();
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
            String M0 = xo6.M0(2131754447, null);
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
        ne1 ne1Var = this.f;
        boolean z = ne1Var.y;
        sa6 sa6Var = this.P;
        if (z && ne1Var.getEmojiView() != null) {
            if (sa6Var.c()) {
                ne1Var.getEmojiView().z();
                return true;
            }
            b14 b14Var = ne1Var.d;
            if (b14Var != null) {
                b14Var.z();
                ne1Var.d.r(false);
            }
            return true;
        } else if (ne1Var.e) {
            ne1Var.m(true);
            return true;
        } else if ((!ne1Var.w && !sa6Var.c()) || sa6Var.d) {
            return false;
        } else {
            ne1Var.l();
            ne1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(ko0 ko0Var) {
        this.k0 = ko0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        pe1 pe1Var = this.Q;
        if (pe1Var != null) {
            pe1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(kyc kycVar) {
        this.m0 = kycVar;
    }

    public void setOnKeyboardOpen(kyc kycVar) {
        this.n0 = kycVar;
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
        this.G0 = new z4c(spannableStringBuilder, 14.0f, cn.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new z4c(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof df1;
    }

    public void x(int i) {
        int bottomPadding;
        i6b i6bVar = this.O;
        if (i6bVar != null) {
            i6bVar.K();
        }
        ne1 ne1Var = this.f;
        boolean z = false;
        if (ne1Var.e) {
            i = Math.max(0, ne1Var.getEmojiPadding() + a());
        } else if (ne1Var.Q) {
            i = Math.max(0, ne1Var.getKeyboardHeight() + a());
        }
        if (i6bVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = i6bVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof ns8)) {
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
                objectAnimator2.setInterpolator(m93.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        if (max > cn.M(20.0f)) {
            z = true;
        }
        this.p0 = z;
        le1 le1Var = this.q0;
        cn.r(le1Var);
        cn.g3(le1Var);
        if (max < cn.M(20.0f)) {
            ne1Var.getEditText().clearFocus();
            ne1Var.m(true);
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

    public void setUiBlurBitmap(myc mycVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
