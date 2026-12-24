package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class f54 extends to9 {
    public final o54 c;

    public f54(o54 o54Var) {
        this.c = o54Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        o54 o54Var = this.c;
        b54 b54Var = o54Var.n1;
        if (o54Var.B1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = b54Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (b54Var.c.length > 1) {
                size = Math.min(o54Var.w1.J << 1, size);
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
        o54 o54Var = this.c;
        b54 b54Var = o54Var.n1;
        if (!hwc.h(o54Var.a).p() && (arrayList = b54Var.b) != null && arrayList.size() == 1 && fi7.g4((TLRPC.TL_messages_stickerSet) b54Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        o54Var.B1 = r1;
        int i2 = r1 + 1;
        if (b54Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = b54Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(b54Var.f.w1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, b54Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        o54 o54Var = this.c;
        b54 b54Var = o54Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (o54Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = b54Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (b54Var.c.length > 1) {
                size = Math.min(o54Var.w1.J << 1, size);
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
    public final void t(defpackage.vp9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f54.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        o54 o54Var = this.c;
        if (i == 0) {
            view = o54Var.m1;
        } else {
            boolean z = true;
            if (i == 1) {
                view2 = new View(o54Var.getContext());
            } else if (i == 2) {
                Context context = o54Var.getContext();
                if (o54Var.n1.c.length > 1) {
                    z = false;
                }
                view = new k54(o54Var, context, z);
            } else if (i == 3) {
                view2 = new TextView(o54Var.getContext());
            } else if (i == 4) {
                view2 = new View(o54Var.getContext());
                int i2 = l8c.wf;
                Pattern pattern = o54.O1;
                n9c.h(i2, o54Var.K0, view2);
                hp9 hp9Var = new hp9(-1, cn.i1());
                ((ViewGroup.MarginLayoutParams) hp9Var).topMargin = cn.M(14.0f);
                view2.setLayoutParams(hp9Var);
            } else {
                view = null;
            }
            view = view2;
        }
        return new vp9(view);
    }
}
