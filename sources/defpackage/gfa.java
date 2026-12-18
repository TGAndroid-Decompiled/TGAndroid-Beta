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
public final class gfa extends FrameLayout {
    public static final int[] d = {120, 76, 168, 96, 140, 76, 190, 110};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final byte a;
    public Object b;
    public Object c;

    public gfa(Context context, f6c f6cVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 16:
                super(context);
                this.c = new zb5(8);
                this.b = f6cVar;
                return;
            default:
                LinearLayout k = le9.k(context, 1);
                ko koVar = new ko(context, false, false, false);
                this.b = koVar;
                int i = j6c.A6;
                m7c.U(koVar, i, f6cVar);
                koVar.setTextSize(cm.M(17.0f));
                koVar.setTypeface(cm.o());
                k.addView(koVar, zdf.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                m7c.X(textView, i, f6cVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                k.addView(textView, zdf.r(-2, -2, 1));
                addView(k, zdf.e(-2, -2, 17));
                return;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int f2 = le9.f(f, 15.0f, 1);
        float f3 = i2;
        int f4 = le9.f(f3, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(f2, f4, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(f2 / f, f4 / f3);
        canvas.drawColor(j6c.v0(null, j6c.ye, false));
        Drawable q0 = j6c.q0();
        if (q0 != null) {
            try {
                if ((q0 instanceof BitmapDrawable) && ((BitmapDrawable) q0).getTileModeX() != Shader.TileMode.REPEAT && q0.getIntrinsicWidth() > 0 && q0.getIntrinsicHeight() > 0) {
                    float max = Math.max(f / q0.getIntrinsicWidth(), f3 / q0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(q0.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(q0.getIntrinsicHeight() * max);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    q0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                } else {
                    q0.setBounds(0, 0, i, i2);
                }
                q0.draw(canvas);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(j6c.v0(null, j6c.la, false));
        RectF rectF = new RectF();
        float M = cm.M(16.0f);
        float M2 = (i2 - cm.n) - cm.M(64.0f);
        float M3 = cm.M(56.0f) + cm.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = cm.M(d[i5]);
            rectF.set(cm.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + cm.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + cm.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        me8 me8Var = (me8) this.c;
        Drawable drawable = me8Var.a;
        if (drawable != null) {
            if (!(drawable instanceof rt7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, me8Var.K);
                float max2 = Math.max(getMeasuredWidth() / me8Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / me8Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(me8Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(me8Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                me8Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                me8Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                me8Var.a.draw(canvas);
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
        f6c f6cVar;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r12;
        w2a w2aVar;
        float f4;
        int o;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i = j6c.U6;
                f6cVar = ((e) ((dq0) this.c).d).resourceProvider;
                paint.setColor(j6c.u0(i, f6cVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                return;
            case 4:
                nt0 nt0Var = (nt0) this.c;
                if (nt0Var.s != null && nt0Var.w) {
                    canvas.drawColor(Color.argb((int) (nt0Var.x * 56.0f), 0, 0, 0));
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
                paint2.setColor(j6c.u0(j6c.U6, ((xi1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                return;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ge2 ge2Var = (ge2) this.c;
                int measuredWidth = ge2Var.getMeasuredWidth();
                int i2 = ge2Var.f;
                float x = ge2Var.getX();
                float f5 = ge2Var.e;
                xpa xpaVar = ge2Var.d;
                xpaVar.c(measuredWidth, i2, x, f5);
                canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), xpaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(j6c.u0(j6c.X6, ((yh2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                return;
            case 13:
                super.dispatchDraw(canvas);
                float M = cm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M, height, cm.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(fr1.e(4.0f, i3, M), height, cm.O(1.35f), (Paint) this.c);
                }
                return;
            case 14:
                w74 w74Var = (w74) this.c;
                if (!w74Var.K.y0 && w74Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint4 = new Paint();
                        this.b = paint4;
                        paint4.setShader(new LinearGradient(0.0f, 0.0f, cm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (w74Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, cm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 16:
                zb5 zb5Var = (zb5) this.c;
                zb5Var.b(j6c.p1(0.65f, j6c.u0(j6c.X5, (f6c) this.b)));
                zb5Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 19:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                mi5 mi5Var = (mi5) this.c;
                de0 de0Var = mi5Var.N;
                TextView textView = mi5Var.O;
                float f6 = mi5Var.S;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    de0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - i83.f.getInterpolation(f6);
                    float left = (mi5Var.T - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((mi5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    de0Var.setTranslationX(left);
                    textView.setTranslationX(-((mi5Var.U - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 23:
                p09 p09Var = (p09) this.b;
                p09Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = cm.P;
                rectF2.set(0.0f, cm.M(2.0f), getMeasuredWidth(), cm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint5 = p09Var.f;
                paint5.setAlpha(((m09) this.c).D1);
                canvas.drawRoundRect(rectF2, cm.M(24.0f) - 1, cm.M(24.0f) - 1, paint5);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 24:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.d5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.e5, profileActivity.r.getY());
                    f = 0.0f;
                    f2 = 28.0f;
                    r12 = 0;
                    z = true;
                    f3 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.d5.getMeasuredWidth(), profileActivity.d5.getMeasuredHeight(), (int) ((1.0f - profileActivity.W1) * 255.0f), 31);
                    profileActivity.d5.draw(canvas);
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
                if (profileActivity.y5 && profileActivity.T6 != f && profileActivity.w5 != 1.0f) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M2 = cm.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (cm.M(f2) - profileActivity.x5)) - M2) - profileActivity.C2();
                    profileActivity.A5.h0(x2, measuredHeight - (M2 / 2.0f), M2, M2);
                    profileActivity.A5.setAlpha(profileActivity.T6);
                    canvas.save();
                    float f7 = profileActivity.T6;
                    canvas.scale(f7, f7, profileActivity.A5.q(), profileActivity.A5.r());
                    profileActivity.A5.g(canvas);
                    canvas.restore();
                    int i4 = (profileActivity.w5 > f ? 1 : (profileActivity.w5 == f ? 0 : -1));
                    ed1 ed1Var = (ed1) this.b;
                    if (i4 == 0) {
                        if (ed1Var == null) {
                            ed1 ed1Var2 = new ed1(this);
                            this.b = ed1Var2;
                            ed1Var2.h = new pr8(this, (byte) 23);
                        }
                        float M3 = (1.0f - profileActivity.w5) * cm.M(f2);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.W != null) {
                            f4 = profileActivity.W.getVisibilityFactor() * (cm.M(f3) + textWidth + cm.M(4.0f));
                        } else {
                            f4 = f;
                        }
                        RectF rectF3 = cm.P;
                        rectF3.set(x2 - cm.M(4.0f), measuredHeight - cm.M(14.0f), x2 + Math.max(textWidth, f4) + M3 + cm.M(4.0f), measuredHeight + cm.M(14.0f));
                        ed1 ed1Var3 = (ed1) this.b;
                        ed1Var3.i = r12;
                        ed1Var3.c = r12;
                        ed1Var3.a(rectF3);
                        ed1 ed1Var4 = (ed1) this.b;
                        ed1Var4.n = z;
                        int o2 = lq2.o(-1, 50);
                        ed1Var4.g.setColor((int) r12);
                        w2a w2aVar2 = ed1Var4.e;
                        if (w2aVar2 != null) {
                            j6c.F1(w2aVar2, o2, z);
                        }
                        ed1 ed1Var5 = (ed1) this.b;
                        ed1Var5.c(canvas, ed1Var5.g);
                        w2a w2aVar3 = ed1Var5.e;
                        if (w2aVar3 != null) {
                            w2aVar3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (ed1Var != null && (w2aVar = ed1Var.e) != null) {
                        w2aVar.setState(StateSet.NOTHING);
                        w2aVar.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 25:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                e4d e4dVar = (e4d) this.b;
                e4dVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, cm.M(28.0f), cm.M(28.0f), e4dVar.b());
                super.dispatchDraw(canvas);
                return;
            case 26:
                Paint paint6 = (Paint) this.b;
                hk9 hk9Var = (hk9) this.c;
                f6c f6cVar2 = hk9Var.o0;
                byte b = hk9Var.Q0;
                if (b != 1 && b != 2 && b != 4) {
                    o = lq2.f(0.7f, j6c.u0(j6c.z8, f6cVar2), j6c.u0(j6c.b5, f6cVar2));
                } else {
                    o = lq2.o(-1, 30);
                }
                paint6.setColor(o);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - cm.O(6.0f)) / 2.0f;
                float d2 = hk9Var.d();
                RectF rectF5 = cm.P;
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
                    c93 c93Var = (c93) this.c;
                    if (!c93Var.k) {
                        return true;
                    }
                    c93Var.d();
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
                v4c m = oVar.U0.m(getContext());
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                LinearLayout linearLayout = (LinearLayout) this.b;
                obtain.offsetLocation(-linearLayout.getX(), -linearLayout.getY());
                if (oVar.U0.w() && oVar.U0.m(getContext()).onTouchEvent(obtain)) {
                    return true;
                }
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                if (motionEvent.getAction() == 0 && oVar.U0.w() && (motionEvent.getY() < linearLayout.getTop() || motionEvent.getY() > linearLayout.getBottom())) {
                    if (!oVar.U0.m(getContext()).onTouchEvent(obtain)) {
                        return true;
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 16:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 18:
                dv5 dv5Var = (dv5) ((pp2) this.c).c;
                if (dv5Var != null) {
                    return dv5Var.a(motionEvent, new mb5(this, (byte) 0));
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
                if (view instanceof vc8) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 24:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                float f = profileActivity.U1;
                if (f < 1.0f && view != profileActivity.d0 && view != profileActivity.f0 && view != profileActivity.g0) {
                    if (f <= 0.0f) {
                        return false;
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (profileActivity.U1 * 255.0f), 31);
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
                if (view == ((iia) this.c).l0 && vt5.b && vt5.f) {
                    for (int i = 0; i < ((iia) this.c).l0.getChildCount(); i++) {
                        View childAt = ((iia) this.c).l0.getChildAt(i);
                        if (childAt instanceof rha) {
                            rha rhaVar = (rha) childAt;
                            if (rhaVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (rhaVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (rhaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (rhaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((rhaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((rhaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(rhaVar.getAnimatedScale(), rhaVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof mha) || (childAt instanceof lha) || (childAt instanceof nha)) {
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
        ko koVar = (ko) this.b;
        koVar.a();
        koVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(dff.a(f, 0.0f, 1.0f) * 100.0f))), !on6.a0, true);
        v81 v81Var = (v81) this.c;
        v81Var.c = f;
        v81Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                c93 c93Var = (c93) this.c;
                float f = c93Var.v;
                float f2 = rect.bottom;
                if (f != f2 && c93Var.w) {
                    c93Var.v = f2;
                    gfa gfaVar = c93Var.c;
                    b93 b93Var = c93Var.a;
                    if (!c93Var.r) {
                        float f3 = c93Var.u;
                        int M = cm.M(32.0f);
                        byte b = c93Var.z;
                        if (b == 1 || b == 2) {
                            M = cm.M(24.0f);
                        }
                        float f4 = M;
                        if (b93Var.getMeasuredHeight() + f3 > (gfaVar.getMeasuredHeight() - c93Var.v) - f4) {
                            f3 = ((gfaVar.getMeasuredHeight() - c93Var.v) - b93Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        b93Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new x83(c93Var, (byte) 1)).setInterpolator(i83.f).start();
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
                ((bt4) this.c).invalidate();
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
                ((qb2) this.b).c();
                return;
            case 11:
                super.onAttachedToWindow();
                n03 n03Var = (n03) this.c;
                n03Var.A.H();
                n03Var.B.H();
                return;
            case 12:
                super.onAttachedToWindow();
                setTag(2131296353, (iz) this.b);
                return;
            case 24:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).A5.H();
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
                ((qb2) this.b).d();
                return;
            case 11:
                super.onDetachedFromWindow();
                n03 n03Var = (n03) this.c;
                n03Var.A.J();
                n03Var.B.J();
                return;
            case 12:
                super.onDetachedFromWindow();
                setTag(2131296353, null);
                return;
            case 24:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).A5.J();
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
                    canvas.drawColor(j6c.v0(null, j6c.X5, false));
                    return;
                }
                canvas.save();
                canvas.scale(getWidth() / ((Bitmap) this.c).getWidth(), getHeight() / ((Bitmap) this.c).getHeight());
                canvas.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                canvas.restore();
                return;
            case 11:
                ((n03) this.b).g(canvas);
                return;
            case 22:
                b(canvas);
                me8 me8Var = (me8) this.c;
                if (me8Var.N != null && me8Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    me8Var.N.eraseColor(0);
                    me8Var.O.save();
                    me8Var.O.scale(me8Var.N.getWidth() / getMeasuredWidth(), me8Var.N.getHeight() / getMeasuredHeight());
                    b(me8Var.O);
                    me8Var.O.restore();
                    me8Var.M.d();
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
        ed1 ed1Var;
        switch (this.a) {
            case 18:
                dv5 dv5Var = (dv5) ((pp2) this.c).d;
                if (dv5Var != null) {
                    return dv5Var.a(motionEvent, new mb5(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 24:
                if ((((ProfileActivity) this.c).w5 == 0.0f && (ed1Var = (ed1) this.b) != null && ed1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
                nt0 nt0Var = (nt0) this.c;
                ot0 ot0Var = nt0Var.d;
                if (ot0Var != null) {
                    ot0Var.setChromeTop(Math.max(0, nt0.h0(nt0Var).getBottom() - nt0Var.d.x.top));
                }
                mt0 mt0Var = nt0Var.e;
                if (mt0Var != null) {
                    mt0Var.b();
                    return;
                }
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                eo6 eo6Var = (eo6) ((pp2) this.c).e;
                if (eo6Var != null) {
                    eo6Var.run();
                    return;
                }
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int E = wz8.E(275.0f, i7, 2);
                o36 o36Var = (o36) this.c;
                FrameLayout frameLayout = o36Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), o36Var.r.getMeasuredHeight() + E);
                int M = cm.M(139.0f) + cm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - o36Var.e.getMeasuredWidth()) / 2;
                vy0 vy0Var = o36Var.e;
                vy0Var.layout(measuredWidth, M, vy0Var.getMeasuredWidth() + measuredWidth, o36Var.e.getMeasuredHeight() + M);
                z2d z2dVar = o36Var.d;
                z2dVar.layout(0, 0, z2dVar.getMeasuredWidth(), o36Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - o36Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - o36Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = o36Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, o36Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - cm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - o36Var.f.getMeasuredWidth()) / 2;
                TextView textView = o36Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), o36Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = cm.M(4.0f);
                if (!cm.R1()) {
                    i5 = cm.m;
                }
                int i8 = M3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 21:
                int M4 = cm.M(25.0f) + cm.M(150.0f) + wz8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = cm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = cm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = cm.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).c4();
                return;
            case 27:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + cm.m;
                    sea seaVar = secretMediaViewer.n;
                    seaVar.layout(seaVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + cm.m)) - cm.M(10.0f);
                    pr5 pr5Var = secretMediaViewer.r;
                    pr5Var.layout(pr5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + cm.m;
                    tr8 tr8Var = secretMediaViewer.c0;
                    tr8Var.layout(tr8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, cm.n + i9);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(350.0f), 1073741824));
                return;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
                return;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                jy2 jy2Var = (jy2) this.c;
                if (jy2Var.O && jy2Var.N) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (cm.q.y - a.getCurrentActionBarHeight()) - cm.m;
                }
                int M2 = cm.M(50.0f);
                if (jy2Var.w != 0) {
                    M = 0;
                } else {
                    M = cm.M(30.0f) + M2;
                }
                if (!jy2Var.I && !jy2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i3 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
            case 17:
                u75 u75Var = (u75) this.c;
                ArrayList arrayList = u75Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(cm.M(14.0f));
                textPaint.setTypeface(cm.o());
                int M3 = cm.M(14.0f);
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    M3 = le9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i4)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - cm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u75Var.z2.getLayoutParams();
                layoutParams.width = cm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - cm.M(6.0f);
                super.onMeasure(i, i2);
                return;
            case 23:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(2.0f) + ((m09) this.c).s1, 1073741824));
                return;
            case 27:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                tr8 tr8Var = secretMediaViewer.c0;
                if (tr8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - cm.m;
                    if (secretMediaViewer.W.getVisibility() == 0) {
                        i3 = secretMediaViewer.W.getMeasuredHeight();
                    }
                    tr8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i3, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.n, 1073741824));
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
                zb5 zb5Var = (zb5) this.c;
                zb5Var.setBounds(0, 0, i, i2);
                zb5Var.c(0, cm.M(24.0f) + getPaddingBottom());
                return;
            case 22:
                me8 me8Var = (me8) this.c;
                x95 x95Var = me8Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    me8Var.N = Bitmap.createBitmap(54, le9.f(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    me8Var.O = new Canvas(me8Var.N);
                    x95Var.c(me8Var.N);
                    x95Var.h = i;
                    x95Var.n = i2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gfa.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 4:
                super.onViewAdded(view);
                if (view instanceof ot0) {
                    view.setOutlineProvider(new bn0(this, (byte) 1));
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
                ((bt4) this.c).invalidate();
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
                ((bt4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public gfa(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public gfa(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public gfa(ge2 ge2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = ge2Var;
        this.b = new RectF();
    }

    public gfa(c93 c93Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = c93Var;
        this.b = new iz(this, (byte) 8);
    }

    public gfa(xi1 xi1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = xi1Var;
        this.b = new Paint(1);
    }

    public gfa(dq0 dq0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = dq0Var;
        this.b = new Paint(1);
    }

    public gfa(ub2 ub2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = ub2Var;
        this.b = new qb2(this, this);
    }

    public gfa(Context context) {
        super(context);
        this.a = (byte) 0;
        Paint paint = new Paint(2);
        this.b = paint;
        setWillNotDraw(false);
        boolean o = j6c.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        cm.i(colorMatrix, o ? 0.04f : 0.25f);
        cm.h(colorMatrix, o ? -0.04f : -0.07f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public gfa(Activity activity, e4d e4dVar) {
        super(activity);
        this.a = (byte) 25;
        this.c = new RectF();
        this.b = e4dVar;
        e4dVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        nk4.u(15.0f, 2131742772, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(cm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(on6.M0(2131742773, null));
        addView(textView, zdf.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, zdf.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public gfa(pp2 pp2Var, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = pp2Var;
        this.b = new igc(this, context);
        setClickable(true);
    }

    public gfa(me8 me8Var, Context context) {
        super(context);
        this.a = (byte) 22;
        this.c = me8Var;
        this.b = new Paint();
    }

    public gfa(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 21;
        this.b = textView;
        this.c = textView2;
    }

    public gfa(nt0 nt0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = nt0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public gfa(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 27;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public gfa(iia iiaVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = iiaVar;
        this.b = new Rect();
    }

    public gfa(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public gfa(yh2 yh2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = yh2Var;
        this.b = new Paint();
    }

    public gfa(n03 n03Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = n03Var;
        this.b = n03Var;
        setWillNotDraw(false);
    }

    public gfa(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        nk4.u(16.0f, 2131744862, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, zdf.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public gfa(hk9 hk9Var, Context context) {
        super(context);
        this.a = (byte) 26;
        this.c = hk9Var;
        this.b = new Paint(1);
    }
}
