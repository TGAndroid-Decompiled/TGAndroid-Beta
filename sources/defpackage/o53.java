package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_checkUsername;
public final class o53 implements Runnable {
    public final int H;
    public final n53 I;
    public final i01 J;
    public final boolean[] a;
    public final int[] b;
    public final u27 c;
    public final String[] d;
    public final f81 e;
    public final v04 f;
    public final TreeSet h;
    public final x33 n;
    public final s5c r;
    public final h8c s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public o53(boolean[] zArr, int[] iArr, u27 u27Var, String[] strArr, f81 f81Var, v04 v04Var, TreeSet treeSet, x33 x33Var, s5c s5cVar, h8c h8cVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, n53 n53Var, i01 i01Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = u27Var;
        this.d = strArr;
        this.e = f81Var;
        this.f = v04Var;
        this.h = treeSet;
        this.n = x33Var;
        this.r = s5cVar;
        this.s = h8cVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = n53Var;
        this.J = i01Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final f81 f81Var = this.e;
            f81Var.setLoading(false);
            f81Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder s = rl4.s(charSequence);
            String str = "bot";
            boolean a = s53.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || s53.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final x33 x33Var = this.n;
            if (isEmpty) {
                x33Var.run();
                return;
            }
            int length = sb.length();
            final s5c s5cVar = this.r;
            final h8c h8cVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                s5cVar.setText(xo6.M0(2131743112, null));
                n9c.X(s5cVar.getTextView(), l8c.v6, h8cVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.H;
                final n53 n53Var = this.I;
                final i01 i01Var = this.J;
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
                                TLMethod_bots_checkUsername tLMethod_bots_checkUsername = new TLMethod_bots_checkUsername();
                                final String str2 = sb;
                                tLMethod_bots_checkUsername.username = str2;
                                final int i6 = i3;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                                oc ocVar = new oc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final f81 f81Var2 = f81Var;
                                final x33 x33Var2 = x33Var;
                                final TreeSet treeSet2 = treeSet;
                                final n53 n53Var2 = n53Var;
                                final h8c h8cVar2 = h8cVar;
                                final s5c s5cVar2 = s5cVar;
                                final i01 i01Var2 = i01Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(tLMethod_bots_checkUsername, ocVar, new dyc() {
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
                                                f81 f81Var3 = f81Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    f81Var3.setEnabled(true);
                                                    x33Var2.run();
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
                                                n53 n53Var3 = n53Var2;
                                                h8c h8cVar3 = h8cVar2;
                                                CharSequence d = s53.d(i7, str4, treeSet3, str5, n53Var3, h8cVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = xo6.M0(2131751650, null);
                                                }
                                                s5c s5cVar3 = s5cVar2;
                                                s5cVar3.setText(M0);
                                                n9c.X(s5cVar3.getTextView(), l8c.k7, h8cVar3);
                                                if (d == null && tL_error != null) {
                                                    f81Var3.setEnabled(true);
                                                    j19.v(i01Var2.H, h8cVar3, tL_error, false);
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
                cn.h3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743100;
            } else {
                i = 2131743101;
            }
            s5cVar.setText(xo6.M0(i, null));
            n9c.X(s5cVar.getTextView(), l8c.k7, h8cVar);
        }
    }
}
