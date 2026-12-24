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
public final class k9a extends FrameLayout {
    public static final int[] d = {120, 76, 168, 96, 140, 76, 190, 110};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final byte a;
    public Object b;
    public Object c;

    public k9a(Context context, k0c k0cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new t75(8);
                this.b = k0cVar;
                return;
            default:
                LinearLayout i = nu9.i(context, 1);
                jo joVar = new jo(context, false, false, false);
                this.b = joVar;
                int i2 = p0c.A6;
                r1c.U(joVar, i2, k0cVar);
                joVar.setTextSize(bm.M(17.0f));
                joVar.setTypeface(bm.o());
                i.addView(joVar, n6f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                r1c.X(textView, i2, k0cVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                i.addView(textView, n6f.r(-2, -2, 1));
                addView(i, n6f.e(-2, -2, 17));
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
        canvas.drawColor(p0c.v0(null, p0c.ye, false));
        Drawable r0 = p0c.r0();
        if (r0 != null) {
            try {
                if ((r0 instanceof BitmapDrawable) && ((BitmapDrawable) r0).getTileModeX() != Shader.TileMode.REPEAT && r0.getIntrinsicWidth() > 0 && r0.getIntrinsicHeight() > 0) {
                    float max3 = Math.max(f / r0.getIntrinsicWidth(), f2 / r0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(r0.getIntrinsicWidth() * max3);
                    int ceil2 = (int) Math.ceil(r0.getIntrinsicHeight() * max3);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    r0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                } else {
                    r0.setBounds(0, 0, i, i2);
                }
                r0.draw(canvas);
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(p0c.v0(null, p0c.la, false));
        RectF rectF = new RectF();
        float M = bm.M(16.0f);
        float M2 = (i2 - bm.n) - bm.M(64.0f);
        float M3 = bm.M(56.0f) + bm.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = bm.M(d[i5]);
            rectF.set(bm.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + bm.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + bm.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        n98 n98Var = (n98) this.c;
        Drawable drawable = n98Var.a;
        if (drawable != null) {
            if (!(drawable instanceof cp7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, n98Var.H);
                float max2 = Math.max(getMeasuredWidth() / n98Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / n98Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(n98Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(n98Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                n98Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                n98Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                n98Var.a.draw(canvas);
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
        k0c k0cVar;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z;
        ?? r12;
        tx9 tx9Var;
        float f5;
        int i;
        int p;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i2 = p0c.U6;
                k0cVar = ((e) ((lp0) this.c).d).resourceProvider;
                paint.setColor(p0c.u0(i2, k0cVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                return;
            case 4:
                vs0 vs0Var = (vs0) this.c;
                if (vs0Var.s != null && vs0Var.w) {
                    canvas.drawColor(Color.argb((int) (vs0Var.x * 56.0f), 0, 0, 0));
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
                Paint paint2 = (Paint) this.b;
                paint2.setColor(p0c.u0(p0c.U6, ((ai1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                return;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                cd2 cd2Var = (cd2) this.c;
                int measuredWidth = cd2Var.getMeasuredWidth();
                int i3 = cd2Var.f;
                float x = cd2Var.getX();
                float f6 = cd2Var.e;
                wja wjaVar = cd2Var.d;
                wjaVar.c(measuredWidth, i3, x, f6);
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), wjaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(p0c.u0(p0c.X6, ((vg2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                return;
            case 13:
                super.dispatchDraw(canvas);
                float M = bm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, bm.O(9.2f), (Paint) this.b);
                for (int i4 = -1; i4 <= 1; i4++) {
                    canvas.drawCircle(xr1.h(4.0f, i4, M), height, bm.O(1.35f), (Paint) this.c);
                }
                return;
            case 14:
                b54 b54Var = (b54) this.c;
                if (!b54Var.H.v0 && b54Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, bm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (b54Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, bm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 16:
                t75 t75Var = (t75) this.c;
                t75Var.b(p0c.p1(0.65f, p0c.u0(p0c.X5, (k0c) this.b)));
                t75Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                de5 de5Var = (de5) this.c;
                sd0 sd0Var = de5Var.K;
                TextView textView = de5Var.L;
                float f7 = de5Var.P;
                if (f7 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    sd0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - a73.f.getInterpolation(f7);
                    float left = (de5Var.Q - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((de5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    sd0Var.setTranslationX(left);
                    textView.setTranslationX(-((de5Var.R - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 23:
                ov8 ov8Var = (ov8) this.b;
                ov8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, bm.M(2.0f), getMeasuredWidth(), bm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = ov8Var.f;
                paint5.setAlpha(((lv8) this.c).A1);
                canvas.drawRoundRect(rectF2, bm.M(24.0f) - 1, bm.M(24.0f) - 1, paint5);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 24:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.a5 != null) {
                    canvas.save();
                    float x2 = profileActivity.r.getX() + profileActivity.b5;
                    float v2 = ProfileActivity.v2(profileActivity.r) + profileActivity.r.getY();
                    View view = profileActivity.a5;
                    if (view instanceof xxa) {
                        i = ((xxa) view).getTextOffsetY();
                    } else {
                        i = 0;
                    }
                    canvas.translate(x2, v2 - i);
                    f3 = 28.0f;
                    r12 = 0;
                    f2 = 255.0f;
                    f = 0.0f;
                    z = true;
                    f4 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.a5.getMeasuredWidth(), profileActivity.a5.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * 255.0f), 31);
                    profileActivity.a5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    f = 0.0f;
                    f2 = 255.0f;
                    f3 = 28.0f;
                    f4 = 24.0f;
                    z = true;
                    r12 = 0;
                }
                xxa xxaVar = profileActivity.c5;
                if (xxaVar != null && xxaVar.getPaint().getTextSize() > f) {
                    float textSize = (profileActivity.f.getPaint().getTextSize() * profileActivity.f.getScaleX()) / profileActivity.c5.getPaint().getTextSize();
                    canvas.save();
                    canvas.translate(((profileActivity.f.getScaleX() * profileActivity.f.getPaddingLeft()) + profileActivity.f.getX()) - (profileActivity.c5.getPaddingLeft() * textSize), ((profileActivity.f.getScaleY() * profileActivity.f.getTextOffsetY()) + profileActivity.f.getY()) - (profileActivity.c5.getTextOffsetY() * textSize));
                    canvas.scale(textSize, textSize);
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.c5.getMeasuredWidth(), profileActivity.c5.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * f2), 31);
                    profileActivity.c5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                }
                if (profileActivity.w5 && profileActivity.E6 != f && profileActivity.u5 != 1.0f) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M2 = bm.M(22.0f);
                    float x3 = ((profileActivity.r.getX() + (bm.M(f3) - profileActivity.v5)) - M2) - profileActivity.t2();
                    profileActivity.y5.g0(x3, measuredHeight - (M2 / 2.0f), M2, M2);
                    profileActivity.y5.setAlpha(profileActivity.E6);
                    canvas.save();
                    float f8 = profileActivity.E6;
                    canvas.scale(f8, f8, profileActivity.y5.q(), profileActivity.y5.r());
                    profileActivity.y5.g(canvas);
                    canvas.restore();
                    int i5 = (profileActivity.u5 > f ? 1 : (profileActivity.u5 == f ? 0 : -1));
                    kc1 kc1Var = (kc1) this.b;
                    if (i5 == 0) {
                        if (kc1Var == null) {
                            kc1 kc1Var2 = new kc1(this);
                            this.b = kc1Var2;
                            kc1Var2.h = new zm8(this, (byte) 21);
                        }
                        float M3 = (1.0f - profileActivity.u5) * bm.M(f3);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.T != null) {
                            f5 = profileActivity.T.getVisibilityFactor() * (bm.M(f4) + textWidth + bm.M(4.0f));
                        } else {
                            f5 = f;
                        }
                        RectF rectF3 = bm.P;
                        rectF3.set(x3 - bm.M(4.0f), measuredHeight - bm.M(14.0f), x3 + Math.max(textWidth, f5) + M3 + bm.M(4.0f), measuredHeight + bm.M(14.0f));
                        kc1 kc1Var3 = (kc1) this.b;
                        kc1Var3.i = r12;
                        kc1Var3.c = r12;
                        kc1Var3.a(rectF3);
                        kc1 kc1Var4 = (kc1) this.b;
                        kc1Var4.n = z;
                        int p2 = fp2.p(-1, 50);
                        kc1Var4.g.setColor((int) r12);
                        tx9 tx9Var2 = kc1Var4.e;
                        if (tx9Var2 != null) {
                            p0c.F1(tx9Var2, p2, z);
                        }
                        kc1 kc1Var5 = (kc1) this.b;
                        kc1Var5.c(canvas, kc1Var5.g);
                        tx9 tx9Var3 = kc1Var5.e;
                        if (tx9Var3 != null) {
                            tx9Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (kc1Var != null && (tx9Var = kc1Var.e) != null) {
                        tx9Var.setState(StateSet.NOTHING);
                        tx9Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                dxc dxcVar = (dxc) this.b;
                dxcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, bm.M(28.0f), bm.M(28.0f), dxcVar.b());
                super.dispatchDraw(canvas);
                return;
            case 26:
                Paint paint6 = (Paint) this.b;
                hf9 hf9Var = (hf9) this.c;
                k0c k0cVar2 = hf9Var.l0;
                byte b = hf9Var.N0;
                if (b != 1 && b != 2 && b != 4) {
                    p = fp2.f(0.7f, p0c.u0(p0c.z8, k0cVar2), p0c.u0(p0c.b5, k0cVar2));
                } else {
                    p = fp2.p(-1, 30);
                }
                paint6.setColor(p);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - bm.O(6.0f)) / 2.0f;
                float d2 = hf9Var.d();
                RectF rectF5 = bm.P;
                rectF5.set(measuredWidth2 - measuredWidth3, (measuredHeight2 - measuredWidth3) - d2, measuredWidth2 + measuredWidth3, measuredHeight2 + measuredWidth3 + d2);
                canvas.save();
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), measuredWidth2, measuredHeight2);
                canvas.drawRoundRect(rectF5, measuredWidth3, measuredWidth3, paint6);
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
                    u73 u73Var = (u73) this.c;
                    if (!u73Var.k) {
                        return true;
                    }
                    u73Var.d();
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
                bzb m = oVar.R0.m(getContext());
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
                wq5 wq5Var = (wq5) ((ko2) this.c).c;
                if (wq5Var != null) {
                    return wq5Var.a(motionEvent, new g75(this, (byte) 0));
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
                if (view instanceof y78) {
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
                if (view == ((jca) this.c).i0 && op5.b && op5.f) {
                    for (int i = 0; i < ((jca) this.c).i0.getChildCount(); i++) {
                        View childAt = ((jca) this.c).i0.getChildAt(i);
                        if (childAt instanceof sba) {
                            sba sbaVar = (sba) childAt;
                            if (sbaVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (sbaVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (sbaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (sbaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((sbaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((sbaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(sbaVar.getAnimatedScale(), sbaVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof nba) || (childAt instanceof mba) || (childAt instanceof oba)) {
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
        jo joVar = (jo) this.b;
        joVar.a();
        joVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(t7f.a(f, 0.0f, 1.0f) * 100.0f))), !wi6.a0, true);
        b81 b81Var = (b81) this.c;
        b81Var.c = f;
        b81Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                u73 u73Var = (u73) this.c;
                float f = u73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && u73Var.w) {
                    u73Var.v = f2;
                    k9a k9aVar = u73Var.c;
                    t73 t73Var = u73Var.a;
                    if (!u73Var.r) {
                        float f3 = u73Var.u;
                        int M = bm.M(32.0f);
                        byte b = u73Var.z;
                        if (b == 1 || b == 2) {
                            M = bm.M(24.0f);
                        }
                        float f4 = M;
                        if (t73Var.getMeasuredHeight() + f3 > (k9aVar.getMeasuredHeight() - u73Var.v) - f4) {
                            f3 = ((k9aVar.getMeasuredHeight() - u73Var.v) - t73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        t73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new p73(u73Var, (byte) 1)).setInterpolator(a73.f).start();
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
                ((hp4) this.c).invalidate();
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
                ((ma2) this.b).c();
                return;
            case 11:
                super.onAttachedToWindow();
                fz2 fz2Var = (fz2) this.c;
                fz2Var.A.H();
                fz2Var.B.H();
                return;
            case 12:
                super.onAttachedToWindow();
                setTag(2131296353, (dz) this.b);
                return;
            case 24:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).y5.H();
                return;
            case 27:
                super.onAttachedToWindow();
                ((SecretMediaViewer) this.b).h.H();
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
                ((ma2) this.b).d();
                return;
            case 11:
                super.onDetachedFromWindow();
                fz2 fz2Var = (fz2) this.c;
                fz2Var.A.J();
                fz2Var.B.J();
                return;
            case 12:
                super.onDetachedFromWindow();
                setTag(2131296353, null);
                return;
            case 24:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).y5.J();
                return;
            case 27:
                super.onDetachedFromWindow();
                ((SecretMediaViewer) this.b).h.J();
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
                    canvas.drawColor(p0c.v0(null, p0c.X5, false));
                    return;
                }
                canvas.save();
                canvas.scale(getWidth() / ((Bitmap) this.c).getWidth(), getHeight() / ((Bitmap) this.c).getHeight());
                canvas.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                canvas.restore();
                return;
            case 11:
                ((fz2) this.b).g(canvas);
                return;
            case 22:
                b(canvas);
                n98 n98Var = (n98) this.c;
                if (n98Var.K != null && n98Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    n98Var.K.eraseColor(0);
                    n98Var.L.save();
                    n98Var.L.scale(n98Var.K.getWidth() / getMeasuredWidth(), n98Var.K.getHeight() / getMeasuredHeight());
                    b(n98Var.L);
                    n98Var.L.restore();
                    n98Var.J.d();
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
                wq5 wq5Var = (wq5) ((ko2) this.c).d;
                if (wq5Var != null) {
                    return wq5Var.a(motionEvent, new g75(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 24:
                if ((((ProfileActivity) this.c).u5 == 0.0f && (kc1Var = (kc1) this.b) != null && kc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
                vs0 vs0Var = (vs0) this.c;
                ws0 ws0Var = vs0Var.d;
                if (ws0Var != null) {
                    ws0Var.setChromeTop(Math.max(0, vs0.a0(vs0Var).getBottom() - vs0Var.d.x.top));
                }
                us0 us0Var = vs0Var.e;
                if (us0Var != null) {
                    us0Var.b();
                    return;
                }
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                lj6 lj6Var = (lj6) ((ko2) this.c).e;
                if (lj6Var != null) {
                    lj6Var.run();
                    return;
                }
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int E = vu8.E(275.0f, i7, 2);
                wy5 wy5Var = (wy5) this.c;
                FrameLayout frameLayout = wy5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), wy5Var.r.getMeasuredHeight() + E);
                int M = bm.M(139.0f) + bm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - wy5Var.e.getMeasuredWidth()) / 2;
                dy0 dy0Var = wy5Var.e;
                dy0Var.layout(measuredWidth, M, dy0Var.getMeasuredWidth() + measuredWidth, wy5Var.e.getMeasuredHeight() + M);
                yvc yvcVar = wy5Var.d;
                yvcVar.layout(0, 0, yvcVar.getMeasuredWidth(), wy5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - wy5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - wy5Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = wy5Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, wy5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - bm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - wy5Var.f.getMeasuredWidth()) / 2;
                TextView textView = wy5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), wy5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = bm.M(4.0f);
                if (!bm.S1()) {
                    i5 = bm.m;
                }
                int i8 = M3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 21:
                int M4 = bm.M(25.0f) + bm.M(150.0f) + vu8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = bm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = bm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = bm.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).X3();
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m;
                    x8a x8aVar = secretMediaViewer.n;
                    x8aVar.layout(x8aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m)) - bm.M(10.0f);
                    in5 in5Var = secretMediaViewer.r;
                    in5Var.layout(in5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
                    tm8 tm8Var = secretMediaViewer.Z;
                    tm8Var.layout(tm8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, bm.n + i9);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(350.0f), 1073741824));
                return;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                return;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                cx2 cx2Var = (cx2) this.c;
                if (cx2Var.L && cx2Var.K) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
                }
                int M2 = bm.M(50.0f);
                if (cx2Var.w != 0) {
                    M = 0;
                } else {
                    M = bm.M(30.0f) + M2;
                }
                if (!cx2Var.F && !cx2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i3 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
            case 17:
                a45 a45Var = (a45) this.c;
                ArrayList arrayList = a45Var.x2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(bm.M(14.0f));
                textPaint.setTypeface(bm.o());
                int M3 = bm.M(14.0f);
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    M3 = nu9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i4)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - bm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a45Var.w2.getLayoutParams();
                layoutParams.width = bm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - bm.M(6.0f);
                super.onMeasure(i, i2);
                return;
            case 23:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(2.0f) + ((lv8) this.c).p1, 1073741824));
                return;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                tm8 tm8Var = secretMediaViewer.Z;
                if (tm8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - bm.m;
                    if (secretMediaViewer.T.getVisibility() == 0) {
                        i3 = secretMediaViewer.T.getMeasuredHeight();
                    }
                    tm8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i3, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.n, 1073741824));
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
                t75 t75Var = (t75) this.c;
                t75Var.setBounds(0, 0, i, i2);
                t75Var.c(0, bm.M(24.0f) + getPaddingBottom());
                return;
            case 22:
                n98 n98Var = (n98) this.c;
                t55 t55Var = n98Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    n98Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    n98Var.L = new Canvas(n98Var.K);
                    t55Var.b(n98Var.K);
                    t55Var.h = i;
                    t55Var.n = i2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9a.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 4:
                super.onViewAdded(view);
                if (view instanceof ws0) {
                    view.setOutlineProvider(new km0(this, (byte) 1));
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
                ((hp4) this.c).invalidate();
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
                ((hp4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public k9a(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public k9a(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public k9a(cd2 cd2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = cd2Var;
        this.b = new RectF();
    }

    public k9a(u73 u73Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = u73Var;
        this.b = new dz(this, (byte) 9);
    }

    public k9a(ai1 ai1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = ai1Var;
        this.b = new Paint(1);
    }

    public k9a(lp0 lp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = lp0Var;
        this.b = new Paint(1);
    }

    public k9a(qa2 qa2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = qa2Var;
        this.b = new ma2(this, this);
    }

    public k9a(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = p0c.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, o ? 0.04f : 0.25f);
        bm.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public k9a(Activity activity, dxc dxcVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = dxcVar;
        dxcVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        ho4.u(15.0f, 2131742727, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(bm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(wi6.M0(2131742728, null));
        addView(textView, n6f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, n6f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public k9a(ko2 ko2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = ko2Var;
        this.b = new gt2(this, context);
        setClickable(true);
    }

    public k9a(n98 n98Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = n98Var;
        this.b = new Paint();
    }

    public k9a(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    public k9a(vs0 vs0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = vs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public k9a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public k9a(jca jcaVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = jcaVar;
        this.b = new Rect();
    }

    public k9a(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public k9a(vg2 vg2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = vg2Var;
        this.b = new Paint();
    }

    public k9a(fz2 fz2Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = fz2Var;
        this.b = fz2Var;
        setWillNotDraw(false);
    }

    public k9a(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        ho4.u(16.0f, 2131744819, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, n6f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public k9a(hf9 hf9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = hf9Var;
        this.b = new Paint(1);
    }
}
