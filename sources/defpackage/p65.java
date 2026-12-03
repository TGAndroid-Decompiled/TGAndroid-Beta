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
public final class p65 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final l55 d;
    public final l55 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final n65 l = new Runnable(this) {
        public final p65 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final p65 p65Var = this.b;
            switch (b) {
                case 0:
                    int i = p65Var.a;
                    if (p65Var.f) {
                        StringBuilder m = cn9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(p65Var.b);
                        m.append(" no answer in 45000 ms");
                        ue4.b(m.toString());
                        p65Var.g++;
                        if (p65Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(p65Var.i, true);
                            p65Var.i = -1;
                        }
                        p65Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = p65Var.a;
                    if (p65Var.f && p65Var.k < 0) {
                        final int i3 = p65Var.j + 1;
                        p65Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(p65Var.b) + "&include_actions=false";
                        p65Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new pc((byte) 0), new iic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                p65 p65Var2 = p65Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (p65Var2.f && p65Var2.g == i4) {
                                            p65Var2.i = -1;
                                            ol.r(p65Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(p65Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(p65Var2.b);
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
                                            ue4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                l55 l55Var = p65Var2.d;
                                                c cVar = l55Var.a;
                                                TL_wallet.walletTransaction wallettransaction = l55Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    yg7.s1(i5).i4(wallettransactions.users, false);
                                                    yg7.s1(i5).b4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    p65Var2.c();
                                                    return;
                                                }
                                            }
                                            if (p65Var2.f && p65Var2.g == i4) {
                                                p65Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = p65Var2.b;
                                        if (p65Var2.f && p65Var2.j == i4) {
                                            p65Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = p65Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    ue4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = np8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ue4.b(p.toString());
                                            }
                                            if (z) {
                                                p65Var2.c();
                                                return;
                                            }
                                            n65 n65Var = p65Var2.m;
                                            if (p65Var2.f) {
                                                ol.r(n65Var);
                                                ol.e3(n65Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, yg7.s1(i2).s3, 0);
                        return;
                    }
                    return;
                default:
                    if (p65Var.f) {
                        final int i4 = p65Var.g + 1;
                        p65Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(p65Var.b);
                        ol.e3(p65Var.l, 45000L);
                        p65Var.i = ConnectionsManager.getInstance(p65Var.a).sendRequestTyped(gettransactionsbymsghash, new pc((byte) 0), new iic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                p65 p65Var2 = p65Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (p65Var2.f && p65Var2.g == i42) {
                                            p65Var2.i = -1;
                                            ol.r(p65Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(p65Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(p65Var2.b);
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
                                            ue4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                l55 l55Var = p65Var2.d;
                                                c cVar = l55Var.a;
                                                TL_wallet.walletTransaction wallettransaction = l55Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    yg7.s1(i5).i4(wallettransactions.users, false);
                                                    yg7.s1(i5).b4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    p65Var2.c();
                                                    return;
                                                }
                                            }
                                            if (p65Var2.f && p65Var2.g == i42) {
                                                p65Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = p65Var2.b;
                                        if (p65Var2.f && p65Var2.j == i42) {
                                            p65Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = p65Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    ue4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = np8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ue4.b(p.toString());
                                            }
                                            if (z) {
                                                p65Var2.c();
                                                return;
                                            }
                                            n65 n65Var = p65Var2.m;
                                            if (p65Var2.f) {
                                                ol.r(n65Var);
                                                ol.e3(n65Var, 10000L);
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
    public final n65 m = new Runnable(this) {
        public final p65 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final p65 p65Var = this.b;
            switch (b) {
                case 0:
                    int i = p65Var.a;
                    if (p65Var.f) {
                        StringBuilder m = cn9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(p65Var.b);
                        m.append(" no answer in 45000 ms");
                        ue4.b(m.toString());
                        p65Var.g++;
                        if (p65Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(p65Var.i, true);
                            p65Var.i = -1;
                        }
                        p65Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = p65Var.a;
                    if (p65Var.f && p65Var.k < 0) {
                        final int i3 = p65Var.j + 1;
                        p65Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(p65Var.b) + "&include_actions=false";
                        p65Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new pc((byte) 0), new iic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                p65 p65Var2 = p65Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (p65Var2.f && p65Var2.g == i42) {
                                            p65Var2.i = -1;
                                            ol.r(p65Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(p65Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(p65Var2.b);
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
                                            ue4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                l55 l55Var = p65Var2.d;
                                                c cVar = l55Var.a;
                                                TL_wallet.walletTransaction wallettransaction = l55Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    yg7.s1(i5).i4(wallettransactions.users, false);
                                                    yg7.s1(i5).b4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    p65Var2.c();
                                                    return;
                                                }
                                            }
                                            if (p65Var2.f && p65Var2.g == i42) {
                                                p65Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = p65Var2.b;
                                        if (p65Var2.f && p65Var2.j == i42) {
                                            p65Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = p65Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    ue4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = np8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ue4.b(p.toString());
                                            }
                                            if (z) {
                                                p65Var2.c();
                                                return;
                                            }
                                            n65 n65Var = p65Var2.m;
                                            if (p65Var2.f) {
                                                ol.r(n65Var);
                                                ol.e3(n65Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, yg7.s1(i2).s3, 0);
                        return;
                    }
                    return;
                default:
                    if (p65Var.f) {
                        final int i4 = p65Var.g + 1;
                        p65Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(p65Var.b);
                        ol.e3(p65Var.l, 45000L);
                        p65Var.i = ConnectionsManager.getInstance(p65Var.a).sendRequestTyped(gettransactionsbymsghash, new pc((byte) 0), new iic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                p65 p65Var2 = p65Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (p65Var2.f && p65Var2.g == i42) {
                                            p65Var2.i = -1;
                                            ol.r(p65Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(p65Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(p65Var2.b);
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
                                            ue4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                l55 l55Var = p65Var2.d;
                                                c cVar = l55Var.a;
                                                TL_wallet.walletTransaction wallettransaction = l55Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    yg7.s1(i5).i4(wallettransactions.users, false);
                                                    yg7.s1(i5).b4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    p65Var2.c();
                                                    return;
                                                }
                                            }
                                            if (p65Var2.f && p65Var2.g == i42) {
                                                p65Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = p65Var2.b;
                                        if (p65Var2.f && p65Var2.j == i42) {
                                            p65Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = p65Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    ue4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = np8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ue4.b(p.toString());
                                            }
                                            if (z) {
                                                p65Var2.c();
                                                return;
                                            }
                                            n65 n65Var = p65Var2.m;
                                            if (p65Var2.f) {
                                                ol.r(n65Var);
                                                ol.e3(n65Var, 10000L);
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
    public final n65 n = new Runnable(this) {
        public final p65 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final p65 p65Var = this.b;
            switch (b) {
                case 0:
                    int i = p65Var.a;
                    if (p65Var.f) {
                        StringBuilder m = cn9.m(i, "[gram-wallet-polling] account=", " msg_hash=");
                        m.append(p65Var.b);
                        m.append(" no answer in 45000 ms");
                        ue4.b(m.toString());
                        p65Var.g++;
                        if (p65Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(p65Var.i, true);
                            p65Var.i = -1;
                        }
                        p65Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = p65Var.a;
                    if (p65Var.f && p65Var.k < 0) {
                        final int i3 = p65Var.j + 1;
                        p65Var.j = i3;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/traces";
                        performapirequest.query = "msg_hash=" + Uri.encode(p65Var.b) + "&include_actions=false";
                        p65Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new pc((byte) 0), new iic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                p65 p65Var2 = p65Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (p65Var2.f && p65Var2.g == i42) {
                                            p65Var2.i = -1;
                                            ol.r(p65Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(p65Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(p65Var2.b);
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
                                            ue4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                l55 l55Var = p65Var2.d;
                                                c cVar = l55Var.a;
                                                TL_wallet.walletTransaction wallettransaction = l55Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    yg7.s1(i5).i4(wallettransactions.users, false);
                                                    yg7.s1(i5).b4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    p65Var2.c();
                                                    return;
                                                }
                                            }
                                            if (p65Var2.f && p65Var2.g == i42) {
                                                p65Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = p65Var2.b;
                                        if (p65Var2.f && p65Var2.j == i42) {
                                            p65Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = p65Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    ue4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = np8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ue4.b(p.toString());
                                            }
                                            if (z) {
                                                p65Var2.c();
                                                return;
                                            }
                                            n65 n65Var = p65Var2.m;
                                            if (p65Var2.f) {
                                                ol.r(n65Var);
                                                ol.e3(n65Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, yg7.s1(i2).s3, 0);
                        return;
                    }
                    return;
                default:
                    if (p65Var.f) {
                        final int i4 = p65Var.g + 1;
                        p65Var.g = i4;
                        TL_wallet.getTransactionsByMsgHash gettransactionsbymsghash = new TL_wallet.getTransactionsByMsgHash();
                        gettransactionsbymsghash.msg_hash.add(p65Var.b);
                        ol.e3(p65Var.l, 45000L);
                        p65Var.i = ConnectionsManager.getInstance(p65Var.a).sendRequestTyped(gettransactionsbymsghash, new pc((byte) 0), new iic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                p65 p65Var2 = p65Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (p65Var2.f && p65Var2.g == i42) {
                                            p65Var2.i = -1;
                                            ol.r(p65Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(p65Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(p65Var2.b);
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
                                            ue4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                l55 l55Var = p65Var2.d;
                                                c cVar = l55Var.a;
                                                TL_wallet.walletTransaction wallettransaction = l55Var.b;
                                                int i5 = cVar.a;
                                                c.o(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    yg7.s1(i5).i4(wallettransactions.users, false);
                                                    yg7.s1(i5).b4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.M();
                                                    p65Var2.c();
                                                    return;
                                                }
                                            }
                                            if (p65Var2.f && p65Var2.g == i42) {
                                                p65Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = p65Var2.b;
                                        if (p65Var2.f && p65Var2.j == i42) {
                                            p65Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = p65Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    ue4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = np8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                ue4.b(p.toString());
                                            }
                                            if (z) {
                                                p65Var2.c();
                                                return;
                                            }
                                            n65 n65Var = p65Var2.m;
                                            if (p65Var2.f) {
                                                ol.r(n65Var);
                                                ol.e3(n65Var, 10000L);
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

    public p65(int i, String str, String str2, l55 l55Var, l55 l55Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = l55Var;
        this.e = l55Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        g65 g65Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            ue4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = np8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            cn9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = np8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        np8.z(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        ue4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        l55 l55Var = this.e;
        c cVar = l55Var.a;
        TL_wallet.walletTransaction wallettransaction = l55Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        my6.u(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.S(sb.toString());
        wallettransaction.id = str2;
        cVar.g(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (g65Var = cVar.o) != null) {
            g65Var.h(wallettransaction);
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
        ol.e3(this.n, j);
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        ol.r(this.n);
        ol.r(this.l);
        ol.r(this.m);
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
