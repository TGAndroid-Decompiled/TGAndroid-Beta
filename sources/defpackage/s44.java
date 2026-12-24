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
public final class s44 extends ai9 {
    public z24 F;
    public boolean G;
    public int H;
    public int I;
    public boolean L;
    public final n54 M;
    public final Context c;
    public final boolean d;
    public final u44 e;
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

    public s44(n54 n54Var, Context context, boolean z, int i) {
        u44 u44Var;
        this.M = n54Var;
        this.c = context;
        this.d = z;
        this.f = i;
        if (z) {
            u44Var = null;
        } else {
            u44Var = new u44(n54Var, context);
        }
        this.e = u44Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        boolean z4;
        n54 n54Var = this.M;
        r24 r24Var = n54Var.i0;
        HashMap hashMap = n54Var.m0;
        s44 s44Var = n54Var.o0;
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
                n54Var.p0.d(false);
            }
            if (tLObject instanceof TLRPC.messages_BotResults) {
                int size = arrayList.size();
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, messages_botresults);
                }
                if (!z3 && messages_botresults.cache_time != 0) {
                    en7.a0(n54Var.d1).z1(str3, messages_botresults);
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
                                s44Var.getClass();
                                g(i3 + size);
                                int i4 = this.I;
                                s44Var.getClass();
                                p(i4 + size + 1, i);
                            } else {
                                s44Var.getClass();
                                p(i3, i + 1);
                            }
                        } else {
                            if (size != 0) {
                                g(size);
                            }
                            s44Var.getClass();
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
                if (r24Var.getAdapter() != this) {
                    r24Var.setAdapter(this);
                }
                if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    n54Var.j0.g1(0, 0);
                    n54Var.D(2);
                }
            }
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        n54 n54Var = this.M;
        HashMap hashMap = n54Var.m0;
        r24 r24Var = n54Var.i0;
        t24 t24Var = n54Var.p0;
        int i = n54Var.d1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        u44 u44Var = this.e;
        if (u44Var != null) {
            u44Var.a(z2);
        }
        TLObject e2 = pk7.u1(i).e2(pk7.u1(i).r3);
        boolean z4 = e2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.G) {
                    this.G = true;
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    tLMethod_contacts_resolveUsername.username = pk7.u1(i).r3;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_resolveUsername, new tf(this, (byte) 24));
                }
                if (!z5) {
                    t24Var.d(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            t24Var.d(true);
        }
        this.n = (TLRPC.User) e2;
        final String q = ho4.q("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final s44 s44Var = s44.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = q;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        s44.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.E.clear();
            if (r24Var.getAdapter() != this) {
                r24Var.setAdapter(this);
            }
            f();
            n54Var.j0.g1(0, 0);
            n54Var.D(2);
        }
        if (z3 && hashMap.containsKey(q)) {
            E(str, str2, z, z2, true, q, (TLObject) hashMap.get(q));
        } else if (n54Var.l0.a.contains(q)) {
        } else {
            if (z3) {
                this.h = -1;
                en7.a0(i).N(q, requestDelegate);
                return;
            }
            TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
            if (str == null) {
                str = "";
            }
            tLMethod_messages_getInlineBotResults.query = str;
            tLMethod_messages_getInlineBotResults.bot = pk7.u1(i).s1(this.n);
            tLMethod_messages_getInlineBotResults.offset = str2;
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            this.h = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getInlineBotResults, requestDelegate);
        }
    }

    public final void G(String str, boolean z) {
        long j;
        n54 n54Var = this.M;
        r24 r24Var = n54Var.i0;
        int i = n54Var.d1;
        if (!this.d) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
                }
                this.h = 0;
            }
            this.w = false;
            u44 u44Var = this.e;
            if (u44Var != null) {
                u44Var.a(false);
            }
            z24 z24Var = this.F;
            if (z24Var != null) {
                bm.r(z24Var);
            }
            if (TextUtils.isEmpty(str)) {
                this.x = null;
                if (this.L) {
                    F("", "", true, true, true);
                    return;
                }
                int currentPosition = n54Var.q0.getCurrentPosition();
                if (currentPosition != n54Var.s0 && currentPosition != n54Var.t0) {
                    H((String) pk7.u1(i).A3.get(currentPosition - n54Var.u0));
                    return;
                }
                gi9 adapter = r24Var.getAdapter();
                s44 s44Var = n54Var.o0;
                if (adapter != s44Var) {
                    r24Var.setAdapter(s44Var);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (!TextUtils.isEmpty(lowerCase)) {
                z24 z24Var2 = new z24(this, str, (byte) 5);
                this.F = z24Var2;
                if (z) {
                    j = 300;
                } else {
                    j = 0;
                }
                bm.h3(z24Var2, j);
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
        n54 n54Var = this.M;
        r24 r24Var = n54Var.i0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.I = n54Var.j1.size();
            } else {
                t44 t44Var = n54Var.j0;
                if (r24Var.getMeasuredWidth() != 0) {
                    int measuredWidth = r24Var.getMeasuredWidth();
                    int i2 = t44Var.J;
                    int M = bm.M(100.0f);
                    this.I = 0;
                    int size = n54Var.j1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) n54Var.j1.get(i6);
                        jya A1 = ma4.A1(t44Var.D1(document, document.attributes));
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
    public final void t(cj9 cj9Var, int i) {
        if (cj9Var.f != 0) {
            return;
        }
        jz2 jz2Var = (jz2) cj9Var.a;
        int i2 = this.K;
        if (i2 >= 0 && i >= i2) {
            jz2Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.M.j1.get(i);
        jz2Var.getClass();
        jz2Var.d(0, "gif" + document, document);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            n54 n54Var = this.M;
            if (i != 1) {
                if (i != 2) {
                    oi9 oi9Var = new oi9(-1, -2);
                    view = this.e;
                    view.setLayoutParams(oi9Var);
                } else {
                    pfb pfbVar = new pfb(this.c, false, false, n54Var.a2, n54Var.i2);
                    pfbVar.a(0, wi6.M0(2131750790, null));
                    oi9 oi9Var2 = new oi9(-1, -2);
                    ((ViewGroup.MarginLayoutParams) oi9Var2).topMargin = bm.M(2.5f);
                    ((ViewGroup.MarginLayoutParams) oi9Var2).bottomMargin = bm.M(5.5f);
                    pfbVar.setLayoutParams(oi9Var2);
                    view = pfbVar;
                }
            } else {
                view = new View(n54Var.getContext());
                view.setLayoutParams(new oi9(-1, n54Var.c1));
            }
        } else {
            jz2 jz2Var = new jz2(this.c);
            jz2Var.setIsKeyboard(true);
            jz2Var.setCanPreviewGif(true);
            view = jz2Var;
        }
        return new cj9(view);
    }
}
