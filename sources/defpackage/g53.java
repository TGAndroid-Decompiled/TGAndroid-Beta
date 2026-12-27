package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class g53 implements Runnable {
    public final int H;
    public final f53 I;
    public final d01 J;
    public final boolean[] a;
    public final int[] b;
    public final n27 c;
    public final String[] d;
    public final z71 e;
    public final q04 f;
    public final TreeSet h;
    public final p33 n;
    public final xod r;
    public final krd s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public g53(boolean[] zArr, int[] iArr, n27 n27Var, String[] strArr, z71 z71Var, q04 q04Var, TreeSet treeSet, p33 p33Var, xod xodVar, krd krdVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, f53 f53Var, d01 d01Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = n27Var;
        this.d = strArr;
        this.e = z71Var;
        this.f = q04Var;
        this.h = treeSet;
        this.n = p33Var;
        this.r = xodVar;
        this.s = krdVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = f53Var;
        this.J = d01Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final z71 z71Var = this.e;
            z71Var.setLoading(false);
            z71Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder s = kl4.s(charSequence);
            String str = "bot";
            boolean a = k53.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || k53.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final p33 p33Var = this.n;
            if (isEmpty) {
                p33Var.run();
                return;
            }
            int length = sb.length();
            final xod xodVar = this.r;
            final krd krdVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                xodVar.setText(qo6.M0(2131743115, null));
                qsd.X(xodVar.getTextView(), ord.v6, krdVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.H;
                final f53 f53Var = this.I;
                final d01 d01Var = this.J;
                Runnable runnable = new Runnable() {
                    @Override
                    public final void run() {
                        runnableArr[0] = null;
                        final boolean[] zArr2 = zArr;
                        if (!zArr2[0]) {
                            final int[] iArr3 = iArr;
                            int i4 = iArr3[0];
                            final int i5 = i2;
                            if (i5 == i4) {
                                ?? tLMethod = new TLMethod();
                                final String str2 = sb;
                                tLMethod.username = str2;
                                final int i6 = i3;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                                oc ocVar = new oc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final z71 z71Var2 = z71Var;
                                final p33 p33Var2 = p33Var;
                                final TreeSet treeSet2 = treeSet;
                                final f53 f53Var2 = f53Var;
                                final krd krdVar2 = krdVar;
                                final xod xodVar2 = xodVar;
                                final d01 d01Var2 = d01Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(tLMethod, ocVar, new jhe() {
                                    @Override
                                    public final void a(Object obj, Object obj2) {
                                        String str3;
                                        CharSequence M0;
                                        TLRPC.Bool bool = (TLRPC.Bool) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (!zArr2[0]) {
                                            if (i5 == iArr3[0]) {
                                                iArr4[0] = -1;
                                                boolean z = bool instanceof TLRPC.TL_boolTrue;
                                                String str4 = str2;
                                                z71 z71Var3 = z71Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    z71Var3.setEnabled(true);
                                                    p33Var2.run();
                                                    return;
                                                }
                                                if (tL_error == null) {
                                                    str3 = "USERNAME_OCCUPIED";
                                                } else {
                                                    str3 = tL_error.text;
                                                }
                                                String str5 = str3;
                                                int i7 = i6;
                                                TreeSet treeSet3 = treeSet2;
                                                f53 f53Var3 = f53Var2;
                                                krd krdVar3 = krdVar2;
                                                CharSequence d = k53.d(i7, str4, treeSet3, str5, f53Var3, krdVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = qo6.M0(2131751650, null);
                                                }
                                                xod xodVar3 = xodVar2;
                                                xodVar3.setText(M0);
                                                qsd.X(xodVar3.getTextView(), ord.k7, krdVar3);
                                                if (d == null && tL_error != null) {
                                                    z71Var3.setEnabled(true);
                                                    g19.v(d01Var2.H, krdVar3, tL_error, false);
                                                }
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    }
                };
                runnableArr[0] = runnable;
                an.i3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743103;
            } else {
                i = 2131743104;
            }
            xodVar.setText(qo6.M0(i, null));
            qsd.X(xodVar.getTextView(), ord.k7, krdVar);
        }
    }
}
