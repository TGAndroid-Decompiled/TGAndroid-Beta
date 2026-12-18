package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class n43 implements Runnable {
    public final boolean[] H;
    public final yvc I;
    public final jz0 J;
    public final k43 K;
    public final f6c L;
    public final r3c M;
    public final Context N;
    public final boolean[] a;
    public final int[] b;
    public final nz3 c;
    public final TreeSet d;
    public final String[] e;
    public final m43 f;
    public final nz3 h;
    public final int[] n;
    public final i17 r;
    public final f71 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public n43(boolean[] zArr, int[] iArr, nz3 nz3Var, TreeSet treeSet, String[] strArr, m43 m43Var, nz3 nz3Var2, int[] iArr2, i17 i17Var, f71 f71Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, yvc yvcVar, jz0 jz0Var, k43 k43Var, f6c f6cVar, r3c r3cVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = nz3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = m43Var;
        this.h = nz3Var2;
        this.n = iArr2;
        this.r = i17Var;
        this.s = f71Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.H = zArr2;
        this.I = yvcVar;
        this.J = jz0Var;
        this.K = k43Var;
        this.L = f6cVar;
        this.M = r3cVar;
        this.N = context;
    }

    @Override
    public final void run() {
        final nz3 nz3Var = this.h;
        mz3 mz3Var = nz3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final nz3 nz3Var2 = this.c;
                String charSequence = nz3Var2.getText().toString();
                StringBuilder s = nk4.s(charSequence);
                String str = "bot";
                boolean a = q43.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                s.append((a || q43.c(charSequence, treeSet) != null) ? "" : "");
                String sb = s.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = mz3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    cm.D3(i, nz3Var, null);
                    return;
                }
                this.r.run();
                final f71 f71Var = this.s;
                f71Var.setLoading(true);
                f71Var.setEnabled(false);
                mz3Var.setEnabled(false);
                nz3Var2.d.setEnabled(false);
                final TL_bots.createBot createbot = new TL_bots.createBot();
                createbot.via_deeplink = this.w;
                createbot.username = strArr[0];
                createbot.name = trim;
                final int i2 = this.x;
                ep7 s1 = ep7.s1(i2);
                final TLRPC.User user = this.y;
                createbot.manager_id = s1.q1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                tc tcVar = new tc((byte) 0);
                final boolean[] zArr2 = this.H;
                final yvc yvcVar = this.I;
                final jz0 jz0Var = this.J;
                final k43 k43Var = this.K;
                final f6c f6cVar = this.L;
                final r3c r3cVar = this.M;
                final Context context = this.N;
                iArr[0] = connectionsManager.sendRequestTyped(createbot, tcVar, new rvc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            f71 f71Var2 = f71Var;
                            f71Var2.setLoading(false);
                            f71Var2.setEnabled(true);
                            nz3Var.d.setEnabled(true);
                            nz3Var2.d.setEnabled(true);
                            int i3 = i2;
                            jz0 jz0Var2 = jz0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                ep7.s1(i3).j4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                sr7.a0(i3).q1(arrayList, null, false, false);
                                yvcVar.a(user2);
                                jz0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = createbot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                k43 k43Var2 = k43Var;
                                f6c f6cVar2 = f6cVar;
                                CharSequence d = q43.d(i3, str2, treeSet2, str3, k43Var2, f6cVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    f71Var2.setEnabled(false);
                                    r3c r3cVar2 = r3cVar;
                                    r3cVar2.setText(d);
                                    m7c.X(r3cVar2.getTextView(), j6c.k7, f6cVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    cm.D3(i4, r3cVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    hs hsVar = ep7.s1(i3).q4;
                                    boolean p = ztc.h(i3).p();
                                    d51 d51Var = new d51(jz0Var2.H, f6cVar2);
                                    String M0 = on6.M0(2131751694, null);
                                    if (p) {
                                        a0 = on6.a0(null, null, 2131751697, Integer.valueOf(hsVar.a0.f()));
                                    } else {
                                        a0 = on6.a0(null, null, 2131751696, Integer.valueOf(hsVar.a0.f()), Integer.valueOf(hsVar.Z.f()));
                                    }
                                    SpannableStringBuilder N2 = cm.N2(a0, j6c.u0(j6c.pj, f6cVar2), new wy0(jz0Var2, (byte) 3));
                                    xy2 xy2Var = new xy2(jz0Var2, context, (byte) 7);
                                    int t = cm.t(N2, "@BotFather");
                                    if (t >= 0) {
                                        N2.setSpan(new q1((Object) f6cVar2, (Runnable) xy2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    w41 I = d51Var.I(2131624012, M0, N2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new d51(jz0Var2.H, f6cVar2).I(2131624012, on6.M0(2131751694, null), on6.a0(null, null, 2131751695, on6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(muc.p(user3))) {
                                            r = "@" + muc.p(user3);
                                        } else {
                                            r = muc.r(user3);
                                        }
                                        new d51(jz0Var2.H, f6cVar2).Q(2131624012, 36, cm.O2(j6c.u0(j6c.pj, f6cVar2), on6.a0(null, null, 2131751689, r))).j();
                                    } else {
                                        wz8.v(jz0Var2.H, f6cVar2, tL_error, false);
                                    }
                                }
                                cm.w1(jz0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
