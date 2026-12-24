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
import org.telegram.tlgen.TLMethod_toncenter_performApiRequest;
import org.telegram.tlgen.TLMethod_wallet_getTransactionsByMsgHash;
import org.telegram.ui.Wallet.c;
public final class cf5 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final xd5 d;
    public final xd5 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final af5 l = new Runnable(this) {
        public final cf5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final cf5 cf5Var = this.b;
            switch (b) {
                case 0:
                    int i = cf5Var.a;
                    if (cf5Var.f) {
                        StringBuilder k = xyb.k(i, "[gram-wallet-polling] account=", " msg_hash=");
                        k.append(cf5Var.b);
                        k.append(" no answer in 45000 ms");
                        tk4.b(k.toString());
                        cf5Var.g++;
                        if (cf5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(cf5Var.i, true);
                            cf5Var.i = -1;
                        }
                        cf5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = cf5Var.a;
                    if (cf5Var.f && cf5Var.k < 0) {
                        final int i3 = cf5Var.j + 1;
                        cf5Var.j = i3;
                        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                        tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(cf5Var.b) + "&include_actions=false";
                        cf5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new oc((byte) 0), new dyc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                cf5 cf5Var2 = cf5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (cf5Var2.f && cf5Var2.g == i4) {
                                            cf5Var2.i = -1;
                                            cn.r(cf5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(cf5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(cf5Var2.b);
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
                                            tk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                xd5 xd5Var = cf5Var2.d;
                                                c cVar = xd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = xd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    pq7.v1(i5).o4(wallettransactions.users, false);
                                                    pq7.v1(i5).h4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    cf5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (cf5Var2.f && cf5Var2.g == i4) {
                                                cf5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = cf5Var2.b;
                                        if (cf5Var2.f && cf5Var2.j == i4) {
                                            cf5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = cf5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    tk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = j19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tk4.b(p.toString());
                                            }
                                            if (z) {
                                                cf5Var2.c();
                                                return;
                                            }
                                            af5 af5Var = cf5Var2.m;
                                            if (cf5Var2.f) {
                                                cn.r(af5Var);
                                                cn.h3(af5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, pq7.v1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (cf5Var.f) {
                        final int i4 = cf5Var.g + 1;
                        cf5Var.g = i4;
                        TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                        tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(cf5Var.b);
                        cn.h3(cf5Var.l, 45000L);
                        cf5Var.i = ConnectionsManager.getInstance(cf5Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new oc((byte) 0), new dyc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                cf5 cf5Var2 = cf5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (cf5Var2.f && cf5Var2.g == i42) {
                                            cf5Var2.i = -1;
                                            cn.r(cf5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(cf5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(cf5Var2.b);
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
                                            tk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                xd5 xd5Var = cf5Var2.d;
                                                c cVar = xd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = xd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    pq7.v1(i5).o4(wallettransactions.users, false);
                                                    pq7.v1(i5).h4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    cf5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (cf5Var2.f && cf5Var2.g == i42) {
                                                cf5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = cf5Var2.b;
                                        if (cf5Var2.f && cf5Var2.j == i42) {
                                            cf5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = cf5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    tk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = j19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tk4.b(p.toString());
                                            }
                                            if (z) {
                                                cf5Var2.c();
                                                return;
                                            }
                                            af5 af5Var = cf5Var2.m;
                                            if (cf5Var2.f) {
                                                cn.r(af5Var);
                                                cn.h3(af5Var, 10000L);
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
    public final af5 m = new Runnable(this) {
        public final cf5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final cf5 cf5Var = this.b;
            switch (b) {
                case 0:
                    int i = cf5Var.a;
                    if (cf5Var.f) {
                        StringBuilder k = xyb.k(i, "[gram-wallet-polling] account=", " msg_hash=");
                        k.append(cf5Var.b);
                        k.append(" no answer in 45000 ms");
                        tk4.b(k.toString());
                        cf5Var.g++;
                        if (cf5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(cf5Var.i, true);
                            cf5Var.i = -1;
                        }
                        cf5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = cf5Var.a;
                    if (cf5Var.f && cf5Var.k < 0) {
                        final int i3 = cf5Var.j + 1;
                        cf5Var.j = i3;
                        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                        tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(cf5Var.b) + "&include_actions=false";
                        cf5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new oc((byte) 0), new dyc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                cf5 cf5Var2 = cf5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (cf5Var2.f && cf5Var2.g == i42) {
                                            cf5Var2.i = -1;
                                            cn.r(cf5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(cf5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(cf5Var2.b);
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
                                            tk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                xd5 xd5Var = cf5Var2.d;
                                                c cVar = xd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = xd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    pq7.v1(i5).o4(wallettransactions.users, false);
                                                    pq7.v1(i5).h4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    cf5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (cf5Var2.f && cf5Var2.g == i42) {
                                                cf5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = cf5Var2.b;
                                        if (cf5Var2.f && cf5Var2.j == i42) {
                                            cf5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = cf5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    tk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = j19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tk4.b(p.toString());
                                            }
                                            if (z) {
                                                cf5Var2.c();
                                                return;
                                            }
                                            af5 af5Var = cf5Var2.m;
                                            if (cf5Var2.f) {
                                                cn.r(af5Var);
                                                cn.h3(af5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, pq7.v1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (cf5Var.f) {
                        final int i4 = cf5Var.g + 1;
                        cf5Var.g = i4;
                        TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                        tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(cf5Var.b);
                        cn.h3(cf5Var.l, 45000L);
                        cf5Var.i = ConnectionsManager.getInstance(cf5Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new oc((byte) 0), new dyc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                cf5 cf5Var2 = cf5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (cf5Var2.f && cf5Var2.g == i42) {
                                            cf5Var2.i = -1;
                                            cn.r(cf5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(cf5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(cf5Var2.b);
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
                                            tk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                xd5 xd5Var = cf5Var2.d;
                                                c cVar = xd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = xd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    pq7.v1(i5).o4(wallettransactions.users, false);
                                                    pq7.v1(i5).h4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    cf5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (cf5Var2.f && cf5Var2.g == i42) {
                                                cf5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = cf5Var2.b;
                                        if (cf5Var2.f && cf5Var2.j == i42) {
                                            cf5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = cf5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    tk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = j19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tk4.b(p.toString());
                                            }
                                            if (z) {
                                                cf5Var2.c();
                                                return;
                                            }
                                            af5 af5Var = cf5Var2.m;
                                            if (cf5Var2.f) {
                                                cn.r(af5Var);
                                                cn.h3(af5Var, 10000L);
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
    public final af5 n = new Runnable(this) {
        public final cf5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final cf5 cf5Var = this.b;
            switch (b) {
                case 0:
                    int i = cf5Var.a;
                    if (cf5Var.f) {
                        StringBuilder k = xyb.k(i, "[gram-wallet-polling] account=", " msg_hash=");
                        k.append(cf5Var.b);
                        k.append(" no answer in 45000 ms");
                        tk4.b(k.toString());
                        cf5Var.g++;
                        if (cf5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(cf5Var.i, true);
                            cf5Var.i = -1;
                        }
                        cf5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = cf5Var.a;
                    if (cf5Var.f && cf5Var.k < 0) {
                        final int i3 = cf5Var.j + 1;
                        cf5Var.j = i3;
                        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                        tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(cf5Var.b) + "&include_actions=false";
                        cf5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new oc((byte) 0), new dyc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                cf5 cf5Var2 = cf5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (cf5Var2.f && cf5Var2.g == i42) {
                                            cf5Var2.i = -1;
                                            cn.r(cf5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(cf5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(cf5Var2.b);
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
                                            tk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                xd5 xd5Var = cf5Var2.d;
                                                c cVar = xd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = xd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    pq7.v1(i5).o4(wallettransactions.users, false);
                                                    pq7.v1(i5).h4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    cf5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (cf5Var2.f && cf5Var2.g == i42) {
                                                cf5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = cf5Var2.b;
                                        if (cf5Var2.f && cf5Var2.j == i42) {
                                            cf5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = cf5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    tk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = j19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tk4.b(p.toString());
                                            }
                                            if (z) {
                                                cf5Var2.c();
                                                return;
                                            }
                                            af5 af5Var = cf5Var2.m;
                                            if (cf5Var2.f) {
                                                cn.r(af5Var);
                                                cn.h3(af5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, pq7.v1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (cf5Var.f) {
                        final int i4 = cf5Var.g + 1;
                        cf5Var.g = i4;
                        TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                        tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(cf5Var.b);
                        cn.h3(cf5Var.l, 45000L);
                        cf5Var.i = ConnectionsManager.getInstance(cf5Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new oc((byte) 0), new dyc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                cf5 cf5Var2 = cf5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (cf5Var2.f && cf5Var2.g == i42) {
                                            cf5Var2.i = -1;
                                            cn.r(cf5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(cf5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(cf5Var2.b);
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
                                            tk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                xd5 xd5Var = cf5Var2.d;
                                                c cVar = xd5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = xd5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    pq7.v1(i5).o4(wallettransactions.users, false);
                                                    pq7.v1(i5).h4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    cf5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (cf5Var2.f && cf5Var2.g == i42) {
                                                cf5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = cf5Var2.b;
                                        if (cf5Var2.f && cf5Var2.j == i42) {
                                            cf5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = cf5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    tk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = j19.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                tk4.b(p.toString());
                                            }
                                            if (z) {
                                                cf5Var2.c();
                                                return;
                                            }
                                            af5 af5Var = cf5Var2.m;
                                            if (cf5Var2.f) {
                                                cn.r(af5Var);
                                                cn.h3(af5Var, 10000L);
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

    public cf5(int i, String str, String str2, xd5 xd5Var, xd5 xd5Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = xd5Var;
        this.e = xd5Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        te5 te5Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            tk4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = j19.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            dg9.s(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = j19.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        j19.A(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        tk4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        xd5 xd5Var = this.e;
        c cVar = xd5Var.a;
        TL_wallet.walletTransaction wallettransaction = xd5Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        yz6.v(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (te5Var = cVar.o) != null) {
            te5Var.i(wallettransaction);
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
        cn.h3(this.n, j);
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        cn.r(this.n);
        cn.r(this.l);
        cn.r(this.m);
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
