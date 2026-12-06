package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class rx2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            rx2 rx2Var = ContactsSyncAdapterService.a;
            if (j21.a) {
                if4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            if4.g(e, true);
        }
    }
}
