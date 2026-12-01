package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qz8 extends tb9 {
    public final Context c;
    public final sz8 d;

    public qz8(sz8 sz8Var, Context context) {
        this.d = sz8Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int b = zc9Var.b();
        sz8 sz8Var = this.d;
        if (b == sz8Var.G) {
            return sz8Var.r;
        }
        if (zc9Var.b() == sz8Var.Y) {
            return true;
        }
        switch (zc9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return sz8Var.r;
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
        sz8 sz8Var = this.d;
        if (i != sz8Var.x && i != sz8Var.M && i != sz8Var.V && i != sz8Var.R) {
            if (i != sz8Var.H && i != sz8Var.I && i != sz8Var.K && i != sz8Var.J && i != sz8Var.S && i != sz8Var.T && i != sz8Var.Y) {
                if (i != sz8Var.P && i != sz8Var.X && i != sz8Var.L && i != sz8Var.U) {
                    if (i == sz8Var.W) {
                        return 3;
                    }
                    if (i != sz8Var.N && i != sz8Var.O) {
                        if (i == sz8Var.y) {
                            return 5;
                        }
                        if (i != sz8Var.E && i != sz8Var.Z) {
                            if (i == sz8Var.F || i == sz8Var.G || i == sz8Var.Q) {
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
    public final void t(zc9 zc9Var, int i) {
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
        sz8 sz8Var = this.d;
        atb atbVar = sz8Var.e;
        long j = sz8Var.h;
        long j2 = sz8Var.f;
        int i9 = zc9Var.f;
        View view = zc9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                li5 li5Var = (li5) view;
                if (i == sz8Var.x) {
                    li5Var.setText(ue6.M0(2131750427, null));
                    return;
                } else if (i == sz8Var.M) {
                    li5Var.setText(ue6.M0(2131746356, null));
                    return;
                } else if (i == sz8Var.V) {
                    li5Var.setText(ue6.M0(2131747621, null));
                    return;
                } else if (i == sz8Var.R) {
                    li5Var.setText(ue6.M0(2131742921, null));
                    return;
                } else {
                    return;
                }
            case 1:
                vrb vrbVar = (vrb) view;
                String p = pt7.p(j2, j, false);
                i2 = ((e) sz8Var).currentAccount;
                SharedPreferences sharedPreferences = fg7.s1(i2).X3;
                if (i == sz8Var.Y) {
                    vrbVar.b(ue6.M0(2131745821, null), false);
                    cub.X(vrbVar.getTextView(), etb.q7, atbVar);
                    return;
                }
                cub.X(vrbVar.getTextView(), etb.G6, atbVar);
                if (i == sz8Var.H) {
                    String string = sharedPreferences.getString(m00.i("sound_", p), ue6.M0(2131744998, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = sz8Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = ue6.M0(2131751636, null);
                        } else {
                            g0 = iu7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = ue6.M0(2131747872, null);
                    } else if (string.equals("Default")) {
                        string = ue6.M0(2131744998, null);
                    }
                    vrbVar.c(ue6.M0(2131745001, null), string, false, true);
                    return;
                } else if (i == sz8Var.S) {
                    String string2 = sharedPreferences.getString(m00.i("ringtone_", p), ue6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = ue6.M0(2131747872, null);
                    }
                    vrbVar.c(ue6.M0(2131742883, null), string2, false, false);
                    return;
                } else if (i == sz8Var.I) {
                    int g = rw6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = ue6.M0(2131743259, null);
                            String M03 = ue6.M0(2131745084, null);
                            if (sz8Var.J == -1 && sz8Var.K == -1) {
                                z2 = false;
                            }
                            vrbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = ue6.M0(2131743259, null);
                            String M05 = ue6.M0(2131743257, null);
                            if (sz8Var.J == -1 && sz8Var.K == -1) {
                                z2 = false;
                            }
                            vrbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = ue6.M0(2131743259, null);
                            String M07 = ue6.M0(2131748469, null);
                            if (sz8Var.J == -1 && sz8Var.K == -1) {
                                z2 = false;
                            }
                            vrbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = ue6.M0(2131743259, null);
                    String M09 = ue6.M0(2131743258, null);
                    if (sz8Var.J == -1 && sz8Var.K == -1) {
                        z2 = false;
                    }
                    vrbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == sz8Var.K) {
                    int g2 = rw6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        vrbVar.c(ue6.M0(2131747623, null), ue6.M0(2131747600, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            vrbVar.c(ue6.M0(2131747623, null), ue6.M0(2131747597, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            vrbVar.c(ue6.M0(2131747623, null), ue6.M0(2131747599, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            vrbVar.c(ue6.M0(2131747623, null), ue6.M0(2131747598, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        vrbVar.c(ue6.M0(2131747623, null), ue6.M0(2131747596, null), false, false);
                        return;
                    }
                } else if (i == sz8Var.J) {
                    int g3 = rw6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = rw6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = ue6.M0(2131745018, null);
                        String M011 = ue6.M0(2131745017, null);
                        if (sz8Var.K == -1) {
                            z2 = false;
                        }
                        vrbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = ue6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = ue6.M0(2131745018, null);
                    String a0 = ue6.a0("SmartNotificationsInfo", null, 2131745016, Integer.valueOf(g3), G);
                    if (sz8Var.K == -1) {
                        z2 = false;
                    }
                    vrbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == sz8Var.T) {
                    int g5 = rw6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            vrbVar.c(ue6.M0(2131743259, null), ue6.M0(2131745084, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            vrbVar.c(ue6.M0(2131743259, null), ue6.M0(2131743257, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            vrbVar.c(ue6.M0(2131743259, null), ue6.M0(2131748469, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    vrbVar.c(ue6.M0(2131743259, null), ue6.M0(2131743258, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                nqb nqbVar = (nqb) view;
                nqbVar.setFixedSize(0);
                if (i == sz8Var.P) {
                    nqbVar.setText(ue6.M0(2131746355, null));
                    return;
                } else if (i == sz8Var.X) {
                    nqbVar.setText(ue6.M0(2131747619, null));
                    return;
                } else if (i == sz8Var.L) {
                    if (sz8Var.K == -1) {
                        nqbVar.setText("");
                        return;
                    } else {
                        nqbVar.setText(ue6.M0(2131746588, null));
                        return;
                    }
                } else if (i == sz8Var.U) {
                    nqbVar.setText(ue6.M0(2131742886, null));
                    return;
                } else {
                    return;
                }
            case 3:
                dqb dqbVar = (dqb) view;
                String p2 = pt7.p(j2, j, false);
                i3 = ((e) sz8Var).currentAccount;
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
                        if (dqb.f[i10] == i4) {
                            i4 = dqb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                dqbVar.b(i4, ue6.M0(2131747620, null), false);
                return;
            case 4:
                a79 a79Var = (a79) view;
                i5 = ((e) sz8Var).currentAccount;
                SharedPreferences sharedPreferences3 = fg7.s1(i5).X3;
                int g6 = rw6.g("popup_", pt7.p(j2, j, false), sharedPreferences3, 0);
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
                if (i == sz8Var.N) {
                    String M013 = ue6.M0(2131746816, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    a79Var.c(M013, z3, true);
                    a79Var.setTag(1);
                    return;
                } else if (i == sz8Var.O) {
                    String M014 = ue6.M0(2131746817, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    a79Var.c(M014, z2, false);
                    a79Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                zfc zfcVar = (zfc) view;
                if (bh3.D(j2)) {
                    i7 = ((e) sz8Var).currentAccount;
                    M0 = fg7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) sz8Var).currentAccount;
                    M0 = fg7.s1(i6).M0(Long.valueOf(-j2));
                }
                zfcVar.a(null, M0);
                return;
            case 6:
                pha phaVar = (pha) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= sz8Var.a0 - 1) {
                    z2 = false;
                }
                if (phaVar.c != z || phaVar.d != z2) {
                    phaVar.c = z;
                    phaVar.d = z2;
                    int i11 = phaVar.b;
                    if (i11 == 0) {
                        phaVar.setBackground(null);
                        return;
                    } else {
                        phaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                bqb bqbVar = (bqb) view;
                i8 = ((e) sz8Var).currentAccount;
                SharedPreferences sharedPreferences4 = fg7.s1(i8).X3;
                if (i == sz8Var.F) {
                    bqbVar.f(ue6.M0(2131747641, null), sz8Var.r, true);
                    return;
                } else if (i == sz8Var.G) {
                    String p3 = pt7.p(j2, j, false);
                    bqbVar.f(ue6.M0(2131748283, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == sz8Var.Q) {
                    String i12 = m00.i("stories_", pt7.p(j2, j, false));
                    if (sz8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    bqbVar.f(ue6.M0(2131744391, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View li5Var;
        atb atbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                li5Var = new li5(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 1:
                li5Var = new vrb(0, atbVar, context);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 2:
                li5Var = new nqb(context, atbVar);
                break;
            case 3:
                li5Var = new dqb(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 4:
                li5Var = new a79(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 5:
                li5Var = new zfc(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 6:
                li5Var = new pha(context, (nm9) null);
                break;
            default:
                li5Var = new bqb(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
        }
        return rw6.h(li5Var, li5Var, -1, -2);
    }

    @Override
    public final void y(zc9 zc9Var) {
        int i = zc9Var.f;
        View view = zc9Var.a;
        sz8 sz8Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            bqb bqbVar = (bqb) view;
                            if (zc9Var.b() == sz8Var.G) {
                                bqbVar.e(null, sz8Var.r);
                                return;
                            } else if (zc9Var.b() == sz8Var.Q) {
                                bqbVar.e(null, sz8Var.r);
                                return;
                            } else {
                                bqbVar.e(null, true);
                                return;
                            }
                        }
                        ((a79) view).b(null, sz8Var.r);
                        return;
                    }
                    ((dqb) view).a(null, sz8Var.r);
                    return;
                }
                ((nqb) view).c(null, sz8Var.r);
                return;
            }
            vrb vrbVar = (vrb) view;
            if (zc9Var.b() == sz8Var.Y) {
                vrbVar.a(null, true);
                return;
            } else {
                vrbVar.a(null, sz8Var.r);
                return;
            }
        }
        ((li5) view).a(null, sz8Var.r);
    }
}
