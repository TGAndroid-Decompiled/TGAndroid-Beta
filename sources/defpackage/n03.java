package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class n03 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            n03 n03Var = ContactsSyncAdapterService.a;
            if (g41.a) {
                tk4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            tk4.g(e, true);
        }
    }
}
