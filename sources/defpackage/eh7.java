package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class eh7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public eh7(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.c = true;
            TL_account.getSavedMusicIds getsavedmusicids = new TL_account.getSavedMusicIds();
            getsavedmusicids.hash = 0L;
            ConnectionsManager.getInstance(i).sendRequest(getsavedmusicids, new p55(this, (byte) 14));
        }
    }
}
