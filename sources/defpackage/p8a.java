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
public final class p8a extends FrameLayout {
    public static final int[] d = {120, 76, 168, 96, 140, 76, 190, 110};
    public static final float[] e = {0.74f, 0.58f, 0.8f, 0.66f, 0.78f, 0.52f, 0.8f, 0.7f};
    public final byte a;
    public Object b;
    public Object c;

    public p8a(Context context, ule uleVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 17:
                super(context);
                this.c = new a95(8);
                this.b = uleVar;
                return;
            default:
                LinearLayout j = y69.j(context, 1);
                vo voVar = new vo(context, false, false, false);
                this.b = voVar;
                int i = yle.A6;
                ane.U(voVar, i, uleVar);
                voVar.setTextSize(nm.M(17.0f));
                voVar.setTypeface(nm.o());
                j.addView(voVar, euh.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                ane.X(textView, i, uleVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, euh.r(-2, -2, 1));
                addView(j, euh.e(-2, -2, 17));
                return;
        }
    }

    public static Bitmap e(int i, int i2) {
        float f = i;
        int e2 = y69.e(f, 15.0f, 1);
        float f2 = i2;
        int e3 = y69.e(f2, 15.0f, 1);
        Bitmap createBitmap = Bitmap.createBitmap(e2, e3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(e2 / f, e3 / f2);
        canvas.drawColor(yle.v0(null, yle.ye, false));
        Drawable r0 = yle.r0();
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
            } catch (Exception e4) {
                ug4.g(e4, true);
            }
        }
        Paint paint = new Paint();
        paint.setColor(yle.v0(null, yle.la, false));
        RectF rectF = new RectF();
        float M = nm.M(16.0f);
        float M2 = (i2 - nm.n) - nm.M(64.0f);
        float M3 = nm.M(56.0f) + nm.m;
        for (int i5 = 0; i5 < 8 && M2 > M3; i5++) {
            float M4 = nm.M(d[i5]);
            rectF.set(nm.M(8.0f), Math.max(M3, M2 - M4), (e[i5] * f) + nm.M(8.0f), M2);
            canvas.drawRoundRect(rectF, M, M, paint);
            M2 -= M4 + nm.M(10.0f);
        }
        Utilities.stackBlurBitmap(createBitmap, 11);
        createBitmap.setHasAlpha(false);
        return createBitmap;
    }

    public final void b(Canvas canvas) {
        r98 r98Var = (r98) this.c;
        Drawable drawable = r98Var.a;
        if (drawable != null) {
            if (!(drawable instanceof bp7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, r98Var.K);
                float max2 = Math.max(getMeasuredWidth() / r98Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / r98Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(r98Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(r98Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                r98Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                r98Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                r98Var.a.draw(canvas);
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
        ule uleVar;
        float f;
        int M;
        float f2;
        float f3;
        float f4;
        ProfileActivity profileActivity;
        qw9 qw9Var;
        int i;
        int p;
        float f5 = 0.0f;
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.b;
                int i2 = yle.U6;
                uleVar = ((e) ((cq0) this.c).d).resourceProvider;
                paint.setColor(yle.u0(i2, uleVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint);
                return;
            case 4:
                kt0 kt0Var = (kt0) this.c;
                if (kt0Var.s != null && kt0Var.w) {
                    canvas.drawColor(Color.argb((int) (kt0Var.x * 56.0f), 0, 0, 0));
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
                paint2.setColor(yle.u0(yle.U6, ((fi1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint2);
                return;
            case 8:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                sc2 sc2Var = (sc2) this.c;
                int measuredWidth = sc2Var.getMeasuredWidth();
                int i3 = sc2Var.f;
                float x = sc2Var.getX();
                float f6 = sc2Var.e;
                xia xiaVar = sc2Var.d;
                xiaVar.c(measuredWidth, i3, x, f6);
                canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), xiaVar.b(1.0f, 1));
                super.dispatchDraw(canvas);
                return;
            case 9:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                paint3.setColor(yle.u0(yle.X6, ((ig2) this.c).K0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint3);
                return;
            case 13:
                super.dispatchDraw(canvas);
                float M2 = nm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M2, height, nm.O(9.2f), (Paint) this.b);
                for (int i4 = -1; i4 <= 1; i4++) {
                    canvas.drawCircle(oq1.e(4.0f, i4, M2), height, nm.O(1.35f), (Paint) this.c);
                }
                return;
            case 14:
                Paint paint4 = (Paint) this.b;
                u54 u54Var = (u54) this.c;
                p34 p34Var = u54Var.F0;
                float M3 = nm.M(50.0f) * u54Var.x1.o();
                if (M3 <= getMeasuredHeight()) {
                    canvas.save();
                    if (M3 != 0.0f) {
                        canvas.clipRect(0.0f, M3, getMeasuredWidth(), getMeasuredHeight());
                    }
                    paint4.setColor(u54Var.x(yle.tf));
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p34Var.getExpandedOffset() + nm.M(36.0f), paint4);
                    super.dispatchDraw(canvas);
                    if (p34Var.s != null) {
                        canvas.save();
                        float f7 = p34Var.g0 - p34Var.h0;
                        float f8 = p34Var.w;
                        if (f8 > 0.0f) {
                            f7 = ((p34Var.s.getX() - p34Var.getScrollX()) * p34Var.w) + ((1.0f - f8) * f7);
                        }
                        canvas.translate(f7, 0.0f);
                        p34Var.s.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                    return;
                }
                return;
            case 15:
                i34 i34Var = (i34) this.c;
                if (!i34Var.K.y0 && i34Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint5 = new Paint();
                        this.b = paint5;
                        paint5.setShader(new LinearGradient(0.0f, 0.0f, nm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (i34Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, nm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 17:
                a95 a95Var = (a95) this.c;
                a95Var.b(yle.q1(0.65f, yle.u0(yle.X5, (ule) this.b)));
                a95Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 18:
                RectF rectF2 = (RectF) this.b;
                super.dispatchDraw(canvas);
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                e eVar = fragmentContextView.h;
                uo uoVar = fragmentContextView.m0;
                if (fragmentContextView.a0 == 4 && fragmentContextView.k0) {
                    int M4 = nm.M(24.0f) + ((int) Math.ceil(uoVar.c()));
                    if (M4 != fragmentContextView.i0) {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M4, 0.0f, new int[]{-10121218, -6983683}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        fragmentContextView.g0 = linearGradient;
                        fragmentContextView.f0.setShader(linearGradient);
                        fragmentContextView.i0 = M4;
                    }
                    oe2 groupCall = fragmentContextView.n.getGroupCall();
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
                    int measuredWidth2 = (getMeasuredWidth() - M4) - nm.M(10.0f);
                    float f9 = measuredWidth2;
                    float M5 = nm.M(10.0f);
                    rectF2.set(f9, M5, measuredWidth2 + M4, nm.M(28.0f) + M);
                    canvas.save();
                    float a = fragmentContextView.n0.a(0.1f);
                    canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
                    canvas.translate(f9, M5);
                    RectF rectF3 = nm.P;
                    rectF3.set(0.0f, 0.0f, M4, nm.M(28.0f));
                    canvas.drawRoundRect(rectF3, nm.M(16.0f), nm.M(16.0f), fragmentContextView.f0);
                    canvas.translate(nm.M(12.0f), nm.M(6.0f));
                    uoVar.setBounds(0, 0, nm.q.x, nm.M(16.0f));
                    uoVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 21:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                ye5 ye5Var = (ye5) this.c;
                ie0 ie0Var = ye5Var.N;
                TextView textView = ye5Var.O;
                float f10 = ye5Var.S;
                if (f10 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    ie0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - i63.f.getInterpolation(f10);
                    float left = (ye5Var.T - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((ye5Var.V - getRight()) * interpolation)), getMeasuredHeight());
                    ie0Var.setTranslationX(left);
                    textView.setTranslationX(-((ye5Var.U - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 25:
                gv8 gv8Var = (gv8) this.b;
                gv8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF4 = nm.P;
                rectF4.set(0.0f, nm.M(2.0f), getMeasuredWidth(), nm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint6 = gv8Var.f;
                paint6.setAlpha(((dv8) this.c).D1);
                canvas.drawRoundRect(rectF4, nm.M(24.0f) - 1, nm.M(24.0f) - 1, paint6);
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
                    if (view instanceof bwa) {
                        i = ((bwa) view).getTextOffsetY();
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
                bwa bwaVar = profileActivity.k5;
                if (bwaVar != null && bwaVar.getPaint().getTextSize() > 0.0f) {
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
                    float M6 = nm.M(22.0f);
                    float x3 = ((profileActivity.r.getX() + (nm.M(f3) - profileActivity.D5)) - M6) - profileActivity.B2();
                    profileActivity.G5.g0(x3, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.G5.setAlpha(profileActivity.M6);
                    canvas.save();
                    float f11 = profileActivity.M6;
                    canvas.scale(f11, f11, profileActivity.G5.q(), profileActivity.G5.r());
                    profileActivity.G5.g(canvas);
                    canvas.restore();
                    int i5 = (profileActivity.C5 > 0.0f ? 1 : (profileActivity.C5 == 0.0f ? 0 : -1));
                    qc1 qc1Var = (qc1) this.b;
                    if (i5 == 0) {
                        if (qc1Var == null) {
                            qc1 qc1Var2 = new qc1(this);
                            this.b = qc1Var2;
                            qc1Var2.h = new gz8(this, (byte) 3);
                        }
                        float M7 = (f2 - profileActivity.C5) * nm.M(f3);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.W != null) {
                            f5 = profileActivity.W.getVisibilityFactor() * (nm.M(f4) + textWidth + nm.M(4.0f));
                        }
                        RectF rectF5 = nm.P;
                        rectF5.set(x3 - nm.M(4.0f), measuredHeight - nm.M(14.0f), x3 + Math.max(textWidth, f5) + M7 + nm.M(4.0f), measuredHeight + nm.M(14.0f));
                        qc1 qc1Var3 = (qc1) this.b;
                        qc1Var3.i = false;
                        qc1Var3.c = 0;
                        qc1Var3.a(rectF5);
                        qc1 qc1Var4 = (qc1) this.b;
                        qc1Var4.n = true;
                        int p2 = so2.p(-1, 50);
                        qc1Var4.g.setColor(0);
                        qw9 qw9Var2 = qc1Var4.e;
                        if (qw9Var2 != null) {
                            yle.G1(qw9Var2, p2, true);
                        }
                        qc1 qc1Var5 = (qc1) this.b;
                        qc1Var5.c(canvas, qc1Var5.g);
                        qw9 qw9Var3 = qc1Var5.e;
                        if (qw9Var3 != null) {
                            qw9Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (qc1Var != null && (qw9Var = qc1Var.e) != null) {
                        qw9Var.setState(StateSet.NOTHING);
                        qw9Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 27:
                RectF rectF6 = (RectF) this.c;
                rectF6.set(0.0f, 0.0f, getWidth(), getHeight());
                gkf gkfVar = (gkf) this.b;
                gkfVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF6, nm.M(28.0f), nm.M(28.0f), gkfVar.b());
                super.dispatchDraw(canvas);
                return;
            case 28:
                Paint paint7 = (Paint) this.b;
                ne9 ne9Var = (ne9) this.c;
                ule uleVar2 = ne9Var.o0;
                byte b = ne9Var.Q0;
                if (b != 1 && b != 2 && b != 4) {
                    p = so2.f(0.7f, yle.u0(yle.z8, uleVar2), yle.u0(yle.b5, uleVar2));
                } else {
                    p = so2.p(-1, 30);
                }
                paint7.setColor(p);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth3 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth4 = (getMeasuredWidth() - nm.O(6.0f)) / 2.0f;
                float d2 = ne9Var.d();
                RectF rectF7 = nm.P;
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
                    c73 c73Var = (c73) this.c;
                    if (!c73Var.k) {
                        return true;
                    }
                    c73Var.d();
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
        p02 p02Var;
        oe2 groupCall;
        int i;
        int i2;
        switch (this.a) {
            case 1:
                l lVar = (l) this.c;
                jke m = lVar.U0.m(getContext());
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
                            ku4 ku4Var = fragmentContextView.p0;
                            e eVar = fragmentContextView.h;
                            if (eVar != null && (p02Var = fragmentContextView.n) != null && (groupCall = p02Var.getGroupCall()) != null && groupCall.b != null) {
                                if (fragmentContextView.V0 != 0) {
                                    eVar.getConnectionsManager().cancelRequest(fragmentContextView.V0, true);
                                    fragmentContextView.V0 = 0;
                                }
                                ?? tLMethod = new TLMethod();
                                tLMethod.call = groupCall.h(groupCall.a);
                                r3c r3cVar = groupCall.b;
                                boolean z = !fragmentContextView.l0;
                                fragmentContextView.l0 = z;
                                r3cVar.schedule_start_subscribed = z;
                                tLMethod.subscribed = z;
                                fragmentContextView.V0 = eVar.getConnectionsManager().sendRequest(tLMethod, null);
                                if (fragmentContextView.o0) {
                                    nm.r(ku4Var);
                                    fragmentContextView.o0 = false;
                                }
                                ku4Var.run();
                                v41 b0 = v41.b0(eVar);
                                if (fragmentContextView.l0) {
                                    i = 2131624206;
                                    i2 = 2131748416;
                                } else {
                                    i = 2131624205;
                                    i2 = 2131748417;
                                }
                                eu2.v(null, i2, b0, i, 36);
                            }
                        }
                        fragmentContextView.n0.c(false);
                    } else if (motionEvent.getAction() == 3) {
                        fragmentContextView.n0.c(false);
                    }
                } else {
                    m61 m61Var = fragmentContextView.n0;
                    if (m61Var != null) {
                        m61Var.c(false);
                    }
                }
                m61 m61Var2 = fragmentContextView.n0;
                if ((m61Var2 == null || !m61Var2.i) && !super.dispatchTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            case 20:
                oq5 oq5Var = (oq5) ((vn2) this.c).c;
                if (oq5Var != null) {
                    return oq5Var.a(motionEvent, new n85(this, (byte) 0));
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
                if (view instanceof d88) {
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
        vo voVar = (vo) this.b;
        voVar.a();
        voVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(mvh.a(f, 0.0f, 1.0f) * 100.0f))), !fj6.a0, true);
        l81 l81Var = (l81) this.c;
        l81Var.c = f;
        l81Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 12:
                c73 c73Var = (c73) this.c;
                float f = c73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && c73Var.w) {
                    c73Var.v = f2;
                    p8a p8aVar = c73Var.c;
                    b73 b73Var = c73Var.a;
                    if (!c73Var.r) {
                        float f3 = c73Var.u;
                        int M = nm.M(32.0f);
                        byte b = c73Var.z;
                        if (b == 1 || b == 2) {
                            M = nm.M(24.0f);
                        }
                        float f4 = M;
                        if (b73Var.getMeasuredHeight() + f3 > (p8aVar.getMeasuredHeight() - c73Var.v) - f4) {
                            f3 = ((p8aVar.getMeasuredHeight() - c73Var.v) - b73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        b73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new x63(c73Var, (byte) 1)).setInterpolator(i63.f).start();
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
                ((dq4) this.c).invalidate();
                return;
            case 17:
            default:
                super.invalidate();
                return;
            case 18:
                super.invalidate();
                FragmentContextView fragmentContextView = (FragmentContextView) this.c;
                ie0 ie0Var = fragmentContextView.e0;
                if (ie0Var != null && ie0Var.getVisibility() == 0) {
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
                ((ia2) this.b).c();
                return;
            case 11:
                super.onAttachedToWindow();
                oy2 oy2Var = (oy2) this.c;
                oy2Var.A.H();
                oy2Var.B.H();
                return;
            case 12:
                super.onAttachedToWindow();
                setTag(2131296353, (tz) this.b);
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
                ((ia2) this.b).d();
                return;
            case 11:
                super.onDetachedFromWindow();
                oy2 oy2Var = (oy2) this.c;
                oy2Var.A.J();
                oy2Var.B.J();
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
                    canvas.drawColor(yle.v0(null, yle.X5, false));
                    return;
                }
                canvas.save();
                canvas.scale(getWidth() / ((Bitmap) this.c).getWidth(), getHeight() / ((Bitmap) this.c).getHeight());
                canvas.drawBitmap((Bitmap) this.c, 0.0f, 0.0f, (Paint) this.b);
                canvas.restore();
                return;
            case 11:
                ((oy2) this.b).g(canvas);
                return;
            case 24:
                b(canvas);
                r98 r98Var = (r98) this.c;
                if (r98Var.N != null && r98Var.O != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    r98Var.N.eraseColor(0);
                    r98Var.O.save();
                    r98Var.O.scale(r98Var.N.getWidth() / getMeasuredWidth(), r98Var.N.getHeight() / getMeasuredHeight());
                    b(r98Var.O);
                    r98Var.O.restore();
                    r98Var.M.d();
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
        qc1 qc1Var;
        switch (this.a) {
            case 20:
                oq5 oq5Var = (oq5) ((vn2) this.c).d;
                if (oq5Var != null) {
                    return oq5Var.a(motionEvent, new n85(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 26:
                if ((((ProfileActivity) this.c).C5 == 0.0f && (qc1Var = (qc1) this.b) != null && qc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
                kt0 kt0Var = (kt0) this.c;
                lt0 lt0Var = kt0Var.d;
                if (lt0Var != null) {
                    lt0Var.setChromeTop(Math.max(0, kt0.i0(kt0Var).getBottom() - kt0Var.d.x.top));
                }
                jt0 jt0Var = kt0Var.e;
                if (jt0Var != null) {
                    jt0Var.b();
                    return;
                }
                return;
            case 14:
                super.onLayout(z, i, i2, i3, i4);
                ((u54) this.c).Z();
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                vj6 vj6Var = (vj6) ((vn2) this.c).e;
                if (vj6Var != null) {
                    vj6Var.run();
                    return;
                }
                return;
            case 22:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int E = nu8.E(275.0f, i7, 2);
                bz5 bz5Var = (bz5) this.c;
                FrameLayout frameLayout = bz5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), bz5Var.r.getMeasuredHeight() + E);
                int M = nm.M(139.0f) + nm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - bz5Var.e.getMeasuredWidth()) / 2;
                py0 py0Var = bz5Var.e;
                py0Var.layout(measuredWidth, M, py0Var.getMeasuredWidth() + measuredWidth, bz5Var.e.getMeasuredHeight() + M);
                ajf ajfVar = bz5Var.d;
                ajfVar.layout(0, 0, ajfVar.getMeasuredWidth(), bz5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - bz5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - bz5Var.n.getMeasuredWidth()) / 2;
                u8 u8Var = bz5Var.n;
                u8Var.layout(measuredWidth2, measuredHeight, u8Var.getMeasuredWidth() + measuredWidth2, bz5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - nm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - bz5Var.f.getMeasuredWidth()) / 2;
                TextView textView = bz5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), bz5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = nm.M(4.0f);
                if (!nm.S1()) {
                    i5 = nm.m;
                }
                int i8 = M3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 23:
                int M4 = nm.M(25.0f) + nm.M(150.0f) + nu8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = nm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = nm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = nm.M(16.0f);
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
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + nm.m;
                    a8a a8aVar = secretMediaViewer.n;
                    a8aVar.layout(a8aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + nm.m)) - nm.M(10.0f);
                    an5 an5Var = secretMediaViewer.r;
                    an5Var.layout(an5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.c0 != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + nm.m;
                    km8 km8Var = secretMediaViewer.c0;
                    km8Var.layout(km8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.c0.getRight(), secretMediaViewer.c0.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, nm.n + i9);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(8.0f) + ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(350.0f), 1073741824));
                return;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
                return;
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.b;
                iw2 iw2Var = (iw2) this.c;
                if (iw2Var.O && iw2Var.N) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (nm.q.y - a.getCurrentActionBarHeight()) - nm.m;
                }
                int M2 = nm.M(50.0f);
                if (iw2Var.w != 0) {
                    M = 0;
                } else {
                    M = nm.M(30.0f) + M2;
                }
                if (!iw2Var.I && !iw2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i3 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
            case 19:
                x45 x45Var = (x45) this.c;
                ArrayList arrayList = x45Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(nm.M(14.0f));
                textPaint.setTypeface(nm.o());
                int M3 = nm.M(14.0f);
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    M3 = y69.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i4)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - nm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x45Var.z2.getLayoutParams();
                layoutParams.width = nm.M(12.0f) + min;
                layoutParams.leftMargin = ((size2 - min) / 2) - nm.M(6.0f);
                super.onMeasure(i, i2);
                return;
            case 25:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(2.0f) + ((dv8) this.c).s1, 1073741824));
                return;
            case 29:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                km8 km8Var = secretMediaViewer.c0;
                if (km8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - nm.m;
                    if (secretMediaViewer.W.getVisibility() == 0) {
                        i3 = secretMediaViewer.W.getMeasuredHeight();
                    }
                    km8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i3, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.n, 1073741824));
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
                a95 a95Var = (a95) this.c;
                a95Var.setBounds(0, 0, i, i2);
                a95Var.c(0, nm.M(24.0f) + getPaddingBottom());
                return;
            case 24:
                r98 r98Var = (r98) this.c;
                z65 z65Var = r98Var.L;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    r98Var.N = Bitmap.createBitmap(54, y69.e(i2 * 54, i, 1), Bitmap.Config.ARGB_8888);
                    r98Var.O = new Canvas(r98Var.N);
                    z65Var.b(r98Var.N);
                    z65Var.h = i;
                    z65Var.n = i2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p8a.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 4:
                super.onViewAdded(view);
                if (view instanceof lt0) {
                    view.setOutlineProvider(new cn0(this, (byte) 1));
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
                ((dq4) this.c).invalidate();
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
                ((dq4) this.c).invalidate();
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

    public p8a(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public p8a(sc2 sc2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = sc2Var;
        this.b = new RectF();
    }

    public p8a(c73 c73Var, Context context) {
        super(context);
        this.a = (byte) 12;
        this.c = c73Var;
        this.b = new tz(this, (byte) 9);
    }

    public p8a(fi1 fi1Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = fi1Var;
        this.b = new Paint(1);
    }

    public p8a(cq0 cq0Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = cq0Var;
        this.b = new Paint(1);
    }

    public p8a(ma2 ma2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = ma2Var;
        this.b = new ia2(this, this);
    }

    public p8a(Context context, byte b) {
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
                boolean o = yle.I.o();
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, o ? 0.04f : 0.25f);
                nm.h(colorMatrix, o ? -0.04f : -0.07f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
        }
    }

    public p8a(Activity activity, gkf gkfVar) {
        super(activity);
        this.a = (byte) 27;
        this.c = new RectF();
        this.b = gkfVar;
        gkfVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        sh4.u(15.0f, 2131742664, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(nm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(fj6.M0(2131742665, null));
        addView(textView, euh.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, euh.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public p8a(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.a = (byte) 18;
        this.c = fragmentContextView;
        this.b = new RectF();
    }

    public p8a(vn2 vn2Var, Context context) {
        super(context);
        this.a = (byte) 20;
        this.c = vn2Var;
        this.b = new us2(this, context);
        setClickable(true);
    }

    public p8a(r98 r98Var, Context context) {
        super(context);
        this.a = (byte) 24;
        this.c = r98Var;
        this.b = new Paint();
    }

    public p8a(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 23;
        this.b = textView;
        this.c = textView2;
    }

    public p8a(kt0 kt0Var, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = kt0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public p8a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 29;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public p8a(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public p8a(ig2 ig2Var, Context context) {
        super(context);
        this.a = (byte) 9;
        this.c = ig2Var;
        this.b = new Paint();
    }

    public p8a(oy2 oy2Var, Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.c = oy2Var;
        this.b = oy2Var;
        setWillNotDraw(false);
    }

    public p8a(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 13;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        sh4.u(16.0f, 2131744758, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, euh.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public p8a(u54 u54Var, Context context) {
        super(context);
        this.a = (byte) 14;
        this.c = u54Var;
        this.b = new Paint();
    }

    public p8a(ne9 ne9Var, Context context) {
        super(context);
        this.a = (byte) 28;
        this.c = ne9Var;
        this.b = new Paint(1);
    }
}
