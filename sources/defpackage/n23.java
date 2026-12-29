package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class n23 implements Runnable {
    public final boolean[] H;
    public final ubf I;
    public final dz0 J;
    public final l23 K;
    public final ule L;
    public final fje M;
    public final Context N;
    public final boolean[] a;
    public final int[] b;
    public final qx3 c;
    public final TreeSet d;
    public final String[] e;
    public final m23 f;
    public final qx3 h;
    public final int[] n;
    public final ww6 r;
    public final w61 s;
    public final boolean w;
    public final int x;
    public final k2d y;

    public n23(boolean[] zArr, int[] iArr, qx3 qx3Var, TreeSet treeSet, String[] strArr, m23 m23Var, qx3 qx3Var2, int[] iArr2, ww6 ww6Var, w61 w61Var, boolean z, int i, k2d k2dVar, boolean[] zArr2, ubf ubfVar, dz0 dz0Var, l23 l23Var, ule uleVar, fje fjeVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = qx3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = m23Var;
        this.h = qx3Var2;
        this.n = iArr2;
        this.r = ww6Var;
        this.s = w61Var;
        this.w = z;
        this.x = i;
        this.y = k2dVar;
        this.H = zArr2;
        this.I = ubfVar;
        this.J = dz0Var;
        this.K = l23Var;
        this.L = uleVar;
        this.M = fjeVar;
        this.N = context;
    }

    @Override
    public final void run() {
        final qx3 qx3Var = this.h;
        px3 px3Var = qx3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final qx3 qx3Var2 = this.c;
                String charSequence = qx3Var2.getText().toString();
                StringBuilder s = sh4.s(charSequence);
                String str = "bot";
                boolean a = q23.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                s.append((a || q23.c(charSequence, treeSet) != null) ? "" : "");
                String sb = s.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = px3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    nm.F3(i, qx3Var, null);
                    return;
                }
                this.r.run();
                final w61 w61Var = this.s;
                w61Var.setLoading(true);
                w61Var.setEnabled(false);
                px3Var.setEnabled(false);
                qx3Var2.d.setEnabled(false);
                final ?? tLMethod = new TLMethod();
                tLMethod.via_deeplink = this.w;
                tLMethod.username = strArr[0];
                tLMethod.name = trim;
                final int i2 = this.x;
                mk7 w1 = mk7.w1(i2);
                final k2d k2dVar = this.y;
                tLMethod.manager_id = w1.u1(k2dVar);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                lc lcVar = new lc((byte) 0);
                final boolean[] zArr2 = this.H;
                final ubf ubfVar = this.I;
                final dz0 dz0Var = this.J;
                final l23 l23Var = this.K;
                final ule uleVar = this.L;
                final fje fjeVar = this.M;
                final Context context = this.N;
                iArr[0] = connectionsManager.sendRequestTyped(tLMethod, lcVar, new nbf() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r;
                        String a0;
                        k2d k2dVar2 = (k2d) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            w61 w61Var2 = w61Var;
                            w61Var2.setLoading(false);
                            w61Var2.setEnabled(true);
                            qx3Var.d.setEnabled(true);
                            qx3Var2.d.setEnabled(true);
                            int i3 = i2;
                            dz0 dz0Var2 = dz0Var;
                            if (k2dVar2 != null) {
                                zArr2[0] = true;
                                mk7.w1(i3).n4(k2dVar2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(k2dVar2);
                                cn7.c0(i3).s1(arrayList, null, false, false);
                                ubfVar.a(k2dVar2);
                                dz0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = tLMethod.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                l23 l23Var2 = l23Var;
                                ule uleVar2 = uleVar;
                                CharSequence d = q23.d(i3, str2, treeSet2, str3, l23Var2, uleVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    w61Var2.setEnabled(false);
                                    fje fjeVar2 = fjeVar;
                                    fjeVar2.setText(d);
                                    ane.X(fjeVar2.getTextView(), yle.k7, uleVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    nm.F3(i4, fjeVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    ss ssVar = mk7.w1(i3).r4;
                                    boolean p = t9f.h(i3).p();
                                    v41 v41Var = new v41(dz0Var2.H, uleVar2);
                                    String M0 = fj6.M0(2131751658, null);
                                    if (p) {
                                        a0 = fj6.a0(null, null, 2131751661, Integer.valueOf(ssVar.e0.f()));
                                    } else {
                                        a0 = fj6.a0(null, null, 2131751660, Integer.valueOf(ssVar.e0.f()), Integer.valueOf(ssVar.d0.f()));
                                    }
                                    SpannableStringBuilder P2 = nm.P2(a0, yle.u0(yle.pj, uleVar2), new qy0(dz0Var2, (byte) 3));
                                    zw2 zw2Var = new zw2(dz0Var2, context, (byte) 8);
                                    int t = nm.t(P2, "@BotFather");
                                    if (t >= 0) {
                                        P2.setSpan(new q1((Object) uleVar2, (Runnable) zw2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    o41 I = v41Var.I(2131624012, M0, P2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new v41(dz0Var2.H, uleVar2).I(2131624012, fj6.M0(2131751658, null), fj6.a0(null, null, 2131751659, fj6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        k2d k2dVar3 = k2dVar;
                                        if (!TextUtils.isEmpty(faf.p(k2dVar3))) {
                                            r = "@" + faf.p(k2dVar3);
                                        } else {
                                            r = faf.r(k2dVar3);
                                        }
                                        new v41(dz0Var2.H, uleVar2).Q(2131624012, 36, nm.Q2(yle.u0(yle.pj, uleVar2), fj6.a0(null, null, 2131751653, r))).j();
                                    } else {
                                        nu8.v(dz0Var2.H, uleVar2, tL_error, false);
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
