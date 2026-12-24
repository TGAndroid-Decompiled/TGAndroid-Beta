package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_createBot;
public final class p53 implements Runnable {
    public final boolean[] H;
    public final kyc I;
    public final i01 J;
    public final n53 K;
    public final h8c L;
    public final s5c M;
    public final Context N;
    public final boolean[] a;
    public final int[] b;
    public final v04 c;
    public final TreeSet d;
    public final String[] e;
    public final o53 f;
    public final v04 h;
    public final int[] n;
    public final u27 r;
    public final f81 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public p53(boolean[] zArr, int[] iArr, v04 v04Var, TreeSet treeSet, String[] strArr, o53 o53Var, v04 v04Var2, int[] iArr2, u27 u27Var, f81 f81Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, kyc kycVar, i01 i01Var, n53 n53Var, h8c h8cVar, s5c s5cVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = v04Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = o53Var;
        this.h = v04Var2;
        this.n = iArr2;
        this.r = u27Var;
        this.s = f81Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.H = zArr2;
        this.I = kycVar;
        this.J = i01Var;
        this.K = n53Var;
        this.L = h8cVar;
        this.M = s5cVar;
        this.N = context;
    }

    @Override
    public final void run() {
        final v04 v04Var = this.h;
        u04 u04Var = v04Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final v04 v04Var2 = this.c;
                String charSequence = v04Var2.getText().toString();
                StringBuilder s = rl4.s(charSequence);
                String str = "bot";
                boolean a = s53.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                s.append((a || s53.c(charSequence, treeSet) != null) ? "" : "");
                String sb = s.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = u04Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    cn.E3(i, v04Var, null);
                    return;
                }
                this.r.run();
                final f81 f81Var = this.s;
                f81Var.setLoading(true);
                f81Var.setEnabled(false);
                u04Var.setEnabled(false);
                v04Var2.d.setEnabled(false);
                final TLMethod_bots_createBot tLMethod_bots_createBot = new TLMethod_bots_createBot();
                tLMethod_bots_createBot.via_deeplink = this.w;
                tLMethod_bots_createBot.username = strArr[0];
                tLMethod_bots_createBot.name = trim;
                final int i2 = this.x;
                pq7 v1 = pq7.v1(i2);
                final TLRPC.User user = this.y;
                tLMethod_bots_createBot.manager_id = v1.t1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                oc ocVar = new oc((byte) 0);
                final boolean[] zArr2 = this.H;
                final kyc kycVar = this.I;
                final i01 i01Var = this.J;
                final n53 n53Var = this.K;
                final h8c h8cVar = this.L;
                final s5c s5cVar = this.M;
                final Context context = this.N;
                iArr[0] = connectionsManager.sendRequestTyped(tLMethod_bots_createBot, ocVar, new dyc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            f81 f81Var2 = f81Var;
                            f81Var2.setLoading(false);
                            f81Var2.setEnabled(true);
                            v04Var.d.setEnabled(true);
                            v04Var2.d.setEnabled(true);
                            int i3 = i2;
                            i01 i01Var2 = i01Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                pq7.v1(i3).n4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                et7.a0(i3).q1(arrayList, null, false, false);
                                kycVar.a(user2);
                                i01Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = tLMethod_bots_createBot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                n53 n53Var2 = n53Var;
                                h8c h8cVar2 = h8cVar;
                                CharSequence d = s53.d(i3, str2, treeSet2, str3, n53Var2, h8cVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    f81Var2.setEnabled(false);
                                    s5c s5cVar2 = s5cVar;
                                    s5cVar2.setText(d);
                                    n9c.X(s5cVar2.getTextView(), l8c.k7, h8cVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    cn.E3(i4, s5cVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    ht htVar = pq7.v1(i3).r4;
                                    boolean p = hwc.h(i3).p();
                                    d61 d61Var = new d61(i01Var2.H, h8cVar2);
                                    String M0 = xo6.M0(2131751658, null);
                                    if (p) {
                                        a0 = xo6.a0(null, null, 2131751661, Integer.valueOf(htVar.e0.f()));
                                    } else {
                                        a0 = xo6.a0(null, null, 2131751660, Integer.valueOf(htVar.e0.f()), Integer.valueOf(htVar.d0.f()));
                                    }
                                    SpannableStringBuilder O2 = cn.O2(a0, l8c.u0(l8c.pj, h8cVar2), new vz0(i01Var2, (byte) 3));
                                    a03 a03Var = new a03(i01Var2, context, (byte) 8);
                                    int t = cn.t(O2, "@BotFather");
                                    if (t >= 0) {
                                        O2.setSpan(new q1((Object) h8cVar2, (Runnable) a03Var, (byte) 6), t, t + 10, 33);
                                    }
                                    w51 I = d61Var.I(2131624012, M0, O2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new d61(i01Var2.H, h8cVar2).I(2131624012, xo6.M0(2131751658, null), xo6.a0(null, null, 2131751659, xo6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(uwc.p(user3))) {
                                            r = "@" + uwc.p(user3);
                                        } else {
                                            r = uwc.r(user3);
                                        }
                                        new d61(i01Var2.H, h8cVar2).Q(2131624012, 36, cn.P2(l8c.u0(l8c.pj, h8cVar2), xo6.a0(null, null, 2131751653, r))).j();
                                    } else {
                                        j19.v(i01Var2.H, h8cVar2, tL_error, false);
                                    }
                                }
                                cn.x1(i01Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
