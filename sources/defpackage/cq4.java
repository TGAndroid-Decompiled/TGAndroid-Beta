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
public final class cq4 extends FrameLayout implements uv7 {
    public kf9 H;
    public ArrayList I;
    public int J;
    public u6a a;
    public vo2 b;
    public xxa c;
    public xxa d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public xp4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return trh.a(f, nm.M(16.0f), displayMetrics.widthPixels - nm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return trh.a(f, nm.M(16.0f), displayMetrics.heightPixels - nm.M(72.0f));
    }

    private List<up4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new up4("Theme"));
        arrayList.add(new up4("Draw action bar shadow", new wq3((byte) 5)));
        arrayList.add(new up4(ki6.M0(2131751570, null)));
        if (fna.F0) {
            i = 2131751561;
        } else {
            i = 2131751553;
        }
        arrayList.add(new up4(ki6.M0(i, null), new xp4(this, (byte) 0)));
        if (aje.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new up4(str, new wq3((byte) 6)));
        arrayList.add(new up4(ki6.M0(2131751536, null), new xp4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        u6a u6aVar = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                jr5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof vp4) {
                    arrayList.addAll(((vp4) O).J());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).u0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.J());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).t0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.J());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.H.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = u6aVar.getTranslationX();
        final float translationY = u6aVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        xxa xxaVar = new xxa(new op4(f));
        yxa k = mq1.k(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        k.i = f2;
        xxaVar.m = k;
        xxaVar.b(new fw3() {
            @Override
            public final void a(xxa xxaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                cq4 cq4Var = cq4.this;
                LinearLayout linearLayout = cq4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(nm.V1(f6 - nm.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(nm.V1(f7 - nm.M(8.0f), 0.0f, f5));
                u6a u6aVar2 = cq4Var.a;
                linearLayout.setPivotX(u6aVar2.getTranslationX() + nm.M(28.0f));
                linearLayout.setPivotY(u6aVar2.getTranslationY() + nm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(nm.V1(u6aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(nm.V1(u6aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                u6aVar2.setTranslationX(nm.V1(f6, (cq4Var.getWidth() / 2.0f) - nm.M(28.0f), f5));
                u6aVar2.setTranslationY(nm.V1(f7, (cq4Var.getHeight() / 2.0f) - nm.M(28.0f), f5));
                u6aVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(ro2.f(f5, cq4Var.w, 2046820352));
                cq4Var.invalidate();
            }
        });
        xxaVar.a(new ew3() {
            @Override
            public final void a(xxa xxaVar2, boolean z2, float f3, float f4) {
                cq4 cq4Var = cq4.this;
                u6a u6aVar2 = cq4Var.a;
                u6aVar2.setTranslationX(translationX);
                u6aVar2.setTranslationY(translationY);
                if (!z) {
                    cq4Var.x.setVisibility(8);
                }
            }
        });
        xxaVar.h();
    }

    public final void d() {
        wu9 g0 = aje.g0(nm.M(56.0f), aje.v0(null, aje.J9, false), aje.v0(null, aje.K9, false));
        Drawable mutate = getResources().getDrawable(2131231206).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        vo2 vo2Var = new vo2(mutate, g0, 0, 0);
        int M = nm.M(56.0f);
        int M2 = nm.M(56.0f);
        vo2Var.e = M;
        vo2Var.f = M2;
        this.b = vo2Var;
        Drawable drawable = getResources().getDrawable(2131232597);
        cke.x(this, drawable, aje.b5, null, mode);
        this.x.setBackground(drawable);
        cke.X(this.y, aje.d5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.w4) {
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
        u6a u6aVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        u6aVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        u6aVar.setTranslationY(b);
        xxa xxaVar = new xxa(u6aVar, xxa.o, u6aVar.getTranslationX());
        yxa yxaVar = new yxa(u6aVar.getTranslationX());
        yxaVar.b(650.0f);
        yxaVar.a(0.75f);
        xxaVar.m = yxaVar;
        this.c = xxaVar;
        xxa xxaVar2 = new xxa(u6aVar, xxa.p, u6aVar.getTranslationY());
        yxa yxaVar2 = new yxa(u6aVar.getTranslationY());
        yxaVar2.b(650.0f);
        yxaVar2.a(0.75f);
        xxaVar2.m = yxaVar2;
        this.d = xxaVar2;
        yv7.e().b(this, yv7.w4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        u6a u6aVar = this.a;
        if (u6aVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        u6aVar.setTranslationX(a(displayMetrics, f));
        u6aVar.setTranslationY(b(displayMetrics, u6aVar.getTranslationY()));
        this.c.m.i = u6aVar.getTranslationX();
        this.d.m.i = u6aVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        yv7.e().n(this, yv7.w4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        u6a u6aVar = this.a;
        canvas.translate(u6aVar.getTranslationX(), u6aVar.getTranslationY());
        canvas.scale(u6aVar.getScaleX(), u6aVar.getScaleY(), u6aVar.getPivotX(), u6aVar.getPivotY());
        this.b.setAlpha((int) (u6aVar.getAlpha() * 255.0f));
        this.b.setBounds(u6aVar.getLeft(), u6aVar.getTop(), u6aVar.getRight(), u6aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
