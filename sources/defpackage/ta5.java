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
public final class ta5 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final o95 d;
    public final o95 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final ra5 l = new Runnable(this) {
        public final ta5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ta5 ta5Var = this.b;
            switch (b) {
                case 0:
                    int i = ta5Var.a;
                    if (ta5Var.f) {
                        StringBuilder m = mob.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(ta5Var.b);
                        m.append(" no answer in 45000 ms");
                        ug4.b(m.toString());
                        ta5Var.g++;
                        if (ta5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ta5Var.i, true);
                            ta5Var.i = -1;
                        }
                        ta5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ta5Var.a;
                    if (ta5Var.f && ta5Var.k < 0) {
                        final int i3 = ta5Var.j + 1;
                        ta5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(ta5Var.b) + "&include_actions=false";
                        ta5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                d0c d0cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                ta5 ta5Var2 = ta5Var;
                                switch (b2) {
                                    case 0:
                                        fmd fmdVar = (fmd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ta5Var2.f && ta5Var2.g == i4) {
                                            ta5Var2.i = -1;
                                            nm.r(ta5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ta5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ta5Var2.b);
                                            sb.append(" transactions=");
                                            if (fmdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(fmdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            ug4.b(sb.toString());
                                            if (tL_error == null && fmdVar != null) {
                                                o95 o95Var = ta5Var2.d;
                                                c cVar = o95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = o95Var.b;
                                                int i5 = cVar.a;
                                                c.q(fmdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = fmdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mk7.w1(i5).o4(fmdVar.users, false);
                                                    mk7.w1(i5).h4(fmdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ta5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ta5Var2.f && ta5Var2.g == i4) {
                                                ta5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        tkd tkdVar = (tkd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ta5Var2.b;
                                        if (ta5Var2.f && ta5Var2.j == i4) {
                                            ta5Var2.k = -1;
                                            if (tkdVar != null && (d0cVar = tkdVar.response) != null) {
                                                try {
                                                    z = ta5Var2.a(j0i.c(d0cVar.data));
                                                } catch (Exception e) {
                                                    ug4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = nu8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ug4.b(p.toString());
                                            }
                                            if (z) {
                                                ta5Var2.c();
                                                return;
                                            }
                                            ra5 ra5Var = ta5Var2.m;
                                            if (ta5Var2.f) {
                                                nm.r(ra5Var);
                                                nm.i3(ra5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, mk7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ta5Var.f) {
                        final int i4 = ta5Var.g + 1;
                        ta5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(ta5Var.b);
                        nm.i3(ta5Var.l, 45000L);
                        ta5Var.i = ConnectionsManager.getInstance(ta5Var.a).sendRequestTyped(tLMethod2, new lc((byte) 0), new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                d0c d0cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ta5 ta5Var2 = ta5Var;
                                switch (b2) {
                                    case 0:
                                        fmd fmdVar = (fmd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ta5Var2.f && ta5Var2.g == i42) {
                                            ta5Var2.i = -1;
                                            nm.r(ta5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ta5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ta5Var2.b);
                                            sb.append(" transactions=");
                                            if (fmdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(fmdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            ug4.b(sb.toString());
                                            if (tL_error == null && fmdVar != null) {
                                                o95 o95Var = ta5Var2.d;
                                                c cVar = o95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = o95Var.b;
                                                int i5 = cVar.a;
                                                c.q(fmdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = fmdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mk7.w1(i5).o4(fmdVar.users, false);
                                                    mk7.w1(i5).h4(fmdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ta5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ta5Var2.f && ta5Var2.g == i42) {
                                                ta5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        tkd tkdVar = (tkd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ta5Var2.b;
                                        if (ta5Var2.f && ta5Var2.j == i42) {
                                            ta5Var2.k = -1;
                                            if (tkdVar != null && (d0cVar = tkdVar.response) != null) {
                                                try {
                                                    z = ta5Var2.a(j0i.c(d0cVar.data));
                                                } catch (Exception e) {
                                                    ug4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = nu8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ug4.b(p.toString());
                                            }
                                            if (z) {
                                                ta5Var2.c();
                                                return;
                                            }
                                            ra5 ra5Var = ta5Var2.m;
                                            if (ta5Var2.f) {
                                                nm.r(ra5Var);
                                                nm.i3(ra5Var, 10000L);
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
    public final ra5 m = new Runnable(this) {
        public final ta5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ta5 ta5Var = this.b;
            switch (b) {
                case 0:
                    int i = ta5Var.a;
                    if (ta5Var.f) {
                        StringBuilder m = mob.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(ta5Var.b);
                        m.append(" no answer in 45000 ms");
                        ug4.b(m.toString());
                        ta5Var.g++;
                        if (ta5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ta5Var.i, true);
                            ta5Var.i = -1;
                        }
                        ta5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ta5Var.a;
                    if (ta5Var.f && ta5Var.k < 0) {
                        final int i3 = ta5Var.j + 1;
                        ta5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(ta5Var.b) + "&include_actions=false";
                        ta5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                d0c d0cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                ta5 ta5Var2 = ta5Var;
                                switch (b2) {
                                    case 0:
                                        fmd fmdVar = (fmd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ta5Var2.f && ta5Var2.g == i42) {
                                            ta5Var2.i = -1;
                                            nm.r(ta5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ta5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ta5Var2.b);
                                            sb.append(" transactions=");
                                            if (fmdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(fmdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            ug4.b(sb.toString());
                                            if (tL_error == null && fmdVar != null) {
                                                o95 o95Var = ta5Var2.d;
                                                c cVar = o95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = o95Var.b;
                                                int i5 = cVar.a;
                                                c.q(fmdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = fmdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mk7.w1(i5).o4(fmdVar.users, false);
                                                    mk7.w1(i5).h4(fmdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ta5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ta5Var2.f && ta5Var2.g == i42) {
                                                ta5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        tkd tkdVar = (tkd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ta5Var2.b;
                                        if (ta5Var2.f && ta5Var2.j == i42) {
                                            ta5Var2.k = -1;
                                            if (tkdVar != null && (d0cVar = tkdVar.response) != null) {
                                                try {
                                                    z = ta5Var2.a(j0i.c(d0cVar.data));
                                                } catch (Exception e) {
                                                    ug4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = nu8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ug4.b(p.toString());
                                            }
                                            if (z) {
                                                ta5Var2.c();
                                                return;
                                            }
                                            ra5 ra5Var = ta5Var2.m;
                                            if (ta5Var2.f) {
                                                nm.r(ra5Var);
                                                nm.i3(ra5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, mk7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ta5Var.f) {
                        final int i4 = ta5Var.g + 1;
                        ta5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(ta5Var.b);
                        nm.i3(ta5Var.l, 45000L);
                        ta5Var.i = ConnectionsManager.getInstance(ta5Var.a).sendRequestTyped(tLMethod2, new lc((byte) 0), new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                d0c d0cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ta5 ta5Var2 = ta5Var;
                                switch (b2) {
                                    case 0:
                                        fmd fmdVar = (fmd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ta5Var2.f && ta5Var2.g == i42) {
                                            ta5Var2.i = -1;
                                            nm.r(ta5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ta5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ta5Var2.b);
                                            sb.append(" transactions=");
                                            if (fmdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(fmdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            ug4.b(sb.toString());
                                            if (tL_error == null && fmdVar != null) {
                                                o95 o95Var = ta5Var2.d;
                                                c cVar = o95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = o95Var.b;
                                                int i5 = cVar.a;
                                                c.q(fmdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = fmdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mk7.w1(i5).o4(fmdVar.users, false);
                                                    mk7.w1(i5).h4(fmdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ta5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ta5Var2.f && ta5Var2.g == i42) {
                                                ta5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        tkd tkdVar = (tkd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ta5Var2.b;
                                        if (ta5Var2.f && ta5Var2.j == i42) {
                                            ta5Var2.k = -1;
                                            if (tkdVar != null && (d0cVar = tkdVar.response) != null) {
                                                try {
                                                    z = ta5Var2.a(j0i.c(d0cVar.data));
                                                } catch (Exception e) {
                                                    ug4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = nu8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ug4.b(p.toString());
                                            }
                                            if (z) {
                                                ta5Var2.c();
                                                return;
                                            }
                                            ra5 ra5Var = ta5Var2.m;
                                            if (ta5Var2.f) {
                                                nm.r(ra5Var);
                                                nm.i3(ra5Var, 10000L);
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
    public final ra5 n = new Runnable(this) {
        public final ta5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ta5 ta5Var = this.b;
            switch (b) {
                case 0:
                    int i = ta5Var.a;
                    if (ta5Var.f) {
                        StringBuilder m = mob.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(ta5Var.b);
                        m.append(" no answer in 45000 ms");
                        ug4.b(m.toString());
                        ta5Var.g++;
                        if (ta5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ta5Var.i, true);
                            ta5Var.i = -1;
                        }
                        ta5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ta5Var.a;
                    if (ta5Var.f && ta5Var.k < 0) {
                        final int i3 = ta5Var.j + 1;
                        ta5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(ta5Var.b) + "&include_actions=false";
                        ta5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                d0c d0cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                ta5 ta5Var2 = ta5Var;
                                switch (b2) {
                                    case 0:
                                        fmd fmdVar = (fmd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ta5Var2.f && ta5Var2.g == i42) {
                                            ta5Var2.i = -1;
                                            nm.r(ta5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ta5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ta5Var2.b);
                                            sb.append(" transactions=");
                                            if (fmdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(fmdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            ug4.b(sb.toString());
                                            if (tL_error == null && fmdVar != null) {
                                                o95 o95Var = ta5Var2.d;
                                                c cVar = o95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = o95Var.b;
                                                int i5 = cVar.a;
                                                c.q(fmdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = fmdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mk7.w1(i5).o4(fmdVar.users, false);
                                                    mk7.w1(i5).h4(fmdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ta5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ta5Var2.f && ta5Var2.g == i42) {
                                                ta5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        tkd tkdVar = (tkd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ta5Var2.b;
                                        if (ta5Var2.f && ta5Var2.j == i42) {
                                            ta5Var2.k = -1;
                                            if (tkdVar != null && (d0cVar = tkdVar.response) != null) {
                                                try {
                                                    z = ta5Var2.a(j0i.c(d0cVar.data));
                                                } catch (Exception e) {
                                                    ug4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = nu8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ug4.b(p.toString());
                                            }
                                            if (z) {
                                                ta5Var2.c();
                                                return;
                                            }
                                            ra5 ra5Var = ta5Var2.m;
                                            if (ta5Var2.f) {
                                                nm.r(ra5Var);
                                                nm.i3(ra5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, mk7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ta5Var.f) {
                        final int i4 = ta5Var.g + 1;
                        ta5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(ta5Var.b);
                        nm.i3(ta5Var.l, 45000L);
                        ta5Var.i = ConnectionsManager.getInstance(ta5Var.a).sendRequestTyped(tLMethod2, new lc((byte) 0), new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                d0c d0cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ta5 ta5Var2 = ta5Var;
                                switch (b2) {
                                    case 0:
                                        fmd fmdVar = (fmd) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ta5Var2.f && ta5Var2.g == i42) {
                                            ta5Var2.i = -1;
                                            nm.r(ta5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ta5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ta5Var2.b);
                                            sb.append(" transactions=");
                                            if (fmdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(fmdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            ug4.b(sb.toString());
                                            if (tL_error == null && fmdVar != null) {
                                                o95 o95Var = ta5Var2.d;
                                                c cVar = o95Var.a;
                                                TL_wallet.walletTransaction wallettransaction = o95Var.b;
                                                int i5 = cVar.a;
                                                c.q(fmdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = fmdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mk7.w1(i5).o4(fmdVar.users, false);
                                                    mk7.w1(i5).h4(fmdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ta5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ta5Var2.f && ta5Var2.g == i42) {
                                                ta5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        tkd tkdVar = (tkd) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ta5Var2.b;
                                        if (ta5Var2.f && ta5Var2.j == i42) {
                                            ta5Var2.k = -1;
                                            if (tkdVar != null && (d0cVar = tkdVar.response) != null) {
                                                try {
                                                    z = ta5Var2.a(j0i.c(d0cVar.data));
                                                } catch (Exception e) {
                                                    ug4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = nu8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ug4.b(p.toString());
                                            }
                                            if (z) {
                                                ta5Var2.c();
                                                return;
                                            }
                                            ra5 ra5Var = ta5Var2.m;
                                            if (ta5Var2.f) {
                                                nm.r(ra5Var);
                                                nm.i3(ra5Var, 10000L);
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

    public ta5(int i, String str, String str2, o95 o95Var, o95 o95Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = o95Var;
        this.e = o95Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        ka5 ka5Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            ug4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = nu8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            y69.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = nu8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        nu8.A(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        ug4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        o95 o95Var = this.e;
        c cVar = o95Var.a;
        TL_wallet.walletTransaction wallettransaction = o95Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        zt6.x(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (ka5Var = cVar.o) != null) {
            ka5Var.i(wallettransaction);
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
