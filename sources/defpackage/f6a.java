package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;
public final class f6a extends FrameLayout {
    public static final int[] d = {120, 76, 168, 96, 140, 76, 190, 110};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final byte a;
    public Object b;
    public Object c;

    public f6a(Context context, ewb ewbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new q65(8);
                this.b = ewbVar;
                return;
            default:
                LinearLayout j = gp9.j(context, 1);
                io ioVar = new io(context, false, false, false);
                this.b = ioVar;
                int i = jwb.G6;
                hxb.U(ioVar, i, ewbVar);
                ioVar.setTextSize(am.M(17.0f));
                ioVar.setTypeface(am.o());
                j.addView(ioVar, b1f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                hxb.X(textView, i, ewbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, b1f.r(-2, -2, 1));
                addView(j, b1f.e(-2, -2, 17));
                return;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int max = Math.max(1, Math.round(f / 15.0f));
        float f2 = i2;
        int max2 = Math.max(1, Math.round(f2 / 15.0f));
        Bitmap createBitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(max / f, max2 / f2);
        canvas.drawColor(jwb.x0(null, jwb.Ee, false));
        Drawable s0 = jwb.s0();
        if (s0 != null) {
            try {
                if ((s0 instanceof BitmapDrawable) && ((BitmapDrawable) s0).getTileModeX() != Shader.TileMode.REPEAT && s0.getIntrinsicWidth() > 0 && s0.getIntrinsicHeight() > 0) {
                    float max3 = Math.max(f / s0.getIntrinsicWidth(), f2 / s0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(s0.getIntrinsicWidth() * max3);
                    int ceil2 = (int) Math.ceil(s0.getIntrinsicHeight() * max3);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    s0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                } else {
                    s0.setBounds(0, 0, i, i2);
                }
                s0.draw(canvas);
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(jwb.x0(null, jwb.ra, false));
        RectF rectF = new RectF();
        float M = am.M(16.0f);
        float M2 = (i2 - am.n) - am.M(64.0f);
        float M3 = am.M(56.0f) + am.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = am.M(d[i5]);
            rectF.set(am.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + am.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + am.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        q68 q68Var = (q68) this.c;
        Drawable drawable = q68Var.a;
        if (drawable != null) {
            if (!(drawable instanceof xm7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, q68Var.H);
                float max2 = Math.max(getMeasuredWidth() / q68Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / q68Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(q68Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(q68Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                q68Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                q68Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                q68Var.a.draw(canvas);
            }
        } else {
            super.onDraw(canvas);
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (Paint) this.b);
    }

    public final Boolean c(MotionEvent motionEvent) {
        return Boolean.valueOf(super.dispatchTouchEvent(motionEvent));
    }

    public final Boolean d(MotionEvent motionEvent) {
        return Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ewb ewbVar;
        Paint paint;
        boolean d1;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r13;
        pg0 pg0Var;
        float f4;
        int o;
        Paint paint2 = null;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                int i = jwb.a7;
                ewbVar = ((e) ((np0) this.c).d).resourceProvider;
                paint3.setColor(jwb.w0(i, ewbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint3);
                return;
            case 4:
                zs0 zs0Var = (zs0) this.c;
                if (zs0Var.s != null && zs0Var.w) {
                    canvas.drawColor(Color.argb((int) (zs0Var.x * 56.0f), 0, 0, 0));
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
            case 7:
            case 10:
            case 11:
            case 12:
            case 15:
            case 17:
            case 18:
            case 20:
            case 21:
            case 22:
            default:
                super.dispatchDraw(canvas);
                return;
            case 6:
                super.dispatchDraw(canvas);
                Paint paint4 = (Paint) this.b;
                paint4.setColor(jwb.w0(jwb.a7, ((ai1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint4);
                return;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                yc2 yc2Var = (yc2) this.c;
                int measuredWidth = yc2Var.getMeasuredWidth();
                int i2 = yc2Var.e;
                float x = yc2Var.getX();
                float f5 = yc2Var.d;
                ewb ewbVar2 = yc2Var.c;
                if (ewbVar2 != null) {
                    ewbVar2.c(x, f5, measuredWidth, i2);
                } else {
                    jwb.q(x, f5, measuredWidth, i2);
                }
                float M = am.M(18.0f);
                float M2 = am.M(18.0f);
                if (ewbVar2 != null) {
                    paint = ewbVar2.e("paintChatActionBackground");
                } else {
                    paint = null;
                }
                if (paint == null) {
                    paint = jwb.U0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, M, M2, paint);
                if (ewbVar2 != null) {
                    d1 = ewbVar2.h();
                } else {
                    d1 = jwb.d1();
                }
                if (d1) {
                    float M3 = am.M(18.0f);
                    float M4 = am.M(18.0f);
                    if (ewbVar2 != null) {
                        paint2 = ewbVar2.e("paintChatActionBackgroundDarken");
                    }
                    if (paint2 == null) {
                        paint2 = jwb.U0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, M3, M4, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint5 = (Paint) this.b;
                paint5.setColor(jwb.w0(jwb.d7, ((mg2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint5);
                return;
            case 13:
                super.dispatchDraw(canvas);
                float M5 = am.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M5, height, am.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(kq1.g(4.0f, i3, M5), height, am.O(1.35f), (Paint) this.c);
                }
                return;
            case 14:
                m44 m44Var = (m44) this.c;
                if (!m44Var.H.v0 && m44Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint6 = new Paint();
                        this.b = paint6;
                        paint6.setShader(new LinearGradient(0.0f, 0.0f, am.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (m44Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, am.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 16:
                q65 q65Var = (q65) this.c;
                q65Var.b(jwb.r1(0.65f, jwb.w0(jwb.d6, (ewb) this.b)));
                q65Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                tc5 tc5Var = (tc5) this.c;
                rd0 rd0Var = tc5Var.K;
                TextView textView = tc5Var.L;
                float f6 = tc5Var.P;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    rd0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - r63.f.getInterpolation(f6);
                    float left = (tc5Var.Q - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((tc5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    rd0Var.setTranslationX(left);
                    textView.setTranslationX(-((tc5Var.R - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 23:
                rs8 rs8Var = (rs8) this.b;
                rs8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = am.P;
                rectF2.set(0.0f, am.M(2.0f), getMeasuredWidth(), am.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint7 = rs8Var.f;
                paint7.setAlpha(((os8) this.c).A1);
                canvas.drawRoundRect(rectF2, am.M(24.0f) - 1, am.M(24.0f) - 1, paint7);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 24:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.a5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.b5, profileActivity.r.getY());
                    f = 0.0f;
                    f2 = 1.0f;
                    r13 = 0;
                    z = true;
                    f3 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.a5.getMeasuredWidth(), profileActivity.a5.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * 255.0f), 31);
                    profileActivity.a5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    z = true;
                    f = 0.0f;
                    f2 = 1.0f;
                    f3 = 24.0f;
                    r13 = 0;
                }
                if (profileActivity.v5 && profileActivity.Q6 != f && profileActivity.t5 != f2) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M6 = am.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (am.M(28.0f) - profileActivity.u5)) - M6) - profileActivity.v2();
                    profileActivity.x5.i0(x2, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.x5.setAlpha(profileActivity.Q6);
                    canvas.save();
                    float f7 = profileActivity.Q6;
                    canvas.scale(f7, f7, profileActivity.x5.r(), profileActivity.x5.s());
                    profileActivity.x5.h(canvas, null);
                    canvas.restore();
                    int i4 = (profileActivity.t5 > f ? 1 : (profileActivity.t5 == f ? 0 : -1));
                    kc1 kc1Var = (kc1) this.b;
                    if (i4 == 0) {
                        if (kc1Var == null) {
                            kc1 kc1Var2 = new kc1(this);
                            this.b = kc1Var2;
                            kc1Var2.h = new ok8(this, (byte) 20);
                        }
                        float M7 = (f2 - profileActivity.t5) * am.M(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.T != null) {
                            f4 = (am.M(f3) + textWidth + am.M(4.0f)) * profileActivity.T.getVisibilityFactor();
                        } else {
                            f4 = f;
                        }
                        float max = Math.max(textWidth, f4) + M7;
                        RectF rectF3 = am.P;
                        rectF3.set(x2 - am.M(4.0f), measuredHeight - am.M(14.0f), x2 + max + am.M(4.0f), measuredHeight + am.M(14.0f));
                        kc1 kc1Var3 = (kc1) this.b;
                        kc1Var3.i = r13;
                        kc1Var3.c = r13;
                        kc1Var3.a(rectF3);
                        kc1 kc1Var4 = (kc1) this.b;
                        kc1Var4.n = z;
                        int o2 = vo2.o(-1, 50);
                        kc1Var4.g.setColor((int) r13);
                        pg0 pg0Var2 = kc1Var4.e;
                        if (pg0Var2 != null) {
                            jwb.H1(pg0Var2, o2, z);
                        }
                        kc1 kc1Var5 = (kc1) this.b;
                        kc1Var5.c(canvas, kc1Var5.g);
                        pg0 pg0Var3 = kc1Var5.e;
                        if (pg0Var3 != null) {
                            pg0Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (kc1Var != null && (pg0Var = kc1Var.e) != null) {
                        pg0Var.setState(StateSet.NOTHING);
                        pg0Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                rrc rrcVar = (rrc) this.b;
                rrcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, am.M(28.0f), am.M(28.0f), rrcVar.b());
                super.dispatchDraw(canvas);
                return;
            case 26:
                Paint paint8 = (Paint) this.b;
                ec9 ec9Var = (ec9) this.c;
                ewb ewbVar3 = ec9Var.l0;
                byte b = ec9Var.N0;
                if (b != 1 && b != 2 && b != 4) {
                    o = vo2.f(0.7f, jwb.w0(jwb.F8, ewbVar3), jwb.w0(jwb.h5, ewbVar3));
                } else {
                    o = vo2.o(-1, 30);
                }
                paint8.setColor(o);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - am.O(6.0f)) / 2.0f;
                float d2 = ec9Var.d();
                RectF rectF5 = am.P;
                rectF5.set(measuredWidth2 - measuredWidth3, (measuredHeight2 - measuredWidth3) - d2, measuredWidth2 + measuredWidth3, measuredHeight2 + measuredWidth3 + d2);
                canvas.save();
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), measuredWidth2, measuredHeight2);
                canvas.drawRoundRect(rectF5, measuredWidth3, measuredWidth3, paint8);
                canvas.restore();
                canvas.save();
                canvas.translate(0.0f, d2);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 12:
                if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4) {
                    l73 l73Var = (l73) this.c;
                    if (!l73Var.k) {
                        return true;
                    }
                    l73Var.d();
                    return true;
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
        switch (this.a) {
            case 12:
                return;
            default:
                super.dispatchSetPressed(z);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                o oVar = (o) this.c;
                wub m = oVar.R0.m(getContext());
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                LinearLayout linearLayout = (LinearLayout) this.b;
                obtain.offsetLocation(-linearLayout.getX(), -linearLayout.getY());
                if (oVar.R0.w() && oVar.R0.m(getContext()).onTouchEvent(obtain)) {
                    return true;
                }
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                if (motionEvent.getAction() == 0 && oVar.R0.w() && (motionEvent.getY() < linearLayout.getTop() || motionEvent.getY() > linearLayout.getBottom())) {
                    if (!oVar.R0.m(getContext()).onTouchEvent(obtain)) {
                        return true;
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 16:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 18:
                lp5 lp5Var = (lp5) ((ao2) this.c).c;
                if (lp5Var != null) {
                    return lp5Var.a(motionEvent, new d65(this, (byte) 0));
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Rect rect;
        switch (this.a) {
            case 11:
                if (view instanceof a58) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 24:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                float f = profileActivity.R1;
                if (f < 1.0f && view != profileActivity.a0 && view != profileActivity.c0 && view != profileActivity.d0) {
                    if (f <= 0.0f) {
                        return false;
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (profileActivity.R1 * 255.0f), 31);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            case 27:
                if (view == ((SecretMediaViewer) this.b).x || !super.drawChild(canvas, view, j)) {
                    return false;
                }
                return true;
            case 28:
                if (view == ((e9a) this.c).i0 && do5.b && do5.f) {
                    for (int i = 0; i < ((e9a) this.c).i0.getChildCount(); i++) {
                        View childAt = ((e9a) this.c).i0.getChildAt(i);
                        if (childAt instanceof n8a) {
                            n8a n8aVar = (n8a) childAt;
                            if (n8aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (n8aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (n8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (n8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((n8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((n8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(n8aVar.getAnimatedScale(), n8aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof i8a) || (childAt instanceof h8a) || (childAt instanceof j8a)) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    }
                    return false;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void f(float f) {
        io ioVar = (io) this.b;
        ioVar.a();
        ioVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(i2f.a(f, 0.0f, 1.0f) * 100.0f))), !jh6.a0, true);
        b81 b81Var = (b81) this.c;
        b81Var.c = f;
        b81Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                l73 l73Var = (l73) this.c;
                float f = l73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && l73Var.w) {
                    l73Var.v = f2;
                    f6a f6aVar = l73Var.c;
                    k73 k73Var = l73Var.a;
                    if (!l73Var.r) {
                        float f3 = l73Var.u;
                        int M = am.M(32.0f);
                        byte b = l73Var.z;
                        if (b == 1 || b == 2) {
                            M = am.M(24.0f);
                        }
                        float f4 = M;
                        if (k73Var.getMeasuredHeight() + f3 > (f6aVar.getMeasuredHeight() - l73Var.v) - f4) {
                            f3 = ((f6aVar.getMeasuredHeight() - l73Var.v) - k73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        k73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new g73(l73Var, (byte) 1)).setInterpolator(r63.f).start();
                    }
                }
                return super.fitSystemWindows(rect);
            default:
                return super.fitSystemWindows(rect);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 15:
                super.invalidate();
                ((so4) this.c).invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                if (((Bitmap) this.c) == null && getWidth() > 0 && getHeight() > 0) {
                    this.c = e(getWidth(), getHeight());
                    return;
                }
                return;
            case 7:
                super.onAttachedToWindow();
                ((ka2) this.b).c();
                return;
            case 11:
                super.onAttachedToWindow();
                vy2 vy2Var = (vy2) this.c;
                vy2Var.A.I();
                vy2Var.B.I();
                return;
            case 12:
                super.onAttachedToWindow();
                setTag(2131296353, (cz) this.b);
                return;
            case 24:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).x5.I();
                return;
            case 27:
                super.onAttachedToWindow();
                ((SecretMediaViewer) this.b).h.I();
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c = null;
                    return;
                }
                return;
            case 7:
                super.onDetachedFromWindow();
                ((ka2) this.b).d();
                return;
            case 11:
                super.onDetachedFromWindow();
                vy2 vy2Var = (vy2) this.c;
                vy2Var.A.K();
                vy2Var.B.K();
                return;
            case 12:
                super.onDetachedFromWindow();
                setTag(2131296353, null);
                return;
            case 24:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).x5.K();
                return;
            case 27:
                super.onDetachedFromWindow();
                ((SecretMediaViewer) this.b).h.K();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                if (((Bitmap) this.c) == null) {
                    canvas.drawColor(jwb.x0(null, jwb.d6, false));
                    return;
                }
                canvas.save();
                canvas.scale(getWidth() / ((Bitmap) this.c).getWidth(), getHeight() / ((Bitmap) this.c).getHeight());
                canvas.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                canvas.restore();
                return;
            case 11:
                ((vy2) this.b).g(canvas);
                return;
            case 22:
                b(canvas);
                q68 q68Var = (q68) this.c;
                if (q68Var.K != null && q68Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    q68Var.K.eraseColor(0);
                    q68Var.L.save();
                    q68Var.L.scale(q68Var.K.getWidth() / getMeasuredWidth(), q68Var.K.getHeight() / getMeasuredHeight());
                    b(q68Var.L);
                    q68Var.L.restore();
                    q68Var.J.d();
                    return;
                }
                return;
            case 27:
                ((SecretMediaViewer) this.b).g(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        kc1 kc1Var;
        switch (this.a) {
            case 18:
                lp5 lp5Var = (lp5) ((ao2) this.c).d;
                if (lp5Var != null) {
                    return lp5Var.a(motionEvent, new d65(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 24:
                if ((((ProfileActivity) this.c).t5 == 0.0f && (kc1Var = (kc1) this.b) != null && kc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = 0;
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                zs0 zs0Var = (zs0) this.c;
                at0 at0Var = zs0Var.d;
                if (at0Var != null) {
                    at0Var.setChromeTop(Math.max(0, zs0.b0(zs0Var).getBottom() - zs0Var.d.x.top));
                }
                ys0 ys0Var = zs0Var.e;
                if (ys0Var != null) {
                    ys0Var.b();
                    return;
                }
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                yh6 yh6Var = (yh6) ((ao2) this.c).e;
                if (yh6Var != null) {
                    yh6Var.run();
                    return;
                }
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int E = zr8.E(275.0f, i7, 2);
                kx5 kx5Var = (kx5) this.c;
                FrameLayout frameLayout = kx5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), kx5Var.r.getMeasuredHeight() + E);
                int M = am.M(139.0f) + am.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - kx5Var.e.getMeasuredWidth()) / 2;
                hy0 hy0Var = kx5Var.e;
                hy0Var.layout(measuredWidth, M, hy0Var.getMeasuredWidth() + measuredWidth, kx5Var.e.getMeasuredHeight() + M);
                mqc mqcVar = kx5Var.d;
                mqcVar.layout(0, 0, mqcVar.getMeasuredWidth(), kx5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - kx5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - kx5Var.n.getMeasuredWidth()) / 2;
                v8 v8Var = kx5Var.n;
                v8Var.layout(measuredWidth2, measuredHeight, v8Var.getMeasuredWidth() + measuredWidth2, kx5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - am.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - kx5Var.f.getMeasuredWidth()) / 2;
                TextView textView = kx5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), kx5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = am.M(4.0f);
                if (!am.R1()) {
                    i5 = am.m;
                }
                int i8 = M3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 21:
                int M4 = am.M(25.0f) + am.M(150.0f) + zr8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = am.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = am.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = am.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).V3();
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + am.m;
                    s5a s5aVar = secretMediaViewer.n;
                    s5aVar.layout(s5aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + am.m)) - am.M(10.0f);
                    xl5 xl5Var = secretMediaViewer.r;
                    xl5Var.layout(xl5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + am.m;
                    wj8 wj8Var = secretMediaViewer.Z;
                    wj8Var.layout(wj8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, am.n + i9);
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int i3 = 0;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                super.onMeasure(i, zr8.B(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(350.0f), 1073741824));
                return;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
                return;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                sw2 sw2Var = (sw2) this.c;
                if (sw2Var.L && sw2Var.K) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (am.q.y - a.getCurrentActionBarHeight()) - am.m;
                }
                int M2 = am.M(50.0f);
                if (sw2Var.w != 0) {
                    M = 0;
                } else {
                    M = am.M(30.0f) + M2;
                }
                if (!sw2Var.F && !sw2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i3 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
            case 17:
                a35 a35Var = (a35) this.c;
                ArrayList arrayList = a35Var.x2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(am.M(14.0f));
                textPaint.setTypeface(am.o());
                int M3 = am.M(14.0f);
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    M3 = gp9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i4)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - am.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a35Var.w2.getLayoutParams();
                layoutParams.width = am.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - am.M(6.0f);
                super.onMeasure(i, i2);
                return;
            case 23:
                super.onMeasure(i, zr8.B(2.0f, ((os8) this.c).p1, 1073741824));
                return;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                wj8 wj8Var = secretMediaViewer.Z;
                if (wj8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - am.m;
                    if (secretMediaViewer.T.getVisibility() == 0) {
                        i3 = secretMediaViewer.T.getMeasuredHeight();
                    }
                    wj8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i3, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(am.n, 1073741824));
                    return;
                }
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c = null;
                }
                if (i > 0 && i2 > 0) {
                    this.c = e(i, i2);
                    return;
                }
                return;
            case 16:
                super.onSizeChanged(i, i2, i3, i4);
                q65 q65Var = (q65) this.c;
                q65Var.setBounds(0, 0, i, i2);
                q65Var.c(0, am.M(24.0f) + getPaddingBottom());
                return;
            case 22:
                q68 q68Var = (q68) this.c;
                r45 r45Var = q68Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    q68Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    q68Var.L = new Canvas(q68Var.K);
                    r45Var.b(q68Var.K);
                    r45Var.c(i, i2);
                    return;
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f6a.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 4:
                super.onViewAdded(view);
                if (view instanceof at0) {
                    view.setOutlineProvider(new lm0(this, (byte) 1));
                    view.setClipToOutline(true);
                    return;
                }
                return;
            default:
                super.onViewAdded(view);
                return;
        }
    }

    @Override
    public final void setBackgroundColor(int i) {
        switch (this.a) {
            case 22:
                ((Paint) this.b).setColor(i);
                return;
            default:
                super.setBackgroundColor(i);
                return;
        }
    }

    @Override
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 15:
                super.setTranslationX(f);
                ((so4) this.c).invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 15:
                super.setTranslationY(f);
                ((so4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public f6a(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public f6a(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public f6a(yc2 yc2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = yc2Var;
        this.b = new RectF();
    }

    public f6a(l73 l73Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = l73Var;
        this.b = new cz(this, (byte) 8);
    }

    public f6a(ai1 ai1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = ai1Var;
        this.b = new Paint(1);
    }

    public f6a(np0 np0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = np0Var;
        this.b = new Paint(1);
    }

    public f6a(oa2 oa2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = oa2Var;
        this.b = new ka2(this, this);
    }

    public f6a(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = jwb.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        am.i(colorMatrix, o ? 0.04f : 0.25f);
        am.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public f6a(Activity activity, rrc rrcVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = rrcVar;
        rrcVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        ah4.u(15.0f, 2131742825, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(am.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(jh6.M0(2131742826, null));
        addView(textView, b1f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, b1f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public f6a(ao2 ao2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = ao2Var;
        this.b = new x5c(this, context);
        setClickable(true);
    }

    public f6a(q68 q68Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = q68Var;
        this.b = new Paint();
    }

    public f6a(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    public f6a(zs0 zs0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = zs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public f6a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public f6a(e9a e9aVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = e9aVar;
        this.b = new Rect();
    }

    public f6a(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public f6a(mg2 mg2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = mg2Var;
        this.b = new Paint();
    }

    public f6a(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        ah4.u(16.0f, 2131744914, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, b1f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public f6a(vy2 vy2Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = vy2Var;
        this.b = vy2Var;
        setWillNotDraw(false);
    }

    public f6a(ec9 ec9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = ec9Var;
        this.b = new Paint(1);
    }
}
