package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g09 extends kc9 {
    public final Context c;
    public final i09 d;

    public g09(i09 i09Var, Context context) {
        this.d = i09Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int b = od9Var.b();
        i09 i09Var = this.d;
        if (b == i09Var.G) {
            return i09Var.r;
        }
        if (od9Var.b() == i09Var.Y) {
            return true;
        }
        switch (od9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return i09Var.r;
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
        i09 i09Var = this.d;
        if (i != i09Var.x && i != i09Var.M && i != i09Var.V && i != i09Var.R) {
            if (i != i09Var.H && i != i09Var.I && i != i09Var.K && i != i09Var.J && i != i09Var.S && i != i09Var.T && i != i09Var.Y) {
                if (i != i09Var.P && i != i09Var.X && i != i09Var.L && i != i09Var.U) {
                    if (i == i09Var.W) {
                        return 3;
                    }
                    if (i != i09Var.N && i != i09Var.O) {
                        if (i == i09Var.y) {
                            return 5;
                        }
                        if (i != i09Var.E && i != i09Var.Z) {
                            if (i == i09Var.F || i == i09Var.G || i == i09Var.Q) {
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
    public final void t(od9 od9Var, int i) {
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
        i09 i09Var = this.d;
        rtb rtbVar = i09Var.e;
        long j = i09Var.h;
        long j2 = i09Var.f;
        int i9 = od9Var.f;
        View view = od9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                fj5 fj5Var = (fj5) view;
                if (i == i09Var.x) {
                    fj5Var.setText(of6.M0(2131750427, null));
                    return;
                } else if (i == i09Var.M) {
                    fj5Var.setText(of6.M0(2131746353, null));
                    return;
                } else if (i == i09Var.V) {
                    fj5Var.setText(of6.M0(2131747618, null));
                    return;
                } else if (i == i09Var.R) {
                    fj5Var.setText(of6.M0(2131742917, null));
                    return;
                } else {
                    return;
                }
            case 1:
                nsb nsbVar = (nsb) view;
                String p = eu7.p(j2, j, false);
                i2 = ((e) i09Var).currentAccount;
                SharedPreferences sharedPreferences = yg7.s1(i2).X3;
                if (i == i09Var.Y) {
                    nsbVar.b(of6.M0(2131745818, null), false);
                    uub.X(nsbVar.getTextView(), wtb.q7, rtbVar);
                    return;
                }
                uub.X(nsbVar.getTextView(), wtb.G6, rtbVar);
                if (i == i09Var.H) {
                    String string = sharedPreferences.getString(z00.i("sound_", p), of6.M0(2131744995, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = i09Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = of6.M0(2131751636, null);
                        } else {
                            g0 = xu7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = of6.M0(2131747869, null);
                    } else if (string.equals("Default")) {
                        string = of6.M0(2131744995, null);
                    }
                    nsbVar.c(of6.M0(2131744998, null), string, false, true);
                    return;
                } else if (i == i09Var.S) {
                    String string2 = sharedPreferences.getString(z00.i("ringtone_", p), of6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = of6.M0(2131747869, null);
                    }
                    nsbVar.c(of6.M0(2131742879, null), string2, false, false);
                    return;
                } else if (i == i09Var.I) {
                    int g = my6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = of6.M0(2131743255, null);
                            String M03 = of6.M0(2131745081, null);
                            if (i09Var.J == -1 && i09Var.K == -1) {
                                z2 = false;
                            }
                            nsbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = of6.M0(2131743255, null);
                            String M05 = of6.M0(2131743253, null);
                            if (i09Var.J == -1 && i09Var.K == -1) {
                                z2 = false;
                            }
                            nsbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = of6.M0(2131743255, null);
                            String M07 = of6.M0(2131748466, null);
                            if (i09Var.J == -1 && i09Var.K == -1) {
                                z2 = false;
                            }
                            nsbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = of6.M0(2131743255, null);
                    String M09 = of6.M0(2131743254, null);
                    if (i09Var.J == -1 && i09Var.K == -1) {
                        z2 = false;
                    }
                    nsbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == i09Var.K) {
                    int g2 = my6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747597, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747594, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747596, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747595, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747593, null), false, false);
                        return;
                    }
                } else if (i == i09Var.J) {
                    int g3 = my6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = my6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = of6.M0(2131745015, null);
                        String M011 = of6.M0(2131745014, null);
                        if (i09Var.K == -1) {
                            z2 = false;
                        }
                        nsbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = of6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = of6.M0(2131745015, null);
                    String a0 = of6.a0("SmartNotificationsInfo", null, 2131745013, Integer.valueOf(g3), G);
                    if (i09Var.K == -1) {
                        z2 = false;
                    }
                    nsbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == i09Var.T) {
                    int g5 = my6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            nsbVar.c(of6.M0(2131743255, null), of6.M0(2131745081, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            nsbVar.c(of6.M0(2131743255, null), of6.M0(2131743253, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            nsbVar.c(of6.M0(2131743255, null), of6.M0(2131748466, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    nsbVar.c(of6.M0(2131743255, null), of6.M0(2131743254, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                frb frbVar = (frb) view;
                frbVar.setFixedSize(0);
                if (i == i09Var.P) {
                    frbVar.setText(of6.M0(2131746352, null));
                    return;
                } else if (i == i09Var.X) {
                    frbVar.setText(of6.M0(2131747616, null));
                    return;
                } else if (i == i09Var.L) {
                    if (i09Var.K == -1) {
                        frbVar.setText("");
                        return;
                    } else {
                        frbVar.setText(of6.M0(2131746585, null));
                        return;
                    }
                } else if (i == i09Var.U) {
                    frbVar.setText(of6.M0(2131742882, null));
                    return;
                } else {
                    return;
                }
            case 3:
                vqb vqbVar = (vqb) view;
                String p2 = eu7.p(j2, j, false);
                i3 = ((e) i09Var).currentAccount;
                SharedPreferences sharedPreferences2 = yg7.s1(i3).X3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = my6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (uh3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (vqb.f[i10] == i4) {
                            i4 = vqb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                vqbVar.b(i4, of6.M0(2131747617, null), false);
                return;
            case 4:
                r79 r79Var = (r79) view;
                i5 = ((e) i09Var).currentAccount;
                SharedPreferences sharedPreferences3 = yg7.s1(i5).X3;
                int g6 = my6.g("popup_", eu7.p(j2, j, false), sharedPreferences3, 0);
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
                if (i == i09Var.N) {
                    String M013 = of6.M0(2131746813, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    r79Var.c(M013, z3, true);
                    r79Var.setTag(1);
                    return;
                } else if (i == i09Var.O) {
                    String M014 = of6.M0(2131746814, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    r79Var.c(M014, z2, false);
                    r79Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                tgc tgcVar = (tgc) view;
                if (uh3.D(j2)) {
                    i7 = ((e) i09Var).currentAccount;
                    M0 = yg7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) i09Var).currentAccount;
                    M0 = yg7.s1(i6).M0(Long.valueOf(-j2));
                }
                tgcVar.a(null, M0);
                return;
            case 6:
                eia eiaVar = (eia) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= i09Var.a0 - 1) {
                    z2 = false;
                }
                if (eiaVar.c != z || eiaVar.d != z2) {
                    eiaVar.c = z;
                    eiaVar.d = z2;
                    int i11 = eiaVar.b;
                    if (i11 == 0) {
                        eiaVar.setBackground(null);
                        return;
                    } else {
                        eiaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                tqb tqbVar = (tqb) view;
                i8 = ((e) i09Var).currentAccount;
                SharedPreferences sharedPreferences4 = yg7.s1(i8).X3;
                if (i == i09Var.F) {
                    tqbVar.f(of6.M0(2131747638, null), i09Var.r, true);
                    return;
                } else if (i == i09Var.G) {
                    String p3 = eu7.p(j2, j, false);
                    tqbVar.f(of6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == i09Var.Q) {
                    String i12 = z00.i("stories_", eu7.p(j2, j, false));
                    if (i09Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    tqbVar.f(of6.M0(2131744387, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View fj5Var;
        rtb rtbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                fj5Var = new fj5(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 1:
                fj5Var = new nsb(0, rtbVar, context);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 2:
                fj5Var = new frb(context, rtbVar);
                break;
            case 3:
                fj5Var = new vqb(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 4:
                fj5Var = new r79(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 5:
                fj5Var = new tgc(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 6:
                fj5Var = new eia(context, (cn9) null);
                break;
            default:
                fj5Var = new tqb(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
        }
        return my6.h(fj5Var, fj5Var, -1, -2);
    }

    @Override
    public final void y(od9 od9Var) {
        int i = od9Var.f;
        View view = od9Var.a;
        i09 i09Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            tqb tqbVar = (tqb) view;
                            if (od9Var.b() == i09Var.G) {
                                tqbVar.e(null, i09Var.r);
                                return;
                            } else if (od9Var.b() == i09Var.Q) {
                                tqbVar.e(null, i09Var.r);
                                return;
                            } else {
                                tqbVar.e(null, true);
                                return;
                            }
                        }
                        ((r79) view).b(null, i09Var.r);
                        return;
                    }
                    ((vqb) view).a(null, i09Var.r);
                    return;
                }
                ((frb) view).c(null, i09Var.r);
                return;
            }
            nsb nsbVar = (nsb) view;
            if (od9Var.b() == i09Var.Y) {
                nsbVar.a(null, true);
                return;
            } else {
                nsbVar.a(null, i09Var.r);
                return;
            }
        }
        ((fj5) view).a(null, i09Var.r);
    }
}
