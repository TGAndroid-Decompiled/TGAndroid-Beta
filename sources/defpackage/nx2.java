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
            if (z21.a) {
                ug4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            ug4.g(e, true);
        }
    }
}
