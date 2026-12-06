package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class oi extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final ww7 e;

    public oi(Activity activity, ni niVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = niVar;
        this.c = new hsb(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        hsb hsbVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = svb.G6;
                ((hsb) obj).c((getWidth() - ((hsb) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, svb.x0(null, i, false), canvas);
                if (!fg6.c0) {
                    if (((ni) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (hsbVar = (hsb) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        hsbVar = new hsb(str, 18.0f, null);
                        this.d = hsbVar;
                    }
                    hsbVar.c((getWidth() / 2.0f) + ul.M(43.0f), (getHeight() / 2.0f) + ul.M(1.0f), 1.0f, svb.x0(null, i, false), canvas);
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        Object obj = this.c;
        ww7 ww7Var = this.e;
        switch (b) {
            case 1:
                si siVar = (si) ww7Var;
                ri riVar = (ri) this.d;
                ww7 ww7Var2 = (ww7) obj;
                this.b = true;
                Point point = ul.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ww7Var2.setItemCount(i3);
                riVar.setItemCount(i3);
                siVar.setItemCount(i3);
                ww7Var2.getLayoutParams().height = ul.M(42.0f) * i3;
                riVar.getLayoutParams().height = ul.M(42.0f) * i3;
                siVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                vi viVar = (vi) ww7Var;
                ti tiVar = (ti) this.d;
                ww7 ww7Var3 = (ww7) obj;
                this.b = true;
                Point point2 = ul.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ww7Var3.setItemCount(i3);
                tiVar.setItemCount(i3);
                viVar.setItemCount(i3);
                ww7Var3.getLayoutParams().height = ul.M(42.0f) * i3;
                tiVar.getLayoutParams().height = ul.M(42.0f) * i3;
                viVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                aj ajVar = (aj) ww7Var;
                zi ziVar = (zi) this.d;
                ww7 ww7Var4 = (ww7) obj;
                this.b = true;
                Point point3 = ul.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                ww7Var4.setItemCount(i3);
                ziVar.setItemCount(i3);
                ajVar.setItemCount(i3);
                ww7Var4.getLayoutParams().height = ul.M(42.0f) * i3;
                ziVar.getLayoutParams().height = ul.M(42.0f) * i3;
                ajVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                dj djVar = (dj) ww7Var;
                cj cjVar = (cj) this.d;
                ww7 ww7Var5 = (ww7) obj;
                this.b = true;
                Point point4 = ul.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                ww7Var5.setItemCount(i3);
                cjVar.setItemCount(i3);
                djVar.setItemCount(i3);
                ww7Var5.getLayoutParams().height = ul.M(42.0f) * i3;
                cjVar.getLayoutParams().height = ul.M(42.0f) * i3;
                djVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                ij ijVar = (ij) this.d;
                hj hjVar = (hj) obj;
                this.b = true;
                Point point5 = ul.q;
                if (point5.x > point5.y) {
                    i3 = 3;
                }
                hjVar.setItemCount(i3);
                hjVar.getLayoutParams().height = ul.M(42.0f) * i3;
                ijVar.setItemCount(i3);
                ijVar.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var.setItemCount(i3);
                ww7Var.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                ww7 ww7Var6 = (ww7) this.d;
                ww7 ww7Var7 = (ww7) obj;
                this.b = true;
                Point point6 = ul.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                ww7Var7.setItemCount(i3);
                ww7Var6.setItemCount(i3);
                ww7Var.setItemCount(i3);
                ww7Var7.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var6.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                qj qjVar = (qj) ww7Var;
                pj pjVar = (pj) this.d;
                ww7 ww7Var8 = (ww7) obj;
                this.b = true;
                Point point7 = ul.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                ww7Var8.setItemCount(i3);
                pjVar.setItemCount(i3);
                qjVar.setItemCount(i3);
                ww7Var8.getLayoutParams().height = ul.M(42.0f) * i3;
                pjVar.getLayoutParams().height = ul.M(42.0f) * i3;
                qjVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 5:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 6:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 7:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public oi(Context context, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = ww7Var;
        this.d = ww7Var2;
        this.e = ww7Var3;
        this.b = false;
    }
}
