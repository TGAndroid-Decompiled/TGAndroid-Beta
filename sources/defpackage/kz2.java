package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class kz2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            kz2 kz2Var = ContactsSyncAdapterService.a;
            if (g31.a) {
                pj4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            pj4.g(e, true);
        }
    }
}
