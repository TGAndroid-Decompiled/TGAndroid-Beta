package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class dk extends LinearLayout {
    public final byte a;
    public boolean b;
    public final KeyEvent.Callback c;

    public dk(a29 a29Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = a29Var;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        byte b = this.a;
        int i3 = 5;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                ck ckVar = (ck) callback;
                this.b = true;
                Point point = pm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ckVar.setItemCount(i3);
                ckVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 1:
                hk hkVar = (hk) callback;
                this.b = true;
                Point point2 = pm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                hkVar.setItemCount(i3);
                hkVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                oz5 oz5Var = (oz5) callback;
                ArrayList arrayList = oz5Var.r1;
                if (oz5Var.u1 == 0) {
                    int size2 = View.MeasureSpec.getSize(i);
                    int M = pm.M(95.0f) * arrayList.size();
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) oz5Var.o1.getLayoutParams();
                    if (M > size2) {
                        layoutParams.width = -1;
                        layoutParams.gravity = 51;
                        if (!this.b) {
                            bnc bncVar = oz5Var.v1;
                            if (bncVar != null) {
                                arrayList.remove(bncVar);
                                arrayList.add(0, oz5Var.v1);
                            }
                            this.b = true;
                        }
                    } else {
                        layoutParams.width = -2;
                        layoutParams.gravity = 49;
                        if (!this.b) {
                            if (oz5Var.v1 != null) {
                                if (arrayList.size() % 2 == 0) {
                                    size = Math.max(0, (arrayList.size() / 2) - 1);
                                } else {
                                    size = arrayList.size() / 2;
                                }
                                arrayList.remove(oz5Var.v1);
                                arrayList.add(size, oz5Var.v1);
                            }
                            this.b = true;
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
            default:
                a29 a29Var = (a29) callback;
                vv7 vv7Var = a29Var.L;
                vv7 vv7Var2 = a29Var.K;
                this.b = true;
                Point point3 = pm.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                vv7Var2.setItemCount(i3);
                vv7Var.setItemCount(i3);
                vv7Var2.getLayoutParams().height = pm.M(54.0f) * i3;
                vv7Var.getLayoutParams().height = pm.M(54.0f) * i3;
                this.b = false;
                int size3 = View.MeasureSpec.getSize(i);
                a29Var.R = size3;
                if (size3 != 0) {
                    a29Var.c(false);
                }
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 1:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
            default:
                super.requestLayout();
                return;
            case 3:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    public dk(Context context, vv7 vv7Var, byte b) {
        super(context);
        this.a = b;
        this.c = vv7Var;
        this.b = false;
    }

    public dk(oz5 oz5Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = oz5Var;
    }
}
