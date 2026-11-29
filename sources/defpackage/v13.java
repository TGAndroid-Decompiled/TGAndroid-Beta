package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class v13 implements Runnable {
    public final boolean[] E;
    public final rfc F;
    public final my0 G;
    public final ze H;
    public final wqb I;
    public final job J;
    public final Context K;
    public final boolean[] a;
    public final int[] b;
    public final iv3 c;
    public final TreeSet d;
    public final String[] e;
    public final u13 f;
    public final iv3 h;
    public final int[] n;
    public final er6 r;
    public final c61 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public v13(boolean[] zArr, int[] iArr, iv3 iv3Var, TreeSet treeSet, String[] strArr, u13 u13Var, iv3 iv3Var2, int[] iArr2, er6 er6Var, c61 c61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, rfc rfcVar, my0 my0Var, ze zeVar, wqb wqbVar, job jobVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = iv3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = u13Var;
        this.h = iv3Var2;
        this.n = iArr2;
        this.r = er6Var;
        this.s = c61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = rfcVar;
        this.G = my0Var;
        this.H = zeVar;
        this.I = wqbVar;
        this.J = jobVar;
        this.K = context;
    }

    @Override
    public final void run() {
        final iv3 iv3Var = this.h;
        hv3 hv3Var = iv3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final iv3 iv3Var2 = this.c;
                String charSequence = iv3Var2.getText().toString();
                StringBuilder r = te4.r(charSequence);
                String str = "bot";
                boolean a = y13.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                r.append((a || y13.c(charSequence, treeSet) != null) ? "" : "");
                String sb = r.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = hv3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    hm.A3(i, iv3Var, null);
                    return;
                }
                this.r.run();
                final c61 c61Var = this.s;
                c61Var.setLoading(true);
                c61Var.setEnabled(false);
                hv3Var.setEnabled(false);
                iv3Var2.d.setEnabled(false);
                final TL_bots.createBot createbot = new TL_bots.createBot();
                createbot.via_deeplink = this.w;
                createbot.username = strArr[0];
                createbot.name = trim;
                final int i2 = this.x;
                ye7 t1 = ye7.t1(i2);
                final TLRPC.User user = this.y;
                createbot.manager_id = t1.r1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                lc lcVar = new lc((byte) 0);
                final boolean[] zArr2 = this.E;
                final rfc rfcVar = this.F;
                final my0 my0Var = this.G;
                final ze zeVar = this.H;
                final wqb wqbVar = this.I;
                final job jobVar = this.J;
                final Context context = this.K;
                iArr[0] = connectionsManager.sendRequestTyped(createbot, lcVar, new kfc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r2;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            c61 c61Var2 = c61Var;
                            c61Var2.setLoading(false);
                            c61Var2.setEnabled(true);
                            iv3Var.d.setEnabled(true);
                            iv3Var2.d.setEnabled(true);
                            int i3 = i2;
                            my0 my0Var2 = my0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                ye7.t1(i3).j4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                nh7.a0(i3).n1(arrayList, null, false, false);
                                rfcVar.a(user2);
                                my0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = createbot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                ze zeVar2 = zeVar;
                                wqb wqbVar2 = wqbVar;
                                CharSequence d = y13.d(i3, str2, treeSet2, str3, zeVar2, wqbVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    c61Var2.setEnabled(false);
                                    job jobVar2 = jobVar;
                                    jobVar2.setText(d);
                                    asb.X(jobVar2.getTextView(), brb.q7, wqbVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    hm.A3(i4, jobVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    gs gsVar = ye7.t1(i3).m4;
                                    boolean p = aec.h(i3).p();
                                    d41 d41Var = new d41(my0Var2.F, wqbVar2);
                                    String M0 = nd6.M0(2131751668, null);
                                    if (p) {
                                        a0 = nd6.a0(null, null, 2131751671, Integer.valueOf(gsVar.X.f()));
                                    } else {
                                        a0 = nd6.a0(null, null, 2131751670, Integer.valueOf(gsVar.X.f()), Integer.valueOf(gsVar.W.f()));
                                    }
                                    SpannableStringBuilder K2 = hm.K2(a0, brb.v0(brb.xj, wqbVar2), new zx0(my0Var2, (byte) 3));
                                    hw2 hw2Var = new hw2(my0Var2, context, (byte) 9);
                                    int t = hm.t(K2, "@BotFather");
                                    if (t >= 0) {
                                        K2.setSpan(new r1((Object) wqbVar2, (Runnable) hw2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    v31 I = d41Var.I(2131624012, M0, K2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new d41(my0Var2.F, wqbVar2).I(2131624012, nd6.M0(2131751668, null), nd6.a0(null, null, 2131751669, nd6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(nec.p(user3))) {
                                            r2 = "@" + nec.p(user3);
                                        } else {
                                            r2 = nec.r(user3);
                                        }
                                        new d41(my0Var2.F, wqbVar2).Q(2131624012, 36, hm.L2(brb.v0(brb.xj, wqbVar2), nd6.a0(null, null, 2131751663, r2))).j();
                                    } else {
                                        um8.u(my0Var2.F, wqbVar2, tL_error, false);
                                    }
                                }
                                hm.t1(my0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
