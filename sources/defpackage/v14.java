package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class v14 extends jf9 {
    public final e24 c;

    public v14(e24 e24Var) {
        this.c = e24Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 1) {
            return true;
        }
        return false;
    }

    public final int E(int i) {
        int i2;
        e24 e24Var = this.c;
        s14 s14Var = e24Var.n1;
        if (e24Var.B1) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = s14Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (s14Var.c.length > 1) {
                size = Math.min(e24Var.w1.J << 1, size);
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
        e24 e24Var = this.c;
        s14 s14Var = e24Var.n1;
        if (!b6f.h(e24Var.a).p() && (arrayList = s14Var.b) != null && arrayList.size() == 1 && xa7.h4((TLRPC.TL_messages_stickerSet) s14Var.b.get(0))) {
            r1 = 1;
        } else {
            r1 = 0;
        }
        e24Var.B1 = r1;
        int i2 = r1 + 1;
        if (s14Var.c == null) {
            i = 0;
        } else {
            int i3 = 0;
            i = 0;
            while (true) {
                ArrayList[] arrayListArr = s14Var.c;
                if (i3 >= arrayListArr.length) {
                    break;
                }
                ArrayList arrayList2 = arrayListArr[i3];
                if (arrayList2 != null) {
                    if (arrayListArr.length == 1) {
                        min = arrayList2.size();
                    } else {
                        min = Math.min(s14Var.f.w1.J << 1, arrayList2.size());
                    }
                    i = min + i + 1;
                }
                i3++;
            }
        }
        return Math.max(0, s14Var.c.length - 1) + i2 + i;
    }

    @Override
    public final int d(int i) {
        e24 e24Var = this.c;
        s14 s14Var = e24Var.n1;
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = i - 1;
        if (e24Var.B1) {
            if (i3 == 1) {
                return 3;
            }
            if (i3 > 0) {
                i3 = i - 2;
            }
        }
        int i4 = 0;
        while (true) {
            ArrayList[] arrayListArr = s14Var.c;
            if (i2 >= arrayListArr.length) {
                return 1;
            }
            if (i3 == i4) {
                return 2;
            }
            int size = arrayListArr[i2].size();
            if (s14Var.c.length > 1) {
                size = Math.min(e24Var.w1.J << 1, size);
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
    public final void t(defpackage.kg9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v14.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        e24 e24Var = this.c;
        if (i == 0) {
            view = e24Var.m1;
        } else {
            boolean z = true;
            if (i == 1) {
                view2 = new View(e24Var.getContext());
            } else if (i == 2) {
                Context context = e24Var.getContext();
                if (e24Var.n1.c.length > 1) {
                    z = false;
                }
                view = new a24(e24Var, context, z);
            } else if (i == 3) {
                view2 = new TextView(e24Var.getContext());
            } else if (i == 4) {
                view2 = new View(e24Var.getContext());
                int i2 = aje.wf;
                Pattern pattern = e24.O1;
                cke.h(i2, e24Var.K0, view2);
                wf9 wf9Var = new wf9(-1, nm.i1());
                ((ViewGroup.MarginLayoutParams) wf9Var).topMargin = nm.M(14.0f);
                view2.setLayoutParams(wf9Var);
            } else {
                view = null;
            }
            view = view2;
        }
        return new kg9(view);
    }
}
