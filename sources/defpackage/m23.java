package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class m23 implements Runnable {
    public final int E;
    public final he F;
    public final ly0 G;
    public final boolean[] a;
    public final int[] b;
    public final ft6 c;
    public final String[] d;
    public final b61 e;
    public final cw3 f;
    public final TreeSet h;
    public final ex2 n;
    public final grb r;
    public final stb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public m23(boolean[] zArr, int[] iArr, ft6 ft6Var, String[] strArr, b61 b61Var, cw3 cw3Var, TreeSet treeSet, ex2 ex2Var, grb grbVar, stb stbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, he heVar, ly0 ly0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = ft6Var;
        this.d = strArr;
        this.e = b61Var;
        this.f = cw3Var;
        this.h = treeSet;
        this.n = ex2Var;
        this.r = grbVar;
        this.s = stbVar;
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
            StringBuilder r = en4.r(charSequence);
            String str = "bot";
            boolean a = q23.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || q23.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final ex2 ex2Var = this.n;
            if (isEmpty) {
                ex2Var.run();
                return;
            }
            int length = sb.length();
            final grb grbVar = this.r;
            final stb stbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                grbVar.setText(qf6.M0(2131743304, null));
                uub.X(grbVar.getTextView(), wtb.B6, stbVar);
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
                                final ex2 ex2Var2 = ex2Var;
                                final TreeSet treeSet2 = treeSet;
                                final he heVar2 = heVar;
                                final stb stbVar2 = stbVar;
                                final grb grbVar2 = grbVar;
                                final ly0 ly0Var2 = ly0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, qcVar, new jic() {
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
                                                    ex2Var2.run();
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
                                                stb stbVar3 = stbVar2;
                                                CharSequence d = q23.d(i7, str4, treeSet3, str5, heVar3, stbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = qf6.M0(2131751684, null);
                                                }
                                                grb grbVar3 = grbVar2;
                                                grbVar3.setText(M0);
                                                uub.X(grbVar3.getTextView(), wtb.q7, stbVar3);
                                                if (d == null && tL_error != null) {
                                                    b61Var3.setEnabled(true);
                                                    op8.u(ly0Var2.E, stbVar3, tL_error, false);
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
                i = 2131743292;
            } else {
                i = 2131743293;
            }
            grbVar.setText(qf6.M0(i, null));
            uub.X(grbVar.getTextView(), wtb.q7, stbVar);
        }
    }
}
