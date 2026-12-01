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
public final class jn4 extends FrameLayout implements kr7 {
    public ub9 E;
    public ArrayList F;
    public int G;
    public rt a;
    public co2 b;
    public uua c;
    public uua d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public en4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return bze.a(f, gl.M(16.0f), displayMetrics.widthPixels - gl.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return bze.a(f, gl.M(16.0f), displayMetrics.heightPixels - gl.M(72.0f));
    }

    private List<bn4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new bn4("Theme"));
        arrayList.add(new bn4("Draw action bar shadow", new on3((byte) 7)));
        arrayList.add(new bn4("Show blur settings", new en4(this, (byte) 0)));
        arrayList.add(new bn4(ue6.M0(2131751604, null)));
        if (wja.F0) {
            i = 2131751595;
        } else {
            i = 2131751587;
        }
        arrayList.add(new bn4(ue6.M0(i, null), new en4(this, (byte) 1)));
        if (etb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new bn4(str, new on3((byte) 8)));
        arrayList.add(new bn4(ue6.M0(2131751570, null), new en4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        rt rtVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                wn5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof cn4) {
                    arrayList.addAll(((cn4) N).E());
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
        final float translationX = rtVar.getTranslationX();
        final float translationY = rtVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        uua uuaVar = new uua(new vm4(f));
        vua j = pp1.j(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        j.i = f2;
        uuaVar.m = j;
        uuaVar.b(new yt3() {
            @Override
            public final void a(uua uuaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                jn4 jn4Var = jn4.this;
                LinearLayout linearLayout = jn4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(gl.S1(f6 - gl.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(gl.S1(f7 - gl.M(8.0f), 0.0f, f5));
                rt rtVar2 = jn4Var.a;
                linearLayout.setPivotX(rtVar2.getTranslationX() + gl.M(28.0f));
                linearLayout.setPivotY(rtVar2.getTranslationY() + gl.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(gl.S1(rtVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(gl.S1(rtVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                rtVar2.setTranslationX(gl.S1(f6, (jn4Var.getWidth() / 2.0f) - gl.M(28.0f), f5));
                rtVar2.setTranslationY(gl.S1(f7, (jn4Var.getHeight() / 2.0f) - gl.M(28.0f), f5));
                rtVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(yn2.f(f5, jn4Var.w, 2046820352));
                jn4Var.invalidate();
            }
        });
        uuaVar.a(new xt3() {
            @Override
            public final void a(uua uuaVar2, boolean z2, float f3, float f4) {
                jn4 jn4Var = jn4.this;
                rt rtVar2 = jn4Var.a;
                rtVar2.setTranslationX(translationX);
                rtVar2.setTranslationY(translationY);
                if (!z) {
                    jn4Var.x.setVisibility(8);
                }
            }
        });
        uuaVar.h();
    }

    public final void d() {
        rf0 h0 = etb.h0(gl.M(56.0f), etb.w0(null, etb.P9, false), etb.w0(null, etb.Q9, false));
        Drawable mutate = getResources().getDrawable(2131231203).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        co2 co2Var = new co2(mutate, h0, 0, 0);
        int M = gl.M(56.0f);
        int M2 = gl.M(56.0f);
        co2Var.e = M;
        co2Var.f = M2;
        this.b = co2Var;
        Drawable drawable = getResources().getDrawable(2131232586);
        cub.x(this, drawable, etb.h5, null, mode);
        this.x.setBackground(drawable);
        cub.X(this.y, etb.j5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.q4) {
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
        rt rtVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        rtVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        rtVar.setTranslationY(b);
        uua uuaVar = new uua(rtVar, uua.o, rtVar.getTranslationX());
        vua vuaVar = new vua(rtVar.getTranslationX());
        vuaVar.b(650.0f);
        vuaVar.a(0.75f);
        uuaVar.m = vuaVar;
        this.c = uuaVar;
        uua uuaVar2 = new uua(rtVar, uua.p, rtVar.getTranslationY());
        vua vuaVar2 = new vua(rtVar.getTranslationY());
        vuaVar2.b(650.0f);
        vuaVar2.a(0.75f);
        uuaVar2.m = vuaVar2;
        this.d = uuaVar2;
        or7.e().b(this, or7.q4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        rt rtVar = this.a;
        if (rtVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        rtVar.setTranslationX(a(displayMetrics, f));
        rtVar.setTranslationY(b(displayMetrics, rtVar.getTranslationY()));
        this.c.m.i = rtVar.getTranslationX();
        this.d.m.i = rtVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        or7.e().n(this, or7.q4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        rt rtVar = this.a;
        canvas.translate(rtVar.getTranslationX(), rtVar.getTranslationY());
        canvas.scale(rtVar.getScaleX(), rtVar.getScaleY(), rtVar.getPivotX(), rtVar.getPivotY());
        this.b.setAlpha((int) (rtVar.getAlpha() * 255.0f));
        this.b.setBounds(rtVar.getLeft(), rtVar.getTop(), rtVar.getRight(), rtVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
