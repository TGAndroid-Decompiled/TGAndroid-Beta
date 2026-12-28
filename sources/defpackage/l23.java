package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class l23 implements Runnable {
    public final int H;
    public final k23 I;
    public final dz0 J;
    public final boolean[] a;
    public final int[] b;
    public final qv6 c;
    public final String[] d;
    public final v61 e;
    public final px3 f;
    public final TreeSet h;
    public final u03 n;
    public final jge r;
    public final wie s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public l23(boolean[] zArr, int[] iArr, qv6 qv6Var, String[] strArr, v61 v61Var, px3 px3Var, TreeSet treeSet, u03 u03Var, jge jgeVar, wie wieVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, k23 k23Var, dz0 dz0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = qv6Var;
        this.d = strArr;
        this.e = v61Var;
        this.f = px3Var;
        this.h = treeSet;
        this.n = u03Var;
        this.r = jgeVar;
        this.s = wieVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = k23Var;
        this.J = dz0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final v61 v61Var = this.e;
            v61Var.setLoading(false);
            v61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder s = rh4.s(charSequence);
            String str = "bot";
            boolean a = p23.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || p23.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final u03 u03Var = this.n;
            if (isEmpty) {
                u03Var.run();
                return;
            }
            int length = sb.length();
            final jge jgeVar = this.r;
            final wie wieVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                jgeVar.setText(ki6.M0(2131743115, null));
                cke.X(jgeVar.getTextView(), aje.v6, wieVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.H;
                final k23 k23Var = this.I;
                final dz0 dz0Var = this.J;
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
                                lc lcVar = new lc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final v61 v61Var2 = v61Var;
                                final u03 u03Var2 = u03Var;
                                final TreeSet treeSet2 = treeSet;
                                final k23 k23Var2 = k23Var;
                                final wie wieVar2 = wieVar;
                                final jge jgeVar2 = jgeVar;
                                final dz0 dz0Var2 = dz0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(tLMethod, lcVar, new w7f() {
                                    @Override
                                    public final void a(Object obj, Object obj2) {
                                        String str3;
                                        CharSequence M0;
                                        TLEnumObject tLEnumObject = (TLEnumObject) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (!zArr2[0]) {
                                            if (i5 == iArr3[0]) {
                                                iArr4[0] = -1;
                                                boolean d = emb.d(hqb.boolTrue, tLEnumObject);
                                                String str4 = str2;
                                                v61 v61Var3 = v61Var2;
                                                if (d) {
                                                    strArr2[0] = str4;
                                                    v61Var3.setEnabled(true);
                                                    u03Var2.run();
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
                                                k23 k23Var3 = k23Var2;
                                                wie wieVar3 = wieVar2;
                                                CharSequence d2 = p23.d(i7, str4, treeSet3, str5, k23Var3, wieVar3);
                                                if (d2 != null) {
                                                    M0 = d2;
                                                } else {
                                                    M0 = ki6.M0(2131751650, null);
                                                }
                                                jge jgeVar3 = jgeVar2;
                                                jgeVar3.setText(M0);
                                                cke.X(jgeVar3.getTextView(), aje.k7, wieVar3);
                                                if (d2 == null && tL_error != null) {
                                                    v61Var3.setEnabled(true);
                                                    vs8.v(dz0Var2.H, wieVar3, tL_error, false);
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
                nm.i3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743103;
            } else {
                i = 2131743104;
            }
            jgeVar.setText(ki6.M0(i, null));
            cke.X(jgeVar.getTextView(), aje.k7, wieVar);
        }
    }
}
