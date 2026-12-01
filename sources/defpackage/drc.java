package defpackage;

import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
public final class drc implements Runnable {
    public final byte a;
    public final VoIPService b;
    public final HashSet c;
    public final String d;

    public drc(VoIPService voIPService, HashSet hashSet, String str, byte b) {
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
                VoIPService.j(voIPService, hashSet, str);
                return;
            default:
                VoIPService.p0(voIPService, hashSet, str);
                return;
        }
    }
}
