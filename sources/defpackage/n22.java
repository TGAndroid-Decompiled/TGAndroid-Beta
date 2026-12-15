package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class n22 implements ai8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final b32 d;

    public n22(b32 b32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = b32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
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
                        av6 av6Var = (av6) obj;
                        String str2 = av6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = av6Var;
                        }
                        obj2.e = av6Var.c;
                        obj2.k = av6Var.s;
                        CharSequence charSequence = av6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = av6Var.n;
                        obj2.j = av6Var.r;
                        obj2.h = av6Var.x;
                        TLRPC.BotInlineResult botInlineResult = av6Var.N;
                        if (botInlineResult != null && av6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = av6Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((gw1) this.d.k1).u6(i, arrayList, z2);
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
    public final void i(Editable editable) {
    }

    @Override
    public final void j() {
    }
}
