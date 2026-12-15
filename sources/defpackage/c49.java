package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c49 extends cg9 {
    public final Context c;
    public final e49 d;

    public c49(e49 e49Var, Context context) {
        this.d = e49Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int b = eh9Var.b();
        e49 e49Var = this.d;
        if (b == e49Var.G) {
            return e49Var.r;
        }
        if (eh9Var.b() == e49Var.Y) {
            return true;
        }
        switch (eh9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return e49Var.r;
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
        e49 e49Var = this.d;
        if (i != e49Var.x && i != e49Var.M && i != e49Var.V && i != e49Var.R) {
            if (i != e49Var.H && i != e49Var.I && i != e49Var.K && i != e49Var.J && i != e49Var.S && i != e49Var.T && i != e49Var.Y) {
                if (i != e49Var.P && i != e49Var.X && i != e49Var.L && i != e49Var.U) {
                    if (i == e49Var.W) {
                        return 3;
                    }
                    if (i != e49Var.N && i != e49Var.O) {
                        if (i == e49Var.y) {
                            return 5;
                        }
                        if (i != e49Var.E && i != e49Var.Z) {
                            if (i == e49Var.F || i == e49Var.G || i == e49Var.Q) {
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
    public final void t(eh9 eh9Var, int i) {
        int i2;
        String h0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject M0;
        int i7;
        boolean z;
        int i8;
        e49 e49Var = this.d;
        yxb yxbVar = e49Var.e;
        long j = e49Var.h;
        long j2 = e49Var.f;
        int i9 = eh9Var.f;
        View view = eh9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                vl5 vl5Var = (vl5) view;
                if (i == e49Var.x) {
                    vl5Var.setText(hi6.M0(2131750425, null));
                    return;
                } else if (i == e49Var.M) {
                    vl5Var.setText(hi6.M0(2131746281, null));
                    return;
                } else if (i == e49Var.V) {
                    vl5Var.setText(hi6.M0(2131747546, null));
                    return;
                } else if (i == e49Var.R) {
                    vl5Var.setText(hi6.M0(2131742833, null));
                    return;
                } else {
                    return;
                }
            case 1:
                uwb uwbVar = (uwb) view;
                String p = px7.p(j2, j, false);
                i2 = ((e) e49Var).currentAccount;
                SharedPreferences sharedPreferences = lj7.s1(i2).Z3;
                if (i == e49Var.Y) {
                    uwbVar.b(hi6.M0(2131745743, null), false);
                    ezb.X(uwbVar.getTextView(), cyb.k7, yxbVar);
                    return;
                }
                ezb.X(uwbVar.getTextView(), cyb.A6, yxbVar);
                if (i == e49Var.H) {
                    String string = sharedPreferences.getString(o40.j("sound_", p), hi6.M0(2131744914, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = e49Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            h0 = hi6.M0(2131751638, null);
                        } else {
                            h0 = hy7.h0(c, c.file_name_fixed);
                        }
                        string = h0;
                    } else if (string.equals("NoSound")) {
                        string = hi6.M0(2131747797, null);
                    } else if (string.equals("Default")) {
                        string = hi6.M0(2131744914, null);
                    }
                    uwbVar.c(hi6.M0(2131744917, null), string, false, true);
                    return;
                } else if (i == e49Var.S) {
                    String string2 = sharedPreferences.getString(o40.j("ringtone_", p), hi6.M0(2131751558, null));
                    if (string2.equals("NoSound")) {
                        string2 = hi6.M0(2131747797, null);
                    }
                    uwbVar.c(hi6.M0(2131742795, null), string2, false, false);
                    return;
                } else if (i == e49Var.I) {
                    int g = d37.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = hi6.M0(2131743172, null);
                            String M03 = hi6.M0(2131745000, null);
                            if (e49Var.J == -1 && e49Var.K == -1) {
                                z2 = false;
                            }
                            uwbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = hi6.M0(2131743172, null);
                            String M05 = hi6.M0(2131743170, null);
                            if (e49Var.J == -1 && e49Var.K == -1) {
                                z2 = false;
                            }
                            uwbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = hi6.M0(2131743172, null);
                            String M07 = hi6.M0(2131748441, null);
                            if (e49Var.J == -1 && e49Var.K == -1) {
                                z2 = false;
                            }
                            uwbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = hi6.M0(2131743172, null);
                    String M09 = hi6.M0(2131743171, null);
                    if (e49Var.J == -1 && e49Var.K == -1) {
                        z2 = false;
                    }
                    uwbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == e49Var.K) {
                    int g2 = d37.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747525, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747522, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747524, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747523, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747521, null), false, false);
                        return;
                    }
                } else if (i == e49Var.J) {
                    int g3 = d37.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = d37.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = hi6.M0(2131744934, null);
                        String M011 = hi6.M0(2131744933, null);
                        if (e49Var.K == -1) {
                            z2 = false;
                        }
                        uwbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = hi6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = hi6.M0(2131744934, null);
                    String a0 = hi6.a0("SmartNotificationsInfo", null, 2131744932, Integer.valueOf(g3), G);
                    if (e49Var.K == -1) {
                        z2 = false;
                    }
                    uwbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == e49Var.T) {
                    int g5 = d37.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            uwbVar.c(hi6.M0(2131743172, null), hi6.M0(2131745000, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            uwbVar.c(hi6.M0(2131743172, null), hi6.M0(2131743170, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            uwbVar.c(hi6.M0(2131743172, null), hi6.M0(2131748441, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    uwbVar.c(hi6.M0(2131743172, null), hi6.M0(2131743171, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                mvb mvbVar = (mvb) view;
                mvbVar.setFixedSize(0);
                if (i == e49Var.P) {
                    mvbVar.setText(hi6.M0(2131746280, null));
                    return;
                } else if (i == e49Var.X) {
                    mvbVar.setText(hi6.M0(2131747544, null));
                    return;
                } else if (i == e49Var.L) {
                    if (e49Var.K == -1) {
                        mvbVar.setText("");
                        return;
                    } else {
                        mvbVar.setText(hi6.M0(2131746513, null));
                        return;
                    }
                } else if (i == e49Var.U) {
                    mvbVar.setText(hi6.M0(2131742798, null));
                    return;
                } else {
                    return;
                }
            case 3:
                cvb cvbVar = (cvb) view;
                String p2 = px7.p(j2, j, false);
                i3 = ((e) e49Var).currentAccount;
                SharedPreferences sharedPreferences2 = lj7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = d37.g("color_", p2, sharedPreferences2, -16776961);
                } else if (si3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (cvb.f[i10] == i4) {
                            i4 = cvb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                cvbVar.b(i4, hi6.M0(2131747545, null), false);
                return;
            case 4:
                kb9 kb9Var = (kb9) view;
                i5 = ((e) e49Var).currentAccount;
                SharedPreferences sharedPreferences3 = lj7.s1(i5).Z3;
                int g6 = d37.g("popup_", px7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (si3.y(j2)) {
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
                if (i == e49Var.N) {
                    String M013 = hi6.M0(2131746741, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    kb9Var.c(M013, z3, true);
                    kb9Var.setTag(1);
                    return;
                } else if (i == e49Var.O) {
                    String M014 = hi6.M0(2131746742, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    kb9Var.c(M014, z2, false);
                    kb9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                zkc zkcVar = (zkc) view;
                if (si3.D(j2)) {
                    i7 = ((e) e49Var).currentAccount;
                    M0 = lj7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) e49Var).currentAccount;
                    M0 = lj7.s1(i6).M0(Long.valueOf(-j2));
                }
                zkcVar.a(null, M0);
                return;
            case 6:
                zla zlaVar = (zla) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= e49Var.a0 - 1) {
                    z2 = false;
                }
                if (zlaVar.c != z || zlaVar.d != z2) {
                    zlaVar.c = z;
                    zlaVar.d = z2;
                    int i11 = zlaVar.b;
                    if (i11 == 0) {
                        zlaVar.setBackground(null);
                        return;
                    } else {
                        zlaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                avb avbVar = (avb) view;
                i8 = ((e) e49Var).currentAccount;
                SharedPreferences sharedPreferences4 = lj7.s1(i8).Z3;
                if (i == e49Var.F) {
                    avbVar.f(hi6.M0(2131747566, null), e49Var.r, true);
                    return;
                } else if (i == e49Var.G) {
                    String p3 = px7.p(j2, j, false);
                    avbVar.f(hi6.M0(2131748255, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == e49Var.Q) {
                    String j4 = o40.j("stories_", px7.p(j2, j, false));
                    if (e49Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    avbVar.f(hi6.M0(2131744304, null), sharedPreferences4.getBoolean(j4, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View vl5Var;
        yxb yxbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                vl5Var = new vl5(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 1:
                vl5Var = new uwb(0, yxbVar, context);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 2:
                vl5Var = new mvb(context, yxbVar);
                break;
            case 3:
                vl5Var = new cvb(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 4:
                vl5Var = new kb9(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 5:
                vl5Var = new zkc(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 6:
                vl5Var = new zla(context, (ps9) null);
                break;
            default:
                vl5Var = new avb(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
        }
        return d37.h(vl5Var, vl5Var, -1, -2);
    }

    @Override
    public final void y(eh9 eh9Var) {
        int i = eh9Var.f;
        View view = eh9Var.a;
        e49 e49Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            avb avbVar = (avb) view;
                            if (eh9Var.b() == e49Var.G) {
                                avbVar.e(null, e49Var.r);
                                return;
                            } else if (eh9Var.b() == e49Var.Q) {
                                avbVar.e(null, e49Var.r);
                                return;
                            } else {
                                avbVar.e(null, true);
                                return;
                            }
                        }
                        ((kb9) view).b(null, e49Var.r);
                        return;
                    }
                    ((cvb) view).a(null, e49Var.r);
                    return;
                }
                ((mvb) view).c(null, e49Var.r);
                return;
            }
            uwb uwbVar = (uwb) view;
            if (eh9Var.b() == e49Var.Y) {
                uwbVar.a(null, true);
                return;
            } else {
                uwbVar.a(null, e49Var.r);
                return;
            }
        }
        ((vl5) view).a(null, e49Var.r);
    }
}
