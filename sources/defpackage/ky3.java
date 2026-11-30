package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class ky3 extends k99 {
    public final uy3 c;

    public ky3(uy3 uy3Var) {
        this.c = uy3Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        uy3 uy3Var = this.c;
        gy3 gy3Var = uy3Var.o1;
        if (uy3Var.C1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = gy3Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (gy3Var.c.length > 1) {
                size = Math.min(uy3Var.x1.J << 1, size);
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
        uy3 uy3Var = this.c;
        gy3 gy3Var = uy3Var.o1;
        if (!pdc.h(uy3Var.a).p() && (arrayList = gy3Var.b) != null && arrayList.size() == 1 && y57.U3((TLRPC.TL_messages_stickerSet) gy3Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        uy3Var.C1 = r1;
        int i2 = r1 + 1;
        if (gy3Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = gy3Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(gy3Var.f.x1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, gy3Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        uy3 uy3Var = this.c;
        gy3 gy3Var = uy3Var.o1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (uy3Var.C1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = gy3Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (gy3Var.c.length > 1) {
                size = Math.min(uy3Var.x1.J << 1, size);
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
    public final void t(defpackage.na9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky3.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        uy3 uy3Var = this.c;
        if (i == 0) {
            view = uy3Var.n1;
        } else {
            boolean z = true;
            if (i == 1) {
                ?? view3 = new View(uy3Var.getContext());
                view3.a = new ko5[2];
                view = view3;
            } else {
                if (i == 2) {
                    Context context = uy3Var.getContext();
                    if (uy3Var.o1.c.length > 1) {
                        z = false;
                    }
                    view2 = new qy3(uy3Var, context, z);
                } else if (i == 3) {
                    view2 = new TextView(uy3Var.getContext());
                } else if (i == 4) {
                    view2 = new View(uy3Var.getContext());
                    int i2 = pqb.Cf;
                    Pattern pattern = uy3.P1;
                    nrb.h(i2, uy3Var.J0, view2);
                    z99 z99Var = new z99(-1, gl.f1());
                    ((ViewGroup.MarginLayoutParams) z99Var).topMargin = gl.M(14.0f);
                    view2.setLayoutParams(z99Var);
                } else {
                    view = null;
                }
                view = view2;
            }
        }
        return new na9(view);
    }
}
