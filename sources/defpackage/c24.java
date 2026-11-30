package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c24 extends k99 {
    public ey3 F;
    public boolean G;
    public int H;
    public int I;
    public boolean L;
    public final x24 M;
    public final Context c;
    public final boolean d;
    public final e24 e;
    public final int f;
    public int h;
    public TLRPC.User n;
    public String r;
    public boolean s;
    public boolean w;
    public String x;
    public final ArrayList y = new ArrayList();
    public final HashMap E = new HashMap();
    public int J = -1;
    public int K = -1;

    public c24(x24 x24Var, Context context, boolean z, int i) {
        e24 e24Var;
        this.M = x24Var;
        this.c = context;
        this.d = z;
        this.f = i;
        if (z) {
            e24Var = null;
        } else {
            e24Var = new e24(x24Var, context);
        }
        this.e = e24Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        boolean z4;
        x24 x24Var = this.M;
        a04 a04Var = x24Var.i0;
        HashMap hashMap = x24Var.m0;
        c24 c24Var = x24Var.o0;
        if (str != null && str.equals(this.x)) {
            this.h = 0;
            if (z3 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
                F(str, str2, z, z2, false);
                return;
            }
            HashMap hashMap2 = this.E;
            boolean z5 = this.d;
            ArrayList arrayList = this.y;
            if (!z5 && TextUtils.isEmpty(str2)) {
                arrayList.clear();
                hashMap2.clear();
                x24Var.p0.d(false);
            }
            if (tLObject instanceof TLRPC.messages_BotResults) {
                int size = arrayList.size();
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, messages_botresults);
                }
                if (!z3 && messages_botresults.cache_time != 0) {
                    rg7.a0(x24Var.d1).w1(str3, messages_botresults);
                }
                this.r = messages_botresults.next_offset;
                int i = 0;
                for (int i2 = 0; i2 < messages_botresults.results.size(); i2++) {
                    TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i2);
                    if (!hashMap2.containsKey(botInlineResult.id)) {
                        botInlineResult.query_id = messages_botresults.query_id;
                        arrayList.add(botInlineResult);
                        hashMap2.put(botInlineResult.id, botInlineResult);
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
                            int i3 = this.I;
                            if (size != 0) {
                                c24Var.getClass();
                                g(i3 + size);
                                int i4 = this.I;
                                c24Var.getClass();
                                p(i4 + size + 1, i);
                            } else {
                                c24Var.getClass();
                                p(i3, i + 1);
                            }
                        } else {
                            if (size != 0) {
                                g(size);
                            }
                            c24Var.getClass();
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
                if (a04Var.getAdapter() != this) {
                    a04Var.setAdapter(this);
                }
                if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    x24Var.j0.g1(0, 0);
                    x24Var.D(2);
                }
            }
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        x24 x24Var = this.M;
        HashMap hashMap = x24Var.m0;
        a04 a04Var = x24Var.i0;
        c04 c04Var = x24Var.p0;
        int i = x24Var.d1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        e24 e24Var = this.e;
        if (e24Var != null) {
            e24Var.a(z2);
        }
        TLObject c2 = ce7.s1(i).c2(ce7.s1(i).p3);
        boolean z4 = c2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.G) {
                    this.G = true;
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = ce7.s1(i).p3;
                    ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new xe(this, (byte) 24));
                }
                if (!z5) {
                    c04Var.d(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            c04Var.d(true);
        }
        this.n = (TLRPC.User) c2;
        final String q = me4.q("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final c24 c24Var = c24.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = q;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        c24.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.E.clear();
            if (a04Var.getAdapter() != this) {
                a04Var.setAdapter(this);
            }
            f();
            x24Var.j0.g1(0, 0);
            x24Var.D(2);
        }
        if (z3 && hashMap.containsKey(q)) {
            E(str, str2, z, z2, true, q, (TLObject) hashMap.get(q));
        } else if (x24Var.l0.a.contains(q)) {
        } else {
            if (z3) {
                this.h = -1;
                rg7.a0(i).N(q, requestDelegate);
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str == null) {
                str = "";
            }
            tL_messages_getInlineBotResults.query = str;
            tL_messages_getInlineBotResults.bot = ce7.s1(i).q1(this.n);
            tL_messages_getInlineBotResults.offset = str2;
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            this.h = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, requestDelegate);
        }
    }

    public final void G(String str, boolean z) {
        long j;
        x24 x24Var = this.M;
        a04 a04Var = x24Var.i0;
        int i = x24Var.d1;
        if (!this.d) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
                }
                this.h = 0;
            }
            this.w = false;
            e24 e24Var = this.e;
            if (e24Var != null) {
                e24Var.a(false);
            }
            ey3 ey3Var = this.F;
            if (ey3Var != null) {
                gl.r(ey3Var);
            }
            if (TextUtils.isEmpty(str)) {
                this.x = null;
                if (this.L) {
                    F("", "", true, true, true);
                    return;
                }
                int currentPosition = x24Var.q0.getCurrentPosition();
                if (currentPosition != x24Var.s0 && currentPosition != x24Var.t0) {
                    H((String) ce7.s1(i).y3.get(currentPosition - x24Var.u0));
                    return;
                }
                r99 adapter = a04Var.getAdapter();
                c24 c24Var = x24Var.o0;
                if (adapter != c24Var) {
                    a04Var.setAdapter(c24Var);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (!TextUtils.isEmpty(lowerCase)) {
                ey3 ey3Var2 = new ey3(this, str, (byte) 7);
                this.F = ey3Var2;
                if (z) {
                    j = 300;
                } else {
                    j = 0;
                }
                gl.e3(ey3Var2, j);
            }
        }
    }

    public final void H(String str) {
        if (this.w && TextUtils.equals(this.x, str)) {
            this.M.j0.g1(0, 0);
        } else {
            F(str, "", true, true, true);
        }
    }

    public final void I() {
        this.J = -1;
        this.K = -1;
        this.H = 0;
        boolean z = this.d;
        if (z) {
            this.H = this.I;
        }
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            if (z && this.I > 0) {
                int i = this.H;
                this.H = i + 1;
                this.J = i;
            }
            int i2 = this.H;
            this.K = i2;
            this.H = arrayList.size() + i2;
        } else if (!z) {
            this.H++;
        }
    }

    @Override
    public final int b() {
        return this.H;
    }

    @Override
    public final int d(int i) {
        if (this.d) {
            if (i == this.J) {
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
        x24 x24Var = this.M;
        a04 a04Var = x24Var.i0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.I = x24Var.j1.size();
            } else {
                d24 d24Var = x24Var.j0;
                if (a04Var.getMeasuredWidth() != 0) {
                    int measuredWidth = a04Var.getMeasuredWidth();
                    int i2 = d24Var.J;
                    int M = gl.M(100.0f);
                    this.I = 0;
                    int size = x24Var.j1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) x24Var.j1.get(i6);
                        cpa A1 = z74.A1(d24Var.D1(document, document.attributes));
                        int min = Math.min(i2, (int) Math.floor((((A1.a / A1.b) * M) / measuredWidth) * i2));
                        if (i3 < min) {
                            this.I += i4;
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
                        this.I += i4;
                    }
                }
            }
        }
        I();
        super.f();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        if (na9Var.f != 0) {
            return;
        }
        ex2 ex2Var = (ex2) na9Var.a;
        int i2 = this.K;
        if (i2 >= 0 && i >= i2) {
            ex2Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.M.j1.get(i);
        ex2Var.getClass();
        ex2Var.d(0, "gif" + document, document);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            x24 x24Var = this.M;
            if (i != 1) {
                if (i != 2) {
                    z99 z99Var = new z99(-1, -2);
                    view = this.e;
                    view.setLayoutParams(z99Var);
                } else {
                    j6b j6bVar = new j6b(this.c, false, false, x24Var.a2, x24Var.j2);
                    j6bVar.a(0, sc6.M0(2131750791, null));
                    z99 z99Var2 = new z99(-1, -2);
                    ((ViewGroup.MarginLayoutParams) z99Var2).topMargin = gl.M(2.5f);
                    ((ViewGroup.MarginLayoutParams) z99Var2).bottomMargin = gl.M(5.5f);
                    j6bVar.setLayoutParams(z99Var2);
                    view = j6bVar;
                }
            } else {
                view = new View(x24Var.getContext());
                view.setLayoutParams(new z99(-1, x24Var.c1));
            }
        } else {
            ex2 ex2Var = new ex2(this.c);
            ex2Var.setIsKeyboard(true);
            ex2Var.setCanPreviewGif(true);
            view = ex2Var;
        }
        return new na9(view);
    }
}
