package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_checkUsername;
public final class m53 implements Runnable {
    public final int H;
    public final l53 I;
    public final h01 J;
    public final boolean[] a;
    public final int[] b;
    public final g27 c;
    public final String[] d;
    public final d81 e;
    public final t04 f;
    public final TreeSet h;
    public final v33 n;
    public final m4c r;
    public final z6c s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public m53(boolean[] zArr, int[] iArr, g27 g27Var, String[] strArr, d81 d81Var, t04 t04Var, TreeSet treeSet, v33 v33Var, m4c m4cVar, z6c z6cVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, l53 l53Var, h01 h01Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = g27Var;
        this.d = strArr;
        this.e = d81Var;
        this.f = t04Var;
        this.h = treeSet;
        this.n = v33Var;
        this.r = m4cVar;
        this.s = z6cVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = l53Var;
        this.J = h01Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final d81 d81Var = this.e;
            d81Var.setLoading(false);
            d81Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder s = pl4.s(charSequence);
            String str = "bot";
            boolean a = q53.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || q53.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final v33 v33Var = this.n;
            if (isEmpty) {
                v33Var.run();
                return;
            }
            int length = sb.length();
            final m4c m4cVar = this.r;
            final z6c z6cVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                m4cVar.setText(uo6.M0(2131743115, null));
                f8c.X(m4cVar.getTextView(), d7c.v6, z6cVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.H;
                final l53 l53Var = this.I;
                final h01 h01Var = this.J;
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
                                final d81 d81Var2 = d81Var;
                                final v33 v33Var2 = v33Var;
                                final TreeSet treeSet2 = treeSet;
                                final l53 l53Var2 = l53Var;
                                final z6c z6cVar2 = z6cVar;
                                final m4c m4cVar2 = m4cVar;
                                final h01 h01Var2 = h01Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(tLMethod_bots_checkUsername, ocVar, new vwc() {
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
                                                d81 d81Var3 = d81Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    d81Var3.setEnabled(true);
                                                    v33Var2.run();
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
                                                l53 l53Var3 = l53Var2;
                                                z6c z6cVar3 = z6cVar2;
                                                CharSequence d = q53.d(i7, str4, treeSet3, str5, l53Var3, z6cVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = uo6.M0(2131751650, null);
                                                }
                                                m4c m4cVar3 = m4cVar2;
                                                m4cVar3.setText(M0);
                                                f8c.X(m4cVar3.getTextView(), d7c.k7, z6cVar3);
                                                if (d == null && tL_error != null) {
                                                    d81Var3.setEnabled(true);
                                                    k09.v(h01Var2.H, z6cVar3, tL_error, false);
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
                i = 2131743103;
            } else {
                i = 2131743104;
            }
            m4cVar.setText(uo6.M0(i, null));
            f8c.X(m4cVar.getTextView(), d7c.k7, z6cVar);
        }
    }
}
