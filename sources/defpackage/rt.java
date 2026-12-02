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
public final class rt extends FrameLayout {
    public final byte a;
    public Object b;
    public Object c;

    public rt(Context context, atb atbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 15:
                super(context);
                this.c = new c45(8);
                this.b = atbVar;
                return;
            default:
                LinearLayout i = nm9.i(context, 1);
                hn hnVar = new hn(context, false, false, false);
                this.b = hnVar;
                int i2 = etb.G6;
                cub.U(hnVar, i2, atbVar);
                hnVar.setTextSize(gl.M(17.0f));
                hnVar.setTypeface(gl.o());
                i.addView(hnVar, vxe.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                cub.X(textView, i2, atbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                i.addView(textView, vxe.r(-2, -2, 1));
                addView(i, vxe.e(-2, -2, 17));
                return;
        }
    }

    public final void b(Canvas canvas) {
        o38 o38Var = (o38) this.c;
        Drawable drawable = o38Var.a;
        if (drawable != null) {
            if (!(drawable instanceof tk7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, o38Var.H);
                float max2 = Math.max(getMeasuredWidth() / o38Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / o38Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(o38Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(o38Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                o38Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                o38Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                o38Var.a.draw(canvas);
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
        atb atbVar;
        Paint paint;
        boolean b1;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r13;
        rf0 rf0Var;
        float f4;
        int o;
        Paint paint2 = null;
        switch (this.a) {
            case 2:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                int i = etb.a7;
                atbVar = ((e) ((po0) this.c).d).resourceProvider;
                paint3.setColor(etb.v0(i, atbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint3);
                return;
            case 3:
                cs0 cs0Var = (cs0) this.c;
                if (cs0Var.s != null && cs0Var.w) {
                    canvas.drawColor(Color.argb((int) (cs0Var.x * 56.0f), 0, 0, 0));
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
                paint4.setColor(etb.v0(etb.a7, ((fh1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint4);
                return;
            case 7:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                dc2 dc2Var = (dc2) this.c;
                int measuredWidth = dc2Var.getMeasuredWidth();
                int i2 = dc2Var.e;
                float x = dc2Var.getX();
                float f5 = dc2Var.d;
                atb atbVar2 = dc2Var.c;
                if (atbVar2 != null) {
                    atbVar2.c(x, f5, measuredWidth, i2);
                } else {
                    etb.q(x, f5, measuredWidth, i2);
                }
                float M = gl.M(18.0f);
                float M2 = gl.M(18.0f);
                if (atbVar2 != null) {
                    paint = atbVar2.e("paintChatActionBackground");
                } else {
                    paint = null;
                }
                if (paint == null) {
                    paint = etb.T0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, M, M2, paint);
                if (atbVar2 != null) {
                    b1 = atbVar2.h();
                } else {
                    b1 = etb.b1();
                }
                if (b1) {
                    float M3 = gl.M(18.0f);
                    float M4 = gl.M(18.0f);
                    if (atbVar2 != null) {
                        paint2 = atbVar2.e("paintChatActionBackgroundDarken");
                    }
                    if (paint2 == null) {
                        paint2 = etb.T0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, M3, M4, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 8:
                super.dispatchDraw(canvas);
                Paint paint5 = (Paint) this.b;
                paint5.setColor(etb.v0(etb.d7, ((rf2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint5);
                return;
            case 12:
                super.dispatchDraw(canvas);
                float M5 = gl.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M5, height, gl.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(pp1.e(4.0f, i3, M5), height, gl.O(1.35f), (Paint) this.c);
                }
                return;
            case 13:
                k34 k34Var = (k34) this.c;
                if (!k34Var.H.v0 && k34Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint6 = new Paint();
                        this.b = paint6;
                        paint6.setShader(new LinearGradient(0.0f, 0.0f, gl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (k34Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, gl.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                c45 c45Var = (c45) this.c;
                c45Var.b(etb.p1(0.65f, etb.v0(etb.d6, (atb) this.b)));
                c45Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 18:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                ea5 ea5Var = (ea5) this.c;
                tc0 tc0Var = ea5Var.K;
                TextView textView = ea5Var.L;
                float f6 = ea5Var.P;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    tc0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - q53.f.getInterpolation(f6);
                    float left = (ea5Var.Q - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((ea5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    tc0Var.setTranslationX(left);
                    textView.setTranslationX(-((ea5Var.R - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 22:
                rp8 rp8Var = (rp8) this.b;
                rp8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = gl.P;
                rectF2.set(0.0f, gl.M(2.0f), getMeasuredWidth(), gl.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint7 = rp8Var.f;
                paint7.setAlpha(((op8) this.c).A1);
                canvas.drawRoundRect(rectF2, gl.M(24.0f) - 1, gl.M(24.0f) - 1, paint7);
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
                    float M6 = gl.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (gl.M(28.0f) - profileActivity.u5)) - M6) - profileActivity.l2();
                    profileActivity.x5.i0(x2, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.x5.setAlpha(profileActivity.x6);
                    canvas.save();
                    float f7 = profileActivity.x6;
                    canvas.scale(f7, f7, profileActivity.x5.r(), profileActivity.x5.s());
                    profileActivity.x5.h(canvas, null);
                    canvas.restore();
                    int i4 = (profileActivity.t5 > f ? 1 : (profileActivity.t5 == f ? 0 : -1));
                    nb1 nb1Var = (nb1) this.b;
                    if (i4 == 0) {
                        if (nb1Var == null) {
                            nb1 nb1Var2 = new nb1(this);
                            this.b = nb1Var2;
                            nb1Var2.h = new bj8(this, (byte) 12);
                        }
                        float M7 = (f2 - profileActivity.t5) * gl.M(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.T != null) {
                            f4 = (gl.M(f3) + textWidth + gl.M(4.0f)) * profileActivity.T.getVisibilityFactor();
                        } else {
                            f4 = f;
                        }
                        float max = Math.max(textWidth, f4) + M7;
                        RectF rectF3 = gl.P;
                        rectF3.set(x2 - gl.M(4.0f), measuredHeight - gl.M(14.0f), x2 + max + gl.M(4.0f), measuredHeight + gl.M(14.0f));
                        nb1 nb1Var3 = (nb1) this.b;
                        nb1Var3.i = r13;
                        nb1Var3.c = r13;
                        nb1Var3.a(rectF3);
                        nb1 nb1Var4 = (nb1) this.b;
                        nb1Var4.n = z;
                        int o2 = yn2.o(-1, 50);
                        nb1Var4.g.setColor((int) r13);
                        rf0 rf0Var2 = nb1Var4.e;
                        if (rf0Var2 != null) {
                            etb.F1(rf0Var2, o2, z);
                        }
                        nb1 nb1Var5 = (nb1) this.b;
                        nb1Var5.c(canvas, nb1Var5.g);
                        rf0 rf0Var3 = nb1Var5.e;
                        if (rf0Var3 != null) {
                            rf0Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (nb1Var != null && (rf0Var = nb1Var.e) != null) {
                        rf0Var.setState(StateSet.NOTHING);
                        rf0Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 24:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                roc rocVar = (roc) this.b;
                rocVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, gl.M(28.0f), gl.M(28.0f), rocVar.b());
                super.dispatchDraw(canvas);
                return;
            case 25:
                Paint paint8 = (Paint) this.b;
                a99 a99Var = (a99) this.c;
                atb atbVar3 = a99Var.l0;
                byte b = a99Var.N0;
                if (b != 1 && b != 2 && b != 4) {
                    o = yn2.f(0.7f, etb.v0(etb.F8, atbVar3), etb.v0(etb.h5, atbVar3));
                } else {
                    o = yn2.o(-1, 30);
                }
                paint8.setColor(o);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - gl.O(6.0f)) / 2.0f;
                float d = a99Var.d();
                RectF rectF5 = gl.P;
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
                    k63 k63Var = (k63) this.c;
                    if (!k63Var.k) {
                        return true;
                    }
                    k63Var.d();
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
                rrb m = oVar.R0.m(getContext());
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
                zm5 zm5Var = (zm5) ((dn2) this.c).c;
                if (zm5Var != null) {
                    return zm5Var.a(motionEvent, new p35(this, (byte) 0));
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
                if (view instanceof z18) {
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
                if (view == ((i6a) this.c).i0 && rl5.b && rl5.f) {
                    for (int i = 0; i < ((i6a) this.c).i0.getChildCount(); i++) {
                        View childAt = ((i6a) this.c).i0.getChildAt(i);
                        if (childAt instanceof r5a) {
                            r5a r5aVar = (r5a) childAt;
                            if (r5aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (r5aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (r5aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (r5aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((r5aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((r5aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(r5aVar.getAnimatedScale(), r5aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof m5a) || (childAt instanceof l5a) || (childAt instanceof n5a)) {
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
            gl.M3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    public final void f(float f) {
        hn hnVar = (hn) this.b;
        hnVar.a();
        hnVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(bze.a(f, 0.0f, 1.0f) * 100.0f))), !ue6.a0, true);
        e71 e71Var = (e71) this.c;
        e71Var.c = f;
        e71Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 11:
                k63 k63Var = (k63) this.c;
                float f = k63Var.v;
                float f2 = rect.bottom;
                if (f != f2 && k63Var.w) {
                    k63Var.v = f2;
                    rt rtVar = k63Var.c;
                    j63 j63Var = k63Var.a;
                    if (!k63Var.r) {
                        float f3 = k63Var.u;
                        int M = gl.M(32.0f);
                        byte b = k63Var.z;
                        if (b == 1 || b == 2) {
                            M = gl.M(24.0f);
                        }
                        float f4 = M;
                        if (j63Var.getMeasuredHeight() + f3 > (rtVar.getMeasuredHeight() - k63Var.v) - f4) {
                            f3 = ((rtVar.getMeasuredHeight() - k63Var.v) - j63Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        j63Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new f63(k63Var, (byte) 1)).setInterpolator(q53.f).start();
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
                ((jn4) this.c).invalidate();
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
                ((q92) this.b).c();
                return;
            case 10:
                super.onAttachedToWindow();
                vx2 vx2Var = (vx2) this.c;
                vx2Var.A.I();
                vx2Var.B.I();
                return;
            case 11:
                super.onAttachedToWindow();
                setTag(2131296353, (fy) this.b);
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
                ((q92) this.b).d();
                return;
            case 10:
                super.onDetachedFromWindow();
                vx2 vx2Var = (vx2) this.c;
                vx2Var.A.K();
                vx2Var.B.K();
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
                ((vx2) this.b).g(canvas);
                return;
            case 21:
                b(canvas);
                o38 o38Var = (o38) this.c;
                if (o38Var.K != null && o38Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    o38Var.K.eraseColor(0);
                    o38Var.L.save();
                    o38Var.L.scale(o38Var.K.getWidth() / getMeasuredWidth(), o38Var.K.getHeight() / getMeasuredHeight());
                    b(o38Var.L);
                    o38Var.L.restore();
                    o38Var.J.d();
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
        nb1 nb1Var;
        switch (this.a) {
            case 17:
                zm5 zm5Var = (zm5) ((dn2) this.c).d;
                if (zm5Var != null) {
                    return zm5Var.a(motionEvent, new p35(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 23:
                if ((((ProfileActivity) this.c).t5 == 0.0f && (nb1Var = (nb1) this.b) != null && nb1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
                cs0 cs0Var = (cs0) this.c;
                ds0 ds0Var = cs0Var.d;
                if (ds0Var != null) {
                    ds0Var.setChromeTop(Math.max(0, cs0.a0(cs0Var).getBottom() - cs0Var.d.x.top));
                }
                bs0 bs0Var = cs0Var.e;
                if (bs0Var != null) {
                    bs0Var.b();
                    return;
                }
                return;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                jf6 jf6Var = (jf6) ((dn2) this.c).e;
                if (jf6Var != null) {
                    jf6Var.run();
                    return;
                }
                return;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int D = zo8.D(275.0f, i7, 2);
                yu5 yu5Var = (yu5) this.c;
                FrameLayout frameLayout = yu5Var.r;
                frameLayout.layout(0, D, frameLayout.getMeasuredWidth(), yu5Var.r.getMeasuredHeight() + D);
                int M = gl.M(139.0f) + gl.M(150.0f) + D;
                int measuredWidth = (getMeasuredWidth() - yu5Var.e.getMeasuredWidth()) / 2;
                kx0 kx0Var = yu5Var.e;
                kx0Var.layout(measuredWidth, M, kx0Var.getMeasuredWidth() + measuredWidth, yu5Var.e.getMeasuredHeight() + M);
                lnc lncVar = yu5Var.d;
                lncVar.layout(0, 0, lncVar.getMeasuredWidth(), yu5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - yu5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - yu5Var.n.getMeasuredWidth()) / 2;
                t8 t8Var = yu5Var.n;
                t8Var.layout(measuredWidth2, measuredHeight, t8Var.getMeasuredWidth() + measuredWidth2, yu5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - gl.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - yu5Var.f.getMeasuredWidth()) / 2;
                TextView textView = yu5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), yu5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = gl.M(4.0f);
                if (!gl.P1()) {
                    i5 = gl.m;
                }
                int i8 = M3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 20:
                int M4 = gl.M(25.0f) + gl.M(150.0f) + zo8.D(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = gl.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = gl.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = gl.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).K3();
                return;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + gl.m;
                    y2a y2aVar = secretMediaViewer.n;
                    y2aVar.layout(y2aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + gl.m)) - gl.M(10.0f);
                    kj5 kj5Var = secretMediaViewer.r;
                    kj5Var.layout(kj5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + gl.m;
                    vg8 vg8Var = secretMediaViewer.Z;
                    vg8Var.layout(vg8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, gl.n + i9);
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
                super.onMeasure(i, zo8.E(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(350.0f), 1073741824));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
                return;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.b;
                rv2 rv2Var = (rv2) this.c;
                if (rv2Var.L && rv2Var.K) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (gl.q.y - a.getCurrentActionBarHeight()) - gl.m;
                }
                int M2 = gl.M(50.0f);
                if (rv2Var.w != 0) {
                    M = 0;
                } else {
                    M = gl.M(30.0f) + M2;
                }
                if (!rv2Var.F && !rv2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i5 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i5, 1073741824));
                return;
            case 16:
                m05 m05Var = (m05) this.c;
                ArrayList arrayList = m05Var.w2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(gl.M(14.0f));
                textPaint.setTypeface(gl.o());
                int M3 = gl.M(14.0f);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    M3 = nm9.v(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i7)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - gl.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m05Var.v2.getLayoutParams();
                layoutParams.width = min;
                layoutParams.leftMargin = (size2 - min) / 2;
                super.onMeasure(i, i2);
                return;
            case 22:
                super.onMeasure(i, zo8.E(2.0f, ((op8) this.c).p1, 1073741824));
                return;
            case 26:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                vg8 vg8Var = secretMediaViewer.Z;
                if (vg8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - gl.m;
                    if (secretMediaViewer.T.getVisibility() == 0) {
                        i6 = secretMediaViewer.T.getMeasuredHeight();
                    }
                    vg8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i6, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.n, 1073741824));
                    return;
                }
                return;
            case 29:
                int size3 = View.MeasureSpec.getSize(i) - gl.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size3 > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint2 = new TextPaint(textView.getPaint());
                    textPaint2.setTextSize(gl.M(12.0f));
                    float measureText = textPaint2.measureText(text, 0, text.length());
                    float f7 = size3;
                    if (measureText > f7) {
                        textPaint2.setTextSize(gl.M(11.0f));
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
                    layoutParams2.topMargin = gl.M(f3);
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams();
                    if (i4 == 2) {
                        f6 = 4.0f;
                    }
                    layoutParams3.topMargin = gl.M(f6);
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
                c45 c45Var = (c45) this.c;
                c45Var.setBounds(0, 0, i, i2);
                c45Var.c(0, gl.M(24.0f) + getPaddingBottom());
                return;
            case 21:
                o38 o38Var = (o38) this.c;
                c25 c25Var = o38Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    o38Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    o38Var.L = new Canvas(o38Var.K);
                    c25Var.a(o38Var.K);
                    c25Var.b(i, i2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rt.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 3:
                super.onViewAdded(view);
                if (view instanceof ds0) {
                    view.setOutlineProvider(new ol0(this, (byte) 1));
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
                ((jn4) this.c).invalidate();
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
                ((jn4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public rt(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public rt(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public rt(dc2 dc2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = dc2Var;
        this.b = new RectF();
    }

    public rt(k63 k63Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.c = k63Var;
        this.b = new fy(this, (byte) 8);
    }

    public rt(fh1 fh1Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = fh1Var;
        this.b = new Paint(1);
    }

    public rt(po0 po0Var, Activity activity) {
        super(activity);
        this.a = (byte) 2;
        this.c = po0Var;
        this.b = new Paint(1);
    }

    public rt(u92 u92Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = u92Var;
        this.b = new q92(this, this);
    }

    public rt(Activity activity, roc rocVar) {
        super(activity);
        this.a = (byte) 24;
        this.c = new RectF();
        this.b = rocVar;
        rocVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        nf4.v(15.0f, 2131742893, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(gl.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(ue6.M0(2131742894, null));
        addView(textView, vxe.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, vxe.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public rt(dn2 dn2Var, Context context) {
        super(context);
        this.a = (byte) 17;
        this.c = dn2Var;
        this.b = new v2c(this, context);
        setClickable(true);
    }

    public rt(o38 o38Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = o38Var;
        this.b = new Paint();
    }

    public rt(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 20;
        this.b = textView;
        this.c = textView2;
    }

    public rt(cs0 cs0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.c = cs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public rt(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 26;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public rt(i6a i6aVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.c = i6aVar;
        this.b = new Rect();
    }

    public rt(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public rt(rf2 rf2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = rf2Var;
        this.b = new Paint();
    }

    public rt(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 12;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        nf4.v(16.0f, 2131744979, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, vxe.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public rt(vx2 vx2Var, Activity activity) {
        super(activity);
        this.a = (byte) 10;
        this.c = vx2Var;
        this.b = vx2Var;
        setWillNotDraw(false);
    }

    public rt(Context context) {
        super(context);
        this.a = (byte) 29;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, vxe.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, vxe.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public rt(a99 a99Var, Context context) {
        super(context);
        this.a = (byte) 25;
        this.c = a99Var;
        this.b = new Paint(1);
    }
}
