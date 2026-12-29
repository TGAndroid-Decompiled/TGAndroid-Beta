package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class cr2 implements zp2 {
    public final Context a;
    public final ule b;
    public final v41 c;
    public final int d;
    public final long e;
    public final bxb f;
    public br2 h;
    public ar2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public ze q;
    public int r;
    public final sp6 g = new sp6();
    public final ArrayList j = new ArrayList();

    public cr2(Context context, ule uleVar, v41 v41Var, int i, long j) {
        this.a = context;
        this.b = uleVar;
        this.c = v41Var;
        this.d = i;
        this.e = j;
        this.f = mk7.w1(i).O0(Long.valueOf(j));
        this.o = mk7.w1(i).d4.getLong(zt6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        vzb vzbVar;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(gj3.n(((vzb) arrayList.get(i)).peer))) {
                if (vzbVar.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(l8f l8fVar) {
        if (!this.m && !this.n && l8fVar.i3.M0() + 10 > l8fVar.j3.H.size()) {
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
                    vzb vzbVar = (vzb) arrayList2.get(i);
                    long n = gj3.n(vzbVar.peer);
                    if (!this.g.d(n)) {
                        k2d b2 = mk7.w1(this.d).b2(Long.valueOf(vzbVar.requested_by));
                        boolean z2 = !vzbVar.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = bq2.b;
                        v6f M = v6f.M(bq2.class);
                        M.H = new aq2(n, b2, z2);
                        M.I = this;
                        M.j = !z;
                        arrayList.add(M);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(v6f.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && qe2.y(27, this.f)) {
            this.m = true;
            mk7 w1 = mk7.w1(this.d);
            String str = this.k;
            zq2 zq2Var = new zq2(this, (byte) 1);
            ?? tLMethod = new TLMethod();
            tLMethod.community = w1.j1(this.e);
            tLMethod.offset = str;
            tLMethod.limit = 100;
            w1.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new fh7(w1, zq2Var, (byte) 2));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        mk7.w1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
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
                String M0 = fj6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder X2 = nm.X2(fj6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751527;
                }
                ze M = qk.M(this.a, this.b, M0, X2, fj6.M0(i2, null), new s9f(this, z, (byte) 13));
                M.show();
                if (!z && (textView = (TextView) M.d(-1)) != null) {
                    ane.X(textView, yle.k7, null);
                    return;
                }
                return;
            }
            ar2 ar2Var = this.i;
            if (ar2Var != null) {
                ar2Var.run();
            }
            this.i = null;
            ze zeVar = new ze(3, this.b, this.a);
            this.q = zeVar;
            zeVar.setOnCancelListener(new vt0(this, (byte) 8));
            this.q.r(500L);
            mk7 w1 = mk7.w1(this.d);
            zq2 zq2Var = new zq2(this, (byte) 0);
            ?? tLMethod = new TLMethod();
            long j = this.e;
            tLMethod.community = w1.j1(j);
            tLMethod.reject = !z;
            this.r = w1.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new b15(w1, j, zq2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        br2 br2Var = this.h;
        if (br2Var != null) {
            br2Var.O();
        }
        if (z) {
            i = 2131751803;
        } else {
            i = 2131751802;
        }
        int i3 = this.d;
        SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, i, gj3.r(i3, j)));
        ar2 ar2Var = this.i;
        if (ar2Var != null) {
            ar2Var.run();
        }
        this.i = new ar2(this, j, z, (byte) 0);
        ule uleVar = this.b;
        Context context = this.a;
        n41 n41Var = new n41(uleVar, context, false);
        TLObject f2 = mk7.w1(i3).f2(j);
        ie0 ie0Var = n41Var.a;
        if (f2 != null) {
            ie0Var.setCount(1);
            ie0Var.b(0, t9f.w0, f2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        ie0Var.setTranslationX(nm.M(7.0f));
        ie0Var.setScaleX(1.333f);
        ie0Var.setScaleY(1.333f);
        ie0Var.a(false);
        od6 od6Var = n41Var.b;
        od6Var.setSingleLine(false);
        od6Var.setMaxLines(2);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setText(X2);
        if (od6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = nm.M(74 - ((3 - i2) * 12));
            if (fj6.a0) {
                ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (fj6.a0) {
            ie0Var.setTranslationX(nm.M(32 - ((i2 - 1) * 12)));
        }
        m41 m41Var = new m41(uleVar, context, true, true);
        m41Var.e(fj6.M0(2131743300, null));
        m41Var.b = new tu(this, j, (byte) 11);
        m41Var.c = this.i;
        n41Var.setButton(m41Var);
        this.c.b(n41Var, 5000).j();
    }
}
