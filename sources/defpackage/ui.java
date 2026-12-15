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
    public final ly7 e;

    public ui(Activity activity, ti tiVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = tiVar;
        this.c = new mub(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        mub mubVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = vxb.A6;
                ((mub) obj).c((getWidth() - ((mub) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, vxb.v0(null, i, false), canvas);
                if (!fi6.c0) {
                    if (((ti) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (mubVar = (mub) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        mubVar = new mub(str, 18.0f, null);
                        this.d = mubVar;
                    }
                    mubVar.c((getWidth() / 2.0f) + bm.M(43.0f), (getHeight() / 2.0f) + bm.M(1.0f), 1.0f, vxb.v0(null, i, false), canvas);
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
        ly7 ly7Var = this.e;
        switch (b) {
            case 1:
                yi yiVar = (yi) ly7Var;
                xi xiVar = (xi) this.d;
                ly7 ly7Var2 = (ly7) obj;
                this.b = true;
                Point point = bm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ly7Var2.setItemCount(i3);
                xiVar.setItemCount(i3);
                yiVar.setItemCount(i3);
                ly7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                xiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                yiVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                bj bjVar = (bj) ly7Var;
                zi ziVar = (zi) this.d;
                ly7 ly7Var3 = (ly7) obj;
                this.b = true;
                Point point2 = bm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ly7Var3.setItemCount(i3);
                ziVar.setItemCount(i3);
                bjVar.setItemCount(i3);
                ly7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                ziVar.getLayoutParams().height = bm.M(42.0f) * i3;
                bjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                gj gjVar = (gj) ly7Var;
                fj fjVar = (fj) this.d;
                ly7 ly7Var4 = (ly7) obj;
                this.b = true;
                Point point3 = bm.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                ly7Var4.setItemCount(i3);
                fjVar.setItemCount(i3);
                gjVar.setItemCount(i3);
                ly7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                fjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                gjVar.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                jj jjVar = (jj) ly7Var;
                ij ijVar = (ij) this.d;
                ly7 ly7Var5 = (ly7) obj;
                this.b = true;
                Point point4 = bm.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                ly7Var5.setItemCount(i3);
                ijVar.setItemCount(i3);
                jjVar.setItemCount(i3);
                ly7Var5.getLayoutParams().height = bm.M(42.0f) * i3;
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
                ly7Var.setItemCount(i3);
                ly7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                ly7 ly7Var6 = (ly7) this.d;
                ly7 ly7Var7 = (ly7) obj;
                this.b = true;
                Point point6 = bm.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                ly7Var7.setItemCount(i3);
                ly7Var6.setItemCount(i3);
                ly7Var.setItemCount(i3);
                ly7Var7.getLayoutParams().height = bm.M(42.0f) * i3;
                ly7Var6.getLayoutParams().height = bm.M(42.0f) * i3;
                ly7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                wj wjVar = (wj) ly7Var;
                vj vjVar = (vj) this.d;
                ly7 ly7Var8 = (ly7) obj;
                this.b = true;
                Point point7 = bm.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                ly7Var8.setItemCount(i3);
                vjVar.setItemCount(i3);
                wjVar.setItemCount(i3);
                ly7Var8.getLayoutParams().height = bm.M(42.0f) * i3;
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

    public ui(Context context, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = ly7Var;
        this.d = ly7Var2;
        this.e = ly7Var3;
        this.b = false;
    }
}
