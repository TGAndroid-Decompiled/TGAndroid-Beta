package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class jz3 extends pb9 {
    public final tz3 c;

    public jz3(tz3 tz3Var) {
        this.c = tz3Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        tz3 tz3Var = this.c;
        fz3 fz3Var = tz3Var.k1;
        if (tz3Var.y1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = fz3Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (fz3Var.c.length > 1) {
                size = Math.min(tz3Var.t1.J << 1, size);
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
        tz3 tz3Var = this.c;
        fz3 fz3Var = tz3Var.k1;
        if (!yfc.h(tz3Var.a).p() && (arrayList = fz3Var.b) != null && arrayList.size() == 1 && z77.U3((TLRPC.TL_messages_stickerSet) fz3Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        tz3Var.y1 = r1;
        int i2 = r1 + 1;
        if (fz3Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = fz3Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(fz3Var.f.t1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, fz3Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        tz3 tz3Var = this.c;
        fz3 fz3Var = tz3Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (tz3Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = fz3Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (fz3Var.c.length > 1) {
                size = Math.min(tz3Var.t1.J << 1, size);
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
    public final void t(defpackage.vc9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz3.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        tz3 tz3Var = this.c;
        if (i == 0) {
            view = tz3Var.j1;
        } else {
            boolean z = true;
            if (i == 1) {
                ?? view3 = new View(tz3Var.getContext());
                view3.a = new kq5[2];
                view = view3;
            } else {
                if (i == 2) {
                    Context context = tz3Var.getContext();
                    if (tz3Var.k1.c.length > 1) {
                        z = false;
                    }
                    view2 = new pz3(tz3Var, context, z);
                } else if (i == 3) {
                    view2 = new TextView(tz3Var.getContext());
                } else if (i == 4) {
                    view2 = new View(tz3Var.getContext());
                    int i2 = zsb.Cf;
                    Pattern pattern = tz3.L1;
                    xtb.h(i2, tz3Var.H0, view2);
                    hc9 hc9Var = new hc9(-1, gl.f1());
                    ((ViewGroup.MarginLayoutParams) hc9Var).topMargin = gl.M(14.0f);
                    view2.setLayoutParams(hc9Var);
                } else {
                    view = null;
                }
                view = view2;
            }
        }
        return new vc9(view);
    }
}
