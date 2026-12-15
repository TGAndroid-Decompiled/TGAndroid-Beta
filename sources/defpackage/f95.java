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
public final class f95 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final a85 d;
    public final a85 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final d95 l = new Runnable(this) {
        public final f95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final f95 f95Var = this.b;
            switch (b) {
                case 0:
                    int i = f95Var.a;
                    if (f95Var.f) {
                        StringBuilder l = ss9.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(f95Var.b);
                        l.append(" no answer in 45000 ms");
                        cg4.b(l.toString());
                        f95Var.g++;
                        if (f95Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(f95Var.i, true);
                            f95Var.i = -1;
                        }
                        f95Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = f95Var.a;
                    if (f95Var.f && f95Var.k < 0) {
                        final int i3 = f95Var.j + 1;
                        f95Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(f95Var.b) + "&include_actions=false";
                        f95Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new vmc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                f95 f95Var2 = f95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (f95Var2.f && f95Var2.g == i4) {
                                            f95Var2.i = -1;
                                            bm.r(f95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(f95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(f95Var2.b);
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
                                                a85 a85Var = f95Var2.d;
                                                c cVar = a85Var.a;
                                                TL_wallet.walletTransaction wallettransaction = a85Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    oj7.s1(i5).k4(wallettransactions.users, false);
                                                    oj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    f95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (f95Var2.f && f95Var2.g == i4) {
                                                f95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = f95Var2.b;
                                        if (f95Var2.f && f95Var2.j == i4) {
                                            f95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = f95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = ft8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                f95Var2.c();
                                                return;
                                            }
                                            d95 d95Var = f95Var2.m;
                                            if (f95Var2.f) {
                                                bm.r(d95Var);
                                                bm.g3(d95Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, oj7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (f95Var.f) {
                        final int i4 = f95Var.g + 1;
                        f95Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(f95Var.b);
                        bm.g3(f95Var.l, 45000L);
                        f95Var.i = ConnectionsManager.getInstance(f95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new vmc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                f95 f95Var2 = f95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (f95Var2.f && f95Var2.g == i42) {
                                            f95Var2.i = -1;
                                            bm.r(f95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(f95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(f95Var2.b);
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
                                                a85 a85Var = f95Var2.d;
                                                c cVar = a85Var.a;
                                                TL_wallet.walletTransaction wallettransaction = a85Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    oj7.s1(i5).k4(wallettransactions.users, false);
                                                    oj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    f95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (f95Var2.f && f95Var2.g == i42) {
                                                f95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = f95Var2.b;
                                        if (f95Var2.f && f95Var2.j == i42) {
                                            f95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = f95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = ft8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                f95Var2.c();
                                                return;
                                            }
                                            d95 d95Var = f95Var2.m;
                                            if (f95Var2.f) {
                                                bm.r(d95Var);
                                                bm.g3(d95Var, 10000L);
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
    public final d95 m = new Runnable(this) {
        public final f95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final f95 f95Var = this.b;
            switch (b) {
                case 0:
                    int i = f95Var.a;
                    if (f95Var.f) {
                        StringBuilder l = ss9.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(f95Var.b);
                        l.append(" no answer in 45000 ms");
                        cg4.b(l.toString());
                        f95Var.g++;
                        if (f95Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(f95Var.i, true);
                            f95Var.i = -1;
                        }
                        f95Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = f95Var.a;
                    if (f95Var.f && f95Var.k < 0) {
                        final int i3 = f95Var.j + 1;
                        f95Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(f95Var.b) + "&include_actions=false";
                        f95Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new vmc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                f95 f95Var2 = f95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (f95Var2.f && f95Var2.g == i42) {
                                            f95Var2.i = -1;
                                            bm.r(f95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(f95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(f95Var2.b);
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
                                                a85 a85Var = f95Var2.d;
                                                c cVar = a85Var.a;
                                                TL_wallet.walletTransaction wallettransaction = a85Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    oj7.s1(i5).k4(wallettransactions.users, false);
                                                    oj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    f95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (f95Var2.f && f95Var2.g == i42) {
                                                f95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = f95Var2.b;
                                        if (f95Var2.f && f95Var2.j == i42) {
                                            f95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = f95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = ft8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                f95Var2.c();
                                                return;
                                            }
                                            d95 d95Var = f95Var2.m;
                                            if (f95Var2.f) {
                                                bm.r(d95Var);
                                                bm.g3(d95Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, oj7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (f95Var.f) {
                        final int i4 = f95Var.g + 1;
                        f95Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(f95Var.b);
                        bm.g3(f95Var.l, 45000L);
                        f95Var.i = ConnectionsManager.getInstance(f95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new vmc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                f95 f95Var2 = f95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (f95Var2.f && f95Var2.g == i42) {
                                            f95Var2.i = -1;
                                            bm.r(f95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(f95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(f95Var2.b);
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
                                                a85 a85Var = f95Var2.d;
                                                c cVar = a85Var.a;
                                                TL_wallet.walletTransaction wallettransaction = a85Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    oj7.s1(i5).k4(wallettransactions.users, false);
                                                    oj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    f95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (f95Var2.f && f95Var2.g == i42) {
                                                f95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = f95Var2.b;
                                        if (f95Var2.f && f95Var2.j == i42) {
                                            f95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = f95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = ft8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                f95Var2.c();
                                                return;
                                            }
                                            d95 d95Var = f95Var2.m;
                                            if (f95Var2.f) {
                                                bm.r(d95Var);
                                                bm.g3(d95Var, 10000L);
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
    public final d95 n = new Runnable(this) {
        public final f95 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final f95 f95Var = this.b;
            switch (b) {
                case 0:
                    int i = f95Var.a;
                    if (f95Var.f) {
                        StringBuilder l = ss9.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(f95Var.b);
                        l.append(" no answer in 45000 ms");
                        cg4.b(l.toString());
                        f95Var.g++;
                        if (f95Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(f95Var.i, true);
                            f95Var.i = -1;
                        }
                        f95Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = f95Var.a;
                    if (f95Var.f && f95Var.k < 0) {
                        final int i3 = f95Var.j + 1;
                        f95Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(f95Var.b) + "&include_actions=false";
                        f95Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new vmc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                f95 f95Var2 = f95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (f95Var2.f && f95Var2.g == i42) {
                                            f95Var2.i = -1;
                                            bm.r(f95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(f95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(f95Var2.b);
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
                                                a85 a85Var = f95Var2.d;
                                                c cVar = a85Var.a;
                                                TL_wallet.walletTransaction wallettransaction = a85Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    oj7.s1(i5).k4(wallettransactions.users, false);
                                                    oj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    f95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (f95Var2.f && f95Var2.g == i42) {
                                                f95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = f95Var2.b;
                                        if (f95Var2.f && f95Var2.j == i42) {
                                            f95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = f95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = ft8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                f95Var2.c();
                                                return;
                                            }
                                            d95 d95Var = f95Var2.m;
                                            if (f95Var2.f) {
                                                bm.r(d95Var);
                                                bm.g3(d95Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, oj7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (f95Var.f) {
                        final int i4 = f95Var.g + 1;
                        f95Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(f95Var.b);
                        bm.g3(f95Var.l, 45000L);
                        f95Var.i = ConnectionsManager.getInstance(f95Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new vmc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                f95 f95Var2 = f95Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (f95Var2.f && f95Var2.g == i42) {
                                            f95Var2.i = -1;
                                            bm.r(f95Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(f95Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(f95Var2.b);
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
                                                a85 a85Var = f95Var2.d;
                                                c cVar = a85Var.a;
                                                TL_wallet.walletTransaction wallettransaction = a85Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    oj7.s1(i5).k4(wallettransactions.users, false);
                                                    oj7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    f95Var2.c();
                                                    return;
                                                }
                                            }
                                            if (f95Var2.f && f95Var2.g == i42) {
                                                f95Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = f95Var2.b;
                                        if (f95Var2.f && f95Var2.j == i42) {
                                            f95Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = f95Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    cg4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = ft8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                cg4.b(p.toString());
                                            }
                                            if (z) {
                                                f95Var2.c();
                                                return;
                                            }
                                            d95 d95Var = f95Var2.m;
                                            if (f95Var2.f) {
                                                bm.r(d95Var);
                                                bm.g3(d95Var, 10000L);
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

    public f95(int i, String str, String str2, a85 a85Var, a85 a85Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = a85Var;
        this.e = a85Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        w85 w85Var;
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
            StringBuilder p = ft8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            ss9.r(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = ft8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        ft8.A(", wallet tx id=", str2, " in_msg=", p2);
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
        a85 a85Var = this.e;
        c cVar = a85Var.a;
        TL_wallet.walletTransaction wallettransaction = a85Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        g37.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (w85Var = cVar.o) != null) {
            w85Var.h(wallettransaction);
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
