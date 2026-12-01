package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mz8 extends pb9 {
    public final Context c;
    public final oz8 d;

    public mz8(oz8 oz8Var, Context context) {
        this.d = oz8Var;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int b = vc9Var.b();
        oz8 oz8Var = this.d;
        if (b == oz8Var.G) {
            return oz8Var.r;
        }
        if (vc9Var.b() == oz8Var.Y) {
            return true;
        }
        switch (vc9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return oz8Var.r;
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
        oz8 oz8Var = this.d;
        if (i != oz8Var.x && i != oz8Var.M && i != oz8Var.V && i != oz8Var.R) {
            if (i != oz8Var.H && i != oz8Var.I && i != oz8Var.K && i != oz8Var.J && i != oz8Var.S && i != oz8Var.T && i != oz8Var.Y) {
                if (i != oz8Var.P && i != oz8Var.X && i != oz8Var.L && i != oz8Var.U) {
                    if (i == oz8Var.W) {
                        return 3;
                    }
                    if (i != oz8Var.N && i != oz8Var.O) {
                        if (i == oz8Var.y) {
                            return 5;
                        }
                        if (i != oz8Var.E && i != oz8Var.Z) {
                            if (i == oz8Var.F || i == oz8Var.G || i == oz8Var.Q) {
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
    public final void t(vc9 vc9Var, int i) {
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
        oz8 oz8Var = this.d;
        vsb vsbVar = oz8Var.e;
        long j = oz8Var.h;
        long j2 = oz8Var.f;
        int i9 = vc9Var.f;
        View view = vc9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                li5 li5Var = (li5) view;
                if (i == oz8Var.x) {
                    li5Var.setText(ue6.M0(2131750427, null));
                    return;
                } else if (i == oz8Var.M) {
                    li5Var.setText(ue6.M0(2131746358, null));
                    return;
                } else if (i == oz8Var.V) {
                    li5Var.setText(ue6.M0(2131747623, null));
                    return;
                } else if (i == oz8Var.R) {
                    li5Var.setText(ue6.M0(2131742923, null));
                    return;
                } else {
                    return;
                }
            case 1:
                qrb qrbVar = (qrb) view;
                String p = lt7.p(j2, j, false);
                i2 = ((e) oz8Var).currentAccount;
                SharedPreferences sharedPreferences = fg7.s1(i2).X3;
                if (i == oz8Var.Y) {
                    qrbVar.b(ue6.M0(2131745823, null), false);
                    xtb.X(qrbVar.getTextView(), zsb.q7, vsbVar);
                    return;
                }
                xtb.X(qrbVar.getTextView(), zsb.G6, vsbVar);
                if (i == oz8Var.H) {
                    String string = sharedPreferences.getString(m00.i("sound_", p), ue6.M0(2131745000, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = oz8Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            f0 = ue6.M0(2131751636, null);
                        } else {
                            f0 = eu7.f0(c, c.file_name_fixed);
                        }
                        string = f0;
                    } else if (string.equals("NoSound")) {
                        string = ue6.M0(2131747874, null);
                    } else if (string.equals("Default")) {
                        string = ue6.M0(2131745000, null);
                    }
                    qrbVar.c(ue6.M0(2131745003, null), string, false, true);
                    return;
                } else if (i == oz8Var.S) {
                    String string2 = sharedPreferences.getString(m00.i("ringtone_", p), ue6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = ue6.M0(2131747874, null);
                    }
                    qrbVar.c(ue6.M0(2131742885, null), string2, false, false);
                    return;
                } else if (i == oz8Var.I) {
                    int g = rw6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = ue6.M0(2131743261, null);
                            String M03 = ue6.M0(2131745086, null);
                            if (oz8Var.J == -1 && oz8Var.K == -1) {
                                z2 = false;
                            }
                            qrbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = ue6.M0(2131743261, null);
                            String M05 = ue6.M0(2131743259, null);
                            if (oz8Var.J == -1 && oz8Var.K == -1) {
                                z2 = false;
                            }
                            qrbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = ue6.M0(2131743261, null);
                            String M07 = ue6.M0(2131748469, null);
                            if (oz8Var.J == -1 && oz8Var.K == -1) {
                                z2 = false;
                            }
                            qrbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = ue6.M0(2131743261, null);
                    String M09 = ue6.M0(2131743260, null);
                    if (oz8Var.J == -1 && oz8Var.K == -1) {
                        z2 = false;
                    }
                    qrbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == oz8Var.K) {
                    int g2 = rw6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        qrbVar.c(ue6.M0(2131747625, null), ue6.M0(2131747602, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            qrbVar.c(ue6.M0(2131747625, null), ue6.M0(2131747599, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            qrbVar.c(ue6.M0(2131747625, null), ue6.M0(2131747601, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            qrbVar.c(ue6.M0(2131747625, null), ue6.M0(2131747600, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        qrbVar.c(ue6.M0(2131747625, null), ue6.M0(2131747598, null), false, false);
                        return;
                    }
                } else if (i == oz8Var.J) {
                    int g3 = rw6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = rw6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = ue6.M0(2131745020, null);
                        String M011 = ue6.M0(2131745019, null);
                        if (oz8Var.K == -1) {
                            z2 = false;
                        }
                        qrbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = ue6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = ue6.M0(2131745020, null);
                    String a0 = ue6.a0("SmartNotificationsInfo", null, 2131745018, Integer.valueOf(g3), G);
                    if (oz8Var.K == -1) {
                        z2 = false;
                    }
                    qrbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == oz8Var.T) {
                    int g5 = rw6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            qrbVar.c(ue6.M0(2131743261, null), ue6.M0(2131745086, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            qrbVar.c(ue6.M0(2131743261, null), ue6.M0(2131743259, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            qrbVar.c(ue6.M0(2131743261, null), ue6.M0(2131748469, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    qrbVar.c(ue6.M0(2131743261, null), ue6.M0(2131743260, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                iqb iqbVar = (iqb) view;
                iqbVar.setFixedSize(0);
                if (i == oz8Var.P) {
                    iqbVar.setText(ue6.M0(2131746357, null));
                    return;
                } else if (i == oz8Var.X) {
                    iqbVar.setText(ue6.M0(2131747621, null));
                    return;
                } else if (i == oz8Var.L) {
                    if (oz8Var.K == -1) {
                        iqbVar.setText("");
                        return;
                    } else {
                        iqbVar.setText(ue6.M0(2131746590, null));
                        return;
                    }
                } else if (i == oz8Var.U) {
                    iqbVar.setText(ue6.M0(2131742888, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ypb ypbVar = (ypb) view;
                String p2 = lt7.p(j2, j, false);
                i3 = ((e) oz8Var).currentAccount;
                SharedPreferences sharedPreferences2 = fg7.s1(i3).X3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = rw6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (bh3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (ypb.f[i10] == i4) {
                            i4 = ypb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                ypbVar.b(i4, ue6.M0(2131747622, null), false);
                return;
            case 4:
                v69 v69Var = (v69) view;
                i5 = ((e) oz8Var).currentAccount;
                SharedPreferences sharedPreferences3 = fg7.s1(i5).X3;
                int g6 = rw6.g("popup_", lt7.p(j2, j, false), sharedPreferences3, 0);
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
                if (i == oz8Var.N) {
                    String M013 = ue6.M0(2131746818, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    v69Var.c(M013, z3, true);
                    v69Var.setTag(1);
                    return;
                } else if (i == oz8Var.O) {
                    String M014 = ue6.M0(2131746819, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    v69Var.c(M014, z2, false);
                    v69Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                ufc ufcVar = (ufc) view;
                if (bh3.D(j2)) {
                    i7 = ((e) oz8Var).currentAccount;
                    M0 = fg7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) oz8Var).currentAccount;
                    M0 = fg7.s1(i6).M0(Long.valueOf(-j2));
                }
                ufcVar.a(null, M0);
                return;
            case 6:
                lha lhaVar = (lha) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= oz8Var.a0 - 1) {
                    z2 = false;
                }
                if (lhaVar.c != z || lhaVar.d != z2) {
                    lhaVar.c = z;
                    lhaVar.d = z2;
                    int i11 = lhaVar.b;
                    if (i11 == 0) {
                        lhaVar.setBackground(null);
                        return;
                    } else {
                        lhaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                wpb wpbVar = (wpb) view;
                i8 = ((e) oz8Var).currentAccount;
                SharedPreferences sharedPreferences4 = fg7.s1(i8).X3;
                if (i == oz8Var.F) {
                    wpbVar.f(ue6.M0(2131747643, null), oz8Var.r, true);
                    return;
                } else if (i == oz8Var.G) {
                    String p3 = lt7.p(j2, j, false);
                    wpbVar.f(ue6.M0(2131748283, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == oz8Var.Q) {
                    String i12 = m00.i("stories_", lt7.p(j2, j, false));
                    if (oz8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    wpbVar.f(ue6.M0(2131744393, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View li5Var;
        vsb vsbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                li5Var = new li5(context, vsbVar);
                xtb.h(zsb.d6, vsbVar, li5Var);
                break;
            case 1:
                li5Var = new qrb(0, vsbVar, context);
                xtb.h(zsb.d6, vsbVar, li5Var);
                break;
            case 2:
                li5Var = new iqb(context, vsbVar);
                break;
            case 3:
                li5Var = new ypb(context, vsbVar);
                xtb.h(zsb.d6, vsbVar, li5Var);
                break;
            case 4:
                li5Var = new v69(context, vsbVar);
                xtb.h(zsb.d6, vsbVar, li5Var);
                break;
            case 5:
                li5Var = new ufc(context, vsbVar);
                xtb.h(zsb.d6, vsbVar, li5Var);
                break;
            case 6:
                li5Var = new lha(context, (jm9) null);
                break;
            default:
                li5Var = new wpb(context, vsbVar);
                xtb.h(zsb.d6, vsbVar, li5Var);
                break;
        }
        return rw6.h(li5Var, li5Var, -1, -2);
    }

    @Override
    public final void y(vc9 vc9Var) {
        int i = vc9Var.f;
        View view = vc9Var.a;
        oz8 oz8Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            wpb wpbVar = (wpb) view;
                            if (vc9Var.b() == oz8Var.G) {
                                wpbVar.e(null, oz8Var.r);
                                return;
                            } else if (vc9Var.b() == oz8Var.Q) {
                                wpbVar.e(null, oz8Var.r);
                                return;
                            } else {
                                wpbVar.e(null, true);
                                return;
                            }
                        }
                        ((v69) view).b(null, oz8Var.r);
                        return;
                    }
                    ((ypb) view).a(null, oz8Var.r);
                    return;
                }
                ((iqb) view).c(null, oz8Var.r);
                return;
            }
            qrb qrbVar = (qrb) view;
            if (vc9Var.b() == oz8Var.Y) {
                qrbVar.a(null, true);
                return;
            } else {
                qrbVar.a(null, oz8Var.r);
                return;
            }
        }
        ((li5) view).a(null, oz8Var.r);
    }
}
