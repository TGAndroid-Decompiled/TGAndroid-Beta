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
public final class su extends FrameLayout {
    public final byte a;
    public Object b;
    public Object c;

    public su(Context context, wqb wqbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 15:
                super(context);
                this.c = new f35(8);
                this.b = wqbVar;
                return;
            default:
                LinearLayout j = mk9.j(context, 1);
                jo joVar = new jo(context, false, false, false);
                this.b = joVar;
                int i = brb.G6;
                asb.U(joVar, i, wqbVar);
                joVar.setTextSize(hm.L(17.0f));
                joVar.setTypeface(hm.o());
                j.addView(joVar, dve.r(-2, 23, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTextSize(1, 11.0f);
                asb.X(textView, i, wqbVar);
                textView.setSingleLine();
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                j.addView(textView, dve.r(-2, -2, 1));
                addView(j, dve.e(-2, -2, 17));
                return;
        }
    }

    public final void b(Canvas canvas) {
        o18 o18Var = (o18) this.c;
        Drawable drawable = o18Var.a;
        if (drawable != null) {
            if (!(drawable instanceof lj7) && !(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable)) {
                int max = Math.max(0, o18Var.H);
                float max2 = Math.max(getMeasuredWidth() / o18Var.a.getIntrinsicWidth(), (getMeasuredHeight() + max) / o18Var.a.getIntrinsicHeight());
                int ceil = (int) Math.ceil(o18Var.a.getIntrinsicWidth() * max2);
                int ceil2 = (int) Math.ceil(o18Var.a.getIntrinsicHeight() * max2);
                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                int measuredHeight = ((getMeasuredHeight() - ceil2) + max) / 2;
                o18Var.a.setBounds(measuredWidth, measuredHeight, ceil + measuredWidth, ceil2 + measuredHeight);
                o18Var.a.draw(canvas);
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                o18Var.a.draw(canvas);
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
        wqb wqbVar;
        Paint paint;
        boolean b1;
        boolean z;
        float f;
        float f2;
        float f3;
        ?? r13;
        hg0 hg0Var;
        float f4;
        int p;
        Paint paint2 = null;
        switch (this.a) {
            case 2:
                super.dispatchDraw(canvas);
                Paint paint3 = (Paint) this.b;
                int i = brb.a7;
                wqbVar = ((e) ((ep0) this.c).d).resourceProvider;
                paint3.setColor(brb.v0(i, wqbVar));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint3);
                return;
            case 3:
                rs0 rs0Var = (rs0) this.c;
                if (rs0Var.s != null && rs0Var.w) {
                    canvas.drawColor(Color.argb((int) (rs0Var.x * 56.0f), 0, 0, 0));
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
                paint4.setColor(brb.v0(brb.a7, ((rh1) this.c).f.e));
                canvas.drawRect(0.0f, getHeight() - 2, getWidth(), getHeight(), paint4);
                return;
            case 7:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                gc2 gc2Var = (gc2) this.c;
                int measuredWidth = gc2Var.getMeasuredWidth();
                int i2 = gc2Var.e;
                float x = gc2Var.getX();
                float f5 = gc2Var.d;
                wqb wqbVar2 = gc2Var.c;
                if (wqbVar2 != null) {
                    wqbVar2.b(x, f5, measuredWidth, i2);
                } else {
                    brb.q(x, f5, measuredWidth, i2);
                }
                float L = hm.L(18.0f);
                float L2 = hm.L(18.0f);
                if (wqbVar2 != null) {
                    paint = wqbVar2.d("paintChatActionBackground");
                } else {
                    paint = null;
                }
                if (paint == null) {
                    paint = brb.T0("paintChatActionBackground");
                }
                canvas.drawRoundRect(rectF, L, L2, paint);
                if (wqbVar2 != null) {
                    b1 = wqbVar2.g();
                } else {
                    b1 = brb.b1();
                }
                if (b1) {
                    float L3 = hm.L(18.0f);
                    float L4 = hm.L(18.0f);
                    if (wqbVar2 != null) {
                        paint2 = wqbVar2.d("paintChatActionBackgroundDarken");
                    }
                    if (paint2 == null) {
                        paint2 = brb.T0("paintChatActionBackgroundDarken");
                    }
                    canvas.drawRoundRect(rectF, L3, L4, paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 8:
                super.dispatchDraw(canvas);
                Paint paint5 = (Paint) this.b;
                paint5.setColor(brb.v0(brb.d7, ((uf2) this.c).J0));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, paint5);
                return;
            case 12:
                super.dispatchDraw(canvas);
                float L5 = hm.L(28.0f);
                float height = getHeight() / 2.0f;
                canvas.drawCircle(L5, height, hm.N(9.2f), (Paint) this.b);
                for (int i3 = -1; i3 <= 1; i3++) {
                    canvas.drawCircle(bq1.e(4.0f, i3, L5), height, hm.N(1.35f), (Paint) this.c);
                }
                return;
            case 13:
                h34 h34Var = (h34) this.c;
                if (!h34Var.H.v0 && h34Var.x > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint6 = new Paint();
                        this.b = paint6;
                        paint6.setShader(new LinearGradient(0.0f, 0.0f, hm.L(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (h34Var.x * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, hm.L(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            case 15:
                f35 f35Var = (f35) this.c;
                f35Var.b(brb.p1(0.65f, brb.v0(brb.d6, (wqb) this.b)));
                f35Var.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 18:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.b;
                y85 y85Var = (y85) this.c;
                jd0 jd0Var = y85Var.K;
                TextView textView = y85Var.L;
                float f6 = y85Var.P;
                if (f6 == 1.0f) {
                    shapeDrawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    jd0Var.setTranslationX(0.0f);
                    textView.setTranslationX(0.0f);
                } else {
                    float interpolation = 1.0f - r53.f.getInterpolation(f6);
                    float left = (y85Var.Q - getLeft()) * interpolation;
                    shapeDrawable.setBounds((int) left, 0, getMeasuredWidth() + ((int) ((y85Var.S - getRight()) * interpolation)), getMeasuredHeight());
                    jd0Var.setTranslationX(left);
                    textView.setTranslationX(-((y85Var.R - textView.getLeft()) * interpolation));
                }
                shapeDrawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            case 22:
                mn8 mn8Var = (mn8) this.b;
                mn8Var.d(0, 0.0f, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
                RectF rectF2 = hm.P;
                rectF2.set(0.0f, hm.L(2.0f), getMeasuredWidth(), hm.L(18.0f) + getMeasuredHeight());
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                Paint paint7 = mn8Var.f;
                paint7.setAlpha(((jn8) this.c).E1);
                canvas.drawRoundRect(rectF2, hm.L(24.0f) - 1, hm.L(24.0f) - 1, paint7);
                canvas.restore();
                super.dispatchDraw(canvas);
                return;
            case 23:
                super.dispatchDraw(canvas);
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                if (profileActivity.f5 != null) {
                    canvas.save();
                    canvas.translate(profileActivity.r.getX() + profileActivity.g5, profileActivity.r.getY());
                    f = 0.0f;
                    f2 = 1.0f;
                    r13 = 0;
                    z = true;
                    f3 = 24.0f;
                    canvas.saveLayerAlpha(0.0f, 0.0f, profileActivity.f5.getMeasuredWidth(), profileActivity.f5.getMeasuredHeight(), (int) ((1.0f - profileActivity.T1) * 255.0f), 31);
                    profileActivity.f5.draw(canvas);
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
                if (profileActivity.A5 && profileActivity.C6 != f && profileActivity.y5 != f2) {
                    float measuredHeight = (profileActivity.r.getMeasuredHeight() / 2.0f) + profileActivity.r.getY();
                    float L6 = hm.L(22.0f);
                    float x2 = ((profileActivity.r.getX() + (hm.L(28.0f) - profileActivity.z5)) - L6) - profileActivity.m2();
                    profileActivity.C5.i0(x2, measuredHeight - (L6 / 2.0f), L6, L6);
                    profileActivity.C5.setAlpha(profileActivity.C6);
                    canvas.save();
                    float f7 = profileActivity.C6;
                    canvas.scale(f7, f7, profileActivity.C5.r(), profileActivity.C5.s());
                    profileActivity.C5.h(canvas, null);
                    canvas.restore();
                    int i4 = (profileActivity.y5 > f ? 1 : (profileActivity.y5 == f ? 0 : -1));
                    bc1 bc1Var = (bc1) this.b;
                    if (i4 == 0) {
                        if (bc1Var == null) {
                            bc1 bc1Var2 = new bc1(this);
                            this.b = bc1Var2;
                            bc1Var2.h = new aj8(this, (byte) 9);
                        }
                        float L7 = (f2 - profileActivity.y5) * hm.L(28.0f);
                        float textWidth = profileActivity.r.getTextWidth();
                        if (profileActivity.T != null) {
                            f4 = (hm.L(f3) + textWidth + hm.L(4.0f)) * profileActivity.T.getVisibilityFactor();
                        } else {
                            f4 = f;
                        }
                        float max = Math.max(textWidth, f4) + L7;
                        RectF rectF3 = hm.P;
                        rectF3.set(x2 - hm.L(4.0f), measuredHeight - hm.L(14.0f), x2 + max + hm.L(4.0f), measuredHeight + hm.L(14.0f));
                        bc1 bc1Var3 = (bc1) this.b;
                        bc1Var3.i = r13;
                        bc1Var3.c = r13;
                        bc1Var3.a(rectF3);
                        bc1 bc1Var4 = (bc1) this.b;
                        bc1Var4.n = z;
                        int p2 = co2.p(-1, 50);
                        bc1Var4.g.setColor((int) r13);
                        hg0 hg0Var2 = bc1Var4.e;
                        if (hg0Var2 != null) {
                            brb.F1(hg0Var2, p2, z);
                        }
                        bc1 bc1Var5 = (bc1) this.b;
                        bc1Var5.c(canvas, bc1Var5.g);
                        hg0 hg0Var3 = bc1Var5.e;
                        if (hg0Var3 != null) {
                            hg0Var3.draw(canvas);
                            return;
                        }
                        return;
                    } else if (bc1Var != null && (hg0Var = bc1Var.e) != null) {
                        hg0Var.setState(StateSet.NOTHING);
                        hg0Var.jumpToCurrentState();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 24:
                RectF rectF4 = (RectF) this.c;
                rectF4.set(0.0f, 0.0f, getWidth(), getHeight());
                mmc mmcVar = (mmc) this.b;
                mmcVar.d(((View) getParent()).getX() + getX(), ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF4, hm.L(28.0f), hm.L(28.0f), mmcVar.b());
                super.dispatchDraw(canvas);
                return;
            case 25:
                Paint paint8 = (Paint) this.b;
                x69 x69Var = (x69) this.c;
                wqb wqbVar3 = x69Var.l0;
                byte b = x69Var.N0;
                if (b != 1 && b != 2 && b != 4) {
                    p = co2.f(0.7f, brb.v0(brb.F8, wqbVar3), brb.v0(brb.h5, wqbVar3));
                } else {
                    p = co2.p(-1, 30);
                }
                paint8.setColor(p);
                float measuredHeight2 = getMeasuredHeight() / 2.0f;
                float measuredWidth2 = getMeasuredWidth() / 2.0f;
                View childAt = getChildAt(0);
                float measuredWidth3 = (getMeasuredWidth() - hm.N(6.0f)) / 2.0f;
                float d = x69Var.d();
                RectF rectF5 = hm.P;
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
                    l63 l63Var = (l63) this.c;
                    if (!l63Var.k) {
                        return true;
                    }
                    l63Var.d();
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
                npb m = oVar.R0.m(getContext());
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
                tl5 tl5Var = (tl5) ((hn2) this.c).c;
                if (tl5Var != null) {
                    return tl5Var.a(motionEvent, new s25(this, (byte) 0));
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
                if (view instanceof zz7) {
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
                if (view == ((g4a) this.c).i0 && lk5.b && lk5.f) {
                    for (int i = 0; i < ((g4a) this.c).i0.getChildCount(); i++) {
                        View childAt = ((g4a) this.c).i0.getChildAt(i);
                        if (childAt instanceof p3a) {
                            p3a p3aVar = (p3a) childAt;
                            if (p3aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (p3aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (p3aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (p3aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((p3aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((p3aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(p3aVar.getAnimatedScale(), p3aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof k3a) || (childAt instanceof j3a) || (childAt instanceof l3a)) {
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
            hm.L3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    public final void f(float f) {
        jo joVar = (jo) this.b;
        joVar.a();
        joVar.c(String.format("%d%%", Integer.valueOf((int) Math.ceil(owe.a(f, 0.0f, 1.0f) * 100.0f))), !nd6.a0, true);
        s71 s71Var = (s71) this.c;
        s71Var.c = f;
        s71Var.invalidate();
    }

    @Override
    public final boolean fitSystemWindows(Rect rect) {
        switch (this.a) {
            case 11:
                l63 l63Var = (l63) this.c;
                float f = l63Var.v;
                float f2 = rect.bottom;
                if (f != f2 && l63Var.w) {
                    l63Var.v = f2;
                    su suVar = l63Var.c;
                    k63 k63Var = l63Var.a;
                    if (!l63Var.r) {
                        float f3 = l63Var.u;
                        int L = hm.L(32.0f);
                        byte b = l63Var.z;
                        if (b == 1 || b == 2) {
                            L = hm.L(24.0f);
                        }
                        float f4 = L;
                        if (k63Var.getMeasuredHeight() + f3 > (suVar.getMeasuredHeight() - l63Var.v) - f4) {
                            f3 = ((suVar.getMeasuredHeight() - l63Var.v) - k63Var.getMeasuredHeight()) - f4;
                        }
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        k63Var.animate().translationY(f3).setDuration(250L).setUpdateListener(new g63(l63Var, (byte) 1)).setInterpolator(r53.f).start();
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
                ((pm4) this.c).invalidate();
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
                ((s92) this.b).c();
                return;
            case 10:
                super.onAttachedToWindow();
                xx2 xx2Var = (xx2) this.c;
                xx2Var.A.I();
                xx2Var.B.I();
                return;
            case 11:
                super.onAttachedToWindow();
                setTag(2131296353, (s20) this.b);
                return;
            case 23:
                super.onAttachedToWindow();
                ((ProfileActivity) this.c).C5.I();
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
                ((s92) this.b).d();
                return;
            case 10:
                super.onDetachedFromWindow();
                xx2 xx2Var = (xx2) this.c;
                xx2Var.A.K();
                xx2Var.B.K();
                return;
            case 11:
                super.onDetachedFromWindow();
                setTag(2131296353, null);
                return;
            case 23:
                super.onDetachedFromWindow();
                ((ProfileActivity) this.c).C5.K();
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
                ((xx2) this.b).g(canvas);
                return;
            case 21:
                b(canvas);
                o18 o18Var = (o18) this.c;
                if (o18Var.K != null && o18Var.L != null && getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
                    o18Var.K.eraseColor(0);
                    o18Var.L.save();
                    o18Var.L.scale(o18Var.K.getWidth() / getMeasuredWidth(), o18Var.K.getHeight() / getMeasuredHeight());
                    b(o18Var.L);
                    o18Var.L.restore();
                    o18Var.J.d();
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
        bc1 bc1Var;
        switch (this.a) {
            case 17:
                tl5 tl5Var = (tl5) ((hn2) this.c).d;
                if (tl5Var != null) {
                    return tl5Var.a(motionEvent, new s25(this, (byte) 1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 23:
                if ((((ProfileActivity) this.c).y5 == 0.0f && (bc1Var = (bc1) this.b) != null && bc1Var.b(motionEvent)) || super.onInterceptTouchEvent(motionEvent)) {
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
                rs0 rs0Var = (rs0) this.c;
                ss0 ss0Var = rs0Var.d;
                if (ss0Var != null) {
                    ss0Var.setChromeTop(Math.max(0, rs0.a0(rs0Var).getBottom() - rs0Var.d.x.top));
                }
                qs0 qs0Var = rs0Var.e;
                if (qs0Var != null) {
                    qs0Var.b();
                    return;
                }
                return;
            case 17:
                super.onLayout(z, i, i2, i3, i4);
                ce6 ce6Var = (ce6) ((hn2) this.c).e;
                if (ce6Var != null) {
                    ce6Var.run();
                    return;
                }
                return;
            case 19:
                super.onLayout(z, i, i2, i3, i4);
                int i6 = (i4 - i2) / 4;
                int i7 = i6 * 3;
                int D = um8.D(275.0f, i7, 2);
                tt5 tt5Var = (tt5) this.c;
                FrameLayout frameLayout = tt5Var.r;
                frameLayout.layout(0, D, frameLayout.getMeasuredWidth(), tt5Var.r.getMeasuredHeight() + D);
                int L = hm.L(139.0f) + hm.L(150.0f) + D;
                int measuredWidth = (getMeasuredWidth() - tt5Var.e.getMeasuredWidth()) / 2;
                yx0 yx0Var = tt5Var.e;
                yx0Var.layout(measuredWidth, L, yx0Var.getMeasuredWidth() + measuredWidth, tt5Var.e.getMeasuredHeight() + L);
                hlc hlcVar = tt5Var.d;
                hlcVar.layout(0, 0, hlcVar.getMeasuredWidth(), tt5Var.d.getMeasuredHeight());
                int measuredHeight = ((i6 - tt5Var.n.getMeasuredHeight()) / 2) + i7;
                int measuredWidth2 = (getMeasuredWidth() - tt5Var.n.getMeasuredWidth()) / 2;
                t8 t8Var = tt5Var.n;
                t8Var.layout(measuredWidth2, measuredHeight, t8Var.getMeasuredWidth() + measuredWidth2, tt5Var.n.getMeasuredHeight() + measuredHeight);
                int L2 = measuredHeight - hm.L(30.0f);
                int measuredWidth3 = (getMeasuredWidth() - tt5Var.f.getMeasuredWidth()) / 2;
                TextView textView = tt5Var.f;
                textView.layout(measuredWidth3, L2 - textView.getMeasuredHeight(), tt5Var.f.getMeasuredWidth() + measuredWidth3, L2);
                FrameLayout frameLayout2 = (FrameLayout) this.b;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout2.getLayoutParams();
                int L3 = hm.L(4.0f);
                if (!hm.O1()) {
                    i5 = hm.m;
                }
                int i8 = L3 + i5;
                if (marginLayoutParams.topMargin != i8) {
                    marginLayoutParams.topMargin = i8;
                    frameLayout2.requestLayout();
                    return;
                }
                return;
            case 20:
                int L4 = hm.L(25.0f) + hm.L(150.0f) + um8.D(275.0f, ((i4 - i2) / 4) * 3, 2);
                int L5 = hm.L(18.0f);
                TextView textView2 = (TextView) this.b;
                textView2.layout(L5, L4, textView2.getMeasuredWidth() + L5, textView2.getMeasuredHeight() + L4);
                int L6 = hm.L(18.0f) + L4 + ((int) textView2.getTextSize());
                int L7 = hm.L(16.0f);
                TextView textView3 = (TextView) this.c;
                textView3.layout(L7, L6, textView3.getMeasuredWidth() + L7, textView3.getMeasuredHeight() + L6);
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((ProfileActivity) this.c).N3();
                return;
            case 26:
                super.onLayout(z, i, i2, i3, i4);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                if (secretMediaViewer.n != null) {
                    int currentActionBarHeight = ((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + hm.m;
                    w0a w0aVar = secretMediaViewer.n;
                    w0aVar.layout(w0aVar.getLeft(), currentActionBarHeight, secretMediaViewer.n.getRight(), secretMediaViewer.n.getMeasuredHeight() + currentActionBarHeight);
                }
                if (secretMediaViewer.r != null && secretMediaViewer.n != null) {
                    int measuredHeight2 = (secretMediaViewer.n.getMeasuredHeight() + (((a.getCurrentActionBarHeight() - secretMediaViewer.n.getMeasuredHeight()) / 2) + hm.m)) - hm.L(10.0f);
                    ei5 ei5Var = secretMediaViewer.r;
                    ei5Var.layout(ei5Var.getLeft(), measuredHeight2, secretMediaViewer.r.getRight(), secretMediaViewer.r.getMeasuredHeight() + measuredHeight2);
                }
                if (secretMediaViewer.Z != null) {
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight() + hm.m;
                    se8 se8Var = secretMediaViewer.Z;
                    se8Var.layout(se8Var.getLeft(), currentActionBarHeight2, secretMediaViewer.Z.getRight(), secretMediaViewer.Z.getMeasuredHeight() + currentActionBarHeight2);
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    int i9 = i4 - i2;
                    view.layout(0, i9, i3 - i, hm.n + i9);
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
        int L;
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
                super.onMeasure(i, um8.E(8.0f, ((LinearLayout) this.b).getMeasuredHeight(), 1073741824));
                return;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(350.0f), 1073741824));
                return;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
                return;
            case 9:
                ViewGroup viewGroup = (ViewGroup) this.b;
                tv2 tv2Var = (tv2) this.c;
                if (tv2Var.L && tv2Var.K) {
                    super.onMeasure(i, i2);
                    return;
                }
                int size = View.MeasureSpec.getSize(i2);
                if (size == 0) {
                    size = viewGroup.getMeasuredHeight();
                }
                if (size == 0) {
                    size = (hm.q.y - a.getCurrentActionBarHeight()) - hm.m;
                }
                int L2 = hm.L(50.0f);
                if (tv2Var.w != 0) {
                    L = 0;
                } else {
                    L = hm.L(30.0f) + L2;
                }
                if (!tv2Var.F && !tv2Var.x) {
                    L += L2;
                }
                int paddingTop = (size - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
                if (L < paddingTop) {
                    i5 = paddingTop - L;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(i5, 1073741824));
                return;
            case 16:
                rz4 rz4Var = (rz4) this.c;
                ArrayList arrayList = rz4Var.A2;
                TextPaint textPaint = (TextPaint) this.b;
                textPaint.setTextSize(hm.L(14.0f));
                textPaint.setTypeface(hm.o());
                int L3 = hm.L(14.0f);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    L3 = mk9.w(24.0f, (int) Math.ceil(textPaint.measureText(((CharSequence) arrayList.get(i7)).toString())), L3);
                }
                int size2 = View.MeasureSpec.getSize(i);
                int min = Math.min(L3, Math.max(0, size2 - hm.L(32.0f)));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rz4Var.z2.getLayoutParams();
                layoutParams.width = min;
                layoutParams.leftMargin = (size2 - min) / 2;
                super.onMeasure(i, i2);
                return;
            case 22:
                super.onMeasure(i, um8.E(2.0f, ((jn8) this.c).t1, 1073741824));
                return;
            case 26:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                se8 se8Var = secretMediaViewer.Z;
                if (se8Var != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                    int currentActionBarHeight = (measuredHeight - a.getCurrentActionBarHeight()) - hm.m;
                    if (secretMediaViewer.T.getVisibility() == 0) {
                        i6 = secretMediaViewer.T.getMeasuredHeight();
                    }
                    se8Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(currentActionBarHeight - i6, 1073741824));
                }
                View view = secretMediaViewer.f;
                if (view != null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.n, 1073741824));
                    return;
                }
                return;
            case 29:
                int size3 = View.MeasureSpec.getSize(i) - hm.L(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size3 > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint2 = new TextPaint(textView.getPaint());
                    textPaint2.setTextSize(hm.L(12.0f));
                    float measureText = textPaint2.measureText(text, 0, text.length());
                    float f7 = size3;
                    if (measureText > f7) {
                        textPaint2.setTextSize(hm.L(11.0f));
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
                    layoutParams2.topMargin = hm.L(f3);
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams();
                    if (i4 == 2) {
                        f6 = 4.0f;
                    }
                    layoutParams3.topMargin = hm.L(f6);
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
                f35Var.c(0, hm.L(24.0f) + getPaddingBottom());
                return;
            case 21:
                o18 o18Var = (o18) this.c;
                g15 g15Var = o18Var.I;
                super.onSizeChanged(i, i2, i3, i4);
                if (i > 0 && i2 > 0) {
                    o18Var.K = Bitmap.createBitmap(54, Math.max(1, Math.round((i2 * 54) / i)), Bitmap.Config.ARGB_8888);
                    o18Var.L = new Canvas(o18Var.K);
                    g15Var.a(o18Var.K);
                    g15Var.b(i, i2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewAdded(View view) {
        switch (this.a) {
            case 3:
                super.onViewAdded(view);
                if (view instanceof ss0) {
                    view.setOutlineProvider(new dm0(this, (byte) 1));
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
                ((pm4) this.c).invalidate();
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
                ((pm4) this.c).invalidate();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    private final void a(boolean z) {
    }

    public su(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public su(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public su(gc2 gc2Var, Context context) {
        super(context);
        this.a = (byte) 7;
        this.c = gc2Var;
        this.b = new RectF();
    }

    public su(l63 l63Var, Context context) {
        super(context);
        this.a = (byte) 11;
        this.c = l63Var;
        this.b = new s20(this, (byte) 8);
    }

    public su(rh1 rh1Var, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = rh1Var;
        this.b = new Paint(1);
    }

    public su(ep0 ep0Var, Activity activity) {
        super(activity);
        this.a = (byte) 2;
        this.c = ep0Var;
        this.b = new Paint(1);
    }

    public su(w92 w92Var, Context context) {
        super(context);
        this.a = (byte) 6;
        this.c = w92Var;
        this.b = new s92(this, this);
    }

    public su(Activity activity, mmc mmcVar) {
        super(activity);
        this.a = (byte) 24;
        this.c = new RectF();
        this.b = mmcVar;
        mmcVar.a(this);
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        textView.setTextColor(-1);
        te4.u(15.0f, 2131742874, 1, textView, null);
        textView.setGravity(1);
        textView.setTypeface(hm.o());
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        textView2.setTextColor(-1);
        textView2.setGravity(1);
        textView2.setText(nd6.M0(2131742875, null));
        addView(textView, dve.d(-1, -2.0f, 3, 0.0f, 24.0f, 0.0f, 0.0f));
        addView(textView2, dve.d(-1, -2.0f, 3, 0.0f, 50.0f, 0.0f, 0.0f));
    }

    public su(hn2 hn2Var, Context context) {
        super(context);
        this.a = (byte) 17;
        this.c = hn2Var;
        ?? obj = new Object();
        obj.c = new ha9((Object) obj, (byte) 21);
        obj.h = new ArrayList();
        obj.d = this;
        obj.e = context;
        this.b = obj;
        setClickable(true);
    }

    public su(o18 o18Var, Context context) {
        super(context);
        this.a = (byte) 21;
        this.c = o18Var;
        this.b = new Paint();
    }

    public su(Context context, TextView textView, TextView textView2) {
        super(context);
        this.a = (byte) 20;
        this.b = textView;
        this.c = textView2;
    }

    public su(rs0 rs0Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.c = rs0Var;
        this.b = new RectF();
        setClipChildren(false);
    }

    public su(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.a = (byte) 26;
        this.c = secretMediaViewer;
        this.b = secretMediaViewer;
        setWillNotDraw(false);
    }

    public su(g4a g4aVar, Context context) {
        super(context);
        this.a = (byte) 27;
        this.c = g4aVar;
        this.b = new Rect();
    }

    public su(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.c = obj;
    }

    public su(uf2 uf2Var, Context context) {
        super(context);
        this.a = (byte) 8;
        this.c = uf2Var;
        this.b = new Paint();
    }

    public su(Context context, int i, int i2) {
        super(context);
        this.a = (byte) 12;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        te4.u(16.0f, 2131744960, 1, textView, null);
        textView.setTextColor(i);
        textView.setSingleLine(true);
        textView.setGravity(16);
        addView(textView, dve.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.N(1.66f));
        paint.setColor(i2);
        paint2.setColor(i2);
    }

    public su(xx2 xx2Var, Activity activity) {
        super(activity);
        this.a = (byte) 10;
        this.c = xx2Var;
        this.b = xx2Var;
        setWillNotDraw(false);
    }

    public su(Context context) {
        super(context);
        this.a = (byte) 29;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, dve.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, dve.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public su(x69 x69Var, Context context) {
        super(context);
        this.a = (byte) 25;
        this.c = x69Var;
        this.b = new Paint(1);
    }
}
