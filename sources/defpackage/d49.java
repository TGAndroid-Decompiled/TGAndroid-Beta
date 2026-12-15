package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d49 extends dg9 {
    public final Context c;
    public final f49 d;

    public d49(f49 f49Var, Context context) {
        this.d = f49Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int b = fh9Var.b();
        f49 f49Var = this.d;
        if (b == f49Var.G) {
            return f49Var.r;
        }
        if (fh9Var.b() == f49Var.Y) {
            return true;
        }
        switch (fh9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return f49Var.r;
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
        f49 f49Var = this.d;
        if (i != f49Var.x && i != f49Var.M && i != f49Var.V && i != f49Var.R) {
            if (i != f49Var.H && i != f49Var.I && i != f49Var.K && i != f49Var.J && i != f49Var.S && i != f49Var.T && i != f49Var.Y) {
                if (i != f49Var.P && i != f49Var.X && i != f49Var.L && i != f49Var.U) {
                    if (i == f49Var.W) {
                        return 3;
                    }
                    if (i != f49Var.N && i != f49Var.O) {
                        if (i == f49Var.y) {
                            return 5;
                        }
                        if (i != f49Var.E && i != f49Var.Z) {
                            if (i == f49Var.F || i == f49Var.G || i == f49Var.Q) {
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
    public final void t(fh9 fh9Var, int i) {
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
        f49 f49Var = this.d;
        ayb aybVar = f49Var.e;
        long j = f49Var.h;
        long j2 = f49Var.f;
        int i9 = fh9Var.f;
        View view = fh9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                wl5 wl5Var = (wl5) view;
                if (i == f49Var.x) {
                    wl5Var.setText(ii6.M0(2131750425, null));
                    return;
                } else if (i == f49Var.M) {
                    wl5Var.setText(ii6.M0(2131746281, null));
                    return;
                } else if (i == f49Var.V) {
                    wl5Var.setText(ii6.M0(2131747546, null));
                    return;
                } else if (i == f49Var.R) {
                    wl5Var.setText(ii6.M0(2131742833, null));
                    return;
                } else {
                    return;
                }
            case 1:
                wwb wwbVar = (wwb) view;
                String p = qx7.p(j2, j, false);
                i2 = ((e) f49Var).currentAccount;
                SharedPreferences sharedPreferences = mj7.s1(i2).Z3;
                if (i == f49Var.Y) {
                    wwbVar.b(ii6.M0(2131745743, null), false);
                    gzb.X(wwbVar.getTextView(), eyb.k7, aybVar);
                    return;
                }
                gzb.X(wwbVar.getTextView(), eyb.A6, aybVar);
                if (i == f49Var.H) {
                    String string = sharedPreferences.getString(o40.j("sound_", p), ii6.M0(2131744914, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = f49Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            h0 = ii6.M0(2131751638, null);
                        } else {
                            h0 = iy7.h0(c, c.file_name_fixed);
                        }
                        string = h0;
                    } else if (string.equals("NoSound")) {
                        string = ii6.M0(2131747797, null);
                    } else if (string.equals("Default")) {
                        string = ii6.M0(2131744914, null);
                    }
                    wwbVar.c(ii6.M0(2131744917, null), string, false, true);
                    return;
                } else if (i == f49Var.S) {
                    String string2 = sharedPreferences.getString(o40.j("ringtone_", p), ii6.M0(2131751558, null));
                    if (string2.equals("NoSound")) {
                        string2 = ii6.M0(2131747797, null);
                    }
                    wwbVar.c(ii6.M0(2131742795, null), string2, false, false);
                    return;
                } else if (i == f49Var.I) {
                    int g = e37.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = ii6.M0(2131743172, null);
                            String M03 = ii6.M0(2131745000, null);
                            if (f49Var.J == -1 && f49Var.K == -1) {
                                z2 = false;
                            }
                            wwbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = ii6.M0(2131743172, null);
                            String M05 = ii6.M0(2131743170, null);
                            if (f49Var.J == -1 && f49Var.K == -1) {
                                z2 = false;
                            }
                            wwbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = ii6.M0(2131743172, null);
                            String M07 = ii6.M0(2131748441, null);
                            if (f49Var.J == -1 && f49Var.K == -1) {
                                z2 = false;
                            }
                            wwbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = ii6.M0(2131743172, null);
                    String M09 = ii6.M0(2131743171, null);
                    if (f49Var.J == -1 && f49Var.K == -1) {
                        z2 = false;
                    }
                    wwbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == f49Var.K) {
                    int g2 = e37.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747525, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747522, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747524, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747523, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747521, null), false, false);
                        return;
                    }
                } else if (i == f49Var.J) {
                    int g3 = e37.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = e37.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = ii6.M0(2131744934, null);
                        String M011 = ii6.M0(2131744933, null);
                        if (f49Var.K == -1) {
                            z2 = false;
                        }
                        wwbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = ii6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = ii6.M0(2131744934, null);
                    String a0 = ii6.a0("SmartNotificationsInfo", null, 2131744932, Integer.valueOf(g3), G);
                    if (f49Var.K == -1) {
                        z2 = false;
                    }
                    wwbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == f49Var.T) {
                    int g5 = e37.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            wwbVar.c(ii6.M0(2131743172, null), ii6.M0(2131745000, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            wwbVar.c(ii6.M0(2131743172, null), ii6.M0(2131743170, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            wwbVar.c(ii6.M0(2131743172, null), ii6.M0(2131748441, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    wwbVar.c(ii6.M0(2131743172, null), ii6.M0(2131743171, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                ovb ovbVar = (ovb) view;
                ovbVar.setFixedSize(0);
                if (i == f49Var.P) {
                    ovbVar.setText(ii6.M0(2131746280, null));
                    return;
                } else if (i == f49Var.X) {
                    ovbVar.setText(ii6.M0(2131747544, null));
                    return;
                } else if (i == f49Var.L) {
                    if (f49Var.K == -1) {
                        ovbVar.setText("");
                        return;
                    } else {
                        ovbVar.setText(ii6.M0(2131746513, null));
                        return;
                    }
                } else if (i == f49Var.U) {
                    ovbVar.setText(ii6.M0(2131742798, null));
                    return;
                } else {
                    return;
                }
            case 3:
                evb evbVar = (evb) view;
                String p2 = qx7.p(j2, j, false);
                i3 = ((e) f49Var).currentAccount;
                SharedPreferences sharedPreferences2 = mj7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = e37.g("color_", p2, sharedPreferences2, -16776961);
                } else if (si3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (evb.f[i10] == i4) {
                            i4 = evb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                evbVar.b(i4, ii6.M0(2131747545, null), false);
                return;
            case 4:
                lb9 lb9Var = (lb9) view;
                i5 = ((e) f49Var).currentAccount;
                SharedPreferences sharedPreferences3 = mj7.s1(i5).Z3;
                int g6 = e37.g("popup_", qx7.p(j2, j, false), sharedPreferences3, 0);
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
                if (i == f49Var.N) {
                    String M013 = ii6.M0(2131746741, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    lb9Var.c(M013, z3, true);
                    lb9Var.setTag(1);
                    return;
                } else if (i == f49Var.O) {
                    String M014 = ii6.M0(2131746742, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    lb9Var.c(M014, z2, false);
                    lb9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                blc blcVar = (blc) view;
                if (si3.D(j2)) {
                    i7 = ((e) f49Var).currentAccount;
                    M0 = mj7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) f49Var).currentAccount;
                    M0 = mj7.s1(i6).M0(Long.valueOf(-j2));
                }
                blcVar.a(null, M0);
                return;
            case 6:
                ama amaVar = (ama) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= f49Var.a0 - 1) {
                    z2 = false;
                }
                if (amaVar.c != z || amaVar.d != z2) {
                    amaVar.c = z;
                    amaVar.d = z2;
                    int i11 = amaVar.b;
                    if (i11 == 0) {
                        amaVar.setBackground(null);
                        return;
                    } else {
                        amaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                cvb cvbVar = (cvb) view;
                i8 = ((e) f49Var).currentAccount;
                SharedPreferences sharedPreferences4 = mj7.s1(i8).Z3;
                if (i == f49Var.F) {
                    cvbVar.f(ii6.M0(2131747566, null), f49Var.r, true);
                    return;
                } else if (i == f49Var.G) {
                    String p3 = qx7.p(j2, j, false);
                    cvbVar.f(ii6.M0(2131748255, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == f49Var.Q) {
                    String j4 = o40.j("stories_", qx7.p(j2, j, false));
                    if (f49Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    cvbVar.f(ii6.M0(2131744304, null), sharedPreferences4.getBoolean(j4, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View wl5Var;
        ayb aybVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                wl5Var = new wl5(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 1:
                wl5Var = new wwb(0, aybVar, context);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 2:
                wl5Var = new ovb(context, aybVar);
                break;
            case 3:
                wl5Var = new evb(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 4:
                wl5Var = new lb9(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 5:
                wl5Var = new blc(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 6:
                wl5Var = new ama(context, (qs9) null);
                break;
            default:
                wl5Var = new cvb(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
        }
        return e37.h(wl5Var, wl5Var, -1, -2);
    }

    @Override
    public final void y(fh9 fh9Var) {
        int i = fh9Var.f;
        View view = fh9Var.a;
        f49 f49Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            cvb cvbVar = (cvb) view;
                            if (fh9Var.b() == f49Var.G) {
                                cvbVar.e(null, f49Var.r);
                                return;
                            } else if (fh9Var.b() == f49Var.Q) {
                                cvbVar.e(null, f49Var.r);
                                return;
                            } else {
                                cvbVar.e(null, true);
                                return;
                            }
                        }
                        ((lb9) view).b(null, f49Var.r);
                        return;
                    }
                    ((evb) view).a(null, f49Var.r);
                    return;
                }
                ((ovb) view).c(null, f49Var.r);
                return;
            }
            wwb wwbVar = (wwb) view;
            if (fh9Var.b() == f49Var.Y) {
                wwbVar.a(null, true);
                return;
            } else {
                wwbVar.a(null, f49Var.r);
                return;
            }
        }
        ((wl5) view).a(null, f49Var.r);
    }
}
