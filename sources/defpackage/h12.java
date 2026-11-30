package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class h12 implements hb8 {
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
    public final void C(int i, boolean z, boolean z2) {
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
                        vp6 vp6Var = (vp6) obj;
                        String str2 = vp6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = vp6Var;
                        }
                        obj2.e = vp6Var.c;
                        obj2.k = vp6Var.s;
                        CharSequence charSequence = vp6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = vp6Var.n;
                        obj2.j = vp6Var.r;
                        obj2.h = vp6Var.x;
                        TLRPC.BotInlineResult botInlineResult = vp6Var.N;
                        if (botInlineResult != null && vp6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = vp6Var.O;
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
    public final boolean f() {
        return true;
    }

    @Override
    public final void h() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void l(Editable editable) {
    }
}
