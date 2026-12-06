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
public abstract class vc1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public hsb D0;
    public final Paint E;
    public hsb E0;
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
    public final kua L;
    public int L0;
    public final c26 M;
    public final zm M0;
    public rc1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final wm0 P;
    public Paint P0;
    public final an0 Q;
    public RadialGradient Q0;
    public final an0 R;
    public Matrix R0;
    public final an0 S;
    public final an0 T;
    public an0 U;
    public int V;
    public boolean W;
    public nvb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final klb c;
    public int c0;
    public final klb d;
    public final nc1 d0;
    public final Paint e;
    public boolean e0;
    public final pc1 f;
    public final z51 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public nm0 h0;
    public lm0 i0;
    public mkc j0;
    public mkc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final uo2 n;
    public final nc1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final sc1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final zm v0;
    public final ao w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public vc1(Context context, FrameLayout frameLayout, kua kuaVar, FrameLayout frameLayout2, nvb nvbVar, wm0 wm0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        klb klbVar = new klb();
        this.c = klbVar;
        klb klbVar2 = new klb();
        this.d = klbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = uic.t0;
        this.d0 = new nc1(this, (byte) 0);
        this.f0 = new z51(this, 1.0f, 3.0f);
        this.n0 = new nc1(this, (byte) 1);
        n63 n63Var = n63.h;
        this.v0 = new zm(this, 0L, 300L, n63Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new zm(500L, this, n63Var);
        this.a = nvbVar;
        this.K = frameLayout;
        this.L = kuaVar;
        this.b = frameLayout2;
        this.P = wm0Var;
        this.S = new an0(wm0Var, this, 0, !g());
        this.T = new an0(wm0Var, this, 8, false);
        this.R = new an0(wm0Var, this, 9, false);
        klbVar.l = true;
        int i8 = svb.d6;
        klbVar.a = new oc1(nvbVar, i8, 0.0f, (byte) 0);
        klbVar.a();
        klbVar.g.setColor(0);
        klbVar.invalidateSelf();
        klbVar2.l = true;
        klbVar2.a = new oc1(nvbVar, i8, 0.0f, (byte) 1);
        klbVar2.a();
        klbVar2.g.setColor(0);
        klbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.M = new c26(frameLayout, false, new og2(this, (byte) 11));
        pc1 pc1Var = new pc1(this, context, kuaVar, getEditTextStyle(), new b83(), nvbVar, wm0Var);
        this.f = pc1Var;
        pc1Var.a0 = true;
        pc1Var.getEditText().addTextChangedListener(new ui());
        pc1Var.setFocusable(true);
        pc1Var.setFocusableInTouchMode(true);
        pc1Var.getEditText().r0 = true;
        pc1Var.getEditText().t0 = new c(this, (byte) 22);
        pc1Var.getEditText().setSupportRtlHint(true);
        fw3 editText = pc1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.Q = new an0(wm0Var, editText, i, false);
        pc1Var.getEditText().setHintColor(-1);
        pc1Var.getEditText().s(fg6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        pc1Var.getEditText().setTranslationX(ul.M(-26.0f));
        boolean z = this instanceof gi8;
        if (z) {
            pc1Var.getEditText().setGravity(48);
        }
        pc1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = pc1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(ul.M(f));
        pc1Var.setTranslationY(ul.M(z ? 1.0f : -1.0f));
        pc1Var.getEditText().addTextChangedListener(new qc1(this));
        pc1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(pc1Var, n0f.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        sc1 sc1Var = new sc1(context);
        this.r = sc1Var;
        b7f.b(sc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231508).mutate();
        this.h = mutate;
        qwb.x(this, mutate, svb.U5, null, PorterDuff.Mode.SRC_IN);
        uo2 uo2Var = new uo2(svb.K(ul.M(18.0f), svb.w0(svb.og, nvbVar)), mutate, 0, ul.M(1.0f));
        this.n = uo2Var;
        int M = ul.M(36.0f);
        int M2 = ul.M(36.0f);
        uo2Var.h = M;
        uo2Var.n = M2;
        sc1Var.setImageDrawable(uo2Var);
        sc1Var.setScaleType(ImageView.ScaleType.CENTER);
        sc1Var.setContentDescription(fg6.M0(2131751312, null));
        sc1Var.setAlpha(0.0f);
        sc1Var.setVisibility(8);
        sc1Var.setOnClickListener(new x91(this, (byte) 3));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(sc1Var, n0f.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        ao aoVar = new ao(context, false, true, true);
        this.w = aoVar;
        aoVar.setGravity(17);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTextColor(-1);
        aoVar.b(0.4f, 320L, n63Var);
        aoVar.setTypeface(ul.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(ul.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(aoVar, n0f.e(52, 16, i4 | 5));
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
        addView(frameLayout3, n0f.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return ul.n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                z51 z51Var = this.f0;
                if (action == 0 && !this.p0) {
                    if ((this instanceof ed1) && ((ed1) this).O1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        pc1 pc1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && pc1Var != childAt) {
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
                            pc1Var.getEditText().setForceCursorEnd(true);
                            pc1Var.getEditText().requestFocus();
                            mw3 mw3Var = pc1Var.a;
                            mw3Var.requestFocus();
                            sw3 sw3Var = pc1Var.Q;
                            if (sw3Var != null) {
                                ((b32) ((in6) sw3Var).a).w(mw3Var);
                            } else {
                                ul.G3(mw3Var);
                            }
                            pc1Var.getEditText().setScrollY(0);
                            z51Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        z51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pc1 pc1Var;
        float max;
        RectF rectF = this.A0;
        if (view == this.f) {
            if (this instanceof gi8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.o0) * Math.max(0, (pc1Var.getHeight() - ul.M(82.0f)) - pc1Var.getScrollY());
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
            canvas.drawRect(f, f2, rectF.right, ul.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - ul.M(10.0f), rectF.right, rectF.bottom, paint);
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
        if (uic.h(this.V).p()) {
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
        return Math.min(ul.M(82.0f), this.f.getHeight());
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
        pc1 pc1Var = this.f;
        if (pc1Var != null && pc1Var.getEditText() != null) {
            try {
                return pc1Var.getEditText().getSelectionEnd() - pc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(an0 an0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        pc1 pc1Var = this.f;
        pc1Var.getEditText().invalidate();
        pc1Var.getEmojiButton().invalidate();
        rc1 rc1Var = this.N;
        if (rc1Var != null) {
            rc1Var.invalidate();
        }
        if (pc1Var.getEmojiView() != null && g()) {
            pc1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(ul.M(16.0f));
            String M0 = fg6.M0(2131754447, null);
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
        pc1 pc1Var = this.f;
        boolean z = pc1Var.y;
        c26 c26Var = this.M;
        if (z && pc1Var.getEmojiView() != null) {
            if (c26Var.c()) {
                pc1Var.getEmojiView().z();
                return true;
            }
            nw3 nw3Var = pc1Var.d;
            if (nw3Var != null) {
                nw3Var.z();
                pc1Var.d.s(false);
            }
            return true;
        } else if (pc1Var.e) {
            pc1Var.m(true);
            return true;
        } else if ((!pc1Var.w && !c26Var.c()) || c26Var.d) {
            return false;
        } else {
            pc1Var.l();
            pc1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(nm0 nm0Var) {
        this.h0 = nm0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        rc1 rc1Var = this.N;
        if (rc1Var != null) {
            rc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(mkc mkcVar) {
        this.j0 = mkcVar;
    }

    public void setOnKeyboardOpen(mkc mkcVar) {
        this.k0 = mkcVar;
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
        this.D0 = new hsb(spannableStringBuilder, 14.0f, ul.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new hsb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof ed1;
    }

    public void x(int i) {
        int bottomPadding;
        kua kuaVar = this.L;
        if (kuaVar != null) {
            kuaVar.K();
        }
        pc1 pc1Var = this.f;
        boolean z = false;
        if (pc1Var.e) {
            i = Math.max(0, pc1Var.getEmojiPadding() + a());
        } else if (pc1Var.N) {
            i = Math.max(0, pc1Var.getKeyboardHeight() + a());
        }
        if (kuaVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = kuaVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof gi8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = ul.M(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > M) {
                objectAnimator2.setInterpolator(jb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(n63.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        if (max > ul.M(20.0f)) {
            z = true;
        }
        this.m0 = z;
        nc1 nc1Var = this.n0;
        ul.r(nc1Var);
        ul.e3(nc1Var);
        if (max < ul.M(20.0f)) {
            pc1Var.getEditText().clearFocus();
            pc1Var.m(true);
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

    public void q(boolean z) {
    }

    public void r(int i) {
    }

    public void setUiBlurBitmap(okc okcVar) {
    }

    public void t() {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
