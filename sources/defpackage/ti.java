package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class ti extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final ox7 e;

    public ti(Activity activity, si siVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = siVar;
        this.c = new ysb(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        ysb ysbVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = jwb.G6;
                ((ysb) obj).c((getWidth() - ((ysb) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, jwb.x0(null, i, false), canvas);
                if (!jh6.c0) {
                    if (((si) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (ysbVar = (ysb) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        ysbVar = new ysb(str, 18.0f, null);
                        this.d = ysbVar;
                    }
                    ysbVar.c((getWidth() / 2.0f) + am.M(43.0f), (getHeight() / 2.0f) + am.M(1.0f), 1.0f, jwb.x0(null, i, false), canvas);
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
        ox7 ox7Var = this.e;
        switch (b) {
            case 1:
                xi xiVar = (xi) ox7Var;
                wi wiVar = (wi) this.d;
                ox7 ox7Var2 = (ox7) obj;
                this.b = true;
                Point point = am.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ox7Var2.setItemCount(i3);
                wiVar.setItemCount(i3);
                xiVar.setItemCount(i3);
                ox7Var2.getLayoutParams().height = am.M(42.0f) * i3;
                wiVar.getLayoutParams().height = am.M(42.0f) * i3;
                xiVar.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                aj ajVar = (aj) ox7Var;
                yi yiVar = (yi) this.d;
                ox7 ox7Var3 = (ox7) obj;
                this.b = true;
                Point point2 = am.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ox7Var3.setItemCount(i3);
                yiVar.setItemCount(i3);
                ajVar.setItemCount(i3);
                ox7Var3.getLayoutParams().height = am.M(42.0f) * i3;
                yiVar.getLayoutParams().height = am.M(42.0f) * i3;
                ajVar.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                fj fjVar = (fj) ox7Var;
                ej ejVar = (ej) this.d;
                ox7 ox7Var4 = (ox7) obj;
                this.b = true;
                Point point3 = am.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                ox7Var4.setItemCount(i3);
                ejVar.setItemCount(i3);
                fjVar.setItemCount(i3);
                ox7Var4.getLayoutParams().height = am.M(42.0f) * i3;
                ejVar.getLayoutParams().height = am.M(42.0f) * i3;
                fjVar.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                ij ijVar = (ij) ox7Var;
                hj hjVar = (hj) this.d;
                ox7 ox7Var5 = (ox7) obj;
                this.b = true;
                Point point4 = am.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                ox7Var5.setItemCount(i3);
                hjVar.setItemCount(i3);
                ijVar.setItemCount(i3);
                ox7Var5.getLayoutParams().height = am.M(42.0f) * i3;
                hjVar.getLayoutParams().height = am.M(42.0f) * i3;
                ijVar.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                nj njVar = (nj) this.d;
                mj mjVar = (mj) obj;
                this.b = true;
                Point point5 = am.q;
                if (point5.x > point5.y) {
                    i3 = 3;
                }
                mjVar.setItemCount(i3);
                mjVar.getLayoutParams().height = am.M(42.0f) * i3;
                njVar.setItemCount(i3);
                njVar.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var.setItemCount(i3);
                ox7Var.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                ox7 ox7Var6 = (ox7) this.d;
                ox7 ox7Var7 = (ox7) obj;
                this.b = true;
                Point point6 = am.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                ox7Var7.setItemCount(i3);
                ox7Var6.setItemCount(i3);
                ox7Var.setItemCount(i3);
                ox7Var7.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var6.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                vj vjVar = (vj) ox7Var;
                uj ujVar = (uj) this.d;
                ox7 ox7Var8 = (ox7) obj;
                this.b = true;
                Point point7 = am.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                ox7Var8.setItemCount(i3);
                ujVar.setItemCount(i3);
                vjVar.setItemCount(i3);
                ox7Var8.getLayoutParams().height = am.M(42.0f) * i3;
                ujVar.getLayoutParams().height = am.M(42.0f) * i3;
                vjVar.getLayoutParams().height = am.M(42.0f) * i3;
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

    public ti(Context context, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = ox7Var;
        this.d = ox7Var2;
        this.e = ox7Var3;
        this.b = false;
    }
}
