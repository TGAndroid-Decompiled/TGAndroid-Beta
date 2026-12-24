package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dl5 extends k7f {
    public final yl5 a;

    public dl5(yl5 yl5Var) {
        this.a = yl5Var;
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
        yl5 yl5Var = this.a;
        tl5 tl5Var = yl5Var.H1;
        int i8 = tl5Var.x;
        if (i8 >= 0) {
            if (i == yl5Var.V4) {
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
        int i9 = tl5Var.y;
        if (i9 >= 0) {
            if (i == yl5Var.i5) {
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
        int i10 = tl5Var.H;
        if (i10 >= 0) {
            if (i == yl5Var.j5) {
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
        int i11 = tl5Var.O;
        if (i11 >= 0) {
            if (i == yl5Var.U4) {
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
        int i12 = tl5Var.N;
        if (i12 >= 0) {
            if (i == yl5Var.h5) {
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
        int i13 = tl5Var.M;
        if (i13 < 0 || i13 != i2 || i != yl5Var.g5) {
            int i14 = yl5Var.B2 - 1;
            int i15 = tl5Var.J - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= tl5Var.K && i2 < tl5Var.L && i >= (i7 = yl5Var.e5) && i < yl5Var.f5) {
                    return ((gh2) yl5Var.x2.get(i - i7)).equals((gh2) yl5Var.i2.get(i2 - tl5Var.K));
                }
                if (i2 >= tl5Var.d && i2 < tl5Var.e && i >= (i6 = yl5Var.W4) && i < yl5Var.X4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yl5Var.w2.get(i - i6);
                    if (fi7.F1(groupCallParticipant.peer) == fi7.F1(((TLRPC.GroupCallParticipant) yl5Var.S2.g.get(i2 - tl5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= tl5Var.f && i2 < tl5Var.h && i >= (i5 = yl5Var.Y4) && i < yl5Var.Z4) {
                    return ((Long) yl5Var.y2.get(i - i5)).equals((Long) yl5Var.S2.j.get(i2 - tl5Var.f));
                } else {
                    if (i2 >= tl5Var.n && i2 < tl5Var.r && i >= (i4 = yl5Var.a5) && i < yl5Var.b5) {
                        return ((Long) yl5Var.z2.get(i - i4)).equals((Long) yl5Var.S2.m.get(i2 - tl5Var.n));
                    }
                    if (i2 >= tl5Var.s && i2 < tl5Var.w && i >= (i3 = yl5Var.c5) && i < yl5Var.d5) {
                        return ((Long) yl5Var.A2.get(i - i3)).equals((Long) yl5Var.S2.l.get(i2 - tl5Var.s));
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
