package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class cq3 {
    public final eq3 a;
    public final yp3 b;
    public final String c;
    public final tg d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public bq3 h;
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
    public ir3 s;
    public wp3 t;

    public cq3(eq3 eq3Var, cl2 cl2Var, bq3 bq3Var, tg tgVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = eq3Var;
        this.b = (yp3) cl2Var.b;
        this.c = (String) cl2Var.c;
        this.d = tgVar;
        if (bq3Var != null && !TextUtils.isEmpty(bq3Var.a)) {
            sb.append(bq3Var.a);
            int[] iArr = bq3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = zt6.g(iArr[i], i, 1, this.f);
            }
            this.g = bq3Var.b;
            this.h = bq3Var;
            this.q = bq3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq3.a(java.lang.String):void");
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
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                cq3 cq3Var = cq3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = w;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!cq3Var.p) {
                    cq3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        cq3Var.h = new bq3(i3, str3, iArr2);
                    }
                    tg tgVar = cq3Var.d;
                    rr3 rr3Var = (rr3) tgVar.c;
                    int i5 = tgVar.b;
                    cl2 cl2Var = (cl2) tgVar.d;
                    if (!rr3Var.i && i5 == rr3Var.s) {
                        String w2 = DictationAsr.w(str4, str5, z2);
                        rr3Var.r = w2;
                        if (!w2.trim().isEmpty()) {
                            cq3 cq3Var2 = rr3Var.o;
                            if (cq3Var2 != null) {
                                str2 = cq3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = cl2Var.o();
                            }
                            rr3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.w(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!rr3Var.h) {
                            rr3Var.d.C(length, rr3Var.r);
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
