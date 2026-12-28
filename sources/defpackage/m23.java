package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class m23 implements Runnable {
    public final boolean[] H;
    public final d8f I;
    public final dz0 J;
    public final k23 K;
    public final wie L;
    public final jge M;
    public final Context N;
    public final boolean[] a;
    public final int[] b;
    public final px3 c;
    public final TreeSet d;
    public final String[] e;
    public final l23 f;
    public final px3 h;
    public final int[] n;
    public final qv6 r;
    public final v61 s;
    public final boolean w;
    public final int x;
    public final qzc y;

    public m23(boolean[] zArr, int[] iArr, px3 px3Var, TreeSet treeSet, String[] strArr, l23 l23Var, px3 px3Var2, int[] iArr2, qv6 qv6Var, v61 v61Var, boolean z, int i, qzc qzcVar, boolean[] zArr2, d8f d8fVar, dz0 dz0Var, k23 k23Var, wie wieVar, jge jgeVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = px3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = l23Var;
        this.h = px3Var2;
        this.n = iArr2;
        this.r = qv6Var;
        this.s = v61Var;
        this.w = z;
        this.x = i;
        this.y = qzcVar;
        this.H = zArr2;
        this.I = d8fVar;
        this.J = dz0Var;
        this.K = k23Var;
        this.L = wieVar;
        this.M = jgeVar;
        this.N = context;
    }

    @Override
    public final void run() {
        final px3 px3Var = this.h;
        ox3 ox3Var = px3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final px3 px3Var2 = this.c;
                String charSequence = px3Var2.getText().toString();
                StringBuilder s = rh4.s(charSequence);
                String str = "bot";
                boolean a = p23.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                s.append((a || p23.c(charSequence, treeSet) != null) ? "" : "");
                String sb = s.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = ox3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    nm.F3(i, px3Var, null);
                    return;
                }
                this.r.run();
                final v61 v61Var = this.s;
                v61Var.setLoading(true);
                v61Var.setEnabled(false);
                ox3Var.setEnabled(false);
                px3Var2.d.setEnabled(false);
                final ?? tLMethod = new TLMethod();
                tLMethod.via_deeplink = this.w;
                tLMethod.username = strArr[0];
                tLMethod.name = trim;
                final int i2 = this.x;
                gj7 w1 = gj7.w1(i2);
                final qzc qzcVar = this.y;
                tLMethod.manager_id = w1.u1(qzcVar);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                lc lcVar = new lc((byte) 0);
                final boolean[] zArr2 = this.H;
                final d8f d8fVar = this.I;
                final dz0 dz0Var = this.J;
                final k23 k23Var = this.K;
                final wie wieVar = this.L;
                final jge jgeVar = this.M;
                final Context context = this.N;
                iArr[0] = connectionsManager.sendRequestTyped(tLMethod, lcVar, new w7f() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r;
                        String a0;
                        qzc qzcVar2 = (qzc) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            v61 v61Var2 = v61Var;
                            v61Var2.setLoading(false);
                            v61Var2.setEnabled(true);
                            px3Var.d.setEnabled(true);
                            px3Var2.d.setEnabled(true);
                            int i3 = i2;
                            dz0 dz0Var2 = dz0Var;
                            if (qzcVar2 != null) {
                                zArr2[0] = true;
                                gj7.w1(i3).p4(qzcVar2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(qzcVar2);
                                xl7.b0(i3).r1(arrayList, null, false, false);
                                d8fVar.a(qzcVar2);
                                dz0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = tLMethod.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                k23 k23Var2 = k23Var;
                                wie wieVar2 = wieVar;
                                CharSequence d = p23.d(i3, str2, treeSet2, str3, k23Var2, wieVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    v61Var2.setEnabled(false);
                                    jge jgeVar2 = jgeVar;
                                    jgeVar2.setText(d);
                                    cke.X(jgeVar2.getTextView(), aje.k7, wieVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    nm.F3(i4, jgeVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    ss ssVar = gj7.w1(i3).r4;
                                    boolean p = b6f.h(i3).p();
                                    u41 u41Var = new u41(dz0Var2.H, wieVar2);
                                    String M0 = ki6.M0(2131751658, null);
                                    if (p) {
                                        a0 = ki6.a0(null, null, 2131751661, Integer.valueOf(ssVar.d0.f()));
                                    } else {
                                        a0 = ki6.a0(null, null, 2131751660, Integer.valueOf(ssVar.d0.f()), Integer.valueOf(ssVar.c0.f()));
                                    }
                                    SpannableStringBuilder P2 = nm.P2(a0, aje.u0(aje.pj, wieVar2), new qy0(dz0Var2, (byte) 3));
                                    yw2 yw2Var = new yw2(dz0Var2, context, (byte) 8);
                                    int t = nm.t(P2, "@BotFather");
                                    if (t >= 0) {
                                        P2.setSpan(new q1((Object) wieVar2, (Runnable) yw2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    n41 I = u41Var.I(2131624012, M0, P2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new u41(dz0Var2.H, wieVar2).I(2131624012, ki6.M0(2131751658, null), ki6.a0(null, null, 2131751659, ki6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        qzc qzcVar3 = qzcVar;
                                        if (!TextUtils.isEmpty(n6f.p(qzcVar3))) {
                                            r = "@" + n6f.p(qzcVar3);
                                        } else {
                                            r = n6f.r(qzcVar3);
                                        }
                                        new u41(dz0Var2.H, wieVar2).Q(2131624012, 36, nm.Q2(aje.u0(aje.pj, wieVar2), ki6.a0(null, null, 2131751653, r))).j();
                                    } else {
                                        vs8.v(dz0Var2.H, wieVar2, tL_error, false);
                                    }
                                }
                                nm.x1(dz0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
