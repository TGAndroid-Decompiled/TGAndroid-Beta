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
public final class hm4 extends FrameLayout implements ap7 {
    public l99 E;
    public ArrayList F;
    public int G;
    public st a;
    public in2 b;
    public hsa c;
    public hsa d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public cm4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return bwe.a(f, gl.M(16.0f), displayMetrics.widthPixels - gl.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return bwe.a(f, gl.M(16.0f), displayMetrics.heightPixels - gl.M(72.0f));
    }

    private List<zl4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zl4("Theme"));
        arrayList.add(new zl4("Draw action bar shadow", new tm3((byte) 7)));
        arrayList.add(new zl4("Show blur settings", new cm4(this, (byte) 0)));
        arrayList.add(new zl4(sc6.M0(2131751604, null)));
        if (kha.F0) {
            i = 2131751595;
        } else {
            i = 2131751587;
        }
        arrayList.add(new zl4(sc6.M0(i, null), new cm4(this, (byte) 1)));
        if (pqb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new zl4(str, new tm3((byte) 8)));
        arrayList.add(new zl4(sc6.M0(2131751570, null), new cm4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        st stVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                vl5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof am4) {
                    arrayList.addAll(((am4) N).D());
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
        final float translationX = stVar.getTranslationX();
        final float translationY = stVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        hsa hsaVar = new hsa(new tl4(f));
        isa j = dp1.j(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        j.i = f2;
        hsaVar.m = j;
        hsaVar.b(new at3() {
            @Override
            public final void a(hsa hsaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                hm4 hm4Var = hm4.this;
                LinearLayout linearLayout = hm4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(gl.S1(f6 - gl.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(gl.S1(f7 - gl.M(8.0f), 0.0f, f5));
                st stVar2 = hm4Var.a;
                linearLayout.setPivotX(stVar2.getTranslationX() + gl.M(28.0f));
                linearLayout.setPivotY(stVar2.getTranslationY() + gl.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(gl.S1(stVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(gl.S1(stVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                stVar2.setTranslationX(gl.S1(f6, (hm4Var.getWidth() / 2.0f) - gl.M(28.0f), f5));
                stVar2.setTranslationY(gl.S1(f7, (hm4Var.getHeight() / 2.0f) - gl.M(28.0f), f5));
                stVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(en2.f(f5, hm4Var.w, 2046820352));
                hm4Var.invalidate();
            }
        });
        hsaVar.a(new zs3() {
            @Override
            public final void a(hsa hsaVar2, boolean z2, float f3, float f4) {
                hm4 hm4Var = hm4.this;
                st stVar2 = hm4Var.a;
                stVar2.setTranslationX(translationX);
                stVar2.setTranslationY(translationY);
                if (!z) {
                    hm4Var.x.setVisibility(8);
                }
            }
        });
        hsaVar.h();
    }

    public final void d() {
        hf0 h0 = pqb.h0(gl.M(56.0f), pqb.w0(null, pqb.P9, false), pqb.w0(null, pqb.Q9, false));
        Drawable mutate = getResources().getDrawable(2131231203).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        in2 in2Var = new in2(mutate, h0, 0, 0);
        int M = gl.M(56.0f);
        int M2 = gl.M(56.0f);
        in2Var.e = M;
        in2Var.f = M2;
        this.b = in2Var;
        Drawable drawable = getResources().getDrawable(2131232585);
        nrb.x(this, drawable, pqb.h5, null, mode);
        this.x.setBackground(drawable);
        nrb.X(this.y, pqb.j5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.q4) {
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
        st stVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        stVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        stVar.setTranslationY(b);
        hsa hsaVar = new hsa(stVar, hsa.o, stVar.getTranslationX());
        isa isaVar = new isa(stVar.getTranslationX());
        isaVar.b(650.0f);
        isaVar.a(0.75f);
        hsaVar.m = isaVar;
        this.c = hsaVar;
        hsa hsaVar2 = new hsa(stVar, hsa.p, stVar.getTranslationY());
        isa isaVar2 = new isa(stVar.getTranslationY());
        isaVar2.b(650.0f);
        isaVar2.a(0.75f);
        hsaVar2.m = isaVar2;
        this.d = hsaVar2;
        ep7.e().b(this, ep7.q4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        st stVar = this.a;
        if (stVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        stVar.setTranslationX(a(displayMetrics, f));
        stVar.setTranslationY(b(displayMetrics, stVar.getTranslationY()));
        this.c.m.i = stVar.getTranslationX();
        this.d.m.i = stVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        ep7.e().n(this, ep7.q4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        st stVar = this.a;
        canvas.translate(stVar.getTranslationX(), stVar.getTranslationY());
        canvas.scale(stVar.getScaleX(), stVar.getScaleY(), stVar.getPivotX(), stVar.getPivotY());
        this.b.setAlpha((int) (stVar.getAlpha() * 255.0f));
        this.b.setBounds(stVar.getLeft(), stVar.getTop(), stVar.getRight(), stVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
