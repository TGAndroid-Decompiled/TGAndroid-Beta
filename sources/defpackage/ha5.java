package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ha5 extends eme {
    public final db5 a;

    public ha5(db5 db5Var) {
        this.a = db5Var;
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
        db5 db5Var = this.a;
        ya5 ya5Var = db5Var.I1;
        int i8 = ya5Var.x;
        if (i8 >= 0) {
            if (i == db5Var.W4) {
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
        int i9 = ya5Var.y;
        if (i9 >= 0) {
            if (i == db5Var.j5) {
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
        int i10 = ya5Var.E;
        if (i10 >= 0) {
            if (i == db5Var.k5) {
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
        int i11 = ya5Var.L;
        if (i11 >= 0) {
            if (i == db5Var.V4) {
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
        int i12 = ya5Var.K;
        if (i12 >= 0) {
            if (i == db5Var.i5) {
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
        int i13 = ya5Var.J;
        if (i13 < 0 || i13 != i2 || i != db5Var.h5) {
            int i14 = db5Var.C2 - 1;
            int i15 = ya5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= ya5Var.H && i2 < ya5Var.I && i >= (i7 = db5Var.f5) && i < db5Var.g5) {
                    return ((ce2) db5Var.y2.get(i - i7)).equals((ce2) db5Var.j2.get(i2 - ya5Var.H));
                }
                if (i2 >= ya5Var.d && i2 < ya5Var.e && i >= (i6 = db5Var.X4) && i < db5Var.Y4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) db5Var.x2.get(i - i6);
                    if (s67.B1(groupCallParticipant.peer) == s67.B1(((TLRPC.GroupCallParticipant) db5Var.T2.g.get(i2 - ya5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= ya5Var.f && i2 < ya5Var.h && i >= (i5 = db5Var.Z4) && i < db5Var.a5) {
                    return ((Long) db5Var.z2.get(i - i5)).equals((Long) db5Var.T2.j.get(i2 - ya5Var.f));
                } else {
                    if (i2 >= ya5Var.n && i2 < ya5Var.r && i >= (i4 = db5Var.b5) && i < db5Var.c5) {
                        return ((Long) db5Var.A2.get(i - i4)).equals((Long) db5Var.T2.m.get(i2 - ya5Var.n));
                    }
                    if (i2 >= ya5Var.s && i2 < ya5Var.w && i >= (i3 = db5Var.d5) && i < db5Var.e5) {
                        return ((Long) db5Var.B2.get(i - i3)).equals((Long) db5Var.T2.l.get(i2 - ya5Var.s));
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
