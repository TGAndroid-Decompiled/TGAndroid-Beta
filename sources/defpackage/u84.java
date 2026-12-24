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
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
public final class u84 extends to9 {
    public j34 I;
    public boolean J;
    public int K;
    public int L;
    public boolean O;
    public final p94 P;
    public final Context c;
    public final boolean d;
    public final w84 e;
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

    public u84(p94 p94Var, Context context, boolean z, int i) {
        w84 w84Var;
        this.P = p94Var;
        this.c = context;
        this.d = z;
        this.f = i;
        if (z) {
            w84Var = null;
        } else {
            w84Var = new w84(p94Var, context);
        }
        this.e = w84Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        boolean z4;
        p94 p94Var = this.P;
        u64 u64Var = p94Var.l0;
        HashMap hashMap = p94Var.p0;
        u84 u84Var = p94Var.r0;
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
                p94Var.s0.d(false);
            }
            if (tLObject instanceof TLRPC.messages_BotResults) {
                int size = arrayList.size();
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, messages_botresults);
                }
                if (!z3 && messages_botresults.cache_time != 0) {
                    et7.a0(p94Var.g1).z1(str3, messages_botresults);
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
                                u84Var.getClass();
                                g(i3 + size);
                                int i4 = this.L;
                                u84Var.getClass();
                                p(i4 + size + 1, i);
                            } else {
                                u84Var.getClass();
                                p(i3, i + 1);
                            }
                        } else {
                            if (size != 0) {
                                g(size);
                            }
                            u84Var.getClass();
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
                if (u64Var.getAdapter() != this) {
                    u64Var.setAdapter(this);
                }
                if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    p94Var.m0.g1(0, 0);
                    p94Var.D(2);
                }
            }
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        p94 p94Var = this.P;
        HashMap hashMap = p94Var.p0;
        u64 u64Var = p94Var.l0;
        w64 w64Var = p94Var.s0;
        int i = p94Var.g1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        w84 w84Var = this.e;
        if (w84Var != null) {
            w84Var.a(z2);
        }
        TLObject f2 = pq7.v1(i).f2(pq7.v1(i).u3);
        boolean z4 = f2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.J) {
                    this.J = true;
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    tLMethod_contacts_resolveUsername.username = pq7.v1(i).u3;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_resolveUsername, new ug(this, (byte) 24));
                }
                if (!z5) {
                    w64Var.d(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            w64Var.d(true);
        }
        this.n = (TLRPC.User) f2;
        final String n = yz6.n("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final u84 u84Var = u84.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = n;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        u84.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.H.clear();
            if (u64Var.getAdapter() != this) {
                u64Var.setAdapter(this);
            }
            f();
            p94Var.m0.g1(0, 0);
            p94Var.D(2);
        }
        if (z3 && hashMap.containsKey(n)) {
            E(str, str2, z, z2, true, n, (TLObject) hashMap.get(n));
        } else if (p94Var.o0.a.contains(n)) {
        } else {
            if (z3) {
                this.h = -1;
                et7.a0(i).N(n, requestDelegate);
                return;
            }
            TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
            if (str == null) {
                str = "";
            }
            tLMethod_messages_getInlineBotResults.query = str;
            tLMethod_messages_getInlineBotResults.bot = pq7.v1(i).t1(this.n);
            tLMethod_messages_getInlineBotResults.offset = str2;
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            this.h = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getInlineBotResults, requestDelegate);
        }
    }

    public final void G(String str, boolean z) {
        long j;
        p94 p94Var = this.P;
        u64 u64Var = p94Var.l0;
        int i = p94Var.g1;
        if (!this.d) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
                }
                this.h = 0;
            }
            this.w = false;
            w84 w84Var = this.e;
            if (w84Var != null) {
                w84Var.a(false);
            }
            j34 j34Var = this.I;
            if (j34Var != null) {
                cn.r(j34Var);
            }
            if (TextUtils.isEmpty(str)) {
                this.x = null;
                if (this.O) {
                    F("", "", true, true, true);
                    return;
                }
                int currentPosition = p94Var.t0.getCurrentPosition();
                if (currentPosition != p94Var.v0 && currentPosition != p94Var.w0) {
                    H((String) pq7.v1(i).D3.get(currentPosition - p94Var.x0));
                    return;
                }
                zo9 adapter = u64Var.getAdapter();
                u84 u84Var = p94Var.r0;
                if (adapter != u84Var) {
                    u64Var.setAdapter(u84Var);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (!TextUtils.isEmpty(lowerCase)) {
                j34 j34Var2 = new j34(this, str, (byte) 8);
                this.I = j34Var2;
                if (z) {
                    j = 300;
                } else {
                    j = 0;
                }
                cn.h3(j34Var2, j);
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
        p94 p94Var = this.P;
        u64 u64Var = p94Var.l0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.L = p94Var.m1.size();
            } else {
                v84 v84Var = p94Var.m0;
                if (u64Var.getMeasuredWidth() != 0) {
                    int measuredWidth = u64Var.getMeasuredWidth();
                    int i2 = v84Var.J;
                    int M = cn.M(100.0f);
                    this.L = 0;
                    int size = p94Var.m1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) p94Var.m1.get(i6);
                        c6b A1 = df4.A1(v84Var.D1(document, document.attributes));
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
    public final void t(vp9 vp9Var, int i) {
        if (vp9Var.f != 0) {
            return;
        }
        t13 t13Var = (t13) vp9Var.a;
        int i2 = this.N;
        if (i2 >= 0 && i >= i2) {
            t13Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.P.m1.get(i);
        t13Var.getClass();
        t13Var.d(0, "gif" + document, document);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            p94 p94Var = this.P;
            if (i != 1) {
                if (i != 2) {
                    hp9 hp9Var = new hp9(-1, -2);
                    view = this.e;
                    view.setLayoutParams(hp9Var);
                } else {
                    knb knbVar = new knb(this.c, false, false, p94Var.d2, p94Var.l2);
                    knbVar.a(0, xo6.M0(2131750757, null));
                    hp9 hp9Var2 = new hp9(-1, -2);
                    ((ViewGroup.MarginLayoutParams) hp9Var2).topMargin = cn.M(2.5f);
                    ((ViewGroup.MarginLayoutParams) hp9Var2).bottomMargin = cn.M(5.5f);
                    knbVar.setLayoutParams(hp9Var2);
                    view = knbVar;
                }
            } else {
                view = new View(p94Var.getContext());
                view.setLayoutParams(new hp9(-1, p94Var.f1));
            }
        } else {
            t13 t13Var = new t13(this.c);
            t13Var.setIsKeyboard(true);
            t13Var.setCanPreviewGif(true);
            view = t13Var;
        }
        return new vp9(view);
    }
}
