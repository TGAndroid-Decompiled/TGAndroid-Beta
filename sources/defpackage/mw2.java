package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class mw2 implements Runnable {
    public final byte a;
    public final ix2 b;

    public mw2(ix2 ix2Var, byte b) {
        this.a = b;
        this.b = ix2Var;
    }

    private final void a() {
        ix2 ix2Var = this.b;
        if (ix2Var.f0.isEmpty() && !ix2Var.h) {
            ix2Var.A(0L, true);
            return;
        }
        synchronized (ix2Var.c) {
            ix2Var.b = false;
        }
    }

    private final void b() {
        ix2 ix2Var = this.b;
        synchronized (ix2Var.c) {
            ix2Var.b = false;
        }
        ix2Var.getNotificationCenter().k(rt7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                ix2 ix2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (nic.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == ix2Var.currentAccount) {
                                            ix2Var.a = account;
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
                if (ix2Var.getUserConfig().o()) {
                    synchronized (ix2Var.c) {
                        if (!ix2Var.b) {
                            ix2Var.b = true;
                            Utilities.d.b(new mw2(ix2Var, (byte) 5));
                        }
                    }
                    if (ix2Var.a == null) {
                        try {
                            Account account2 = new Account("" + ix2Var.getUserConfig().e(), "org.telegram.messenger");
                            ix2Var.a = account2;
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
                ix2 ix2Var2 = this.b;
                if (e21.a) {
                    ef4.b("force import contacts");
                }
                ix2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                ix2 ix2Var3 = this.b;
                if (ix2Var3.e()) {
                    if (e21.a) {
                        ef4.b("detected contacts change");
                    }
                    ix2Var3.F(ix2.q(ix2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                ix2 ix2Var4 = this.b;
                ix2Var4.s = false;
                ix2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                ix2 ix2Var5 = this.b;
                try {
                    if (ix2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new gx2(ix2Var5));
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
                ak7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new zi7(messagesStorage, true, (byte) 0));
                return;
            default:
                ix2 ix2Var6 = this.b;
                ix2Var6.n = true;
                ix2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
