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
public final class pu extends FrameLayout {
    public final byte a;
    public Object b;
    public Object c;

    public pu(Context context, iwb iwbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 15:
                super(context);
                this.c = new q65(8);
                this.b = iwbVar;
                return;
            default:
                LinearLayout j = op9.j(context, 1);
                io ioVar = new io(context, false, false, false);
                this.b = ioVar;
                int i = nwb.G6;
                lxb.U(ioVar, i, iwbVar);
                ioVar.setTextSize(bm.M(17.0f));
                ioVar.setTypeface(bm.o());
                j.addView(ioVar, k1f.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                lxb.X(textView, i, iwbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, k1f.r(-2, -2, 1));
                addView(j, k1f.e(-2, -2, 17));
                return;
        }
    }

    public final void b(Canvas canvas) {
        b78 b78Var = (b78) this.c;
        Drawable drawable = b78Var.a;
        if (drawable != null) {
            if (!(drawable instanceof kn7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, b78Var.H);
                float max2 = Math.max(getMeasuredWidth() / b78Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / b78Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(b78Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(b78Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                b78Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                b78Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                b78Var.a.draw(canvas);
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
        iwb iwbVar;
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
            case 2:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                int i = nwb.a7;
                iwbVar = ((e) ((mp0) this.c).d).resourceProvider;
                paint3.setColor(nwb.w0(i, iwbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint3);
                return;
            case 3:
                zs0 zs0Var = (zs0) this.c;
                if (zs0Var.s != null && zs0Var.w) {
                    canvas.drawColor(Color.argb((int) (zs0Var.x * 56.0f), 0, 0, 0));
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
                paint4.setColor(nwb.w0(nwb.a7, ((ci1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint4);
                return;
            case 7:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                ad2 ad2Var = (ad2) this.c;
                int measuredWidth = ad2Var.getMeasuredWidth();
                int i2 = ad2Var.e;
                float x = ad2Var.getX();
                float f5 = ad2Var.d;
                iwb iwbVar2 = ad2Var.c;
                if (iwbVar2 != null) {
                    iwbVar2.c(x, f5, measuredWidth, i2);
                } else {
                    nwb.q(x, f5, measuredWidth, i2);
                }
                float M = bm.M(18.0f);
                float M2 = bm.M(18.0f);
                if (iwbVar2 != null) {
                    paint = iwbVar2.e("paintChatActionBackground");
                } else {
                    paint = null;
                }
                if (paint == null) {
                    paint = nwb.U0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, M, M2, paint);
                if (iwbVar2 != null) {
                    d1 = iwbVar2.h();
                } else {
                    d1 = nwb.d1();
                }
                if (d1) {
                    float M3 = bm.M(18.0f);
                    float M4 = bm.M(18.0f);
                    if (iwbVar2 != null) {
                        paint2 = iwbVar2.e("paintChatActionBackgroundDarken");
                    }
                    if (paint2 == null) {
                        paint2 = nwb.U0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, M3, M4, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 8:
                super.dispatchDraw(canvas);
                Paint paint5 = (Paint) this.b;
                paint5.setColor(nwb.w0(nwb.d7, ((ng2) this.c).H0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint5);
                return;
            case 12:
                super.dispatchDraw(canvas);
                float M5 = bm.M(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(M5, height, bm.O(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(nq1.g(4.0f, i3, M5), height, bm.O(1.35f), (Paint) this.c);
                }
                return;
            case 13:
                o44 o44Var = (o44) this.c;
                if (!o44Var.H.v0 && o44Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint6 = new Paint();
                        this.b = paint6;
                        paint6.setShader(new LinearGradient(0.0f, 0.0f, bm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (o44Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, bm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                q65 q65Var = (q65) this.c;
                q65Var.b(nwb.r1(0.65f, nwb.w0(nwb.d6, (iwb) this.b)));
                q65Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 18:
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
                    float interpolation = 1.0f - t63.f.getInterpolation(f6);
                    float left = (tc5Var.Q - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((tc5Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    rd0Var.setTranslationX(left);
                    textView.setTranslationX(-((tc5Var.R - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 22:
                bt8 bt8Var = (bt8) this.b;
                bt8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, bm.M(2.0f), getMeasuredWidth(), bm.M(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint7 = bt8Var.f;
                paint7.setAlpha(((ys8) this.c).A1);
                canvas.drawRoundRect(rectF2, bm.M(24.0f) - 1, bm.M(24.0f) - 1, paint7);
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
                    float M6 = bm.M(22.0f);
                    float x2 = ((profileActivity.r.getX() + (bm.M(28.0f) - profileActivity.u5)) - M6) - profileActivity.u2();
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
                            kc1Var2.h = new mk8(this, (byte) 22);
                        }
                        float M7 = (f2 - profileActivity.t5) * bm.M(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.T != null) {
                            f4 = (bm.M(f3) + textWidth + bm.M(4.0f)) * profileActivity.T.getVisibilityFactor();
                        } else {
                            f4 = f;
                        }
                        float max = Math.max(textWidth, f4) + M7;
                        RectF rectF3 = bm.P;
                        rectF3.set(x2 - bm.M(4.0f), measuredHeight - bm.M(14.0f), x2 + max + bm.M(4.0f), measuredHeight + bm.M(14.0f));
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
                            nwb.H1(pg0Var2, o2, z);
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
            case 24:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                bsc bscVar = (bsc) this.b;
                bscVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, bm.M(28.0f), bm.M(28.0f), bscVar.b());
                super.dispatchDraw(canvas);
                return;
            case 25:
                Paint paint8 = (Paint) this.b;
                nc9 nc9Var = (nc9) this.c;
                iwb iwbVar3 = nc9Var.l0;
                byte b = nc9Var.N0;
                if (b != 1 && b != 2 && b != 4) {
                    o = vo2.f(0.7f, nwb.w0(nwb.F8, iwbVar3), nwb.w0(nwb.h5, iwbVar3));
                } else {
                    o = vo2.o(-1, 30);
                }
                paint8.setColor(o);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - bm.O(6.0f)) / 2.0f;
                float d = nc9Var.d();
                RectF rectF5 = bm.P;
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
                    n73 n73Var = (n73) this.c;
                    if (!n73Var.k) {
                        return true;
                    }
                    n73Var.d();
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
                avb m = oVar.R0.m(getContext());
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
                mp5 mp5Var = (mp5) ((ao2) this.c).c;
                if (mp5Var != null) {
                    return mp5Var.a(motionEvent, new d65(this, (byte) 0));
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
                if (view instanceof l58) {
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
                if (view == ((m9a) this.c).i0 && eo5.b && eo5.f) {
                    for (int i = 0; i < ((m9a) this.c).i0.getChildCount(); i++) {
                        View childAt = ((m9a) this.c).i0.getChildAt(i);
                        if (childAt instanceof u8a) {
                            u8a u8aVar = (u8a) childAt;
                            if (u8aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (u8aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (u8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (u8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((u8aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((u8aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(u8aVar.getAnimatedScale(), u8aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof p8a) || (childAt instanceof o8a) || (childAt instanceof q8a)) {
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
            bm.O3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    public final void f(float f) {
        io ioVar = (io) this.b;
        ioVar.a();
        ioVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(r2f.a(f, 0.0f, 1.0f) * 100.0f))), !kh6.a0, true);
        b81 b81Var = (b81) this.c;
        b81Var.c = f;
        b81Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 11:
                n73 n73Var = (n73) this.c;
                float f = n73Var.v;
                float f2 = rect.bottom;
                if (f != f2 && n73Var.w) {
                    n73Var.v = f2;
                    pu puVar = n73Var.c;
                    m73 m73Var = n73Var.a;
                    if (!n73Var.r) {
                        float f3 = n73Var.u;
                        int M = bm.M(32.0f);
                        byte b = n73Var.z;
                        if (b == 1 || b == 2) {
                            M = bm.M(24.0f);
                        }
                        float f4 = M;
                        if (m73Var.getMeasuredHeight() + f3 > (puVar.getMeasuredHeight() - n73Var.v) - f4) {
                            f3 = ((puVar.getMeasuredHeight() - n73Var.v) - m73Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        m73Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new i73(n73Var, (byte) 1)).setInterpolator(t63.f).start();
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
                ((uo4) this.c).invalidate();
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
                ((ma2) this.b).c();
                return;
            case 10:
                super.onAttachedToWindow();
                yy2 yy2Var = (yy2) this.c;
                yy2Var.A.I();
                yy2Var.B.I();
                return;
            case 11:
                super.onAttachedToWindow();
                setTag(2131296353, (ez) this.b);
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
                ((ma2) this.b).d();
                return;
            case 10:
                super.onDetachedFromWindow();
                yy2 yy2Var = (yy2) this.c;
                yy2Var.A.K();
                yy2Var.B.K();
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
                ((yy2) this.b).g(canvas);
                return;
            case 21:
                b(canvas);
                b78 b78Var = (b78) this.c;
                if (b78Var.K != null && b78Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    b78Var.K.eraseColor(0);
                    b78Var.L.save();
                    b78Var.L.scale(b78Var.K.getWidth() / getMeasuredWidth(), b78Var.K.getHeight() / getMeasuredHeight());
                    b(b78Var.L);
                    b78Var.L.restore();
                    b78Var.J.d();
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
        kc1 kc1Var;
        switch (this.a) {
            case 17:
                mp5 mp5Var = (mp5) ((ao2) this.c).d;
                if (mp5Var != null) {
                    return mp5Var.a(motionEvent, new d65(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 23:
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
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                zs0 zs0Var = (zs0) this.c;
                at0 at0Var = zs0Var.d;
                if (at0Var != null) {
                    at0Var.setChromeTop(Math.max(0, zs0.a0(zs0Var).getBottom() - zs0Var.d.x.top));
                }
                ys0 ys0Var = zs0Var.e;
                if (ys0Var != null) {
                    ys0Var.b();
                    return;
                }
                return;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                zh6 zh6Var = (zh6) ((ao2) this.c).e;
                if (zh6Var != null) {
                    zh6Var.run();
                    return;
                }
                return;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int E = js8.E(275.0f, i7, 2);
                mx5 mx5Var = (mx5) this.c;
                FrameLayout frameLayout = mx5Var.r;
                frameLayout.layout(0, E, frameLayout.getMeasuredWidth(), mx5Var.r.getMeasuredHeight() + E);
                int M = bm.M(139.0f) + bm.M(150.0f) + E;
                int measuredWidth = (getMeasuredWidth() - mx5Var.e.getMeasuredWidth()) / 2;
                hy0 hy0Var = mx5Var.e;
                hy0Var.layout(measuredWidth, M, hy0Var.getMeasuredWidth() + measuredWidth, mx5Var.e.getMeasuredHeight() + M);
                wqc wqcVar = mx5Var.d;
                wqcVar.layout(0, 0, wqcVar.getMeasuredWidth(), mx5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - mx5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - mx5Var.n.getMeasuredWidth()) / 2;
                v8 v8Var = mx5Var.n;
                v8Var.layout(measuredWidth2, measuredHeight, v8Var.getMeasuredWidth() + measuredWidth2, mx5Var.n.getMeasuredHeight() + measuredHeight);
                int M2 = measuredHeight - bm.M(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - mx5Var.f.getMeasuredWidth()) / 2;
                TextView textView = mx5Var.f;
                textView.layout(measuredWidth3, M2 - textView.getMeasuredHeight(), mx5Var.f.getMeasuredWidth() + measuredWidth3, M2);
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
            case 20:
                int M4 = bm.M(25.0f) + bm.M(150.0f) + js8.E(275.0f, ((i4 - i2) / 4) * 3, 2);
                int M5 = bm.M(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(M5, M4, textView2.getMeasuredWidth() + M5, textView2.getMeasuredHeight() + M4);
                int M6 = bm.M(18.0f) + M4 + ((int) textView2.getTextSize());
                int M7 = bm.M(16.0f);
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
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m;
                    a6a a6aVar = secretMediaViewer.n;
                    a6aVar.layout(a6aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + bm.m)) - bm.M(10.0f);
                    yl5 yl5Var = secretMediaViewer.r;
                    yl5Var.layout(yl5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
                    fk8 fk8Var = secretMediaViewer.Z;
                    fk8Var.layout(fk8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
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
                super.onMeasure(i, js8.B(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(350.0f), 1073741824));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
                return;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.b;
                uw2 uw2Var = (uw2) this.c;
                if (uw2Var.L && uw2Var.K) {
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
                if (uw2Var.w != 0) {
                    M = 0;
                } else {
                    M = bm.M(30.0f) + M2;
                }
                if (!uw2Var.F && !uw2Var.x) {
                    M += M2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (M < paddingTop) {
                    i5 = paddingTop - M;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i5, 1073741824));
                return;
            case 16:
                a35 a35Var = (a35) this.c;
                ArrayList arrayList = a35Var.w2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(bm.M(14.0f));
                textPaint.setTypeface(bm.o());
                int M3 = bm.M(14.0f);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    M3 = op9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i7)).toString())), M3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(M3, Math.max(0, size2 - bm.M(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a35Var.v2.getLayoutParams();
                layoutParams.width = min;
                layoutParams.leftMargin = (size2 - min) / 2;
                super.onMeasure(i, i2);
                return;
            case 22:
                super.onMeasure(i, js8.B(2.0f, ((ys8) this.c).p1, 1073741824));
                return;
            case 26:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                fk8 fk8Var = secretMediaViewer.Z;
                if (fk8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - bm.m;
                    if (secretMediaViewer.T.getVisibility() == 0) {
                        i6 = secretMediaViewer.T.getMeasuredHeight();
                    }
                    fk8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i6, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.n, 1073741824));
                    return;
                }
                return;
            case 29:
                int size3 = View.MeasureSpec.getSize(i) - bm.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size3 > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint2 = new TextPaint(textView.getPaint());
                    textPaint2.setTextSize(bm.M(12.0f));
                    float measureText = textPaint2.measureText(text, 0, text.length());
                    float f7 = size3;
                    if (measureText > f7) {
                        textPaint2.setTextSize(bm.M(11.0f));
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
                    layoutParams2.topMargin = bm.M(f3);
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams();
                    if (i4 == 2) {
                        f6 = 4.0f;
                    }
                    layoutParams3.topMargin = bm.M(f6);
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
                q65 q65Var = (q65) this.c;
                q65Var.setBounds(0, 0, i, i2);
                q65Var.c(0, bm.M(24.0f) + getPaddingBottom());
                return;
            case 21:
                b78 b78Var = (b78) this.c;
                r45 r45Var = b78Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    b78Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    b78Var.L = new Canvas(b78Var.K);
                    r45Var.b(b78Var.K);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 3:
                super.onViewAdded(view);
                if (view instanceof at0) {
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
                ((uo4) this.c).invalidate();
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
                ((uo4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public pu(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public pu(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public pu(ad2 ad2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = ad2Var;
        this.b = new RectF();
    }

    public pu(n73 n73Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.c = n73Var;
        this.b = new ez(this, (byte) 8);
    }

    public pu(ci1 ci1Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = ci1Var;
        this.b = new Paint(1);
    }

    public pu(mp0 mp0Var, Activity activity) {
        super(activity);
        this.a = (byte) 2;
        this.c = mp0Var;
        this.b = new Paint(1);
    }

    public pu(qa2 qa2Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = qa2Var;
        this.b = new ma2(this, this);
    }

    public pu(Activity activity, bsc bscVar) {
        super(activity);
        this.a = (byte) 24;
        this.c = new RectF();
        this.b = bscVar;
        bscVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        bh4.u(15.0f, 2131742839, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(bm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(kh6.M0(2131742840, null));
        addView(textView, k1f.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, k1f.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public pu(ao2 ao2Var, Context context) {
        super(context);
        this.a = (byte) 17;
        this.c = ao2Var;
        this.b = new d6c(this, context);
        setClickable(true);
    }

    public pu(b78 b78Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = b78Var;
        this.b = new Paint();
    }

    public pu(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 20;
        this.b = textView;
        this.c = textView2;
    }

    public pu(zs0 zs0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.c = zs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public pu(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 26;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public pu(m9a m9aVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.c = m9aVar;
        this.b = new Rect();
    }

    public pu(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public pu(ng2 ng2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = ng2Var;
        this.b = new Paint();
    }

    public pu(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 12;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        bh4.u(16.0f, 2131744928, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, k1f.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public pu(yy2 yy2Var, Activity activity) {
        super(activity);
        this.a = (byte) 10;
        this.c = yy2Var;
        this.b = yy2Var;
        setWillNotDraw(false);
    }

    public pu(Context context) {
        super(context);
        this.a = (byte) 29;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, k1f.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, k1f.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public pu(nc9 nc9Var, Context context) {
        super(context);
        this.a = (byte) 25;
        this.c = nc9Var;
        this.b = new Paint(1);
    }
}
