package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class m42 implements eq8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final a52 d;

    public m42(a52 a52Var, HashMap hashMap, ArrayList arrayList) {
        this.d = a52Var;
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
                        e27 e27Var = (e27) obj;
                        String str2 = e27Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = e27Var;
                        }
                        obj2.e = e27Var.c;
                        obj2.k = e27Var.s;
                        CharSequence charSequence = e27Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = e27Var.n;
                        obj2.j = e27Var.r;
                        obj2.h = e27Var.x;
                        TLRPC.BotInlineResult botInlineResult = e27Var.N;
                        if (botInlineResult != null && e27Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = e27Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((yx1) this.d.n1).B6(i, arrayList, z2);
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
