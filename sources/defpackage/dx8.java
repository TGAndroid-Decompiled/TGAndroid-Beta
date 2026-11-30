package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dx8 extends k99 {
    public final Context c;
    public final fx8 d;

    public dx8(fx8 fx8Var, Context context) {
        this.d = fx8Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int b = na9Var.b();
        fx8 fx8Var = this.d;
        if (b == fx8Var.G) {
            return fx8Var.r;
        }
        if (na9Var.b() == fx8Var.Y) {
            return true;
        }
        switch (na9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return fx8Var.r;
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
        fx8 fx8Var = this.d;
        if (i != fx8Var.x && i != fx8Var.M && i != fx8Var.V && i != fx8Var.R) {
            if (i != fx8Var.H && i != fx8Var.I && i != fx8Var.K && i != fx8Var.J && i != fx8Var.S && i != fx8Var.T && i != fx8Var.Y) {
                if (i != fx8Var.P && i != fx8Var.X && i != fx8Var.L && i != fx8Var.U) {
                    if (i == fx8Var.W) {
                        return 3;
                    }
                    if (i != fx8Var.N && i != fx8Var.O) {
                        if (i == fx8Var.y) {
                            return 5;
                        }
                        if (i != fx8Var.E && i != fx8Var.Z) {
                            if (i == fx8Var.F || i == fx8Var.G || i == fx8Var.Q) {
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
    public final void t(na9 na9Var, int i) {
        int i2;
        String e0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject M0;
        int i7;
        boolean z;
        int i8;
        fx8 fx8Var = this.d;
        kqb kqbVar = fx8Var.e;
        long j = fx8Var.h;
        long j2 = fx8Var.f;
        int i9 = na9Var.f;
        View view = na9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                kg5 kg5Var = (kg5) view;
                if (i == fx8Var.x) {
                    kg5Var.setText(sc6.M0(2131750427, null));
                    return;
                } else if (i == fx8Var.M) {
                    kg5Var.setText(sc6.M0(2131746358, null));
                    return;
                } else if (i == fx8Var.V) {
                    kg5Var.setText(sc6.M0(2131747623, null));
                    return;
                } else if (i == fx8Var.R) {
                    kg5Var.setText(sc6.M0(2131742923, null));
                    return;
                } else {
                    return;
                }
            case 1:
                gpb gpbVar = (gpb) view;
                String p = dr7.p(j2, j, false);
                i2 = ((e) fx8Var).currentAccount;
                SharedPreferences sharedPreferences = ce7.s1(i2).X3;
                if (i == fx8Var.Y) {
                    gpbVar.b(sc6.M0(2131745823, null), false);
                    nrb.X(gpbVar.getTextView(), pqb.q7, kqbVar);
                    return;
                }
                nrb.X(gpbVar.getTextView(), pqb.G6, kqbVar);
                if (i == fx8Var.H) {
                    String string = sharedPreferences.getString(b00.i("sound_", p), sc6.M0(2131745000, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = fx8Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            e0 = sc6.M0(2131751636, null);
                        } else {
                            e0 = vr7.e0(c, c.file_name_fixed);
                        }
                        string = e0;
                    } else if (string.equals("NoSound")) {
                        string = sc6.M0(2131747874, null);
                    } else if (string.equals("Default")) {
                        string = sc6.M0(2131745000, null);
                    }
                    gpbVar.c(sc6.M0(2131745003, null), string, false, true);
                    return;
                } else if (i == fx8Var.S) {
                    String string2 = sharedPreferences.getString(b00.i("ringtone_", p), sc6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = sc6.M0(2131747874, null);
                    }
                    gpbVar.c(sc6.M0(2131742885, null), string2, false, false);
                    return;
                } else if (i == fx8Var.I) {
                    int g = uv6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = sc6.M0(2131743261, null);
                            String M03 = sc6.M0(2131745086, null);
                            if (fx8Var.J == -1 && fx8Var.K == -1) {
                                z2 = false;
                            }
                            gpbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = sc6.M0(2131743261, null);
                            String M05 = sc6.M0(2131743259, null);
                            if (fx8Var.J == -1 && fx8Var.K == -1) {
                                z2 = false;
                            }
                            gpbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = sc6.M0(2131743261, null);
                            String M07 = sc6.M0(2131748469, null);
                            if (fx8Var.J == -1 && fx8Var.K == -1) {
                                z2 = false;
                            }
                            gpbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = sc6.M0(2131743261, null);
                    String M09 = sc6.M0(2131743260, null);
                    if (fx8Var.J == -1 && fx8Var.K == -1) {
                        z2 = false;
                    }
                    gpbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == fx8Var.K) {
                    int g2 = uv6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747602, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747599, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747601, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747600, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747598, null), false, false);
                        return;
                    }
                } else if (i == fx8Var.J) {
                    int g3 = uv6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = uv6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = sc6.M0(2131745020, null);
                        String M011 = sc6.M0(2131745019, null);
                        if (fx8Var.K == -1) {
                            z2 = false;
                        }
                        gpbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = sc6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = sc6.M0(2131745020, null);
                    String a0 = sc6.a0("SmartNotificationsInfo", null, 2131745018, Integer.valueOf(g3), G);
                    if (fx8Var.K == -1) {
                        z2 = false;
                    }
                    gpbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == fx8Var.T) {
                    int g5 = uv6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            gpbVar.c(sc6.M0(2131743261, null), sc6.M0(2131745086, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            gpbVar.c(sc6.M0(2131743261, null), sc6.M0(2131743259, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            gpbVar.c(sc6.M0(2131743261, null), sc6.M0(2131748469, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    gpbVar.c(sc6.M0(2131743261, null), sc6.M0(2131743260, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                xnb xnbVar = (xnb) view;
                xnbVar.setFixedSize(0);
                if (i == fx8Var.P) {
                    xnbVar.setText(sc6.M0(2131746357, null));
                    return;
                } else if (i == fx8Var.X) {
                    xnbVar.setText(sc6.M0(2131747621, null));
                    return;
                } else if (i == fx8Var.L) {
                    if (fx8Var.K == -1) {
                        xnbVar.setText("");
                        return;
                    } else {
                        xnbVar.setText(sc6.M0(2131746590, null));
                        return;
                    }
                } else if (i == fx8Var.U) {
                    xnbVar.setText(sc6.M0(2131742888, null));
                    return;
                } else {
                    return;
                }
            case 3:
                nnb nnbVar = (nnb) view;
                String p2 = dr7.p(j2, j, false);
                i3 = ((e) fx8Var).currentAccount;
                SharedPreferences sharedPreferences2 = ce7.s1(i3).X3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = uv6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (fg3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (nnb.f[i10] == i4) {
                            i4 = nnb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                nnbVar.b(i4, sc6.M0(2131747622, null), false);
                return;
            case 4:
                q49 q49Var = (q49) view;
                i5 = ((e) fx8Var).currentAccount;
                SharedPreferences sharedPreferences3 = ce7.s1(i5).X3;
                int g6 = uv6.g("popup_", dr7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (fg3.y(j2)) {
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
                if (i == fx8Var.N) {
                    String M013 = sc6.M0(2131746818, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    q49Var.c(M013, z3, true);
                    q49Var.setTag(1);
                    return;
                } else if (i == fx8Var.O) {
                    String M014 = sc6.M0(2131746819, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    q49Var.c(M014, z2, false);
                    q49Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                ldc ldcVar = (ldc) view;
                if (fg3.D(j2)) {
                    i7 = ((e) fx8Var).currentAccount;
                    M0 = ce7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) fx8Var).currentAccount;
                    M0 = ce7.s1(i6).M0(Long.valueOf(-j2));
                }
                ldcVar.a(null, M0);
                return;
            case 6:
                efa efaVar = (efa) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= fx8Var.a0 - 1) {
                    z2 = false;
                }
                if (efaVar.c != z || efaVar.d != z2) {
                    efaVar.c = z;
                    efaVar.d = z2;
                    int i11 = efaVar.b;
                    if (i11 == 0) {
                        efaVar.setBackground(null);
                        return;
                    } else {
                        efaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                lnb lnbVar = (lnb) view;
                i8 = ((e) fx8Var).currentAccount;
                SharedPreferences sharedPreferences4 = ce7.s1(i8).X3;
                if (i == fx8Var.F) {
                    lnbVar.f(sc6.M0(2131747643, null), fx8Var.r, true);
                    return;
                } else if (i == fx8Var.G) {
                    String p3 = dr7.p(j2, j, false);
                    lnbVar.f(sc6.M0(2131748283, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == fx8Var.Q) {
                    String i12 = b00.i("stories_", dr7.p(j2, j, false));
                    if (fx8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    lnbVar.f(sc6.M0(2131744393, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View kg5Var;
        kqb kqbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                kg5Var = new kg5(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 1:
                kg5Var = new gpb(0, kqbVar, context);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 2:
                kg5Var = new xnb(context, kqbVar);
                break;
            case 3:
                kg5Var = new nnb(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 4:
                kg5Var = new q49(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 5:
                kg5Var = new ldc(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 6:
                kg5Var = new efa(context, (ck9) null);
                break;
            default:
                kg5Var = new lnb(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
        }
        return uv6.h(kg5Var, kg5Var, -1, -2);
    }

    @Override
    public final void y(na9 na9Var) {
        int i = na9Var.f;
        View view = na9Var.a;
        fx8 fx8Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            lnb lnbVar = (lnb) view;
                            if (na9Var.b() == fx8Var.G) {
                                lnbVar.e(null, fx8Var.r);
                                return;
                            } else if (na9Var.b() == fx8Var.Q) {
                                lnbVar.e(null, fx8Var.r);
                                return;
                            } else {
                                lnbVar.e(null, true);
                                return;
                            }
                        }
                        ((q49) view).b(null, fx8Var.r);
                        return;
                    }
                    ((nnb) view).a(null, fx8Var.r);
                    return;
                }
                ((xnb) view).c(null, fx8Var.r);
                return;
            }
            gpb gpbVar = (gpb) view;
            if (na9Var.b() == fx8Var.Y) {
                gpbVar.a(null, true);
                return;
            } else {
                gpbVar.a(null, fx8Var.r);
                return;
            }
        }
        ((kg5) view).a(null, fx8Var.r);
    }
}
