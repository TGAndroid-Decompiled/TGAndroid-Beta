package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uk5 extends uqg {
    public final pl5 a;

    public uk5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        pl5 pl5Var = this.a;
        kl5 kl5Var = pl5Var.H1;
        int i8 = kl5Var.x;
        if (i8 >= 0) {
            if (i == pl5Var.V4) {
                if (i2 != i8) {
                    if (i2 != i8) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i8) {
                return false;
            }
        }
        int i9 = kl5Var.y;
        if (i9 >= 0) {
            if (i == pl5Var.i5) {
                if (i2 != i9) {
                    if (i2 != i9) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i9) {
                return false;
            }
        }
        int i10 = kl5Var.H;
        if (i10 >= 0) {
            if (i == pl5Var.j5) {
                if (i2 != i10) {
                    if (i2 != i10) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i10) {
                return false;
            }
        }
        int i11 = kl5Var.O;
        if (i11 >= 0) {
            if (i == pl5Var.U4) {
                if (i2 != i11) {
                    if (i2 != i11) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i11) {
                return false;
            }
        }
        int i12 = kl5Var.N;
        if (i12 >= 0) {
            if (i == pl5Var.h5) {
                if (i2 != i12) {
                    if (i2 != i12) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i12) {
                return false;
            }
        }
        int i13 = kl5Var.M;
        if (i13 < 0 || i13 != i2 || i != pl5Var.g5) {
            int i14 = pl5Var.B2 - 1;
            int i15 = kl5Var.J - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= kl5Var.K && i2 < kl5Var.L && i >= (i7 = pl5Var.e5) && i < pl5Var.f5) {
                    return ((xg2) pl5Var.x2.get(i - i7)).equals((xg2) pl5Var.i2.get(i2 - kl5Var.K));
                }
                if (i2 >= kl5Var.d && i2 < kl5Var.e && i >= (i6 = pl5Var.W4) && i < pl5Var.X4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) pl5Var.w2.get(i - i6);
                    if (vh7.F1(groupCallParticipant.peer) == vh7.F1(((TLRPC.GroupCallParticipant) pl5Var.S2.g.get(i2 - kl5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= kl5Var.f && i2 < kl5Var.h && i >= (i5 = pl5Var.Y4) && i < pl5Var.Z4) {
                    return ((Long) pl5Var.y2.get(i - i5)).equals((Long) pl5Var.S2.j.get(i2 - kl5Var.f));
                } else {
                    if (i2 >= kl5Var.n && i2 < kl5Var.r && i >= (i4 = pl5Var.a5) && i < pl5Var.b5) {
                        return ((Long) pl5Var.z2.get(i - i4)).equals((Long) pl5Var.S2.m.get(i2 - kl5Var.n));
                    }
                    if (i2 >= kl5Var.s && i2 < kl5Var.w && i >= (i3 = pl5Var.c5) && i < pl5Var.d5) {
                        return ((Long) pl5Var.A2.get(i - i3)).equals((Long) pl5Var.S2.l.get(i2 - kl5Var.s));
                    }
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int c() {
        return this.a.H1.J;
    }

    @Override
    public final int d() {
        return this.a.B2;
    }
}
