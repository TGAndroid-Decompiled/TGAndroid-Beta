package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class cy2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            cy2 cy2Var = ContactsSyncAdapterService.a;
            if (l21.a) {
                zf4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            zf4.g(e, true);
        }
    }
}
