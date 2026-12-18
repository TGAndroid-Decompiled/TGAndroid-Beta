package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
public final class e59 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public e59(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        int i;
        e0 e0Var = (e0) this.c;
        String str = (String) this.d;
        int i2 = this.b;
        d0 d0Var = e0Var.r.q1;
        try {
            String lowerCase = str.trim().toLowerCase();
            if (lowerCase.length() == 0) {
                e0Var.d = -1;
                cm.f3(new qta(e0Var, e0Var.d, new ArrayList(), new ArrayList(), (byte) 14));
                return;
            }
            String S0 = on6.D0().S0(lowerCase, true, false);
            S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
            if (S0 != null) {
                i = 1;
            } else {
                i = 0;
            }
            int i3 = i + 1;
            String[] strArr = new String[i3];
            strArr[0] = lowerCase;
            if (S0 != null) {
                strArr[1] = S0;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = d0Var.d.size();
            for (int i4 = 0; i4 < size; i4++) {
                ArrayList arrayList3 = (ArrayList) d0Var.d.get(i4);
                String c = gnf.c(((o7c) arrayList3.get(0)).e);
                String lowerCase2 = c.toLowerCase();
                int i5 = 0;
                while (true) {
                    if (i5 < i3) {
                        String str2 = strArr[i5];
                        if (lowerCase2.contains(str2)) {
                            arrayList.add(arrayList3);
                            arrayList2.add(e0.E(c, str2));
                            break;
                        }
                        i5++;
                    }
                }
            }
            cm.f3(new qta(e0Var, i2, arrayList, arrayList2, (byte) 14));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e59.run():void");
    }

    public e59(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public e59(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
