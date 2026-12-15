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
public final class jp4 extends FrameLayout implements ov7 {
    public eg9 E;
    public ArrayList F;
    public int G;
    public n7a a;
    public lp2 b;
    public nza c;
    public nza d;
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
        return o4f.a(f, bm.M(16.0f), displayMetrics.widthPixels - bm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return o4f.a(f, bm.M(16.0f), displayMetrics.heightPixels - bm.M(72.0f));
    }

    private List<bp4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new bp4("Theme"));
        arrayList.add(new bp4("Draw action bar shadow", new fp3((byte) 6)));
        arrayList.add(new bp4(ii6.M0(2131751606, null)));
        if (hoa.F0) {
            i = 2131751597;
        } else {
            i = 2131751589;
        }
        arrayList.add(new bp4(ii6.M0(i, null), new ep4(this, (byte) 0)));
        if (eyb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new bp4(str, new fp3((byte) 7)));
        arrayList.add(new bp4(ii6.M0(2131751572, null), new ep4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        n7a n7aVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                gr5 N = ((LaunchActivity) getContext()).N();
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
        final float translationX = n7aVar.getTranslationX();
        final float translationY = n7aVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        nza nzaVar = new nza(new vo4(f));
        oza n = ds1.n(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        n.i = f2;
        nzaVar.m = n;
        nzaVar.b(new rv3() {
            @Override
            public final void a(nza nzaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                jp4 jp4Var = jp4.this;
                LinearLayout linearLayout = jp4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(bm.U1(f6 - bm.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(bm.U1(f7 - bm.M(8.0f), 0.0f, f5));
                n7a n7aVar2 = jp4Var.a;
                linearLayout.setPivotX(n7aVar2.getTranslationX() + bm.M(28.0f));
                linearLayout.setPivotY(n7aVar2.getTranslationY() + bm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(bm.U1(n7aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(bm.U1(n7aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                n7aVar2.setTranslationX(bm.U1(f6, (jp4Var.getWidth() / 2.0f) - bm.M(28.0f), f5));
                n7aVar2.setTranslationY(bm.U1(f7, (jp4Var.getHeight() / 2.0f) - bm.M(28.0f), f5));
                n7aVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(hp2.f(f5, jp4Var.w, 2046820352));
                jp4Var.invalidate();
            }
        });
        nzaVar.a(new qv3() {
            @Override
            public final void a(nza nzaVar2, boolean z2, float f3, float f4) {
                jp4 jp4Var = jp4.this;
                n7a n7aVar2 = jp4Var.a;
                n7aVar2.setTranslationX(translationX);
                n7aVar2.setTranslationY(translationY);
                if (!z) {
                    jp4Var.x.setVisibility(8);
                }
            }
        });
        nzaVar.h();
    }

    public final void d() {
        xv9 f0 = eyb.f0(bm.M(56.0f), eyb.v0(null, eyb.J9, false), eyb.v0(null, eyb.K9, false));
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
        gzb.x(this, drawable, eyb.b5, null, mode);
        this.x.setBackground(drawable);
        gzb.X(this.y, eyb.d5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.s4) {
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
        n7a n7aVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        n7aVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        n7aVar.setTranslationY(b);
        nza nzaVar = new nza(n7aVar, nza.o, n7aVar.getTranslationX());
        oza ozaVar = new oza(n7aVar.getTranslationX());
        ozaVar.b(650.0f);
        ozaVar.a(0.75f);
        nzaVar.m = ozaVar;
        this.c = nzaVar;
        nza nzaVar2 = new nza(n7aVar, nza.p, n7aVar.getTranslationY());
        oza ozaVar2 = new oza(n7aVar.getTranslationY());
        ozaVar2.b(650.0f);
        ozaVar2.a(0.75f);
        nzaVar2.m = ozaVar2;
        this.d = nzaVar2;
        sv7.e().b(this, sv7.s4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        n7a n7aVar = this.a;
        if (n7aVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        n7aVar.setTranslationX(a(displayMetrics, f));
        n7aVar.setTranslationY(b(displayMetrics, n7aVar.getTranslationY()));
        this.c.m.i = n7aVar.getTranslationX();
        this.d.m.i = n7aVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        sv7.e().n(this, sv7.s4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        n7a n7aVar = this.a;
        canvas.translate(n7aVar.getTranslationX(), n7aVar.getTranslationY());
        canvas.scale(n7aVar.getScaleX(), n7aVar.getScaleY(), n7aVar.getPivotX(), n7aVar.getPivotY());
        this.b.setAlpha((int) (n7aVar.getAlpha() * 255.0f));
        this.b.setBounds(n7aVar.getLeft(), n7aVar.getTop(), n7aVar.getRight(), n7aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
