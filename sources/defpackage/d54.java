package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class d54 extends tn9 {
    public final m54 c;

    public d54(m54 m54Var) {
        this.c = m54Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        m54 m54Var = this.c;
        z44 z44Var = m54Var.n1;
        if (m54Var.B1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = z44Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (z44Var.c.length > 1) {
                size = Math.min(m54Var.w1.J << 1, size);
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
        m54 m54Var = this.c;
        z44 z44Var = m54Var.n1;
        if (!yuc.h(m54Var.a).p() && (arrayList = z44Var.b) != null && arrayList.size() == 1 && qh7.g4((TLRPC.TL_messages_stickerSet) z44Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        m54Var.B1 = r1;
        int i2 = r1 + 1;
        if (z44Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = z44Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(z44Var.f.w1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, z44Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        m54 m54Var = this.c;
        z44 z44Var = m54Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (m54Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = z44Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (z44Var.c.length > 1) {
                size = Math.min(m54Var.w1.J << 1, size);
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
    public final void t(defpackage.vo9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d54.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        m54 m54Var = this.c;
        if (i == 0) {
            view = m54Var.m1;
        } else {
            boolean z = true;
            if (i == 1) {
                view2 = new View(m54Var.getContext());
            } else if (i == 2) {
                Context context = m54Var.getContext();
                if (m54Var.n1.c.length > 1) {
                    z = false;
                }
                view = new i54(m54Var, context, z);
            } else if (i == 3) {
                view2 = new TextView(m54Var.getContext());
            } else if (i == 4) {
                view2 = new View(m54Var.getContext());
                int i2 = d7c.wf;
                Pattern pattern = m54.O1;
                f8c.h(i2, m54Var.K0, view2);
                ho9 ho9Var = new ho9(-1, cn.i1());
                ((ViewGroup.MarginLayoutParams) ho9Var).topMargin = cn.M(14.0f);
                view2.setLayoutParams(ho9Var);
            } else {
                view = null;
            }
            view = view2;
        }
        return new vo9(view);
    }
}
