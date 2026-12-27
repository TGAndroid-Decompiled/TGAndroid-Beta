package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qt2 implements ns2 {
    public final Context a;
    public final krd b;
    public final x51 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public pt2 h;
    public ot2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public df q;
    public int r;
    public final fv6 g = new fv6();
    public final ArrayList j = new ArrayList();

    public qt2(Context context, krd krdVar, x51 x51Var, int i, long j) {
        this.a = context;
        this.b = krdVar;
        this.c = x51Var;
        this.d = i;
        this.e = j;
        this.f = kq7.w1(i).O0(Long.valueOf(j));
        this.o = kq7.w1(i).d4.getLong(qz6.m(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        i2c i2cVar;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(dm3.n(((i2c) arrayList.get(i)).peer))) {
                if (i2cVar.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(cee ceeVar) {
        if (!this.m && !this.n && ceeVar.i3.M0() + 10 > ceeVar.j3.H.size()) {
            d();
        }
    }

    public final void c(ArrayList arrayList) {
        boolean z;
        ArrayList arrayList2 = this.j;
        if (!arrayList2.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    i2c i2cVar = (i2c) arrayList2.get(i);
                    long n = dm3.n(i2cVar.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User b2 = kq7.w1(this.d).b2(Long.valueOf(i2cVar.requested_by));
                        boolean z2 = !i2cVar.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = ps2.b;
                        lce M = lce.M(ps2.class);
                        M.H = new os2(n, b2, z2);
                        M.I = this;
                        M.j = !z;
                        arrayList.add(M);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(lce.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && yg2.y(27, this.f)) {
            this.m = true;
            kq7 w1 = kq7.w1(this.d);
            String str = this.k;
            nt2 nt2Var = new nt2(this, (byte) 1);
            ?? tLMethod = new TLMethod();
            tLMethod.community = w1.j1(this.e);
            tLMethod.offset = str;
            tLMethod.limit = 100;
            w1.getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new en7(w1, nt2Var, (byte) 2));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        kq7.w1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        int i;
        String str;
        int i2;
        TextView textView;
        if (this.q == null && this.r == 0) {
            if (z2) {
                if (z) {
                    i = 2131751906;
                } else {
                    i = 2131751858;
                }
                String M0 = qo6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder X2 = an.X2(qo6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751527;
                }
                df M = dl.M(this.a, this.b, M0, X2, qo6.M0(i2, null), new lfe((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.d(-1)) != null) {
                    qsd.X(textView, ord.k7, null);
                    return;
                }
                return;
            }
            ot2 ot2Var = this.i;
            if (ot2Var != null) {
                ot2Var.run();
            }
            this.i = null;
            df dfVar = new df(3, this.b, this.a);
            this.q = dfVar;
            dfVar.setOnCancelListener(new tu0(this, (byte) 8));
            this.q.r(500L);
            kq7 w1 = kq7.w1(this.d);
            nt2 nt2Var = new nt2(this, (byte) 0);
            ?? tLMethod = new TLMethod();
            long j = this.e;
            tLMethod.community = w1.j1(j);
            tLMethod.reject = !z;
            this.r = w1.getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new b55(w1, j, nt2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        pt2 pt2Var = this.h;
        if (pt2Var != null) {
            pt2Var.T();
        }
        if (z) {
            i = 2131751803;
        } else {
            i = 2131751802;
        }
        int i3 = this.d;
        SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, i, dm3.r(i3, j)));
        ot2 ot2Var = this.i;
        if (ot2Var != null) {
            ot2Var.run();
        }
        this.i = new ot2(this, j, z, (byte) 0);
        krd krdVar = this.b;
        Context context = this.a;
        p51 p51Var = new p51(krdVar, context, false);
        TLObject f2 = kq7.w1(i3).f2(j);
        bf0 bf0Var = p51Var.a;
        if (f2 != null) {
            bf0Var.setCount(1);
            bf0Var.b(0, mfe.w0, f2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        bf0Var.setTranslationX(an.M(7.0f));
        bf0Var.setScaleX(1.333f);
        bf0Var.setScaleY(1.333f);
        bf0Var.a(false);
        pj6 pj6Var = p51Var.b;
        pj6Var.setSingleLine(false);
        pj6Var.setMaxLines(2);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setText(X2);
        if (pj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = an.M(74 - ((3 - i2) * 12));
            if (qo6.a0) {
                ((ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (qo6.a0) {
            bf0Var.setTranslationX(an.M(32 - ((i2 - 1) * 12)));
        }
        o51 o51Var = new o51(krdVar, context, true, true);
        o51Var.e(qo6.M0(2131743334, null));
        o51Var.b = new hv(this, j, (byte) 11);
        o51Var.c = this.i;
        p51Var.setButton(o51Var);
        this.c.b(p51Var, 5000).j();
    }
}
