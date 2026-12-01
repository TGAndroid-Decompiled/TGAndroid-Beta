package defpackage;

import android.accounts.Account;
import android.accounts.OperationCanceledException;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import org.telegram.messenger.ContactsSyncAdapterService;
public final class tw2 extends AbstractThreadedSyncAdapter {
    @Override
    public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        try {
            tw2 tw2Var = ContactsSyncAdapterService.a;
            if (r11.a) {
                ae4.b("performSync: " + account.toString());
            }
        } catch (OperationCanceledException e) {
            ae4.g(e, true);
        }
    }
}
