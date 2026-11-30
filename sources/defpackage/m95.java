package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m95 extends nle {
    public final ha5 a;

    public m95(ha5 ha5Var) {
        this.a = ha5Var;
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
        ha5 ha5Var = this.a;
        ca5 ca5Var = ha5Var.I1;
        int i8 = ca5Var.x;
        if (i8 >= 0) {
            if (i == ha5Var.W4) {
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
        int i9 = ca5Var.y;
        if (i9 >= 0) {
            if (i == ha5Var.j5) {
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
        int i10 = ca5Var.E;
        if (i10 >= 0) {
            if (i == ha5Var.k5) {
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
        int i11 = ca5Var.L;
        if (i11 >= 0) {
            if (i == ha5Var.V4) {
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
        int i12 = ca5Var.K;
        if (i12 >= 0) {
            if (i == ha5Var.i5) {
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
        int i13 = ca5Var.J;
        if (i13 < 0 || i13 != i2 || i != ha5Var.h5) {
            int i14 = ha5Var.C2 - 1;
            int i15 = ca5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= ca5Var.H && i2 < ca5Var.I && i >= (i7 = ha5Var.f5) && i < ha5Var.g5) {
                    return ((ed2) ha5Var.y2.get(i - i7)).equals((ed2) ha5Var.j2.get(i2 - ca5Var.H));
                }
                if (i2 >= ca5Var.d && i2 < ca5Var.e && i >= (i6 = ha5Var.X4) && i < ha5Var.Y4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ha5Var.x2.get(i - i6);
                    if (y57.B1(groupCallParticipant.peer) == y57.B1(((TLRPC.GroupCallParticipant) ha5Var.T2.g.get(i2 - ca5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= ca5Var.f && i2 < ca5Var.h && i >= (i5 = ha5Var.Z4) && i < ha5Var.a5) {
                    return ((Long) ha5Var.z2.get(i - i5)).equals((Long) ha5Var.T2.j.get(i2 - ca5Var.f));
                } else {
                    if (i2 >= ca5Var.n && i2 < ca5Var.r && i >= (i4 = ha5Var.b5) && i < ha5Var.c5) {
                        return ((Long) ha5Var.A2.get(i - i4)).equals((Long) ha5Var.T2.m.get(i2 - ca5Var.n));
                    }
                    if (i2 >= ca5Var.s && i2 < ca5Var.w && i >= (i3 = ha5Var.d5) && i < ha5Var.e5) {
                        return ((Long) ha5Var.B2.get(i - i3)).equals((Long) ha5Var.T2.l.get(i2 - ca5Var.s));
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
        return this.a.I1.G;
    }

    @Override
    public final int d() {
        return this.a.C2;
    }
}
