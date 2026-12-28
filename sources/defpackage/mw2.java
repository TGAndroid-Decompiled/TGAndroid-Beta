package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class mw2 implements Runnable {
    public final byte a;
    public final hx2 b;

    public mw2(hx2 hx2Var, byte b) {
        this.a = b;
        this.b = hx2Var;
    }

    private final void a() {
        hx2 hx2Var = this.b;
        if (hx2Var.i0.isEmpty() && !hx2Var.h) {
            hx2Var.A(0L, true);
            return;
        }
        synchronized (hx2Var.c) {
            hx2Var.b = false;
        }
    }

    private final void b() {
        hx2 hx2Var = this.b;
        synchronized (hx2Var.c) {
            hx2Var.b = false;
        }
        hx2Var.getNotificationCenter().k(yv7.N, new Object[0]);
    }

    @Override
    public final void run() {
        qzc f;
        switch (this.a) {
            case 0:
                hx2 hx2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (b6f.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == hx2Var.currentAccount) {
                                            hx2Var.a = account;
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
                if (hx2Var.getUserConfig().o()) {
                    synchronized (hx2Var.c) {
                        if (!hx2Var.b) {
                            hx2Var.b = true;
                            Utilities.d.b(new mw2(hx2Var, (byte) 5));
                        }
                    }
                    if (hx2Var.a == null) {
                        try {
                            Account account2 = new Account("" + hx2Var.getUserConfig().e(), "org.telegram.messenger");
                            hx2Var.a = account2;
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
                hx2 hx2Var2 = this.b;
                if (y21.a) {
                    tg4.b("force import contacts");
                }
                hx2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                hx2 hx2Var3 = this.b;
                if (hx2Var3.e()) {
                    if (y21.a) {
                        tg4.b("detected contacts change");
                    }
                    hx2Var3.F(hx2.q(hx2Var3.c0), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                hx2 hx2Var4 = this.b;
                hx2Var4.s = false;
                hx2Var4.q0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                hx2 hx2Var5 = this.b;
                try {
                    if (hx2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new fx2(hx2Var5));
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
                xl7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new tk7(messagesStorage, true, (byte) 0));
                return;
            default:
                hx2 hx2Var6 = this.b;
                hx2Var6.n = true;
                hx2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
