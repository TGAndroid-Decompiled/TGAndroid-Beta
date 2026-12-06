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
public final class ku extends FrameLayout {
    public final byte a;
    public Object b;
    public Object c;

    public ku(Context context, nvb nvbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 15:
                super(context);
                this.c = new m55(8);
                this.b = nvbVar;
                return;
            default:
                LinearLayout j = to9.j(context, 1);
                ao aoVar = new ao(context, false, false, false);
                this.b = aoVar;
                int i = svb.G6;
                qwb.U(aoVar, i, nvbVar);
                aoVar.setTextSize(ul.M(17.0f));
                aoVar.setTypeface(ul.o());
                j.addView(aoVar, n0f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                qwb.X(textView, i, nvbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, n0f.r(-2, -2, 1));
                addView(j, n0f.e(-2, -2, 17));
                return;
        }
    }

    public final void b(Canvas canvas) {
        v58 v58Var = (v58) this.c;
        Drawable drawable = v58Var.a;
        if (drawable != null) {
            if (!(drawable instanceof em7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, v58Var.H);
                float max2 = Math.max(getMeasuredWidth() / v58Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / v58Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(v58Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(v58Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                v58Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                v58Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                v58Var.a.draw(canvas);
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
        nvb nvbVar;
        Paint paint;
        boolean d1;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r13;
        kg0 kg0Var;
        float f4;
        int o;
        Paint paint2 = null;
        switch (this.a) {
            case 2:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                int i = svb.a7;
                nvbVar = ((e) ((hp0) this.c).d).resourceProvider;
                paint3.setColor(svb.w0(i, nvbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint3);
                return;
            case 3:
                us0 us0Var = (us0) this.c;
                if (us0Var.s != null && us0Var.w) {
                    canvas.drawColor(Color.argb((int) (us0Var.x * 56.0f), 0, 0, 0));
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
                paint4.setColor(svb.w0(svb.a7, ((yh1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint4);
                return;
            case 7:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                vc2 vc2Var = (vc2) this.c;
                int measuredWidth = vc2Var.getMeasuredWidth();
                int i2 = vc2Var.e;
                float x = vc2Var.getX();
                float f5 = vc2Var.d;
                nvb nvbVar2 = vc2Var.c;
                if (nvbVar2 != null) {
                    nvbVar2.c(x, f5, measuredWidth, i2);
                } else {
                    svb.q(x, f5, measuredWidth, i2);
                }
                float M = ul.M(18.0f);
                float M2 = ul.M(18.0f);
                if (nvbVar2 != null) {
                    paint = nvbVar2.e("paintChatActionBackground");
                } else {
                    paint = null;
                }
                if (paint == null) {
                    paint = svb.U0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, M, M2, paint);
                if (nvbVar2 != null) {
                    d1 = nvbVar2.h();
                } else {
                    d1 = svb.d1();
                }
                if (d1) {
                    float M3 = ul.M(18.0f);
                    float M4 = ul.M(18.0f);
                    if (nvbVar2 != null) {
                        paint2 = nvbVar2.e("paintChatActionBackgroundDarken");
                    }
                    if (paint2 == null) {
                        paint2 = svb.U0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, M3, M4, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 8:
                super.dispatchDraw(canvas);
                Paint paint5 = (Paint) this.b;
                paint5.setColor(svb.w0(svb.d7, ((jg2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint5);
                return;
            case 12:
                super.dispatchDraw(canvas);
                float M5 = ul.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M5, height, ul.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(iq1.g(4.0f, i3, M5), height, ul.O(1.35f), (Paint) this.c);
                }
                return;
            case 13:
                k44 k44Var = (k44) this.c;
                if (!k44Var.H.v0 && k44Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint6 = new Paint();
                        this.b = paint6;
                        paint6.setShader(new LinearGradient(0.0f, 0.0f, ul.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (k44Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, ul.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                m55 m55Var = (m55) this.c;
                m55Var.b(svb.r1(0.65f, svb.w0(svb.d6, (nvb) this.b)));
                m55Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 18:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                ob5 ob5Var = (ob5) this.c;
                md0 md0Var = ob5Var.K;
                TextView textView = ob5Var.L;
                float f6 = ob5Var.P;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    md0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - n63.f.getInterpolation(f6);
                    float left = (ob5Var.Q - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((ob5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    md0Var.setTranslationX(left);
                    textView.setTranslationX(-((ob5Var.R - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 22:
                wr8 wr8Var = (wr8) this.b;
                wr8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = ul.P;
                rectF2.set(0.0f, ul.M(2.0f), getMeasuredWidth(), ul.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint7 = wr8Var.f;
                paint7.setAlpha(((tr8) this.c).A1);
                canvas.drawRoundRect(rectF2, ul.M(24.0f) - 1, ul.M(24.0f) - 1, paint7);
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
                if (profileActivity.v5 && profileActivity.Q6 != f && profileActivity.t5 != f2) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float M6 = ul.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (ul.M(28.0f) - profileActivity.u5)) - M6) - profileActivity.u2();
                    profileActivity.x5.i0(x2, measuredHeight - (M6 / 2.0f), M6, M6);
                    profileActivity.x5.setAlpha(profileActivity.Q6);
                    canvas.save();
                    float f7 = profileActivity.Q6;
                    canvas.scale(f7, f7, profileActivity.x5.r(), profileActivity.x5.s());
                    profileActivity.x5.h(canvas, null);
                    canvas.restore();
                    int i4 = (profileActivity.t5 > f ? 1 : (profileActivity.t5 == f ? 0 : -1));
                    fc1 fc1Var = (fc1) this.b;
                    if (i4 == 0) {
                        if (fc1Var == null) {
                            fc1 fc1Var2 = new fc1(this);
                            this.b = fc1Var2;
                            fc1Var2.h = new dk8(this, (byte) 17);
                        }
                        float M7 = (f2 - profileActivity.t5) * ul.M(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.T != null) {
                            f4 = (ul.M(f3) + textWidth + ul.M(4.0f)) * profileActivity.T.getVisibilityFactor();
                        } else {
                            f4 = f;
                        }
                        float max = Math.max(textWidth, f4) + M7;
                        RectF rectF3 = ul.P;
                        rectF3.set(x2 - ul.M(4.0f), measuredHeight - ul.M(14.0f), x2 + max + ul.M(4.0f), measuredHeight + ul.M(14.0f));
                        fc1 fc1Var3 = (fc1) this.b;
                        fc1Var3.i = r13;
                        fc1Var3.c = r13;
                        fc1Var3.a(rectF3);
                        fc1 fc1Var4 = (fc1) this.b;
                        fc1Var4.n = z;
                        int o2 = qo2.o(-1, 50);
                        fc1Var4.g.setColor((int) r13);
                        kg0 kg0Var2 = fc1Var4.e;
                        if (kg0Var2 != null) {
                            svb.H1(kg0Var2, o2, z);
                        }
                        fc1 fc1Var5 = (fc1) this.b;
                        fc1Var5.c(canvas, fc1Var5.g);
                        kg0 kg0Var3 = fc1Var5.e;
                        if (kg0Var3 != null) {
                            kg0Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (fc1Var != null && (kg0Var = fc1Var.e) != null) {
                        kg0Var.setState(StateSet.NOTHING);
                        kg0Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 24:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                irc ircVar = (irc) this.b;
                ircVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, ul.M(28.0f), ul.M(28.0f), ircVar.b());
                super.dispatchDraw(canvas);
                return;
            case 25:
                Paint paint8 = (Paint) this.b;
                ib9 ib9Var = (ib9) this.c;
                nvb nvbVar3 = ib9Var.l0;
                byte b = ib9Var.N0;
                if (b != 1 && b != 2 && b != 4) {
                    o = qo2.f(0.7f, svb.w0(svb.F8, nvbVar3), svb.w0(svb.h5, nvbVar3));
                } else {
                    o = qo2.o(-1, 30);
                }
                paint8.setColor(o);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - ul.O(6.0f)) / 2.0f;
                float d = ib9Var.d();
                RectF rectF5 = ul.P;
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
                    h73 h73Var = (h73) this.c;
                    if (!h73Var.k) {
                        return true;
                    }
                    h73Var.d();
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
                eub m = oVar.R0.m(getContext());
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
                io5 io5Var = (io5) ((vn2) this.c).c;
                if (io5Var != null) {
                    return io5Var.a(motionEvent, new z45(this, (byte) 0));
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
                if (view instanceof d48) {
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
                if (view == ((r8a) this.c).i0 && an5.b && an5.f) {
                    for (int i = 0; i < ((r8a) this.c).i0.getChildCount(); i++) {
                        View childAt = ((r8a) this.c).i0.getChildAt(i);
                        if (childAt instanceof a8a) {
                            a8a a8aVar = (a8a) childAt;
                            if (a8aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (a8aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (a8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (a8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((a8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((a8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(a8aVar.getAnimatedScale(), a8aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof v7a) || (childAt instanceof u7a) || (childAt instanceof w7a)) {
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
            ul.N3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    public final void f(float f) {
        ao aoVar = (ao) this.b;
        aoVar.a();
        aoVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(t1f.a(f, 0.0f, 1.0f) * 100.0f))), !fg6.a0, true);
        w71 w71Var = (w71) this.c;
        w71Var.c = f;
        w71Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 11:
                h73 h73Var = (h73) this.c;
                float f = h73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && h73Var.w) {
                    h73Var.v = f2;
                    ku kuVar = h73Var.c;
                    g73 g73Var = h73Var.a;
                    if (!h73Var.r) {
                        float f3 = h73Var.u;
                        int M = ul.M(32.0f);
                        byte b = h73Var.z;
                        if (b == 1 || b == 2) {
                            M = ul.M(24.0f);
                        }
                        float f4 = M;
                        if (g73Var.getMeasuredHeight() + f3 > (kuVar.getMeasuredHeight() - h73Var.v) - f4) {
                            f3 = ((kuVar.getMeasuredHeight() - h73Var.v) - g73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        g73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new c73(h73Var, (byte) 1)).setInterpolator(n63.f).start();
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
                ((oo4) this.c).invalidate();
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
                ((ia2) this.b).c();
                return;
            case 10:
                super.onAttachedToWindow();
                ty2 ty2Var = (ty2) this.c;
                ty2Var.A.I();
                ty2Var.B.I();
                return;
            case 11:
                super.onAttachedToWindow();
                setTag(2131296353, (yy) this.b);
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
                ((ia2) this.b).d();
                return;
            case 10:
                super.onDetachedFromWindow();
                ty2 ty2Var = (ty2) this.c;
                ty2Var.A.K();
                ty2Var.B.K();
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
                ((ty2) this.b).g(canvas);
                return;
            case 21:
                b(canvas);
                v58 v58Var = (v58) this.c;
                if (v58Var.K != null && v58Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    v58Var.K.eraseColor(0);
                    v58Var.L.save();
                    v58Var.L.scale(v58Var.K.getWidth() / getMeasuredWidth(), v58Var.K.getHeight() / getMeasuredHeight());
                    b(v58Var.L);
                    v58Var.L.restore();
                    v58Var.J.d();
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
        fc1 fc1Var;
        switch (this.a) {
            case 17:
                io5 io5Var = (io5) ((vn2) this.c).d;
                if (io5Var != null) {
                    return io5Var.a(motionEvent, new z45(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 23:
                if ((((ProfileActivity) this.c).t5 == 0.0f && (fc1Var = (fc1) this.b) != null && fc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
                us0 us0Var = (us0) this.c;
                vs0 vs0Var = us0Var.d;
                if (vs0Var != null) {
                    vs0Var.setChromeTop(Math.max(0, us0.a0(us0Var).getBottom() - us0Var.d.x.top));
                }
                ts0 ts0Var = us0Var.e;
                if (ts0Var != null) {
                    ts0Var.b();
                    return;
                }
                return;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                ug6 ug6Var = (ug6) ((vn2) this.c).e;
                if (ug6Var != null) {
                    ug6Var.run();
                    return;
                }
                return;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int E = er8.E(275.0f, i7, 2);
                hw5 hw5Var = (hw5) this.c;
                FrameLayout frameLayout = hw5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), hw5Var.r.getMeasuredHeight() + E);
                int M = ul.M(139.0f) + ul.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - hw5Var.e.getMeasuredWidth()) / 2;
                cy0 cy0Var = hw5Var.e;
                cy0Var.layout(measuredWidth, M, cy0Var.getMeasuredWidth() + measuredWidth, hw5Var.e.getMeasuredHeight() + M);
                cqc cqcVar = hw5Var.d;
                cqcVar.layout(0, 0, cqcVar.getMeasuredWidth(), hw5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - hw5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - hw5Var.n.getMeasuredWidth()) / 2;
                v8 v8Var = hw5Var.n;
                v8Var.layout(measuredWidth2, measuredHeight, v8Var.getMeasuredWidth() + measuredWidth2, hw5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - ul.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - hw5Var.f.getMeasuredWidth()) / 2;
                TextView textView = hw5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), hw5Var.f.getMeasuredWidth() + measuredWidth3, M2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int M3 = ul.M(4.0f);
                if (!ul.Q1()) {
                    i5 = ul.m;
                }
                int i8 = M3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 20:
                int M4 = ul.M(25.0f) + ul.M(150.0f) + er8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = ul.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = ul.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = ul.M(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(M7, M6, textView3.getMeasuredWidth() + M7, textView3.getMeasuredHeight() + M6);
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).U3();
                return;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + ul.m;
                    g5a g5aVar = secretMediaViewer.n;
                    g5aVar.layout(g5aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + ul.m)) - ul.M(10.0f);
                    uk5 uk5Var = secretMediaViewer.r;
                    uk5Var.layout(uk5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + ul.m;
                    aj8 aj8Var = secretMediaViewer.Z;
                    aj8Var.layout(aj8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, ul.n + i9);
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
                super.onMeasure(i, er8.B(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(350.0f), 1073741824));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
                return;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.b;
                pw2 pw2Var = (pw2) this.c;
                if (pw2Var.L && pw2Var.K) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
                }
                int M2 = ul.M(50.0f);
                if (pw2Var.w != 0) {
                    M = 0;
                } else {
                    M = ul.M(30.0f) + M2;
                }
                if (!pw2Var.F && !pw2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i5 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i5, 1073741824));
                return;
            case 16:
                w15 w15Var = (w15) this.c;
                ArrayList arrayList = w15Var.w2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(ul.M(14.0f));
                textPaint.setTypeface(ul.o());
                int M3 = ul.M(14.0f);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    M3 = to9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i7)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - ul.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w15Var.v2.getLayoutParams();
                layoutParams.width = min;
                layoutParams.leftMargin = (size2 - min) / 2;
                super.onMeasure(i, i2);
                return;
            case 22:
                super.onMeasure(i, er8.B(2.0f, ((tr8) this.c).p1, 1073741824));
                return;
            case 26:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                aj8 aj8Var = secretMediaViewer.Z;
                if (aj8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - ul.m;
                    if (secretMediaViewer.T.getVisibility() == 0) {
                        i6 = secretMediaViewer.T.getMeasuredHeight();
                    }
                    aj8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i6, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.n, 1073741824));
                    return;
                }
                return;
            case 29:
                int size3 = View.MeasureSpec.getSize(i) - ul.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size3 > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint2 = new TextPaint(textView.getPaint());
                    textPaint2.setTextSize(ul.M(12.0f));
                    float measureText = textPaint2.measureText(text, 0, text.length());
                    float f7 = size3;
                    if (measureText > f7) {
                        textPaint2.setTextSize(ul.M(11.0f));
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
                    layoutParams2.topMargin = ul.M(f3);
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams();
                    if (i4 == 2) {
                        f6 = 4.0f;
                    }
                    layoutParams3.topMargin = ul.M(f6);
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
                m55 m55Var = (m55) this.c;
                m55Var.setBounds(0, 0, i, i2);
                m55Var.c(0, ul.M(24.0f) + getPaddingBottom());
                return;
            case 21:
                v58 v58Var = (v58) this.c;
                m35 m35Var = v58Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    v58Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    v58Var.L = new Canvas(v58Var.K);
                    m35Var.b(v58Var.K);
                    m35Var.c(i, i2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 3:
                super.onViewAdded(view);
                if (view instanceof vs0) {
                    view.setOutlineProvider(new fm0(this, (byte) 1));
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
                ((oo4) this.c).invalidate();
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
                ((oo4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public ku(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public ku(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ku(vc2 vc2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = vc2Var;
        this.b = new RectF();
    }

    public ku(h73 h73Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.c = h73Var;
        this.b = new yy(this, (byte) 8);
    }

    public ku(yh1 yh1Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = yh1Var;
        this.b = new Paint(1);
    }

    public ku(hp0 hp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 2;
        this.c = hp0Var;
        this.b = new Paint(1);
    }

    public ku(ma2 ma2Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = ma2Var;
        this.b = new ia2(this, this);
    }

    public ku(Activity activity, irc ircVar) {
        super(activity);
        this.a = (byte) 24;
        this.c = new RectF();
        this.b = ircVar;
        ircVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        xg4.u(15.0f, 2131742848, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(ul.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(fg6.M0(2131742849, null));
        addView(textView, n0f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, n0f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public ku(vn2 vn2Var, Context context) {
        super(context);
        this.a = (byte) 17;
        this.c = vn2Var;
        this.b = new j5c(this, context);
        setClickable(true);
    }

    public ku(v58 v58Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = v58Var;
        this.b = new Paint();
    }

    public ku(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 20;
        this.b = textView;
        this.c = textView2;
    }

    public ku(us0 us0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.c = us0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public ku(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 26;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public ku(r8a r8aVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.c = r8aVar;
        this.b = new Rect();
    }

    public ku(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public ku(jg2 jg2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = jg2Var;
        this.b = new Paint();
    }

    public ku(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 12;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        xg4.u(16.0f, 2131744937, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, n0f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public ku(ty2 ty2Var, Activity activity) {
        super(activity);
        this.a = (byte) 10;
        this.c = ty2Var;
        this.b = ty2Var;
        setWillNotDraw(false);
    }

    public ku(Context context) {
        super(context);
        this.a = (byte) 29;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, n0f.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, n0f.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public ku(ib9 ib9Var, Context context) {
        super(context);
        this.a = (byte) 25;
        this.c = ib9Var;
        this.b = new Paint(1);
    }
}
