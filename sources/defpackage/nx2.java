package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class nx2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            nx2 nx2Var = ContactsSyncAdapterService.a;
            if (e21.a) {
                ve4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            ve4.g(e, true);
        }
    }
}
