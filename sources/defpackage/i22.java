package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class i22 implements ie8 {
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
                        ps6 ps6Var = (ps6) obj;
                        String str2 = ps6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = ps6Var;
                        }
                        obj2.e = ps6Var.c;
                        obj2.k = ps6Var.s;
                        CharSequence charSequence = ps6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = ps6Var.n;
                        obj2.j = ps6Var.r;
                        obj2.h = ps6Var.x;
                        TLRPC.BotInlineResult botInlineResult = ps6Var.N;
                        if (botInlineResult != null && ps6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = ps6Var.O;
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
    public final void b() {
    }

    @Override
    public final void j(Editable editable) {
    }

    @Override
    public final void q() {
    }
}
