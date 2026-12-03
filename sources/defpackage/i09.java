package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i09 extends lc9 {
    public final Context c;
    public final k09 d;

    public i09(k09 k09Var, Context context) {
        this.d = k09Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        k09 k09Var = this.d;
        if (b == k09Var.G) {
            return k09Var.r;
        }
        if (pd9Var.b() == k09Var.Y) {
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
                return k09Var.r;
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
        k09 k09Var = this.d;
        if (i != k09Var.x && i != k09Var.M && i != k09Var.V && i != k09Var.R) {
            if (i != k09Var.H && i != k09Var.I && i != k09Var.K && i != k09Var.J && i != k09Var.S && i != k09Var.T && i != k09Var.Y) {
                if (i != k09Var.P && i != k09Var.X && i != k09Var.L && i != k09Var.U) {
                    if (i == k09Var.W) {
                        return 3;
                    }
                    if (i != k09Var.N && i != k09Var.O) {
                        if (i == k09Var.y) {
                            return 5;
                        }
                        if (i != k09Var.E && i != k09Var.Z) {
                            if (i == k09Var.F || i == k09Var.G || i == k09Var.Q) {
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
        k09 k09Var = this.d;
        stb stbVar = k09Var.e;
        long j = k09Var.h;
        long j2 = k09Var.f;
        int i9 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                hj5 hj5Var = (hj5) view;
                if (i == k09Var.x) {
                    hj5Var.setText(qf6.M0(2131750427, null));
                    return;
                } else if (i == k09Var.M) {
                    hj5Var.setText(qf6.M0(2131746353, null));
                    return;
                } else if (i == k09Var.V) {
                    hj5Var.setText(qf6.M0(2131747618, null));
                    return;
                } else if (i == k09Var.R) {
                    hj5Var.setText(qf6.M0(2131742915, null));
                    return;
                } else {
                    return;
                }
            case 1:
                osb osbVar = (osb) view;
                String p = fu7.p(j2, j, false);
                i2 = ((e) k09Var).currentAccount;
                SharedPreferences sharedPreferences = ah7.s1(i2).Z3;
                if (i == k09Var.Y) {
                    osbVar.b(qf6.M0(2131745816, null), false);
                    uub.X(osbVar.getTextView(), wtb.q7, stbVar);
                    return;
                }
                uub.X(osbVar.getTextView(), wtb.G6, stbVar);
                if (i == k09Var.H) {
                    String string = sharedPreferences.getString(a10.i("sound_", p), qf6.M0(2131744993, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = k09Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = qf6.M0(2131751636, null);
                        } else {
                            g0 = yu7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = qf6.M0(2131747869, null);
                    } else if (string.equals("Default")) {
                        string = qf6.M0(2131744993, null);
                    }
                    osbVar.c(qf6.M0(2131744996, null), string, false, true);
                    return;
                } else if (i == k09Var.S) {
                    String string2 = sharedPreferences.getString(a10.i("ringtone_", p), qf6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = qf6.M0(2131747869, null);
                    }
                    osbVar.c(qf6.M0(2131742877, null), string2, false, false);
                    return;
                } else if (i == k09Var.I) {
                    int g = x07.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = qf6.M0(2131743253, null);
                            String M03 = qf6.M0(2131745079, null);
                            if (k09Var.J == -1 && k09Var.K == -1) {
                                z2 = false;
                            }
                            osbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = qf6.M0(2131743253, null);
                            String M05 = qf6.M0(2131743251, null);
                            if (k09Var.J == -1 && k09Var.K == -1) {
                                z2 = false;
                            }
                            osbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = qf6.M0(2131743253, null);
                            String M07 = qf6.M0(2131748466, null);
                            if (k09Var.J == -1 && k09Var.K == -1) {
                                z2 = false;
                            }
                            osbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = qf6.M0(2131743253, null);
                    String M09 = qf6.M0(2131743252, null);
                    if (k09Var.J == -1 && k09Var.K == -1) {
                        z2 = false;
                    }
                    osbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == k09Var.K) {
                    int g2 = x07.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747597, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747594, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747596, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747595, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747593, null), false, false);
                        return;
                    }
                } else if (i == k09Var.J) {
                    int g3 = x07.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = x07.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = qf6.M0(2131745013, null);
                        String M011 = qf6.M0(2131745012, null);
                        if (k09Var.K == -1) {
                            z2 = false;
                        }
                        osbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = qf6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = qf6.M0(2131745013, null);
                    String a0 = qf6.a0("SmartNotificationsInfo", null, 2131745011, Integer.valueOf(g3), G);
                    if (k09Var.K == -1) {
                        z2 = false;
                    }
                    osbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == k09Var.T) {
                    int g5 = x07.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            osbVar.c(qf6.M0(2131743253, null), qf6.M0(2131745079, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            osbVar.c(qf6.M0(2131743253, null), qf6.M0(2131743251, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            osbVar.c(qf6.M0(2131743253, null), qf6.M0(2131748466, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    osbVar.c(qf6.M0(2131743253, null), qf6.M0(2131743252, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                grb grbVar = (grb) view;
                grbVar.setFixedSize(0);
                if (i == k09Var.P) {
                    grbVar.setText(qf6.M0(2131746352, null));
                    return;
                } else if (i == k09Var.X) {
                    grbVar.setText(qf6.M0(2131747616, null));
                    return;
                } else if (i == k09Var.L) {
                    if (k09Var.K == -1) {
                        grbVar.setText("");
                        return;
                    } else {
                        grbVar.setText(qf6.M0(2131746585, null));
                        return;
                    }
                } else if (i == k09Var.U) {
                    grbVar.setText(qf6.M0(2131742880, null));
                    return;
                } else {
                    return;
                }
            case 3:
                wqb wqbVar = (wqb) view;
                String p2 = fu7.p(j2, j, false);
                i3 = ((e) k09Var).currentAccount;
                SharedPreferences sharedPreferences2 = ah7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = x07.g("color_", p2, sharedPreferences2, -16776961);
                } else if (vh3.y(j2)) {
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
                wqbVar.b(i4, qf6.M0(2131747617, null), false);
                return;
            case 4:
                s79 s79Var = (s79) view;
                i5 = ((e) k09Var).currentAccount;
                SharedPreferences sharedPreferences3 = ah7.s1(i5).Z3;
                int g6 = x07.g("popup_", fu7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (vh3.y(j2)) {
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
                if (i == k09Var.N) {
                    String M013 = qf6.M0(2131746813, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    s79Var.c(M013, z3, true);
                    s79Var.setTag(1);
                    return;
                } else if (i == k09Var.O) {
                    String M014 = qf6.M0(2131746814, null);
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
                if (vh3.D(j2)) {
                    i7 = ((e) k09Var).currentAccount;
                    M0 = ah7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) k09Var).currentAccount;
                    M0 = ah7.s1(i6).M0(Long.valueOf(-j2));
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
                if (i >= k09Var.a0 - 1) {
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
                i8 = ((e) k09Var).currentAccount;
                SharedPreferences sharedPreferences4 = ah7.s1(i8).Z3;
                if (i == k09Var.F) {
                    uqbVar.f(qf6.M0(2131747638, null), k09Var.r, true);
                    return;
                } else if (i == k09Var.G) {
                    String p3 = fu7.p(j2, j, false);
                    uqbVar.f(qf6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == k09Var.Q) {
                    String i12 = a10.i("stories_", fu7.p(j2, j, false));
                    if (k09Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    uqbVar.f(qf6.M0(2131744385, null), sharedPreferences4.getBoolean(i12, z3), true);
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
        View hj5Var;
        stb stbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                hj5Var = new hj5(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 1:
                hj5Var = new osb(0, stbVar, context);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 2:
                hj5Var = new grb(context, stbVar);
                break;
            case 3:
                hj5Var = new wqb(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 4:
                hj5Var = new s79(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 5:
                hj5Var = new ugc(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 6:
                hj5Var = new fia(context, (ep9) null);
                break;
            default:
                hj5Var = new uqb(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
        }
        return x07.h(hj5Var, hj5Var, -1, -2);
    }

    @Override
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        View view = pd9Var.a;
        k09 k09Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            uqb uqbVar = (uqb) view;
                            if (pd9Var.b() == k09Var.G) {
                                uqbVar.e(null, k09Var.r);
                                return;
                            } else if (pd9Var.b() == k09Var.Q) {
                                uqbVar.e(null, k09Var.r);
                                return;
                            } else {
                                uqbVar.e(null, true);
                                return;
                            }
                        }
                        ((s79) view).b(null, k09Var.r);
                        return;
                    }
                    ((wqb) view).a(null, k09Var.r);
                    return;
                }
                ((grb) view).c(null, k09Var.r);
                return;
            }
            osb osbVar = (osb) view;
            if (pd9Var.b() == k09Var.Y) {
                osbVar.a(null, true);
                return;
            } else {
                osbVar.a(null, k09Var.r);
                return;
            }
        }
        ((hj5) view).a(null, k09Var.r);
    }
}
