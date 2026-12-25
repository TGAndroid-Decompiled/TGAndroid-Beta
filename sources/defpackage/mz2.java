package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class mz2 implements Runnable {
    public final byte a;
    public final h03 b;

    public mz2(h03 h03Var, byte b) {
        this.a = b;
        this.b = h03Var;
    }

    private final void a() {
        h03 h03Var = this.b;
        if (h03Var.i0.isEmpty() && !h03Var.h) {
            h03Var.A(0L, true);
            return;
        }
        synchronized (h03Var.c) {
            h03Var.b = false;
        }
    }

    private final void b() {
        h03 h03Var = this.b;
        synchronized (h03Var.c) {
            h03Var.b = false;
        }
        h03Var.getNotificationCenter().k(v28.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                h03 h03Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (yuc.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == h03Var.currentAccount) {
                                            h03Var.a = account;
                                        }
                                    }
                                }
                                i2++;
                            } else {
                                try {
                                    accountManager.removeAccount(accountsByType[i], null, null);
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                if (h03Var.getUserConfig().o()) {
                    synchronized (h03Var.c) {
                        if (!h03Var.b) {
                            h03Var.b = true;
                            Utilities.d.b(new mz2(h03Var, (byte) 5));
                        }
                    }
                    if (h03Var.a == null) {
                        try {
                            Account account2 = new Account("" + h03Var.getUserConfig().e(), "org.telegram.messenger");
                            h03Var.a = account2;
                            accountManager.addAccountExplicitly(account2, "", null);
                            return;
                        } catch (Exception unused3) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                h03 h03Var2 = this.b;
                if (e41.a) {
                    rk4.b("force import contacts");
                }
                h03Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                h03 h03Var3 = this.b;
                if (h03Var3.e()) {
                    if (e41.a) {
                        rk4.b("detected contacts change");
                    }
                    h03Var3.F(h03.q(h03Var3.c0), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                h03 h03Var4 = this.b;
                h03Var4.s = false;
                h03Var4.q0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                h03 h03Var5 = this.b;
                try {
                    if (h03.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new f03(h03Var5));
                        return;
                    }
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            case 7:
                b();
                return;
            case 8:
                qs7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new rr7(messagesStorage, true, (byte) 0));
                return;
            default:
                h03 h03Var6 = this.b;
                h03Var6.n = true;
                h03Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
