package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class mx2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            mx2 mx2Var = ContactsSyncAdapterService.a;
            if (d21.a) {
                ve4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            ve4.g(e, true);
        }
    }
}
