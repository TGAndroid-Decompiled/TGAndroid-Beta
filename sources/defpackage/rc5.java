package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rc5 extends hre {
    public final nd5 a;

    public rc5(nd5 nd5Var) {
        this.a = nd5Var;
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
        nd5 nd5Var = this.a;
        id5 id5Var = nd5Var.E1;
        int i8 = id5Var.x;
        if (i8 >= 0) {
            if (i == nd5Var.S4) {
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
        int i9 = id5Var.y;
        if (i9 >= 0) {
            if (i == nd5Var.f5) {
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
        int i10 = id5Var.E;
        if (i10 >= 0) {
            if (i == nd5Var.g5) {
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
        int i11 = id5Var.L;
        if (i11 >= 0) {
            if (i == nd5Var.R4) {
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
        int i12 = id5Var.K;
        if (i12 >= 0) {
            if (i == nd5Var.e5) {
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
        int i13 = id5Var.J;
        if (i13 < 0 || i13 != i2 || i != nd5Var.d5) {
            int i14 = nd5Var.y2 - 1;
            int i15 = id5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= id5Var.H && i2 < id5Var.I && i >= (i7 = nd5Var.b5) && i < nd5Var.c5) {
                    return ((me2) nd5Var.u2.get(i - i7)).equals((me2) nd5Var.f2.get(i2 - id5Var.H));
                }
                if (i2 >= id5Var.d && i2 < id5Var.e && i >= (i6 = nd5Var.T4) && i < nd5Var.U4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) nd5Var.t2.get(i - i6);
                    if (e97.C1(groupCallParticipant.peer) == e97.C1(((TLRPC.GroupCallParticipant) nd5Var.P2.g.get(i2 - id5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= id5Var.f && i2 < id5Var.h && i >= (i5 = nd5Var.V4) && i < nd5Var.W4) {
                    return ((Long) nd5Var.v2.get(i - i5)).equals((Long) nd5Var.P2.j.get(i2 - id5Var.f));
                } else {
                    if (i2 >= id5Var.n && i2 < id5Var.r && i >= (i4 = nd5Var.X4) && i < nd5Var.Y4) {
                        return ((Long) nd5Var.w2.get(i - i4)).equals((Long) nd5Var.P2.m.get(i2 - id5Var.n));
                    }
                    if (i2 >= id5Var.s && i2 < id5Var.w && i >= (i3 = nd5Var.Z4) && i < nd5Var.a5) {
                        return ((Long) nd5Var.x2.get(i - i3)).equals((Long) nd5Var.P2.l.get(i2 - id5Var.s));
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
