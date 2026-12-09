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
public abstract class ad1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public dtb D0;
    public final Paint E;
    public dtb E0;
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
    public final hva L;
    public int L0;
    public final h36 M;
    public final gn M0;
    public wc1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final bn0 P;
    public Paint P0;
    public final fn0 Q;
    public RadialGradient Q0;
    public final fn0 R;
    public Matrix R0;
    public final fn0 S;
    public final fn0 T;
    public fn0 U;
    public int V;
    public boolean W;
    public iwb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final gmb c;
    public int c0;
    public final gmb d;
    public final sc1 d0;
    public final Paint e;
    public boolean e0;
    public final uc1 f;
    public final e61 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public sm0 h0;
    public qm0 i0;
    public glc j0;
    public glc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final zo2 n;
    public final sc1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final xc1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final gn v0;
    public final io w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public ad1(Context context, FrameLayout frameLayout, hva hvaVar, FrameLayout frameLayout2, iwb iwbVar, bn0 bn0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        gmb gmbVar = new gmb();
        this.c = gmbVar;
        gmb gmbVar2 = new gmb();
        this.d = gmbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = njc.t0;
        this.d0 = new sc1(this, (byte) 0);
        this.f0 = new e61(this, 1.0f, 3.0f);
        this.n0 = new sc1(this, (byte) 1);
        t63 t63Var = t63.h;
        this.v0 = new gn(this, 0L, 300L, t63Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new gn(500L, this, t63Var);
        this.a = iwbVar;
        this.K = frameLayout;
        this.L = hvaVar;
        this.b = frameLayout2;
        this.P = bn0Var;
        this.S = new fn0(bn0Var, this, 0, !g());
        this.T = new fn0(bn0Var, this, 8, false);
        this.R = new fn0(bn0Var, this, 9, false);
        gmbVar.l = true;
        int i8 = nwb.d6;
        gmbVar.a = new tc1(iwbVar, i8, 0.0f, (byte) 0);
        gmbVar.a();
        gmbVar.g.setColor(0);
        gmbVar.invalidateSelf();
        gmbVar2.l = true;
        gmbVar2.a = new tc1(iwbVar, i8, 0.0f, (byte) 1);
        gmbVar2.a();
        gmbVar2.g.setColor(0);
        gmbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.M = new h36(frameLayout, false, new sg2(this, (byte) 11));
        uc1 uc1Var = new uc1(this, context, hvaVar, getEditTextStyle(), new g83(), iwbVar, bn0Var);
        this.f = uc1Var;
        uc1Var.a0 = true;
        uc1Var.getEditText().addTextChangedListener(new aj());
        uc1Var.setFocusable(true);
        uc1Var.setFocusableInTouchMode(true);
        uc1Var.getEditText().r0 = true;
        uc1Var.getEditText().t0 = new c(this, (byte) 22);
        uc1Var.getEditText().setSupportRtlHint(true);
        jw3 editText = uc1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.Q = new fn0(bn0Var, editText, i, false);
        uc1Var.getEditText().setHintColor(-1);
        uc1Var.getEditText().s(kh6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        uc1Var.getEditText().setTranslationX(bm.M(-26.0f));
        boolean z = this instanceof lj8;
        if (z) {
            uc1Var.getEditText().setGravity(48);
        }
        uc1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = uc1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(bm.M(f));
        uc1Var.setTranslationY(bm.M(z ? 1.0f : -1.0f));
        uc1Var.getEditText().addTextChangedListener(new vc1(this));
        uc1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(uc1Var, k1f.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        xc1 xc1Var = new xc1(context);
        this.r = xc1Var;
        w7f.b(xc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231508).mutate();
        this.h = mutate;
        lxb.x(this, mutate, nwb.U5, null, PorterDuff.Mode.SRC_IN);
        zo2 zo2Var = new zo2(nwb.K(bm.M(18.0f), nwb.w0(nwb.og, iwbVar)), mutate, 0, bm.M(1.0f));
        this.n = zo2Var;
        int M = bm.M(36.0f);
        int M2 = bm.M(36.0f);
        zo2Var.h = M;
        zo2Var.n = M2;
        xc1Var.setImageDrawable(zo2Var);
        xc1Var.setScaleType(ImageView.ScaleType.CENTER);
        xc1Var.setContentDescription(kh6.M0(2131751312, null));
        xc1Var.setAlpha(0.0f);
        xc1Var.setVisibility(8);
        xc1Var.setOnClickListener(new u81(this, (byte) 4));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(xc1Var, k1f.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        io ioVar = new io(context, false, true, true);
        this.w = ioVar;
        ioVar.setGravity(17);
        ioVar.setTextSize(bm.M(15.0f));
        ioVar.setTextColor(-1);
        ioVar.b(0.4f, 320L, t63Var);
        ioVar.setTypeface(bm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(bm.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(ioVar, k1f.e(52, 16, i4 | 5));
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
        addView(frameLayout3, k1f.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return bm.n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                e61 e61Var = this.f0;
                if (action == 0 && !this.p0) {
                    if ((this instanceof jd1) && ((jd1) this).O1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        uc1 uc1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && uc1Var != childAt) {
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
                            uc1Var.getEditText().setForceCursorEnd(true);
                            uc1Var.getEditText().requestFocus();
                            rw3 rw3Var = uc1Var.a;
                            rw3Var.requestFocus();
                            ww3 ww3Var = uc1Var.Q;
                            if (ww3Var != null) {
                                ((f32) ((oo6) ww3Var).a).w(rw3Var);
                            } else {
                                bm.H3(rw3Var);
                            }
                            uc1Var.getEditText().setScrollY(0);
                            e61Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        e61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        uc1 uc1Var;
        float max;
        RectF rectF = this.A0;
        if (view == this.f) {
            if (this instanceof lj8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.o0) * Math.max(0, (uc1Var.getHeight() - bm.M(82.0f)) - uc1Var.getScrollY());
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
            canvas.drawRect(f, f2, rectF.right, bm.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - bm.M(10.0f), rectF.right, rectF.bottom, paint);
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
        if (njc.h(this.V).p()) {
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
        return Math.min(bm.M(82.0f), this.f.getHeight());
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
        uc1 uc1Var = this.f;
        if (uc1Var != null && uc1Var.getEditText() != null) {
            try {
                return uc1Var.getEditText().getSelectionEnd() - uc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(fn0 fn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        uc1 uc1Var = this.f;
        uc1Var.getEditText().invalidate();
        uc1Var.getEmojiButton().invalidate();
        wc1 wc1Var = this.N;
        if (wc1Var != null) {
            wc1Var.invalidate();
        }
        if (uc1Var.getEmojiView() != null && g()) {
            uc1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(bm.M(16.0f));
            String M0 = kh6.M0(2131754447, null);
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
        uc1 uc1Var = this.f;
        boolean z = uc1Var.y;
        h36 h36Var = this.M;
        if (z && uc1Var.getEmojiView() != null) {
            if (h36Var.c()) {
                uc1Var.getEmojiView().z();
                return true;
            }
            sw3 sw3Var = uc1Var.d;
            if (sw3Var != null) {
                sw3Var.z();
                uc1Var.d.r(false);
            }
            return true;
        } else if (uc1Var.e) {
            uc1Var.m(true);
            return true;
        } else if ((!uc1Var.w && !h36Var.c()) || h36Var.d) {
            return false;
        } else {
            uc1Var.l();
            uc1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(sm0 sm0Var) {
        this.h0 = sm0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        wc1 wc1Var = this.N;
        if (wc1Var != null) {
            wc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(glc glcVar) {
        this.j0 = glcVar;
    }

    public void setOnKeyboardOpen(glc glcVar) {
        this.k0 = glcVar;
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
        this.D0 = new dtb(spannableStringBuilder, 14.0f, bm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new dtb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof jd1;
    }

    public void x(int i) {
        int bottomPadding;
        hva hvaVar = this.L;
        if (hvaVar != null) {
            hvaVar.K();
        }
        uc1 uc1Var = this.f;
        boolean z = false;
        if (uc1Var.e) {
            i = Math.max(0, uc1Var.getEmojiPadding() + a());
        } else if (uc1Var.N) {
            i = Math.max(0, uc1Var.getKeyboardHeight() + a());
        }
        if (hvaVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = hvaVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof lj8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = bm.M(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(t63.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        if (max > bm.M(20.0f)) {
            z = true;
        }
        this.m0 = z;
        sc1 sc1Var = this.n0;
        bm.r(sc1Var);
        bm.f3(sc1Var);
        if (max < bm.M(20.0f)) {
            uc1Var.getEditText().clearFocus();
            uc1Var.m(true);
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

    public void setUiBlurBitmap(ilc ilcVar) {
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
