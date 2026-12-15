package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cf5 extends fue {
    public final xf5 a;

    public cf5(xf5 xf5Var) {
        this.a = xf5Var;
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
        xf5 xf5Var = this.a;
        sf5 sf5Var = xf5Var.E1;
        int i8 = sf5Var.x;
        if (i8 >= 0) {
            if (i == xf5Var.S4) {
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
        int i9 = sf5Var.y;
        if (i9 >= 0) {
            if (i == xf5Var.f5) {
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
        int i10 = sf5Var.E;
        if (i10 >= 0) {
            if (i == xf5Var.g5) {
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
        int i11 = sf5Var.L;
        if (i11 >= 0) {
            if (i == xf5Var.R4) {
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
        int i12 = sf5Var.K;
        if (i12 >= 0) {
            if (i == xf5Var.e5) {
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
        int i13 = sf5Var.J;
        if (i13 < 0 || i13 != i2 || i != xf5Var.d5) {
            int i14 = xf5Var.y2 - 1;
            int i15 = sf5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= sf5Var.H && i2 < sf5Var.I && i >= (i7 = xf5Var.b5) && i < xf5Var.c5) {
                    return ((af2) xf5Var.u2.get(i - i7)).equals((af2) xf5Var.f2.get(i2 - sf5Var.H));
                }
                if (i2 >= sf5Var.d && i2 < sf5Var.e && i >= (i6 = xf5Var.T4) && i < xf5Var.U4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) xf5Var.t2.get(i - i6);
                    if (db7.C1(groupCallParticipant.peer) == db7.C1(((TLRPC.GroupCallParticipant) xf5Var.P2.g.get(i2 - sf5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= sf5Var.f && i2 < sf5Var.h && i >= (i5 = xf5Var.V4) && i < xf5Var.W4) {
                    return ((Long) xf5Var.v2.get(i - i5)).equals((Long) xf5Var.P2.j.get(i2 - sf5Var.f));
                } else {
                    if (i2 >= sf5Var.n && i2 < sf5Var.r && i >= (i4 = xf5Var.X4) && i < xf5Var.Y4) {
                        return ((Long) xf5Var.w2.get(i - i4)).equals((Long) xf5Var.P2.m.get(i2 - sf5Var.n));
                    }
                    if (i2 >= sf5Var.s && i2 < sf5Var.w && i >= (i3 = xf5Var.Z4) && i < xf5Var.a5) {
                        return ((Long) xf5Var.x2.get(i - i3)).equals((Long) xf5Var.P2.l.get(i2 - sf5Var.s));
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
