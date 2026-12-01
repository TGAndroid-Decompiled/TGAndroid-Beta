package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pz8 extends sb9 {
    public final Context c;
    public final rz8 d;

    public pz8(rz8 rz8Var, Context context) {
        this.d = rz8Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int b = yc9Var.b();
        rz8 rz8Var = this.d;
        if (b == rz8Var.G) {
            return rz8Var.r;
        }
        if (yc9Var.b() == rz8Var.Y) {
            return true;
        }
        switch (yc9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return rz8Var.r;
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
        rz8 rz8Var = this.d;
        if (i != rz8Var.x && i != rz8Var.M && i != rz8Var.V && i != rz8Var.R) {
            if (i != rz8Var.H && i != rz8Var.I && i != rz8Var.K && i != rz8Var.J && i != rz8Var.S && i != rz8Var.T && i != rz8Var.Y) {
                if (i != rz8Var.P && i != rz8Var.X && i != rz8Var.L && i != rz8Var.U) {
                    if (i == rz8Var.W) {
                        return 3;
                    }
                    if (i != rz8Var.N && i != rz8Var.O) {
                        if (i == rz8Var.y) {
                            return 5;
                        }
                        if (i != rz8Var.E && i != rz8Var.Z) {
                            if (i == rz8Var.F || i == rz8Var.G || i == rz8Var.Q) {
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
    public final void t(yc9 yc9Var, int i) {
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
        rz8 rz8Var = this.d;
        ysb ysbVar = rz8Var.e;
        long j = rz8Var.h;
        long j2 = rz8Var.f;
        int i9 = yc9Var.f;
        View view = yc9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                mi5 mi5Var = (mi5) view;
                if (i == rz8Var.x) {
                    mi5Var.setText(ve6.M0(2131750427, null));
                    return;
                } else if (i == rz8Var.M) {
                    mi5Var.setText(ve6.M0(2131746358, null));
                    return;
                } else if (i == rz8Var.V) {
                    mi5Var.setText(ve6.M0(2131747623, null));
                    return;
                } else if (i == rz8Var.R) {
                    mi5Var.setText(ve6.M0(2131742923, null));
                    return;
                } else {
                    return;
                }
            case 1:
                trb trbVar = (trb) view;
                String p = ot7.p(j2, j, false);
                i2 = ((e) rz8Var).currentAccount;
                SharedPreferences sharedPreferences = fg7.s1(i2).X3;
                if (i == rz8Var.Y) {
                    trbVar.b(ve6.M0(2131745823, null), false);
                    aub.X(trbVar.getTextView(), ctb.q7, ysbVar);
                    return;
                }
                aub.X(trbVar.getTextView(), ctb.G6, ysbVar);
                if (i == rz8Var.H) {
                    String string = sharedPreferences.getString(m00.i("sound_", p), ve6.M0(2131745000, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = rz8Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            f0 = ve6.M0(2131751636, null);
                        } else {
                            f0 = hu7.f0(c, c.file_name_fixed);
                        }
                        string = f0;
                    } else if (string.equals("NoSound")) {
                        string = ve6.M0(2131747874, null);
                    } else if (string.equals("Default")) {
                        string = ve6.M0(2131745000, null);
                    }
                    trbVar.c(ve6.M0(2131745003, null), string, false, true);
                    return;
                } else if (i == rz8Var.S) {
                    String string2 = sharedPreferences.getString(m00.i("ringtone_", p), ve6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = ve6.M0(2131747874, null);
                    }
                    trbVar.c(ve6.M0(2131742885, null), string2, false, false);
                    return;
                } else if (i == rz8Var.I) {
                    int g = sw6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = ve6.M0(2131743261, null);
                            String M03 = ve6.M0(2131745086, null);
                            if (rz8Var.J == -1 && rz8Var.K == -1) {
                                z2 = false;
                            }
                            trbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = ve6.M0(2131743261, null);
                            String M05 = ve6.M0(2131743259, null);
                            if (rz8Var.J == -1 && rz8Var.K == -1) {
                                z2 = false;
                            }
                            trbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = ve6.M0(2131743261, null);
                            String M07 = ve6.M0(2131748469, null);
                            if (rz8Var.J == -1 && rz8Var.K == -1) {
                                z2 = false;
                            }
                            trbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = ve6.M0(2131743261, null);
                    String M09 = ve6.M0(2131743260, null);
                    if (rz8Var.J == -1 && rz8Var.K == -1) {
                        z2 = false;
                    }
                    trbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == rz8Var.K) {
                    int g2 = sw6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747602, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747599, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747601, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747600, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747598, null), false, false);
                        return;
                    }
                } else if (i == rz8Var.J) {
                    int g3 = sw6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = sw6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = ve6.M0(2131745020, null);
                        String M011 = ve6.M0(2131745019, null);
                        if (rz8Var.K == -1) {
                            z2 = false;
                        }
                        trbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = ve6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = ve6.M0(2131745020, null);
                    String a0 = ve6.a0("SmartNotificationsInfo", null, 2131745018, Integer.valueOf(g3), G);
                    if (rz8Var.K == -1) {
                        z2 = false;
                    }
                    trbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == rz8Var.T) {
                    int g5 = sw6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            trbVar.c(ve6.M0(2131743261, null), ve6.M0(2131745086, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            trbVar.c(ve6.M0(2131743261, null), ve6.M0(2131743259, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            trbVar.c(ve6.M0(2131743261, null), ve6.M0(2131748469, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    trbVar.c(ve6.M0(2131743261, null), ve6.M0(2131743260, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                lqb lqbVar = (lqb) view;
                lqbVar.setFixedSize(0);
                if (i == rz8Var.P) {
                    lqbVar.setText(ve6.M0(2131746357, null));
                    return;
                } else if (i == rz8Var.X) {
                    lqbVar.setText(ve6.M0(2131747621, null));
                    return;
                } else if (i == rz8Var.L) {
                    if (rz8Var.K == -1) {
                        lqbVar.setText("");
                        return;
                    } else {
                        lqbVar.setText(ve6.M0(2131746590, null));
                        return;
                    }
                } else if (i == rz8Var.U) {
                    lqbVar.setText(ve6.M0(2131742888, null));
                    return;
                } else {
                    return;
                }
            case 3:
                bqb bqbVar = (bqb) view;
                String p2 = ot7.p(j2, j, false);
                i3 = ((e) rz8Var).currentAccount;
                SharedPreferences sharedPreferences2 = fg7.s1(i3).X3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = sw6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (bh3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (bqb.f[i10] == i4) {
                            i4 = bqb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                bqbVar.b(i4, ve6.M0(2131747622, null), false);
                return;
            case 4:
                y69 y69Var = (y69) view;
                i5 = ((e) rz8Var).currentAccount;
                SharedPreferences sharedPreferences3 = fg7.s1(i5).X3;
                int g6 = sw6.g("popup_", ot7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (bh3.y(j2)) {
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
                if (i == rz8Var.N) {
                    String M013 = ve6.M0(2131746818, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    y69Var.c(M013, z3, true);
                    y69Var.setTag(1);
                    return;
                } else if (i == rz8Var.O) {
                    String M014 = ve6.M0(2131746819, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    y69Var.c(M014, z2, false);
                    y69Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                xfc xfcVar = (xfc) view;
                if (bh3.D(j2)) {
                    i7 = ((e) rz8Var).currentAccount;
                    M0 = fg7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) rz8Var).currentAccount;
                    M0 = fg7.s1(i6).M0(Long.valueOf(-j2));
                }
                xfcVar.a(null, M0);
                return;
            case 6:
                oha ohaVar = (oha) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= rz8Var.a0 - 1) {
                    z2 = false;
                }
                if (ohaVar.c != z || ohaVar.d != z2) {
                    ohaVar.c = z;
                    ohaVar.d = z2;
                    int i11 = ohaVar.b;
                    if (i11 == 0) {
                        ohaVar.setBackground(null);
                        return;
                    } else {
                        ohaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                zpb zpbVar = (zpb) view;
                i8 = ((e) rz8Var).currentAccount;
                SharedPreferences sharedPreferences4 = fg7.s1(i8).X3;
                if (i == rz8Var.F) {
                    zpbVar.f(ve6.M0(2131747643, null), rz8Var.r, true);
                    return;
                } else if (i == rz8Var.G) {
                    String p3 = ot7.p(j2, j, false);
                    zpbVar.f(ve6.M0(2131748283, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == rz8Var.Q) {
                    String i12 = m00.i("stories_", ot7.p(j2, j, false));
                    if (rz8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    zpbVar.f(ve6.M0(2131744393, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View mi5Var;
        ysb ysbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                mi5Var = new mi5(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 1:
                mi5Var = new trb(0, ysbVar, context);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 2:
                mi5Var = new lqb(context, ysbVar);
                break;
            case 3:
                mi5Var = new bqb(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 4:
                mi5Var = new y69(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 5:
                mi5Var = new xfc(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 6:
                mi5Var = new oha(context, (mm9) null);
                break;
            default:
                mi5Var = new zpb(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
        }
        return sw6.h(mi5Var, mi5Var, -1, -2);
    }

    @Override
    public final void y(yc9 yc9Var) {
        int i = yc9Var.f;
        View view = yc9Var.a;
        rz8 rz8Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            zpb zpbVar = (zpb) view;
                            if (yc9Var.b() == rz8Var.G) {
                                zpbVar.e(null, rz8Var.r);
                                return;
                            } else if (yc9Var.b() == rz8Var.Q) {
                                zpbVar.e(null, rz8Var.r);
                                return;
                            } else {
                                zpbVar.e(null, true);
                                return;
                            }
                        }
                        ((y69) view).b(null, rz8Var.r);
                        return;
                    }
                    ((bqb) view).a(null, rz8Var.r);
                    return;
                }
                ((lqb) view).c(null, rz8Var.r);
                return;
            }
            trb trbVar = (trb) view;
            if (yc9Var.b() == rz8Var.Y) {
                trbVar.a(null, true);
                return;
            } else {
                trbVar.a(null, rz8Var.r);
                return;
            }
        }
        ((mi5) view).a(null, rz8Var.r);
    }
}
