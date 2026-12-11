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
public final class so4 extends FrameLayout implements nu7 {
    public ye9 E;
    public ArrayList F;
    public int G;
    public f6a a;
    public zo2 b;
    public zxa c;
    public zxa d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public no4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return i2f.a(f, am.M(16.0f), displayMetrics.widthPixels - am.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return i2f.a(f, am.M(16.0f), displayMetrics.heightPixels - am.M(72.0f));
    }

    private List<ko4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ko4("Theme"));
        arrayList.add(new ko4("Draw action bar shadow", new po3((byte) 7)));
        arrayList.add(new ko4(jh6.M0(2131751606, null)));
        if (uma.E0) {
            i = 2131751597;
        } else {
            i = 2131751589;
        }
        arrayList.add(new ko4(jh6.M0(i, null), new no4(this, (byte) 0)));
        if (jwb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new ko4(str, new po3((byte) 8)));
        arrayList.add(new ko4(jh6.M0(2131751572, null), new no4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        f6a f6aVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                iq5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof lo4) {
                    arrayList.addAll(((lo4) N).E());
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
        final float translationX = f6aVar.getTranslationX();
        final float translationY = f6aVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        zxa zxaVar = new zxa(new eo4(f));
        aya l = kq1.l(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        l.i = f2;
        zxaVar.m = l;
        zxaVar.b(new av3() {
            @Override
            public final void a(zxa zxaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                so4 so4Var = so4.this;
                LinearLayout linearLayout = so4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(am.U1(f6 - am.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(am.U1(f7 - am.M(8.0f), 0.0f, f5));
                f6a f6aVar2 = so4Var.a;
                linearLayout.setPivotX(f6aVar2.getTranslationX() + am.M(28.0f));
                linearLayout.setPivotY(f6aVar2.getTranslationY() + am.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(am.U1(f6aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(am.U1(f6aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                f6aVar2.setTranslationX(am.U1(f6, (so4Var.getWidth() / 2.0f) - am.M(28.0f), f5));
                f6aVar2.setTranslationY(am.U1(f7, (so4Var.getHeight() / 2.0f) - am.M(28.0f), f5));
                f6aVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(vo2.f(f5, so4Var.w, 2046820352));
                so4Var.invalidate();
            }
        });
        zxaVar.a(new zu3() {
            @Override
            public final void a(zxa zxaVar2, boolean z2, float f3, float f4) {
                so4 so4Var = so4.this;
                f6a f6aVar2 = so4Var.a;
                f6aVar2.setTranslationX(translationX);
                f6aVar2.setTranslationY(translationY);
                if (!z) {
                    so4Var.x.setVisibility(8);
                }
            }
        });
        zxaVar.h();
    }

    public final void d() {
        pg0 h0 = jwb.h0(am.M(56.0f), jwb.x0(null, jwb.P9, false), jwb.x0(null, jwb.Q9, false));
        Drawable mutate = getResources().getDrawable(2131231203).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        zo2 zo2Var = new zo2(mutate, h0, 0, 0);
        int M = am.M(56.0f);
        int M2 = am.M(56.0f);
        zo2Var.e = M;
        zo2Var.f = M2;
        this.b = zo2Var;
        Drawable drawable = getResources().getDrawable(2131232592);
        hxb.x(this, drawable, jwb.h5, null, mode);
        this.x.setBackground(drawable);
        hxb.X(this.y, jwb.j5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.s4) {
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
        f6a f6aVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        f6aVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        f6aVar.setTranslationY(b);
        zxa zxaVar = new zxa(f6aVar, zxa.o, f6aVar.getTranslationX());
        aya ayaVar = new aya(f6aVar.getTranslationX());
        ayaVar.b(650.0f);
        ayaVar.a(0.75f);
        zxaVar.m = ayaVar;
        this.c = zxaVar;
        zxa zxaVar2 = new zxa(f6aVar, zxa.p, f6aVar.getTranslationY());
        aya ayaVar2 = new aya(f6aVar.getTranslationY());
        ayaVar2.b(650.0f);
        ayaVar2.a(0.75f);
        zxaVar2.m = ayaVar2;
        this.d = zxaVar2;
        ru7.e().b(this, ru7.s4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        f6a f6aVar = this.a;
        if (f6aVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        f6aVar.setTranslationX(a(displayMetrics, f));
        f6aVar.setTranslationY(b(displayMetrics, f6aVar.getTranslationY()));
        this.c.m.i = f6aVar.getTranslationX();
        this.d.m.i = f6aVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        ru7.e().n(this, ru7.s4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        f6a f6aVar = this.a;
        canvas.translate(f6aVar.getTranslationX(), f6aVar.getTranslationY());
        canvas.scale(f6aVar.getScaleX(), f6aVar.getScaleY(), f6aVar.getPivotX(), f6aVar.getPivotY());
        this.b.setAlpha((int) (f6aVar.getAlpha() * 255.0f));
        this.b.setBounds(f6aVar.getLeft(), f6aVar.getTop(), f6aVar.getRight(), f6aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
