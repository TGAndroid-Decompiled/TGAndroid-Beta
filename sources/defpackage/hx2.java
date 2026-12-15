package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class hx2 implements Runnable {
    public final byte a;
    public final by2 b;

    public hx2(by2 by2Var, byte b) {
        this.a = b;
        this.b = by2Var;
    }

    private final void a() {
        by2 by2Var = this.b;
        if (by2Var.f0.isEmpty() && !by2Var.h) {
            by2Var.A(0L, true);
            return;
        }
        synchronized (by2Var.c) {
            by2Var.b = false;
        }
    }

    private final void b() {
        by2 by2Var = this.b;
        synchronized (by2Var.c) {
            by2Var.b = false;
        }
        by2Var.getNotificationCenter().k(uv7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                by2 by2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (ilc.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == by2Var.currentAccount) {
                                            by2Var.a = account;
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
                if (by2Var.getUserConfig().o()) {
                    synchronized (by2Var.c) {
                        if (!by2Var.b) {
                            by2Var.b = true;
                            Utilities.d.b(new hx2(by2Var, (byte) 5));
                        }
                    }
                    if (by2Var.a == null) {
                        try {
                            Account account2 = new Account("" + by2Var.getUserConfig().e(), "org.telegram.messenger");
                            by2Var.a = account2;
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
                by2 by2Var2 = this.b;
                if (o21.a) {
                    cg4.b("force import contacts");
                }
                by2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                by2 by2Var3 = this.b;
                if (by2Var3.e()) {
                    if (o21.a) {
                        cg4.b("detected contacts change");
                    }
                    by2Var3.F(by2.q(by2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                by2 by2Var4 = this.b;
                by2Var4.s = false;
                by2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                by2 by2Var5 = this.b;
                try {
                    if (by2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new zx2(by2Var5));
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
                cm7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new cl7(messagesStorage, true, (byte) 0));
                return;
            default:
                by2 by2Var6 = this.b;
                by2Var6.n = true;
                by2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
