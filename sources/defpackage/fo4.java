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
public final class fo4 extends FrameLayout implements as7 {
    public mc9 E;
    public ArrayList F;
    public int G;
    public fu a;
    public qo2 b;
    public nva c;
    public nva d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public zn4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return yze.a(f, pl.M(16.0f), displayMetrics.widthPixels - pl.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return yze.a(f, pl.M(16.0f), displayMetrics.heightPixels - pl.M(72.0f));
    }

    private List<wn4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wn4("Theme"));
        arrayList.add(new wn4("Draw action bar shadow", new ho3((byte) 7)));
        arrayList.add(new wn4("Show blur settings", new zn4(this, (byte) 0)));
        arrayList.add(new wn4(qf6.M0(2131751604, null)));
        if (mka.E0) {
            i = 2131751595;
        } else {
            i = 2131751587;
        }
        arrayList.add(new wn4(qf6.M0(i, null), new zn4(this, (byte) 1)));
        if (wtb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new wn4(str, new ho3((byte) 8)));
        arrayList.add(new wn4(qf6.M0(2131751570, null), new zn4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        fu fuVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                so5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof xn4) {
                    arrayList.addAll(((xn4) N).E());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).r0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.E());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).q0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.E());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.E.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = fuVar.getTranslationX();
        final float translationY = fuVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        nva nvaVar = new nva(new qn4(f));
        ova k = dq1.k(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        k.i = f2;
        nvaVar.m = k;
        nvaVar.b(new tu3() {
            @Override
            public final void a(nva nvaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                fo4 fo4Var = fo4.this;
                LinearLayout linearLayout = fo4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(pl.T1(f6 - pl.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(pl.T1(f7 - pl.M(8.0f), 0.0f, f5));
                fu fuVar2 = fo4Var.a;
                linearLayout.setPivotX(fuVar2.getTranslationX() + pl.M(28.0f));
                linearLayout.setPivotY(fuVar2.getTranslationY() + pl.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(pl.T1(fuVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(pl.T1(fuVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                fuVar2.setTranslationX(pl.T1(f6, (fo4Var.getWidth() / 2.0f) - pl.M(28.0f), f5));
                fuVar2.setTranslationY(pl.T1(f7, (fo4Var.getHeight() / 2.0f) - pl.M(28.0f), f5));
                fuVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(mo2.f(f5, fo4Var.w, 2046820352));
                fo4Var.invalidate();
            }
        });
        nvaVar.a(new su3() {
            @Override
            public final void a(nva nvaVar2, boolean z2, float f3, float f4) {
                fo4 fo4Var = fo4.this;
                fu fuVar2 = fo4Var.a;
                fuVar2.setTranslationX(translationX);
                fuVar2.setTranslationY(translationY);
                if (!z) {
                    fo4Var.x.setVisibility(8);
                }
            }
        });
        nvaVar.h();
    }

    public final void d() {
        fg0 h0 = wtb.h0(pl.M(56.0f), wtb.w0(null, wtb.P9, false), wtb.w0(null, wtb.Q9, false));
        Drawable mutate = getResources().getDrawable(2131231203).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        qo2 qo2Var = new qo2(mutate, h0, 0, 0);
        int M = pl.M(56.0f);
        int M2 = pl.M(56.0f);
        qo2Var.e = M;
        qo2Var.f = M2;
        this.b = qo2Var;
        Drawable drawable = getResources().getDrawable(2131232586);
        uub.x(this, drawable, wtb.h5, null, mode);
        this.x.setBackground(drawable);
        uub.X(this.y, wtb.j5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.q4) {
            d();
            this.E.getAdapter().f();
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
        fu fuVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        fuVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        fuVar.setTranslationY(b);
        nva nvaVar = new nva(fuVar, nva.o, fuVar.getTranslationX());
        ova ovaVar = new ova(fuVar.getTranslationX());
        ovaVar.b(650.0f);
        ovaVar.a(0.75f);
        nvaVar.m = ovaVar;
        this.c = nvaVar;
        nva nvaVar2 = new nva(fuVar, nva.p, fuVar.getTranslationY());
        ova ovaVar2 = new ova(fuVar.getTranslationY());
        ovaVar2.b(650.0f);
        ovaVar2.a(0.75f);
        nvaVar2.m = ovaVar2;
        this.d = nvaVar2;
        es7.e().b(this, es7.q4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        fu fuVar = this.a;
        if (fuVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        fuVar.setTranslationX(a(displayMetrics, f));
        fuVar.setTranslationY(b(displayMetrics, fuVar.getTranslationY()));
        this.c.m.i = fuVar.getTranslationX();
        this.d.m.i = fuVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        es7.e().n(this, es7.q4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        fu fuVar = this.a;
        canvas.translate(fuVar.getTranslationX(), fuVar.getTranslationY());
        canvas.scale(fuVar.getScaleX(), fuVar.getScaleY(), fuVar.getPivotX(), fuVar.getPivotY());
        this.b.setAlpha((int) (fuVar.getAlpha() * 255.0f));
        this.b.setBounds(fuVar.getLeft(), fuVar.getTop(), fuVar.getRight(), fuVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
