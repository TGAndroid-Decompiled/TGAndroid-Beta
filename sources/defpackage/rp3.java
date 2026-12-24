package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class rp3 {
    public final tp3 a;
    public final np3 b;
    public final String c;
    public final wf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public qp3 h;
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
    public wq3 s;
    public lp3 t;

    public rp3(tp3 tp3Var, ue3 ue3Var, qp3 qp3Var, wf wfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = tp3Var;
        this.b = (np3) ue3Var.b;
        this.c = (String) ue3Var.c;
        this.d = wfVar;
        if (qp3Var != null && !TextUtils.isEmpty(qp3Var.a)) {
            sb.append(qp3Var.a);
            int[] iArr = qp3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = ho4.g(iArr[i], i, 1, this.f);
            }
            this.g = qp3Var.b;
            this.h = qp3Var;
            this.q = qp3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rp3.a(java.lang.String):void");
    }

    public final void b(final Runnable runnable) {
        final String sb = this.e.toString();
        final String str = this.l;
        final boolean z = this.n;
        final int i = this.m;
        final int max = Math.max(0, this.q);
        final String w = DictationAsr.w(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        bm.g3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                rp3 rp3Var = rp3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = w;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!rp3Var.p) {
                    rp3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        rp3Var.h = new qp3(i3, str3, iArr2);
                    }
                    wf wfVar = rp3Var.d;
                    fr3 fr3Var = (fr3) wfVar.c;
                    int i5 = wfVar.b;
                    ue3 ue3Var = (ue3) wfVar.d;
                    if (!fr3Var.i && i5 == fr3Var.s) {
                        String w2 = DictationAsr.w(str4, str5, z2);
                        fr3Var.r = w2;
                        if (!w2.trim().isEmpty()) {
                            rp3 rp3Var2 = fr3Var.o;
                            if (rp3Var2 != null) {
                                str2 = rp3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = ue3Var.s();
                            }
                            fr3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.w(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!fr3Var.h) {
                            fr3Var.d.h(length, fr3Var.r);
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
