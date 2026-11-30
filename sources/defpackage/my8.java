package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class my8 extends qa9 {
    public final Context c;
    public final oy8 d;

    public my8(oy8 oy8Var, Context context) {
        this.d = oy8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int b = ub9Var.b();
        oy8 oy8Var = this.d;
        if (b == oy8Var.G) {
            return oy8Var.r;
        }
        if (ub9Var.b() == oy8Var.Y) {
            return true;
        }
        switch (ub9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return oy8Var.r;
            default:
                return true;
        }
    }

    @Override
    public final int b() {
        return this.d.a0;
    }

    @Override
    public final int d(int i) {
        oy8 oy8Var = this.d;
        if (i != oy8Var.x && i != oy8Var.M && i != oy8Var.V && i != oy8Var.R) {
            if (i != oy8Var.H && i != oy8Var.I && i != oy8Var.K && i != oy8Var.J && i != oy8Var.S && i != oy8Var.T && i != oy8Var.Y) {
                if (i != oy8Var.P && i != oy8Var.X && i != oy8Var.L && i != oy8Var.U) {
                    if (i == oy8Var.W) {
                        return 3;
                    }
                    if (i != oy8Var.N && i != oy8Var.O) {
                        if (i == oy8Var.y) {
                            return 5;
                        }
                        if (i != oy8Var.E && i != oy8Var.Z) {
                            if (i == oy8Var.F || i == oy8Var.G || i == oy8Var.Q) {
                                return 7;
                            }
                            return 0;
                        }
                        return 6;
                    }
                    return 4;
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        String f0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject M0;
        int i7;
        boolean z;
        int i8;
        oy8 oy8Var = this.d;
        trb trbVar = oy8Var.e;
        long j = oy8Var.h;
        long j2 = oy8Var.f;
        int i9 = ub9Var.f;
        View view = ub9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                oh5 oh5Var = (oh5) view;
                if (i == oy8Var.x) {
                    oh5Var.setText(xd6.M0(2131750427, null));
                    return;
                } else if (i == oy8Var.M) {
                    oh5Var.setText(xd6.M0(2131746358, null));
                    return;
                } else if (i == oy8Var.V) {
                    oh5Var.setText(xd6.M0(2131747623, null));
                    return;
                } else if (i == oy8Var.R) {
                    oh5Var.setText(xd6.M0(2131742923, null));
                    return;
                } else {
                    return;
                }
            case 1:
                oqb oqbVar = (oqb) view;
                String p = ls7.p(j2, j, false);
                i2 = ((e) oy8Var).currentAccount;
                SharedPreferences sharedPreferences = ef7.s1(i2).X3;
                if (i == oy8Var.Y) {
                    oqbVar.b(xd6.M0(2131745823, null), false);
                    vsb.X(oqbVar.getTextView(), xrb.q7, trbVar);
                    return;
                }
                vsb.X(oqbVar.getTextView(), xrb.G6, trbVar);
                if (i == oy8Var.H) {
                    String string = sharedPreferences.getString(b00.i("sound_", p), xd6.M0(2131745000, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = oy8Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            f0 = xd6.M0(2131751636, null);
                        } else {
                            f0 = dt7.f0(c, c.file_name_fixed);
                        }
                        string = f0;
                    } else if (string.equals("NoSound")) {
                        string = xd6.M0(2131747874, null);
                    } else if (string.equals("Default")) {
                        string = xd6.M0(2131745000, null);
                    }
                    oqbVar.c(xd6.M0(2131745003, null), string, false, true);
                    return;
                } else if (i == oy8Var.S) {
                    String string2 = sharedPreferences.getString(b00.i("ringtone_", p), xd6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = xd6.M0(2131747874, null);
                    }
                    oqbVar.c(xd6.M0(2131742885, null), string2, false, false);
                    return;
                } else if (i == oy8Var.I) {
                    int g = uv6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = xd6.M0(2131743261, null);
                            String M03 = xd6.M0(2131745086, null);
                            if (oy8Var.J == -1 && oy8Var.K == -1) {
                                z2 = false;
                            }
                            oqbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = xd6.M0(2131743261, null);
                            String M05 = xd6.M0(2131743259, null);
                            if (oy8Var.J == -1 && oy8Var.K == -1) {
                                z2 = false;
                            }
                            oqbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = xd6.M0(2131743261, null);
                            String M07 = xd6.M0(2131748469, null);
                            if (oy8Var.J == -1 && oy8Var.K == -1) {
                                z2 = false;
                            }
                            oqbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = xd6.M0(2131743261, null);
                    String M09 = xd6.M0(2131743260, null);
                    if (oy8Var.J == -1 && oy8Var.K == -1) {
                        z2 = false;
                    }
                    oqbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == oy8Var.K) {
                    int g2 = uv6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747602, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747599, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747601, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747600, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747598, null), false, false);
                        return;
                    }
                } else if (i == oy8Var.J) {
                    int g3 = uv6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = uv6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = xd6.M0(2131745020, null);
                        String M011 = xd6.M0(2131745019, null);
                        if (oy8Var.K == -1) {
                            z2 = false;
                        }
                        oqbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = xd6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = xd6.M0(2131745020, null);
                    String a0 = xd6.a0("SmartNotificationsInfo", null, 2131745018, Integer.valueOf(g3), G);
                    if (oy8Var.K == -1) {
                        z2 = false;
                    }
                    oqbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == oy8Var.T) {
                    int g5 = uv6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            oqbVar.c(xd6.M0(2131743261, null), xd6.M0(2131745086, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            oqbVar.c(xd6.M0(2131743261, null), xd6.M0(2131743259, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            oqbVar.c(xd6.M0(2131743261, null), xd6.M0(2131748469, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    oqbVar.c(xd6.M0(2131743261, null), xd6.M0(2131743260, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                fpb fpbVar = (fpb) view;
                fpbVar.setFixedSize(0);
                if (i == oy8Var.P) {
                    fpbVar.setText(xd6.M0(2131746357, null));
                    return;
                } else if (i == oy8Var.X) {
                    fpbVar.setText(xd6.M0(2131747621, null));
                    return;
                } else if (i == oy8Var.L) {
                    if (oy8Var.K == -1) {
                        fpbVar.setText("");
                        return;
                    } else {
                        fpbVar.setText(xd6.M0(2131746590, null));
                        return;
                    }
                } else if (i == oy8Var.U) {
                    fpbVar.setText(xd6.M0(2131742888, null));
                    return;
                } else {
                    return;
                }
            case 3:
                vob vobVar = (vob) view;
                String p2 = ls7.p(j2, j, false);
                i3 = ((e) oy8Var).currentAccount;
                SharedPreferences sharedPreferences2 = ef7.s1(i3).X3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = uv6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (ig3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (vob.f[i10] == i4) {
                            i4 = vob.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                vobVar.b(i4, xd6.M0(2131747622, null), false);
                return;
            case 4:
                w59 w59Var = (w59) view;
                i5 = ((e) oy8Var).currentAccount;
                SharedPreferences sharedPreferences3 = ef7.s1(i5).X3;
                int g6 = uv6.g("popup_", ls7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (ig3.y(j2)) {
                        str = "popupGroup";
                    } else {
                        str = "popupAll";
                    }
                    if (sharedPreferences3.getInt(str, 0) != 0) {
                        g6 = 1;
                    } else {
                        g6 = 2;
                    }
                }
                if (i == oy8Var.N) {
                    String M013 = xd6.M0(2131746818, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    w59Var.c(M013, z3, true);
                    w59Var.setTag(1);
                    return;
                } else if (i == oy8Var.O) {
                    String M014 = xd6.M0(2131746819, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    w59Var.c(M014, z2, false);
                    w59Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                sec secVar = (sec) view;
                if (ig3.D(j2)) {
                    i7 = ((e) oy8Var).currentAccount;
                    M0 = ef7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) oy8Var).currentAccount;
                    M0 = ef7.s1(i6).M0(Long.valueOf(-j2));
                }
                secVar.a(null, M0);
                return;
            case 6:
                kga kgaVar = (kga) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= oy8Var.a0 - 1) {
                    z2 = false;
                }
                if (kgaVar.c != z || kgaVar.d != z2) {
                    kgaVar.c = z;
                    kgaVar.d = z2;
                    int i11 = kgaVar.b;
                    if (i11 == 0) {
                        kgaVar.setBackground(null);
                        return;
                    } else {
                        kgaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                tob tobVar = (tob) view;
                i8 = ((e) oy8Var).currentAccount;
                SharedPreferences sharedPreferences4 = ef7.s1(i8).X3;
                if (i == oy8Var.F) {
                    tobVar.f(xd6.M0(2131747643, null), oy8Var.r, true);
                    return;
                } else if (i == oy8Var.G) {
                    String p3 = ls7.p(j2, j, false);
                    tobVar.f(xd6.M0(2131748283, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == oy8Var.Q) {
                    String i12 = b00.i("stories_", ls7.p(j2, j, false));
                    if (oy8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    tobVar.f(xd6.M0(2131744393, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View oh5Var;
        trb trbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                oh5Var = new oh5(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 1:
                oh5Var = new oqb(0, trbVar, context);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 2:
                oh5Var = new fpb(context, trbVar);
                break;
            case 3:
                oh5Var = new vob(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 4:
                oh5Var = new w59(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 5:
                oh5Var = new sec(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 6:
                oh5Var = new kga(context, (jl9) null);
                break;
            default:
                oh5Var = new tob(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
        }
        return uv6.h(oh5Var, oh5Var, -1, -2);
    }

    @Override
    public final void y(ub9 ub9Var) {
        int i = ub9Var.f;
        View view = ub9Var.a;
        oy8 oy8Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            tob tobVar = (tob) view;
                            if (ub9Var.b() == oy8Var.G) {
                                tobVar.e(null, oy8Var.r);
                                return;
                            } else if (ub9Var.b() == oy8Var.Q) {
                                tobVar.e(null, oy8Var.r);
                                return;
                            } else {
                                tobVar.e(null, true);
                                return;
                            }
                        }
                        ((w59) view).b(null, oy8Var.r);
                        return;
                    }
                    ((vob) view).a(null, oy8Var.r);
                    return;
                }
                ((fpb) view).c(null, oy8Var.r);
                return;
            }
            oqb oqbVar = (oqb) view;
            if (ub9Var.b() == oy8Var.Y) {
                oqbVar.a(null, true);
                return;
            } else {
                oqbVar.a(null, oy8Var.r);
                return;
            }
        }
        ((oh5) view).a(null, oy8Var.r);
    }
}
