package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class l03 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            l03 l03Var = ContactsSyncAdapterService.a;
            if (e41.a) {
                rk4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            rk4.g(e, true);
        }
    }
}
