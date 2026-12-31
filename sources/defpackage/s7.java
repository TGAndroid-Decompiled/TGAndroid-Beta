package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class s7 extends FrameLayout implements ka4, tue {
    public int H;
    public int I;
    public in2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final zn0 a;
    public in2 b;
    public final wf0 c;
    public final ImageView d;
    public final TextView e;
    public yj4 f;
    public final b1 h;
    public final wue n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public in2 y;

    public s7(Context context, wue wueVar) {
        super(context);
        this.a = new zn0(0, this, t43.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = wueVar;
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        addView(wf0Var, g2i.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231278);
        addView(imageView, g2i.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, g2i.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = pm.M(28.0f);
        updateColors();
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, ave.k0(this.w));
        super.dispatchDraw(canvas);
    }

    public yj4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(yj4 yj4Var) {
        this.f = yj4Var;
        this.s = false;
        String str = yj4Var.c;
        if (str == null) {
            str = rf6.M0(yj4Var.b, null);
        }
        this.e.setText(str);
        in2 K = ave.K(pm.M(32.0f), yj4Var.a);
        this.b = K;
        int i = ave.xi;
        wue wueVar = this.n;
        ave.A1(K, ave.u0(i, wueVar), false);
        in2 in2Var = this.b;
        int i2 = ave.Bi;
        ave.A1(in2Var, ave.u0(i2, wueVar), true);
        byte b = yj4Var.d;
        float f = 16.0f;
        wf0 wf0Var = this.c;
        if (b == 4) {
            TLObject tLObject = yj4Var.f;
            if (tLObject instanceof s8d) {
                s8d s8dVar = (s8d) tLObject;
                if (zhf.h(zhf.w0).f().id == s8dVar.id) {
                    in2 K2 = ave.K(pm.M(32.0f), 2131231006);
                    int M = pm.M(16.0f);
                    int M2 = pm.M(16.0f);
                    K2.e = M;
                    K2.f = M2;
                    ave.A1(K2, ave.u0(i, wueVar), false);
                    ave.A1(K2, ave.u0(i2, wueVar), true);
                    wf0Var.setImageDrawable(K2);
                    return;
                }
                wf0Var.getImageReceiver().o0(pm.M(16.0f));
                wf0Var.getImageReceiver().S(s8dVar, this.b, null);
            } else if (tLObject instanceof iqb) {
                iqb iqbVar = (iqb) tLObject;
                this.s = gd2.Y(iqbVar);
                ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M3 = pm.M(f);
                this.x = M3;
                imageReceiver.o0(M3);
                wf0Var.getImageReceiver().S(iqbVar, this.b, null);
            }
        } else if (b == 7) {
            in2 K3 = ave.K(pm.M(32.0f), 2131230999);
            int M4 = pm.M(16.0f);
            int M5 = pm.M(16.0f);
            K3.e = M4;
            K3.f = M5;
            ave.A1(K3, ave.u0(i, wueVar), false);
            ave.A1(K3, ave.u0(i2, wueVar), true);
            wf0Var.setImageDrawable(K3);
            this.y = K3;
            this.H = ave.u0(i, wueVar);
            this.I = ave.u0(i2, wueVar);
        } else {
            wf0Var.setImageDrawable(this.b);
        }
    }

    public void setExpanded(boolean z) {
        TextView textView = this.e;
        if (z) {
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
        setSelectedForDelete(false);
    }

    public void setSelectedForDelete(boolean z) {
        zn0 zn0Var = this.a;
        if (zn0Var.f != z) {
            b1 b1Var = this.h;
            pm.r(b1Var);
            zn0Var.a(z, true);
            if (z) {
                pm.i3(b1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        float f = this.a.e;
        boolean z = this.r;
        wue wueVar = this.n;
        if (z) {
            u0 = ave.q1(0.075f, ave.u0(ave.A6, wueVar));
        } else {
            u0 = ave.u0(ave.Li, wueVar);
        }
        int i = ave.xi;
        int u02 = ave.u0(i, wueVar);
        int u03 = ave.u0(ave.A6, wueVar);
        int i2 = ave.Bi;
        int u04 = ave.u0(i2, wueVar);
        this.w = en2.f(f, u0, u02);
        this.e.setTextColor(en2.f(f, u03, u04));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.M || this.N != u04) {
            imageView.setColorFilter(u04);
            this.M = imageView.getColorFilter();
            this.N = u04;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int u05 = ave.u0(i, wueVar);
        int u06 = ave.u0(i2, wueVar);
        in2 in2Var = this.b;
        if (in2Var != null && (in2Var != this.J || u05 != this.K || u06 != this.L)) {
            ave.A1(in2Var, u05, false);
            ave.A1(this.b, u06, true);
            this.J = this.b;
            this.K = u05;
            this.L = u06;
        }
        float f3 = 1.0f - f;
        wf0 wf0Var = this.c;
        wf0Var.setAlpha(f3);
        yj4 yj4Var = this.f;
        if (yj4Var != null && yj4Var.d == 7) {
            in2 in2Var2 = this.y;
            if (in2Var2 != null) {
                if (u05 != this.H || u06 != this.I) {
                    ave.A1(in2Var2, u05, false);
                    ave.A1(this.y, u06, true);
                    this.H = u05;
                    this.I = u06;
                    wf0Var.invalidate();
                }
            } else {
                setData(yj4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G0(float f, int i) {
    }
}
