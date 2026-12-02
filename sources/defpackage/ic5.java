package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ic5 extends spe {
    public final ed5 a;

    public ic5(ed5 ed5Var) {
        this.a = ed5Var;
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
        ed5 ed5Var = this.a;
        zc5 zc5Var = ed5Var.E1;
        int i8 = zc5Var.x;
        if (i8 >= 0) {
            if (i == ed5Var.S4) {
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
        int i9 = zc5Var.y;
        if (i9 >= 0) {
            if (i == ed5Var.f5) {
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
        int i10 = zc5Var.E;
        if (i10 >= 0) {
            if (i == ed5Var.g5) {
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
        int i11 = zc5Var.L;
        if (i11 >= 0) {
            if (i == ed5Var.R4) {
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
        int i12 = zc5Var.K;
        if (i12 >= 0) {
            if (i == ed5Var.e5) {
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
        int i13 = zc5Var.J;
        if (i13 < 0 || i13 != i2 || i != ed5Var.d5) {
            int i14 = ed5Var.y2 - 1;
            int i15 = zc5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= zc5Var.H && i2 < zc5Var.I && i >= (i7 = ed5Var.b5) && i < ed5Var.c5) {
                    return ((me2) ed5Var.u2.get(i - i7)).equals((me2) ed5Var.f2.get(i2 - zc5Var.H));
                }
                if (i2 >= zc5Var.d && i2 < zc5Var.e && i >= (i6 = ed5Var.T4) && i < ed5Var.U4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ed5Var.t2.get(i - i6);
                    if (t87.B1(groupCallParticipant.peer) == t87.B1(((TLRPC.GroupCallParticipant) ed5Var.P2.g.get(i2 - zc5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= zc5Var.f && i2 < zc5Var.h && i >= (i5 = ed5Var.V4) && i < ed5Var.W4) {
                    return ((Long) ed5Var.v2.get(i - i5)).equals((Long) ed5Var.P2.j.get(i2 - zc5Var.f));
                } else {
                    if (i2 >= zc5Var.n && i2 < zc5Var.r && i >= (i4 = ed5Var.X4) && i < ed5Var.Y4) {
                        return ((Long) ed5Var.w2.get(i - i4)).equals((Long) ed5Var.P2.m.get(i2 - zc5Var.n));
                    }
                    if (i2 >= zc5Var.s && i2 < zc5Var.w && i >= (i3 = ed5Var.Z4) && i < ed5Var.a5) {
                        return ((Long) ed5Var.x2.get(i - i3)).equals((Long) ed5Var.P2.l.get(i2 - zc5Var.s));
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
