package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class l23 implements Runnable {
    public final int E;
    public final ge F;
    public final ky0 G;
    public final boolean[] a;
    public final int[] b;
    public final et6 c;
    public final String[] d;
    public final a61 e;
    public final bw3 f;
    public final TreeSet h;
    public final dx2 n;
    public final grb r;
    public final stb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public l23(boolean[] zArr, int[] iArr, et6 et6Var, String[] strArr, a61 a61Var, bw3 bw3Var, TreeSet treeSet, dx2 dx2Var, grb grbVar, stb stbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, ge geVar, ky0 ky0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = et6Var;
        this.d = strArr;
        this.e = a61Var;
        this.f = bw3Var;
        this.h = treeSet;
        this.n = dx2Var;
        this.r = grbVar;
        this.s = stbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = geVar;
        this.G = ky0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final a61 a61Var = this.e;
            a61Var.setLoading(false);
            a61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder r = jg4.r(charSequence);
            String str = "bot";
            boolean a = p23.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || p23.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final dx2 dx2Var = this.n;
            if (isEmpty) {
                dx2Var.run();
                return;
            }
            int length = sb.length();
            final grb grbVar = this.r;
            final stb stbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                grbVar.setText(pf6.M0(2131743307, null));
                vub.X(grbVar.getTextView(), xtb.B6, stbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final ge geVar = this.F;
                final ky0 ky0Var = this.G;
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
                                pc pcVar = new pc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final a61 a61Var2 = a61Var;
                                final dx2 dx2Var2 = dx2Var;
                                final TreeSet treeSet2 = treeSet;
                                final ge geVar2 = geVar;
                                final stb stbVar2 = stbVar;
                                final grb grbVar2 = grbVar;
                                final ky0 ky0Var2 = ky0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, pcVar, new jic() {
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
                                                a61 a61Var3 = a61Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    a61Var3.setEnabled(true);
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
                                                ge geVar3 = geVar2;
                                                stb stbVar3 = stbVar2;
                                                CharSequence d = p23.d(i7, str4, treeSet3, str5, geVar3, stbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = pf6.M0(2131751684, null);
                                                }
                                                grb grbVar3 = grbVar2;
                                                grbVar3.setText(M0);
                                                vub.X(grbVar3.getTextView(), xtb.q7, stbVar3);
                                                if (d == null && tL_error != null) {
                                                    a61Var3.setEnabled(true);
                                                    op8.u(ky0Var2.E, stbVar3, tL_error, false);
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
                ol.e3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743295;
            } else {
                i = 2131743296;
            }
            grbVar.setText(pf6.M0(i, null));
            vub.X(grbVar.getTextView(), xtb.q7, stbVar);
        }
    }
}
