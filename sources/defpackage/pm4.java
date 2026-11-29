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
public final class pm4 extends FrameLayout implements kp7 {
    public u99 E;
    public ArrayList F;
    public int G;
    public su a;
    public go2 b;
    public qsa c;
    public qsa d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public km4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return owe.a(f, hm.L(16.0f), displayMetrics.widthPixels - hm.L(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return owe.a(f, hm.L(16.0f), displayMetrics.heightPixels - hm.L(72.0f));
    }

    private List<hm4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hm4("Theme"));
        arrayList.add(new hm4("Draw action bar shadow", new qn3((byte) 7)));
        arrayList.add(new hm4("Show blur settings", new km4(this, (byte) 0)));
        arrayList.add(new hm4(nd6.M0(2131751580, null)));
        if (rha.F0) {
            i = 2131751571;
        } else {
            i = 2131751563;
        }
        arrayList.add(new hm4(nd6.M0(i, null), new km4(this, (byte) 1)));
        if (brb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new hm4(str, new qn3((byte) 8)));
        arrayList.add(new hm4(nd6.M0(2131751546, null), new km4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        su suVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                qm5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof im4) {
                    arrayList.addAll(((im4) N).D());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).r0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.D());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).q0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.D());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.E.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = suVar.getTranslationX();
        final float translationY = suVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        qsa qsaVar = new qsa(new bm4(f));
        rsa j = bq1.j(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        j.i = f2;
        qsaVar.m = j;
        qsaVar.b(new zt3() {
            @Override
            public final void a(qsa qsaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                pm4 pm4Var = pm4.this;
                LinearLayout linearLayout = pm4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(hm.R1(f6 - hm.L(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(hm.R1(f7 - hm.L(8.0f), 0.0f, f5));
                su suVar2 = pm4Var.a;
                linearLayout.setPivotX(suVar2.getTranslationX() + hm.L(28.0f));
                linearLayout.setPivotY(suVar2.getTranslationY() + hm.L(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(hm.R1(suVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(hm.R1(suVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                suVar2.setTranslationX(hm.R1(f6, (pm4Var.getWidth() / 2.0f) - hm.L(28.0f), f5));
                suVar2.setTranslationY(hm.R1(f7, (pm4Var.getHeight() / 2.0f) - hm.L(28.0f), f5));
                suVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(co2.f(f5, pm4Var.w, 2046820352));
                pm4Var.invalidate();
            }
        });
        qsaVar.a(new yt3() {
            @Override
            public final void a(qsa qsaVar2, boolean z2, float f3, float f4) {
                pm4 pm4Var = pm4.this;
                su suVar2 = pm4Var.a;
                suVar2.setTranslationX(translationX);
                suVar2.setTranslationY(translationY);
                if (!z) {
                    pm4Var.x.setVisibility(8);
                }
            }
        });
        qsaVar.h();
    }

    public final void d() {
        hg0 h0 = brb.h0(hm.L(56.0f), brb.w0(null, brb.P9, false), brb.w0(null, brb.Q9, false));
        Drawable mutate = getResources().getDrawable(2131231201).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        go2 go2Var = new go2(mutate, h0, 0, 0);
        int L = hm.L(56.0f);
        int L2 = hm.L(56.0f);
        go2Var.e = L;
        go2Var.f = L2;
        this.b = go2Var;
        Drawable drawable = getResources().getDrawable(2131232583);
        asb.x(this, drawable, brb.h5, null, mode);
        this.x.setBackground(drawable);
        asb.X(this.y, brb.j5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.q4) {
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
        su suVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        suVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        suVar.setTranslationY(b);
        qsa qsaVar = new qsa(suVar, qsa.o, suVar.getTranslationX());
        rsa rsaVar = new rsa(suVar.getTranslationX());
        rsaVar.b(650.0f);
        rsaVar.a(0.75f);
        qsaVar.m = rsaVar;
        this.c = qsaVar;
        qsa qsaVar2 = new qsa(suVar, qsa.p, suVar.getTranslationY());
        rsa rsaVar2 = new rsa(suVar.getTranslationY());
        rsaVar2.b(650.0f);
        rsaVar2.a(0.75f);
        qsaVar2.m = rsaVar2;
        this.d = qsaVar2;
        op7.e().b(this, op7.q4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        su suVar = this.a;
        if (suVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        suVar.setTranslationX(a(displayMetrics, f));
        suVar.setTranslationY(b(displayMetrics, suVar.getTranslationY()));
        this.c.m.i = suVar.getTranslationX();
        this.d.m.i = suVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        op7.e().n(this, op7.q4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        su suVar = this.a;
        canvas.translate(suVar.getTranslationX(), suVar.getTranslationY());
        canvas.scale(suVar.getScaleX(), suVar.getScaleY(), suVar.getPivotX(), suVar.getPivotY());
        this.b.setAlpha((int) (suVar.getAlpha() * 255.0f));
        this.b.setBounds(suVar.getLeft(), suVar.getTop(), suVar.getRight(), suVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
