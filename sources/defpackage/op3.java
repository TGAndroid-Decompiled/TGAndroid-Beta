package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class op3 {
    public final qp3 a;
    public final jp3 b;
    public final String c;
    public final wf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public np3 h;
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
    public sq3 s;

    public op3(qp3 qp3Var, lp3 lp3Var, np3 np3Var, wf wfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = qp3Var;
        this.b = (jp3) lp3Var.b;
        this.c = (String) lp3Var.c;
        this.d = wfVar;
        if (np3Var != null && !TextUtils.isEmpty(np3Var.a)) {
            sb.append(np3Var.a);
            int[] iArr = np3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = io4.g(iArr[i], i, 1, this.f);
            }
            this.g = np3Var.b;
            this.h = np3Var;
            this.q = np3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op3.a(java.lang.String):void");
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
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                op3 op3Var = op3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = q;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!op3Var.p) {
                    op3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        op3Var.h = new np3(i3, str3, iArr2);
                    }
                    wf wfVar = op3Var.d;
                    br3 br3Var = (br3) wfVar.c;
                    int i5 = wfVar.b;
                    lp3 lp3Var = (lp3) wfVar.d;
                    if (!br3Var.i && i5 == br3Var.s) {
                        String q2 = DictationAsr.q(str4, str5, z2);
                        br3Var.r = q2;
                        if (!q2.trim().isEmpty()) {
                            op3 op3Var2 = br3Var.o;
                            if (op3Var2 != null) {
                                str2 = op3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = lp3Var.s();
                            }
                            br3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.q(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!br3Var.h) {
                            br3Var.d.k(length, br3Var.r);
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
