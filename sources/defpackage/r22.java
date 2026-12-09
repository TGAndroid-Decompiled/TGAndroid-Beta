package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class r22 implements ch8 {
    public boolean a;
    public final HashMap b;
    public final ArrayList c;
    public final f32 d;

    public r22(f32 f32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = f32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void z(int i, boolean z, boolean z2) {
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
                        lu6 lu6Var = (lu6) obj;
                        String str2 = lu6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.l = lu6Var;
                        }
                        obj2.e = lu6Var.c;
                        obj2.k = lu6Var.s;
                        CharSequence charSequence = lu6Var.I;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = lu6Var.n;
                        obj2.j = lu6Var.r;
                        obj2.h = lu6Var.x;
                        TLRPC.BotInlineResult botInlineResult = lu6Var.N;
                        if (botInlineResult != null && lu6Var.H) {
                            obj2.m = botInlineResult;
                            obj2.n = lu6Var.O;
                        }
                        System.currentTimeMillis();
                        i2++;
                    } else {
                        ((kw1) this.d.k1).v6(i, arrayList, z2);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void g() {
    }

    @Override
    public final void k(Editable editable) {
    }

    @Override
    public final void v() {
    }
}
