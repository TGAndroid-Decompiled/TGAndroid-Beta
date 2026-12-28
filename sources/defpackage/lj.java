package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class lj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final wy7 e;

    public lj(Activity activity, kj kjVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = kjVar;
        this.c = new qfe(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        qfe qfeVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = aje.A6;
                ((qfe) obj).c((getWidth() - ((qfe) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, aje.v0(null, i, false), canvas);
                if (!ki6.c0) {
                    if (((kj) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (qfeVar = (qfe) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        qfeVar = new qfe(str, 18.0f, null);
                        this.d = qfeVar;
                    }
                    qfeVar.c((getWidth() / 2.0f) + nm.M(43.0f), (getHeight() / 2.0f) + nm.M(1.0f), 1.0f, aje.v0(null, i, false), canvas);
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
        int i3 = 3;
        wy7 wy7Var = this.e;
        Object obj = this.c;
        switch (b) {
            case 1:
                pj pjVar = (pj) wy7Var;
                oj ojVar = (oj) this.d;
                wy7 wy7Var2 = (wy7) obj;
                this.b = true;
                Point point = nm.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                wy7Var2.setItemCount(i3);
                ojVar.setItemCount(i3);
                pjVar.setItemCount(i3);
                wy7Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                ojVar.getLayoutParams().height = nm.M(42.0f) * i3;
                pjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                sj sjVar = (sj) wy7Var;
                qj qjVar = (qj) this.d;
                wy7 wy7Var3 = (wy7) obj;
                this.b = true;
                Point point2 = nm.q;
                if (point2.x <= point2.y) {
                    i3 = 5;
                }
                wy7Var3.setItemCount(i3);
                qjVar.setItemCount(i3);
                sjVar.setItemCount(i3);
                wy7Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                qjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                sjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                wj wjVar = (wj) wy7Var;
                vj vjVar = (vj) this.d;
                wy7 wy7Var4 = (wy7) obj;
                this.b = true;
                Point point3 = nm.q;
                if (point3.x <= point3.y) {
                    i3 = 5;
                }
                wy7Var4.setItemCount(i3);
                vjVar.setItemCount(i3);
                wjVar.setItemCount(i3);
                wy7Var4.getLayoutParams().height = nm.M(42.0f) * i3;
                vjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                wjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                zj zjVar = (zj) wy7Var;
                yj yjVar = (yj) this.d;
                wy7 wy7Var5 = (wy7) obj;
                this.b = true;
                Point point4 = nm.q;
                if (point4.x <= point4.y) {
                    i3 = 5;
                }
                wy7Var5.setItemCount(i3);
                yjVar.setItemCount(i3);
                zjVar.setItemCount(i3);
                wy7Var5.getLayoutParams().height = nm.M(42.0f) * i3;
                yjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                zjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                ek ekVar = (ek) this.d;
                dk dkVar = (dk) obj;
                this.b = true;
                Point point5 = nm.q;
                if (point5.x <= point5.y) {
                    i3 = 5;
                }
                dkVar.setItemCount(i3);
                dkVar.getLayoutParams().height = nm.M(42.0f) * i3;
                ekVar.setItemCount(i3);
                ekVar.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                lk lkVar = (lk) wy7Var;
                kk kkVar = (kk) this.d;
                wy7 wy7Var6 = (wy7) obj;
                this.b = true;
                Point point6 = nm.q;
                if (point6.x <= point6.y) {
                    i3 = 5;
                }
                wy7Var6.setItemCount(i3);
                kkVar.setItemCount(i3);
                lkVar.setItemCount(i3);
                wy7Var6.getLayoutParams().height = nm.M(42.0f) * i3;
                kkVar.getLayoutParams().height = nm.M(42.0f) * i3;
                lkVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                this.b = true;
                wy7 wy7Var7 = (wy7) obj;
                wy7Var7.setItemCount(5);
                ff5 ff5Var = (ff5) this.d;
                ff5Var.setItemCount(5);
                gf5 gf5Var = (gf5) wy7Var;
                gf5Var.setItemCount(5);
                wy7Var7.getLayoutParams().height = nm.M(54.0f) * 5;
                ff5Var.getLayoutParams().height = nm.M(54.0f) * 5;
                gf5Var.getLayoutParams().height = nm.M(54.0f) * 5;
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

    public lj(Context context, wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = wy7Var;
        this.d = wy7Var2;
        this.e = wy7Var3;
        this.b = false;
    }
}
