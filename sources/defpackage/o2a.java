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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;
public final class o2a extends FrameLayout {
    public static final int[] d = {120, 76, 168, 96, 140, 76, 190, 110};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final byte a;
    public Object b;
    public Object c;

    public o2a(Context context, wue wueVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 17:
                super(context);
                this.c = new f65(8);
                this.b = wueVar;
                return;
            default:
                LinearLayout j = dd8.j(context, 1);
                xo xoVar = new xo(context, false, false, false);
                this.b = xoVar;
                int i = ave.A6;
                bwe.U(xoVar, i, wueVar);
                xoVar.setTextSize(pm.M(17.0f));
                xoVar.setTypeface(pm.o());
                j.addView(xoVar, g2i.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                bwe.X(textView, i, wueVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, g2i.r(-2, -2, 1));
                addView(j, g2i.e(-2, -2, 17));
                return;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int h = loa.h(f, 15.0f, 1);
        float f2 = i2;
        int h2 = loa.h(f2, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(h, h2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(h / f, h2 / f2);
        canvas.drawColor(ave.v0(null, ave.ye, false));
        Drawable r0 = ave.r0();
        if (r0 != null) {
            try {
                if ((r0 instanceof BitmapDrawable) && ((BitmapDrawable) r0).getTileModeX() != Shader.TileMode.REPEAT && r0.getIntrinsicWidth() > 0 && r0.getIntrinsicHeight() > 0) {
                    float max = Math.max(f / r0.getIntrinsicWidth(), f2 / r0.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(r0.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(r0.getIntrinsicHeight() * max);
                    int i3 = (i - ceil) / 2;
                    int i4 = (i2 - ceil2) / 2;
                    r0.setBounds(i3, i4, ceil + i3, ceil2 + i4);
                } else {
                    r0.setBounds(0, 0, i, i2);
                }
                r0.draw(canvas);
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(ave.v0(null, ave.la, false));
        RectF rectF = new RectF();
        float M = pm.M(16.0f);
        float M2 = (i2 - pm.n) - pm.M(64.0f);
        float M3 = pm.M(56.0f) + pm.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = pm.M(d[i5]);
            rectF.set(pm.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + pm.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + pm.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        g58 g58Var = (g58) this.c;
        Drawable drawable = g58Var.a;
        if (drawable != null) {
            if (!(drawable instanceof vk7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, g58Var.K);
                float max2 = Math.max(getMeasuredWidth() / g58Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / g58Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(g58Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(g58Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                g58Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                g58Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                g58Var.a.draw(canvas);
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
        wue wueVar;
        float f;
        int M;
        float f2;
        float f3;
        float f4;
        ProfileActivity profileActivity;
        rq9 rq9Var;
        int i;
        int p;
        float f5 = 0.0f;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i2 = ave.U6;
                wueVar = ((e) ((zp0) ((i93) this.c).e)).resourceProvider;
                paint.setColor(ave.u0(i2, wueVar));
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
            case 16:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            default:
                super.dispatchDraw(canvas);
                return;
            case 6:
                super.dispatchDraw(canvas);
                Paint paint2 = (Paint) this.b;
                paint2.setColor(ave.u0(ave.U6, ((qh1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                return;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                kb2 kb2Var = (kb2) this.c;
                int measuredWidth = kb2Var.getMeasuredWidth();
                int i3 = kb2Var.f;
                float x = kb2Var.getX();
                float f6 = kb2Var.e;
                qca qcaVar = kb2Var.d;
                qcaVar.c(measuredWidth, i3, x, f6);
                canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), qcaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(ave.u0(ave.X6, ((we2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                return;
            case 13:
                super.dispatchDraw(canvas);
                float M2 = pm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M2, height, pm.O(9.2f), (Paint) this.b);
                for (int i4 = -1; i4 <= 1; i4++) {
                    canvas.drawCircle(vp1.e(4.0f, i4, M2), height, pm.O(1.35f), (Paint) this.c);
                }
                return;
            case 14:
                Paint paint4 = (Paint) this.b;
                w34 w34Var = (w34) this.c;
                v14 v14Var = w34Var.F0;
                float M3 = pm.M(50.0f) * w34Var.x1.n();
                if (M3 <= getMeasuredHeight()) {
                    canvas.save();
                    if (M3 != 0.0f) {
                        canvas.clipRect(0.0f, M3, getMeasuredWidth(), getMeasuredHeight());
                    }
                    paint4.setColor(w34Var.x(ave.tf));
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), v14Var.getExpandedOffset() + pm.M(36.0f), paint4);
                    super.dispatchDraw(canvas);
                    if (v14Var.s != null) {
                        canvas.save();
                        float f7 = v14Var.g0 - v14Var.h0;
                        float f8 = v14Var.w;
                        if (f8 > 0.0f) {
                            f7 = ((v14Var.s.getX() - v14Var.getScrollX()) * v14Var.w) + ((1.0f - f8) * f7);
                        }
                        canvas.translate(f7, 0.0f);
                        v14Var.s.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                    return;
                }
                return;
            case 15:
                o14 o14Var = (o14) this.c;
                if (!o14Var.K.y0 && o14Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint5 = new Paint();
                        this.b = paint5;
                        paint5.setShader(new LinearGradient(0.0f, 0.0f, pm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (o14Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, pm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 17:
                f65 f65Var = (f65) this.c;
                f65Var.b(ave.q1(0.65f, ave.u0(ave.X5, (wue) this.b)));
                f65Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 18:
                RectF rectF2 = (RectF) this.b;
                super.dispatchDraw(canvas);
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                e eVar = fragmentContextView.h;
                wo woVar = fragmentContextView.m0;
                if (fragmentContextView.a0 == 4 && fragmentContextView.k0) {
                    int M4 = pm.M(24.0f) + ((int) Math.ceil(woVar.c()));
                    if (M4 != fragmentContextView.i0) {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M4, 0.0f, new int[]{-10121218, -6983683}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        fragmentContextView.g0 = linearGradient;
                        fragmentContextView.f0.setShader(linearGradient);
                        fragmentContextView.i0 = M4;
                    }
                    ed2 groupCall = fragmentContextView.n.getGroupCall();
                    if (eVar != null && groupCall != null && groupCall.k()) {
                        long currentTimeMillis = (groupCall.b.schedule_date * 1000) - eVar.getConnectionsManager().getCurrentTimeMillis();
                        if (currentTimeMillis < 0) {
                            f = 1.0f;
                        } else if (currentTimeMillis < 5000) {
                            f = 1.0f - (((float) currentTimeMillis) / 5000.0f);
                        } else {
                            f = 0.0f;
                        }
                        if (currentTimeMillis < 6000) {
                            invalidate();
                        }
                    } else {
                        f = 0.0f;
                    }
                    fragmentContextView.h0.reset();
                    fragmentContextView.h0.postTranslate((-fragmentContextView.i0) * 0.7f * f, 0.0f);
                    fragmentContextView.g0.setLocalMatrix(fragmentContextView.h0);
                    int measuredWidth2 = (getMeasuredWidth() - M4) - pm.M(10.0f);
                    float f9 = measuredWidth2;
                    float M5 = pm.M(10.0f);
                    rectF2.set(f9, M5, measuredWidth2 + M4, pm.M(28.0f) + M);
                    canvas.save();
                    float a = fragmentContextView.n0.a(0.1f);
                    canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
                    canvas.translate(f9, M5);
                    RectF rectF3 = pm.P;
                    rectF3.set(0.0f, 0.0f, M4, pm.M(28.0f));
                    canvas.drawRoundRect(rectF3, pm.M(16.0f), pm.M(16.0f), fragmentContextView.f0);
                    canvas.translate(pm.M(12.0f), pm.M(6.0f));
                    woVar.setBounds(0, 0, pm.q.x, pm.M(16.0f));
                    woVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 21:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                dc5 dc5Var = (dc5) this.c;
                de0 de0Var = dc5Var.N;
                TextView textView = dc5Var.O;
                float f10 = dc5Var.S;
                if (f10 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    de0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - t43.f.getInterpolation(f10);
                    float left = (dc5Var.T - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((dc5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    de0Var.setTranslationX(left);
                    textView.setTranslationX(-((dc5Var.U - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 25:
                jq8 jq8Var = (jq8) this.b;
                jq8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF4 = pm.P;
                rectF4.set(0.0f, pm.M(2.0f), getMeasuredWidth(), pm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint6 = jq8Var.f;
                paint6.setAlpha(((gq8) this.c).D1);
                canvas.drawRoundRect(rectF4, pm.M(24.0f) - 1, pm.M(24.0f) - 1, paint6);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 26:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity2 = (ProfileActivity) this.c;
                if (profileActivity2.i5 != null) {
                    canvas.save();
                    float x2 = profileActivity2.r.getX() + profileActivity2.j5;
                    float D2 = ProfileActivity.D2(profileActivity2.r) + profileActivity2.r.getY();
                    View view = profileActivity2.i5;
                    if (view instanceof kpa) {
                        i = ((kpa) view).getTextOffsetY();
                    } else {
                        i = 0;
                    }
                    canvas.translate(x2, D2 - i);
                    f2 = 1.0f;
                    f4 = 24.0f;
                    f3 = 28.0f;
                    profileActivity = profileActivity2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity2.i5.getMeasuredWidth(), profileActivity2.i5.getMeasuredHeight(), (int) ((1.0f - profileActivity2.W1) * 255.0f), 31);
                    profileActivity.i5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                } else {
                    f2 = 1.0f;
                    f3 = 28.0f;
                    f4 = 24.0f;
                    profileActivity = profileActivity2;
                }
                kpa kpaVar = profileActivity.k5;
                if (kpaVar != null && kpaVar.getPaint().getTextSize() > 0.0f) {
                    float textSize = (profileActivity.f.getPaint().getTextSize() * profileActivity.f.getScaleX()) / profileActivity.k5.getPaint().getTextSize();
                    canvas.save();
                    canvas.translate(((profileActivity.f.getScaleX() * profileActivity.f.getPaddingLeft()) + profileActivity.f.getX()) - (profileActivity.k5.getPaddingLeft() * textSize), ((profileActivity.f.getScaleY() * profileActivity.f.getTextOffsetY()) + profileActivity.f.getY()) - (profileActivity.k5.getTextOffsetY() * textSize));
                    canvas.scale(textSize, textSize);
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.k5.getMeasuredWidth(), profileActivity.k5.getMeasuredHeight(), (int) ((f2 - profileActivity.W1) * 255.0f), 31);
                    profileActivity.k5.draw(canvas);
                    canvas.restore();
                    canvas.restore();
                    invalidate();
                }
                if (profileActivity.E5 && profileActivity.M6 != 0.0f && profileActivity.C5 != f2) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M6 = pm.M(22.0f);
                    float x3 = ((profileActivity.r.getX() + (pm.M(f3) - profileActivity.D5)) - M6) - profileActivity.B2();
                    profileActivity.G5.g0(x3, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.G5.setAlpha(profileActivity.M6);
                    canvas.save();
                    float f11 = profileActivity.M6;
                    canvas.scale(f11, f11, profileActivity.G5.q(), profileActivity.G5.r());
                    profileActivity.G5.g(canvas);
                    canvas.restore();
                    int i5 = (profileActivity.C5 > 0.0f ? 1 : (profileActivity.C5 == 0.0f ? 0 : -1));
                    bc1 bc1Var = (bc1) this.b;
                    if (i5 == 0) {
                        if (bc1Var == null) {
                            bc1 bc1Var2 = new bc1(this);
                            this.b = bc1Var2;
                            bc1Var2.h = new nv8(this, (byte) 0);
                        }
                        float M7 = (f2 - profileActivity.C5) * pm.M(f3);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.W != null) {
                            f5 = profileActivity.W.getVisibilityFactor() * (pm.M(f4) + textWidth + pm.M(4.0f));
                        }
                        RectF rectF5 = pm.P;
                        rectF5.set(x3 - pm.M(4.0f), measuredHeight - pm.M(14.0f), x3 + Math.max(textWidth, f5) + M7 + pm.M(4.0f), measuredHeight + pm.M(14.0f));
                        bc1 bc1Var3 = (bc1) this.b;
                        bc1Var3.i = false;
                        bc1Var3.c = 0;
                        bc1Var3.a(rectF5);
                        bc1 bc1Var4 = (bc1) this.b;
                        bc1Var4.n = true;
                        int p2 = en2.p(-1, 50);
                        bc1Var4.g.setColor(0);
                        rq9 rq9Var2 = bc1Var4.e;
                        if (rq9Var2 != null) {
                            ave.G1(rq9Var2, p2, true);
                        }
                        bc1 bc1Var5 = (bc1) this.b;
                        bc1Var5.c(canvas, bc1Var5.g);
                        rq9 rq9Var3 = bc1Var5.e;
                        if (rq9Var3 != null) {
                            rq9Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (bc1Var != null && (rq9Var = bc1Var.e) != null) {
                        rq9Var.setState(StateSet.NOTHING);
                        rq9Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 27:
                RectF rectF6 = (RectF) this.c;
                rectF6.set(0.0f, 0.0f, getWidth(), getHeight());
                ksf ksfVar = (ksf) this.b;
                ksfVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF6, pm.M(28.0f), pm.M(28.0f), ksfVar.b());
                super.dispatchDraw(canvas);
                return;
            case 28:
                Paint paint7 = (Paint) this.b;
                c99 c99Var = (c99) this.c;
                wue wueVar2 = c99Var.o0;
                byte b = c99Var.Q0;
                if (b != 1 && b != 2 && b != 4) {
                    p = en2.f(0.7f, ave.u0(ave.z8, wueVar2), ave.u0(ave.b5, wueVar2));
                } else {
                    p = en2.p(-1, 30);
                }
                paint7.setColor(p);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth3 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth4 = (getMeasuredWidth() - pm.O(6.0f)) / 2.0f;
                float d2 = c99Var.d();
                RectF rectF7 = pm.P;
                rectF7.set(measuredWidth3 - measuredWidth4, (measuredHeight2 - measuredWidth4) - d2, measuredWidth3 + measuredWidth4, measuredHeight2 + measuredWidth4 + d2);
                canvas.save();
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), measuredWidth3, measuredHeight2);
                canvas.drawRoundRect(rectF7, measuredWidth4, measuredWidth4, paint7);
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
                    n53 n53Var = (n53) this.c;
                    if (!n53Var.k) {
                        return true;
                    }
                    n53Var.d();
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
        lz1 lz1Var;
        ed2 groupCall;
        int i;
        int i2;
        switch (this.a) {
            case 1:
                l lVar = (l) this.c;
                lte m = lVar.U0.m(getContext());
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                LinearLayout linearLayout = (LinearLayout) this.b;
                obtain.offsetLocation(-linearLayout.getX(), -linearLayout.getY());
                if (lVar.U0.w() && lVar.U0.m(getContext()).onTouchEvent(obtain)) {
                    return true;
                }
                if (m.b(motionEvent)) {
                    motionEvent.setAction(3);
                }
                if (motionEvent.getAction() == 0 && lVar.U0.w() && (motionEvent.getY() < linearLayout.getTop() || motionEvent.getY() > linearLayout.getBottom())) {
                    if (!lVar.U0.m(getContext()).onTouchEvent(obtain)) {
                        return true;
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 17:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 18:
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                if (fragmentContextView.a0 == 4 && fragmentContextView.k0 && fragmentContextView.n0 != null) {
                    boolean contains = ((RectF) this.b).contains(motionEvent.getX(), motionEvent.getY());
                    if (motionEvent.getAction() == 0) {
                        fragmentContextView.n0.c(contains);
                    } else if (motionEvent.getAction() == 2) {
                        if (!contains) {
                            fragmentContextView.n0.c(false);
                        }
                    } else if (motionEvent.getAction() == 1) {
                        if (contains) {
                            wr4 wr4Var = fragmentContextView.p0;
                            e eVar = fragmentContextView.h;
                            if (eVar != null && (lz1Var = fragmentContextView.n) != null && (groupCall = lz1Var.getGroupCall()) != null && groupCall.b != null) {
                                if (fragmentContextView.V0 != 0) {
                                    eVar.getConnectionsManager().cancelRequest(fragmentContextView.V0, true);
                                    fragmentContextView.V0 = 0;
                                }
                                ?? tLMethod = new TLMethod();
                                tLMethod.call = groupCall.h(groupCall.a);
                                tyb tybVar = groupCall.b;
                                boolean z = !fragmentContextView.l0;
                                fragmentContextView.l0 = z;
                                tybVar.schedule_start_subscribed = z;
                                tLMethod.subscribed = z;
                                fragmentContextView.V0 = eVar.getConnectionsManager().sendRequest(tLMethod, null);
                                if (fragmentContextView.o0) {
                                    pm.r(wr4Var);
                                    fragmentContextView.o0 = false;
                                }
                                wr4Var.run();
                                j41 b0 = j41.b0(eVar);
                                if (fragmentContextView.l0) {
                                    i = 2131624206;
                                    i2 = 2131748416;
                                } else {
                                    i = 2131624205;
                                    i2 = 2131748417;
                                }
                                os2.v(null, i2, b0, i, 36);
                            }
                        }
                        fragmentContextView.n0.c(false);
                    } else if (motionEvent.getAction() == 3) {
                        fragmentContextView.n0.c(false);
                    }
                } else {
                    a61 a61Var = fragmentContextView.n0;
                    if (a61Var != null) {
                        a61Var.c(false);
                    }
                }
                a61 a61Var2 = fragmentContextView.n0;
                if ((a61Var2 == null || !a61Var2.i) && !super.dispatchTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            case 20:
                in5 in5Var = (in5) ((hm2) this.c).c;
                if (in5Var != null) {
                    return in5Var.a(motionEvent, new s55(this, (byte) 0));
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 11:
                if (view instanceof t38) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 26:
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
            case 29:
                if (view == ((SecretMediaViewer) this.b).x || !super.drawChild(canvas, view, j)) {
                    return false;
                }
                return true;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    public final void f(float f) {
        xo xoVar = (xo) this.b;
        xoVar.a();
        xoVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(o3i.a(f, 0.0f, 1.0f) * 100.0f))), !rf6.a0, true);
        z71 z71Var = (z71) this.c;
        z71Var.c = f;
        z71Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                n53 n53Var = (n53) this.c;
                float f = n53Var.v;
                float f2 = rect.bottom;
                if (f != f2 && n53Var.w) {
                    n53Var.v = f2;
                    o2a o2aVar = n53Var.c;
                    m53 m53Var = n53Var.a;
                    if (!n53Var.r) {
                        float f3 = n53Var.u;
                        int M = pm.M(32.0f);
                        byte b = n53Var.z;
                        if (b == 1 || b == 2) {
                            M = pm.M(24.0f);
                        }
                        float f4 = M;
                        if (m53Var.getMeasuredHeight() + f3 > (o2aVar.getMeasuredHeight() - n53Var.v) - f4) {
                            f3 = ((o2aVar.getMeasuredHeight() - n53Var.v) - m53Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        m53Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new i53(n53Var, (byte) 1)).setInterpolator(t43.f).start();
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
            case 16:
                super.invalidate();
                ((rn4) this.c).invalidate();
                return;
            case 17:
            default:
                super.invalidate();
                return;
            case 18:
                super.invalidate();
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                de0 de0Var = fragmentContextView.e0;
                if (de0Var != null && de0Var.getVisibility() == 0) {
                    fragmentContextView.e0.invalidate();
                    return;
                }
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
                ((b92) this.b).c();
                return;
            case 11:
                super.onAttachedToWindow();
                zw2 zw2Var = (zw2) this.c;
                zw2Var.A.H();
                zw2Var.B.H();
                return;
            case 12:
                super.onAttachedToWindow();
                setTag(2131296353, (pz) this.b);
                return;
            case 26:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).G5.H();
                return;
            case 29:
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
                ((b92) this.b).d();
                return;
            case 11:
                super.onDetachedFromWindow();
                zw2 zw2Var = (zw2) this.c;
                zw2Var.A.J();
                zw2Var.B.J();
                return;
            case 12:
                super.onDetachedFromWindow();
                setTag(2131296353, null);
                return;
            case 26:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).G5.J();
                return;
            case 29:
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
                    canvas.drawColor(ave.v0(null, ave.X5, false));
                    return;
                }
                canvas.save();
                canvas.scale(getWidth() / ((Bitmap) this.c).getWidth(), getHeight() / ((Bitmap) this.c).getHeight());
                canvas.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                canvas.restore();
                return;
            case 11:
                ((zw2) this.b).g(canvas);
                return;
            case 24:
                b(canvas);
                g58 g58Var = (g58) this.c;
                if (g58Var.N != null && g58Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    g58Var.N.eraseColor(0);
                    g58Var.O.save();
                    g58Var.O.scale(g58Var.N.getWidth() / getMeasuredWidth(), g58Var.N.getHeight() / getMeasuredHeight());
                    b(g58Var.O);
                    g58Var.O.restore();
                    g58Var.M.d();
                    return;
                }
                return;
            case 29:
                ((SecretMediaViewer) this.b).g(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        bc1 bc1Var;
        switch (this.a) {
            case 20:
                in5 in5Var = (in5) ((hm2) this.c).d;
                if (in5Var != null) {
                    return in5Var.a(motionEvent, new s55(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 26:
                if ((((ProfileActivity) this.c).C5 == 0.0f && (bc1Var = (bc1) this.b) != null && bc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
                    at0Var.setChromeTop(Math.max(0, zs0.f0(zs0Var).getBottom() - zs0Var.d.x.top));
                }
                ys0 ys0Var = zs0Var.e;
                if (ys0Var != null) {
                    ys0Var.b();
                    return;
                }
                return;
            case 14:
                super.onLayout(z, i, i2, i3, i4);
                ((w34) this.c).Y();
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                hg6 hg6Var = (hg6) ((hm2) this.c).e;
                if (hg6Var != null) {
                    hg6Var.run();
                    return;
                }
                return;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int E = qp8.E(275.0f, i7, 2);
                pv5 pv5Var = (pv5) this.c;
                FrameLayout frameLayout = pv5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), pv5Var.r.getMeasuredHeight() + E);
                int M = pm.M(139.0f) + pm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - pv5Var.e.getMeasuredWidth()) / 2;
                ey0 ey0Var = pv5Var.e;
                ey0Var.layout(measuredWidth, M, ey0Var.getMeasuredWidth() + measuredWidth, pv5Var.e.getMeasuredHeight() + M);
                erf erfVar = pv5Var.d;
                erfVar.layout(0, 0, erfVar.getMeasuredWidth(), pv5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - pv5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - pv5Var.n.getMeasuredWidth()) / 2;
                w8 w8Var = pv5Var.n;
                w8Var.layout(measuredWidth2, measuredHeight, w8Var.getMeasuredWidth() + measuredWidth2, pv5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - pm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - pv5Var.f.getMeasuredWidth()) / 2;
                TextView textView = pv5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), pv5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = pm.M(4.0f);
                if (!pm.S1()) {
                    i5 = pm.m;
                }
                int i8 = M3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 23:
                int M4 = pm.M(25.0f) + pm.M(150.0f) + qp8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = pm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = pm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = pm.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                return;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).h4();
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + pm.m;
                    a2a a2aVar = secretMediaViewer.n;
                    a2aVar.layout(a2aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + pm.m)) - pm.M(10.0f);
                    wj5 wj5Var = secretMediaViewer.r;
                    wj5Var.layout(wj5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + pm.m;
                    ph8 ph8Var = secretMediaViewer.c0;
                    ph8Var.layout(ph8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, pm.n + i9);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(350.0f), 1073741824));
                return;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
                return;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                tu2 tu2Var = (tu2) this.c;
                if (tu2Var.O && tu2Var.N) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (pm.q.y - a.getCurrentActionBarHeight()) - pm.m;
                }
                int M2 = pm.M(50.0f);
                if (tu2Var.w != 0) {
                    M = 0;
                } else {
                    M = pm.M(30.0f) + M2;
                }
                if (!tu2Var.I && !tu2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i3 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
            case 19:
                d25 d25Var = (d25) this.c;
                ArrayList arrayList = d25Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(pm.M(14.0f));
                textPaint.setTypeface(pm.o());
                int M3 = pm.M(14.0f);
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    M3 = dd8.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i4)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - pm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d25Var.z2.getLayoutParams();
                layoutParams.width = pm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - pm.M(6.0f);
                super.onMeasure(i, i2);
                return;
            case 25:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(2.0f) + ((gq8) this.c).s1, 1073741824));
                return;
            case 29:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                ph8 ph8Var = secretMediaViewer.c0;
                if (ph8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - pm.m;
                    if (secretMediaViewer.W.getVisibility() == 0) {
                        i3 = secretMediaViewer.W.getMeasuredHeight();
                    }
                    ph8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i3, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.n, 1073741824));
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
            case 17:
                super.onSizeChanged(i, i2, i3, i4);
                f65 f65Var = (f65) this.c;
                f65Var.setBounds(0, 0, i, i2);
                f65Var.c(0, pm.M(24.0f) + getPaddingBottom());
                return;
            case 24:
                g58 g58Var = (g58) this.c;
                f45 f45Var = g58Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    g58Var.N = Bitmap.createBitmap(54, loa.h(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    g58Var.O = new Canvas(g58Var.N);
                    f45Var.b(g58Var.N);
                    f45Var.h = i;
                    f45Var.n = i2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2a.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 4:
                super.onViewAdded(view);
                if (view instanceof at0) {
                    view.setOutlineProvider(new wm0(this, (byte) 1));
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
            case 24:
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
            case 16:
                super.setTranslationX(f);
                ((rn4) this.c).invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 16:
                super.setTranslationY(f);
                ((rn4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 18:
                if (drawable != ((FragmentContextView) this.c).m0 && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    private final void a(boolean z) {
    }

    public o2a(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public o2a(kb2 kb2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = kb2Var;
        this.b = new RectF();
    }

    public o2a(n53 n53Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = n53Var;
        this.b = new pz(this, (byte) 9);
    }

    public o2a(qh1 qh1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = qh1Var;
        this.b = new Paint(1);
    }

    public o2a(i93 i93Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = i93Var;
        this.b = new Paint(1);
    }

    public o2a(f92 f92Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = f92Var;
        this.b = new b92(this, this);
    }

    public o2a(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                return;
            default:
                Paint paint = new Paint(2);
                this.b = paint;
                setWillNotDraw(false);
                boolean o = ave.I.o();
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.i(colorMatrix, o ? 0.04f : 0.25f);
                pm.h(colorMatrix, o ? -0.04f : -0.07f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
        }
    }

    public o2a(Activity activity, ksf ksfVar) {
        super(activity);
        this.a = (byte) 27;
        this.c = new RectF();
        this.b = ksfVar;
        ksfVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        of4.v(15.0f, 2131742662, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(pm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(rf6.M0(2131742663, null));
        addView(textView, g2i.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, g2i.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public o2a(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = fragmentContextView;
        this.b = new RectF();
    }

    public o2a(hm2 hm2Var, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = hm2Var;
        this.b = new er2(this, context);
        setClickable(true);
    }

    public o2a(g58 g58Var, Context context) {
        super(context);
        this.a = (byte) 24;
        this.c = g58Var;
        this.b = new Paint();
    }

    public o2a(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 23;
        this.b = textView;
        this.c = textView2;
    }

    public o2a(zs0 zs0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = zs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public o2a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 29;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public o2a(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public o2a(we2 we2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = we2Var;
        this.b = new Paint();
    }

    public o2a(zw2 zw2Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = zw2Var;
        this.b = zw2Var;
        setWillNotDraw(false);
    }

    public o2a(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        of4.v(16.0f, 2131744756, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, g2i.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public o2a(w34 w34Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.c = w34Var;
        this.b = new Paint();
    }

    public o2a(c99 c99Var, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = c99Var;
        this.b = new Paint(1);
    }
}
