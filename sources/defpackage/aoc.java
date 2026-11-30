package defpackage;

import org.telegram.messenger.voip.VoIPService;
public final class aoc implements Runnable {
    public final byte a;
    public final VoIPService b;

    public aoc(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override
    public final void run() {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                VoIPService.a1(voIPService);
                return;
            case 1:
                VoIPService.H(voIPService);
                return;
            case 2:
                VoIPService.S(voIPService);
                return;
            case 3:
                VoIPService.F(voIPService);
                return;
            case 4:
                VoIPService.e0(voIPService);
                return;
            case 5:
                VoIPService.o1(voIPService);
                return;
            case 6:
                VoIPService.Y(voIPService);
                return;
            case 7:
                VoIPService.O0(voIPService);
                return;
            case 8:
                VoIPService.a(voIPService);
                return;
            case 9:
                VoIPService.j0(voIPService);
                return;
            case 10:
                VoIPService.h1(voIPService);
                return;
            case 11:
                VoIPService.o0(voIPService);
                return;
            case 12:
                VoIPService.f(voIPService);
                return;
            case 13:
                VoIPService.Q(voIPService);
                return;
            case 14:
                VoIPService.G0(voIPService);
                return;
            case 15:
                VoIPService.N(voIPService);
                return;
            case 16:
                VoIPService.F0(voIPService);
                return;
            case 17:
                VoIPService.t1(voIPService);
                return;
            case 18:
                VoIPService.e(voIPService);
                return;
            case 19:
                VoIPService.W(voIPService);
                return;
            case 20:
                VoIPService.b(voIPService);
                return;
            case 21:
                VoIPService.q(voIPService);
                return;
            case 22:
                VoIPService.S0(voIPService);
                return;
            case 23:
                VoIPService.C0(voIPService);
                return;
            case 24:
                VoIPService.Y0(voIPService);
                return;
            case 25:
                VoIPService.P0(voIPService);
                return;
            case 26:
                VoIPService.R(voIPService);
                return;
            case 27:
                VoIPService.X0(voIPService);
                return;
            case 28:
                VoIPService.C(voIPService);
                return;
            default:
                VoIPService.l0(voIPService);
                return;
        }
    }
}
