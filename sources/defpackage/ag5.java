package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class ag5 {
    public g99 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public zf5 g;
    public TLRPC.GroupCallParticipant h;
    public boolean k;
    public final yf5 i = new Runnable(this) {
        public final ag5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ag5 ag5Var = this.b;
            switch (b) {
                case 0:
                    ag5Var.b.O(0, null);
                    d99 d99Var = ag5Var.a;
                    d99Var.O(0, null);
                    g99 g99Var = ag5Var.c;
                    if (g99Var != null) {
                        g99Var.setAnimation(d99Var);
                        return;
                    }
                    return;
                case 1:
                    d99 d99Var2 = ag5Var.b;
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
                    d99Var2.L(i2);
                    d99Var2.O(i2 - 1, ag5Var.i);
                    d99Var2.I(i);
                    g99 g99Var2 = ag5Var.c;
                    if (g99Var2 != null) {
                        g99Var2.setAnimation(d99Var2);
                        ag5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ag5Var.e = false;
                    zf5 zf5Var = ag5Var.g;
                    if (zf5Var != null) {
                        zf5Var.a();
                    }
                    ag5Var.d = false;
                    return;
                default:
                    ag5Var.c(true);
                    return;
            }
        }
    };
    public final yf5 j = new Runnable(this) {
        public final ag5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ag5 ag5Var = this.b;
            switch (b) {
                case 0:
                    ag5Var.b.O(0, null);
                    d99 d99Var = ag5Var.a;
                    d99Var.O(0, null);
                    g99 g99Var = ag5Var.c;
                    if (g99Var != null) {
                        g99Var.setAnimation(d99Var);
                        return;
                    }
                    return;
                case 1:
                    d99 d99Var2 = ag5Var.b;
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
                    d99Var2.L(i2);
                    d99Var2.O(i2 - 1, ag5Var.i);
                    d99Var2.I(i);
                    g99 g99Var2 = ag5Var.c;
                    if (g99Var2 != null) {
                        g99Var2.setAnimation(d99Var2);
                        ag5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ag5Var.e = false;
                    zf5 zf5Var = ag5Var.g;
                    if (zf5Var != null) {
                        zf5Var.a();
                    }
                    ag5Var.d = false;
                    return;
                default:
                    ag5Var.c(true);
                    return;
            }
        }
    };
    public final yf5 l = new Runnable(this) {
        public final ag5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ag5 ag5Var = this.b;
            switch (b) {
                case 0:
                    ag5Var.b.O(0, null);
                    d99 d99Var = ag5Var.a;
                    d99Var.O(0, null);
                    g99 g99Var = ag5Var.c;
                    if (g99Var != null) {
                        g99Var.setAnimation(d99Var);
                        return;
                    }
                    return;
                case 1:
                    d99 d99Var2 = ag5Var.b;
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
                    d99Var2.L(i2);
                    d99Var2.O(i2 - 1, ag5Var.i);
                    d99Var2.I(i);
                    g99 g99Var2 = ag5Var.c;
                    if (g99Var2 != null) {
                        g99Var2.setAnimation(d99Var2);
                        ag5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ag5Var.e = false;
                    zf5 zf5Var = ag5Var.g;
                    if (zf5Var != null) {
                        zf5Var.a();
                    }
                    ag5Var.d = false;
                    return;
                default:
                    ag5Var.c(true);
                    return;
            }
        }
    };
    public final yf5 m = new Runnable(this) {
        public final ag5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ag5 ag5Var = this.b;
            switch (b) {
                case 0:
                    ag5Var.b.O(0, null);
                    d99 d99Var = ag5Var.a;
                    d99Var.O(0, null);
                    g99 g99Var = ag5Var.c;
                    if (g99Var != null) {
                        g99Var.setAnimation(d99Var);
                        return;
                    }
                    return;
                case 1:
                    d99 d99Var2 = ag5Var.b;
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
                    d99Var2.L(i2);
                    d99Var2.O(i2 - 1, ag5Var.i);
                    d99Var2.I(i);
                    g99 g99Var2 = ag5Var.c;
                    if (g99Var2 != null) {
                        g99Var2.setAnimation(d99Var2);
                        ag5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ag5Var.e = false;
                    zf5 zf5Var = ag5Var.g;
                    if (zf5Var != null) {
                        zf5Var.a();
                    }
                    ag5Var.d = false;
                    return;
                default:
                    ag5Var.c(true);
                    return;
            }
        }
    };
    public final d99 a = new d99(2131624330, ul.M(24.0f), ul.M(24.0f), true, null);
    public final d99 b = new d99(2131624046, ul.M(15.0f), ul.M(15.0f), true, null);

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            yf5 yf5Var = this.l;
            if (z) {
                ul.r(yf5Var);
            }
            if (!this.e) {
                this.e = true;
                zf5 zf5Var = this.g;
                if (zf5Var != null) {
                    zf5Var.a();
                }
            }
            ul.f3(yf5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        ul.r(this.l);
        ul.r(this.j);
        ul.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        d99 d99Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        boolean L;
        if (this.c != null && (groupCallParticipant = this.h) != null && (d99Var = this.a) != null) {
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
                    ul.f3(this.m, 5000 - j2);
                }
                L = d99Var.L(136);
            } else {
                this.c.setAnimation(d99Var);
                d99Var.O(0, null);
                if (z4) {
                    if (this.f) {
                        L = d99Var.L(36);
                    } else {
                        i = 99;
                    }
                } else {
                    i = 69;
                }
                L = d99Var.L(i);
            }
            if (z) {
                if (L) {
                    if (z5) {
                        d99Var.I(99);
                        d99Var.L(136);
                    } else if (z4 && this.f && !z5) {
                        d99Var.I(0);
                        d99Var.L(36);
                    } else if (z4) {
                        d99Var.I(69);
                        d99Var.L(99);
                    } else {
                        d99Var.I(36);
                        d99Var.L(69);
                    }
                    this.c.d();
                    this.c.invalidate();
                }
            } else {
                d99Var.J(d99Var.f - 1, false, true);
                this.c.invalidate();
            }
            this.c.setAnimation(d99Var);
            this.f = z5;
            if (this.k != z2) {
                this.k = z2;
                zf5 zf5Var = this.g;
                if (zf5Var != null) {
                    zf5Var.a();
                }
            }
        }
    }
}
