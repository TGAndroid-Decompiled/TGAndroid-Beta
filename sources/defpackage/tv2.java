package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class tv2 implements Runnable {
    public final byte a;
    public final pw2 b;

    public tv2(pw2 pw2Var, byte b) {
        this.a = b;
        this.b = pw2Var;
    }

    private final void a() {
        pw2 pw2Var = this.b;
        if (pw2Var.f0.isEmpty() && !pw2Var.h) {
            pw2Var.A(0L, true);
            return;
        }
        synchronized (pw2Var.c) {
            pw2Var.b = false;
        }
    }

    private final void b() {
        pw2 pw2Var = this.b;
        synchronized (pw2Var.c) {
            pw2Var.b = false;
        }
        pw2Var.getNotificationCenter().k(kr7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                pw2 pw2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (yfc.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == pw2Var.currentAccount) {
                                            pw2Var.a = account;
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
                if (pw2Var.getUserConfig().o()) {
                    synchronized (pw2Var.c) {
                        if (!pw2Var.b) {
                            pw2Var.b = true;
                            Utilities.d.c(new tv2(pw2Var, (byte) 5));
                        }
                    }
                    if (pw2Var.a == null) {
                        try {
                            Account account2 = new Account("" + pw2Var.getUserConfig().e(), "org.telegram.messenger");
                            pw2Var.a = account2;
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
                pw2 pw2Var2 = this.b;
                if (r11.a) {
                    zd4.b("force import contacts");
                }
                pw2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                pw2 pw2Var3 = this.b;
                if (pw2Var3.e()) {
                    if (r11.a) {
                        zd4.b("detected contacts change");
                    }
                    pw2Var3.F(pw2.q(pw2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                pw2 pw2Var4 = this.b;
                pw2Var4.s = false;
                pw2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                pw2 pw2Var5 = this.b;
                try {
                    if (pw2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new nw2(pw2Var5));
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
                ui7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.c(new uh7(messagesStorage, true, (byte) 0));
                return;
            default:
                pw2 pw2Var6 = this.b;
                pw2Var6.n = true;
                pw2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
