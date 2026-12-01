package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class v12 implements sd8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final j22 d;

    public v12(j22 j22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = j22Var;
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
                        vr6 vr6Var = (vr6) obj;
                        String str2 = vr6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = vr6Var;
                        }
                        obj2.e = vr6Var.c;
                        obj2.k = vr6Var.s;
                        CharSequence charSequence = vr6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = vr6Var.n;
                        obj2.j = vr6Var.r;
                        obj2.h = vr6Var.x;
                        TLRPC.BotInlineResult botInlineResult = vr6Var.N;
                        if (botInlineResult != null && vr6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = vr6Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((ov1) this.d.k1).v6(i, arrayList, z2);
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
    public final void o() {
    }

    @Override
    public final void h(Editable editable) {
    }
}
