package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class aj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final ns7 e;

    public aj(Activity activity, zi ziVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = ziVar;
        this.c = new qnb(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        qnb qnbVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = brb.G6;
                ((qnb) obj).c((getWidth() - ((qnb) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, brb.w0(null, i, false), canvas);
                if (!nd6.c0) {
                    if (((zi) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (qnbVar = (qnb) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        qnbVar = new qnb(str, 18.0f, null);
                        this.d = qnbVar;
                    }
                    qnbVar.c((getWidth() / 2.0f) + hm.L(43.0f), (getHeight() / 2.0f) + hm.L(1.0f), 1.0f, brb.w0(null, i, false), canvas);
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
        ns7 ns7Var = this.e;
        switch (b) {
            case 1:
                ej ejVar = (ej) ns7Var;
                dj djVar = (dj) this.d;
                ns7 ns7Var2 = (ns7) obj;
                this.b = true;
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ns7Var2.setItemCount(i3);
                djVar.setItemCount(i3);
                ejVar.setItemCount(i3);
                ns7Var2.getLayoutParams().height = hm.L(42.0f) * i3;
                djVar.getLayoutParams().height = hm.L(42.0f) * i3;
                ejVar.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                hj hjVar = (hj) ns7Var;
                fj fjVar = (fj) this.d;
                ns7 ns7Var3 = (ns7) obj;
                this.b = true;
                Point point2 = hm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ns7Var3.setItemCount(i3);
                fjVar.setItemCount(i3);
                hjVar.setItemCount(i3);
                ns7Var3.getLayoutParams().height = hm.L(42.0f) * i3;
                fjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                hjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                mj mjVar = (mj) ns7Var;
                lj ljVar = (lj) this.d;
                ns7 ns7Var4 = (ns7) obj;
                this.b = true;
                Point point3 = hm.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                ns7Var4.setItemCount(i3);
                ljVar.setItemCount(i3);
                mjVar.setItemCount(i3);
                ns7Var4.getLayoutParams().height = hm.L(42.0f) * i3;
                ljVar.getLayoutParams().height = hm.L(42.0f) * i3;
                mjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                pj pjVar = (pj) ns7Var;
                oj ojVar = (oj) this.d;
                ns7 ns7Var5 = (ns7) obj;
                this.b = true;
                Point point4 = hm.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                ns7Var5.setItemCount(i3);
                ojVar.setItemCount(i3);
                pjVar.setItemCount(i3);
                ns7Var5.getLayoutParams().height = hm.L(42.0f) * i3;
                ojVar.getLayoutParams().height = hm.L(42.0f) * i3;
                pjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                uj ujVar = (uj) this.d;
                tj tjVar = (tj) obj;
                this.b = true;
                Point point5 = hm.q;
                if (point5.x > point5.y) {
                    i3 = 3;
                }
                tjVar.setItemCount(i3);
                tjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                ujVar.setItemCount(i3);
                ujVar.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var.setItemCount(i3);
                ns7Var.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                ns7 ns7Var6 = (ns7) this.d;
                ns7 ns7Var7 = (ns7) obj;
                this.b = true;
                Point point6 = hm.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                ns7Var7.setItemCount(i3);
                ns7Var6.setItemCount(i3);
                ns7Var.setItemCount(i3);
                ns7Var7.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var6.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                ck ckVar = (ck) ns7Var;
                bk bkVar = (bk) this.d;
                ns7 ns7Var8 = (ns7) obj;
                this.b = true;
                Point point7 = hm.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                ns7Var8.setItemCount(i3);
                bkVar.setItemCount(i3);
                ckVar.setItemCount(i3);
                ns7Var8.getLayoutParams().height = hm.L(42.0f) * i3;
                bkVar.getLayoutParams().height = hm.L(42.0f) * i3;
                ckVar.getLayoutParams().height = hm.L(42.0f) * i3;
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

    public aj(Context context, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = ns7Var;
        this.d = ns7Var2;
        this.e = ns7Var3;
        this.b = false;
    }
}
