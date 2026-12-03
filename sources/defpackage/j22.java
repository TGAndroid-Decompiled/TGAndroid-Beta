package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class j22 implements ie8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final x22 d;

    public j22(x22 x22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = x22Var;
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
                        qs6 qs6Var = (qs6) obj;
                        String str2 = qs6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = qs6Var;
                        }
                        obj2.e = qs6Var.c;
                        obj2.k = qs6Var.s;
                        CharSequence charSequence = qs6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = qs6Var.n;
                        obj2.j = qs6Var.r;
                        obj2.h = qs6Var.x;
                        TLRPC.BotInlineResult botInlineResult = qs6Var.N;
                        if (botInlineResult != null && qs6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = qs6Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((cw1) this.d.k1).v6(i, arrayList, z2);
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
