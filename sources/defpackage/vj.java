package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class vj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final t58 e;

    public vj(Activity activity, uj ujVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = ujVar;
        this.c = new t3c(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        t3c t3cVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = d7c.A6;
                ((t3c) obj).c((getWidth() - ((t3c) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, d7c.v0(null, i, false), canvas);
                if (!uo6.c0) {
                    if (((uj) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (t3cVar = (t3c) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        t3cVar = new t3c(str, 18.0f, null);
                        this.d = t3cVar;
                    }
                    t3cVar.c((getWidth() / 2.0f) + cn.M(43.0f), (getHeight() / 2.0f) + cn.M(1.0f), 1.0f, d7c.v0(null, i, false), canvas);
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
        t58 t58Var = this.e;
        switch (b) {
            case 1:
                zj zjVar = (zj) t58Var;
                yj yjVar = (yj) this.d;
                t58 t58Var2 = (t58) obj;
                this.b = true;
                Point point = cn.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                t58Var2.setItemCount(i3);
                yjVar.setItemCount(i3);
                zjVar.setItemCount(i3);
                t58Var2.getLayoutParams().height = cn.M(42.0f) * i3;
                yjVar.getLayoutParams().height = cn.M(42.0f) * i3;
                zjVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                ck ckVar = (ck) t58Var;
                ak akVar = (ak) this.d;
                t58 t58Var3 = (t58) obj;
                this.b = true;
                Point point2 = cn.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                t58Var3.setItemCount(i3);
                akVar.setItemCount(i3);
                ckVar.setItemCount(i3);
                t58Var3.getLayoutParams().height = cn.M(42.0f) * i3;
                akVar.getLayoutParams().height = cn.M(42.0f) * i3;
                ckVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                hk hkVar = (hk) t58Var;
                gk gkVar = (gk) this.d;
                t58 t58Var4 = (t58) obj;
                this.b = true;
                Point point3 = cn.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                t58Var4.setItemCount(i3);
                gkVar.setItemCount(i3);
                hkVar.setItemCount(i3);
                t58Var4.getLayoutParams().height = cn.M(42.0f) * i3;
                gkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                hkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                kk kkVar = (kk) t58Var;
                jk jkVar = (jk) this.d;
                t58 t58Var5 = (t58) obj;
                this.b = true;
                Point point4 = cn.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                t58Var5.setItemCount(i3);
                jkVar.setItemCount(i3);
                kkVar.setItemCount(i3);
                t58Var5.getLayoutParams().height = cn.M(42.0f) * i3;
                jkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                kkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                pk pkVar = (pk) this.d;
                ok okVar = (ok) obj;
                this.b = true;
                Point point5 = cn.q;
                if (point5.x > point5.y) {
                    i3 = 3;
                }
                okVar.setItemCount(i3);
                okVar.getLayoutParams().height = cn.M(42.0f) * i3;
                pkVar.setItemCount(i3);
                pkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                t58Var.setItemCount(i3);
                t58Var.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                t58 t58Var6 = (t58) this.d;
                t58 t58Var7 = (t58) obj;
                this.b = true;
                Point point6 = cn.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                t58Var7.setItemCount(i3);
                t58Var6.setItemCount(i3);
                t58Var.setItemCount(i3);
                t58Var7.getLayoutParams().height = cn.M(42.0f) * i3;
                t58Var6.getLayoutParams().height = cn.M(42.0f) * i3;
                t58Var.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                xk xkVar = (xk) t58Var;
                wk wkVar = (wk) this.d;
                t58 t58Var8 = (t58) obj;
                this.b = true;
                Point point7 = cn.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                t58Var8.setItemCount(i3);
                wkVar.setItemCount(i3);
                xkVar.setItemCount(i3);
                t58Var8.getLayoutParams().height = cn.M(42.0f) * i3;
                wkVar.getLayoutParams().height = cn.M(42.0f) * i3;
                xkVar.getLayoutParams().height = cn.M(42.0f) * i3;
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

    public vj(Context context, t58 t58Var, t58 t58Var2, t58 t58Var3, byte b) {
        super(context);
        this.a = b;
        this.c = t58Var;
        this.d = t58Var2;
        this.e = t58Var3;
        this.b = false;
    }
}
