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
public final class gp4 extends FrameLayout implements kv7 {
    public ag9 E;
    public ArrayList F;
    public int G;
    public j7a a;
    public lp2 b;
    public jza c;
    public jza d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public bp4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return c4f.a(f, bm.M(16.0f), displayMetrics.widthPixels - bm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return c4f.a(f, bm.M(16.0f), displayMetrics.heightPixels - bm.M(72.0f));
    }

    private List<yo4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new yo4("Theme"));
        arrayList.add(new yo4("Draw action bar shadow", new cp3((byte) 6)));
        arrayList.add(new yo4(fi6.M0(2131751606, null)));
        if (doa.F0) {
            i = 2131751597;
        } else {
            i = 2131751589;
        }
        arrayList.add(new yo4(fi6.M0(i, null), new bp4(this, (byte) 0)));
        if (vxb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new yo4(str, new cp3((byte) 7)));
        arrayList.add(new yo4(fi6.M0(2131751572, null), new bp4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        j7a j7aVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                dr5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof zo4) {
                    arrayList.addAll(((zo4) N).E());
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
        final float translationX = j7aVar.getTranslationX();
        final float translationY = j7aVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        jza jzaVar = new jza(new so4(f));
        kza n = ds1.n(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        n.i = f2;
        jzaVar.m = n;
        jzaVar.b(new ov3() {
            @Override
            public final void a(jza jzaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                gp4 gp4Var = gp4.this;
                LinearLayout linearLayout = gp4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(bm.U1(f6 - bm.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(bm.U1(f7 - bm.M(8.0f), 0.0f, f5));
                j7a j7aVar2 = gp4Var.a;
                linearLayout.setPivotX(j7aVar2.getTranslationX() + bm.M(28.0f));
                linearLayout.setPivotY(j7aVar2.getTranslationY() + bm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(bm.U1(j7aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(bm.U1(j7aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                j7aVar2.setTranslationX(bm.U1(f6, (gp4Var.getWidth() / 2.0f) - bm.M(28.0f), f5));
                j7aVar2.setTranslationY(bm.U1(f7, (gp4Var.getHeight() / 2.0f) - bm.M(28.0f), f5));
                j7aVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(hp2.f(f5, gp4Var.w, 2046820352));
                gp4Var.invalidate();
            }
        });
        jzaVar.a(new nv3() {
            @Override
            public final void a(jza jzaVar2, boolean z2, float f3, float f4) {
                gp4 gp4Var = gp4.this;
                j7a j7aVar2 = gp4Var.a;
                j7aVar2.setTranslationX(translationX);
                j7aVar2.setTranslationY(translationY);
                if (!z) {
                    gp4Var.x.setVisibility(8);
                }
            }
        });
        jzaVar.h();
    }

    public final void d() {
        tv9 f0 = vxb.f0(bm.M(56.0f), vxb.v0(null, vxb.J9, false), vxb.v0(null, vxb.K9, false));
        Drawable mutate = getResources().getDrawable(2131231203).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        lp2 lp2Var = new lp2(mutate, f0, 0, 0);
        int M = bm.M(56.0f);
        int M2 = bm.M(56.0f);
        lp2Var.e = M;
        lp2Var.f = M2;
        this.b = lp2Var;
        Drawable drawable = getResources().getDrawable(2131232592);
        xyb.x(this, drawable, vxb.b5, null, mode);
        this.x.setBackground(drawable);
        xyb.X(this.y, vxb.d5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.s4) {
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
        j7a j7aVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        j7aVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        j7aVar.setTranslationY(b);
        jza jzaVar = new jza(j7aVar, jza.o, j7aVar.getTranslationX());
        kza kzaVar = new kza(j7aVar.getTranslationX());
        kzaVar.b(650.0f);
        kzaVar.a(0.75f);
        jzaVar.m = kzaVar;
        this.c = jzaVar;
        jza jzaVar2 = new jza(j7aVar, jza.p, j7aVar.getTranslationY());
        kza kzaVar2 = new kza(j7aVar.getTranslationY());
        kzaVar2.b(650.0f);
        kzaVar2.a(0.75f);
        jzaVar2.m = kzaVar2;
        this.d = jzaVar2;
        ov7.e().b(this, ov7.s4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        j7a j7aVar = this.a;
        if (j7aVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        j7aVar.setTranslationX(a(displayMetrics, f));
        j7aVar.setTranslationY(b(displayMetrics, j7aVar.getTranslationY()));
        this.c.m.i = j7aVar.getTranslationX();
        this.d.m.i = j7aVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        ov7.e().n(this, ov7.s4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        j7a j7aVar = this.a;
        canvas.translate(j7aVar.getTranslationX(), j7aVar.getTranslationY());
        canvas.scale(j7aVar.getScaleX(), j7aVar.getScaleY(), j7aVar.getPivotX(), j7aVar.getPivotY());
        this.b.setAlpha((int) (j7aVar.getAlpha() * 255.0f));
        this.b.setBounds(j7aVar.getLeft(), j7aVar.getTop(), j7aVar.getRight(), j7aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
