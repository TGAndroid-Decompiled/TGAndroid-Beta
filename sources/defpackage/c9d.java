package defpackage;

import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
public final class c9d implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final HashSet c;
    public final String d;

    public c9d(VoIPService voIPService, HashSet hashSet, String str, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = hashSet;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        HashSet hashSet = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                VoIPService.k(voIPService, hashSet, str);
                return;
            default:
                VoIPService.q0(voIPService, hashSet, str);
                return;
        }
    }
}
