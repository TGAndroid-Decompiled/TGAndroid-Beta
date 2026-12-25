package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class ao5 {
    public yi9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public zn5 g;
    public TLRPC.GroupCallParticipant h;
    public boolean k;
    public final yn5 i = new Runnable(this) {
        public final ao5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ao5 ao5Var = this.b;
            switch (b) {
                case 0:
                    ao5Var.b.O(0, null);
                    vi9 vi9Var = ao5Var.a;
                    vi9Var.O(0, null);
                    yi9 yi9Var = ao5Var.c;
                    if (yi9Var != null) {
                        yi9Var.setAnimation(vi9Var);
                        return;
                    }
                    return;
                case 1:
                    vi9 vi9Var2 = ao5Var.b;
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
                    vi9Var2.L(i2);
                    vi9Var2.O(i2 - 1, ao5Var.i);
                    vi9Var2.I(i);
                    yi9 yi9Var2 = ao5Var.c;
                    if (yi9Var2 != null) {
                        yi9Var2.setAnimation(vi9Var2);
                        ao5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ao5Var.e = false;
                    zn5 zn5Var = ao5Var.g;
                    if (zn5Var != null) {
                        zn5Var.a();
                    }
                    ao5Var.d = false;
                    return;
                default:
                    ao5Var.c(true);
                    return;
            }
        }
    };
    public final yn5 j = new Runnable(this) {
        public final ao5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ao5 ao5Var = this.b;
            switch (b) {
                case 0:
                    ao5Var.b.O(0, null);
                    vi9 vi9Var = ao5Var.a;
                    vi9Var.O(0, null);
                    yi9 yi9Var = ao5Var.c;
                    if (yi9Var != null) {
                        yi9Var.setAnimation(vi9Var);
                        return;
                    }
                    return;
                case 1:
                    vi9 vi9Var2 = ao5Var.b;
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
                    vi9Var2.L(i2);
                    vi9Var2.O(i2 - 1, ao5Var.i);
                    vi9Var2.I(i);
                    yi9 yi9Var2 = ao5Var.c;
                    if (yi9Var2 != null) {
                        yi9Var2.setAnimation(vi9Var2);
                        ao5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ao5Var.e = false;
                    zn5 zn5Var = ao5Var.g;
                    if (zn5Var != null) {
                        zn5Var.a();
                    }
                    ao5Var.d = false;
                    return;
                default:
                    ao5Var.c(true);
                    return;
            }
        }
    };
    public final yn5 l = new Runnable(this) {
        public final ao5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ao5 ao5Var = this.b;
            switch (b) {
                case 0:
                    ao5Var.b.O(0, null);
                    vi9 vi9Var = ao5Var.a;
                    vi9Var.O(0, null);
                    yi9 yi9Var = ao5Var.c;
                    if (yi9Var != null) {
                        yi9Var.setAnimation(vi9Var);
                        return;
                    }
                    return;
                case 1:
                    vi9 vi9Var2 = ao5Var.b;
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
                    vi9Var2.L(i2);
                    vi9Var2.O(i2 - 1, ao5Var.i);
                    vi9Var2.I(i);
                    yi9 yi9Var2 = ao5Var.c;
                    if (yi9Var2 != null) {
                        yi9Var2.setAnimation(vi9Var2);
                        ao5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ao5Var.e = false;
                    zn5 zn5Var = ao5Var.g;
                    if (zn5Var != null) {
                        zn5Var.a();
                    }
                    ao5Var.d = false;
                    return;
                default:
                    ao5Var.c(true);
                    return;
            }
        }
    };
    public final yn5 m = new Runnable(this) {
        public final ao5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            ao5 ao5Var = this.b;
            switch (b) {
                case 0:
                    ao5Var.b.O(0, null);
                    vi9 vi9Var = ao5Var.a;
                    vi9Var.O(0, null);
                    yi9 yi9Var = ao5Var.c;
                    if (yi9Var != null) {
                        yi9Var.setAnimation(vi9Var);
                        return;
                    }
                    return;
                case 1:
                    vi9 vi9Var2 = ao5Var.b;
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
                    vi9Var2.L(i2);
                    vi9Var2.O(i2 - 1, ao5Var.i);
                    vi9Var2.I(i);
                    yi9 yi9Var2 = ao5Var.c;
                    if (yi9Var2 != null) {
                        yi9Var2.setAnimation(vi9Var2);
                        ao5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    ao5Var.e = false;
                    zn5 zn5Var = ao5Var.g;
                    if (zn5Var != null) {
                        zn5Var.a();
                    }
                    ao5Var.d = false;
                    return;
                default:
                    ao5Var.c(true);
                    return;
            }
        }
    };
    public final vi9 a = new vi9(2131624347, cn.M(24.0f), cn.M(24.0f), true, null);
    public final vi9 b = new vi9(2131624061, cn.M(15.0f), cn.M(15.0f), true, null);

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            yn5 yn5Var = this.l;
            if (z) {
                cn.r(yn5Var);
            }
            if (!this.e) {
                this.e = true;
                zn5 zn5Var = this.g;
                if (zn5Var != null) {
                    zn5Var.a();
                }
            }
            cn.h3(yn5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        cn.r(this.l);
        cn.r(this.j);
        cn.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        vi9 vi9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        boolean L;
        if (this.c != null && (groupCallParticipant = this.h) != null && (vi9Var = this.a) != null) {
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
                    cn.h3(this.m, 5000 - j2);
                }
                L = vi9Var.L(136);
            } else {
                this.c.setAnimation(vi9Var);
                vi9Var.O(0, null);
                if (z4) {
                    if (this.f) {
                        L = vi9Var.L(36);
                    } else {
                        i = 99;
                    }
                } else {
                    i = 69;
                }
                L = vi9Var.L(i);
            }
            if (z) {
                if (L) {
                    if (z5) {
                        vi9Var.I(99);
                        vi9Var.L(136);
                    } else if (z4 && this.f && !z5) {
                        vi9Var.I(0);
                        vi9Var.L(36);
                    } else if (z4) {
                        vi9Var.I(69);
                        vi9Var.L(99);
                    } else {
                        vi9Var.I(36);
                        vi9Var.L(69);
                    }
                    this.c.d();
                    this.c.invalidate();
                }
            } else {
                vi9Var.J(vi9Var.f - 1, false, true);
                this.c.invalidate();
            }
            this.c.setAnimation(vi9Var);
            this.f = z5;
            if (this.k != z2) {
                this.k = z2;
                zn5 zn5Var = this.g;
                if (zn5Var != null) {
                    zn5Var.a();
                }
            }
        }
    }
}
