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
public final class l85 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final f75 d;
    public final f75 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final j85 l = new Runnable(this) {
        public final l85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final l85 l85Var = this.b;
            switch (b) {
                case 0:
                    int i = l85Var.a;
                    if (l85Var.f) {
                        StringBuilder m = op9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(l85Var.b);
                        m.append(" no answer in 45000 ms");
                        mf4.b(m.toString());
                        l85Var.g++;
                        if (l85Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(l85Var.i, true);
                            l85Var.i = -1;
                        }
                        l85Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = l85Var.a;
                    if (l85Var.f && l85Var.k < 0) {
                        final int i3 = l85Var.j + 1;
                        l85Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(l85Var.b) + "&include_actions=false";
                        l85Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new zkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                l85 l85Var2 = l85Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (l85Var2.f && l85Var2.g == i4) {
                                            l85Var2.i = -1;
                                            bm.r(l85Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(l85Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(l85Var2.b);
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
                                            mf4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                f75 f75Var = l85Var2.d;
                                                c cVar = f75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = f75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    xi7.s1(i5).k4(wallettransactions.users, false);
                                                    xi7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    l85Var2.c();
                                                    return;
                                                }
                                            }
                                            if (l85Var2.f && l85Var2.g == i4) {
                                                l85Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = l85Var2.b;
                                        if (l85Var2.f && l85Var2.j == i4) {
                                            l85Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = l85Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    mf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = js8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mf4.b(p.toString());
                                            }
                                            if (z) {
                                                l85Var2.c();
                                                return;
                                            }
                                            j85 j85Var = l85Var2.m;
                                            if (l85Var2.f) {
                                                bm.r(j85Var);
                                                bm.g3(j85Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, xi7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (l85Var.f) {
                        final int i4 = l85Var.g + 1;
                        l85Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(l85Var.b);
                        bm.g3(l85Var.l, 45000L);
                        l85Var.i = ConnectionsManager.getInstance(l85Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new zkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                l85 l85Var2 = l85Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (l85Var2.f && l85Var2.g == i42) {
                                            l85Var2.i = -1;
                                            bm.r(l85Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(l85Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(l85Var2.b);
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
                                            mf4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                f75 f75Var = l85Var2.d;
                                                c cVar = f75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = f75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    xi7.s1(i5).k4(wallettransactions.users, false);
                                                    xi7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    l85Var2.c();
                                                    return;
                                                }
                                            }
                                            if (l85Var2.f && l85Var2.g == i42) {
                                                l85Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = l85Var2.b;
                                        if (l85Var2.f && l85Var2.j == i42) {
                                            l85Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = l85Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    mf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = js8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mf4.b(p.toString());
                                            }
                                            if (z) {
                                                l85Var2.c();
                                                return;
                                            }
                                            j85 j85Var = l85Var2.m;
                                            if (l85Var2.f) {
                                                bm.r(j85Var);
                                                bm.g3(j85Var, 10000L);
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
    public final j85 m = new Runnable(this) {
        public final l85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final l85 l85Var = this.b;
            switch (b) {
                case 0:
                    int i = l85Var.a;
                    if (l85Var.f) {
                        StringBuilder m = op9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(l85Var.b);
                        m.append(" no answer in 45000 ms");
                        mf4.b(m.toString());
                        l85Var.g++;
                        if (l85Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(l85Var.i, true);
                            l85Var.i = -1;
                        }
                        l85Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = l85Var.a;
                    if (l85Var.f && l85Var.k < 0) {
                        final int i3 = l85Var.j + 1;
                        l85Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(l85Var.b) + "&include_actions=false";
                        l85Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new zkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                l85 l85Var2 = l85Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (l85Var2.f && l85Var2.g == i42) {
                                            l85Var2.i = -1;
                                            bm.r(l85Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(l85Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(l85Var2.b);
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
                                            mf4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                f75 f75Var = l85Var2.d;
                                                c cVar = f75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = f75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    xi7.s1(i5).k4(wallettransactions.users, false);
                                                    xi7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    l85Var2.c();
                                                    return;
                                                }
                                            }
                                            if (l85Var2.f && l85Var2.g == i42) {
                                                l85Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = l85Var2.b;
                                        if (l85Var2.f && l85Var2.j == i42) {
                                            l85Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = l85Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    mf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = js8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mf4.b(p.toString());
                                            }
                                            if (z) {
                                                l85Var2.c();
                                                return;
                                            }
                                            j85 j85Var = l85Var2.m;
                                            if (l85Var2.f) {
                                                bm.r(j85Var);
                                                bm.g3(j85Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, xi7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (l85Var.f) {
                        final int i4 = l85Var.g + 1;
                        l85Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(l85Var.b);
                        bm.g3(l85Var.l, 45000L);
                        l85Var.i = ConnectionsManager.getInstance(l85Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new zkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                l85 l85Var2 = l85Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (l85Var2.f && l85Var2.g == i42) {
                                            l85Var2.i = -1;
                                            bm.r(l85Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(l85Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(l85Var2.b);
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
                                            mf4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                f75 f75Var = l85Var2.d;
                                                c cVar = f75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = f75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    xi7.s1(i5).k4(wallettransactions.users, false);
                                                    xi7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    l85Var2.c();
                                                    return;
                                                }
                                            }
                                            if (l85Var2.f && l85Var2.g == i42) {
                                                l85Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = l85Var2.b;
                                        if (l85Var2.f && l85Var2.j == i42) {
                                            l85Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = l85Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    mf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = js8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mf4.b(p.toString());
                                            }
                                            if (z) {
                                                l85Var2.c();
                                                return;
                                            }
                                            j85 j85Var = l85Var2.m;
                                            if (l85Var2.f) {
                                                bm.r(j85Var);
                                                bm.g3(j85Var, 10000L);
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
    public final j85 n = new Runnable(this) {
        public final l85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final l85 l85Var = this.b;
            switch (b) {
                case 0:
                    int i = l85Var.a;
                    if (l85Var.f) {
                        StringBuilder m = op9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(l85Var.b);
                        m.append(" no answer in 45000 ms");
                        mf4.b(m.toString());
                        l85Var.g++;
                        if (l85Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(l85Var.i, true);
                            l85Var.i = -1;
                        }
                        l85Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = l85Var.a;
                    if (l85Var.f && l85Var.k < 0) {
                        final int i3 = l85Var.j + 1;
                        l85Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(l85Var.b) + "&include_actions=false";
                        l85Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new zkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                l85 l85Var2 = l85Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (l85Var2.f && l85Var2.g == i42) {
                                            l85Var2.i = -1;
                                            bm.r(l85Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(l85Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(l85Var2.b);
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
                                            mf4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                f75 f75Var = l85Var2.d;
                                                c cVar = f75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = f75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    xi7.s1(i5).k4(wallettransactions.users, false);
                                                    xi7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    l85Var2.c();
                                                    return;
                                                }
                                            }
                                            if (l85Var2.f && l85Var2.g == i42) {
                                                l85Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = l85Var2.b;
                                        if (l85Var2.f && l85Var2.j == i42) {
                                            l85Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = l85Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    mf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = js8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mf4.b(p.toString());
                                            }
                                            if (z) {
                                                l85Var2.c();
                                                return;
                                            }
                                            j85 j85Var = l85Var2.m;
                                            if (l85Var2.f) {
                                                bm.r(j85Var);
                                                bm.g3(j85Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, xi7.s1(i2).u3, 0);
                        return;
                    }
                    return;
                default:
                    if (l85Var.f) {
                        final int i4 = l85Var.g + 1;
                        l85Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(l85Var.b);
                        bm.g3(l85Var.l, 45000L);
                        l85Var.i = ConnectionsManager.getInstance(l85Var.a).sendRequestTyped(gettransactionsbymsghash, new tc((byte) 0), new zkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                l85 l85Var2 = l85Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (l85Var2.f && l85Var2.g == i42) {
                                            l85Var2.i = -1;
                                            bm.r(l85Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(l85Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(l85Var2.b);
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
                                            mf4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                f75 f75Var = l85Var2.d;
                                                c cVar = f75Var.a;
                                                TL_wallet.walletTransaction wallettransaction = f75Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    xi7.s1(i5).k4(wallettransactions.users, false);
                                                    xi7.s1(i5).d4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    l85Var2.c();
                                                    return;
                                                }
                                            }
                                            if (l85Var2.f && l85Var2.g == i42) {
                                                l85Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = l85Var2.b;
                                        if (l85Var2.f && l85Var2.j == i42) {
                                            l85Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = l85Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    mf4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = js8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                mf4.b(p.toString());
                                            }
                                            if (z) {
                                                l85Var2.c();
                                                return;
                                            }
                                            j85 j85Var = l85Var2.m;
                                            if (l85Var2.f) {
                                                bm.r(j85Var);
                                                bm.g3(j85Var, 10000L);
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

    public l85(int i, String str, String str2, f75 f75Var, f75 f75Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = f75Var;
        this.e = f75Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        c85 c85Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            mf4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = js8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            op9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = js8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        js8.z(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        mf4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        f75 f75Var = this.e;
        c cVar = f75Var.a;
        TL_wallet.walletTransaction wallettransaction = f75Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        j07.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (c85Var = cVar.o) != null) {
            c85Var.h(wallettransaction);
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
