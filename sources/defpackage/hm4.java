package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
public final class hm4 extends uhh {
    public final byte a;
    public final KeyEvent.Callback b;

    public hm4(KeyEvent.Callback callback, byte b) {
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
                r4a r4aVar = (r4a) this.b;
                return ((o4a) r4aVar.n.get(i)).equals(r4aVar.r.get(i2));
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
                mm4 mm4Var = (mm4) callback;
                km4 km4Var = (km4) mm4Var.j3.get(i);
                km4 km4Var2 = (km4) mm4Var.i3.get(i2);
                if (!km4Var.b(km4Var2)) {
                    return false;
                }
                byte b2 = km4Var.d;
                if (b2 == 4) {
                    TLObject tLObject = km4Var.f;
                    if (tLObject instanceof qzc) {
                        TLObject tLObject2 = km4Var2.f;
                        if (tLObject2 instanceof qzc) {
                            if (((qzc) tLObject).id != ((qzc) tLObject2).id) {
                                return false;
                            }
                        }
                    }
                    if (!(tLObject instanceof tub)) {
                        return false;
                    }
                    TLObject tLObject3 = km4Var2.f;
                    if (!(tLObject3 instanceof tub) || ((tub) tLObject).id != ((tub) tLObject3).id) {
                        return false;
                    }
                } else if (b2 == 6) {
                    return km4Var.c.equals(km4Var2.c);
                } else {
                    if (b2 != 7) {
                        return false;
                    }
                }
                return true;
            case 1:
                mg5 mg5Var = (mg5) callback;
                hg5 hg5Var = mg5Var.H1;
                int i8 = hg5Var.x;
                if (i8 >= 0) {
                    if (i == mg5Var.V4) {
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
                int i9 = hg5Var.y;
                if (i9 >= 0) {
                    if (i == mg5Var.i5) {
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
                int i10 = hg5Var.H;
                if (i10 >= 0) {
                    if (i == mg5Var.j5) {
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
                int i11 = hg5Var.O;
                if (i11 >= 0) {
                    if (i == mg5Var.U4) {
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
                int i12 = hg5Var.N;
                if (i12 >= 0) {
                    if (i == mg5Var.h5) {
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
                int i13 = hg5Var.M;
                if (i13 < 0 || i13 != i2 || i != mg5Var.g5) {
                    int i14 = mg5Var.B2 - 1;
                    int i15 = hg5Var.J - 1;
                    if (i == i14) {
                        if (i2 != i15) {
                            return false;
                        }
                    } else if (i2 == i15) {
                        return false;
                    } else {
                        if (i2 >= hg5Var.K && i2 < hg5Var.L && i >= (i7 = mg5Var.e5) && i < mg5Var.f5) {
                            return ((oe2) mg5Var.x2.get(i - i7)).equals((oe2) mg5Var.i2.get(i2 - hg5Var.K));
                        }
                        if (i2 >= hg5Var.d && i2 < hg5Var.e && i >= (i6 = mg5Var.W4) && i < mg5Var.X4) {
                            d1c d1cVar = (d1c) mg5Var.w2.get(i - i6);
                            if (xa7.G1(d1cVar.peer) != xa7.G1(((d1c) mg5Var.S2.g.get(i2 - hg5Var.d)).peer)) {
                                return false;
                            }
                            if (i != i2 && d1cVar.lastActiveDate != d1cVar.active_date) {
                                return false;
                            }
                        } else if (i2 >= hg5Var.f && i2 < hg5Var.h && i >= (i5 = mg5Var.Y4) && i < mg5Var.Z4) {
                            return ((Long) mg5Var.y2.get(i - i5)).equals((Long) mg5Var.S2.j.get(i2 - hg5Var.f));
                        } else {
                            if (i2 >= hg5Var.n && i2 < hg5Var.r && i >= (i4 = mg5Var.a5) && i < mg5Var.b5) {
                                return ((Long) mg5Var.z2.get(i - i4)).equals((Long) mg5Var.S2.m.get(i2 - hg5Var.n));
                            }
                            if (i2 < hg5Var.s || i2 >= hg5Var.w || i < (i3 = mg5Var.c5) || i >= mg5Var.d5) {
                                return false;
                            }
                            return ((Long) mg5Var.A2.get(i - i3)).equals((Long) mg5Var.S2.l.get(i2 - hg5Var.s));
                        }
                    }
                }
                return true;
            default:
                r4a r4aVar = (r4a) callback;
                if (((o4a) r4aVar.n.get(i)).a.h != ((o4a) r4aVar.r.get(i2)).a.h) {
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
                return ((mm4) callback).i3.size();
            case 1:
                return ((mg5) callback).H1.J;
            default:
                return ((r4a) callback).r.size();
        }
    }

    @Override
    public final int d() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                return ((mm4) callback).j3.size();
            case 1:
                return ((mg5) callback).B2;
            default:
                return ((r4a) callback).n.size();
        }
    }
}
