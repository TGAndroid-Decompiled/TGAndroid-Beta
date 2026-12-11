package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class uw2 implements Runnable {
    public final byte a;
    public final px2 b;

    public uw2(px2 px2Var, byte b) {
        this.a = b;
        this.b = px2Var;
    }

    private final void a() {
        px2 px2Var = this.b;
        if (px2Var.f0.isEmpty() && !px2Var.h) {
            px2Var.A(0L, true);
            return;
        }
        synchronized (px2Var.c) {
            px2Var.b = false;
        }
    }

    private final void b() {
        px2 px2Var = this.b;
        synchronized (px2Var.c) {
            px2Var.b = false;
        }
        px2Var.getNotificationCenter().k(ru7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                px2 px2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (djc.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == px2Var.currentAccount) {
                                            px2Var.a = account;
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
                if (px2Var.getUserConfig().o()) {
                    synchronized (px2Var.c) {
                        if (!px2Var.b) {
                            px2Var.b = true;
                            Utilities.d.b(new uw2(px2Var, (byte) 5));
                        }
                    }
                    if (px2Var.a == null) {
                        try {
                            Account account2 = new Account("" + px2Var.getUserConfig().e(), "org.telegram.messenger");
                            px2Var.a = account2;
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
                px2 px2Var2 = this.b;
                if (o21.a) {
                    lf4.b("force import contacts");
                }
                px2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                px2 px2Var3 = this.b;
                if (px2Var3.e()) {
                    if (o21.a) {
                        lf4.b("detected contacts change");
                    }
                    px2Var3.F(px2.q(px2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                px2 px2Var4 = this.b;
                px2Var4.s = false;
                px2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                px2 px2Var5 = this.b;
                try {
                    if (px2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new nx2(px2Var5));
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
                zk7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new yj7(messagesStorage, true, (byte) 0));
                return;
            default:
                px2 px2Var6 = this.b;
                px2Var6.n = true;
                px2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
