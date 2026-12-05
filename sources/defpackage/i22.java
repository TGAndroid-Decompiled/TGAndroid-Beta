package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class i22 implements qf8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final w22 d;

    public i22(w22 w22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = w22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void r(int i, boolean z, boolean z2) {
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
                        at6 at6Var = (at6) obj;
                        String str2 = at6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = at6Var;
                        }
                        obj2.e = at6Var.c;
                        obj2.k = at6Var.s;
                        CharSequence charSequence = at6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = at6Var.n;
                        obj2.j = at6Var.r;
                        obj2.h = at6Var.x;
                        TLRPC.BotInlineResult botInlineResult = at6Var.N;
                        if (botInlineResult != null && at6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = at6Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((bw1) this.d.k1).v6(i, arrayList, z2);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void h() {
    }

    @Override
    public final void l(Editable editable) {
    }

    @Override
    public final void p() {
    }
}
