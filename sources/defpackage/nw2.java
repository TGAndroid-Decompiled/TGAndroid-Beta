package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class nw2 implements Runnable {
    public final byte a;
    public final jx2 b;

    public nw2(jx2 jx2Var, byte b) {
        this.a = b;
        this.b = jx2Var;
    }

    private final void a() {
        jx2 jx2Var = this.b;
        if (jx2Var.f0.isEmpty() && !jx2Var.h) {
            jx2Var.A(0L, true);
            return;
        }
        synchronized (jx2Var.c) {
            jx2Var.b = false;
        }
    }

    private final void b() {
        jx2 jx2Var = this.b;
        synchronized (jx2Var.c) {
            jx2Var.b = false;
        }
        jx2Var.getNotificationCenter().k(es7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                jx2 jx2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (ygc.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == jx2Var.currentAccount) {
                                            jx2Var.a = account;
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
                if (jx2Var.getUserConfig().o()) {
                    synchronized (jx2Var.c) {
                        if (!jx2Var.b) {
                            jx2Var.b = true;
                            Utilities.d.b(new nw2(jx2Var, (byte) 5));
                        }
                    }
                    if (jx2Var.a == null) {
                        try {
                            Account account2 = new Account("" + jx2Var.getUserConfig().e(), "org.telegram.messenger");
                            jx2Var.a = account2;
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
                jx2 jx2Var2 = this.b;
                if (e21.a) {
                    ve4.b("force import contacts");
                }
                jx2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                jx2 jx2Var3 = this.b;
                if (jx2Var3.e()) {
                    if (e21.a) {
                        ve4.b("detected contacts change");
                    }
                    jx2Var3.F(jx2.q(jx2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                jx2 jx2Var4 = this.b;
                jx2Var4.s = false;
                jx2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                jx2 jx2Var5 = this.b;
                try {
                    if (jx2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new hx2(jx2Var5));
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
                pj7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new pi7(messagesStorage, true, (byte) 0));
                return;
            default:
                jx2 jx2Var6 = this.b;
                jx2Var6.n = true;
                jx2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
