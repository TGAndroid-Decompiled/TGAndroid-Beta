package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tb2 extends dg9 {
    public final sb2 g3;
    public boolean h3;
    public final Paint i3;
    public final ub2 j3;

    public tb2(ub2 ub2Var, Context context) {
        super(context, null);
        this.j3 = ub2Var;
        this.h3 = false;
        this.i3 = new Paint(1);
        sb2 sb2Var = new sb2(this);
        this.g3 = sb2Var;
        setAdapter(sb2Var);
        setLayoutManager(new nb6());
        setOnItemClickListener(new rb2(this));
        new y06(new z20(this, (byte) 4)).h(this);
    }

    public final void G1(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        TLRPC.TL_username tL_username2;
        int min;
        ub2 ub2Var = this.j3;
        ArrayList arrayList = ub2Var.O;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == tL_username) {
                int i3 = i2 + 1;
                if (i2 >= 0 && i2 < arrayList.size() && (tL_username2 = (TLRPC.TL_username) arrayList.get(i2)) != null) {
                    int i4 = -1;
                    if (tL_username2.active != z) {
                        tL_username2.active = z;
                        if (z) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList.size()) {
                                    if (!((TLRPC.TL_username) arrayList.get(i5)).active) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    i5 = -1;
                                    break;
                                }
                            }
                            if (i5 >= 0) {
                                min = Math.max(0, i5 - 1);
                                i4 = min + 1;
                            }
                        } else {
                            int i6 = -1;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                if (((TLRPC.TL_username) arrayList.get(i7)).active) {
                                    i6 = i7;
                                }
                            }
                            if (i6 >= 0) {
                                min = Math.min(arrayList.size() - 1, i6 + 1);
                                i4 = min + 1;
                            }
                        }
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= getChildCount()) {
                            break;
                        }
                        View childAt = getChildAt(i8);
                        if (RecyclerView.T(childAt) == i3) {
                            if (z2) {
                                bm.C3(childAt);
                            }
                            if (childAt instanceof eg1) {
                                eg1 eg1Var = (eg1) childAt;
                                eg1Var.setLoading(ub2Var.Q.contains(tL_username2.username));
                                TLRPC.TL_username tL_username3 = eg1Var.w;
                                if (tL_username3 != null) {
                                    eg1Var.a(tL_username3, eg1Var.x, true, eg1Var.y);
                                }
                            }
                        } else {
                            i8++;
                        }
                    }
                    if (i4 >= 0 && i3 != i4) {
                        int i9 = i4 - 1;
                        sb2 sb2Var = this.g3;
                        ArrayList arrayList2 = sb2Var.c.j3.O;
                        if (i2 < arrayList2.size() && i9 < arrayList2.size()) {
                            arrayList2.add(i9, (TLRPC.TL_username) arrayList2.remove(i2));
                            sb2Var.j(i3, i4);
                            while (i < arrayList2.size()) {
                                i++;
                                sb2Var.g(i);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int T;
        int size = this.j3.O.size();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && (T = RecyclerView.T(childAt)) >= 1 && T <= size) {
                i = Math.min(childAt.getTop(), i);
                i2 = Math.max(childAt.getBottom(), i2);
            }
        }
        if (i < i2) {
            int u0 = cyb.u0(cyb.X5, this.o2);
            Paint paint = this.i3;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, i, getWidth(), i2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, -2137483649);
    }
}
