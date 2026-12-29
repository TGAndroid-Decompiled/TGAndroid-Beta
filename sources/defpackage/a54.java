package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a54 extends bh9 {
    public c04 I;
    public boolean J;
    public int K;
    public int L;
    public boolean O;
    public final u54 P;
    public final Context c;
    public final boolean d;
    public final c54 e;
    public final int f;
    public int h;
    public k2d n;
    public String r;
    public boolean s;
    public boolean w;
    public String x;
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public int M = -1;
    public int N = -1;

    public a54(u54 u54Var, Context context, boolean z, int i) {
        c54 c54Var;
        this.P = u54Var;
        this.c = context;
        this.d = z;
        this.f = i;
        if (z) {
            c54Var = null;
        } else {
            c54Var = new c54(u54Var, context);
        }
        this.e = c54Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        boolean z4;
        u54 u54Var = this.P;
        k34 k34Var = u54Var.l0;
        HashMap hashMap = u54Var.p0;
        a54 a54Var = u54Var.r0;
        if (str != null && str.equals(this.x)) {
            this.h = 0;
            if (z3 && (!(tLObject instanceof edd) || ((edd) tLObject).results.isEmpty())) {
                F(str, str2, z, z2, false);
                return;
            }
            HashMap hashMap2 = this.H;
            boolean z5 = this.d;
            ArrayList arrayList = this.y;
            if (!z5 && TextUtils.isEmpty(str2)) {
                arrayList.clear();
                hashMap2.clear();
                u54Var.s0.d(false);
            }
            if (tLObject instanceof edd) {
                int size = arrayList.size();
                edd eddVar = (edd) tLObject;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, eddVar);
                }
                if (!z3 && eddVar.cache_time != 0) {
                    cn7.c0(u54Var.g1).B1(str3, eddVar);
                }
                this.r = eddVar.next_offset;
                int i = 0;
                for (int i2 = 0; i2 < eddVar.results.size(); i2++) {
                    ntb ntbVar = eddVar.results.get(i2);
                    if (!hashMap2.containsKey(ntbVar.id)) {
                        ntbVar.query_id = eddVar.query_id;
                        arrayList.add(ntbVar);
                        hashMap2.put(ntbVar.id, ntbVar);
                        i++;
                    }
                }
                if (size != arrayList.size() && !TextUtils.isEmpty(this.r)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.s = z4;
                if (i != 0) {
                    if (z2 && size == 0) {
                        f();
                    } else {
                        I();
                        if (z5) {
                            int i3 = this.L;
                            if (size != 0) {
                                a54Var.getClass();
                                g(i3 + size);
                                int i4 = this.L;
                                a54Var.getClass();
                                p(i4 + size + 1, i);
                            } else {
                                a54Var.getClass();
                                p(i3, i + 1);
                            }
                        } else {
                            if (size != 0) {
                                g(size);
                            }
                            a54Var.getClass();
                            p(size, i);
                        }
                    }
                } else if (arrayList.isEmpty()) {
                    f();
                }
            } else {
                f();
            }
            if (!z5) {
                if (k34Var.getAdapter() != this) {
                    k34Var.setAdapter(this);
                }
                if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    u54Var.m0.g1(0, 0);
                    u54Var.C(2);
                }
            }
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        u54 u54Var = this.P;
        HashMap hashMap = u54Var.p0;
        k34 k34Var = u54Var.l0;
        i34 i34Var = u54Var.s0;
        int i = u54Var.g1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        c54 c54Var = this.e;
        if (c54Var != null) {
            c54Var.c(z2);
        }
        TLObject g2 = mk7.w1(i).g2(mk7.w1(i).u3);
        boolean z4 = g2 instanceof k2d;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.J) {
                    this.J = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.username = mk7.w1(i).u3;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new fg(this, (byte) 24));
                }
                if (!z5) {
                    i34Var.d(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            i34Var.d(true);
        }
        this.n = (k2d) g2;
        final String p = zt6.p("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final a54 a54Var = a54.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = p;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        a54.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.H.clear();
            if (k34Var.getAdapter() != this) {
                k34Var.setAdapter(this);
            }
            f();
            u54Var.m0.g1(0, 0);
            u54Var.C(2);
        }
        if (z3 && hashMap.containsKey(p)) {
            E(str, str2, z, z2, true, p, (TLObject) hashMap.get(p));
        } else if (u54Var.o0.a.contains(p)) {
        } else {
            if (z3) {
                this.h = -1;
                cn7.c0(i).P(p, requestDelegate);
                return;
            }
            ?? tLMethod2 = new TLMethod();
            if (str == null) {
                str = "";
            }
            tLMethod2.query = str;
            tLMethod2.bot = mk7.w1(i).u1(this.n);
            tLMethod2.offset = str2;
            tLMethod2.peer = new TLObject();
            this.h = ConnectionsManager.getInstance(i).sendRequest(tLMethod2, requestDelegate);
        }
    }

    public final void G(String str, boolean z) {
        long j;
        u54 u54Var = this.P;
        k34 k34Var = u54Var.l0;
        int i = u54Var.g1;
        if (!this.d) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
                }
                this.h = 0;
            }
            this.w = false;
            c54 c54Var = this.e;
            if (c54Var != null) {
                c54Var.c(false);
            }
            c04 c04Var = this.I;
            if (c04Var != null) {
                nm.r(c04Var);
            }
            if (TextUtils.isEmpty(str)) {
                this.x = null;
                if (this.O) {
                    F("", "", true, true, true);
                    return;
                }
                int currentPosition = u54Var.t0.getCurrentPosition();
                if (currentPosition != u54Var.v0 && currentPosition != u54Var.w0) {
                    H((String) mk7.w1(i).D3.get(currentPosition - u54Var.x0));
                    return;
                }
                gh9 adapter = k34Var.getAdapter();
                a54 a54Var = u54Var.r0;
                if (adapter != a54Var) {
                    k34Var.setAdapter(a54Var);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (!TextUtils.isEmpty(lowerCase)) {
                c04 c04Var2 = new c04(this, str, (byte) 8);
                this.I = c04Var2;
                if (z) {
                    j = 300;
                } else {
                    j = 0;
                }
                nm.i3(c04Var2, j);
            }
        }
    }

    public final void H(String str) {
        if (this.w && TextUtils.equals(this.x, str)) {
            this.P.m0.g1(0, 0);
        } else {
            F(str, "", true, true, true);
        }
    }

    public final void I() {
        this.M = -1;
        this.N = -1;
        this.K = 0;
        boolean z = this.d;
        if (z) {
            this.K = this.L;
        }
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            if (z && this.L > 0) {
                int i = this.K;
                this.K = i + 1;
                this.M = i;
            }
            int i2 = this.K;
            this.N = i2;
            this.K = arrayList.size() + i2;
        } else if (!z) {
            this.K++;
        }
    }

    @Override
    public final int b() {
        return this.K;
    }

    @Override
    public final int d(int i) {
        if (this.d) {
            if (i == this.M) {
                return 2;
            }
            return 0;
        } else if (this.y.isEmpty()) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void f() {
        int i;
        u54 u54Var = this.P;
        k34 k34Var = u54Var.l0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.L = u54Var.m1.size();
            } else {
                b54 b54Var = u54Var.m0;
                if (k34Var.getMeasuredWidth() != 0) {
                    int measuredWidth = k34Var.getMeasuredWidth();
                    int i2 = b54Var.J;
                    int M = nm.M(100.0f);
                    this.L = 0;
                    int size = u54Var.m1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) u54Var.m1.get(i6);
                        owa A1 = ib4.A1(b54Var.D1(document, document.attributes));
                        int min = Math.min(i2, (int) Math.floor((((A1.a / A1.b) * M) / measuredWidth) * i2));
                        if (i3 < min) {
                            this.L += i4;
                            i5++;
                            if (i5 == i) {
                                break;
                            }
                            i3 = i2;
                            i4 = 0;
                        }
                        i4++;
                        i3 -= min;
                    }
                    if (i5 < i) {
                        this.L += i4;
                    }
                }
            }
        }
        I();
        super.f();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        if (ci9Var.f != 0) {
            return;
        }
        sy2 sy2Var = (sy2) ci9Var.a;
        int i2 = this.N;
        if (i2 >= 0 && i >= i2) {
            sy2Var.e((ntb) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.P.m1.get(i);
        sy2Var.getClass();
        sy2Var.d(0, "gif" + document, document);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            u54 u54Var = this.P;
            if (i != 1) {
                if (i != 2) {
                    oh9 oh9Var = new oh9(-1, -2);
                    view = this.e;
                    view.setLayoutParams(oh9Var);
                } else {
                    odb odbVar = new odb(this.c, false, false, u54Var.d2, u54Var.l2);
                    odbVar.a(0, fj6.M0(2131750757, null));
                    oh9 oh9Var2 = new oh9(-1, -2);
                    ((ViewGroup.MarginLayoutParams) oh9Var2).topMargin = nm.M(2.5f);
                    ((ViewGroup.MarginLayoutParams) oh9Var2).bottomMargin = nm.M(5.5f);
                    odbVar.setLayoutParams(oh9Var2);
                    view = odbVar;
                }
            } else {
                view = new View(u54Var.getContext());
                view.setLayoutParams(new oh9(-1, u54Var.f1));
            }
        } else {
            sy2 sy2Var = new sy2(this.c);
            sy2Var.setIsKeyboard(true);
            sy2Var.setCanPreviewGif(true);
            view = sy2Var;
        }
        return new ci9(view);
    }
}
