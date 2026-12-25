package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class fu4 extends FrameLayout implements r28 {
    public un9 H;
    public ArrayList I;
    public int J;
    public xfa a;
    public qr2 b;
    public h8b c;
    public h8b d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public au4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return igf.a(f, cn.M(16.0f), displayMetrics.widthPixels - cn.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return igf.a(f, cn.M(16.0f), displayMetrics.heightPixels - cn.M(72.0f));
    }

    private List<xt4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xt4("Theme"));
        arrayList.add(new xt4("Draw action bar shadow", new vs3((byte) 6)));
        arrayList.add(new xt4(uo6.M0(2131751570, null)));
        if (xwa.F0) {
            i = 2131751561;
        } else {
            i = 2131751553;
        }
        arrayList.add(new xt4(uo6.M0(i, null), new au4(this, (byte) 0)));
        if (d7c.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new xt4(str, new vs3((byte) 7)));
        arrayList.add(new xt4(uo6.M0(2131751536, null), new au4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        xfa xfaVar = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                dx5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof yt4) {
                    arrayList.addAll(((yt4) O).I());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).u0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.I());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).t0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.I());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.H.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = xfaVar.getTranslationX();
        final float translationY = xfaVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        h8b h8bVar = new h8b(new rt4(f));
        i8b k = bs1.k(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        k.i = f2;
        h8bVar.m = k;
        h8bVar.b(new kz3() {
            @Override
            public final void a(h8b h8bVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                fu4 fu4Var = fu4.this;
                LinearLayout linearLayout = fu4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(cn.V1(f6 - cn.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(cn.V1(f7 - cn.M(8.0f), 0.0f, f5));
                xfa xfaVar2 = fu4Var.a;
                linearLayout.setPivotX(xfaVar2.getTranslationX() + cn.M(28.0f));
                linearLayout.setPivotY(xfaVar2.getTranslationY() + cn.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(cn.V1(xfaVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(cn.V1(xfaVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                xfaVar2.setTranslationX(cn.V1(f6, (fu4Var.getWidth() / 2.0f) - cn.M(28.0f), f5));
                xfaVar2.setTranslationY(cn.V1(f7, (fu4Var.getHeight() / 2.0f) - cn.M(28.0f), f5));
                xfaVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(mr2.f(f5, fu4Var.w, 2046820352));
                fu4Var.invalidate();
            }
        });
        h8bVar.a(new jz3() {
            @Override
            public final void a(h8b h8bVar2, boolean z2, float f3, float f4) {
                fu4 fu4Var = fu4.this;
                xfa xfaVar2 = fu4Var.a;
                xfaVar2.setTranslationX(translationX);
                xfaVar2.setTranslationY(translationY);
                if (!z) {
                    fu4Var.x.setVisibility(8);
                }
            }
        });
        h8bVar.h();
    }

    public final void d() {
        k3a g0 = d7c.g0(cn.M(56.0f), d7c.v0(null, d7c.J9, false), d7c.v0(null, d7c.K9, false));
        Drawable mutate = getResources().getDrawable(2131231206).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        qr2 qr2Var = new qr2(mutate, g0, 0, 0);
        int M = cn.M(56.0f);
        int M2 = cn.M(56.0f);
        qr2Var.e = M;
        qr2Var.f = M2;
        this.b = qr2Var;
        Drawable drawable = getResources().getDrawable(2131232597);
        f8c.x(this, drawable, d7c.b5, null, mode);
        this.x.setBackground(drawable);
        f8c.X(this.y, d7c.d5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.w4) {
            d();
            this.H.getAdapter().f();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        LinearLayout linearLayout = this.x;
        if (view == linearLayout) {
            canvas.drawColor(Color.argb((int) (linearLayout.getAlpha() * 122.0f), 0, 0, 0));
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        float a;
        float b;
        super.onAttachedToWindow();
        SharedPreferences sharedPreferences = this.e;
        float f = sharedPreferences.getFloat("x", -1.0f);
        float f2 = sharedPreferences.getFloat("y", -1.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        xfa xfaVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        xfaVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        xfaVar.setTranslationY(b);
        h8b h8bVar = new h8b(xfaVar, h8b.o, xfaVar.getTranslationX());
        i8b i8bVar = new i8b(xfaVar.getTranslationX());
        i8bVar.b(650.0f);
        i8bVar.a(0.75f);
        h8bVar.m = i8bVar;
        this.c = h8bVar;
        h8b h8bVar2 = new h8b(xfaVar, h8b.p, xfaVar.getTranslationY());
        i8b i8bVar2 = new i8b(xfaVar.getTranslationY());
        i8bVar2.b(650.0f);
        i8bVar2.a(0.75f);
        h8bVar2.m = i8bVar2;
        this.d = h8bVar2;
        v28.e().b(this, v28.w4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        xfa xfaVar = this.a;
        if (xfaVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        xfaVar.setTranslationX(a(displayMetrics, f));
        xfaVar.setTranslationY(b(displayMetrics, xfaVar.getTranslationY()));
        this.c.m.i = xfaVar.getTranslationX();
        this.d.m.i = xfaVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        v28.e().n(this, v28.w4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        xfa xfaVar = this.a;
        canvas.translate(xfaVar.getTranslationX(), xfaVar.getTranslationY());
        canvas.scale(xfaVar.getScaleX(), xfaVar.getScaleY(), xfaVar.getPivotX(), xfaVar.getPivotY());
        this.b.setAlpha((int) (xfaVar.getAlpha() * 255.0f));
        this.b.setBounds(xfaVar.getLeft(), xfaVar.getTop(), xfaVar.getRight(), xfaVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
