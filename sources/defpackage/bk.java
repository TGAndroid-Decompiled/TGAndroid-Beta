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

    public bk(i79 i79Var, Activity activity) {
        super(activity);
        this.a = (byte) 3;
        this.c = i79Var;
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
                z26 z26Var = (z26) callback;
                ArrayList arrayList = z26Var.r1;
                if (z26Var.u1 == 0) {
                    int size2 = View.MeasureSpec.getSize(i);
                    int M = nm.M(95.0f) * arrayList.size();
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) z26Var.o1.getLayoutParams();
                    if (M > size2) {
                        layoutParams.width = -1;
                        layoutParams.gravity = 51;
                        if (!this.b) {
                            ukc ukcVar = z26Var.v1;
                            if (ukcVar != null) {
                                arrayList.remove(ukcVar);
                                arrayList.add(0, z26Var.v1);
                            }
                            this.b = true;
                        }
                    } else {
                        layoutParams.width = -2;
                        layoutParams.gravity = 49;
                        if (!this.b) {
                            if (z26Var.v1 != null) {
                                if (arrayList.size() % 2 == 0) {
                                    size = Math.max(0, (arrayList.size() / 2) - 1);
                                } else {
                                    size = arrayList.size() / 2;
                                }
                                arrayList.remove(z26Var.v1);
                                arrayList.add(size, z26Var.v1);
                            }
                            this.b = true;
                        }
                    }
                }
                super.onMeasure(i, i2);
                return;
            default:
                i79 i79Var = (i79) callback;
                c08 c08Var = i79Var.L;
                c08 c08Var2 = i79Var.K;
                this.b = true;
                Point point3 = nm.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                c08Var2.setItemCount(i3);
                c08Var.setItemCount(i3);
                c08Var2.getLayoutParams().height = nm.M(54.0f) * i3;
                c08Var.getLayoutParams().height = nm.M(54.0f) * i3;
                this.b = false;
                int size3 = View.MeasureSpec.getSize(i);
                i79Var.R = size3;
                if (size3 != 0) {
                    i79Var.c(false);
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

    public bk(Context context, c08 c08Var, byte b) {
        super(context);
        this.a = b;
        this.c = c08Var;
        this.b = false;
    }

    public bk(z26 z26Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = z26Var;
    }
}
