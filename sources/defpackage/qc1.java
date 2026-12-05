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
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public asb D0;
    public final Paint E;
    public asb E0;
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
    public final bua L;
    public int L0;
    public final x16 M;
    public final um M0;
    public mc1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final rm0 P;
    public Paint P0;
    public final vm0 Q;
    public RadialGradient Q0;
    public final vm0 R;
    public Matrix R0;
    public final vm0 S;
    public final vm0 T;
    public vm0 U;
    public int V;
    public boolean W;
    public hvb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final clb c;
    public int c0;
    public final clb d;
    public final ic1 d0;
    public final Paint e;
    public boolean e0;
    public final kc1 f;
    public final u51 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public jm0 h0;
    public hm0 i0;
    public fkc j0;
    public fkc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final qo2 n;
    public final ic1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final nc1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final um v0;
    public final vn w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public qc1(Context context, FrameLayout frameLayout, bua buaVar, FrameLayout frameLayout2, hvb hvbVar, rm0 rm0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        clb clbVar = new clb();
        this.c = clbVar;
        clb clbVar2 = new clb();
        this.d = clbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = nic.t0;
        this.d0 = new ic1(this, (byte) 0);
        this.f0 = new u51(this, 1.0f, 3.0f);
        this.n0 = new ic1(this, (byte) 1);
        j63 j63Var = j63.h;
        this.v0 = new um(this, 0L, 300L, j63Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new um(500L, this, j63Var);
        this.a = hvbVar;
        this.K = frameLayout;
        this.L = buaVar;
        this.b = frameLayout2;
        this.P = rm0Var;
        this.S = new vm0(rm0Var, this, 0, !g());
        this.T = new vm0(rm0Var, this, 8, false);
        this.R = new vm0(rm0Var, this, 9, false);
        clbVar.l = true;
        int i8 = lvb.d6;
        clbVar.a = new jc1(hvbVar, i8, 0.0f, (byte) 0);
        clbVar.a();
        clbVar.g.setColor(0);
        clbVar.invalidateSelf();
        clbVar2.l = true;
        clbVar2.a = new jc1(hvbVar, i8, 0.0f, (byte) 1);
        clbVar2.a();
        clbVar2.g.setColor(0);
        clbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.M = new x16(frameLayout, false, new jg2(this, (byte) 11));
        kc1 kc1Var = new kc1(this, context, buaVar, getEditTextStyle(), new w73(), hvbVar, rm0Var);
        this.f = kc1Var;
        kc1Var.a0 = true;
        kc1Var.getEditText().addTextChangedListener(new oi());
        kc1Var.setFocusable(true);
        kc1Var.setFocusableInTouchMode(true);
        kc1Var.getEditText().r0 = true;
        kc1Var.getEditText().t0 = new c(this, (byte) 22);
        kc1Var.getEditText().setSupportRtlHint(true);
        bw3 editText = kc1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.Q = new vm0(rm0Var, editText, i, false);
        kc1Var.getEditText().setHintColor(-1);
        kc1Var.getEditText().s(ag6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        kc1Var.getEditText().setTranslationX(pl.M(-26.0f));
        boolean z = this instanceof zh8;
        if (z) {
            kc1Var.getEditText().setGravity(48);
        }
        kc1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = kc1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(pl.M(f));
        kc1Var.setTranslationY(pl.M(z ? 1.0f : -1.0f));
        kc1Var.getEditText().addTextChangedListener(new lc1(this));
        kc1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(kc1Var, j0f.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        nc1 nc1Var = new nc1(context);
        this.r = nc1Var;
        x6f.b(nc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231508).mutate();
        this.h = mutate;
        jwb.x(this, mutate, lvb.U5, null, PorterDuff.Mode.SRC_IN);
        qo2 qo2Var = new qo2(lvb.K(pl.M(18.0f), lvb.v0(lvb.qg, hvbVar)), mutate, 0, pl.M(1.0f));
        this.n = qo2Var;
        int M = pl.M(36.0f);
        int M2 = pl.M(36.0f);
        qo2Var.h = M;
        qo2Var.n = M2;
        nc1Var.setImageDrawable(qo2Var);
        nc1Var.setScaleType(ImageView.ScaleType.CENTER);
        nc1Var.setContentDescription(ag6.M0(2131751311, null));
        nc1Var.setAlpha(0.0f);
        nc1Var.setVisibility(8);
        nc1Var.setOnClickListener(new s91(this, (byte) 3));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(nc1Var, j0f.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        vn vnVar = new vn(context, false, true, true);
        this.w = vnVar;
        vnVar.setGravity(17);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTextColor(-1);
        vnVar.b(0.4f, 320L, j63Var);
        vnVar.setTypeface(pl.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(pl.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(vnVar, j0f.e(52, 16, i4 | 5));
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
        addView(frameLayout3, j0f.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return pl.n;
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
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                u51 u51Var = this.f0;
                if (action == 0 && !this.p0) {
                    if ((this instanceof zc1) && ((zc1) this).O1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        kc1 kc1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && kc1Var != childAt) {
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
                            kc1Var.getEditText().setForceCursorEnd(true);
                            kc1Var.getEditText().requestFocus();
                            iw3 iw3Var = kc1Var.a;
                            iw3Var.requestFocus();
                            ow3 ow3Var = kc1Var.Q;
                            if (ow3Var != null) {
                                ((w22) ((ghd) ow3Var).a).v(iw3Var);
                            } else {
                                pl.G3(iw3Var);
                            }
                            kc1Var.getEditText().setScrollY(0);
                            u51Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        u51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kc1 kc1Var;
        float max;
        RectF rectF = this.A0;
        if (view == this.f) {
            if (this instanceof zh8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.o0) * Math.max(0, (kc1Var.getHeight() - pl.M(82.0f)) - kc1Var.getScrollY());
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
            canvas.drawRect(f, f2, rectF.right, pl.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - pl.M(10.0f), rectF.right, rectF.bottom, paint);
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
        if (nic.h(this.V).p()) {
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
        return Math.min(pl.M(82.0f), this.f.getHeight());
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
        kc1 kc1Var = this.f;
        if (kc1Var != null && kc1Var.getEditText() != null) {
            try {
                return kc1Var.getEditText().getSelectionEnd() - kc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(vm0 vm0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        kc1 kc1Var = this.f;
        kc1Var.getEditText().invalidate();
        kc1Var.getEmojiButton().invalidate();
        mc1 mc1Var = this.N;
        if (mc1Var != null) {
            mc1Var.invalidate();
        }
        if (kc1Var.getEmojiView() != null && g()) {
            kc1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(pl.M(16.0f));
            String M0 = ag6.M0(2131754447, null);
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
        kc1 kc1Var = this.f;
        boolean z = kc1Var.y;
        x16 x16Var = this.M;
        if (z && kc1Var.getEmojiView() != null) {
            if (x16Var.c()) {
                kc1Var.getEmojiView().y();
                return true;
            }
            jw3 jw3Var = kc1Var.d;
            if (jw3Var != null) {
                jw3Var.y();
                kc1Var.d.r(false);
            }
            return true;
        } else if (kc1Var.e) {
            kc1Var.m(true);
            return true;
        } else if ((!kc1Var.w && !x16Var.c()) || x16Var.d) {
            return false;
        } else {
            kc1Var.l();
            kc1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(jm0 jm0Var) {
        this.h0 = jm0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        mc1 mc1Var = this.N;
        if (mc1Var != null) {
            mc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(fkc fkcVar) {
        this.j0 = fkcVar;
    }

    public void setOnKeyboardOpen(fkc fkcVar) {
        this.k0 = fkcVar;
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
        this.D0 = new asb(spannableStringBuilder, 14.0f, pl.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new asb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof zc1;
    }

    public void x(int i) {
        int bottomPadding;
        bua buaVar = this.L;
        if (buaVar != null) {
            buaVar.S();
        }
        kc1 kc1Var = this.f;
        boolean z = false;
        if (kc1Var.e) {
            i = Math.max(0, kc1Var.getEmojiPadding() + a());
        } else if (kc1Var.N) {
            i = Math.max(0, kc1Var.getKeyboardHeight() + a());
        }
        if (buaVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = buaVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof zh8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = pl.M(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > M) {
                objectAnimator2.setInterpolator(hb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(j63.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        if (max > pl.M(20.0f)) {
            z = true;
        }
        this.m0 = z;
        ic1 ic1Var = this.n0;
        pl.r(ic1Var);
        pl.e3(ic1Var);
        if (max < pl.M(20.0f)) {
            kc1Var.getEditText().clearFocus();
            kc1Var.m(true);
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

    public void setUiBlurBitmap(hkc hkcVar) {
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
