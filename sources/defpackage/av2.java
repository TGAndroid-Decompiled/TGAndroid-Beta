package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class av2 implements Runnable {
    public final byte a;
    public final wv2 b;

    public av2(wv2 wv2Var, byte b) {
        this.a = b;
        this.b = wv2Var;
    }

    private final void a() {
        wv2 wv2Var = this.b;
        if (wv2Var.f0.isEmpty() && !wv2Var.h) {
            wv2Var.A(0L, true);
            return;
        }
        synchronized (wv2Var.c) {
            wv2Var.b = false;
        }
    }

    private final void b() {
        wv2 wv2Var = this.b;
        synchronized (wv2Var.c) {
            wv2Var.b = false;
        }
        wv2Var.getNotificationCenter().k(lq7.N, new Object[0]);
    }

    @Override
    public final void run() {
        TLRPC.User f;
        switch (this.a) {
            case 0:
                wv2 wv2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                if (wec.h(i2).f() != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == wv2Var.currentAccount) {
                                            wv2Var.a = account;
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
                if (wv2Var.getUserConfig().o()) {
                    synchronized (wv2Var.c) {
                        if (!wv2Var.b) {
                            wv2Var.b = true;
                            Utilities.d.c(new av2(wv2Var, (byte) 5));
                        }
                    }
                    if (wv2Var.a == null) {
                        try {
                            Account account2 = new Account("" + wv2Var.getUserConfig().e(), "org.telegram.messenger");
                            wv2Var.a = account2;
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
                wv2 wv2Var2 = this.b;
                if (g11.a) {
                    ed4.b("force import contacts");
                }
                wv2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                wv2 wv2Var3 = this.b;
                if (wv2Var3.e()) {
                    if (g11.a) {
                        ed4.b("detected contacts change");
                    }
                    wv2Var3.F(wv2.q(wv2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                wv2 wv2Var4 = this.b;
                wv2Var4.s = false;
                wv2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                wv2 wv2Var5 = this.b;
                try {
                    if (wv2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new uv2(wv2Var5));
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
                uh7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.c(new ug7(messagesStorage, true, (byte) 0));
                return;
            default:
                wv2 wv2Var6 = this.b;
                wv2Var6.n = true;
                wv2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
