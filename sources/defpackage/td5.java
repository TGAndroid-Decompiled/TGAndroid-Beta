package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class td5 {
    public s59 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public sd5 g;
    public TLRPC.GroupCallParticipant h;
    public boolean k;
    public final rd5 i = new Runnable(this) {
        public final td5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            td5 td5Var = this.b;
            switch (b) {
                case 0:
                    td5Var.b.N(0, null);
                    p59 p59Var = td5Var.a;
                    p59Var.N(0, null);
                    s59 s59Var = td5Var.c;
                    if (s59Var != null) {
                        s59Var.setAnimation(p59Var);
                        return;
                    }
                    return;
                case 1:
                    p59 p59Var2 = td5Var.b;
                    int nextInt = Utilities.b.nextInt(100);
                    int i2 = 120;
                    if (nextInt >= 32) {
                        int i3 = 240;
                        if (nextInt >= 64) {
                            i2 = 420;
                            if (nextInt >= 97) {
                                i3 = 540;
                                if (nextInt != 98) {
                                    i2 = 720;
                                }
                            }
                            i = i3;
                        }
                        i = i2;
                        i2 = i3;
                    }
                    p59Var2.K(i2);
                    p59Var2.N(i2 - 1, td5Var.i);
                    p59Var2.H(i);
                    s59 s59Var2 = td5Var.c;
                    if (s59Var2 != null) {
                        s59Var2.setAnimation(p59Var2);
                        td5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    td5Var.e = false;
                    sd5 sd5Var = td5Var.g;
                    if (sd5Var != null) {
                        sd5Var.a();
                    }
                    td5Var.d = false;
                    return;
                default:
                    td5Var.c(true);
                    return;
            }
        }
    };
    public final rd5 j = new Runnable(this) {
        public final td5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            td5 td5Var = this.b;
            switch (b) {
                case 0:
                    td5Var.b.N(0, null);
                    p59 p59Var = td5Var.a;
                    p59Var.N(0, null);
                    s59 s59Var = td5Var.c;
                    if (s59Var != null) {
                        s59Var.setAnimation(p59Var);
                        return;
                    }
                    return;
                case 1:
                    p59 p59Var2 = td5Var.b;
                    int nextInt = Utilities.b.nextInt(100);
                    int i2 = 120;
                    if (nextInt >= 32) {
                        int i3 = 240;
                        if (nextInt >= 64) {
                            i2 = 420;
                            if (nextInt >= 97) {
                                i3 = 540;
                                if (nextInt != 98) {
                                    i2 = 720;
                                }
                            }
                            i = i3;
                        }
                        i = i2;
                        i2 = i3;
                    }
                    p59Var2.K(i2);
                    p59Var2.N(i2 - 1, td5Var.i);
                    p59Var2.H(i);
                    s59 s59Var2 = td5Var.c;
                    if (s59Var2 != null) {
                        s59Var2.setAnimation(p59Var2);
                        td5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    td5Var.e = false;
                    sd5 sd5Var = td5Var.g;
                    if (sd5Var != null) {
                        sd5Var.a();
                    }
                    td5Var.d = false;
                    return;
                default:
                    td5Var.c(true);
                    return;
            }
        }
    };
    public final rd5 l = new Runnable(this) {
        public final td5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            td5 td5Var = this.b;
            switch (b) {
                case 0:
                    td5Var.b.N(0, null);
                    p59 p59Var = td5Var.a;
                    p59Var.N(0, null);
                    s59 s59Var = td5Var.c;
                    if (s59Var != null) {
                        s59Var.setAnimation(p59Var);
                        return;
                    }
                    return;
                case 1:
                    p59 p59Var2 = td5Var.b;
                    int nextInt = Utilities.b.nextInt(100);
                    int i2 = 120;
                    if (nextInt >= 32) {
                        int i3 = 240;
                        if (nextInt >= 64) {
                            i2 = 420;
                            if (nextInt >= 97) {
                                i3 = 540;
                                if (nextInt != 98) {
                                    i2 = 720;
                                }
                            }
                            i = i3;
                        }
                        i = i2;
                        i2 = i3;
                    }
                    p59Var2.K(i2);
                    p59Var2.N(i2 - 1, td5Var.i);
                    p59Var2.H(i);
                    s59 s59Var2 = td5Var.c;
                    if (s59Var2 != null) {
                        s59Var2.setAnimation(p59Var2);
                        td5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    td5Var.e = false;
                    sd5 sd5Var = td5Var.g;
                    if (sd5Var != null) {
                        sd5Var.a();
                    }
                    td5Var.d = false;
                    return;
                default:
                    td5Var.c(true);
                    return;
            }
        }
    };
    public final rd5 m = new Runnable(this) {
        public final td5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            td5 td5Var = this.b;
            switch (b) {
                case 0:
                    td5Var.b.N(0, null);
                    p59 p59Var = td5Var.a;
                    p59Var.N(0, null);
                    s59 s59Var = td5Var.c;
                    if (s59Var != null) {
                        s59Var.setAnimation(p59Var);
                        return;
                    }
                    return;
                case 1:
                    p59 p59Var2 = td5Var.b;
                    int nextInt = Utilities.b.nextInt(100);
                    int i2 = 120;
                    if (nextInt >= 32) {
                        int i3 = 240;
                        if (nextInt >= 64) {
                            i2 = 420;
                            if (nextInt >= 97) {
                                i3 = 540;
                                if (nextInt != 98) {
                                    i2 = 720;
                                }
                            }
                            i = i3;
                        }
                        i = i2;
                        i2 = i3;
                    }
                    p59Var2.K(i2);
                    p59Var2.N(i2 - 1, td5Var.i);
                    p59Var2.H(i);
                    s59 s59Var2 = td5Var.c;
                    if (s59Var2 != null) {
                        s59Var2.setAnimation(p59Var2);
                        td5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    td5Var.e = false;
                    sd5 sd5Var = td5Var.g;
                    if (sd5Var != null) {
                        sd5Var.a();
                    }
                    td5Var.d = false;
                    return;
                default:
                    td5Var.c(true);
                    return;
            }
        }
    };
    public final p59 a = new p59(2131624329, hl.M(24.0f), hl.M(24.0f), true, null);
    public final p59 b = new p59(2131624045, hl.M(15.0f), hl.M(15.0f), true, null);

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            rd5 rd5Var = this.l;
            if (z) {
                hl.r(rd5Var);
            }
            if (!this.e) {
                this.e = true;
                sd5 sd5Var = this.g;
                if (sd5Var != null) {
                    sd5Var.a();
                }
            }
            hl.e3(rd5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        hl.r(this.l);
        hl.r(this.j);
        hl.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        p59 p59Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        boolean K;
        if (this.c != null && (groupCallParticipant = this.h) != null && (p59Var = this.a) != null) {
            if (groupCallParticipant.muted_by_you && !groupCallParticipant.self) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            TLRPC.GroupCallParticipant groupCallParticipant2 = this.h;
            if (elapsedRealtime - groupCallParticipant2.lastVoiceUpdateTime < 500) {
                z3 = groupCallParticipant2.hasVoiceDelayed;
            } else {
                z3 = groupCallParticipant2.hasVoice;
            }
            if (!groupCallParticipant2.self ? !((!groupCallParticipant2.muted || (this.e && z3)) && !z2) : !(VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e && z3))) {
                z4 = true;
            } else {
                z4 = false;
            }
            TLRPC.GroupCallParticipant groupCallParticipant3 = this.h;
            if (((groupCallParticipant3.muted && !this.e) || z2) && !groupCallParticipant3.can_self_unmute && groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                long j = this.h.lastRaiseHandDate;
                long j2 = elapsedRealtime2 - j;
                if (j != 0 && j2 <= 5000) {
                    hl.e3(this.m, 5000 - j2);
                }
                K = p59Var.K(136);
            } else {
                this.c.setAnimation(p59Var);
                p59Var.N(0, null);
                if (z4) {
                    if (this.f) {
                        K = p59Var.K(36);
                    } else {
                        i = 99;
                    }
                } else {
                    i = 69;
                }
                K = p59Var.K(i);
            }
            if (z) {
                if (K) {
                    if (z5) {
                        p59Var.H(99);
                        p59Var.K(136);
                    } else if (z4 && this.f && !z5) {
                        p59Var.H(0);
                        p59Var.K(36);
                    } else if (z4) {
                        p59Var.H(69);
                        p59Var.K(99);
                    } else {
                        p59Var.H(36);
                        p59Var.K(69);
                    }
                    this.c.d();
                    this.c.invalidate();
                }
            } else {
                p59Var.I(p59Var.f - 1, false, true);
                this.c.invalidate();
            }
            this.c.setAnimation(p59Var);
            this.f = z5;
            if (this.k != z2) {
                this.k = z2;
                sd5 sd5Var = this.g;
                if (sd5Var != null) {
                    sd5Var.a();
                }
            }
        }
    }
}
