package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class b14 extends cg9 {
    public final l14 c;

    public b14(l14 l14Var) {
        this.c = l14Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        l14 l14Var = this.c;
        x04 x04Var = l14Var.k1;
        if (l14Var.y1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = x04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (x04Var.c.length > 1) {
                size = Math.min(l14Var.t1.J << 1, size);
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
        l14 l14Var = this.c;
        x04 x04Var = l14Var.k1;
        if (!dlc.h(l14Var.a).p() && (arrayList = x04Var.b) != null && arrayList.size() == 1 && ab7.W3((TLRPC.TL_messages_stickerSet) x04Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        l14Var.y1 = r1;
        int i2 = r1 + 1;
        if (x04Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = x04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(x04Var.f.t1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, x04Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        l14 l14Var = this.c;
        x04 x04Var = l14Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (l14Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = x04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (x04Var.c.length > 1) {
                size = Math.min(l14Var.t1.J << 1, size);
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
    public final void t(defpackage.eh9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b14.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        l14 l14Var = this.c;
        if (i == 0) {
            view = l14Var.j1;
        } else {
            boolean z = true;
            if (i == 1) {
                ?? view3 = new View(l14Var.getContext());
                view3.a = new ut5[2];
                view = view3;
            } else {
                if (i == 2) {
                    Context context = l14Var.getContext();
                    if (l14Var.k1.c.length > 1) {
                        z = false;
                    }
                    view2 = new h14(l14Var, context, z);
                } else if (i == 3) {
                    view2 = new TextView(l14Var.getContext());
                } else if (i == 4) {
                    view2 = new View(l14Var.getContext());
                    int i2 = cyb.wf;
                    Pattern pattern = l14.L1;
                    ezb.h(i2, l14Var.H0, view2);
                    qg9 qg9Var = new qg9(-1, bm.h1());
                    ((ViewGroup.MarginLayoutParams) qg9Var).topMargin = bm.M(14.0f);
                    view2.setLayoutParams(qg9Var);
                } else {
                    view = null;
                }
                view = view2;
            }
        }
        return new eh9(view);
    }
}
