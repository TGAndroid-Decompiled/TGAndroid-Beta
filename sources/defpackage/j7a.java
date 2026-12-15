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
public final class j7a extends FrameLayout {
    public static final int[] d = {120, 76, 168, 96, 140, 76, 190, 110};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final byte a;
    public Object b;
    public Object c;

    public j7a(Context context, rxb rxbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new g75(8);
                this.b = rxbVar;
                return;
            default:
                LinearLayout i = ms9.i(context, 1);
                jo joVar = new jo(context, false, false, false);
                this.b = joVar;
                int i2 = vxb.A6;
                xyb.U(joVar, i2, rxbVar);
                joVar.setTextSize(bm.M(17.0f));
                joVar.setTypeface(bm.o());
                i.addView(joVar, x2f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                xyb.X(textView, i2, rxbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                i.addView(textView, x2f.r(-2, -2, 1));
                addView(i, x2f.e(-2, -2, 17));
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
        canvas.drawColor(vxb.v0(null, vxb.ye, false));
        Drawable q0 = vxb.q0();
        if (q0 != null) {
            try {
                if ((q0 instanceof BitmapDrawable) && ((BitmapDrawable) q0).getTileModeX() != Shader.TileMode.REPEAT && q0.getIntrinsicWidth() > 0 && q0.getIntrinsicHeight() > 0) {
                    float max3 = Math.max(f / q0.getIntrinsicWidth(), f2 / q0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(q0.getIntrinsicWidth() * max3);
                    int ceil2 = (int) Math.ceil(q0.getIntrinsicHeight() * max3);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    q0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                } else {
                    q0.setBounds(0, 0, i, i2);
                }
                q0.draw(canvas);
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(vxb.v0(null, vxb.la, false));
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
        q78 q78Var = (q78) this.c;
        Drawable drawable = q78Var.a;
        if (drawable != null) {
            if (!(drawable instanceof un7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, q78Var.H);
                float max2 = Math.max(getMeasuredWidth() / q78Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / q78Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(q78Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(q78Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                q78Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                q78Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                q78Var.a.draw(canvas);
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
        rxb rxbVar;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r12;
        tv9 tv9Var;
        float f4;
        int o;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = vxb.U6;
                rxbVar = ((e) ((np0) this.c).d).resourceProvider;
                paint.setColor(vxb.u0(i, rxbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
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
                Paint paint2 = (Paint) this.b;
                paint2.setColor(vxb.u0(vxb.U6, ((di1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                return;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                dd2 dd2Var = (dd2) this.c;
                int measuredWidth = dd2Var.getMeasuredWidth();
                int i2 = dd2Var.f;
                float x = dd2Var.getX();
                float f5 = dd2Var.e;
                uha uhaVar = dd2Var.d;
                uhaVar.c(measuredWidth, i2, x, f5);
                canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), uhaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(vxb.u0(vxb.X6, ((vg2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                return;
            case 13:
                super.dispatchDraw(canvas);
                float M = bm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, bm.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(ds1.h(4.0f, i3, M), height, bm.O(1.35f), (Paint) this.c);
                }
                return;
            case 14:
                a54 a54Var = (a54) this.c;
                if (!a54Var.H.v0 && a54Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, bm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (a54Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, bm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 16:
                g75 g75Var = (g75) this.c;
                g75Var.b(vxb.p1(0.65f, vxb.u0(vxb.X5, (rxb) this.b)));
                g75Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                od5 od5Var = (od5) this.c;
                sd0 sd0Var = od5Var.K;
                TextView textView = od5Var.L;
                float f6 = od5Var.P;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    sd0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - f73.f.getInterpolation(f6);
                    float left = (od5Var.Q - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((od5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    sd0Var.setTranslationX(left);
                    textView.setTranslationX(-((od5Var.R - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 23:
                rt8 rt8Var = (rt8) this.b;
                rt8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, bm.M(2.0f), getMeasuredWidth(), bm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = rt8Var.f;
                paint5.setAlpha(((ot8) this.c).A1);
                canvas.drawRoundRect(rectF2, bm.M(24.0f) - 1, bm.M(24.0f) - 1, paint5);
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
                    f2 = 28.0f;
                    r12 = 0;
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
                    f2 = 28.0f;
                    f3 = 24.0f;
                    r12 = 0;
                }
                if (profileActivity.v5 && profileActivity.Q6 != f && profileActivity.t5 != 1.0f) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M2 = bm.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (bm.M(f2) - profileActivity.u5)) - M2) - profileActivity.v2();
                    profileActivity.x5.i0(x2, measuredHeight - (M2 / 2.0f), M2, M2);
                    profileActivity.x5.setAlpha(profileActivity.Q6);
                    canvas.save();
                    float f7 = profileActivity.Q6;
                    canvas.scale(f7, f7, profileActivity.x5.r(), profileActivity.x5.s());
                    profileActivity.x5.h(canvas, null);
                    canvas.restore();
                    int i4 = (profileActivity.t5 > f ? 1 : (profileActivity.t5 == f ? 0 : -1));
                    nc1 nc1Var = (nc1) this.b;
                    if (i4 == 0) {
                        if (nc1Var == null) {
                            nc1 nc1Var2 = new nc1(this);
                            this.b = nc1Var2;
                            nc1Var2.h = new dl8(this, (byte) 22);
                        }
                        float M3 = (1.0f - profileActivity.t5) * bm.M(f2);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.T != null) {
                            f4 = profileActivity.T.getVisibilityFactor() * (bm.M(f3) + textWidth + bm.M(4.0f));
                        } else {
                            f4 = f;
                        }
                        RectF rectF3 = bm.P;
                        rectF3.set(x2 - bm.M(4.0f), measuredHeight - bm.M(14.0f), x2 + Math.max(textWidth, f4) + M3 + bm.M(4.0f), measuredHeight + bm.M(14.0f));
                        nc1 nc1Var3 = (nc1) this.b;
                        nc1Var3.i = r12;
                        nc1Var3.c = r12;
                        nc1Var3.a(rectF3);
                        nc1 nc1Var4 = (nc1) this.b;
                        nc1Var4.n = z;
                        int o2 = hp2.o(-1, 50);
                        nc1Var4.g.setColor((int) r12);
                        tv9 tv9Var2 = nc1Var4.e;
                        if (tv9Var2 != null) {
                            vxb.F1(tv9Var2, o2, z);
                        }
                        nc1 nc1Var5 = (nc1) this.b;
                        nc1Var5.c(canvas, nc1Var5.g);
                        tv9 tv9Var3 = nc1Var5.e;
                        if (tv9Var3 != null) {
                            tv9Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (nc1Var != null && (tv9Var = nc1Var.e) != null) {
                        tv9Var.setState(StateSet.NOTHING);
                        tv9Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                ktc ktcVar = (ktc) this.b;
                ktcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, bm.M(28.0f), bm.M(28.0f), ktcVar.b());
                super.dispatchDraw(canvas);
                return;
            case 26:
                Paint paint6 = (Paint) this.b;
                gd9 gd9Var = (gd9) this.c;
                rxb rxbVar2 = gd9Var.l0;
                byte b = gd9Var.N0;
                if (b != 1 && b != 2 && b != 4) {
                    o = hp2.f(0.7f, vxb.u0(vxb.z8, rxbVar2), vxb.u0(vxb.b5, rxbVar2));
                } else {
                    o = hp2.o(-1, 30);
                }
                paint6.setColor(o);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - bm.O(6.0f)) / 2.0f;
                float d2 = gd9Var.d();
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
                    z73 z73Var = (z73) this.c;
                    if (!z73Var.k) {
                        return true;
                    }
                    z73Var.d();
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
                jwb m = oVar.R0.m(getContext());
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
                gq5 gq5Var = (gq5) ((mo2) this.c).c;
                if (gq5Var != null) {
                    return gq5Var.a(motionEvent, new t65(this, (byte) 0));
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
                if (view instanceof b68) {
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
                if (view == ((jaa) this.c).i0 && yo5.b && yo5.f) {
                    for (int i = 0; i < ((jaa) this.c).i0.getChildCount(); i++) {
                        View childAt = ((jaa) this.c).i0.getChildAt(i);
                        if (childAt instanceof r9a) {
                            r9a r9aVar = (r9a) childAt;
                            if (r9aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (r9aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (r9aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (r9aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((r9aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((r9aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(r9aVar.getAnimatedScale(), r9aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof m9a) || (childAt instanceof l9a) || (childAt instanceof n9a)) {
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
        joVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(c4f.a(f, 0.0f, 1.0f) * 100.0f))), !fi6.a0, true);
        e81 e81Var = (e81) this.c;
        e81Var.c = f;
        e81Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                z73 z73Var = (z73) this.c;
                float f = z73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && z73Var.w) {
                    z73Var.v = f2;
                    j7a j7aVar = z73Var.c;
                    y73 y73Var = z73Var.a;
                    if (!z73Var.r) {
                        float f3 = z73Var.u;
                        int M = bm.M(32.0f);
                        byte b = z73Var.z;
                        if (b == 1 || b == 2) {
                            M = bm.M(24.0f);
                        }
                        float f4 = M;
                        if (y73Var.getMeasuredHeight() + f3 > (j7aVar.getMeasuredHeight() - z73Var.v) - f4) {
                            f3 = ((j7aVar.getMeasuredHeight() - z73Var.v) - y73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        y73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new u73(z73Var, (byte) 1)).setInterpolator(f73.f).start();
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
                ((gp4) this.c).invalidate();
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
                ((na2) this.b).c();
                return;
            case 11:
                super.onAttachedToWindow();
                iz2 iz2Var = (iz2) this.c;
                iz2Var.A.I();
                iz2Var.B.I();
                return;
            case 12:
                super.onAttachedToWindow();
                setTag(2131296353, (dz) this.b);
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
                ((na2) this.b).d();
                return;
            case 11:
                super.onDetachedFromWindow();
                iz2 iz2Var = (iz2) this.c;
                iz2Var.A.K();
                iz2Var.B.K();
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
                    canvas.drawColor(vxb.v0(null, vxb.X5, false));
                    return;
                }
                canvas.save();
                canvas.scale(getWidth() / ((Bitmap) this.c).getWidth(), getHeight() / ((Bitmap) this.c).getHeight());
                canvas.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                canvas.restore();
                return;
            case 11:
                ((iz2) this.b).g(canvas);
                return;
            case 22:
                b(canvas);
                q78 q78Var = (q78) this.c;
                if (q78Var.K != null && q78Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    q78Var.K.eraseColor(0);
                    q78Var.L.save();
                    q78Var.L.scale(q78Var.K.getWidth() / getMeasuredWidth(), q78Var.K.getHeight() / getMeasuredHeight());
                    b(q78Var.L);
                    q78Var.L.restore();
                    q78Var.J.d();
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
        nc1 nc1Var;
        switch (this.a) {
            case 18:
                gq5 gq5Var = (gq5) ((mo2) this.c).d;
                if (gq5Var != null) {
                    return gq5Var.a(motionEvent, new t65(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 24:
                if ((((ProfileActivity) this.c).t5 == 0.0f && (nc1Var = (nc1) this.b) != null && nc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
                ui6 ui6Var = (ui6) ((mo2) this.c).e;
                if (ui6Var != null) {
                    ui6Var.run();
                    return;
                }
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int E = zs8.E(275.0f, i7, 2);
                gy5 gy5Var = (gy5) this.c;
                FrameLayout frameLayout = gy5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), gy5Var.r.getMeasuredHeight() + E);
                int M = bm.M(139.0f) + bm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - gy5Var.e.getMeasuredWidth()) / 2;
                hy0 hy0Var = gy5Var.e;
                hy0Var.layout(measuredWidth, M, hy0Var.getMeasuredWidth() + measuredWidth, gy5Var.e.getMeasuredHeight() + M);
                fsc fscVar = gy5Var.d;
                fscVar.layout(0, 0, fscVar.getMeasuredWidth(), gy5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - gy5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - gy5Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = gy5Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, gy5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - bm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - gy5Var.f.getMeasuredWidth()) / 2;
                TextView textView = gy5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), gy5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = bm.M(4.0f);
                if (!bm.R1()) {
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
                int M4 = bm.M(25.0f) + bm.M(150.0f) + zs8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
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
                ((ProfileActivity) this.c).V3();
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m;
                    w6a w6aVar = secretMediaViewer.n;
                    w6aVar.layout(w6aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m)) - bm.M(10.0f);
                    sm5 sm5Var = secretMediaViewer.r;
                    sm5Var.layout(sm5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
                    wk8 wk8Var = secretMediaViewer.Z;
                    wk8Var.layout(wk8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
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
                fx2 fx2Var = (fx2) this.c;
                if (fx2Var.L && fx2Var.K) {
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
                if (fx2Var.w != 0) {
                    M = 0;
                } else {
                    M = bm.M(30.0f) + M2;
                }
                if (!fx2Var.F && !fx2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i3 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
            case 17:
                n35 n35Var = (n35) this.c;
                ArrayList arrayList = n35Var.x2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(bm.M(14.0f));
                textPaint.setTypeface(bm.o());
                int M3 = bm.M(14.0f);
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    M3 = ms9.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i4)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - bm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n35Var.w2.getLayoutParams();
                layoutParams.width = bm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - bm.M(6.0f);
                super.onMeasure(i, i2);
                return;
            case 23:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(2.0f) + ((ot8) this.c).p1, 1073741824));
                return;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                wk8 wk8Var = secretMediaViewer.Z;
                if (wk8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - bm.m;
                    if (secretMediaViewer.T.getVisibility() == 0) {
                        i3 = secretMediaViewer.T.getMeasuredHeight();
                    }
                    wk8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i3, 1073741824));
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
                g75 g75Var = (g75) this.c;
                g75Var.setBounds(0, 0, i, i2);
                g75Var.c(0, bm.M(24.0f) + getPaddingBottom());
                return;
            case 22:
                q78 q78Var = (q78) this.c;
                f55 f55Var = q78Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    q78Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    q78Var.L = new Canvas(q78Var.K);
                    f55Var.c(q78Var.K);
                    f55Var.h = i;
                    f55Var.n = i2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j7a.onTouchEvent(android.view.MotionEvent):boolean");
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
                ((gp4) this.c).invalidate();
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
                ((gp4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public j7a(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public j7a(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public j7a(dd2 dd2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = dd2Var;
        this.b = new RectF();
    }

    public j7a(z73 z73Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = z73Var;
        this.b = new dz(this, (byte) 8);
    }

    public j7a(di1 di1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = di1Var;
        this.b = new Paint(1);
    }

    public j7a(np0 np0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = np0Var;
        this.b = new Paint(1);
    }

    public j7a(ra2 ra2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = ra2Var;
        this.b = new na2(this, this);
    }

    public j7a(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = vxb.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, o ? 0.04f : 0.25f);
        bm.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public j7a(Activity activity, ktc ktcVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = ktcVar;
        ktcVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        go4.u(15.0f, 2131742808, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(bm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(fi6.M0(2131742809, null));
        addView(textView, x2f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, x2f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public j7a(mo2 mo2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = mo2Var;
        this.b = new q7c(this, context);
        setClickable(true);
    }

    public j7a(q78 q78Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = q78Var;
        this.b = new Paint();
    }

    public j7a(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    public j7a(zs0 zs0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = zs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public j7a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public j7a(jaa jaaVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = jaaVar;
        this.b = new Rect();
    }

    public j7a(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public j7a(vg2 vg2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = vg2Var;
        this.b = new Paint();
    }

    public j7a(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        go4.u(16.0f, 2131744898, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, x2f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public j7a(iz2 iz2Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = iz2Var;
        this.b = iz2Var;
        setWillNotDraw(false);
    }

    public j7a(gd9 gd9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = gd9Var;
        this.b = new Paint(1);
    }
}
