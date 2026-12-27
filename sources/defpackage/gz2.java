package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class gz2 implements Runnable {
    public final byte a;
    public final b03 b;

    public gz2(b03 b03Var, byte b) {
        this.a = b;
        this.b = b03Var;
    }

    private final void a() {
        b03 b03Var = this.b;
        if (b03Var.i0.isEmpty() && !b03Var.h) {
            b03Var.A(0L, true);
            return;
        }
        synchronized (b03Var.c) {
            b03Var.b = false;
        }
    }

    private final void b() {
        b03 b03Var = this.b;
        synchronized (b03Var.c) {
            b03Var.b = false;
        }
        b03Var.getNotificationCenter().k(e38.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                b03 b03Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (mfe.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == b03Var.currentAccount) {
                                            b03Var.a = account;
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
                if (b03Var.getUserConfig().o()) {
                    synchronized (b03Var.c) {
                        if (!b03Var.b) {
                            b03Var.b = true;
                            Utilities.d.b(new gz2(b03Var, (byte) 5));
                        }
                    }
                    if (b03Var.a == null) {
                        try {
                            Account account2 = new Account("" + b03Var.getUserConfig().e(), "org.telegram.messenger");
                            b03Var.a = account2;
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
                b03 b03Var2 = this.b;
                if (a41.a) {
                    mk4.b("force import contacts");
                }
                b03Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                b03 b03Var3 = this.b;
                if (b03Var3.e()) {
                    if (a41.a) {
                        mk4.b("detected contacts change");
                    }
                    b03Var3.F(b03.q(b03Var3.c0), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                b03 b03Var4 = this.b;
                b03Var4.s = false;
                b03Var4.q0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                b03 b03Var5 = this.b;
                try {
                    if (b03.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new zz2(b03Var5));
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
                at7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new zr7(messagesStorage, true, (byte) 0));
                return;
            default:
                b03 b03Var6 = this.b;
                b03Var6.n = true;
                b03Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
