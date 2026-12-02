package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class m23 implements Runnable {
    public final boolean[] E;
    public final qic F;
    public final ky0 G;
    public final ge H;
    public final stb I;
    public final grb J;
    public final Context K;
    public final boolean[] a;
    public final int[] b;
    public final bw3 c;
    public final TreeSet d;
    public final String[] e;
    public final l23 f;
    public final bw3 h;
    public final int[] n;
    public final et6 r;
    public final a61 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public m23(boolean[] zArr, int[] iArr, bw3 bw3Var, TreeSet treeSet, String[] strArr, l23 l23Var, bw3 bw3Var2, int[] iArr2, et6 et6Var, a61 a61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, qic qicVar, ky0 ky0Var, ge geVar, stb stbVar, grb grbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = bw3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = l23Var;
        this.h = bw3Var2;
        this.n = iArr2;
        this.r = et6Var;
        this.s = a61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = qicVar;
        this.G = ky0Var;
        this.H = geVar;
        this.I = stbVar;
        this.J = grbVar;
        this.K = context;
    }

    @Override
    public final void run() {
        final bw3 bw3Var = this.h;
        aw3 aw3Var = bw3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final bw3 bw3Var2 = this.c;
                String charSequence = bw3Var2.getText().toString();
                StringBuilder r = jg4.r(charSequence);
                String str = "bot";
                boolean a = p23.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                r.append((a || p23.c(charSequence, treeSet) != null) ? "" : "");
                String sb = r.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = aw3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    ol.B3(i, bw3Var, null);
                    return;
                }
                this.r.run();
                final a61 a61Var = this.s;
                a61Var.setLoading(true);
                a61Var.setEnabled(false);
                aw3Var.setEnabled(false);
                bw3Var2.d.setEnabled(false);
                final TL_bots.createBot createbot = new TL_bots.createBot();
                createbot.via_deeplink = this.w;
                createbot.username = strArr[0];
                createbot.name = trim;
                final int i2 = this.x;
                zg7 s1 = zg7.s1(i2);
                final TLRPC.User user = this.y;
                createbot.manager_id = s1.q1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                pc pcVar = new pc((byte) 0);
                final boolean[] zArr2 = this.E;
                final qic qicVar = this.F;
                final ky0 ky0Var = this.G;
                final ge geVar = this.H;
                final stb stbVar = this.I;
                final grb grbVar = this.J;
                final Context context = this.K;
                iArr[0] = connectionsManager.sendRequestTyped(createbot, pcVar, new jic() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r2;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            a61 a61Var2 = a61Var;
                            a61Var2.setLoading(false);
                            a61Var2.setEnabled(true);
                            bw3Var.d.setEnabled(true);
                            bw3Var2.d.setEnabled(true);
                            int i3 = i2;
                            ky0 ky0Var2 = ky0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                zg7.s1(i3).h4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                pj7.a0(i3).n1(arrayList, null, false, false);
                                qicVar.a(user2);
                                ky0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = createbot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                ge geVar2 = geVar;
                                stb stbVar2 = stbVar;
                                CharSequence d = p23.d(i3, str2, treeSet2, str3, geVar2, stbVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    a61Var2.setEnabled(false);
                                    grb grbVar2 = grbVar;
                                    grbVar2.setText(d);
                                    vub.X(grbVar2.getTextView(), xtb.q7, stbVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    ol.B3(i4, grbVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    sr srVar = zg7.s1(i3).l4;
                                    boolean p = ygc.h(i3).p();
                                    b41 b41Var = new b41(ky0Var2.E, stbVar2);
                                    String M0 = pf6.M0(2131751692, null);
                                    if (p) {
                                        a0 = pf6.a0(null, null, 2131751695, Integer.valueOf(srVar.X.f()));
                                    } else {
                                        a0 = pf6.a0(null, null, 2131751694, Integer.valueOf(srVar.X.f()), Integer.valueOf(srVar.W.f()));
                                    }
                                    SpannableStringBuilder L2 = ol.L2(a0, xtb.v0(xtb.xj, stbVar2), new xx0(ky0Var2, (byte) 3));
                                    yw2 yw2Var = new yw2(ky0Var2, context, (byte) 7);
                                    int t = ol.t(L2, "@BotFather");
                                    if (t >= 0) {
                                        L2.setSpan(new r1((Object) stbVar2, (Runnable) yw2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    t31 I = b41Var.I(2131624012, M0, L2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new b41(ky0Var2.E, stbVar2).I(2131624012, pf6.M0(2131751692, null), pf6.a0(null, null, 2131751693, pf6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(mhc.p(user3))) {
                                            r2 = "@" + mhc.p(user3);
                                        } else {
                                            r2 = mhc.r(user3);
                                        }
                                        new b41(ky0Var2.E, stbVar2).Q(2131624012, 36, ol.M2(xtb.v0(xtb.xj, stbVar2), pf6.a0(null, null, 2131751687, r2))).j();
                                    } else {
                                        op8.u(ky0Var2.E, stbVar2, tL_error, false);
                                    }
                                }
                                ol.u1(ky0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
