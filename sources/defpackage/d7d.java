package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class d7d implements Runnable {
    public final byte a;
    public final VoIPService b;

    public d7d(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override
    public final void run() {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                VoIPService.Z0(voIPService);
                return;
            case 1:
                VoIPService.n0(voIPService);
                return;
            case 2:
                VoIPService.I(voIPService);
                return;
            case 3:
                VoIPService.S(voIPService);
                return;
            case 4:
                VoIPService.G(voIPService);
                return;
            case 5:
                VoIPService.f0(voIPService);
                return;
            case 6:
                VoIPService.o1(voIPService);
                return;
            case 7:
                VoIPService.Z(voIPService);
                return;
            case 8:
                VoIPService.N0(voIPService);
                return;
            case 9:
                VoIPService.a(voIPService);
                return;
            case 10:
                VoIPService.k0(voIPService);
                return;
            case 11:
                VoIPService.g1(voIPService);
                return;
            case 12:
                VoIPService.p0(voIPService);
                return;
            case 13:
                VoIPService.f(voIPService);
                return;
            case 14:
                VoIPService.Q(voIPService);
                return;
            case 15:
                VoIPService.G0(voIPService);
                return;
            case 16:
                VoIPService.O(voIPService);
                return;
            case 17:
                VoIPService.F0(voIPService);
                return;
            case 18:
                VoIPService.t1(voIPService);
                return;
            case 19:
                VoIPService.e(voIPService);
                return;
            case 20:
                VoIPService.X(voIPService);
                return;
            case 21:
                VoIPService.b(voIPService);
                return;
            case 22:
                VoIPService.r(voIPService);
                return;
            case 23:
                VoIPService.R0(voIPService);
                return;
            case 24:
                VoIPService.C0(voIPService);
                return;
            case 25:
                VoIPService.X0(voIPService);
                return;
            case 26:
                VoIPService.O0(voIPService);
                return;
            case 27:
                VoIPService.R(voIPService);
                return;
            case 28:
                VoIPService.W0(voIPService);
                return;
            default:
                VoIPService.D(voIPService);
                return;
        }
    }
}
