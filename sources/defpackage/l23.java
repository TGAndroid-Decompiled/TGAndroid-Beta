package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class l23 implements Runnable {
    public final int E;
    public final he F;
    public final ly0 G;
    public final boolean[] a;
    public final int[] b;
    public final pt6 c;
    public final String[] d;
    public final b61 e;
    public final dw3 f;
    public final TreeSet h;
    public final dx2 n;
    public final tsb r;
    public final hvb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public l23(boolean[] zArr, int[] iArr, pt6 pt6Var, String[] strArr, b61 b61Var, dw3 dw3Var, TreeSet treeSet, dx2 dx2Var, tsb tsbVar, hvb hvbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, he heVar, ly0 ly0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = pt6Var;
        this.d = strArr;
        this.e = b61Var;
        this.f = dw3Var;
        this.h = treeSet;
        this.n = dx2Var;
        this.r = tsbVar;
        this.s = hvbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = heVar;
        this.G = ly0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final b61 b61Var = this.e;
            b61Var.setLoading(false);
            b61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder s = tg4.s(charSequence);
            String str = "bot";
            boolean a = p23.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || p23.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final dx2 dx2Var = this.n;
            if (isEmpty) {
                dx2Var.run();
                return;
            }
            int length = sb.length();
            final tsb tsbVar = this.r;
            final hvb hvbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                tsbVar.setText(ag6.M0(2131743262, null));
                jwb.X(tsbVar.getTextView(), lvb.B6, hvbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final he heVar = this.F;
                final ly0 ly0Var = this.G;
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
                                TL_bots.checkUsername checkusername = new TL_bots.checkUsername();
                                final String str2 = sb;
                                checkusername.username = str2;
                                final int i6 = i3;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                                qc qcVar = new qc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final b61 b61Var2 = b61Var;
                                final dx2 dx2Var2 = dx2Var;
                                final TreeSet treeSet2 = treeSet;
                                final he heVar2 = heVar;
                                final hvb hvbVar2 = hvbVar;
                                final tsb tsbVar2 = tsbVar;
                                final ly0 ly0Var2 = ly0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, qcVar, new yjc() {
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
                                                b61 b61Var3 = b61Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    b61Var3.setEnabled(true);
                                                    dx2Var2.run();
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
                                                he heVar3 = heVar2;
                                                hvb hvbVar3 = hvbVar2;
                                                CharSequence d = p23.d(i7, str4, treeSet3, str5, heVar3, hvbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = ag6.M0(2131751684, null);
                                                }
                                                tsb tsbVar3 = tsbVar2;
                                                tsbVar3.setText(M0);
                                                jwb.X(tsbVar3.getTextView(), lvb.q7, hvbVar3);
                                                if (d == null && tL_error != null) {
                                                    b61Var3.setEnabled(true);
                                                    xq8.u(ly0Var2.E, hvbVar3, tL_error, false);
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
                pl.f3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743250;
            } else {
                i = 2131743251;
            }
            tsbVar.setText(ag6.M0(i, null));
            jwb.X(tsbVar.getTextView(), lvb.q7, hvbVar);
        }
    }
}
