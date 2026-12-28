package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class lx2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            lx2 lx2Var = ContactsSyncAdapterService.a;
            if (y21.a) {
                tg4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            tg4.g(e, true);
        }
    }
}
