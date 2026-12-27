package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class uj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final c68 e;

    public uj(Activity activity, tj tjVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = tjVar;
        this.c = new eod(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        eod eodVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = ord.A6;
                ((eod) obj).c((getWidth() - ((eod) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, ord.v0(null, i, false), canvas);
                if (!qo6.c0) {
                    if (((tj) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (eodVar = (eod) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        eodVar = new eod(str, 18.0f, null);
                        this.d = eodVar;
                    }
                    eodVar.c((getWidth() / 2.0f) + an.M(43.0f), (getHeight() / 2.0f) + an.M(1.0f), 1.0f, ord.v0(null, i, false), canvas);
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
        c68 c68Var = this.e;
        switch (b) {
            case 1:
                yj yjVar = (yj) c68Var;
                xj xjVar = (xj) this.d;
                c68 c68Var2 = (c68) obj;
                this.b = true;
                Point point = an.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                c68Var2.setItemCount(i3);
                xjVar.setItemCount(i3);
                yjVar.setItemCount(i3);
                c68Var2.getLayoutParams().height = an.M(42.0f) * i3;
                xjVar.getLayoutParams().height = an.M(42.0f) * i3;
                yjVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                bk bkVar = (bk) c68Var;
                zj zjVar = (zj) this.d;
                c68 c68Var3 = (c68) obj;
                this.b = true;
                Point point2 = an.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                c68Var3.setItemCount(i3);
                zjVar.setItemCount(i3);
                bkVar.setItemCount(i3);
                c68Var3.getLayoutParams().height = an.M(42.0f) * i3;
                zjVar.getLayoutParams().height = an.M(42.0f) * i3;
                bkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                gk gkVar = (gk) c68Var;
                fk fkVar = (fk) this.d;
                c68 c68Var4 = (c68) obj;
                this.b = true;
                Point point3 = an.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                c68Var4.setItemCount(i3);
                fkVar.setItemCount(i3);
                gkVar.setItemCount(i3);
                c68Var4.getLayoutParams().height = an.M(42.0f) * i3;
                fkVar.getLayoutParams().height = an.M(42.0f) * i3;
                gkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                jk jkVar = (jk) c68Var;
                ik ikVar = (ik) this.d;
                c68 c68Var5 = (c68) obj;
                this.b = true;
                Point point4 = an.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                c68Var5.setItemCount(i3);
                ikVar.setItemCount(i3);
                jkVar.setItemCount(i3);
                c68Var5.getLayoutParams().height = an.M(42.0f) * i3;
                ikVar.getLayoutParams().height = an.M(42.0f) * i3;
                jkVar.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                ok okVar = (ok) this.d;
                nk nkVar = (nk) obj;
                this.b = true;
                Point point5 = an.q;
                if (point5.x > point5.y) {
                    i3 = 3;
                }
                nkVar.setItemCount(i3);
                nkVar.getLayoutParams().height = an.M(42.0f) * i3;
                okVar.setItemCount(i3);
                okVar.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var.setItemCount(i3);
                c68Var.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                c68 c68Var6 = (c68) this.d;
                c68 c68Var7 = (c68) obj;
                this.b = true;
                Point point6 = an.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                c68Var7.setItemCount(i3);
                c68Var6.setItemCount(i3);
                c68Var.setItemCount(i3);
                c68Var7.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var6.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                wk wkVar = (wk) c68Var;
                vk vkVar = (vk) this.d;
                c68 c68Var8 = (c68) obj;
                this.b = true;
                Point point7 = an.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                c68Var8.setItemCount(i3);
                vkVar.setItemCount(i3);
                wkVar.setItemCount(i3);
                c68Var8.getLayoutParams().height = an.M(42.0f) * i3;
                vkVar.getLayoutParams().height = an.M(42.0f) * i3;
                wkVar.getLayoutParams().height = an.M(42.0f) * i3;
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

    public uj(Context context, c68 c68Var, c68 c68Var2, c68 c68Var3, byte b) {
        super(context);
        this.a = b;
        this.c = c68Var;
        this.d = c68Var2;
        this.e = c68Var3;
        this.b = false;
    }
}
