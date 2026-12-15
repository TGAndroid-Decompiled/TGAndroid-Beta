package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f49 extends fg9 {
    public final Context c;
    public final h49 d;

    public f49(h49 h49Var, Context context) {
        this.d = h49Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int b = hh9Var.b();
        h49 h49Var = this.d;
        if (b == h49Var.G) {
            return h49Var.r;
        }
        if (hh9Var.b() == h49Var.Y) {
            return true;
        }
        switch (hh9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return h49Var.r;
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
        h49 h49Var = this.d;
        if (i != h49Var.x && i != h49Var.M && i != h49Var.V && i != h49Var.R) {
            if (i != h49Var.H && i != h49Var.I && i != h49Var.K && i != h49Var.J && i != h49Var.S && i != h49Var.T && i != h49Var.Y) {
                if (i != h49Var.P && i != h49Var.X && i != h49Var.L && i != h49Var.U) {
                    if (i == h49Var.W) {
                        return 3;
                    }
                    if (i != h49Var.N && i != h49Var.O) {
                        if (i == h49Var.y) {
                            return 5;
                        }
                        if (i != h49Var.E && i != h49Var.Z) {
                            if (i == h49Var.F || i == h49Var.G || i == h49Var.Q) {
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
    public final void t(hh9 hh9Var, int i) {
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
        h49 h49Var = this.d;
        cyb cybVar = h49Var.e;
        long j = h49Var.h;
        long j2 = h49Var.f;
        int i9 = hh9Var.f;
        View view = hh9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                yl5 yl5Var = (yl5) view;
                if (i == h49Var.x) {
                    yl5Var.setText(ki6.M0(2131750425, null));
                    return;
                } else if (i == h49Var.M) {
                    yl5Var.setText(ki6.M0(2131746281, null));
                    return;
                } else if (i == h49Var.V) {
                    yl5Var.setText(ki6.M0(2131747546, null));
                    return;
                } else if (i == h49Var.R) {
                    yl5Var.setText(ki6.M0(2131742833, null));
                    return;
                } else {
                    return;
                }
            case 1:
                ywb ywbVar = (ywb) view;
                String p = sx7.p(j2, j, false);
                i2 = ((e) h49Var).currentAccount;
                SharedPreferences sharedPreferences = oj7.s1(i2).Z3;
                if (i == h49Var.Y) {
                    ywbVar.b(ki6.M0(2131745743, null), false);
                    izb.X(ywbVar.getTextView(), gyb.k7, cybVar);
                    return;
                }
                izb.X(ywbVar.getTextView(), gyb.A6, cybVar);
                if (i == h49Var.H) {
                    String string = sharedPreferences.getString(o40.j("sound_", p), ki6.M0(2131744914, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = h49Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            h0 = ki6.M0(2131751638, null);
                        } else {
                            h0 = ky7.h0(c, c.file_name_fixed);
                        }
                        string = h0;
                    } else if (string.equals("NoSound")) {
                        string = ki6.M0(2131747797, null);
                    } else if (string.equals("Default")) {
                        string = ki6.M0(2131744914, null);
                    }
                    ywbVar.c(ki6.M0(2131744917, null), string, false, true);
                    return;
                } else if (i == h49Var.S) {
                    String string2 = sharedPreferences.getString(o40.j("ringtone_", p), ki6.M0(2131751558, null));
                    if (string2.equals("NoSound")) {
                        string2 = ki6.M0(2131747797, null);
                    }
                    ywbVar.c(ki6.M0(2131742795, null), string2, false, false);
                    return;
                } else if (i == h49Var.I) {
                    int g = g37.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = ki6.M0(2131743172, null);
                            String M03 = ki6.M0(2131745000, null);
                            if (h49Var.J == -1 && h49Var.K == -1) {
                                z2 = false;
                            }
                            ywbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = ki6.M0(2131743172, null);
                            String M05 = ki6.M0(2131743170, null);
                            if (h49Var.J == -1 && h49Var.K == -1) {
                                z2 = false;
                            }
                            ywbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = ki6.M0(2131743172, null);
                            String M07 = ki6.M0(2131748441, null);
                            if (h49Var.J == -1 && h49Var.K == -1) {
                                z2 = false;
                            }
                            ywbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = ki6.M0(2131743172, null);
                    String M09 = ki6.M0(2131743171, null);
                    if (h49Var.J == -1 && h49Var.K == -1) {
                        z2 = false;
                    }
                    ywbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == h49Var.K) {
                    int g2 = g37.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747525, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747522, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747524, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747523, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747521, null), false, false);
                        return;
                    }
                } else if (i == h49Var.J) {
                    int g3 = g37.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = g37.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = ki6.M0(2131744934, null);
                        String M011 = ki6.M0(2131744933, null);
                        if (h49Var.K == -1) {
                            z2 = false;
                        }
                        ywbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = ki6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = ki6.M0(2131744934, null);
                    String a0 = ki6.a0("SmartNotificationsInfo", null, 2131744932, Integer.valueOf(g3), G);
                    if (h49Var.K == -1) {
                        z2 = false;
                    }
                    ywbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == h49Var.T) {
                    int g5 = g37.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            ywbVar.c(ki6.M0(2131743172, null), ki6.M0(2131745000, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            ywbVar.c(ki6.M0(2131743172, null), ki6.M0(2131743170, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            ywbVar.c(ki6.M0(2131743172, null), ki6.M0(2131748441, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    ywbVar.c(ki6.M0(2131743172, null), ki6.M0(2131743171, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                qvb qvbVar = (qvb) view;
                qvbVar.setFixedSize(0);
                if (i == h49Var.P) {
                    qvbVar.setText(ki6.M0(2131746280, null));
                    return;
                } else if (i == h49Var.X) {
                    qvbVar.setText(ki6.M0(2131747544, null));
                    return;
                } else if (i == h49Var.L) {
                    if (h49Var.K == -1) {
                        qvbVar.setText("");
                        return;
                    } else {
                        qvbVar.setText(ki6.M0(2131746513, null));
                        return;
                    }
                } else if (i == h49Var.U) {
                    qvbVar.setText(ki6.M0(2131742798, null));
                    return;
                } else {
                    return;
                }
            case 3:
                gvb gvbVar = (gvb) view;
                String p2 = sx7.p(j2, j, false);
                i3 = ((e) h49Var).currentAccount;
                SharedPreferences sharedPreferences2 = oj7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = g37.g("color_", p2, sharedPreferences2, -16776961);
                } else if (si3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (gvb.f[i10] == i4) {
                            i4 = gvb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                gvbVar.b(i4, ki6.M0(2131747545, null), false);
                return;
            case 4:
                nb9 nb9Var = (nb9) view;
                i5 = ((e) h49Var).currentAccount;
                SharedPreferences sharedPreferences3 = oj7.s1(i5).Z3;
                int g6 = g37.g("popup_", sx7.p(j2, j, false), sharedPreferences3, 0);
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
                if (i == h49Var.N) {
                    String M013 = ki6.M0(2131746741, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    nb9Var.c(M013, z3, true);
                    nb9Var.setTag(1);
                    return;
                } else if (i == h49Var.O) {
                    String M014 = ki6.M0(2131746742, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    nb9Var.c(M014, z2, false);
                    nb9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                dlc dlcVar = (dlc) view;
                if (si3.D(j2)) {
                    i7 = ((e) h49Var).currentAccount;
                    M0 = oj7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) h49Var).currentAccount;
                    M0 = oj7.s1(i6).M0(Long.valueOf(-j2));
                }
                dlcVar.a(null, M0);
                return;
            case 6:
                cma cmaVar = (cma) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= h49Var.a0 - 1) {
                    z2 = false;
                }
                if (cmaVar.c != z || cmaVar.d != z2) {
                    cmaVar.c = z;
                    cmaVar.d = z2;
                    int i11 = cmaVar.b;
                    if (i11 == 0) {
                        cmaVar.setBackground(null);
                        return;
                    } else {
                        cmaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                evb evbVar = (evb) view;
                i8 = ((e) h49Var).currentAccount;
                SharedPreferences sharedPreferences4 = oj7.s1(i8).Z3;
                if (i == h49Var.F) {
                    evbVar.f(ki6.M0(2131747566, null), h49Var.r, true);
                    return;
                } else if (i == h49Var.G) {
                    String p3 = sx7.p(j2, j, false);
                    evbVar.f(ki6.M0(2131748255, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == h49Var.Q) {
                    String j4 = o40.j("stories_", sx7.p(j2, j, false));
                    if (h49Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    evbVar.f(ki6.M0(2131744304, null), sharedPreferences4.getBoolean(j4, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View yl5Var;
        cyb cybVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                yl5Var = new yl5(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 1:
                yl5Var = new ywb(0, cybVar, context);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 2:
                yl5Var = new qvb(context, cybVar);
                break;
            case 3:
                yl5Var = new gvb(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 4:
                yl5Var = new nb9(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 5:
                yl5Var = new dlc(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 6:
                yl5Var = new cma(context, (ss9) null);
                break;
            default:
                yl5Var = new evb(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
        }
        return g37.h(yl5Var, yl5Var, -1, -2);
    }

    @Override
    public final void y(hh9 hh9Var) {
        int i = hh9Var.f;
        View view = hh9Var.a;
        h49 h49Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            evb evbVar = (evb) view;
                            if (hh9Var.b() == h49Var.G) {
                                evbVar.e(null, h49Var.r);
                                return;
                            } else if (hh9Var.b() == h49Var.Q) {
                                evbVar.e(null, h49Var.r);
                                return;
                            } else {
                                evbVar.e(null, true);
                                return;
                            }
                        }
                        ((nb9) view).b(null, h49Var.r);
                        return;
                    }
                    ((gvb) view).a(null, h49Var.r);
                    return;
                }
                ((qvb) view).c(null, h49Var.r);
                return;
            }
            ywb ywbVar = (ywb) view;
            if (hh9Var.b() == h49Var.Y) {
                ywbVar.a(null, true);
                return;
            } else {
                ywbVar.a(null, h49Var.r);
                return;
            }
        }
        ((yl5) view).a(null, h49Var.r);
    }
}
