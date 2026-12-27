package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class ct3 {
    public final et3 a;
    public final ys3 b;
    public final String c;
    public final wg d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public bt3 h;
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
    public iu3 s;
    public ws3 t;

    public ct3(et3 et3Var, t63 t63Var, bt3 bt3Var, wg wgVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = et3Var;
        this.b = (ys3) t63Var.b;
        this.c = (String) t63Var.c;
        this.d = wgVar;
        if (bt3Var != null && !TextUtils.isEmpty(bt3Var.a)) {
            sb.append(bt3Var.a);
            int[] iArr = bt3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = qz6.f(iArr[i], i, 1, this.f);
            }
            this.g = bt3Var.b;
            this.h = bt3Var;
            this.q = bt3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct3.a(java.lang.String):void");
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
        an.h3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                ct3 ct3Var = ct3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = w;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!ct3Var.p) {
                    ct3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        ct3Var.h = new bt3(i3, str3, iArr2);
                    }
                    wg wgVar = ct3Var.d;
                    ru3 ru3Var = (ru3) wgVar.c;
                    int i5 = wgVar.b;
                    t63 t63Var = (t63) wgVar.d;
                    if (!ru3Var.i && i5 == ru3Var.s) {
                        String w2 = DictationAsr.w(str4, str5, z2);
                        ru3Var.r = w2;
                        if (!w2.trim().isEmpty()) {
                            ct3 ct3Var2 = ru3Var.o;
                            if (ct3Var2 != null) {
                                str2 = ct3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = t63Var.o();
                            }
                            ru3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.w(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!ru3Var.h) {
                            ru3Var.d.j(length, ru3Var.r);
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
