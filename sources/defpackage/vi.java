package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class vi extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final s48 e;

    public vi(Activity activity, ui uiVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = uiVar;
        this.c = new y2c(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        y2c y2cVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = j6c.A6;
                ((y2c) obj).c((getWidth() - ((y2c) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, j6c.v0(null, i, false), canvas);
                if (!on6.c0) {
                    if (((ui) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (y2cVar = (y2c) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        y2cVar = new y2c(str, 18.0f, null);
                        this.d = y2cVar;
                    }
                    y2cVar.c((getWidth() / 2.0f) + cm.M(43.0f), (getHeight() / 2.0f) + cm.M(1.0f), 1.0f, j6c.v0(null, i, false), canvas);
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
        s48 s48Var = this.e;
        switch (b) {
            case 1:
                zi ziVar = (zi) s48Var;
                yi yiVar = (yi) this.d;
                s48 s48Var2 = (s48) obj;
                this.b = true;
                Point point = cm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                s48Var2.setItemCount(i3);
                yiVar.setItemCount(i3);
                ziVar.setItemCount(i3);
                s48Var2.getLayoutParams().height = cm.M(42.0f) * i3;
                yiVar.getLayoutParams().height = cm.M(42.0f) * i3;
                ziVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                cj cjVar = (cj) s48Var;
                aj ajVar = (aj) this.d;
                s48 s48Var3 = (s48) obj;
                this.b = true;
                Point point2 = cm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                s48Var3.setItemCount(i3);
                ajVar.setItemCount(i3);
                cjVar.setItemCount(i3);
                s48Var3.getLayoutParams().height = cm.M(42.0f) * i3;
                ajVar.getLayoutParams().height = cm.M(42.0f) * i3;
                cjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                hj hjVar = (hj) s48Var;
                gj gjVar = (gj) this.d;
                s48 s48Var4 = (s48) obj;
                this.b = true;
                Point point3 = cm.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                s48Var4.setItemCount(i3);
                gjVar.setItemCount(i3);
                hjVar.setItemCount(i3);
                s48Var4.getLayoutParams().height = cm.M(42.0f) * i3;
                gjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                hjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                kj kjVar = (kj) s48Var;
                jj jjVar = (jj) this.d;
                s48 s48Var5 = (s48) obj;
                this.b = true;
                Point point4 = cm.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                s48Var5.setItemCount(i3);
                jjVar.setItemCount(i3);
                kjVar.setItemCount(i3);
                s48Var5.getLayoutParams().height = cm.M(42.0f) * i3;
                jjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                kjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                pj pjVar = (pj) this.d;
                oj ojVar = (oj) obj;
                this.b = true;
                Point point5 = cm.q;
                if (point5.x > point5.y) {
                    i3 = 3;
                }
                ojVar.setItemCount(i3);
                ojVar.getLayoutParams().height = cm.M(42.0f) * i3;
                pjVar.setItemCount(i3);
                pjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var.setItemCount(i3);
                s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                s48 s48Var6 = (s48) this.d;
                s48 s48Var7 = (s48) obj;
                this.b = true;
                Point point6 = cm.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                s48Var7.setItemCount(i3);
                s48Var6.setItemCount(i3);
                s48Var.setItemCount(i3);
                s48Var7.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var6.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                xj xjVar = (xj) s48Var;
                wj wjVar = (wj) this.d;
                s48 s48Var8 = (s48) obj;
                this.b = true;
                Point point7 = cm.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                s48Var8.setItemCount(i3);
                wjVar.setItemCount(i3);
                xjVar.setItemCount(i3);
                s48Var8.getLayoutParams().height = cm.M(42.0f) * i3;
                wjVar.getLayoutParams().height = cm.M(42.0f) * i3;
                xjVar.getLayoutParams().height = cm.M(42.0f) * i3;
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

    public vi(Context context, s48 s48Var, s48 s48Var2, s48 s48Var3, byte b) {
        super(context);
        this.a = b;
        this.c = s48Var;
        this.d = s48Var2;
        this.e = s48Var3;
        this.b = false;
    }
}
