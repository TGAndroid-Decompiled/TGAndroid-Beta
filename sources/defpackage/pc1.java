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
public abstract class pc1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public nqb D0;
    public final Paint E;
    public nqb E0;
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
    public final psa L;
    public int L0;
    public final n16 M;
    public final tm M0;
    public lc1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final qm0 P;
    public Paint P0;
    public final um0 Q;
    public RadialGradient Q0;
    public final um0 R;
    public Matrix R0;
    public final um0 S;
    public final um0 T;
    public um0 U;
    public int V;
    public boolean W;
    public stb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final pjb c;
    public int c0;
    public final pjb d;
    public final hc1 d0;
    public final Paint e;
    public boolean e0;
    public final jc1 f;
    public final t51 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public im0 h0;
    public gm0 i0;
    public qic j0;
    public qic k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final po2 n;
    public final hc1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final mc1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final tm v0;
    public final un w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public pc1(Context context, FrameLayout frameLayout, psa psaVar, FrameLayout frameLayout2, stb stbVar, qm0 qm0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        pjb pjbVar = new pjb();
        this.c = pjbVar;
        pjb pjbVar2 = new pjb();
        this.d = pjbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = ygc.t0;
        this.d0 = new hc1(this, (byte) 0);
        this.f0 = new t51(this, 1.0f, 3.0f);
        this.n0 = new hc1(this, (byte) 1);
        j63 j63Var = j63.h;
        this.v0 = new tm(this, 0L, 300L, j63Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new tm(500L, this, j63Var);
        this.a = stbVar;
        this.K = frameLayout;
        this.L = psaVar;
        this.b = frameLayout2;
        this.P = qm0Var;
        this.S = new um0(qm0Var, this, 0, !g());
        this.T = new um0(qm0Var, this, 8, false);
        this.R = new um0(qm0Var, this, 9, false);
        pjbVar.l = true;
        int i8 = xtb.d6;
        pjbVar.a = new ic1(stbVar, i8, 0.0f, (byte) 0);
        pjbVar.a();
        pjbVar.g.setColor(0);
        pjbVar.invalidateSelf();
        pjbVar2.l = true;
        pjbVar2.a = new ic1(stbVar, i8, 0.0f, (byte) 1);
        pjbVar2.a();
        pjbVar2.g.setColor(0);
        pjbVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.M = new n16(frameLayout, false, new jg2(this, (byte) 11));
        jc1 jc1Var = new jc1(this, context, psaVar, getEditTextStyle(), new w73(), stbVar, qm0Var);
        this.f = jc1Var;
        jc1Var.a0 = true;
        jc1Var.getEditText().addTextChangedListener(new ni());
        jc1Var.setFocusable(true);
        jc1Var.setFocusableInTouchMode(true);
        jc1Var.getEditText().r0 = true;
        jc1Var.getEditText().t0 = new c(this, (byte) 22);
        jc1Var.getEditText().setSupportRtlHint(true);
        zv3 editText = jc1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.Q = new um0(qm0Var, editText, i, false);
        jc1Var.getEditText().setHintColor(-1);
        jc1Var.getEditText().s(pf6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        jc1Var.getEditText().setTranslationX(ol.M(-26.0f));
        boolean z = this instanceof sg8;
        if (z) {
            jc1Var.getEditText().setGravity(48);
        }
        jc1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = jc1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(ol.M(f));
        jc1Var.setTranslationY(ol.M(z ? 1.0f : -1.0f));
        jc1Var.getEditText().addTextChangedListener(new kc1(this));
        jc1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(jc1Var, tye.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        mc1 mc1Var = new mc1(context);
        this.r = mc1Var;
        e5f.b(mc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231508).mutate();
        this.h = mutate;
        vub.x(this, mutate, xtb.U5, null, PorterDuff.Mode.SRC_IN);
        po2 po2Var = new po2(xtb.K(ol.M(18.0f), xtb.v0(xtb.qg, stbVar)), mutate, 0, ol.M(1.0f));
        this.n = po2Var;
        int M = ol.M(36.0f);
        int M2 = ol.M(36.0f);
        po2Var.h = M;
        po2Var.n = M2;
        mc1Var.setImageDrawable(po2Var);
        mc1Var.setScaleType(ImageView.ScaleType.CENTER);
        mc1Var.setContentDescription(pf6.M0(2131751311, null));
        mc1Var.setAlpha(0.0f);
        mc1Var.setVisibility(8);
        mc1Var.setOnClickListener(new r91(this, (byte) 3));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(mc1Var, tye.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        un unVar = new un(context, false, true, true);
        this.w = unVar;
        unVar.setGravity(17);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTextColor(-1);
        unVar.b(0.4f, 320L, j63Var);
        unVar.setTypeface(ol.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(ol.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(unVar, tye.e(52, 16, i4 | 5));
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
        addView(frameLayout3, tye.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return ol.n;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                t51 t51Var = this.f0;
                if (action == 0 && !this.p0) {
                    if ((this instanceof yc1) && ((yc1) this).O1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        jc1 jc1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && jc1Var != childAt) {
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
                            jc1Var.getEditText().setForceCursorEnd(true);
                            jc1Var.getEditText().requestFocus();
                            gw3 gw3Var = jc1Var.a;
                            gw3Var.requestFocus();
                            mw3 mw3Var = jc1Var.Q;
                            if (mw3Var != null) {
                                ((w22) ((sfd) mw3Var).a).v(gw3Var);
                            } else {
                                ol.F3(gw3Var);
                            }
                            jc1Var.getEditText().setScrollY(0);
                            t51Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        t51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jc1 jc1Var;
        float max;
        RectF rectF = this.A0;
        if (view == this.f) {
            if (this instanceof sg8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.o0) * Math.max(0, (jc1Var.getHeight() - ol.M(82.0f)) - jc1Var.getScrollY());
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
            canvas.drawRect(f, f2, rectF.right, ol.M(10.0f) + f2, paint);
            matrix.reset();
            matrix.postRotate(180.0f);
            matrix.postTranslate(0.0f, rectF.bottom);
            linearGradient.setLocalMatrix(matrix);
            canvas.drawRect(rectF.left, rectF.bottom - ol.M(10.0f), rectF.right, rectF.bottom, paint);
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
        if (ygc.h(this.V).p()) {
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
        return Math.min(ol.M(82.0f), this.f.getHeight());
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
        jc1 jc1Var = this.f;
        if (jc1Var != null && jc1Var.getEditText() != null) {
            try {
                return jc1Var.getEditText().getSelectionEnd() - jc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(um0 um0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        jc1 jc1Var = this.f;
        jc1Var.getEditText().invalidate();
        jc1Var.getEmojiButton().invalidate();
        lc1 lc1Var = this.N;
        if (lc1Var != null) {
            lc1Var.invalidate();
        }
        if (jc1Var.getEmojiView() != null && g()) {
            jc1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(ol.M(16.0f));
            String M0 = pf6.M0(2131754447, null);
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
        jc1 jc1Var = this.f;
        boolean z = jc1Var.y;
        n16 n16Var = this.M;
        if (z && jc1Var.getEmojiView() != null) {
            if (n16Var.c()) {
                jc1Var.getEmojiView().y();
                return true;
            }
            hw3 hw3Var = jc1Var.d;
            if (hw3Var != null) {
                hw3Var.y();
                jc1Var.d.r(false);
            }
            return true;
        } else if (jc1Var.e) {
            jc1Var.m(true);
            return true;
        } else if ((!jc1Var.w && !n16Var.c()) || n16Var.d) {
            return false;
        } else {
            jc1Var.l();
            jc1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(im0 im0Var) {
        this.h0 = im0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        lc1 lc1Var = this.N;
        if (lc1Var != null) {
            lc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(qic qicVar) {
        this.j0 = qicVar;
    }

    public void setOnKeyboardOpen(qic qicVar) {
        this.k0 = qicVar;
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
        this.D0 = new nqb(spannableStringBuilder, 14.0f, ol.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new nqb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof yc1;
    }

    public void x(int i) {
        int bottomPadding;
        psa psaVar = this.L;
        if (psaVar != null) {
            psaVar.S();
        }
        jc1 jc1Var = this.f;
        boolean z = false;
        if (jc1Var.e) {
            i = Math.max(0, jc1Var.getEmojiPadding() + a());
        } else if (jc1Var.N) {
            i = Math.max(0, jc1Var.getKeyboardHeight() + a());
        }
        if (psaVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = psaVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof sg8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = ol.M(20.0f);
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
        if (max > ol.M(20.0f)) {
            z = true;
        }
        this.m0 = z;
        hc1 hc1Var = this.n0;
        ol.r(hc1Var);
        ol.d3(hc1Var);
        if (max < ol.M(20.0f)) {
            jc1Var.getEditText().clearFocus();
            jc1Var.m(true);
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

    public void setUiBlurBitmap(sic sicVar) {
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
