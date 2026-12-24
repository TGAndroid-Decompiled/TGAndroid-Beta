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
public final class hp4 extends FrameLayout implements tw7 {
    public bi9 E;
    public ArrayList F;
    public int G;
    public k9a a;
    public jp2 b;
    public l1b c;
    public l1b d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public cp4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return u7f.a(f, bm.M(16.0f), displayMetrics.widthPixels - bm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return u7f.a(f, bm.M(16.0f), displayMetrics.heightPixels - bm.M(72.0f));
    }

    private List<zo4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zo4("Theme"));
        arrayList.add(new zo4("Draw action bar shadow", new fp3((byte) 6)));
        arrayList.add(new zo4(wi6.M0(2131751603, null)));
        if (hqa.G0) {
            i = 2131751594;
        } else {
            i = 2131751586;
        }
        arrayList.add(new zo4(wi6.M0(i, null), new cp4(this, (byte) 0)));
        if (p0c.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new zo4(str, new fp3((byte) 7)));
        arrayList.add(new zo4(wi6.M0(2131751569, null), new cp4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        k9a k9aVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                tr5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof ap4) {
                    arrayList.addAll(((ap4) O).E());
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
        final float translationX = k9aVar.getTranslationX();
        final float translationY = k9aVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        l1b l1bVar = new l1b(new to4(f));
        m1b n = xr1.n(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        n.i = f2;
        l1bVar.m = n;
        l1bVar.b(new sv3() {
            @Override
            public final void a(l1b l1bVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                hp4 hp4Var = hp4.this;
                LinearLayout linearLayout = hp4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(bm.V1(f6 - bm.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(bm.V1(f7 - bm.M(8.0f), 0.0f, f5));
                k9a k9aVar2 = hp4Var.a;
                linearLayout.setPivotX(k9aVar2.getTranslationX() + bm.M(28.0f));
                linearLayout.setPivotY(k9aVar2.getTranslationY() + bm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(bm.V1(k9aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(bm.V1(k9aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                k9aVar2.setTranslationX(bm.V1(f6, (hp4Var.getWidth() / 2.0f) - bm.M(28.0f), f5));
                k9aVar2.setTranslationY(bm.V1(f7, (hp4Var.getHeight() / 2.0f) - bm.M(28.0f), f5));
                k9aVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(fp2.f(f5, hp4Var.w, 2046820352));
                hp4Var.invalidate();
            }
        });
        l1bVar.a(new rv3() {
            @Override
            public final void a(l1b l1bVar2, boolean z2, float f3, float f4) {
                hp4 hp4Var = hp4.this;
                k9a k9aVar2 = hp4Var.a;
                k9aVar2.setTranslationX(translationX);
                k9aVar2.setTranslationY(translationY);
                if (!z) {
                    hp4Var.x.setVisibility(8);
                }
            }
        });
        l1bVar.h();
    }

    public final void d() {
        tx9 g0 = p0c.g0(bm.M(56.0f), p0c.v0(null, p0c.J9, false), p0c.v0(null, p0c.K9, false));
        Drawable mutate = getResources().getDrawable(2131231205).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        jp2 jp2Var = new jp2(mutate, g0, 0, 0);
        int M = bm.M(56.0f);
        int M2 = bm.M(56.0f);
        jp2Var.e = M;
        jp2Var.f = M2;
        this.b = jp2Var;
        Drawable drawable = getResources().getDrawable(2131232596);
        r1c.x(this, drawable, p0c.b5, null, mode);
        this.x.setBackground(drawable);
        r1c.X(this.y, p0c.d5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.v4) {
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
        k9a k9aVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        k9aVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        k9aVar.setTranslationY(b);
        l1b l1bVar = new l1b(k9aVar, l1b.o, k9aVar.getTranslationX());
        m1b m1bVar = new m1b(k9aVar.getTranslationX());
        m1bVar.b(650.0f);
        m1bVar.a(0.75f);
        l1bVar.m = m1bVar;
        this.c = l1bVar;
        l1b l1bVar2 = new l1b(k9aVar, l1b.p, k9aVar.getTranslationY());
        m1b m1bVar2 = new m1b(k9aVar.getTranslationY());
        m1bVar2.b(650.0f);
        m1bVar2.a(0.75f);
        l1bVar2.m = m1bVar2;
        this.d = l1bVar2;
        xw7.e().b(this, xw7.v4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        k9a k9aVar = this.a;
        if (k9aVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        k9aVar.setTranslationX(a(displayMetrics, f));
        k9aVar.setTranslationY(b(displayMetrics, k9aVar.getTranslationY()));
        this.c.m.i = k9aVar.getTranslationX();
        this.d.m.i = k9aVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        xw7.e().n(this, xw7.v4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        k9a k9aVar = this.a;
        canvas.translate(k9aVar.getTranslationX(), k9aVar.getTranslationY());
        canvas.scale(k9aVar.getScaleX(), k9aVar.getScaleY(), k9aVar.getPivotX(), k9aVar.getPivotY());
        this.b.setAlpha((int) (k9aVar.getAlpha() * 255.0f));
        this.b.setBounds(k9aVar.getLeft(), k9aVar.getTop(), k9aVar.getRight(), k9aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
