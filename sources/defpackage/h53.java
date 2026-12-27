package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class h53 implements Runnable {
    public final boolean[] H;
    public final qhe I;
    public final d01 J;
    public final f53 K;
    public final krd L;
    public final xod M;
    public final Context N;
    public final boolean[] a;
    public final int[] b;
    public final q04 c;
    public final TreeSet d;
    public final String[] e;
    public final g53 f;
    public final q04 h;
    public final int[] n;
    public final n27 r;
    public final z71 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public h53(boolean[] zArr, int[] iArr, q04 q04Var, TreeSet treeSet, String[] strArr, g53 g53Var, q04 q04Var2, int[] iArr2, n27 n27Var, z71 z71Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, qhe qheVar, d01 d01Var, f53 f53Var, krd krdVar, xod xodVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = q04Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = g53Var;
        this.h = q04Var2;
        this.n = iArr2;
        this.r = n27Var;
        this.s = z71Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.H = zArr2;
        this.I = qheVar;
        this.J = d01Var;
        this.K = f53Var;
        this.L = krdVar;
        this.M = xodVar;
        this.N = context;
    }

    @Override
    public final void run() {
        final q04 q04Var = this.h;
        p04 p04Var = q04Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final q04 q04Var2 = this.c;
                String charSequence = q04Var2.getText().toString();
                StringBuilder s = kl4.s(charSequence);
                String str = "bot";
                boolean a = k53.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                s.append((a || k53.c(charSequence, treeSet) != null) ? "" : "");
                String sb = s.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = p04Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    an.F3(i, q04Var, null);
                    return;
                }
                this.r.run();
                final z71 z71Var = this.s;
                z71Var.setLoading(true);
                z71Var.setEnabled(false);
                p04Var.setEnabled(false);
                q04Var2.d.setEnabled(false);
                final ?? tLMethod = new TLMethod();
                tLMethod.via_deeplink = this.w;
                tLMethod.username = strArr[0];
                tLMethod.name = trim;
                final int i2 = this.x;
                kq7 w1 = kq7.w1(i2);
                final TLRPC.User user = this.y;
                tLMethod.manager_id = w1.u1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                oc ocVar = new oc((byte) 0);
                final boolean[] zArr2 = this.H;
                final qhe qheVar = this.I;
                final d01 d01Var = this.J;
                final f53 f53Var = this.K;
                final krd krdVar = this.L;
                final xod xodVar = this.M;
                final Context context = this.N;
                iArr[0] = connectionsManager.sendRequestTyped(tLMethod, ocVar, new jhe() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            z71 z71Var2 = z71Var;
                            z71Var2.setLoading(false);
                            z71Var2.setEnabled(true);
                            q04Var.d.setEnabled(true);
                            q04Var2.d.setEnabled(true);
                            int i3 = i2;
                            d01 d01Var2 = d01Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                kq7.w1(i3).p4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                at7.b0(i3).r1(arrayList, null, false, false);
                                qheVar.a(user2);
                                d01Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = tLMethod.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                f53 f53Var2 = f53Var;
                                krd krdVar2 = krdVar;
                                CharSequence d = k53.d(i3, str2, treeSet2, str3, f53Var2, krdVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    z71Var2.setEnabled(false);
                                    xod xodVar2 = xodVar;
                                    xodVar2.setText(d);
                                    qsd.X(xodVar2.getTextView(), ord.k7, krdVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    an.F3(i4, xodVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    ft ftVar = kq7.w1(i3).r4;
                                    boolean p = mfe.h(i3).p();
                                    x51 x51Var = new x51(d01Var2.H, krdVar2);
                                    String M0 = qo6.M0(2131751658, null);
                                    if (p) {
                                        a0 = qo6.a0(null, null, 2131751661, Integer.valueOf(ftVar.e0.f()));
                                    } else {
                                        a0 = qo6.a0(null, null, 2131751660, Integer.valueOf(ftVar.e0.f()), Integer.valueOf(ftVar.d0.f()));
                                    }
                                    SpannableStringBuilder P2 = an.P2(a0, ord.u0(ord.pj, krdVar2), new qz0(d01Var2, (byte) 3));
                                    sz2 sz2Var = new sz2(d01Var2, context, (byte) 8);
                                    int t = an.t(P2, "@BotFather");
                                    if (t >= 0) {
                                        P2.setSpan(new q1((Object) krdVar2, (Runnable) sz2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    q51 I = x51Var.I(2131624012, M0, P2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new x51(d01Var2.H, krdVar2).I(2131624012, qo6.M0(2131751658, null), qo6.a0(null, null, 2131751659, qo6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(zfe.p(user3))) {
                                            r = "@" + zfe.p(user3);
                                        } else {
                                            r = zfe.r(user3);
                                        }
                                        new x51(d01Var2.H, krdVar2).Q(2131624012, 36, an.Q2(ord.u0(ord.pj, krdVar2), qo6.a0(null, null, 2131751653, r))).j();
                                    } else {
                                        g19.v(d01Var2.H, krdVar2, tL_error, false);
                                    }
                                }
                                an.x1(d01Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
