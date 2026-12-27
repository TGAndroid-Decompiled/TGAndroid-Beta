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
public final class ve5 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final qd5 d;
    public final qd5 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final te5 l = new Runnable(this) {
        public final ve5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ve5 ve5Var = this.b;
            switch (b) {
                case 0:
                    int i = ve5Var.a;
                    if (ve5Var.f) {
                        StringBuilder l = ayb.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(ve5Var.b);
                        l.append(" no answer in 45000 ms");
                        mk4.b(l.toString());
                        ve5Var.g++;
                        if (ve5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ve5Var.i, true);
                            ve5Var.i = -1;
                        }
                        ve5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ve5Var.a;
                    if (ve5Var.f && ve5Var.k < 0) {
                        final int i3 = ve5Var.j + 1;
                        ve5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(ve5Var.b) + "&include_actions=false";
                        ve5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                l2c l2cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                ve5 ve5Var2 = ve5Var;
                                switch (b2) {
                                    case 0:
                                        crc crcVar = (crc) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ve5Var2.f && ve5Var2.g == i4) {
                                            ve5Var2.i = -1;
                                            an.r(ve5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ve5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ve5Var2.b);
                                            sb.append(" transactions=");
                                            if (crcVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(crcVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            mk4.b(sb.toString());
                                            if (tL_error == null && crcVar != null) {
                                                qd5 qd5Var = ve5Var2.d;
                                                c cVar = qd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = qd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(crcVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    kq7.w1(i5).q4(crcVar.users, false);
                                                    kq7.w1(i5).j4(crcVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ve5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ve5Var2.f && ve5Var2.g == i4) {
                                                ve5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        cqc cqcVar = (cqc) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ve5Var2.b;
                                        if (ve5Var2.f && ve5Var2.j == i4) {
                                            ve5Var2.k = -1;
                                            if (cqcVar != null && (l2cVar = cqcVar.response) != null) {
                                                try {
                                                    z = ve5Var2.a(d6h.c(l2cVar.data));
                                                } catch (Exception e) {
                                                    mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mk4.b(p.toString());
                                            }
                                            if (z) {
                                                ve5Var2.c();
                                                return;
                                            }
                                            te5 te5Var = ve5Var2.m;
                                            if (ve5Var2.f) {
                                                an.r(te5Var);
                                                an.i3(te5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, kq7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ve5Var.f) {
                        final int i4 = ve5Var.g + 1;
                        ve5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(ve5Var.b);
                        an.i3(ve5Var.l, 45000L);
                        ve5Var.i = ConnectionsManager.getInstance(ve5Var.a).sendRequestTyped(tLMethod2, new oc((byte) 0), new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                l2c l2cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ve5 ve5Var2 = ve5Var;
                                switch (b2) {
                                    case 0:
                                        crc crcVar = (crc) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ve5Var2.f && ve5Var2.g == i42) {
                                            ve5Var2.i = -1;
                                            an.r(ve5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ve5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ve5Var2.b);
                                            sb.append(" transactions=");
                                            if (crcVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(crcVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            mk4.b(sb.toString());
                                            if (tL_error == null && crcVar != null) {
                                                qd5 qd5Var = ve5Var2.d;
                                                c cVar = qd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = qd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(crcVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    kq7.w1(i5).q4(crcVar.users, false);
                                                    kq7.w1(i5).j4(crcVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ve5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ve5Var2.f && ve5Var2.g == i42) {
                                                ve5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        cqc cqcVar = (cqc) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ve5Var2.b;
                                        if (ve5Var2.f && ve5Var2.j == i42) {
                                            ve5Var2.k = -1;
                                            if (cqcVar != null && (l2cVar = cqcVar.response) != null) {
                                                try {
                                                    z = ve5Var2.a(d6h.c(l2cVar.data));
                                                } catch (Exception e) {
                                                    mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mk4.b(p.toString());
                                            }
                                            if (z) {
                                                ve5Var2.c();
                                                return;
                                            }
                                            te5 te5Var = ve5Var2.m;
                                            if (ve5Var2.f) {
                                                an.r(te5Var);
                                                an.i3(te5Var, 10000L);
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
    public final te5 m = new Runnable(this) {
        public final ve5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ve5 ve5Var = this.b;
            switch (b) {
                case 0:
                    int i = ve5Var.a;
                    if (ve5Var.f) {
                        StringBuilder l = ayb.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(ve5Var.b);
                        l.append(" no answer in 45000 ms");
                        mk4.b(l.toString());
                        ve5Var.g++;
                        if (ve5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ve5Var.i, true);
                            ve5Var.i = -1;
                        }
                        ve5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ve5Var.a;
                    if (ve5Var.f && ve5Var.k < 0) {
                        final int i3 = ve5Var.j + 1;
                        ve5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(ve5Var.b) + "&include_actions=false";
                        ve5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                l2c l2cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                ve5 ve5Var2 = ve5Var;
                                switch (b2) {
                                    case 0:
                                        crc crcVar = (crc) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ve5Var2.f && ve5Var2.g == i42) {
                                            ve5Var2.i = -1;
                                            an.r(ve5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ve5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ve5Var2.b);
                                            sb.append(" transactions=");
                                            if (crcVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(crcVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            mk4.b(sb.toString());
                                            if (tL_error == null && crcVar != null) {
                                                qd5 qd5Var = ve5Var2.d;
                                                c cVar = qd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = qd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(crcVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    kq7.w1(i5).q4(crcVar.users, false);
                                                    kq7.w1(i5).j4(crcVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ve5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ve5Var2.f && ve5Var2.g == i42) {
                                                ve5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        cqc cqcVar = (cqc) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ve5Var2.b;
                                        if (ve5Var2.f && ve5Var2.j == i42) {
                                            ve5Var2.k = -1;
                                            if (cqcVar != null && (l2cVar = cqcVar.response) != null) {
                                                try {
                                                    z = ve5Var2.a(d6h.c(l2cVar.data));
                                                } catch (Exception e) {
                                                    mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mk4.b(p.toString());
                                            }
                                            if (z) {
                                                ve5Var2.c();
                                                return;
                                            }
                                            te5 te5Var = ve5Var2.m;
                                            if (ve5Var2.f) {
                                                an.r(te5Var);
                                                an.i3(te5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, kq7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ve5Var.f) {
                        final int i4 = ve5Var.g + 1;
                        ve5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(ve5Var.b);
                        an.i3(ve5Var.l, 45000L);
                        ve5Var.i = ConnectionsManager.getInstance(ve5Var.a).sendRequestTyped(tLMethod2, new oc((byte) 0), new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                l2c l2cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ve5 ve5Var2 = ve5Var;
                                switch (b2) {
                                    case 0:
                                        crc crcVar = (crc) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ve5Var2.f && ve5Var2.g == i42) {
                                            ve5Var2.i = -1;
                                            an.r(ve5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ve5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ve5Var2.b);
                                            sb.append(" transactions=");
                                            if (crcVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(crcVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            mk4.b(sb.toString());
                                            if (tL_error == null && crcVar != null) {
                                                qd5 qd5Var = ve5Var2.d;
                                                c cVar = qd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = qd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(crcVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    kq7.w1(i5).q4(crcVar.users, false);
                                                    kq7.w1(i5).j4(crcVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ve5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ve5Var2.f && ve5Var2.g == i42) {
                                                ve5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        cqc cqcVar = (cqc) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ve5Var2.b;
                                        if (ve5Var2.f && ve5Var2.j == i42) {
                                            ve5Var2.k = -1;
                                            if (cqcVar != null && (l2cVar = cqcVar.response) != null) {
                                                try {
                                                    z = ve5Var2.a(d6h.c(l2cVar.data));
                                                } catch (Exception e) {
                                                    mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mk4.b(p.toString());
                                            }
                                            if (z) {
                                                ve5Var2.c();
                                                return;
                                            }
                                            te5 te5Var = ve5Var2.m;
                                            if (ve5Var2.f) {
                                                an.r(te5Var);
                                                an.i3(te5Var, 10000L);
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
    public final te5 n = new Runnable(this) {
        public final ve5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ve5 ve5Var = this.b;
            switch (b) {
                case 0:
                    int i = ve5Var.a;
                    if (ve5Var.f) {
                        StringBuilder l = ayb.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(ve5Var.b);
                        l.append(" no answer in 45000 ms");
                        mk4.b(l.toString());
                        ve5Var.g++;
                        if (ve5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ve5Var.i, true);
                            ve5Var.i = -1;
                        }
                        ve5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ve5Var.a;
                    if (ve5Var.f && ve5Var.k < 0) {
                        final int i3 = ve5Var.j + 1;
                        ve5Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(ve5Var.b) + "&include_actions=false";
                        ve5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                l2c l2cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                ve5 ve5Var2 = ve5Var;
                                switch (b2) {
                                    case 0:
                                        crc crcVar = (crc) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ve5Var2.f && ve5Var2.g == i42) {
                                            ve5Var2.i = -1;
                                            an.r(ve5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ve5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ve5Var2.b);
                                            sb.append(" transactions=");
                                            if (crcVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(crcVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            mk4.b(sb.toString());
                                            if (tL_error == null && crcVar != null) {
                                                qd5 qd5Var = ve5Var2.d;
                                                c cVar = qd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = qd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(crcVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    kq7.w1(i5).q4(crcVar.users, false);
                                                    kq7.w1(i5).j4(crcVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ve5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ve5Var2.f && ve5Var2.g == i42) {
                                                ve5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        cqc cqcVar = (cqc) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ve5Var2.b;
                                        if (ve5Var2.f && ve5Var2.j == i42) {
                                            ve5Var2.k = -1;
                                            if (cqcVar != null && (l2cVar = cqcVar.response) != null) {
                                                try {
                                                    z = ve5Var2.a(d6h.c(l2cVar.data));
                                                } catch (Exception e) {
                                                    mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mk4.b(p.toString());
                                            }
                                            if (z) {
                                                ve5Var2.c();
                                                return;
                                            }
                                            te5 te5Var = ve5Var2.m;
                                            if (ve5Var2.f) {
                                                an.r(te5Var);
                                                an.i3(te5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, kq7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ve5Var.f) {
                        final int i4 = ve5Var.g + 1;
                        ve5Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(ve5Var.b);
                        an.i3(ve5Var.l, 45000L);
                        ve5Var.i = ConnectionsManager.getInstance(ve5Var.a).sendRequestTyped(tLMethod2, new oc((byte) 0), new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                l2c l2cVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ve5 ve5Var2 = ve5Var;
                                switch (b2) {
                                    case 0:
                                        crc crcVar = (crc) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ve5Var2.f && ve5Var2.g == i42) {
                                            ve5Var2.i = -1;
                                            an.r(ve5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ve5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ve5Var2.b);
                                            sb.append(" transactions=");
                                            if (crcVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(crcVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            mk4.b(sb.toString());
                                            if (tL_error == null && crcVar != null) {
                                                qd5 qd5Var = ve5Var2.d;
                                                c cVar = qd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = qd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(crcVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = crcVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    kq7.w1(i5).q4(crcVar.users, false);
                                                    kq7.w1(i5).j4(crcVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ve5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ve5Var2.f && ve5Var2.g == i42) {
                                                ve5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        cqc cqcVar = (cqc) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ve5Var2.b;
                                        if (ve5Var2.f && ve5Var2.j == i42) {
                                            ve5Var2.k = -1;
                                            if (cqcVar != null && (l2cVar = cqcVar.response) != null) {
                                                try {
                                                    z = ve5Var2.a(d6h.c(l2cVar.data));
                                                } catch (Exception e) {
                                                    mk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mk4.b(p.toString());
                                            }
                                            if (z) {
                                                ve5Var2.c();
                                                return;
                                            }
                                            te5 te5Var = ve5Var2.m;
                                            if (ve5Var2.f) {
                                                an.r(te5Var);
                                                an.i3(te5Var, 10000L);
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

    public ve5(int i, String str, String str2, qd5 qd5Var, qd5 qd5Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = qd5Var;
        this.e = qd5Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        me5 me5Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            mk4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = g19.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            de9.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = g19.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        g19.A(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        mk4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        qd5 qd5Var = this.e;
        c cVar = qd5Var.a;
        TL_wallet.walletTransaction wallettransaction = qd5Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        qz6.w(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (me5Var = cVar.o) != null) {
            me5Var.i(wallettransaction);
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
        an.i3(this.n, j);
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        an.r(this.n);
        an.r(this.l);
        an.r(this.m);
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
