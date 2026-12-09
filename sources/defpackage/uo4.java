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
public final class uo4 extends FrameLayout implements zu7 {
    public hf9 E;
    public ArrayList F;
    public int G;
    public pu a;
    public zo2 b;
    public fya c;
    public fya d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public oo4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return r2f.a(f, bm.M(16.0f), displayMetrics.widthPixels - bm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return r2f.a(f, bm.M(16.0f), displayMetrics.heightPixels - bm.M(72.0f));
    }

    private List<lo4> getBuiltInDebugItems() {
        int i;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lo4("Theme"));
        arrayList.add(new lo4("Draw action bar shadow", new qo3((byte) 7)));
        arrayList.add(new lo4(kh6.M0(2131751605, null)));
        if (bna.E0) {
            i = 2131751596;
        } else {
            i = 2131751588;
        }
        arrayList.add(new lo4(kh6.M0(i, null), new oo4(this, (byte) 0)));
        if (nwb.I.o()) {
            str = "Switch to day theme";
        } else {
            str = "Switch to dark theme";
        }
        arrayList.add(new lo4(str, new qo3((byte) 8)));
        arrayList.add(new lo4(kh6.M0(2131751571, null), new oo4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        float f;
        pu puVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                jq5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof mo4) {
                    arrayList.addAll(((mo4) N).F());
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
        final float translationX = puVar.getTranslationX();
        final float translationY = puVar.getTranslationY();
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1000.0f;
        }
        fya fyaVar = new fya(new fo4(f));
        gya l = nq1.l(1000.0f, 900.0f, 1.0f);
        if (z) {
            f2 = 1000.0f;
        }
        l.i = f2;
        fyaVar.m = l;
        fyaVar.b(new cv3() {
            @Override
            public final void a(fya fyaVar2, float f3, float f4) {
                float f5 = f3 / 1000.0f;
                uo4 uo4Var = uo4.this;
                LinearLayout linearLayout = uo4Var.x;
                linearLayout.setAlpha(f5);
                float f6 = translationX;
                linearLayout.setTranslationX(bm.U1(f6 - bm.M(8.0f), 0.0f, f5));
                float f7 = translationY;
                linearLayout.setTranslationY(bm.U1(f7 - bm.M(8.0f), 0.0f, f5));
                pu puVar2 = uo4Var.a;
                linearLayout.setPivotX(puVar2.getTranslationX() + bm.M(28.0f));
                linearLayout.setPivotY(puVar2.getTranslationY() + bm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(bm.U1(puVar2.getWidth() / linearLayout.getWidth(), 1.0f, f5));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(bm.U1(puVar2.getHeight() / linearLayout.getHeight(), 1.0f, f5));
                }
                puVar2.setTranslationX(bm.U1(f6, (uo4Var.getWidth() / 2.0f) - bm.M(28.0f), f5));
                puVar2.setTranslationY(bm.U1(f7, (uo4Var.getHeight() / 2.0f) - bm.M(28.0f), f5));
                puVar2.setAlpha(1.0f - f5);
                window.setStatusBarColor(vo2.f(f5, uo4Var.w, 2046820352));
                uo4Var.invalidate();
            }
        });
        fyaVar.a(new bv3() {
            @Override
            public final void a(fya fyaVar2, boolean z2, float f3, float f4) {
                uo4 uo4Var = uo4.this;
                pu puVar2 = uo4Var.a;
                puVar2.setTranslationX(translationX);
                puVar2.setTranslationY(translationY);
                if (!z) {
                    uo4Var.x.setVisibility(8);
                }
            }
        });
        fyaVar.h();
    }

    public final void d() {
        pg0 h0 = nwb.h0(bm.M(56.0f), nwb.x0(null, nwb.P9, false), nwb.x0(null, nwb.Q9, false));
        Drawable mutate = getResources().getDrawable(2131231203).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        zo2 zo2Var = new zo2(mutate, h0, 0, 0);
        int M = bm.M(56.0f);
        int M2 = bm.M(56.0f);
        zo2Var.e = M;
        zo2Var.f = M2;
        this.b = zo2Var;
        Drawable drawable = getResources().getDrawable(2131232592);
        lxb.x(this, drawable, nwb.h5, null, mode);
        this.x.setBackground(drawable);
        lxb.X(this.y, nwb.j5, null);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.s4) {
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
        pu puVar = this.a;
        if (f != -1.0f && f < displayMetrics.widthPixels / 2.0f) {
            a = a(displayMetrics, -2.1474836E9f);
        } else {
            a = a(displayMetrics, 2.1474836E9f);
        }
        puVar.setTranslationX(a);
        if (f2 == -1.0f) {
            b = b(displayMetrics, 2.1474836E9f);
        } else {
            b = b(displayMetrics, f2);
        }
        puVar.setTranslationY(b);
        fya fyaVar = new fya(puVar, fya.o, puVar.getTranslationX());
        gya gyaVar = new gya(puVar.getTranslationX());
        gyaVar.b(650.0f);
        gyaVar.a(0.75f);
        fyaVar.m = gyaVar;
        this.c = fyaVar;
        fya fyaVar2 = new fya(puVar, fya.p, puVar.getTranslationY());
        gya gyaVar2 = new gya(puVar.getTranslationY());
        gyaVar2.b(650.0f);
        gyaVar2.a(0.75f);
        fyaVar2.m = gyaVar2;
        this.d = fyaVar2;
        dv7.e().b(this, dv7.s4);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        pu puVar = this.a;
        if (puVar.getTranslationX() >= displayMetrics.widthPixels / 2.0f) {
            f = 2.1474836E9f;
        } else {
            f = -2.1474836E9f;
        }
        puVar.setTranslationX(a(displayMetrics, f));
        puVar.setTranslationY(b(displayMetrics, puVar.getTranslationY()));
        this.c.m.i = puVar.getTranslationX();
        this.d.m.i = puVar.getTranslationY();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        dv7.e().n(this, dv7.s4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        pu puVar = this.a;
        canvas.translate(puVar.getTranslationX(), puVar.getTranslationY());
        canvas.scale(puVar.getScaleX(), puVar.getScaleY(), puVar.getPivotX(), puVar.getPivotY());
        this.b.setAlpha((int) (puVar.getAlpha() * 255.0f));
        this.b.setBounds(puVar.getLeft(), puVar.getTop(), puVar.getRight(), puVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
