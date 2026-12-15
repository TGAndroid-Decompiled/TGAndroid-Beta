package defpackage;

import org.telegram.tgnet.TLRPC;
public final class af5 extends due {
    public final vf5 a;

    public af5(vf5 vf5Var) {
        this.a = vf5Var;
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
        vf5 vf5Var = this.a;
        qf5 qf5Var = vf5Var.E1;
        int i8 = qf5Var.x;
        if (i8 >= 0) {
            if (i == vf5Var.S4) {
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
        int i9 = qf5Var.y;
        if (i9 >= 0) {
            if (i == vf5Var.f5) {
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
        int i10 = qf5Var.E;
        if (i10 >= 0) {
            if (i == vf5Var.g5) {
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
        int i11 = qf5Var.L;
        if (i11 >= 0) {
            if (i == vf5Var.R4) {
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
        int i12 = qf5Var.K;
        if (i12 >= 0) {
            if (i == vf5Var.e5) {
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
        int i13 = qf5Var.J;
        if (i13 < 0 || i13 != i2 || i != vf5Var.d5) {
            int i14 = vf5Var.y2 - 1;
            int i15 = qf5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= qf5Var.H && i2 < qf5Var.I && i >= (i7 = vf5Var.b5) && i < vf5Var.c5) {
                    return ((af2) vf5Var.u2.get(i - i7)).equals((af2) vf5Var.f2.get(i2 - qf5Var.H));
                }
                if (i2 >= qf5Var.d && i2 < qf5Var.e && i >= (i6 = vf5Var.T4) && i < vf5Var.U4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) vf5Var.t2.get(i - i6);
                    if (bb7.C1(groupCallParticipant.peer) == bb7.C1(((TLRPC.GroupCallParticipant) vf5Var.P2.g.get(i2 - qf5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= qf5Var.f && i2 < qf5Var.h && i >= (i5 = vf5Var.V4) && i < vf5Var.W4) {
                    return ((Long) vf5Var.v2.get(i - i5)).equals((Long) vf5Var.P2.j.get(i2 - qf5Var.f));
                } else {
                    if (i2 >= qf5Var.n && i2 < qf5Var.r && i >= (i4 = vf5Var.X4) && i < vf5Var.Y4) {
                        return ((Long) vf5Var.w2.get(i - i4)).equals((Long) vf5Var.P2.m.get(i2 - qf5Var.n));
                    }
                    if (i2 >= qf5Var.s && i2 < qf5Var.w && i >= (i3 = vf5Var.Z4) && i < vf5Var.a5) {
                        return ((Long) vf5Var.x2.get(i - i3)).equals((Long) vf5Var.P2.l.get(i2 - qf5Var.s));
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
