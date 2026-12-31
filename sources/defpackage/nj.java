package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class nj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final vv7 e;

    public nj(Activity activity, mj mjVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = mjVar;
        this.c = new ore(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        ore oreVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = ave.A6;
                ((ore) obj).c((getWidth() - ((ore) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, ave.v0(null, i, false), canvas);
                if (!rf6.c0) {
                    if (((mj) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (oreVar = (ore) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        oreVar = new ore(str, 18.0f, null);
                        this.d = oreVar;
                    }
                    oreVar.c((getWidth() / 2.0f) + pm.M(43.0f), (getHeight() / 2.0f) + pm.M(1.0f), 1.0f, ave.v0(null, i, false), canvas);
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
        vv7 vv7Var = this.e;
        Object obj = this.c;
        switch (b) {
            case 1:
                rj rjVar = (rj) vv7Var;
                qj qjVar = (qj) this.d;
                vv7 vv7Var2 = (vv7) obj;
                this.b = true;
                Point point = pm.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                vv7Var2.setItemCount(i3);
                qjVar.setItemCount(i3);
                rjVar.setItemCount(i3);
                vv7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                qjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                rjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                uj ujVar = (uj) vv7Var;
                sj sjVar = (sj) this.d;
                vv7 vv7Var3 = (vv7) obj;
                this.b = true;
                Point point2 = pm.q;
                if (point2.x <= point2.y) {
                    i3 = 5;
                }
                vv7Var3.setItemCount(i3);
                sjVar.setItemCount(i3);
                ujVar.setItemCount(i3);
                vv7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                sjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                ujVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                yj yjVar = (yj) vv7Var;
                xj xjVar = (xj) this.d;
                vv7 vv7Var4 = (vv7) obj;
                this.b = true;
                Point point3 = pm.q;
                if (point3.x <= point3.y) {
                    i3 = 5;
                }
                vv7Var4.setItemCount(i3);
                xjVar.setItemCount(i3);
                yjVar.setItemCount(i3);
                vv7Var4.getLayoutParams().height = pm.M(42.0f) * i3;
                xjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                yjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                bk bkVar = (bk) vv7Var;
                ak akVar = (ak) this.d;
                vv7 vv7Var5 = (vv7) obj;
                this.b = true;
                Point point4 = pm.q;
                if (point4.x <= point4.y) {
                    i3 = 5;
                }
                vv7Var5.setItemCount(i3);
                akVar.setItemCount(i3);
                bkVar.setItemCount(i3);
                vv7Var5.getLayoutParams().height = pm.M(42.0f) * i3;
                akVar.getLayoutParams().height = pm.M(42.0f) * i3;
                bkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                gk gkVar = (gk) this.d;
                fk fkVar = (fk) obj;
                this.b = true;
                Point point5 = pm.q;
                if (point5.x <= point5.y) {
                    i3 = 5;
                }
                fkVar.setItemCount(i3);
                fkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                gkVar.setItemCount(i3);
                gkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                vv7Var.setItemCount(i3);
                vv7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                nk nkVar = (nk) vv7Var;
                mk mkVar = (mk) this.d;
                vv7 vv7Var6 = (vv7) obj;
                this.b = true;
                Point point6 = pm.q;
                if (point6.x <= point6.y) {
                    i3 = 5;
                }
                vv7Var6.setItemCount(i3);
                mkVar.setItemCount(i3);
                nkVar.setItemCount(i3);
                vv7Var6.getLayoutParams().height = pm.M(42.0f) * i3;
                mkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                nkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                this.b = true;
                vv7 vv7Var7 = (vv7) obj;
                vv7Var7.setItemCount(5);
                mc5 mc5Var = (mc5) this.d;
                mc5Var.setItemCount(5);
                nc5 nc5Var = (nc5) vv7Var;
                nc5Var.setItemCount(5);
                vv7Var7.getLayoutParams().height = pm.M(54.0f) * 5;
                mc5Var.getLayoutParams().height = pm.M(54.0f) * 5;
                nc5Var.getLayoutParams().height = pm.M(54.0f) * 5;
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

    public nj(Context context, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = vv7Var;
        this.d = vv7Var2;
        this.e = vv7Var3;
        this.b = false;
    }
}
