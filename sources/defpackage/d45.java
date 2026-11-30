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
public final class d45 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final z25 d;
    public final z25 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final b45 l = new Runnable(this) {
        public final d45 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final d45 d45Var = this.b;
            switch (b) {
                case 0:
                    int i = d45Var.a;
                    if (d45Var.f) {
                        StringBuilder m = ck9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(d45Var.b);
                        m.append(" no answer in 45000 ms");
                        yc4.b(m.toString());
                        d45Var.g++;
                        if (d45Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(d45Var.i, true);
                            d45Var.i = -1;
                        }
                        d45Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = d45Var.a;
                    if (d45Var.f && d45Var.k < 0) {
                        final int i3 = d45Var.j + 1;
                        d45Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(d45Var.b) + "&include_actions=false";
                        d45Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new hc((byte) 0), new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                d45 d45Var2 = d45Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d45Var2.f && d45Var2.g == i4) {
                                            d45Var2.i = -1;
                                            gl.r(d45Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d45Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d45Var2.b);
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
                                            yc4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                z25 z25Var = d45Var2.d;
                                                c cVar = z25Var.a;
                                                TL_wallet.walletTransaction wallettransaction = z25Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    ce7.s1(i5).j4(wallettransactions.users, false);
                                                    ce7.s1(i5).c4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.J();
                                                    d45Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d45Var2.f && d45Var2.g == i4) {
                                                d45Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d45Var2.b;
                                        if (d45Var2.f && d45Var2.j == i4) {
                                            d45Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                yc4.b(p.toString());
                                            }
                                            if (z) {
                                                d45Var2.c();
                                                return;
                                            }
                                            b45 b45Var = d45Var2.m;
                                            if (d45Var2.f) {
                                                gl.r(b45Var);
                                                gl.e3(b45Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, ce7.s1(i2).s3, 0);
                        return;
                    }
                    return;
                default:
                    if (d45Var.f) {
                        final int i4 = d45Var.g + 1;
                        d45Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(d45Var.b);
                        gl.e3(d45Var.l, 45000L);
                        d45Var.i = ConnectionsManager.getInstance(d45Var.a).sendRequestTyped(gettransactionsbymsghash, new hc((byte) 0), new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                d45 d45Var2 = d45Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d45Var2.f && d45Var2.g == i42) {
                                            d45Var2.i = -1;
                                            gl.r(d45Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d45Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d45Var2.b);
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
                                            yc4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                z25 z25Var = d45Var2.d;
                                                c cVar = z25Var.a;
                                                TL_wallet.walletTransaction wallettransaction = z25Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    ce7.s1(i5).j4(wallettransactions.users, false);
                                                    ce7.s1(i5).c4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.J();
                                                    d45Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d45Var2.f && d45Var2.g == i42) {
                                                d45Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d45Var2.b;
                                        if (d45Var2.f && d45Var2.j == i42) {
                                            d45Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                yc4.b(p.toString());
                                            }
                                            if (z) {
                                                d45Var2.c();
                                                return;
                                            }
                                            b45 b45Var = d45Var2.m;
                                            if (d45Var2.f) {
                                                gl.r(b45Var);
                                                gl.e3(b45Var, 10000L);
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
    public final b45 m = new Runnable(this) {
        public final d45 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final d45 d45Var = this.b;
            switch (b) {
                case 0:
                    int i = d45Var.a;
                    if (d45Var.f) {
                        StringBuilder m = ck9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(d45Var.b);
                        m.append(" no answer in 45000 ms");
                        yc4.b(m.toString());
                        d45Var.g++;
                        if (d45Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(d45Var.i, true);
                            d45Var.i = -1;
                        }
                        d45Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = d45Var.a;
                    if (d45Var.f && d45Var.k < 0) {
                        final int i3 = d45Var.j + 1;
                        d45Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(d45Var.b) + "&include_actions=false";
                        d45Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new hc((byte) 0), new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                d45 d45Var2 = d45Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d45Var2.f && d45Var2.g == i42) {
                                            d45Var2.i = -1;
                                            gl.r(d45Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d45Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d45Var2.b);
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
                                            yc4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                z25 z25Var = d45Var2.d;
                                                c cVar = z25Var.a;
                                                TL_wallet.walletTransaction wallettransaction = z25Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    ce7.s1(i5).j4(wallettransactions.users, false);
                                                    ce7.s1(i5).c4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.J();
                                                    d45Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d45Var2.f && d45Var2.g == i42) {
                                                d45Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d45Var2.b;
                                        if (d45Var2.f && d45Var2.j == i42) {
                                            d45Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                yc4.b(p.toString());
                                            }
                                            if (z) {
                                                d45Var2.c();
                                                return;
                                            }
                                            b45 b45Var = d45Var2.m;
                                            if (d45Var2.f) {
                                                gl.r(b45Var);
                                                gl.e3(b45Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, ce7.s1(i2).s3, 0);
                        return;
                    }
                    return;
                default:
                    if (d45Var.f) {
                        final int i4 = d45Var.g + 1;
                        d45Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(d45Var.b);
                        gl.e3(d45Var.l, 45000L);
                        d45Var.i = ConnectionsManager.getInstance(d45Var.a).sendRequestTyped(gettransactionsbymsghash, new hc((byte) 0), new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                d45 d45Var2 = d45Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d45Var2.f && d45Var2.g == i42) {
                                            d45Var2.i = -1;
                                            gl.r(d45Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d45Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d45Var2.b);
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
                                            yc4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                z25 z25Var = d45Var2.d;
                                                c cVar = z25Var.a;
                                                TL_wallet.walletTransaction wallettransaction = z25Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    ce7.s1(i5).j4(wallettransactions.users, false);
                                                    ce7.s1(i5).c4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.J();
                                                    d45Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d45Var2.f && d45Var2.g == i42) {
                                                d45Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d45Var2.b;
                                        if (d45Var2.f && d45Var2.j == i42) {
                                            d45Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                yc4.b(p.toString());
                                            }
                                            if (z) {
                                                d45Var2.c();
                                                return;
                                            }
                                            b45 b45Var = d45Var2.m;
                                            if (d45Var2.f) {
                                                gl.r(b45Var);
                                                gl.e3(b45Var, 10000L);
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
    public final b45 n = new Runnable(this) {
        public final d45 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final d45 d45Var = this.b;
            switch (b) {
                case 0:
                    int i = d45Var.a;
                    if (d45Var.f) {
                        StringBuilder m = ck9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(d45Var.b);
                        m.append(" no answer in 45000 ms");
                        yc4.b(m.toString());
                        d45Var.g++;
                        if (d45Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(d45Var.i, true);
                            d45Var.i = -1;
                        }
                        d45Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = d45Var.a;
                    if (d45Var.f && d45Var.k < 0) {
                        final int i3 = d45Var.j + 1;
                        d45Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(d45Var.b) + "&include_actions=false";
                        d45Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new hc((byte) 0), new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                d45 d45Var2 = d45Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d45Var2.f && d45Var2.g == i42) {
                                            d45Var2.i = -1;
                                            gl.r(d45Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d45Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d45Var2.b);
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
                                            yc4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                z25 z25Var = d45Var2.d;
                                                c cVar = z25Var.a;
                                                TL_wallet.walletTransaction wallettransaction = z25Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    ce7.s1(i5).j4(wallettransactions.users, false);
                                                    ce7.s1(i5).c4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.J();
                                                    d45Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d45Var2.f && d45Var2.g == i42) {
                                                d45Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d45Var2.b;
                                        if (d45Var2.f && d45Var2.j == i42) {
                                            d45Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                yc4.b(p.toString());
                                            }
                                            if (z) {
                                                d45Var2.c();
                                                return;
                                            }
                                            b45 b45Var = d45Var2.m;
                                            if (d45Var2.f) {
                                                gl.r(b45Var);
                                                gl.e3(b45Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, ce7.s1(i2).s3, 0);
                        return;
                    }
                    return;
                default:
                    if (d45Var.f) {
                        final int i4 = d45Var.g + 1;
                        d45Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(d45Var.b);
                        gl.e3(d45Var.l, 45000L);
                        d45Var.i = ConnectionsManager.getInstance(d45Var.a).sendRequestTyped(gettransactionsbymsghash, new hc((byte) 0), new zec() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                d45 d45Var2 = d45Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (d45Var2.f && d45Var2.g == i42) {
                                            d45Var2.i = -1;
                                            gl.r(d45Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(d45Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(d45Var2.b);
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
                                            yc4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                z25 z25Var = d45Var2.d;
                                                c cVar = z25Var.a;
                                                TL_wallet.walletTransaction wallettransaction = z25Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    ce7.s1(i5).j4(wallettransactions.users, false);
                                                    ce7.s1(i5).c4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.J();
                                                    d45Var2.c();
                                                    return;
                                                }
                                            }
                                            if (d45Var2.f && d45Var2.g == i42) {
                                                d45Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = d45Var2.b;
                                        if (d45Var2.f && d45Var2.j == i42) {
                                            d45Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = d45Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    yc4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                yc4.b(p.toString());
                                            }
                                            if (z) {
                                                d45Var2.c();
                                                return;
                                            }
                                            b45 b45Var = d45Var2.m;
                                            if (d45Var2.f) {
                                                gl.r(b45Var);
                                                gl.e3(b45Var, 10000L);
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

    public d45(int i, String str, String str2, z25 z25Var, z25 z25Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z25Var;
        this.e = z25Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        u35 u35Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            yc4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = km8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            ck9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = km8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        km8.z(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        yc4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        z25 z25Var = this.e;
        c cVar = z25Var.a;
        TL_wallet.walletTransaction wallettransaction = z25Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        uv6.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.P(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (u35Var = cVar.o) != null) {
            u35Var.h(wallettransaction);
            cVar.o.d();
        }
        cVar.J();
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
        gl.e3(this.n, j);
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        gl.r(this.n);
        gl.r(this.l);
        gl.r(this.m);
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
