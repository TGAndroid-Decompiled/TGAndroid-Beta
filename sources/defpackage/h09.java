package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h09 extends lc9 {
    public final Context c;
    public final j09 d;

    public h09(j09 j09Var, Context context) {
        this.d = j09Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        j09 j09Var = this.d;
        if (b == j09Var.G) {
            return j09Var.r;
        }
        if (pd9Var.b() == j09Var.Y) {
            return true;
        }
        switch (pd9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return j09Var.r;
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
        j09 j09Var = this.d;
        if (i != j09Var.x && i != j09Var.M && i != j09Var.V && i != j09Var.R) {
            if (i != j09Var.H && i != j09Var.I && i != j09Var.K && i != j09Var.J && i != j09Var.S && i != j09Var.T && i != j09Var.Y) {
                if (i != j09Var.P && i != j09Var.X && i != j09Var.L && i != j09Var.U) {
                    if (i == j09Var.W) {
                        return 3;
                    }
                    if (i != j09Var.N && i != j09Var.O) {
                        if (i == j09Var.y) {
                            return 5;
                        }
                        if (i != j09Var.E && i != j09Var.Z) {
                            if (i == j09Var.F || i == j09Var.G || i == j09Var.Q) {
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
    public final void t(pd9 pd9Var, int i) {
        int i2;
        String g0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject M0;
        int i7;
        boolean z;
        int i8;
        j09 j09Var = this.d;
        stb stbVar = j09Var.e;
        long j = j09Var.h;
        long j2 = j09Var.f;
        int i9 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                gj5 gj5Var = (gj5) view;
                if (i == j09Var.x) {
                    gj5Var.setText(pf6.M0(2131750427, null));
                    return;
                } else if (i == j09Var.M) {
                    gj5Var.setText(pf6.M0(2131746353, null));
                    return;
                } else if (i == j09Var.V) {
                    gj5Var.setText(pf6.M0(2131747618, null));
                    return;
                } else if (i == j09Var.R) {
                    gj5Var.setText(pf6.M0(2131742917, null));
                    return;
                } else {
                    return;
                }
            case 1:
                osb osbVar = (osb) view;
                String p = fu7.p(j2, j, false);
                i2 = ((e) j09Var).currentAccount;
                SharedPreferences sharedPreferences = zg7.s1(i2).X3;
                if (i == j09Var.Y) {
                    osbVar.b(pf6.M0(2131745818, null), false);
                    vub.X(osbVar.getTextView(), xtb.q7, stbVar);
                    return;
                }
                vub.X(osbVar.getTextView(), xtb.G6, stbVar);
                if (i == j09Var.H) {
                    String string = sharedPreferences.getString(z00.i("sound_", p), pf6.M0(2131744995, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = j09Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = pf6.M0(2131751636, null);
                        } else {
                            g0 = yu7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = pf6.M0(2131747869, null);
                    } else if (string.equals("Default")) {
                        string = pf6.M0(2131744995, null);
                    }
                    osbVar.c(pf6.M0(2131744998, null), string, false, true);
                    return;
                } else if (i == j09Var.S) {
                    String string2 = sharedPreferences.getString(z00.i("ringtone_", p), pf6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = pf6.M0(2131747869, null);
                    }
                    osbVar.c(pf6.M0(2131742879, null), string2, false, false);
                    return;
                } else if (i == j09Var.I) {
                    int g = ny6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = pf6.M0(2131743255, null);
                            String M03 = pf6.M0(2131745081, null);
                            if (j09Var.J == -1 && j09Var.K == -1) {
                                z2 = false;
                            }
                            osbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = pf6.M0(2131743255, null);
                            String M05 = pf6.M0(2131743253, null);
                            if (j09Var.J == -1 && j09Var.K == -1) {
                                z2 = false;
                            }
                            osbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = pf6.M0(2131743255, null);
                            String M07 = pf6.M0(2131748466, null);
                            if (j09Var.J == -1 && j09Var.K == -1) {
                                z2 = false;
                            }
                            osbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = pf6.M0(2131743255, null);
                    String M09 = pf6.M0(2131743254, null);
                    if (j09Var.J == -1 && j09Var.K == -1) {
                        z2 = false;
                    }
                    osbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == j09Var.K) {
                    int g2 = ny6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747597, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747594, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747596, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747595, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747593, null), false, false);
                        return;
                    }
                } else if (i == j09Var.J) {
                    int g3 = ny6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = ny6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = pf6.M0(2131745015, null);
                        String M011 = pf6.M0(2131745014, null);
                        if (j09Var.K == -1) {
                            z2 = false;
                        }
                        osbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = pf6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = pf6.M0(2131745015, null);
                    String a0 = pf6.a0("SmartNotificationsInfo", null, 2131745013, Integer.valueOf(g3), G);
                    if (j09Var.K == -1) {
                        z2 = false;
                    }
                    osbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == j09Var.T) {
                    int g5 = ny6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            osbVar.c(pf6.M0(2131743255, null), pf6.M0(2131745081, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            osbVar.c(pf6.M0(2131743255, null), pf6.M0(2131743253, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            osbVar.c(pf6.M0(2131743255, null), pf6.M0(2131748466, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    osbVar.c(pf6.M0(2131743255, null), pf6.M0(2131743254, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                grb grbVar = (grb) view;
                grbVar.setFixedSize(0);
                if (i == j09Var.P) {
                    grbVar.setText(pf6.M0(2131746352, null));
                    return;
                } else if (i == j09Var.X) {
                    grbVar.setText(pf6.M0(2131747616, null));
                    return;
                } else if (i == j09Var.L) {
                    if (j09Var.K == -1) {
                        grbVar.setText("");
                        return;
                    } else {
                        grbVar.setText(pf6.M0(2131746585, null));
                        return;
                    }
                } else if (i == j09Var.U) {
                    grbVar.setText(pf6.M0(2131742882, null));
                    return;
                } else {
                    return;
                }
            case 3:
                wqb wqbVar = (wqb) view;
                String p2 = fu7.p(j2, j, false);
                i3 = ((e) j09Var).currentAccount;
                SharedPreferences sharedPreferences2 = zg7.s1(i3).X3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = ny6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (uh3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (wqb.f[i10] == i4) {
                            i4 = wqb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                wqbVar.b(i4, pf6.M0(2131747617, null), false);
                return;
            case 4:
                s79 s79Var = (s79) view;
                i5 = ((e) j09Var).currentAccount;
                SharedPreferences sharedPreferences3 = zg7.s1(i5).X3;
                int g6 = ny6.g("popup_", fu7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (uh3.y(j2)) {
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
                if (i == j09Var.N) {
                    String M013 = pf6.M0(2131746813, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    s79Var.c(M013, z3, true);
                    s79Var.setTag(1);
                    return;
                } else if (i == j09Var.O) {
                    String M014 = pf6.M0(2131746814, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    s79Var.c(M014, z2, false);
                    s79Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                ugc ugcVar = (ugc) view;
                if (uh3.D(j2)) {
                    i7 = ((e) j09Var).currentAccount;
                    M0 = zg7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) j09Var).currentAccount;
                    M0 = zg7.s1(i6).M0(Long.valueOf(-j2));
                }
                ugcVar.a(null, M0);
                return;
            case 6:
                fia fiaVar = (fia) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= j09Var.a0 - 1) {
                    z2 = false;
                }
                if (fiaVar.c != z || fiaVar.d != z2) {
                    fiaVar.c = z;
                    fiaVar.d = z2;
                    int i11 = fiaVar.b;
                    if (i11 == 0) {
                        fiaVar.setBackground(null);
                        return;
                    } else {
                        fiaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                uqb uqbVar = (uqb) view;
                i8 = ((e) j09Var).currentAccount;
                SharedPreferences sharedPreferences4 = zg7.s1(i8).X3;
                if (i == j09Var.F) {
                    uqbVar.f(pf6.M0(2131747638, null), j09Var.r, true);
                    return;
                } else if (i == j09Var.G) {
                    String p3 = fu7.p(j2, j, false);
                    uqbVar.f(pf6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == j09Var.Q) {
                    String i12 = z00.i("stories_", fu7.p(j2, j, false));
                    if (j09Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    uqbVar.f(pf6.M0(2131744387, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View gj5Var;
        stb stbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                gj5Var = new gj5(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 1:
                gj5Var = new osb(0, stbVar, context);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 2:
                gj5Var = new grb(context, stbVar);
                break;
            case 3:
                gj5Var = new wqb(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 4:
                gj5Var = new s79(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 5:
                gj5Var = new ugc(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 6:
                gj5Var = new fia(context, (dn9) null);
                break;
            default:
                gj5Var = new uqb(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
        }
        return ny6.h(gj5Var, gj5Var, -1, -2);
    }

    @Override
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        View view = pd9Var.a;
        j09 j09Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            uqb uqbVar = (uqb) view;
                            if (pd9Var.b() == j09Var.G) {
                                uqbVar.e(null, j09Var.r);
                                return;
                            } else if (pd9Var.b() == j09Var.Q) {
                                uqbVar.e(null, j09Var.r);
                                return;
                            } else {
                                uqbVar.e(null, true);
                                return;
                            }
                        }
                        ((s79) view).b(null, j09Var.r);
                        return;
                    }
                    ((wqb) view).a(null, j09Var.r);
                    return;
                }
                ((grb) view).c(null, j09Var.r);
                return;
            }
            osb osbVar = (osb) view;
            if (pd9Var.b() == j09Var.Y) {
                osbVar.a(null, true);
                return;
            } else {
                osbVar.a(null, j09Var.r);
                return;
            }
        }
        ((gj5) view).a(null, j09Var.r);
    }
}
