package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vj5 extends x4f {
    public final rk5 a;

    public vj5(rk5 rk5Var) {
        this.a = rk5Var;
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
        rk5 rk5Var = this.a;
        mk5 mk5Var = rk5Var.H1;
        int i8 = mk5Var.x;
        if (i8 >= 0) {
            if (i == rk5Var.V4) {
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
        int i9 = mk5Var.y;
        if (i9 >= 0) {
            if (i == rk5Var.i5) {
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
        int i10 = mk5Var.H;
        if (i10 >= 0) {
            if (i == rk5Var.j5) {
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
        int i11 = mk5Var.O;
        if (i11 >= 0) {
            if (i == rk5Var.U4) {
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
        int i12 = mk5Var.N;
        if (i12 >= 0) {
            if (i == rk5Var.h5) {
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
        int i13 = mk5Var.M;
        if (i13 < 0 || i13 != i2 || i != rk5Var.g5) {
            int i14 = rk5Var.B2 - 1;
            int i15 = mk5Var.J - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= mk5Var.K && i2 < mk5Var.L && i >= (i7 = rk5Var.e5) && i < rk5Var.f5) {
                    return ((cg2) rk5Var.x2.get(i - i7)).equals((cg2) rk5Var.i2.get(i2 - mk5Var.K));
                }
                if (i2 >= mk5Var.d && i2 < mk5Var.e && i >= (i6 = rk5Var.W4) && i < rk5Var.X4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) rk5Var.w2.get(i - i6);
                    if (ug7.C1(groupCallParticipant.peer) == ug7.C1(((TLRPC.GroupCallParticipant) rk5Var.S2.g.get(i2 - mk5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= mk5Var.f && i2 < mk5Var.h && i >= (i5 = rk5Var.Y4) && i < rk5Var.Z4) {
                    return ((Long) rk5Var.y2.get(i - i5)).equals((Long) rk5Var.S2.j.get(i2 - mk5Var.f));
                } else {
                    if (i2 >= mk5Var.n && i2 < mk5Var.r && i >= (i4 = rk5Var.a5) && i < rk5Var.b5) {
                        return ((Long) rk5Var.z2.get(i - i4)).equals((Long) rk5Var.S2.m.get(i2 - mk5Var.n));
                    }
                    if (i2 >= mk5Var.s && i2 < mk5Var.w && i >= (i3 = rk5Var.c5) && i < rk5Var.d5) {
                        return ((Long) rk5Var.A2.get(i - i3)).equals((Long) rk5Var.S2.l.get(i2 - mk5Var.s));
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
