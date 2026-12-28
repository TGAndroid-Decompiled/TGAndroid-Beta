package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class sa5 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final n95 d;
    public final n95 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final qa5 l = new Runnable(this) {
        public final sa5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final sa5 sa5Var = this.b;
            switch (b) {
                case 0:
                    int i = sa5Var.a;
                    if (sa5Var.f) {
                        StringBuilder m = emb.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(sa5Var.b);
                        m.append(" no answer in 45000 ms");
                        tg4.b(m.toString());
                        sa5Var.g++;
                        if (sa5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(sa5Var.i, true);
                            sa5Var.i = -1;
                        }
                        sa5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = sa5Var.a;
                    if (sa5Var.f && sa5Var.k < 0) {
                        final int i3 = sa5Var.j + 1;
                        sa5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(sa5Var.b) + "&include_actions=false";
                        sa5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                vxb vxbVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                sa5 sa5Var2 = sa5Var;
                                switch (b2) {
                                    case 0:
                                        ljd ljdVar = (ljd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (sa5Var2.f && sa5Var2.g == i4) {
                                            sa5Var2.i = -1;
                                            nm.r(sa5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(sa5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(sa5Var2.b);
                                            sb.append(" transactions=");
                                            if (ljdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(ljdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            tg4.b(sb.toString());
                                            if (tL_error == null && ljdVar != null) {
                                                n95 n95Var = sa5Var2.d;
                                                c cVar = n95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = n95Var.b;
                                                int i5 = cVar.a;
                                                c.q(ljdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gj7.w1(i5).q4(ljdVar.users, false);
                                                    gj7.w1(i5).j4(ljdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    sa5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (sa5Var2.f && sa5Var2.g == i4) {
                                                sa5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        zhd zhdVar = (zhd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = sa5Var2.b;
                                        if (sa5Var2.f && sa5Var2.j == i4) {
                                            sa5Var2.k = -1;
                                            if (zhdVar != null && (vxbVar = zhdVar.response) != null) {
                                                try {
                                                    z = sa5Var2.a(twh.c(vxbVar.data));
                                                } catch (Exception e) {
                                                    tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tg4.b(p.toString());
                                            }
                                            if (z) {
                                                sa5Var2.c();
                                                return;
                                            }
                                            qa5 qa5Var = sa5Var2.m;
                                            if (sa5Var2.f) {
                                                nm.r(qa5Var);
                                                nm.i3(qa5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, gj7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (sa5Var.f) {
                        final int i4 = sa5Var.g + 1;
                        sa5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(sa5Var.b);
                        nm.i3(sa5Var.l, 45000L);
                        sa5Var.i = ConnectionsManager.getInstance(sa5Var.a).sendRequestTyped(tLMethod2, new lc((byte) 0), new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                vxb vxbVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                sa5 sa5Var2 = sa5Var;
                                switch (b2) {
                                    case 0:
                                        ljd ljdVar = (ljd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (sa5Var2.f && sa5Var2.g == i42) {
                                            sa5Var2.i = -1;
                                            nm.r(sa5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(sa5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(sa5Var2.b);
                                            sb.append(" transactions=");
                                            if (ljdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(ljdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            tg4.b(sb.toString());
                                            if (tL_error == null && ljdVar != null) {
                                                n95 n95Var = sa5Var2.d;
                                                c cVar = n95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = n95Var.b;
                                                int i5 = cVar.a;
                                                c.q(ljdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gj7.w1(i5).q4(ljdVar.users, false);
                                                    gj7.w1(i5).j4(ljdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    sa5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (sa5Var2.f && sa5Var2.g == i42) {
                                                sa5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        zhd zhdVar = (zhd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = sa5Var2.b;
                                        if (sa5Var2.f && sa5Var2.j == i42) {
                                            sa5Var2.k = -1;
                                            if (zhdVar != null && (vxbVar = zhdVar.response) != null) {
                                                try {
                                                    z = sa5Var2.a(twh.c(vxbVar.data));
                                                } catch (Exception e) {
                                                    tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tg4.b(p.toString());
                                            }
                                            if (z) {
                                                sa5Var2.c();
                                                return;
                                            }
                                            qa5 qa5Var = sa5Var2.m;
                                            if (sa5Var2.f) {
                                                nm.r(qa5Var);
                                                nm.i3(qa5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
            }
        }
    };
    public final qa5 m = new Runnable(this) {
        public final sa5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final sa5 sa5Var = this.b;
            switch (b) {
                case 0:
                    int i = sa5Var.a;
                    if (sa5Var.f) {
                        StringBuilder m = emb.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(sa5Var.b);
                        m.append(" no answer in 45000 ms");
                        tg4.b(m.toString());
                        sa5Var.g++;
                        if (sa5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(sa5Var.i, true);
                            sa5Var.i = -1;
                        }
                        sa5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = sa5Var.a;
                    if (sa5Var.f && sa5Var.k < 0) {
                        final int i3 = sa5Var.j + 1;
                        sa5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(sa5Var.b) + "&include_actions=false";
                        sa5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                vxb vxbVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                sa5 sa5Var2 = sa5Var;
                                switch (b2) {
                                    case 0:
                                        ljd ljdVar = (ljd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (sa5Var2.f && sa5Var2.g == i42) {
                                            sa5Var2.i = -1;
                                            nm.r(sa5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(sa5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(sa5Var2.b);
                                            sb.append(" transactions=");
                                            if (ljdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(ljdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            tg4.b(sb.toString());
                                            if (tL_error == null && ljdVar != null) {
                                                n95 n95Var = sa5Var2.d;
                                                c cVar = n95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = n95Var.b;
                                                int i5 = cVar.a;
                                                c.q(ljdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gj7.w1(i5).q4(ljdVar.users, false);
                                                    gj7.w1(i5).j4(ljdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    sa5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (sa5Var2.f && sa5Var2.g == i42) {
                                                sa5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        zhd zhdVar = (zhd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = sa5Var2.b;
                                        if (sa5Var2.f && sa5Var2.j == i42) {
                                            sa5Var2.k = -1;
                                            if (zhdVar != null && (vxbVar = zhdVar.response) != null) {
                                                try {
                                                    z = sa5Var2.a(twh.c(vxbVar.data));
                                                } catch (Exception e) {
                                                    tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tg4.b(p.toString());
                                            }
                                            if (z) {
                                                sa5Var2.c();
                                                return;
                                            }
                                            qa5 qa5Var = sa5Var2.m;
                                            if (sa5Var2.f) {
                                                nm.r(qa5Var);
                                                nm.i3(qa5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, gj7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (sa5Var.f) {
                        final int i4 = sa5Var.g + 1;
                        sa5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(sa5Var.b);
                        nm.i3(sa5Var.l, 45000L);
                        sa5Var.i = ConnectionsManager.getInstance(sa5Var.a).sendRequestTyped(tLMethod2, new lc((byte) 0), new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                vxb vxbVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                sa5 sa5Var2 = sa5Var;
                                switch (b2) {
                                    case 0:
                                        ljd ljdVar = (ljd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (sa5Var2.f && sa5Var2.g == i42) {
                                            sa5Var2.i = -1;
                                            nm.r(sa5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(sa5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(sa5Var2.b);
                                            sb.append(" transactions=");
                                            if (ljdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(ljdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            tg4.b(sb.toString());
                                            if (tL_error == null && ljdVar != null) {
                                                n95 n95Var = sa5Var2.d;
                                                c cVar = n95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = n95Var.b;
                                                int i5 = cVar.a;
                                                c.q(ljdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gj7.w1(i5).q4(ljdVar.users, false);
                                                    gj7.w1(i5).j4(ljdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    sa5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (sa5Var2.f && sa5Var2.g == i42) {
                                                sa5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        zhd zhdVar = (zhd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = sa5Var2.b;
                                        if (sa5Var2.f && sa5Var2.j == i42) {
                                            sa5Var2.k = -1;
                                            if (zhdVar != null && (vxbVar = zhdVar.response) != null) {
                                                try {
                                                    z = sa5Var2.a(twh.c(vxbVar.data));
                                                } catch (Exception e) {
                                                    tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tg4.b(p.toString());
                                            }
                                            if (z) {
                                                sa5Var2.c();
                                                return;
                                            }
                                            qa5 qa5Var = sa5Var2.m;
                                            if (sa5Var2.f) {
                                                nm.r(qa5Var);
                                                nm.i3(qa5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
            }
        }
    };
    public final qa5 n = new Runnable(this) {
        public final sa5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final sa5 sa5Var = this.b;
            switch (b) {
                case 0:
                    int i = sa5Var.a;
                    if (sa5Var.f) {
                        StringBuilder m = emb.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(sa5Var.b);
                        m.append(" no answer in 45000 ms");
                        tg4.b(m.toString());
                        sa5Var.g++;
                        if (sa5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(sa5Var.i, true);
                            sa5Var.i = -1;
                        }
                        sa5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = sa5Var.a;
                    if (sa5Var.f && sa5Var.k < 0) {
                        final int i3 = sa5Var.j + 1;
                        sa5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(sa5Var.b) + "&include_actions=false";
                        sa5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                vxb vxbVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                sa5 sa5Var2 = sa5Var;
                                switch (b2) {
                                    case 0:
                                        ljd ljdVar = (ljd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (sa5Var2.f && sa5Var2.g == i42) {
                                            sa5Var2.i = -1;
                                            nm.r(sa5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(sa5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(sa5Var2.b);
                                            sb.append(" transactions=");
                                            if (ljdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(ljdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            tg4.b(sb.toString());
                                            if (tL_error == null && ljdVar != null) {
                                                n95 n95Var = sa5Var2.d;
                                                c cVar = n95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = n95Var.b;
                                                int i5 = cVar.a;
                                                c.q(ljdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gj7.w1(i5).q4(ljdVar.users, false);
                                                    gj7.w1(i5).j4(ljdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    sa5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (sa5Var2.f && sa5Var2.g == i42) {
                                                sa5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        zhd zhdVar = (zhd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = sa5Var2.b;
                                        if (sa5Var2.f && sa5Var2.j == i42) {
                                            sa5Var2.k = -1;
                                            if (zhdVar != null && (vxbVar = zhdVar.response) != null) {
                                                try {
                                                    z = sa5Var2.a(twh.c(vxbVar.data));
                                                } catch (Exception e) {
                                                    tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tg4.b(p.toString());
                                            }
                                            if (z) {
                                                sa5Var2.c();
                                                return;
                                            }
                                            qa5 qa5Var = sa5Var2.m;
                                            if (sa5Var2.f) {
                                                nm.r(qa5Var);
                                                nm.i3(qa5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, gj7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (sa5Var.f) {
                        final int i4 = sa5Var.g + 1;
                        sa5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(sa5Var.b);
                        nm.i3(sa5Var.l, 45000L);
                        sa5Var.i = ConnectionsManager.getInstance(sa5Var.a).sendRequestTyped(tLMethod2, new lc((byte) 0), new w7f() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                vxb vxbVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                sa5 sa5Var2 = sa5Var;
                                switch (b2) {
                                    case 0:
                                        ljd ljdVar = (ljd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (sa5Var2.f && sa5Var2.g == i42) {
                                            sa5Var2.i = -1;
                                            nm.r(sa5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(sa5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(sa5Var2.b);
                                            sb.append(" transactions=");
                                            if (ljdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(ljdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            tg4.b(sb.toString());
                                            if (tL_error == null && ljdVar != null) {
                                                n95 n95Var = sa5Var2.d;
                                                c cVar = n95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = n95Var.b;
                                                int i5 = cVar.a;
                                                c.q(ljdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = ljdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gj7.w1(i5).q4(ljdVar.users, false);
                                                    gj7.w1(i5).j4(ljdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    sa5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (sa5Var2.f && sa5Var2.g == i42) {
                                                sa5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        zhd zhdVar = (zhd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = sa5Var2.b;
                                        if (sa5Var2.f && sa5Var2.j == i42) {
                                            sa5Var2.k = -1;
                                            if (zhdVar != null && (vxbVar = zhdVar.response) != null) {
                                                try {
                                                    z = sa5Var2.a(twh.c(vxbVar.data));
                                                } catch (Exception e) {
                                                    tg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tg4.b(p.toString());
                                            }
                                            if (z) {
                                                sa5Var2.c();
                                                return;
                                            }
                                            qa5 qa5Var = sa5Var2.m;
                                            if (sa5Var2.f) {
                                                nm.r(qa5Var);
                                                nm.i3(qa5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
            }
        }
    };

    public sa5(int i, String str, String str2, n95 n95Var, n95 n95Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = n95Var;
        this.e = n95Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        ja5 ja5Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            tg4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
            return false;
        }
        JSONObject optJSONObject3 = optJSONObject.optJSONObject("trace_info");
        if (optJSONObject3 == null) {
            optString = "";
        } else {
            optString = optJSONObject3.optString("trace_state");
        }
        if (!optJSONObject.optBoolean("is_incomplete", true) && "complete".equals(optString) && (optJSONObject3 == null || optJSONObject3.optInt("pending_messages", 0) == 0)) {
            z = true;
        } else {
            z = false;
        }
        JSONObject optJSONObject4 = optJSONObject.optJSONObject("transactions");
        JSONArray optJSONArray2 = optJSONObject.optJSONArray("transactions_order");
        if (optJSONObject4 != null && optJSONArray2 != null) {
            jSONObject2 = null;
            for (int i = 0; i < optJSONArray2.length() && jSONObject2 == null; i++) {
                JSONObject optJSONObject5 = optJSONObject4.optJSONObject(optJSONArray2.optString(i));
                if (optJSONObject5 != null && c.b(optJSONObject5.optString("account"), this.c)) {
                    jSONObject2 = optJSONObject5;
                }
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            StringBuilder p = vs8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            g59.r(", no transaction of the wallet yet", p);
            return false;
        }
        JSONObject optJSONObject6 = jSONObject2.optJSONObject("description");
        if (optJSONObject6 == null) {
            optJSONObject2 = null;
        } else {
            optJSONObject2 = optJSONObject6.optJSONObject("compute_ph");
            jSONObject3 = optJSONObject6.optJSONObject("action");
        }
        if (optJSONObject6 != null && !optJSONObject6.optBoolean("aborted", false) && ((optJSONObject2 == null || optJSONObject2.optBoolean("success", true)) && (jSONObject3 == null || jSONObject3.optBoolean("success", true)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject optJSONObject7 = jSONObject2.optJSONObject("in_msg");
        String optString3 = jSONObject2.optString("hash");
        String str2 = jSONObject2.optString("lt") + ":" + optString3;
        StringBuilder p2 = vs8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        vs8.A(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        tg4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        n95 n95Var = this.e;
        c cVar = n95Var.a;
        TL_wallet.walletTransaction wallettransaction = n95Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        ss6.x(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (ja5Var = cVar.o) != null) {
            ja5Var.i(wallettransaction);
            cVar.o.d();
        }
        cVar.O();
        return true;
    }

    public final void b() {
        if (!this.f) {
            return;
        }
        int i = this.h;
        long j = o[i];
        if (i < 4) {
            this.h = i + 1;
        }
        nm.i3(this.n, j);
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        nm.r(this.n);
        nm.r(this.l);
        nm.r(this.m);
        int i = this.i;
        int i2 = this.a;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.i, true);
            this.i = -1;
        }
        if (this.k >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.k, true);
            this.k = -1;
        }
    }
}
