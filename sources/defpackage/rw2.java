package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class rw2 implements Runnable {
    public final byte a;
    public final nx2 b;

    public rw2(nx2 nx2Var, byte b) {
        this.a = b;
        this.b = nx2Var;
    }

    private final void a() {
        nx2 nx2Var = this.b;
        if (nx2Var.f0.isEmpty() && !nx2Var.h) {
            nx2Var.A(0L, true);
            return;
        }
        synchronized (nx2Var.c) {
            nx2Var.b = false;
        }
    }

    private final void b() {
        nx2 nx2Var = this.b;
        synchronized (nx2Var.c) {
            nx2Var.b = false;
        }
        nx2Var.getNotificationCenter().k(yt7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                nx2 nx2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (uic.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == nx2Var.currentAccount) {
                                            nx2Var.a = account;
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
                if (nx2Var.getUserConfig().o()) {
                    synchronized (nx2Var.c) {
                        if (!nx2Var.b) {
                            nx2Var.b = true;
                            Utilities.d.b(new rw2(nx2Var, (byte) 5));
                        }
                    }
                    if (nx2Var.a == null) {
                        try {
                            Account account2 = new Account("" + nx2Var.getUserConfig().e(), "org.telegram.messenger");
                            nx2Var.a = account2;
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
                nx2 nx2Var2 = this.b;
                if (j21.a) {
                    if4.b("force import contacts");
                }
                nx2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                nx2 nx2Var3 = this.b;
                if (nx2Var3.e()) {
                    if (j21.a) {
                        if4.b("detected contacts change");
                    }
                    nx2Var3.F(nx2.q(nx2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                nx2 nx2Var4 = this.b;
                nx2Var4.s = false;
                nx2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                nx2 nx2Var5 = this.b;
                try {
                    if (nx2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new lx2(nx2Var5));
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
                gk7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new fj7(messagesStorage, true, (byte) 0));
                return;
            default:
                nx2 nx2Var6 = this.b;
                nx2Var6.n = true;
                nx2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
