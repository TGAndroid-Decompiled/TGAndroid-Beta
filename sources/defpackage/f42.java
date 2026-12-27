package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class f42 implements zp8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final t42 d;

    public f42(t42 t42Var, HashMap hashMap, ArrayList arrayList) {
        this.d = t42Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final void U(int i, boolean z, boolean z2) {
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
                        x17 x17Var = (x17) obj;
                        String str2 = x17Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = x17Var;
                        }
                        obj2.e = x17Var.c;
                        obj2.k = x17Var.s;
                        CharSequence charSequence = x17Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = x17Var.n;
                        obj2.j = x17Var.r;
                        obj2.h = x17Var.x;
                        TLRPC.BotInlineResult botInlineResult = x17Var.N;
                        if (botInlineResult != null && x17Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = x17Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((rx1) this.d.n1).C6(i, arrayList, z2);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x(Editable editable) {
    }
}
