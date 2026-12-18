package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class ly2 implements Runnable {
    public final byte a;
    public final gz2 b;

    public ly2(gz2 gz2Var, byte b) {
        this.a = b;
        this.b = gz2Var;
    }

    private final void a() {
        gz2 gz2Var = this.b;
        if (gz2Var.i0.isEmpty() && !gz2Var.h) {
            gz2Var.A(0L, true);
            return;
        }
        synchronized (gz2Var.c) {
            gz2Var.b = false;
        }
    }

    private final void b() {
        gz2 gz2Var = this.b;
        synchronized (gz2Var.c) {
            gz2Var.b = false;
        }
        gz2Var.getNotificationCenter().k(v18.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                gz2 gz2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (ztc.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == gz2Var.currentAccount) {
                                            gz2Var.a = account;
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
                if (gz2Var.getUserConfig().o()) {
                    synchronized (gz2Var.c) {
                        if (!gz2Var.b) {
                            gz2Var.b = true;
                            Utilities.d.b(new ly2(gz2Var, (byte) 5));
                        }
                    }
                    if (gz2Var.a == null) {
                        try {
                            Account account2 = new Account("" + gz2Var.getUserConfig().e(), "org.telegram.messenger");
                            gz2Var.a = account2;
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
                gz2 gz2Var2 = this.b;
                if (g31.a) {
                    pj4.b("force import contacts");
                }
                gz2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                gz2 gz2Var3 = this.b;
                if (gz2Var3.e()) {
                    if (g31.a) {
                        pj4.b("detected contacts change");
                    }
                    gz2Var3.F(gz2.q(gz2Var3.c0), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                gz2 gz2Var4 = this.b;
                gz2Var4.s = false;
                gz2Var4.q0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                gz2 gz2Var5 = this.b;
                try {
                    if (gz2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new ez2(gz2Var5));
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
                sr7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new tq7(messagesStorage, true, (byte) 0));
                return;
            default:
                gz2 gz2Var6 = this.b;
                gz2Var6.n = true;
                gz2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
