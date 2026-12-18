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
public final class n74 extends an9 {
    public s34 I;
    public boolean J;
    public int K;
    public int L;
    public boolean O;
    public final i84 P;
    public final Context c;
    public final boolean d;
    public final p74 e;
    public final int f;
    public int h;
    public TLRPC.User n;
    public String r;
    public boolean s;
    public boolean w;
    public String x;
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public int M = -1;
    public int N = -1;

    public n74(i84 i84Var, Context context, boolean z, int i) {
        p74 p74Var;
        this.P = i84Var;
        this.c = context;
        this.d = z;
        this.f = i;
        if (z) {
            p74Var = null;
        } else {
            p74Var = new p74(i84Var, context);
        }
        this.e = p74Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        boolean z4;
        i84 i84Var = this.P;
        n54 n54Var = i84Var.l0;
        HashMap hashMap = i84Var.p0;
        n74 n74Var = i84Var.r0;
        if (str != null && str.equals(this.x)) {
            this.h = 0;
            if (z3 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
                F(str, str2, z, z2, false);
                return;
            }
            HashMap hashMap2 = this.H;
            boolean z5 = this.d;
            ArrayList arrayList = this.y;
            if (!z5 && TextUtils.isEmpty(str2)) {
                arrayList.clear();
                hashMap2.clear();
                i84Var.s0.d(false);
            }
            if (tLObject instanceof TLRPC.messages_BotResults) {
                int size = arrayList.size();
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, messages_botresults);
                }
                if (!z3 && messages_botresults.cache_time != 0) {
                    sr7.a0(i84Var.g1).z1(str3, messages_botresults);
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
                            int i3 = this.L;
                            if (size != 0) {
                                n74Var.getClass();
                                g(i3 + size);
                                int i4 = this.L;
                                n74Var.getClass();
                                p(i4 + size + 1, i);
                            } else {
                                n74Var.getClass();
                                p(i3, i + 1);
                            }
                        } else {
                            if (size != 0) {
                                g(size);
                            }
                            n74Var.getClass();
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
                if (n54Var.getAdapter() != this) {
                    n54Var.setAdapter(this);
                }
                if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    i84Var.m0.g1(0, 0);
                    i84Var.C(2);
                }
            }
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        i84 i84Var = this.P;
        HashMap hashMap = i84Var.p0;
        n54 n54Var = i84Var.l0;
        p54 p54Var = i84Var.s0;
        int i = i84Var.g1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        p74 p74Var = this.e;
        if (p74Var != null) {
            p74Var.a(z2);
        }
        TLObject c2 = ep7.s1(i).c2(ep7.s1(i).u3);
        boolean z4 = c2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.J) {
                    this.J = true;
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = ep7.s1(i).u3;
                    ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new uf(this, (byte) 24));
                }
                if (!z5) {
                    p54Var.d(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            p54Var.d(true);
        }
        this.n = (TLRPC.User) c2;
        final String n = ny6.n("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final n74 n74Var = n74.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = n;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        n74.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.H.clear();
            if (n54Var.getAdapter() != this) {
                n54Var.setAdapter(this);
            }
            f();
            i84Var.m0.g1(0, 0);
            i84Var.C(2);
        }
        if (z3 && hashMap.containsKey(n)) {
            E(str, str2, z, z2, true, n, (TLObject) hashMap.get(n));
        } else if (i84Var.o0.a.contains(n)) {
        } else {
            if (z3) {
                this.h = -1;
                sr7.a0(i).N(n, requestDelegate);
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str == null) {
                str = "";
            }
            tL_messages_getInlineBotResults.query = str;
            tL_messages_getInlineBotResults.bot = ep7.s1(i).q1(this.n);
            tL_messages_getInlineBotResults.offset = str2;
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            this.h = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, requestDelegate);
        }
    }

    public final void G(String str, boolean z) {
        long j;
        i84 i84Var = this.P;
        n54 n54Var = i84Var.l0;
        int i = i84Var.g1;
        if (!this.d) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
                }
                this.h = 0;
            }
            this.w = false;
            p74 p74Var = this.e;
            if (p74Var != null) {
                p74Var.a(false);
            }
            s34 s34Var = this.I;
            if (s34Var != null) {
                cm.r(s34Var);
            }
            if (TextUtils.isEmpty(str)) {
                this.x = null;
                if (this.O) {
                    F("", "", true, true, true);
                    return;
                }
                int currentPosition = i84Var.t0.getCurrentPosition();
                if (currentPosition != i84Var.v0 && currentPosition != i84Var.w0) {
                    H((String) ep7.s1(i).D3.get(currentPosition - i84Var.x0));
                    return;
                }
                gn9 adapter = n54Var.getAdapter();
                n74 n74Var = i84Var.r0;
                if (adapter != n74Var) {
                    n54Var.setAdapter(n74Var);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (!TextUtils.isEmpty(lowerCase)) {
                s34 s34Var2 = new s34(this, str, (byte) 7);
                this.I = s34Var2;
                if (z) {
                    j = 300;
                } else {
                    j = 0;
                }
                cm.g3(s34Var2, j);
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
        i84 i84Var = this.P;
        n54 n54Var = i84Var.l0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.L = i84Var.m1.size();
            } else {
                o74 o74Var = i84Var.m0;
                if (n54Var.getMeasuredWidth() != 0) {
                    int measuredWidth = n54Var.getMeasuredWidth();
                    int i2 = o74Var.J;
                    int M = cm.M(100.0f);
                    this.L = 0;
                    int size = i84Var.m1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) i84Var.m1.get(i6);
                        g4b A1 = zd4.A1(o74Var.D1(document, document.attributes));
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
    public final void t(co9 co9Var, int i) {
        if (co9Var.f != 0) {
            return;
        }
        r03 r03Var = (r03) co9Var.a;
        int i2 = this.N;
        if (i2 >= 0 && i >= i2) {
            r03Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.P.m1.get(i);
        r03Var.getClass();
        r03Var.d(0, "gif" + document, document);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            i84 i84Var = this.P;
            if (i != 1) {
                if (i != 2) {
                    on9 on9Var = new on9(-1, -2);
                    view = this.e;
                    view.setLayoutParams(on9Var);
                } else {
                    mlb mlbVar = new mlb(this.c, false, false, i84Var.d2, i84Var.l2);
                    mlbVar.a(0, on6.M0(2131750793, null));
                    on9 on9Var2 = new on9(-1, -2);
                    ((ViewGroup.MarginLayoutParams) on9Var2).topMargin = cm.M(2.5f);
                    ((ViewGroup.MarginLayoutParams) on9Var2).bottomMargin = cm.M(5.5f);
                    mlbVar.setLayoutParams(on9Var2);
                    view = mlbVar;
                }
            } else {
                view = new View(i84Var.getContext());
                view.setLayoutParams(new on9(-1, i84Var.f1));
            }
        } else {
            r03 r03Var = new r03(this.c);
            r03Var.setIsKeyboard(true);
            r03Var.setCanPreviewGif(true);
            view = r03Var;
        }
        return new co9(view);
    }
}
