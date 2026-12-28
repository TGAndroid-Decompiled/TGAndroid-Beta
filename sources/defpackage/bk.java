package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class bk extends LinearLayout {
    public final byte a;
    public boolean b;
    public final KeyEvent.Callback c;

    public bk(q59 q59Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = q59Var;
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
                ak akVar = (ak) callback;
                this.b = true;
                Point point = nm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                akVar.setItemCount(i3);
                akVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 1:
                fk fkVar = (fk) callback;
                this.b = true;
                Point point2 = nm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                fkVar.setItemCount(i3);
                fkVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                y26 y26Var = (y26) callback;
                ArrayList arrayList = y26Var.r1;
                if (y26Var.u1 == 0) {
                    int size2 = View.MeasureSpec.getSize(i);
                    int M = nm.M(95.0f) * arrayList.size();
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) y26Var.o1.getLayoutParams();
                    if (M > size2) {
                        layoutParams.width = -1;
                        layoutParams.gravity = 51;
                        if (!this.b) {
                            cic cicVar = y26Var.v1;
                            if (cicVar != null) {
                                arrayList.remove(cicVar);
                                arrayList.add(0, y26Var.v1);
                            }
                            this.b = true;
                        }
                    } else {
                        layoutParams.width = -2;
                        layoutParams.gravity = 49;
                        if (!this.b) {
                            if (y26Var.v1 != null) {
                                if (arrayList.size() % 2 == 0) {
                                    size = Math.max(0, (arrayList.size() / 2) - 1);
                                } else {
                                    size = arrayList.size() / 2;
                                }
                                arrayList.remove(y26Var.v1);
                                arrayList.add(size, y26Var.v1);
                            }
                            this.b = true;
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
            default:
                q59 q59Var = (q59) callback;
                wy7 wy7Var = q59Var.L;
                wy7 wy7Var2 = q59Var.K;
                this.b = true;
                Point point3 = nm.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                wy7Var2.setItemCount(i3);
                wy7Var.setItemCount(i3);
                wy7Var2.getLayoutParams().height = nm.M(54.0f) * i3;
                wy7Var.getLayoutParams().height = nm.M(54.0f) * i3;
                this.b = false;
                int size3 = View.MeasureSpec.getSize(i);
                q59Var.R = size3;
                if (size3 != 0) {
                    q59Var.c(false);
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

    public bk(Context context, wy7 wy7Var, byte b) {
        super(context);
        this.a = b;
        this.c = wy7Var;
        this.b = false;
    }

    public bk(y26 y26Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = y26Var;
    }
}
