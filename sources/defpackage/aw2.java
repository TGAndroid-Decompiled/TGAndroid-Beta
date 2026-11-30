package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class aw2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            aw2 aw2Var = ContactsSyncAdapterService.a;
            if (g11.a) {
                ed4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            ed4.g(e, true);
        }
    }
}
