package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class p32 implements qo8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final d42 d;

    public p32(d42 d42Var, HashMap hashMap, ArrayList arrayList) {
        this.d = d42Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void N(int i, boolean z, boolean z2) {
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
                        t07 t07Var = (t07) obj;
                        String str2 = t07Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = t07Var;
                        }
                        obj2.e = t07Var.c;
                        obj2.k = t07Var.s;
                        CharSequence charSequence = t07Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = t07Var.n;
                        obj2.j = t07Var.r;
                        obj2.h = t07Var.x;
                        TLRPC.BotInlineResult botInlineResult = t07Var.N;
                        if (botInlineResult != null && t07Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = t07Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((zw1) this.d.n1).B6(i, arrayList, z2);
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
    public final void J() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void t(Editable editable) {
    }
}
