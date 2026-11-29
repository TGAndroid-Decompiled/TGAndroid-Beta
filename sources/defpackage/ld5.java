package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class ld5 {
    public t49 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public kd5 g;
    public TLRPC.GroupCallParticipant h;
    public boolean k;
    public final jd5 i = new Runnable(this) {
        public final ld5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ld5 ld5Var = this.b;
            switch (b) {
                case 0:
                    ld5Var.b.N(0, null);
                    q49 q49Var = ld5Var.a;
                    q49Var.N(0, null);
                    t49 t49Var = ld5Var.c;
                    if (t49Var != null) {
                        t49Var.setAnimation(q49Var);
                        return;
                    }
                    return;
                case 1:
                    q49 q49Var2 = ld5Var.b;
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
                    q49Var2.K(i2);
                    q49Var2.N(i2 - 1, ld5Var.i);
                    q49Var2.H(i);
                    t49 t49Var2 = ld5Var.c;
                    if (t49Var2 != null) {
                        t49Var2.setAnimation(q49Var2);
                        ld5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ld5Var.e = false;
                    kd5 kd5Var = ld5Var.g;
                    if (kd5Var != null) {
                        kd5Var.a();
                    }
                    ld5Var.d = false;
                    return;
                default:
                    ld5Var.c(true);
                    return;
            }
        }
    };
    public final jd5 j = new Runnable(this) {
        public final ld5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ld5 ld5Var = this.b;
            switch (b) {
                case 0:
                    ld5Var.b.N(0, null);
                    q49 q49Var = ld5Var.a;
                    q49Var.N(0, null);
                    t49 t49Var = ld5Var.c;
                    if (t49Var != null) {
                        t49Var.setAnimation(q49Var);
                        return;
                    }
                    return;
                case 1:
                    q49 q49Var2 = ld5Var.b;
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
                    q49Var2.K(i2);
                    q49Var2.N(i2 - 1, ld5Var.i);
                    q49Var2.H(i);
                    t49 t49Var2 = ld5Var.c;
                    if (t49Var2 != null) {
                        t49Var2.setAnimation(q49Var2);
                        ld5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ld5Var.e = false;
                    kd5 kd5Var = ld5Var.g;
                    if (kd5Var != null) {
                        kd5Var.a();
                    }
                    ld5Var.d = false;
                    return;
                default:
                    ld5Var.c(true);
                    return;
            }
        }
    };
    public final jd5 l = new Runnable(this) {
        public final ld5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ld5 ld5Var = this.b;
            switch (b) {
                case 0:
                    ld5Var.b.N(0, null);
                    q49 q49Var = ld5Var.a;
                    q49Var.N(0, null);
                    t49 t49Var = ld5Var.c;
                    if (t49Var != null) {
                        t49Var.setAnimation(q49Var);
                        return;
                    }
                    return;
                case 1:
                    q49 q49Var2 = ld5Var.b;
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
                    q49Var2.K(i2);
                    q49Var2.N(i2 - 1, ld5Var.i);
                    q49Var2.H(i);
                    t49 t49Var2 = ld5Var.c;
                    if (t49Var2 != null) {
                        t49Var2.setAnimation(q49Var2);
                        ld5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ld5Var.e = false;
                    kd5 kd5Var = ld5Var.g;
                    if (kd5Var != null) {
                        kd5Var.a();
                    }
                    ld5Var.d = false;
                    return;
                default:
                    ld5Var.c(true);
                    return;
            }
        }
    };
    public final jd5 m = new Runnable(this) {
        public final ld5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ld5 ld5Var = this.b;
            switch (b) {
                case 0:
                    ld5Var.b.N(0, null);
                    q49 q49Var = ld5Var.a;
                    q49Var.N(0, null);
                    t49 t49Var = ld5Var.c;
                    if (t49Var != null) {
                        t49Var.setAnimation(q49Var);
                        return;
                    }
                    return;
                case 1:
                    q49 q49Var2 = ld5Var.b;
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
                    q49Var2.K(i2);
                    q49Var2.N(i2 - 1, ld5Var.i);
                    q49Var2.H(i);
                    t49 t49Var2 = ld5Var.c;
                    if (t49Var2 != null) {
                        t49Var2.setAnimation(q49Var2);
                        ld5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ld5Var.e = false;
                    kd5 kd5Var = ld5Var.g;
                    if (kd5Var != null) {
                        kd5Var.a();
                    }
                    ld5Var.d = false;
                    return;
                default:
                    ld5Var.c(true);
                    return;
            }
        }
    };
    public final q49 a = new q49(2131624327, hm.L(24.0f), hm.L(24.0f), true, null);
    public final q49 b = new q49(2131624045, hm.L(15.0f), hm.L(15.0f), true, null);

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            jd5 jd5Var = this.l;
            if (z) {
                hm.r(jd5Var);
            }
            if (!this.e) {
                this.e = true;
                kd5 kd5Var = this.g;
                if (kd5Var != null) {
                    kd5Var.a();
                }
            }
            hm.d3(jd5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        hm.r(this.l);
        hm.r(this.j);
        hm.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        q49 q49Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        boolean K;
        if (this.c != null && (groupCallParticipant = this.h) != null && (q49Var = this.a) != null) {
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
                    hm.d3(this.m, 5000 - j2);
                }
                K = q49Var.K(136);
            } else {
                this.c.setAnimation(q49Var);
                q49Var.N(0, null);
                if (z4) {
                    if (this.f) {
                        K = q49Var.K(36);
                    } else {
                        i = 99;
                    }
                } else {
                    i = 69;
                }
                K = q49Var.K(i);
            }
            if (z) {
                if (K) {
                    if (z5) {
                        q49Var.H(99);
                        q49Var.K(136);
                    } else if (z4 && this.f && !z5) {
                        q49Var.H(0);
                        q49Var.K(36);
                    } else if (z4) {
                        q49Var.H(69);
                        q49Var.K(99);
                    } else {
                        q49Var.H(36);
                        q49Var.K(69);
                    }
                    this.c.d();
                    this.c.invalidate();
                }
            } else {
                q49Var.I(q49Var.f - 1, false, true);
                this.c.invalidate();
            }
            this.c.setAnimation(q49Var);
            this.f = z5;
            if (this.k != z2) {
                this.k = z2;
                kd5 kd5Var = this.g;
                if (kd5Var != null) {
                    kd5Var.a();
                }
            }
        }
    }
}
