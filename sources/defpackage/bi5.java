package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class bi5 {
    public gb9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public ai5 g;
    public TLRPC.GroupCallParticipant h;
    public boolean k;
    public final zh5 i = new Runnable(this) {
        public final bi5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            bi5 bi5Var = this.b;
            switch (b) {
                case 0:
                    bi5Var.b.O(0, null);
                    db9 db9Var = bi5Var.a;
                    db9Var.O(0, null);
                    gb9 gb9Var = bi5Var.c;
                    if (gb9Var != null) {
                        gb9Var.setAnimation(db9Var);
                        return;
                    }
                    return;
                case 1:
                    db9 db9Var2 = bi5Var.b;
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
                    db9Var2.L(i2);
                    db9Var2.O(i2 - 1, bi5Var.i);
                    db9Var2.I(i);
                    gb9 gb9Var2 = bi5Var.c;
                    if (gb9Var2 != null) {
                        gb9Var2.setAnimation(db9Var2);
                        bi5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    bi5Var.e = false;
                    ai5 ai5Var = bi5Var.g;
                    if (ai5Var != null) {
                        ai5Var.a();
                    }
                    bi5Var.d = false;
                    return;
                default:
                    bi5Var.c(true);
                    return;
            }
        }
    };
    public final zh5 j = new Runnable(this) {
        public final bi5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            bi5 bi5Var = this.b;
            switch (b) {
                case 0:
                    bi5Var.b.O(0, null);
                    db9 db9Var = bi5Var.a;
                    db9Var.O(0, null);
                    gb9 gb9Var = bi5Var.c;
                    if (gb9Var != null) {
                        gb9Var.setAnimation(db9Var);
                        return;
                    }
                    return;
                case 1:
                    db9 db9Var2 = bi5Var.b;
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
                    db9Var2.L(i2);
                    db9Var2.O(i2 - 1, bi5Var.i);
                    db9Var2.I(i);
                    gb9 gb9Var2 = bi5Var.c;
                    if (gb9Var2 != null) {
                        gb9Var2.setAnimation(db9Var2);
                        bi5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    bi5Var.e = false;
                    ai5 ai5Var = bi5Var.g;
                    if (ai5Var != null) {
                        ai5Var.a();
                    }
                    bi5Var.d = false;
                    return;
                default:
                    bi5Var.c(true);
                    return;
            }
        }
    };
    public final zh5 l = new Runnable(this) {
        public final bi5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            bi5 bi5Var = this.b;
            switch (b) {
                case 0:
                    bi5Var.b.O(0, null);
                    db9 db9Var = bi5Var.a;
                    db9Var.O(0, null);
                    gb9 gb9Var = bi5Var.c;
                    if (gb9Var != null) {
                        gb9Var.setAnimation(db9Var);
                        return;
                    }
                    return;
                case 1:
                    db9 db9Var2 = bi5Var.b;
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
                    db9Var2.L(i2);
                    db9Var2.O(i2 - 1, bi5Var.i);
                    db9Var2.I(i);
                    gb9 gb9Var2 = bi5Var.c;
                    if (gb9Var2 != null) {
                        gb9Var2.setAnimation(db9Var2);
                        bi5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    bi5Var.e = false;
                    ai5 ai5Var = bi5Var.g;
                    if (ai5Var != null) {
                        ai5Var.a();
                    }
                    bi5Var.d = false;
                    return;
                default:
                    bi5Var.c(true);
                    return;
            }
        }
    };
    public final zh5 m = new Runnable(this) {
        public final bi5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            int i = 0;
            bi5 bi5Var = this.b;
            switch (b) {
                case 0:
                    bi5Var.b.O(0, null);
                    db9 db9Var = bi5Var.a;
                    db9Var.O(0, null);
                    gb9 gb9Var = bi5Var.c;
                    if (gb9Var != null) {
                        gb9Var.setAnimation(db9Var);
                        return;
                    }
                    return;
                case 1:
                    db9 db9Var2 = bi5Var.b;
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
                    db9Var2.L(i2);
                    db9Var2.O(i2 - 1, bi5Var.i);
                    db9Var2.I(i);
                    gb9 gb9Var2 = bi5Var.c;
                    if (gb9Var2 != null) {
                        gb9Var2.setAnimation(db9Var2);
                        bi5Var.c.d();
                        return;
                    }
                    return;
                case 2:
                    bi5Var.e = false;
                    ai5 ai5Var = bi5Var.g;
                    if (ai5Var != null) {
                        ai5Var.a();
                    }
                    bi5Var.d = false;
                    return;
                default:
                    bi5Var.c(true);
                    return;
            }
        }
    };
    public final db9 a = new db9(2131624330, bm.M(24.0f), bm.M(24.0f), true, null);
    public final db9 b = new db9(2131624046, bm.M(15.0f), bm.M(15.0f), true, null);

    public final void a(double d) {
        if (d > 1.5d) {
            boolean z = this.d;
            zh5 zh5Var = this.l;
            if (z) {
                bm.r(zh5Var);
            }
            if (!this.e) {
                this.e = true;
                ai5 ai5Var = this.g;
                if (ai5Var != null) {
                    ai5Var.a();
                }
            }
            bm.g3(zh5Var, 500L);
            this.d = true;
        }
    }

    public final void b() {
        this.g = null;
        this.e = false;
        bm.r(this.l);
        bm.r(this.j);
        bm.r(this.m);
        this.a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        db9 db9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        boolean L;
        if (this.c != null && (groupCallParticipant = this.h) != null && (db9Var = this.a) != null) {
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
                    bm.g3(this.m, 5000 - j2);
                }
                L = db9Var.L(136);
            } else {
                this.c.setAnimation(db9Var);
                db9Var.O(0, null);
                if (z4) {
                    if (this.f) {
                        L = db9Var.L(36);
                    } else {
                        i = 99;
                    }
                } else {
                    i = 69;
                }
                L = db9Var.L(i);
            }
            if (z) {
                if (L) {
                    if (z5) {
                        db9Var.I(99);
                        db9Var.L(136);
                    } else if (z4 && this.f && !z5) {
                        db9Var.I(0);
                        db9Var.L(36);
                    } else if (z4) {
                        db9Var.I(69);
                        db9Var.L(99);
                    } else {
                        db9Var.I(36);
                        db9Var.L(69);
                    }
                    this.c.d();
                    this.c.invalidate();
                }
            } else {
                db9Var.J(db9Var.f - 1, false, true);
                this.c.invalidate();
            }
            this.c.setAnimation(db9Var);
            this.f = z5;
            if (this.k != z2) {
                this.k = z2;
                ai5 ai5Var = this.g;
                if (ai5Var != null) {
                    ai5Var.a();
                }
            }
        }
    }
}
