package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
public final class vj4 extends zth {
    public final byte a;
    public final KeyEvent.Callback b;

    public vj4(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                n0a n0aVar = (n0a) this.b;
                return ((k0a) n0aVar.n.get(i)).equals(n0aVar.r.get(i2));
        }
    }

    @Override
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ak4 ak4Var = (ak4) callback;
                yj4 yj4Var = (yj4) ak4Var.j3.get(i);
                yj4 yj4Var2 = (yj4) ak4Var.i3.get(i2);
                if (!yj4Var.b(yj4Var2)) {
                    return false;
                }
                byte b2 = yj4Var.d;
                if (b2 == 4) {
                    TLObject tLObject = yj4Var.f;
                    if (tLObject instanceof s8d) {
                        TLObject tLObject2 = yj4Var2.f;
                        if (tLObject2 instanceof s8d) {
                            if (((s8d) tLObject).id != ((s8d) tLObject2).id) {
                                return false;
                            }
                        }
                    }
                    if (!(tLObject instanceof iqb)) {
                        return false;
                    }
                    TLObject tLObject3 = yj4Var2.f;
                    if (!(tLObject3 instanceof iqb) || ((iqb) tLObject).id != ((iqb) tLObject3).id) {
                        return false;
                    }
                } else if (b2 == 6) {
                    return yj4Var.c.equals(yj4Var2.c);
                } else {
                    if (b2 != 7) {
                        return false;
                    }
                }
                return true;
            case 1:
                rd5 rd5Var = (rd5) callback;
                md5 md5Var = rd5Var.H1;
                int i8 = md5Var.x;
                if (i8 >= 0) {
                    if (i == rd5Var.V4) {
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
                int i9 = md5Var.y;
                if (i9 >= 0) {
                    if (i == rd5Var.i5) {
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
                int i10 = md5Var.H;
                if (i10 >= 0) {
                    if (i == rd5Var.j5) {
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
                int i11 = md5Var.O;
                if (i11 >= 0) {
                    if (i == rd5Var.U4) {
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
                int i12 = md5Var.N;
                if (i12 >= 0) {
                    if (i == rd5Var.h5) {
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
                int i13 = md5Var.M;
                if (i13 < 0 || i13 != i2 || i != rd5Var.g5) {
                    int i14 = rd5Var.B2 - 1;
                    int i15 = md5Var.J - 1;
                    if (i == i14) {
                        if (i2 != i15) {
                            return false;
                        }
                    } else if (i2 == i15) {
                        return false;
                    } else {
                        if (i2 >= md5Var.K && i2 < md5Var.L && i >= (i7 = rd5Var.e5) && i < rd5Var.f5) {
                            return ((fd2) rd5Var.x2.get(i - i7)).equals((fd2) rd5Var.i2.get(i2 - md5Var.K));
                        }
                        if (i2 >= md5Var.d && i2 < md5Var.e && i >= (i6 = rd5Var.W4) && i < rd5Var.X4) {
                            xyb xybVar = (xyb) rd5Var.w2.get(i - i6);
                            if (z77.G1(xybVar.peer) != z77.G1(((xyb) rd5Var.S2.g.get(i2 - md5Var.d)).peer)) {
                                return false;
                            }
                            if (i != i2 && xybVar.lastActiveDate != xybVar.active_date) {
                                return false;
                            }
                        } else if (i2 >= md5Var.f && i2 < md5Var.h && i >= (i5 = rd5Var.Y4) && i < rd5Var.Z4) {
                            return ((Long) rd5Var.y2.get(i - i5)).equals((Long) rd5Var.S2.j.get(i2 - md5Var.f));
                        } else {
                            if (i2 >= md5Var.n && i2 < md5Var.r && i >= (i4 = rd5Var.a5) && i < rd5Var.b5) {
                                return ((Long) rd5Var.z2.get(i - i4)).equals((Long) rd5Var.S2.m.get(i2 - md5Var.n));
                            }
                            if (i2 < md5Var.s || i2 >= md5Var.w || i < (i3 = rd5Var.c5) || i >= rd5Var.d5) {
                                return false;
                            }
                            return ((Long) rd5Var.A2.get(i - i3)).equals((Long) rd5Var.S2.l.get(i2 - md5Var.s));
                        }
                    }
                }
                return true;
            default:
                n0a n0aVar = (n0a) callback;
                if (((k0a) n0aVar.n.get(i)).a.h != ((k0a) n0aVar.r.get(i2)).a.h) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int c() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                return ((ak4) callback).i3.size();
            case 1:
                return ((rd5) callback).H1.J;
            default:
                return ((n0a) callback).r.size();
        }
    }

    @Override
    public final int d() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                return ((ak4) callback).j3.size();
            case 1:
                return ((rd5) callback).B2;
            default:
                return ((n0a) callback).n.size();
        }
    }
}
