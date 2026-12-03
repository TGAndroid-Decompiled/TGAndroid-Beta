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
public final class do4 extends FrameLayout implements zr7 {
    public lc9 E;
    public ArrayList F;
    public int G;
    public eu a;
    public po2 b;
    public mva c;
    public mva d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public xn4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return yze.a(f, ol.M(16.0f), displayMetrics.widthPixels - ol.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return yze.a(f, ol.M(16.0f), displayMetrics.heightPixels - ol.M(72.0f));
    }

    private List<un4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new un4("Theme"));
        arrayList.add(new un4("Draw action bar shadow", new go3((byte) 7)));
        arrayList.add(new un4("Show blur settings", new xn4(this, (byte) 0)));
        arrayList.add(new un4(of6.M0(2131751604, null)));
        if (lka.E0) {
            i = 2131751595;
        } else {
            i = 2131751587;
        }
        arrayList.add(new un4(of6.M0(i, null), new xn4(this, (byte) 1)));
        if (wtb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new un4(str, new go3((byte) 8)));
        arrayList.add(new un4(of6.M0(2131751570, null), new xn4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        eu euVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                qo5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof vn4) {
                    arrayList.addAll(((vn4) N).E());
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
        final float translationX = euVar.getTranslationX();
        final float translationY = euVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        mva mvaVar = new mva(new on4(f));
        nva j = cq1.j(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        j.i = f2;
        mvaVar.m = j;
        mvaVar.b(new su3() {
            @Override
            public final void a(mva mvaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                do4 do4Var = do4.this;
                LinearLayout linearLayout = do4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(ol.S1(f6 - ol.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(ol.S1(f7 - ol.M(8.0f), 0.0f, f5));
                eu euVar2 = do4Var.a;
                linearLayout.setPivotX(euVar2.getTranslationX() + ol.M(28.0f));
                linearLayout.setPivotY(euVar2.getTranslationY() + ol.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(ol.S1(euVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(ol.S1(euVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                euVar2.setTranslationX(ol.S1(f6, (do4Var.getWidth() / 2.0f) - ol.M(28.0f), f5));
                euVar2.setTranslationY(ol.S1(f7, (do4Var.getHeight() / 2.0f) - ol.M(28.0f), f5));
                euVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(lo2.f(f5, do4Var.w, 2046820352));
                do4Var.invalidate();
            }
        });
        mvaVar.a(new ru3() {
            @Override
            public final void a(mva mvaVar2, boolean z2, float f3, float f4) {
                do4 do4Var = do4.this;
                eu euVar2 = do4Var.a;
                euVar2.setTranslationX(translationX);
                euVar2.setTranslationY(translationY);
                if (!z) {
                    do4Var.x.setVisibility(8);
                }
            }
        });
        mvaVar.h();
    }

    public final void d() {
        eg0 h0 = wtb.h0(ol.M(56.0f), wtb.w0(null, wtb.P9, false), wtb.w0(null, wtb.Q9, false));
        Drawable mutate = getResources().getDrawable(2131231203).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        po2 po2Var = new po2(mutate, h0, 0, 0);
        int M = ol.M(56.0f);
        int M2 = ol.M(56.0f);
        po2Var.e = M;
        po2Var.f = M2;
        this.b = po2Var;
        Drawable drawable = getResources().getDrawable(2131232586);
        uub.x(this, drawable, wtb.h5, null, mode);
        this.x.setBackground(drawable);
        uub.X(this.y, wtb.j5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.q4) {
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
        eu euVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        euVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        euVar.setTranslationY(b);
        mva mvaVar = new mva(euVar, mva.o, euVar.getTranslationX());
        nva nvaVar = new nva(euVar.getTranslationX());
        nvaVar.b(650.0f);
        nvaVar.a(0.75f);
        mvaVar.m = nvaVar;
        this.c = mvaVar;
        mva mvaVar2 = new mva(euVar, mva.p, euVar.getTranslationY());
        nva nvaVar2 = new nva(euVar.getTranslationY());
        nvaVar2.b(650.0f);
        nvaVar2.a(0.75f);
        mvaVar2.m = nvaVar2;
        this.d = mvaVar2;
        ds7.e().b(this, ds7.q4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        eu euVar = this.a;
        if (euVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        euVar.setTranslationX(a(displayMetrics, f));
        euVar.setTranslationY(b(displayMetrics, euVar.getTranslationY()));
        this.c.m.i = euVar.getTranslationX();
        this.d.m.i = euVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        ds7.e().n(this, ds7.q4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        eu euVar = this.a;
        canvas.translate(euVar.getTranslationX(), euVar.getTranslationY());
        canvas.scale(euVar.getScaleX(), euVar.getScaleY(), euVar.getPivotX(), euVar.getPivotY());
        this.b.setAlpha((int) (euVar.getAlpha() * 255.0f));
        this.b.setBounds(euVar.getLeft(), euVar.getTop(), euVar.getRight(), euVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
