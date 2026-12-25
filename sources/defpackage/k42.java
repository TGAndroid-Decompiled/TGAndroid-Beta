package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class k42 implements ep8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final y42 d;

    public k42(y42 y42Var, HashMap hashMap, ArrayList arrayList) {
        this.d = y42Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void L(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            HashMap hashMap = this.b;
            if (!hashMap.isEmpty() && !this.a) {
                this.a = true;
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                while (true) {
                    ArrayList arrayList2 = this.c;
                    if (i2 < arrayList2.size()) {
                        Object obj = hashMap.get(arrayList2.get(i2));
                        ?? obj2 = new Object();
                        arrayList.add(obj2);
                        p17 p17Var = (p17) obj;
                        String str2 = p17Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = p17Var;
                        }
                        obj2.e = p17Var.c;
                        obj2.k = p17Var.s;
                        CharSequence charSequence = p17Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = p17Var.n;
                        obj2.j = p17Var.r;
                        obj2.h = p17Var.x;
                        TLRPC.BotInlineResult botInlineResult = p17Var.N;
                        if (botInlineResult != null && p17Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = p17Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((wx1) this.d.n1).B6(i, arrayList, z2);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void I() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void s(Editable editable) {
    }
}
