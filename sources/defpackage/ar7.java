package defpackage;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ar7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ar7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        c18 c18Var = (c18) this.b;
        ws5 ws5Var = (ws5) this.c;
        c18Var.getClass();
        cn.F2(ws5Var);
        if (c18Var.E0 == ws5Var) {
            c18Var.E0 = null;
        }
    }

    private final void b() {
        int[] iArr = (int[]) this.c;
        c18 c18Var = (c18) ((WeakReference) this.b).get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && c18Var != null) {
            y08 y08Var = c18Var.b[0];
            if (!c18Var.h) {
                boolean z = y08Var.E;
                ArrayList arrayList = y08Var.a;
                if (z) {
                    boolean z2 = y08Var.t;
                    if (z2 && y08Var.y) {
                        y08Var.A = true;
                        y08Var.x = true;
                    } else if (!y08Var.u) {
                        y08Var.B = z2;
                    } else {
                        c18Var.B1();
                        int size = arrayList.size() - 1;
                        while (size >= 0 && (!(arrayList.get(size) instanceof fi7) || !y08Var.g.contains(c18.M1(((fi7) arrayList.get(size)).k)))) {
                            size--;
                        }
                        HashSet hashSet = new HashSet();
                        for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                            if (arrayList.get(size2) instanceof fi7) {
                                hashSet.add(c18.N1(y08Var, size2));
                            } else {
                                arrayList.remove(size2);
                            }
                        }
                        e18 n0 = c18Var.n0(0);
                        if (n0 != null) {
                            ArrayList arrayList2 = n0.d;
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < arrayList2.size()) {
                                d18 d18Var = (d18) arrayList2.get(i2);
                                if (hashSet.contains(d18Var.i)) {
                                    int i4 = i2 - 1;
                                    arrayList2.remove(i2);
                                    d18Var.i = null;
                                    if (!d18Var.k && !d18Var.j) {
                                        n0.c.add(i3, d18Var);
                                        i2 = i4;
                                        i3++;
                                    } else {
                                        i2 = i4;
                                    }
                                }
                                i2++;
                            }
                        }
                        y08Var.v = false;
                        y08Var.w = false;
                        y08Var.A = false;
                        c18Var.z0(0);
                        c18Var.h2(true);
                        c18Var.Q1(0);
                        if (y08Var.t) {
                            y08Var.B = true;
                            c18Var.g2(y08Var);
                            return;
                        }
                        c18Var.y1(0, false);
                    }
                }
            }
        }
    }

    private final void c() {
        ((c18) this.b).g1((x08) this.c);
    }

    private final void d() {
        d61.b0((e) this.b).Q(2131624127, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void e() {
        ((r18) this.b).a.presentFragment(yx1.na(((TLRPC.User) this.c).id));
    }

    private final void f() {
        ((r18) this.b).a.presentFragment(ProfileActivity.m3(((TLRPC.User[]) this.c)[0].id));
    }

    private final void g() {
        m31.r(((r18) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar7.run():void");
    }
}
