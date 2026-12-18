package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class cs3 {
    public final es3 a;
    public final yr3 b;
    public final String c;
    public final xf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public bs3 h;
    public int i;
    public final int j;
    public final int k;
    public String l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile int q;
    public volatile String r;
    public ht3 s;

    public cs3(es3 es3Var, re3 re3Var, bs3 bs3Var, xf xfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = es3Var;
        this.b = (yr3) re3Var.b;
        this.c = (String) re3Var.c;
        this.d = xfVar;
        if (bs3Var != null && !TextUtils.isEmpty(bs3Var.a)) {
            sb.append(bs3Var.a);
            int[] iArr = bs3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = ny6.e(iArr[i], i, 1, this.f);
            }
            this.g = bs3Var.b;
            this.h = bs3Var;
            this.q = bs3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cs3.a(java.lang.String):void");
    }

    public final void b(final Runnable runnable) {
        final String sb = this.e.toString();
        final String str = this.l;
        final boolean z = this.n;
        final int i = this.m;
        final int max = Math.max(0, this.q);
        final String q = DictationAsr.q(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        cm.f3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                cs3 cs3Var = cs3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = q;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!cs3Var.p) {
                    cs3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        cs3Var.h = new bs3(i3, str3, iArr2);
                    }
                    xf xfVar = cs3Var.d;
                    qt3 qt3Var = (qt3) xfVar.c;
                    int i5 = xfVar.b;
                    re3 re3Var = (re3) xfVar.d;
                    if (!qt3Var.i && i5 == qt3Var.s) {
                        String q2 = DictationAsr.q(str4, str5, z2);
                        qt3Var.r = q2;
                        if (!q2.trim().isEmpty()) {
                            cs3 cs3Var2 = qt3Var.o;
                            if (cs3Var2 != null) {
                                str2 = cs3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = re3Var.q();
                            }
                            qt3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.q(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!qt3Var.h) {
                            qt3Var.d.m(length, qt3Var.r);
                        }
                    }
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }
        });
    }
}
