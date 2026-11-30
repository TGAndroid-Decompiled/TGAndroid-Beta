package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;
public final class st extends FrameLayout {
    public final byte a;
    public Object b;
    public Object c;

    public st(Context context, trb trbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 15:
                super(context);
                this.c = new f35(8);
                this.b = trbVar;
                return;
            default:
                LinearLayout i = jl9.i(context, 1);
                in inVar = new in(context, false, false, false);
                this.b = inVar;
                int i2 = xrb.G6;
                vsb.U(inVar, i2, trbVar);
                inVar.setTextSize(hl.M(17.0f));
                inVar.setTypeface(hl.o());
                i.addView(inVar, rwe.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                vsb.X(textView, i2, trbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                i.addView(textView, rwe.r(-2, -2, 1));
                addView(i, rwe.e(-2, -2, 17));
                return;
        }
    }

    public final void b(Canvas canvas) {
        k28 k28Var = (k28) this.c;
        Drawable drawable = k28Var.a;
        if (drawable != null) {
            if (!(drawable instanceof sj7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, k28Var.H);
                float max2 = Math.max(getMeasuredWidth() / k28Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / k28Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(k28Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(k28Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                k28Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                k28Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                k28Var.a.draw(canvas);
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
        trb trbVar;
        Paint paint;
        boolean b1;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r13;
        hf0 hf0Var;
        float f4;
        int o;
        Paint paint2 = null;
        switch (this.a) {
            case 2:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                int i = xrb.a7;
                trbVar = ((e) ((eo0) this.c).d).resourceProvider;
                paint3.setColor(xrb.v0(i, trbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint3);
                return;
            case 3:
                rr0 rr0Var = (rr0) this.c;
                if (rr0Var.s != null && rr0Var.w) {
                    canvas.drawColor(Color.argb((int) (rr0Var.x * 56.0f), 0, 0, 0));
                }
                super.dispatchDraw(canvas);
                return;
            case 4:
            case 6:
            case 9:
            case 10:
            case 11:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            default:
                super.dispatchDraw(canvas);
                return;
            case 5:
                super.dispatchDraw(canvas);
                Paint paint4 = (Paint) this.b;
                paint4.setColor(xrb.v0(xrb.a7, ((tg1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint4);
                return;
            case 7:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                kb2 kb2Var = (kb2) this.c;
                int measuredWidth = kb2Var.getMeasuredWidth();
                int i2 = kb2Var.e;
                float x = kb2Var.getX();
                float f5 = kb2Var.d;
                trb trbVar2 = kb2Var.c;
                if (trbVar2 != null) {
                    trbVar2.b(x, f5, measuredWidth, i2);
                } else {
                    xrb.q(x, f5, measuredWidth, i2);
                }
                float M = hl.M(18.0f);
                float M2 = hl.M(18.0f);
                if (trbVar2 != null) {
                    paint = trbVar2.d("paintChatActionBackground");
                } else {
                    paint = null;
                }
                if (paint == null) {
                    paint = xrb.T0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, M, M2, paint);
                if (trbVar2 != null) {
                    b1 = trbVar2.g();
                } else {
                    b1 = xrb.b1();
                }
                if (b1) {
                    float M3 = hl.M(18.0f);
                    float M4 = hl.M(18.0f);
                    if (trbVar2 != null) {
                        paint2 = trbVar2.d("paintChatActionBackgroundDarken");
                    }
                    if (paint2 == null) {
                        paint2 = xrb.T0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, M3, M4, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 8:
                super.dispatchDraw(canvas);
                Paint paint5 = (Paint) this.b;
                paint5.setColor(xrb.v0(xrb.d7, ((ye2) this.c).J0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint5);
                return;
            case 12:
                super.dispatchDraw(canvas);
                float M5 = hl.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M5, height, hl.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(dp1.e(4.0f, i3, M5), height, hl.O(1.35f), (Paint) this.c);
                }
                return;
            case 13:
                o24 o24Var = (o24) this.c;
                if (!o24Var.H.v0 && o24Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint6 = new Paint();
                        this.b = paint6;
                        paint6.setShader(new LinearGradient(0.0f, 0.0f, hl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (o24Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, hl.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                f35 f35Var = (f35) this.c;
                f35Var.b(xrb.p1(0.65f, xrb.v0(xrb.d6, (trb) this.b)));
                f35Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 18:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                h95 h95Var = (h95) this.c;
                jc0 jc0Var = h95Var.K;
                TextView textView = h95Var.L;
                float f6 = h95Var.P;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    jc0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - v43.f.getInterpolation(f6);
                    float left = (h95Var.Q - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((h95Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    jc0Var.setTranslationX(left);
                    textView.setTranslationX(-((h95Var.R - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 22:
                lo8 lo8Var = (lo8) this.b;
                lo8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = hl.P;
                rectF2.set(0.0f, hl.M(2.0f), getMeasuredWidth(), hl.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint7 = lo8Var.f;
                paint7.setAlpha(((io8) this.c).E1);
                canvas.drawRoundRect(rectF2, hl.M(24.0f) - 1, hl.M(24.0f) - 1, paint7);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 23:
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
                if (profileActivity.v5 && profileActivity.x6 != f && profileActivity.t5 != f2) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M6 = hl.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (hl.M(28.0f) - profileActivity.u5)) - M6) - profileActivity.k2();
                    profileActivity.x5.i0(x2, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.x5.setAlpha(profileActivity.x6);
                    canvas.save();
                    float f7 = profileActivity.x6;
                    canvas.scale(f7, f7, profileActivity.x5.r(), profileActivity.x5.s());
                    profileActivity.x5.h(canvas, null);
                    canvas.restore();
                    int i4 = (profileActivity.t5 > f ? 1 : (profileActivity.t5 == f ? 0 : -1));
                    bb1 bb1Var = (bb1) this.b;
                    if (i4 == 0) {
                        if (bb1Var == null) {
                            bb1 bb1Var2 = new bb1(this);
                            this.b = bb1Var2;
                            bb1Var2.h = new hk8(this, (byte) 8);
                        }
                        float M7 = (f2 - profileActivity.t5) * hl.M(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.T != null) {
                            f4 = (hl.M(f3) + textWidth + hl.M(4.0f)) * profileActivity.T.getVisibilityFactor();
                        } else {
                            f4 = f;
                        }
                        float max = Math.max(textWidth, f4) + M7;
                        RectF rectF3 = hl.P;
                        rectF3.set(x2 - hl.M(4.0f), measuredHeight - hl.M(14.0f), x2 + max + hl.M(4.0f), measuredHeight + hl.M(14.0f));
                        bb1 bb1Var3 = (bb1) this.b;
                        bb1Var3.i = r13;
                        bb1Var3.c = r13;
                        bb1Var3.a(rectF3);
                        bb1 bb1Var4 = (bb1) this.b;
                        bb1Var4.n = z;
                        int o2 = fn2.o(-1, 50);
                        bb1Var4.g.setColor((int) r13);
                        hf0 hf0Var2 = bb1Var4.e;
                        if (hf0Var2 != null) {
                            xrb.F1(hf0Var2, o2, z);
                        }
                        bb1 bb1Var5 = (bb1) this.b;
                        bb1Var5.c(canvas, bb1Var5.g);
                        hf0 hf0Var3 = bb1Var5.e;
                        if (hf0Var3 != null) {
                            hf0Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (bb1Var != null && (hf0Var = bb1Var.e) != null) {
                        hf0Var.setState(StateSet.NOTHING);
                        hf0Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 24:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                jnc jncVar = (jnc) this.b;
                jncVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, hl.M(28.0f), hl.M(28.0f), jncVar.b());
                super.dispatchDraw(canvas);
                return;
            case 25:
                Paint paint8 = (Paint) this.b;
                w79 w79Var = (w79) this.c;
                trb trbVar3 = w79Var.l0;
                byte b = w79Var.N0;
                if (b != 1 && b != 2 && b != 4) {
                    o = fn2.f(0.7f, xrb.v0(xrb.F8, trbVar3), xrb.v0(xrb.h5, trbVar3));
                } else {
                    o = fn2.o(-1, 30);
                }
                paint8.setColor(o);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - hl.O(6.0f)) / 2.0f;
                float d = w79Var.d();
                RectF rectF5 = hl.P;
                rectF5.set(measuredWidth2 - measuredWidth3, (measuredHeight2 - measuredWidth3) - d, measuredWidth2 + measuredWidth3, measuredHeight2 + measuredWidth3 + d);
                canvas.save();
                canvas.scale(childAt.getScaleX(), childAt.getScaleY(), measuredWidth2, measuredHeight2);
                canvas.drawRoundRect(rectF5, measuredWidth3, measuredWidth3, paint8);
                canvas.restore();
                canvas.save();
                canvas.translate(0.0f, d);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        switch (this.a) {
            case 11:
                if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4) {
                    p53 p53Var = (p53) this.c;
                    if (!p53Var.k) {
                        return true;
                    }
                    p53Var.d();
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
            case 11:
                return;
            default:
                super.dispatchSetPressed(z);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                o oVar = (o) this.c;
                jqb m = oVar.R0.m(getContext());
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
            case 15:
                super.dispatchTouchEvent(motionEvent);
                return true;
            case 17:
                cm5 cm5Var = (cm5) ((km2) this.c).c;
                if (cm5Var != null) {
                    return cm5Var.a(motionEvent, new s25(this, (byte) 0));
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
            case 10:
                if (view instanceof u08) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 23:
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
            case 26:
                if (view == ((SecretMediaViewer) this.b).x || !super.drawChild(canvas, view, j)) {
                    return false;
                }
                return true;
            case 27:
                if (view == ((f5a) this.c).i0 && uk5.b && uk5.f) {
                    for (int i = 0; i < ((f5a) this.c).i0.getChildCount(); i++) {
                        View childAt = ((f5a) this.c).i0.getChildAt(i);
                        if (childAt instanceof o4a) {
                            o4a o4aVar = (o4a) childAt;
                            if (o4aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (o4aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (o4aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (o4aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((o4aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((o4aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(o4aVar.getAnimatedScale(), o4aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof j4a) || (childAt instanceof i4a) || (childAt instanceof k4a)) {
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

    public final void e(int i, CharSequence charSequence, boolean z) {
        ImageView imageView = (ImageView) this.b;
        if (z) {
            hl.M3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    public final void f(float f) {
        in inVar = (in) this.b;
        inVar.a();
        inVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(xxe.a(f, 0.0f, 1.0f) * 100.0f))), !xd6.a0, true);
        t61 t61Var = (t61) this.c;
        t61Var.c = f;
        t61Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 11:
                p53 p53Var = (p53) this.c;
                float f = p53Var.v;
                float f2 = rect.bottom;
                if (f != f2 && p53Var.w) {
                    p53Var.v = f2;
                    st stVar = p53Var.c;
                    o53 o53Var = p53Var.a;
                    if (!p53Var.r) {
                        float f3 = p53Var.u;
                        int M = hl.M(32.0f);
                        byte b = p53Var.z;
                        if (b == 1 || b == 2) {
                            M = hl.M(24.0f);
                        }
                        float f4 = M;
                        if (o53Var.getMeasuredHeight() + f3 > (stVar.getMeasuredHeight() - p53Var.v) - f4) {
                            f3 = ((stVar.getMeasuredHeight() - p53Var.v) - o53Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        o53Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new k53(p53Var, (byte) 1)).setInterpolator(v43.f).start();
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
            case 14:
                super.invalidate();
                ((mm4) this.c).invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 6:
                super.onAttachedToWindow();
                ((w82) this.b).c();
                return;
            case 10:
                super.onAttachedToWindow();
                cx2 cx2Var = (cx2) this.c;
                cx2Var.A.I();
                cx2Var.B.I();
                return;
            case 11:
                super.onAttachedToWindow();
                setTag(2131296353, (s10) this.b);
                return;
            case 23:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).x5.I();
                return;
            case 26:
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
            case 6:
                super.onDetachedFromWindow();
                ((w82) this.b).d();
                return;
            case 10:
                super.onDetachedFromWindow();
                cx2 cx2Var = (cx2) this.c;
                cx2Var.A.K();
                cx2Var.B.K();
                return;
            case 11:
                super.onDetachedFromWindow();
                setTag(2131296353, null);
                return;
            case 23:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).x5.K();
                return;
            case 26:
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
            case 10:
                ((cx2) this.b).g(canvas);
                return;
            case 21:
                b(canvas);
                k28 k28Var = (k28) this.c;
                if (k28Var.K != null && k28Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    k28Var.K.eraseColor(0);
                    k28Var.L.save();
                    k28Var.L.scale(k28Var.K.getWidth() / getMeasuredWidth(), k28Var.K.getHeight() / getMeasuredHeight());
                    b(k28Var.L);
                    k28Var.L.restore();
                    k28Var.J.d();
                    return;
                }
                return;
            case 26:
                ((SecretMediaViewer) this.b).g(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        bb1 bb1Var;
        switch (this.a) {
            case 17:
                cm5 cm5Var = (cm5) ((km2) this.c).d;
                if (cm5Var != null) {
                    return cm5Var.a(motionEvent, new s25(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 23:
                if ((((ProfileActivity) this.c).t5 == 0.0f && (bb1Var = (bb1) this.b) != null && bb1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                rr0 rr0Var = (rr0) this.c;
                sr0 sr0Var = rr0Var.d;
                if (sr0Var != null) {
                    sr0Var.setChromeTop(Math.max(0, rr0.Z(rr0Var).getBottom() - rr0Var.d.x.top));
                }
                qr0 qr0Var = rr0Var.e;
                if (qr0Var != null) {
                    qr0Var.b();
                    return;
                }
                return;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                me6 me6Var = (me6) ((km2) this.c).e;
                if (me6Var != null) {
                    me6Var.run();
                    return;
                }
                return;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int D = tn8.D(275.0f, i7, 2);
                bu5 bu5Var = (bu5) this.c;
                FrameLayout frameLayout = bu5Var.r;
                frameLayout.layout(0, D, frameLayout.getMeasuredWidth(), bu5Var.r.getMeasuredHeight() + D);
                int M = hl.M(139.0f) + hl.M(150.0f) + D;
                int measuredWidth = (getMeasuredWidth() - bu5Var.e.getMeasuredWidth()) / 2;
                zw0 zw0Var = bu5Var.e;
                zw0Var.layout(measuredWidth, M, zw0Var.getMeasuredWidth() + measuredWidth, bu5Var.e.getMeasuredHeight() + M);
                emc emcVar = bu5Var.d;
                emcVar.layout(0, 0, emcVar.getMeasuredWidth(), bu5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - bu5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - bu5Var.n.getMeasuredWidth()) / 2;
                t8 t8Var = bu5Var.n;
                t8Var.layout(measuredWidth2, measuredHeight, t8Var.getMeasuredWidth() + measuredWidth2, bu5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - hl.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - bu5Var.f.getMeasuredWidth()) / 2;
                TextView textView = bu5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), bu5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = hl.M(4.0f);
                if (!hl.P1()) {
                    i5 = hl.m;
                }
                int i8 = M3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 20:
                int M4 = hl.M(25.0f) + hl.M(150.0f) + tn8.D(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = hl.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = hl.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = hl.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).J3();
                return;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + hl.m;
                    v1a v1aVar = secretMediaViewer.n;
                    v1aVar.layout(v1aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + hl.m)) - hl.M(10.0f);
                    ni5 ni5Var = secretMediaViewer.r;
                    ni5Var.layout(ni5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + hl.m;
                    qf8 qf8Var = secretMediaViewer.Z;
                    qf8Var.layout(qf8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, hl.n + i9);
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
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        float f3;
        float f4;
        float f5;
        StaticLayout staticLayout;
        float f6 = 8.0f;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                super.onMeasure(i, tn8.E(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(350.0f), 1073741824));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
                return;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.b;
                yu2 yu2Var = (yu2) this.c;
                if (yu2Var.L && yu2Var.K) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (hl.q.y - a.getCurrentActionBarHeight()) - hl.m;
                }
                int M2 = hl.M(50.0f);
                if (yu2Var.w != 0) {
                    M = 0;
                } else {
                    M = hl.M(30.0f) + M2;
                }
                if (!yu2Var.F && !yu2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i5 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i5, 1073741824));
                return;
            case 16:
                qz4 qz4Var = (qz4) this.c;
                ArrayList arrayList = qz4Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(hl.M(14.0f));
                textPaint.setTypeface(hl.o());
                int M3 = hl.M(14.0f);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    M3 = jl9.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i7)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - hl.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qz4Var.z2.getLayoutParams();
                layoutParams.width = min;
                layoutParams.leftMargin = (size2 - min) / 2;
                super.onMeasure(i, i2);
                return;
            case 22:
                super.onMeasure(i, tn8.E(2.0f, ((io8) this.c).t1, 1073741824));
                return;
            case 26:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                qf8 qf8Var = secretMediaViewer.Z;
                if (qf8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - hl.m;
                    if (secretMediaViewer.T.getVisibility() == 0) {
                        i6 = secretMediaViewer.T.getMeasuredHeight();
                    }
                    qf8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i6, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.n, 1073741824));
                    return;
                }
                return;
            case 29:
                int size3 = View.MeasureSpec.getSize(i) - hl.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size3 > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint2 = new TextPaint(textView.getPaint());
                    textPaint2.setTextSize(hl.M(12.0f));
                    float measureText = textPaint2.measureText(text, 0, text.length());
                    float f7 = size3;
                    if (measureText > f7) {
                        textPaint2.setTextSize(hl.M(11.0f));
                        String[] split = text.toString().split("\\s+");
                        int length = split.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                if (textPaint2.measureText(split[i8]) > f7) {
                                    staticLayout = null;
                                    f4 = f7;
                                    f5 = 12.0f;
                                    i3 = 1;
                                } else {
                                    i8++;
                                }
                            } else {
                                f4 = f7;
                                f5 = 12.0f;
                                i3 = 1;
                                staticLayout = new StaticLayout(text, textPaint2, size3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                            }
                        }
                        if (staticLayout != null && staticLayout.getLineCount() <= 2) {
                            i4 = 2;
                            f = 11.0f;
                        } else {
                            f = Math.max(8.0f, (f4 * f5) / measureText);
                            i4 = i3;
                        }
                    } else {
                        i3 = 1;
                        i4 = 1;
                        f = 12.0f;
                    }
                    textView.setTextSize(i3, f);
                    textView.setMaxLines(i4);
                    if (i4 == i3) {
                        z = i3;
                    } else {
                        z = false;
                    }
                    textView.setSingleLine(z);
                    if (i4 == 2) {
                        f2 = 0.85f;
                    } else {
                        f2 = 1.0f;
                    }
                    textView.setLineSpacing(0.0f, f2);
                    if (i4 != 2) {
                        z2 = i3;
                    }
                    textView.setIncludeFontPadding(z2);
                    if (i4 == 2) {
                        f3 = 29.0f;
                    } else {
                        f3 = 35.0f;
                    }
                    layoutParams2.topMargin = hl.M(f3);
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams();
                    if (i4 == 2) {
                        f6 = 4.0f;
                    }
                    layoutParams3.topMargin = hl.M(f6);
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 15:
                super.onSizeChanged(i, i2, i3, i4);
                f35 f35Var = (f35) this.c;
                f35Var.setBounds(0, 0, i, i2);
                f35Var.c(0, hl.M(24.0f) + getPaddingBottom());
                return;
            case 21:
                k28 k28Var = (k28) this.c;
                f15 f15Var = k28Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    k28Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    k28Var.L = new Canvas(k28Var.K);
                    f15Var.a(k28Var.K);
                    f15Var.b(i, i2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 3:
                super.onViewAdded(view);
                if (view instanceof sr0) {
                    view.setOutlineProvider(new dl0(this, (byte) 1));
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
            case 21:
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
            case 14:
                super.setTranslationX(f);
                ((mm4) this.c).invalidate();
                return;
            default:
                super.setTranslationX(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 14:
                super.setTranslationY(f);
                ((mm4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public st(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public st(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public st(kb2 kb2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = kb2Var;
        this.b = new RectF();
    }

    public st(p53 p53Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.c = p53Var;
        this.b = new s10(this, (byte) 8);
    }

    public st(tg1 tg1Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = tg1Var;
        this.b = new Paint(1);
    }

    public st(eo0 eo0Var, Activity activity) {
        super(activity);
        this.a = (byte) 2;
        this.c = eo0Var;
        this.b = new Paint(1);
    }

    public st(a92 a92Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = a92Var;
        this.b = new w82(this, this);
    }

    public st(Activity activity, jnc jncVar) {
        super(activity);
        this.a = (byte) 24;
        this.c = new RectF();
        this.b = jncVar;
        jncVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        se4.v(15.0f, 2131742898, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(hl.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(xd6.M0(2131742899, null));
        addView(textView, rwe.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, rwe.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public st(km2 km2Var, Context context) {
        super(context);
        this.a = (byte) 17;
        this.c = km2Var;
        this.b = new m1c(this, context);
        setClickable(true);
    }

    public st(k28 k28Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = k28Var;
        this.b = new Paint();
    }

    public st(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 20;
        this.b = textView;
        this.c = textView2;
    }

    public st(rr0 rr0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.c = rr0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public st(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 26;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public st(f5a f5aVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.c = f5aVar;
        this.b = new Rect();
    }

    public st(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public st(ye2 ye2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = ye2Var;
        this.b = new Paint();
    }

    public st(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 12;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        se4.v(16.0f, 2131744984, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, rwe.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public st(cx2 cx2Var, Activity activity) {
        super(activity);
        this.a = (byte) 10;
        this.c = cx2Var;
        this.b = cx2Var;
        setWillNotDraw(false);
    }

    public st(Context context) {
        super(context);
        this.a = (byte) 29;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, rwe.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, rwe.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public st(w79 w79Var, Context context) {
        super(context);
        this.a = (byte) 25;
        this.c = w79Var;
        this.b = new Paint(1);
    }
}
