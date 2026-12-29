package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
public final class im4 extends klh {
    public final byte a;
    public final KeyEvent.Callback b;

    public im4(KeyEvent.Callback callback, byte b) {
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
                m6a m6aVar = (m6a) this.b;
                return ((j6a) m6aVar.n.get(i)).equals(m6aVar.r.get(i2));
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
                nm4 nm4Var = (nm4) callback;
                lm4 lm4Var = (lm4) nm4Var.j3.get(i);
                lm4 lm4Var2 = (lm4) nm4Var.i3.get(i2);
                if (!lm4Var.b(lm4Var2)) {
                    return false;
                }
                byte b2 = lm4Var.d;
                if (b2 == 4) {
                    TLObject tLObject = lm4Var.f;
                    if (tLObject instanceof k2d) {
                        TLObject tLObject2 = lm4Var2.f;
                        if (tLObject2 instanceof k2d) {
                            if (((k2d) tLObject).id != ((k2d) tLObject2).id) {
                                return false;
                            }
                        }
                    }
                    if (!(tLObject instanceof bxb)) {
                        return false;
                    }
                    TLObject tLObject3 = lm4Var2.f;
                    if (!(tLObject3 instanceof bxb) || ((bxb) tLObject).id != ((bxb) tLObject3).id) {
                        return false;
                    }
                } else if (b2 == 6) {
                    return lm4Var.c.equals(lm4Var2.c);
                } else {
                    if (b2 != 7) {
                        return false;
                    }
                }
                return true;
            case 1:
                og5 og5Var = (og5) callback;
                jg5 jg5Var = og5Var.H1;
                int i8 = jg5Var.x;
                if (i8 >= 0) {
                    if (i == og5Var.V4) {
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
                int i9 = jg5Var.y;
                if (i9 >= 0) {
                    if (i == og5Var.i5) {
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
                int i10 = jg5Var.H;
                if (i10 >= 0) {
                    if (i == og5Var.j5) {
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
                int i11 = jg5Var.O;
                if (i11 >= 0) {
                    if (i == og5Var.U4) {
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
                int i12 = jg5Var.N;
                if (i12 >= 0) {
                    if (i == og5Var.h5) {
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
                int i13 = jg5Var.M;
                if (i13 < 0 || i13 != i2 || i != og5Var.g5) {
                    int i14 = og5Var.B2 - 1;
                    int i15 = jg5Var.J - 1;
                    if (i == i14) {
                        if (i2 != i15) {
                            return false;
                        }
                    } else if (i2 == i15) {
                        return false;
                    } else {
                        if (i2 >= jg5Var.K && i2 < jg5Var.L && i >= (i7 = og5Var.e5) && i < og5Var.f5) {
                            return ((pe2) og5Var.x2.get(i - i7)).equals((pe2) og5Var.i2.get(i2 - jg5Var.K));
                        }
                        if (i2 >= jg5Var.d && i2 < jg5Var.e && i >= (i6 = og5Var.W4) && i < og5Var.X4) {
                            u3c u3cVar = (u3c) og5Var.w2.get(i - i6);
                            if (dc7.G1(u3cVar.peer) != dc7.G1(((u3c) og5Var.S2.g.get(i2 - jg5Var.d)).peer)) {
                                return false;
                            }
                            if (i != i2 && u3cVar.lastActiveDate != u3cVar.active_date) {
                                return false;
                            }
                        } else if (i2 >= jg5Var.f && i2 < jg5Var.h && i >= (i5 = og5Var.Y4) && i < og5Var.Z4) {
                            return ((Long) og5Var.y2.get(i - i5)).equals((Long) og5Var.S2.j.get(i2 - jg5Var.f));
                        } else {
                            if (i2 >= jg5Var.n && i2 < jg5Var.r && i >= (i4 = og5Var.a5) && i < og5Var.b5) {
                                return ((Long) og5Var.z2.get(i - i4)).equals((Long) og5Var.S2.m.get(i2 - jg5Var.n));
                            }
                            if (i2 < jg5Var.s || i2 >= jg5Var.w || i < (i3 = og5Var.c5) || i >= og5Var.d5) {
                                return false;
                            }
                            return ((Long) og5Var.A2.get(i - i3)).equals((Long) og5Var.S2.l.get(i2 - jg5Var.s));
                        }
                    }
                }
                return true;
            default:
                m6a m6aVar = (m6a) callback;
                if (((j6a) m6aVar.n.get(i)).a.h != ((j6a) m6aVar.r.get(i2)).a.h) {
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
                return ((nm4) callback).i3.size();
            case 1:
                return ((og5) callback).H1.J;
            default:
                return ((m6a) callback).r.size();
        }
    }

    @Override
    public final int d() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                return ((nm4) callback).j3.size();
            case 1:
                return ((og5) callback).B2;
            default:
                return ((m6a) callback).n.size();
        }
    }
}
