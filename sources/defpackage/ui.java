package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class ui extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final py7 e;

    public ui(Activity activity, ti tiVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = tiVar;
        this.c = new vub(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        vub vubVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = eyb.A6;
                ((vub) obj).c((getWidth() - ((vub) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, eyb.v0(null, i, false), canvas);
                if (!ii6.c0) {
                    if (((ti) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (vubVar = (vub) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        vubVar = new vub(str, 18.0f, null);
                        this.d = vubVar;
                    }
                    vubVar.c((getWidth() / 2.0f) + bm.M(43.0f), (getHeight() / 2.0f) + bm.M(1.0f), 1.0f, eyb.v0(null, i, false), canvas);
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
        py7 py7Var = this.e;
        switch (b) {
            case 1:
                yi yiVar = (yi) py7Var;
                xi xiVar = (xi) this.d;
                py7 py7Var2 = (py7) obj;
                this.b = true;
                Point point = bm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                py7Var2.setItemCount(i3);
                xiVar.setItemCount(i3);
                yiVar.setItemCount(i3);
                py7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                xiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                yiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                bj bjVar = (bj) py7Var;
                zi ziVar = (zi) this.d;
                py7 py7Var3 = (py7) obj;
                this.b = true;
                Point point2 = bm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                py7Var3.setItemCount(i3);
                ziVar.setItemCount(i3);
                bjVar.setItemCount(i3);
                py7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                ziVar.getLayoutParams().height = bm.M(42.0f) * i3;
                bjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                gj gjVar = (gj) py7Var;
                fj fjVar = (fj) this.d;
                py7 py7Var4 = (py7) obj;
                this.b = true;
                Point point3 = bm.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                py7Var4.setItemCount(i3);
                fjVar.setItemCount(i3);
                gjVar.setItemCount(i3);
                py7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                fjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                gjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                jj jjVar = (jj) py7Var;
                ij ijVar = (ij) this.d;
                py7 py7Var5 = (py7) obj;
                this.b = true;
                Point point4 = bm.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                py7Var5.setItemCount(i3);
                ijVar.setItemCount(i3);
                jjVar.setItemCount(i3);
                py7Var5.getLayoutParams().height = bm.M(42.0f) * i3;
                ijVar.getLayoutParams().height = bm.M(42.0f) * i3;
                jjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                oj ojVar = (oj) this.d;
                nj njVar = (nj) obj;
                this.b = true;
                Point point5 = bm.q;
                if (point5.x > point5.y) {
                    i3 = 3;
                }
                njVar.setItemCount(i3);
                njVar.getLayoutParams().height = bm.M(42.0f) * i3;
                ojVar.setItemCount(i3);
                ojVar.getLayoutParams().height = bm.M(42.0f) * i3;
                py7Var.setItemCount(i3);
                py7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                py7 py7Var6 = (py7) this.d;
                py7 py7Var7 = (py7) obj;
                this.b = true;
                Point point6 = bm.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                py7Var7.setItemCount(i3);
                py7Var6.setItemCount(i3);
                py7Var.setItemCount(i3);
                py7Var7.getLayoutParams().height = bm.M(42.0f) * i3;
                py7Var6.getLayoutParams().height = bm.M(42.0f) * i3;
                py7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                wj wjVar = (wj) py7Var;
                vj vjVar = (vj) this.d;
                py7 py7Var8 = (py7) obj;
                this.b = true;
                Point point7 = bm.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                py7Var8.setItemCount(i3);
                vjVar.setItemCount(i3);
                wjVar.setItemCount(i3);
                py7Var8.getLayoutParams().height = bm.M(42.0f) * i3;
                vjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                wjVar.getLayoutParams().height = bm.M(42.0f) * i3;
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

    public ui(Context context, py7 py7Var, py7 py7Var2, py7 py7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = py7Var;
        this.d = py7Var2;
        this.e = py7Var3;
        this.b = false;
    }
}
