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
public final class au4 extends FrameLayout implements a38 {
    public oo9 H;
    public ArrayList I;
    public int J;
    public pga a;
    public kr2 b;
    public z8b c;
    public z8b d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public vt4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return x0h.a(f, an.M(16.0f), displayMetrics.widthPixels - an.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return x0h.a(f, an.M(16.0f), displayMetrics.heightPixels - an.M(72.0f));
    }

    private List<st4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new st4("Theme"));
        arrayList.add(new st4("Draw action bar shadow", new xt3((byte) 5)));
        arrayList.add(new st4(qo6.M0(2131751570, null)));
        if (pxa.F0) {
            i = 2131751561;
        } else {
            i = 2131751553;
        }
        arrayList.add(new st4(qo6.M0(i, null), new vt4(this, (byte) 0)));
        if (ord.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new st4(str, new xt3((byte) 6)));
        arrayList.add(new st4(qo6.M0(2131751536, null), new vt4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        pga pgaVar = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                yw5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof tt4) {
                    arrayList.addAll(((tt4) O).H());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).u0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.H());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).t0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.H());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.H.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = pgaVar.getTranslationX();
        final float translationY = pgaVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        z8b z8bVar = new z8b(new mt4(f));
        a9b k = xr1.k(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        k.i = f2;
        z8bVar.m = k;
        z8bVar.b(new gz3() {
            @Override
            public final void a(z8b z8bVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                au4 au4Var = au4.this;
                LinearLayout linearLayout = au4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(an.V1(f6 - an.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(an.V1(f7 - an.M(8.0f), 0.0f, f5));
                pga pgaVar2 = au4Var.a;
                linearLayout.setPivotX(pgaVar2.getTranslationX() + an.M(28.0f));
                linearLayout.setPivotY(pgaVar2.getTranslationY() + an.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(an.V1(pgaVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(an.V1(pgaVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                pgaVar2.setTranslationX(an.V1(f6, (au4Var.getWidth() / 2.0f) - an.M(28.0f), f5));
                pgaVar2.setTranslationY(an.V1(f7, (au4Var.getHeight() / 2.0f) - an.M(28.0f), f5));
                pgaVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(gr2.f(f5, au4Var.w, 2046820352));
                au4Var.invalidate();
            }
        });
        z8bVar.a(new fz3() {
            @Override
            public final void a(z8b z8bVar2, boolean z2, float f3, float f4) {
                au4 au4Var = au4.this;
                pga pgaVar2 = au4Var.a;
                pgaVar2.setTranslationX(translationX);
                pgaVar2.setTranslationY(translationY);
                if (!z) {
                    au4Var.x.setVisibility(8);
                }
            }
        });
        z8bVar.h();
    }

    public final void d() {
        e4a g0 = ord.g0(an.M(56.0f), ord.v0(null, ord.J9, false), ord.v0(null, ord.K9, false));
        Drawable mutate = getResources().getDrawable(2131231206).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        kr2 kr2Var = new kr2(mutate, g0, 0, 0);
        int M = an.M(56.0f);
        int M2 = an.M(56.0f);
        kr2Var.e = M;
        kr2Var.f = M2;
        this.b = kr2Var;
        Drawable drawable = getResources().getDrawable(2131232597);
        qsd.x(this, drawable, ord.b5, null, mode);
        this.x.setBackground(drawable);
        qsd.X(this.y, ord.d5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.w4) {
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
        pga pgaVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        pgaVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        pgaVar.setTranslationY(b);
        z8b z8bVar = new z8b(pgaVar, z8b.o, pgaVar.getTranslationX());
        a9b a9bVar = new a9b(pgaVar.getTranslationX());
        a9bVar.b(650.0f);
        a9bVar.a(0.75f);
        z8bVar.m = a9bVar;
        this.c = z8bVar;
        z8b z8bVar2 = new z8b(pgaVar, z8b.p, pgaVar.getTranslationY());
        a9b a9bVar2 = new a9b(pgaVar.getTranslationY());
        a9bVar2.b(650.0f);
        a9bVar2.a(0.75f);
        z8bVar2.m = a9bVar2;
        this.d = z8bVar2;
        e38.e().b(this, e38.w4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        pga pgaVar = this.a;
        if (pgaVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        pgaVar.setTranslationX(a(displayMetrics, f));
        pgaVar.setTranslationY(b(displayMetrics, pgaVar.getTranslationY()));
        this.c.m.i = pgaVar.getTranslationX();
        this.d.m.i = pgaVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        e38.e().n(this, e38.w4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        pga pgaVar = this.a;
        canvas.translate(pgaVar.getTranslationX(), pgaVar.getTranslationY());
        canvas.scale(pgaVar.getScaleX(), pgaVar.getScaleY(), pgaVar.getPivotX(), pgaVar.getPivotY());
        this.b.setAlpha((int) (pgaVar.getAlpha() * 255.0f));
        this.b.setBounds(pgaVar.getLeft(), pgaVar.getTop(), pgaVar.getRight(), pgaVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
