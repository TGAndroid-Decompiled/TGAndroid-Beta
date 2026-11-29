package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class d22 implements qb8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final o22 d;

    public d22(o22 o22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = o22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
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
                        pq6 pq6Var = (pq6) obj;
                        String str2 = pq6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = pq6Var;
                        }
                        obj2.e = pq6Var.c;
                        obj2.k = pq6Var.s;
                        CharSequence charSequence = pq6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = pq6Var.n;
                        obj2.j = pq6Var.r;
                        obj2.h = pq6Var.x;
                        TLRPC.BotInlineResult botInlineResult = pq6Var.N;
                        if (botInlineResult != null && pq6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = pq6Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((zv1) this.d.Z1).v6(i, arrayList, z2);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void k() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void l(Editable editable) {
    }
}
