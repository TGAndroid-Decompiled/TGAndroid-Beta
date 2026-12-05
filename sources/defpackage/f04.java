package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class f04 extends sd9 {
    public final p04 c;

    public f04(p04 p04Var) {
        this.c = p04Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        p04 p04Var = this.c;
        b04 b04Var = p04Var.k1;
        if (p04Var.y1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = b04Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (b04Var.c.length > 1) {
                size = Math.min(p04Var.t1.J << 1, size);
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
        p04 p04Var = this.c;
        b04 b04Var = p04Var.k1;
        if (!nic.h(p04Var.a).p() && (arrayList = b04Var.b) != null && arrayList.size() == 1 && e97.V3((TLRPC.TL_messages_stickerSet) b04Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        p04Var.y1 = r1;
        int i2 = r1 + 1;
        if (b04Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = b04Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(b04Var.f.t1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, b04Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        p04 p04Var = this.c;
        b04 b04Var = p04Var.k1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (p04Var.y1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = b04Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (b04Var.c.length > 1) {
                size = Math.min(p04Var.t1.J << 1, size);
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
    public final void t(defpackage.ue9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f04.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        p04 p04Var = this.c;
        if (i == 0) {
            view = p04Var.j1;
        } else {
            boolean z = true;
            if (i == 1) {
                ?? view3 = new View(p04Var.getContext());
                view3.a = new nr5[2];
                view = view3;
            } else {
                if (i == 2) {
                    Context context = p04Var.getContext();
                    if (p04Var.k1.c.length > 1) {
                        z = false;
                    }
                    view2 = new l04(p04Var, context, z);
                } else if (i == 3) {
                    view2 = new TextView(p04Var.getContext());
                } else if (i == 4) {
                    view2 = new View(p04Var.getContext());
                    int i2 = lvb.Cf;
                    Pattern pattern = p04.L1;
                    jwb.h(i2, p04Var.H0, view2);
                    ge9 ge9Var = new ge9(-1, pl.g1());
                    ((ViewGroup.MarginLayoutParams) ge9Var).topMargin = pl.M(14.0f);
                    view2.setLayoutParams(ge9Var);
                } else {
                    view = null;
                }
                view = view2;
            }
        }
        return new ue9(view);
    }
}
