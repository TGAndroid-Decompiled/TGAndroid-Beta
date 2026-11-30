package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class h12 implements oc8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final s12 d;

    public h12(s12 s12Var, HashMap hashMap, ArrayList arrayList) {
        this.d = s12Var;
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
                        yq6 yq6Var = (yq6) obj;
                        String str2 = yq6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = yq6Var;
                        }
                        obj2.e = yq6Var.c;
                        obj2.k = yq6Var.s;
                        CharSequence charSequence = yq6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = yq6Var.n;
                        obj2.j = yq6Var.r;
                        obj2.h = yq6Var.x;
                        TLRPC.BotInlineResult botInlineResult = yq6Var.N;
                        if (botInlineResult != null && yq6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = yq6Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((cv1) this.d.Z1).u6(i, arrayList, z2);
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
    public final void l(Editable editable) {
    }

    @Override
    public final void p() {
    }
}
