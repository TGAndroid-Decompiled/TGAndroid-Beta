package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class e04 extends kc9 {
    public final o04 c;

    public e04(o04 o04Var) {
        this.c = o04Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        o04 o04Var = this.c;
        a04 a04Var = o04Var.k1;
        if (o04Var.y1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = a04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (a04Var.c.length > 1) {
                size = Math.min(o04Var.t1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    @Override
    public final int b() {
        ?? r1;
        int i;
        int min;
        ArrayList arrayList;
        o04 o04Var = this.c;
        a04 a04Var = o04Var.k1;
        if (!xgc.h(o04Var.a).p() && (arrayList = a04Var.b) != null && arrayList.size() == 1 && s87.U3((TLRPC.TL_messages_stickerSet) a04Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        o04Var.y1 = r1;
        int i2 = r1 + 1;
        if (a04Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = a04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(a04Var.f.t1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, a04Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        o04 o04Var = this.c;
        a04 a04Var = o04Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (o04Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = a04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (a04Var.c.length > 1) {
                size = Math.min(o04Var.t1.J << 1, size);
            }
            int i5 = size + 1 + i4;
            if (i3 == i5) {
                return 4;
            }
            i4 = i5 + 1;
            i2++;
        }
    }

    @Override
    public final void t(defpackage.od9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e04.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        o04 o04Var = this.c;
        if (i == 0) {
            view = o04Var.j1;
        } else {
            boolean z = true;
            if (i == 1) {
                ?? view3 = new View(o04Var.getContext());
                view3.a = new er5[2];
                view = view3;
            } else {
                if (i == 2) {
                    Context context = o04Var.getContext();
                    if (o04Var.k1.c.length > 1) {
                        z = false;
                    }
                    view2 = new k04(o04Var, context, z);
                } else if (i == 3) {
                    view2 = new TextView(o04Var.getContext());
                } else if (i == 4) {
                    view2 = new View(o04Var.getContext());
                    int i2 = wtb.Cf;
                    Pattern pattern = o04.L1;
                    uub.h(i2, o04Var.H0, view2);
                    ad9 ad9Var = new ad9(-1, ol.f1());
                    ((ViewGroup.MarginLayoutParams) ad9Var).topMargin = ol.M(14.0f);
                    view2.setLayoutParams(ad9Var);
                } else {
                    view = null;
                }
                view = view2;
            }
        }
        return new od9(view);
    }
}
