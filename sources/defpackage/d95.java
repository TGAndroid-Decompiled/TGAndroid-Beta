package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class d95 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final y75 d;
    public final y75 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final b95 l = new Runnable(this) {
        public final d95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final d95 d95Var = this.b;
            switch (b) {
                case 0:
                    int i = d95Var.a;
                    if (d95Var.f) {
                        StringBuilder l = qs9.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(d95Var.b);
                        l.append(" no answer in 45000 ms");
                        cg4.b(l.toString());
                        d95Var.g++;
                        if (d95Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(d95Var.i, true);
                            d95Var.i = -1;
                        }
                        d95Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = d95Var.a;
                    if (d95Var.f && d95Var.k < 0) {
                        final int i3 = d95Var.j + 1;
                        d95Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(d95Var.b) + "&include_actions=false";
                        d95Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new smc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                d95 d95Var2 = d95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d95Var2.f && d95Var2.g == i4) {
                                            d95Var2.i = -1;
                                            bm.r(d95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d95Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            cg4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                y75 y75Var = d95Var2.d;
                                                c cVar = y75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = y75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mj7.s1(i5).k4(wallettransactions.users, false);
                                                    mj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    d95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d95Var2.f && d95Var2.g == i4) {
                                                d95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d95Var2.b;
                                        if (d95Var2.f && d95Var2.j == i4) {
                                            d95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                d95Var2.c();
                                                return;
                                            }
                                            b95 b95Var = d95Var2.m;
                                            if (d95Var2.f) {
                                                bm.r(b95Var);
                                                bm.g3(b95Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, mj7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (d95Var.f) {
                        final int i4 = d95Var.g + 1;
                        d95Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(d95Var.b);
                        bm.g3(d95Var.l, 45000L);
                        d95Var.i = ConnectionsManager.getInstance(d95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new smc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                d95 d95Var2 = d95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d95Var2.f && d95Var2.g == i42) {
                                            d95Var2.i = -1;
                                            bm.r(d95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d95Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            cg4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                y75 y75Var = d95Var2.d;
                                                c cVar = y75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = y75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mj7.s1(i5).k4(wallettransactions.users, false);
                                                    mj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    d95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d95Var2.f && d95Var2.g == i42) {
                                                d95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d95Var2.b;
                                        if (d95Var2.f && d95Var2.j == i42) {
                                            d95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                d95Var2.c();
                                                return;
                                            }
                                            b95 b95Var = d95Var2.m;
                                            if (d95Var2.f) {
                                                bm.r(b95Var);
                                                bm.g3(b95Var, 10000L);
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
    public final b95 m = new Runnable(this) {
        public final d95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final d95 d95Var = this.b;
            switch (b) {
                case 0:
                    int i = d95Var.a;
                    if (d95Var.f) {
                        StringBuilder l = qs9.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(d95Var.b);
                        l.append(" no answer in 45000 ms");
                        cg4.b(l.toString());
                        d95Var.g++;
                        if (d95Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(d95Var.i, true);
                            d95Var.i = -1;
                        }
                        d95Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = d95Var.a;
                    if (d95Var.f && d95Var.k < 0) {
                        final int i3 = d95Var.j + 1;
                        d95Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(d95Var.b) + "&include_actions=false";
                        d95Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new smc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                d95 d95Var2 = d95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d95Var2.f && d95Var2.g == i42) {
                                            d95Var2.i = -1;
                                            bm.r(d95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d95Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            cg4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                y75 y75Var = d95Var2.d;
                                                c cVar = y75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = y75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mj7.s1(i5).k4(wallettransactions.users, false);
                                                    mj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    d95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d95Var2.f && d95Var2.g == i42) {
                                                d95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d95Var2.b;
                                        if (d95Var2.f && d95Var2.j == i42) {
                                            d95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                d95Var2.c();
                                                return;
                                            }
                                            b95 b95Var = d95Var2.m;
                                            if (d95Var2.f) {
                                                bm.r(b95Var);
                                                bm.g3(b95Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, mj7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (d95Var.f) {
                        final int i4 = d95Var.g + 1;
                        d95Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(d95Var.b);
                        bm.g3(d95Var.l, 45000L);
                        d95Var.i = ConnectionsManager.getInstance(d95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new smc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                d95 d95Var2 = d95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d95Var2.f && d95Var2.g == i42) {
                                            d95Var2.i = -1;
                                            bm.r(d95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d95Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            cg4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                y75 y75Var = d95Var2.d;
                                                c cVar = y75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = y75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mj7.s1(i5).k4(wallettransactions.users, false);
                                                    mj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    d95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d95Var2.f && d95Var2.g == i42) {
                                                d95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d95Var2.b;
                                        if (d95Var2.f && d95Var2.j == i42) {
                                            d95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                d95Var2.c();
                                                return;
                                            }
                                            b95 b95Var = d95Var2.m;
                                            if (d95Var2.f) {
                                                bm.r(b95Var);
                                                bm.g3(b95Var, 10000L);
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
    public final b95 n = new Runnable(this) {
        public final d95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final d95 d95Var = this.b;
            switch (b) {
                case 0:
                    int i = d95Var.a;
                    if (d95Var.f) {
                        StringBuilder l = qs9.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(d95Var.b);
                        l.append(" no answer in 45000 ms");
                        cg4.b(l.toString());
                        d95Var.g++;
                        if (d95Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(d95Var.i, true);
                            d95Var.i = -1;
                        }
                        d95Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = d95Var.a;
                    if (d95Var.f && d95Var.k < 0) {
                        final int i3 = d95Var.j + 1;
                        d95Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(d95Var.b) + "&include_actions=false";
                        d95Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new smc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                d95 d95Var2 = d95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d95Var2.f && d95Var2.g == i42) {
                                            d95Var2.i = -1;
                                            bm.r(d95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d95Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            cg4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                y75 y75Var = d95Var2.d;
                                                c cVar = y75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = y75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mj7.s1(i5).k4(wallettransactions.users, false);
                                                    mj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    d95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d95Var2.f && d95Var2.g == i42) {
                                                d95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d95Var2.b;
                                        if (d95Var2.f && d95Var2.j == i42) {
                                            d95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                d95Var2.c();
                                                return;
                                            }
                                            b95 b95Var = d95Var2.m;
                                            if (d95Var2.f) {
                                                bm.r(b95Var);
                                                bm.g3(b95Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, mj7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (d95Var.f) {
                        final int i4 = d95Var.g + 1;
                        d95Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(d95Var.b);
                        bm.g3(d95Var.l, 45000L);
                        d95Var.i = ConnectionsManager.getInstance(d95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new smc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                d95 d95Var2 = d95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d95Var2.f && d95Var2.g == i42) {
                                            d95Var2.i = -1;
                                            bm.r(d95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d95Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            cg4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                y75 y75Var = d95Var2.d;
                                                c cVar = y75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = y75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    mj7.s1(i5).k4(wallettransactions.users, false);
                                                    mj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    d95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d95Var2.f && d95Var2.g == i42) {
                                                d95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d95Var2.b;
                                        if (d95Var2.f && d95Var2.j == i42) {
                                            d95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                d95Var2.c();
                                                return;
                                            }
                                            b95 b95Var = d95Var2.m;
                                            if (d95Var2.f) {
                                                bm.r(b95Var);
                                                bm.g3(b95Var, 10000L);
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

    public d95(int i, String str, String str2, y75 y75Var, y75 y75Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = y75Var;
        this.e = y75Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        u85 u85Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            cg4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = dt8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            qs9.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = dt8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        dt8.A(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        cg4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        y75 y75Var = this.e;
        c cVar = y75Var.a;
        TL_wallet.walletTransaction wallettransaction = y75Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        e37.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (u85Var = cVar.o) != null) {
            u85Var.h(wallettransaction);
            cVar.o.d();
        }
        cVar.M();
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
        bm.g3(this.n, j);
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        bm.r(this.n);
        bm.r(this.l);
        bm.r(this.m);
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
