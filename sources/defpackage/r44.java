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
public final class r44 extends zf9 {
    public x24 F;
    public boolean G;
    public int H;
    public int I;
    public boolean L;
    public final m54 M;
    public final Context c;
    public final boolean d;
    public final t44 e;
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

    public r44(m54 m54Var, Context context, boolean z, int i) {
        t44 t44Var;
        this.M = m54Var;
        this.c = context;
        this.d = z;
        this.f = i;
        if (z) {
            t44Var = null;
        } else {
            t44Var = new t44(m54Var, context);
        }
        this.e = t44Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        boolean z4;
        m54 m54Var = this.M;
        p24 p24Var = m54Var.i0;
        HashMap hashMap = m54Var.m0;
        r44 r44Var = m54Var.o0;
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
                m54Var.p0.d(false);
            }
            if (tLObject instanceof TLRPC.messages_BotResults) {
                int size = arrayList.size();
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, messages_botresults);
                }
                if (!z3 && messages_botresults.cache_time != 0) {
                    wl7.a0(m54Var.d1).y1(str3, messages_botresults);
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
                                r44Var.getClass();
                                g(i3 + size);
                                int i4 = this.I;
                                r44Var.getClass();
                                p(i4 + size + 1, i);
                            } else {
                                r44Var.getClass();
                                p(i3, i + 1);
                            }
                        } else {
                            if (size != 0) {
                                g(size);
                            }
                            r44Var.getClass();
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
                if (p24Var.getAdapter() != this) {
                    p24Var.setAdapter(this);
                }
                if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    m54Var.j0.g1(0, 0);
                    m54Var.D(2);
                }
            }
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        m54 m54Var = this.M;
        HashMap hashMap = m54Var.m0;
        p24 p24Var = m54Var.i0;
        r24 r24Var = m54Var.p0;
        int i = m54Var.d1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        t44 t44Var = this.e;
        if (t44Var != null) {
            t44Var.a(z2);
        }
        TLObject c2 = ij7.s1(i).c2(ij7.s1(i).r3);
        boolean z4 = c2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.G) {
                    this.G = true;
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = ij7.s1(i).r3;
                    ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new tf(this, (byte) 24));
                }
                if (!z5) {
                    r24Var.d(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            r24Var.d(true);
        }
        this.n = (TLRPC.User) c2;
        final String q = go4.q("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final r44 r44Var = r44.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = q;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        r44.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.E.clear();
            if (p24Var.getAdapter() != this) {
                p24Var.setAdapter(this);
            }
            f();
            m54Var.j0.g1(0, 0);
            m54Var.D(2);
        }
        if (z3 && hashMap.containsKey(q)) {
            E(str, str2, z, z2, true, q, (TLObject) hashMap.get(q));
        } else if (m54Var.l0.a.contains(q)) {
        } else {
            if (z3) {
                this.h = -1;
                wl7.a0(i).N(q, requestDelegate);
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str == null) {
                str = "";
            }
            tL_messages_getInlineBotResults.query = str;
            tL_messages_getInlineBotResults.bot = ij7.s1(i).q1(this.n);
            tL_messages_getInlineBotResults.offset = str2;
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            this.h = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, requestDelegate);
        }
    }

    public final void G(String str, boolean z) {
        long j;
        m54 m54Var = this.M;
        p24 p24Var = m54Var.i0;
        int i = m54Var.d1;
        if (!this.d) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
                }
                this.h = 0;
            }
            this.w = false;
            t44 t44Var = this.e;
            if (t44Var != null) {
                t44Var.a(false);
            }
            x24 x24Var = this.F;
            if (x24Var != null) {
                bm.r(x24Var);
            }
            if (TextUtils.isEmpty(str)) {
                this.x = null;
                if (this.L) {
                    F("", "", true, true, true);
                    return;
                }
                int currentPosition = m54Var.q0.getCurrentPosition();
                if (currentPosition != m54Var.s0 && currentPosition != m54Var.t0) {
                    H((String) ij7.s1(i).A3.get(currentPosition - m54Var.u0));
                    return;
                }
                fg9 adapter = p24Var.getAdapter();
                r44 r44Var = m54Var.o0;
                if (adapter != r44Var) {
                    p24Var.setAdapter(r44Var);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (!TextUtils.isEmpty(lowerCase)) {
                x24 x24Var2 = new x24(this, str, (byte) 5);
                this.F = x24Var2;
                if (z) {
                    j = 300;
                } else {
                    j = 0;
                }
                bm.g3(x24Var2, j);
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
        m54 m54Var = this.M;
        p24 p24Var = m54Var.i0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.I = m54Var.j1.size();
            } else {
                s44 s44Var = m54Var.j0;
                if (p24Var.getMeasuredWidth() != 0) {
                    int measuredWidth = p24Var.getMeasuredWidth();
                    int i2 = s44Var.J;
                    int M = bm.M(100.0f);
                    this.I = 0;
                    int size = m54Var.j1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) m54Var.j1.get(i6);
                        ewa A1 = ma4.A1(s44Var.D1(document, document.attributes));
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
    public final void t(bh9 bh9Var, int i) {
        if (bh9Var.f != 0) {
            return;
        }
        mz2 mz2Var = (mz2) bh9Var.a;
        int i2 = this.K;
        if (i2 >= 0 && i >= i2) {
            mz2Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.M.j1.get(i);
        mz2Var.getClass();
        mz2Var.d(0, "gif" + document, document);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            m54 m54Var = this.M;
            if (i != 1) {
                if (i != 2) {
                    ng9 ng9Var = new ng9(-1, -2);
                    view = this.e;
                    view.setLayoutParams(ng9Var);
                } else {
                    odb odbVar = new odb(this.c, false, false, m54Var.a2, m54Var.j2);
                    odbVar.a(0, fi6.M0(2131750793, null));
                    ng9 ng9Var2 = new ng9(-1, -2);
                    ((ViewGroup.MarginLayoutParams) ng9Var2).topMargin = bm.M(2.5f);
                    ((ViewGroup.MarginLayoutParams) ng9Var2).bottomMargin = bm.M(5.5f);
                    odbVar.setLayoutParams(ng9Var2);
                    view = odbVar;
                }
            } else {
                view = new View(m54Var.getContext());
                view.setLayoutParams(new ng9(-1, m54Var.c1));
            }
        } else {
            mz2 mz2Var = new mz2(this.c);
            mz2Var.setIsKeyboard(true);
            mz2Var.setCanPreviewGif(true);
            view = mz2Var;
        }
        return new bh9(view);
    }
}
