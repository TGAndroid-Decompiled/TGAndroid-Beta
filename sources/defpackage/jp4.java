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
public final class jp4 extends FrameLayout implements qv7 {
    public gg9 E;
    public ArrayList F;
    public int G;
    public p7a a;
    public lp2 b;
    public pza c;
    public pza d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public ep4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return q4f.a(f, bm.M(16.0f), displayMetrics.widthPixels - bm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return q4f.a(f, bm.M(16.0f), displayMetrics.heightPixels - bm.M(72.0f));
    }

    private List<bp4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new bp4("Theme"));
        arrayList.add(new bp4("Draw action bar shadow", new fp3((byte) 6)));
        arrayList.add(new bp4(ki6.M0(2131751606, null)));
        if (joa.F0) {
            i = 2131751597;
        } else {
            i = 2131751589;
        }
        arrayList.add(new bp4(ki6.M0(i, null), new ep4(this, (byte) 0)));
        if (gyb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new bp4(str, new fp3((byte) 7)));
        arrayList.add(new bp4(ki6.M0(2131751572, null), new ep4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        p7a p7aVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                ir5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof cp4) {
                    arrayList.addAll(((cp4) N).F());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).r0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.F());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).q0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.F());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.E.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = p7aVar.getTranslationX();
        final float translationY = p7aVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        pza pzaVar = new pza(new vo4(f));
        qza n = ds1.n(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        n.i = f2;
        pzaVar.m = n;
        pzaVar.b(new rv3() {
            @Override
            public final void a(pza pzaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                jp4 jp4Var = jp4.this;
                LinearLayout linearLayout = jp4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(bm.U1(f6 - bm.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(bm.U1(f7 - bm.M(8.0f), 0.0f, f5));
                p7a p7aVar2 = jp4Var.a;
                linearLayout.setPivotX(p7aVar2.getTranslationX() + bm.M(28.0f));
                linearLayout.setPivotY(p7aVar2.getTranslationY() + bm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(bm.U1(p7aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(bm.U1(p7aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                p7aVar2.setTranslationX(bm.U1(f6, (jp4Var.getWidth() / 2.0f) - bm.M(28.0f), f5));
                p7aVar2.setTranslationY(bm.U1(f7, (jp4Var.getHeight() / 2.0f) - bm.M(28.0f), f5));
                p7aVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(hp2.f(f5, jp4Var.w, 2046820352));
                jp4Var.invalidate();
            }
        });
        pzaVar.a(new qv3() {
            @Override
            public final void a(pza pzaVar2, boolean z2, float f3, float f4) {
                jp4 jp4Var = jp4.this;
                p7a p7aVar2 = jp4Var.a;
                p7aVar2.setTranslationX(translationX);
                p7aVar2.setTranslationY(translationY);
                if (!z) {
                    jp4Var.x.setVisibility(8);
                }
            }
        });
        pzaVar.h();
    }

    public final void d() {
        zv9 f0 = gyb.f0(bm.M(56.0f), gyb.v0(null, gyb.J9, false), gyb.v0(null, gyb.K9, false));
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
        izb.x(this, drawable, gyb.b5, null, mode);
        this.x.setBackground(drawable);
        izb.X(this.y, gyb.d5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.s4) {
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
        p7a p7aVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        p7aVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        p7aVar.setTranslationY(b);
        pza pzaVar = new pza(p7aVar, pza.o, p7aVar.getTranslationX());
        qza qzaVar = new qza(p7aVar.getTranslationX());
        qzaVar.b(650.0f);
        qzaVar.a(0.75f);
        pzaVar.m = qzaVar;
        this.c = pzaVar;
        pza pzaVar2 = new pza(p7aVar, pza.p, p7aVar.getTranslationY());
        qza qzaVar2 = new qza(p7aVar.getTranslationY());
        qzaVar2.b(650.0f);
        qzaVar2.a(0.75f);
        pzaVar2.m = qzaVar2;
        this.d = pzaVar2;
        uv7.e().b(this, uv7.s4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        p7a p7aVar = this.a;
        if (p7aVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        p7aVar.setTranslationX(a(displayMetrics, f));
        p7aVar.setTranslationY(b(displayMetrics, p7aVar.getTranslationY()));
        this.c.m.i = p7aVar.getTranslationX();
        this.d.m.i = p7aVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        uv7.e().n(this, uv7.s4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        p7a p7aVar = this.a;
        canvas.translate(p7aVar.getTranslationX(), p7aVar.getTranslationY());
        canvas.scale(p7aVar.getScaleX(), p7aVar.getScaleY(), p7aVar.getPivotX(), p7aVar.getPivotY());
        this.b.setAlpha((int) (p7aVar.getAlpha() * 255.0f));
        this.b.setBounds(p7aVar.getLeft(), p7aVar.getTop(), p7aVar.getRight(), p7aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
