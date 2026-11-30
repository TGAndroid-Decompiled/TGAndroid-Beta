package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class pc5 {
    public m49 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public oc5 g;
    public TLRPC.GroupCallParticipant h;
    public boolean k;
    public final nc5 i = new Runnable(this) {
        public final pc5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            pc5 pc5Var = this.b;
            switch (b) {
                case 0:
                    pc5Var.b.N(0, null);
                    j49 j49Var = pc5Var.a;
                    j49Var.N(0, null);
                    m49 m49Var = pc5Var.c;
                    if (m49Var != null) {
                        m49Var.setAnimation(j49Var);
                        return;
                    }
                    return;
                case 1:
                    j49 j49Var2 = pc5Var.b;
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
                    j49Var2.K(i2);
                    j49Var2.N(i2 - 1, pc5Var.i);
                    j49Var2.H(i);
                    m49 m49Var2 = pc5Var.c;
                    if (m49Var2 != null) {
                        m49Var2.setAnimation(j49Var2);
                        pc5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    pc5Var.e = false;
                    oc5 oc5Var = pc5Var.g;
                    if (oc5Var != null) {
                        oc5Var.a();
                    }
                    pc5Var.d = false;
                    return;
                default:
                    pc5Var.c(true);
                    return;
            }
        }
    };
    public final nc5 j = new Runnable(this) {
        public final pc5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            pc5 pc5Var = this.b;
            switch (b) {
                case 0:
                    pc5Var.b.N(0, null);
                    j49 j49Var = pc5Var.a;
                    j49Var.N(0, null);
                    m49 m49Var = pc5Var.c;
                    if (m49Var != null) {
                        m49Var.setAnimation(j49Var);
                        return;
                    }
                    return;
                case 1:
                    j49 j49Var2 = pc5Var.b;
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
                    j49Var2.K(i2);
                    j49Var2.N(i2 - 1, pc5Var.i);
                    j49Var2.H(i);
                    m49 m49Var2 = pc5Var.c;
                    if (m49Var2 != null) {
                        m49Var2.setAnimation(j49Var2);
                        pc5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    pc5Var.e = false;
                    oc5 oc5Var = pc5Var.g;
                    if (oc5Var != null) {
                        oc5Var.a();
                    }
                    pc5Var.d = false;
                    return;
                default:
                    pc5Var.c(true);
                    return;
            }
        }
    };
    public final nc5 l = new Runnable(this) {
        public final pc5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            pc5 pc5Var = this.b;
            switch (b) {
                case 0:
                    pc5Var.b.N(0, null);
                    j49 j49Var = pc5Var.a;
                    j49Var.N(0, null);
                    m49 m49Var = pc5Var.c;
                    if (m49Var != null) {
                        m49Var.setAnimation(j49Var);
                        return;
                    }
                    return;
                case 1:
                    j49 j49Var2 = pc5Var.b;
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
                    j49Var2.K(i2);
                    j49Var2.N(i2 - 1, pc5Var.i);
                    j49Var2.H(i);
                    m49 m49Var2 = pc5Var.c;
                    if (m49Var2 != null) {
                        m49Var2.setAnimation(j49Var2);
                        pc5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    pc5Var.e = false;
                    oc5 oc5Var = pc5Var.g;
                    if (oc5Var != null) {
                        oc5Var.a();
                    }
                    pc5Var.d = false;
                    return;
                default:
                    pc5Var.c(true);
                    return;
            }
        }
    };
    public final nc5 m = new Runnable(this) {
        public final pc5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            pc5 pc5Var = this.b;
            switch (b) {
                case 0:
                    pc5Var.b.N(0, null);
                    j49 j49Var = pc5Var.a;
                    j49Var.N(0, null);
                    m49 m49Var = pc5Var.c;
                    if (m49Var != null) {
                        m49Var.setAnimation(j49Var);
                        return;
                    }
                    return;
                case 1:
                    j49 j49Var2 = pc5Var.b;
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
                    j49Var2.K(i2);
                    j49Var2.N(i2 - 1, pc5Var.i);
                    j49Var2.H(i);
                    m49 m49Var2 = pc5Var.c;
                    if (m49Var2 != null) {
                        m49Var2.setAnimation(j49Var2);
                        pc5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    pc5Var.e = false;
                    oc5 oc5Var = pc5Var.g;
                    if (oc5Var != null) {
                        oc5Var.a();
                    }
                    pc5Var.d = false;
                    return;
                default:
                    pc5Var.c(true);
                    return;
            }
        }
    };
    public final j49 a = new j49(2131624329, gl.M(24.0f), gl.M(24.0f), true, null);
    public final j49 b = new j49(2131624045, gl.M(15.0f), gl.M(15.0f), true, null);

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            nc5 nc5Var = this.l;
            if (z) {
                gl.r(nc5Var);
            }
            if (!this.e) {
                this.e = true;
                oc5 oc5Var = this.g;
                if (oc5Var != null) {
                    oc5Var.a();
                }
            }
            gl.e3(nc5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        gl.r(this.l);
        gl.r(this.j);
        gl.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        j49 j49Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        boolean K;
        if (this.c != null && (groupCallParticipant = this.h) != null && (j49Var = this.a) != null) {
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
                    gl.e3(this.m, 5000 - j2);
                }
                K = j49Var.K(136);
            } else {
                this.c.setAnimation(j49Var);
                j49Var.N(0, null);
                if (z4) {
                    if (this.f) {
                        K = j49Var.K(36);
                    } else {
                        i = 99;
                    }
                } else {
                    i = 69;
                }
                K = j49Var.K(i);
            }
            if (z) {
                if (K) {
                    if (z5) {
                        j49Var.H(99);
                        j49Var.K(136);
                    } else if (z4 && this.f && !z5) {
                        j49Var.H(0);
                        j49Var.K(36);
                    } else if (z4) {
                        j49Var.H(69);
                        j49Var.K(99);
                    } else {
                        j49Var.H(36);
                        j49Var.K(69);
                    }
                    this.c.d();
                    this.c.invalidate();
                }
            } else {
                j49Var.I(j49Var.f - 1, false, true);
                this.c.invalidate();
            }
            this.c.setAnimation(j49Var);
            this.f = z5;
            if (this.k != z2) {
                this.k = z2;
                oc5 oc5Var = this.g;
                if (oc5Var != null) {
                    oc5Var.a();
                }
            }
        }
    }
}
