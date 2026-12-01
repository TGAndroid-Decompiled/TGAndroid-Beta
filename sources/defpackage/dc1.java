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
public abstract class dc1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public spb D0;
    public final Paint E;
    public spb E0;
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
    public final vra L;
    public int L0;
    public final t06 M;
    public final lm M0;
    public zb1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final em0 P;
    public Paint P0;
    public final im0 Q;
    public RadialGradient Q0;
    public final im0 R;
    public Matrix R0;
    public final im0 S;
    public final im0 T;
    public im0 U;
    public int V;
    public boolean W;
    public ysb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final vib c;
    public int c0;
    public final vib d;
    public final vb1 d0;
    public final Paint e;
    public boolean e0;
    public final xb1 f;
    public final h51 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public wl0 h0;
    public ul0 i0;
    public shc j0;
    public shc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final co2 n;
    public final vb1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final ac1 r;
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

    public dc1(Context context, FrameLayout frameLayout, vra vraVar, FrameLayout frameLayout2, ysb ysbVar, em0 em0Var) {
        super(context);
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        vib vibVar = new vib();
        this.c = vibVar;
        vib vibVar2 = new vib();
        this.d = vibVar2;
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
        this.V = bgc.t0;
        this.d0 = new vb1(this, (byte) 0);
        this.f0 = new h51(this, 1.0f, 3.0f);
        this.n0 = new vb1(this, (byte) 1);
        q53 q53Var = q53.h;
        this.v0 = new lm(this, 0L, 300L, q53Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new lm(500L, this, q53Var);
        this.a = ysbVar;
        this.K = frameLayout;
        this.L = vraVar;
        this.b = frameLayout2;
        this.P = em0Var;
        this.S = new im0(em0Var, this, 0, !g());
        this.T = new im0(em0Var, this, 8, false);
        this.R = new im0(em0Var, this, 9, false);
        vibVar.l = true;
        int i8 = ctb.d6;
        vibVar.a = new wb1(ysbVar, i8, 0.0f, (byte) 0);
        vibVar.a();
        vibVar.g.setColor(0);
        vibVar.invalidateSelf();
        vibVar2.l = true;
        vibVar2.a = new wb1(ysbVar, i8, 0.0f, (byte) 1);
        vibVar2.a();
        vibVar2.g.setColor(0);
        vibVar2.invalidateSelf();
        paint.setColor(Integer.MIN_VALUE);
        this.M = new t06(frameLayout, false, new wf2(this, (byte) 11));
        xb1 xb1Var = new xb1(this, context, vraVar, getEditTextStyle(), new d73(), ysbVar, em0Var);
        this.f = xb1Var;
        xb1Var.a0 = true;
        xb1Var.getEditText().addTextChangedListener(new fi());
        xb1Var.setFocusable(true);
        xb1Var.setFocusableInTouchMode(true);
        xb1Var.getEditText().r0 = true;
        xb1Var.getEditText().t0 = new c(this, (byte) 22);
        xb1Var.getEditText().setSupportRtlHint(true);
        gv3 editText = xb1Var.getEditText();
        if (g()) {
            i = 1;
        } else {
            i = 2;
        }
        this.Q = new im0(em0Var, editText, i, false);
        xb1Var.getEditText().setHintColor(-1);
        xb1Var.getEditText().r(ve6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        xb1Var.getEditText().setTranslationX(gl.M(-26.0f));
        boolean z = this instanceof bg8;
        if (z) {
            xb1Var.getEditText().setGravity(48);
        }
        xb1Var.getEmojiButton().setAlpha(0.0f);
        View emojiButton = xb1Var.getEmojiButton();
        if (z) {
            f = 1.0f;
        } else {
            f = -1.0f;
        }
        emojiButton.setTranslationY(gl.M(f));
        xb1Var.setTranslationY(gl.M(z ? 1.0f : -1.0f));
        xb1Var.getEditText().addTextChangedListener(new yb1(this));
        xb1Var.getEditText().setLinkTextColor(-1);
        if (z) {
            i2 = 48;
        } else {
            i2 = 80;
        }
        addView(xb1Var, uxe.d(-1, -2.0f, i2 | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        ac1 ac1Var = new ac1(context);
        this.r = ac1Var;
        f4f.b(ac1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(2131231508).mutate();
        this.h = mutate;
        aub.x(this, mutate, ctb.U5, null, PorterDuff.Mode.SRC_IN);
        co2 co2Var = new co2(ctb.K(gl.M(18.0f), ctb.v0(ctb.qg, ysbVar)), mutate, 0, gl.M(1.0f));
        this.n = co2Var;
        int M = gl.M(36.0f);
        int M2 = gl.M(36.0f);
        co2Var.h = M;
        co2Var.n = M2;
        ac1Var.setImageDrawable(co2Var);
        ac1Var.setScaleType(ImageView.ScaleType.CENTER);
        ac1Var.setContentDescription(ve6.M0(2131751311, null));
        ac1Var.setAlpha(0.0f);
        ac1Var.setVisibility(8);
        ac1Var.setOnClickListener(new f91(this, (byte) 3));
        if (z) {
            i3 = 48;
        } else {
            i3 = 80;
        }
        addView(ac1Var, uxe.d(44, 44.0f, i3 | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        hn hnVar = new hn(context, false, true, true);
        this.w = hnVar;
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTextColor(-1);
        hnVar.b(0.4f, 320L, q53Var);
        hnVar.setTypeface(gl.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(gl.M(2.0f));
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        frameLayout3.addView(hnVar, uxe.e(52, 16, i4 | 5));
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
        addView(frameLayout3, uxe.d(52, 16.0f, i9, 0.0f, f2, 0.0f, i7));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc1.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                h51 h51Var = this.f0;
                if (action == 0 && !this.p0) {
                    if ((this instanceof mc1) && ((mc1) this).O1) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    int i = 0;
                    while (true) {
                        int childCount = getChildCount();
                        xb1 xb1Var = this.f;
                        if (i < childCount) {
                            View childAt = getChildAt(i);
                            if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && xb1Var != childAt) {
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
                            xb1Var.getEditText().setForceCursorEnd(true);
                            xb1Var.getEditText().requestFocus();
                            nv3 nv3Var = xb1Var.a;
                            nv3Var.requestFocus();
                            tv3 tv3Var = xb1Var.Q;
                            if (tv3Var != null) {
                                ((j22) ((red) tv3Var).a).w(nv3Var);
                            } else {
                                gl.F3(nv3Var);
                            }
                            xb1Var.getEditText().setScrollY(0);
                            h51Var.c(true);
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        h51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xb1 xb1Var;
        float max;
        RectF rectF = this.A0;
        if (view == this.f) {
            if (this instanceof bg8) {
                max = 0.0f;
            } else {
                max = (1.0f - this.o0) * Math.max(0, (xb1Var.getHeight() - gl.M(82.0f)) - xb1Var.getScrollY());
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
        if (bgc.h(this.V).p()) {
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
        xb1 xb1Var = this.f;
        if (xb1Var != null && xb1Var.getEditText() != null) {
            try {
                return xb1Var.getEditText().getSelectionEnd() - xb1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(im0 im0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        xb1 xb1Var = this.f;
        xb1Var.getEditText().invalidate();
        xb1Var.getEmojiButton().invalidate();
        zb1 zb1Var = this.N;
        if (zb1Var != null) {
            zb1Var.invalidate();
        }
        if (xb1Var.getEmojiView() != null && g()) {
            xb1Var.getEmojiView().invalidate();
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
            String M0 = ve6.M0(2131754447, null);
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
        xb1 xb1Var = this.f;
        boolean z = xb1Var.y;
        t06 t06Var = this.M;
        if (z && xb1Var.getEmojiView() != null) {
            if (t06Var.c()) {
                xb1Var.getEmojiView().z();
                return true;
            }
            ov3 ov3Var = xb1Var.d;
            if (ov3Var != null) {
                ov3Var.z();
                xb1Var.d.r(false);
            }
            return true;
        } else if (xb1Var.e) {
            xb1Var.m(true);
            return true;
        } else if ((!xb1Var.w && !t06Var.c()) || t06Var.d) {
            return false;
        } else {
            xb1Var.l();
            xb1Var.m(true);
            return true;
        }
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(wl0 wl0Var) {
        this.h0 = wl0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        zb1 zb1Var = this.N;
        if (zb1Var != null) {
            zb1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(shc shcVar) {
        this.j0 = shcVar;
    }

    public void setOnKeyboardOpen(shc shcVar) {
        this.k0 = shcVar;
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
        this.D0 = new spb(spannableStringBuilder, 14.0f, gl.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new spb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof mc1;
    }

    public void x(int i) {
        int bottomPadding;
        vra vraVar = this.L;
        if (vraVar != null) {
            vraVar.R();
        }
        xb1 xb1Var = this.f;
        boolean z = false;
        if (xb1Var.e) {
            i = Math.max(0, xb1Var.getEmojiPadding() + a());
        } else if (xb1Var.N) {
            i = Math.max(0, xb1Var.getKeyboardHeight() + a());
        }
        if (vraVar == null) {
            bottomPadding = 0;
        } else {
            bottomPadding = vraVar.getBottomPadding();
        }
        int max = Math.max(0, i - bottomPadding);
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof bg8)) {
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
                objectAnimator2.setInterpolator(q53.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        if (max > gl.M(20.0f)) {
            z = true;
        }
        this.m0 = z;
        vb1 vb1Var = this.n0;
        gl.r(vb1Var);
        gl.d3(vb1Var);
        if (max < gl.M(20.0f)) {
            xb1Var.getEditText().clearFocus();
            xb1Var.m(true);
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

    public void setUiBlurBitmap(uhc uhcVar) {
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
