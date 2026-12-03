package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jc5 extends rpe {
    public final fd5 a;

    public jc5(fd5 fd5Var) {
        this.a = fd5Var;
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
        fd5 fd5Var = this.a;
        ad5 ad5Var = fd5Var.E1;
        int i8 = ad5Var.x;
        if (i8 >= 0) {
            if (i == fd5Var.S4) {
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
        int i9 = ad5Var.y;
        if (i9 >= 0) {
            if (i == fd5Var.f5) {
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
        int i10 = ad5Var.E;
        if (i10 >= 0) {
            if (i == fd5Var.g5) {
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
        int i11 = ad5Var.L;
        if (i11 >= 0) {
            if (i == fd5Var.R4) {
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
        int i12 = ad5Var.K;
        if (i12 >= 0) {
            if (i == fd5Var.e5) {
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
        int i13 = ad5Var.J;
        if (i13 < 0 || i13 != i2 || i != fd5Var.d5) {
            int i14 = fd5Var.y2 - 1;
            int i15 = ad5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= ad5Var.H && i2 < ad5Var.I && i >= (i7 = fd5Var.b5) && i < fd5Var.c5) {
                    return ((ne2) fd5Var.u2.get(i - i7)).equals((ne2) fd5Var.f2.get(i2 - ad5Var.H));
                }
                if (i2 >= ad5Var.d && i2 < ad5Var.e && i >= (i6 = fd5Var.T4) && i < fd5Var.U4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fd5Var.t2.get(i - i6);
                    if (u87.C1(groupCallParticipant.peer) == u87.C1(((TLRPC.GroupCallParticipant) fd5Var.P2.g.get(i2 - ad5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= ad5Var.f && i2 < ad5Var.h && i >= (i5 = fd5Var.V4) && i < fd5Var.W4) {
                    return ((Long) fd5Var.v2.get(i - i5)).equals((Long) fd5Var.P2.j.get(i2 - ad5Var.f));
                } else {
                    if (i2 >= ad5Var.n && i2 < ad5Var.r && i >= (i4 = fd5Var.X4) && i < fd5Var.Y4) {
                        return ((Long) fd5Var.w2.get(i - i4)).equals((Long) fd5Var.P2.m.get(i2 - ad5Var.n));
                    }
                    if (i2 >= ad5Var.s && i2 < ad5Var.w && i >= (i3 = fd5Var.Z4) && i < fd5Var.a5) {
                        return ((Long) fd5Var.x2.get(i - i3)).equals((Long) fd5Var.P2.l.get(i2 - ad5Var.s));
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
        return this.a.E1.G;
    }

    @Override
    public final int d() {
        return this.a.y2;
    }
}
