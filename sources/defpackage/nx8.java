package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nx8 extends t99 {
    public final Context c;
    public final px8 d;

    public nx8(px8 px8Var, Context context) {
        this.d = px8Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int b = xa9Var.b();
        px8 px8Var = this.d;
        if (b == px8Var.G) {
            return px8Var.r;
        }
        if (xa9Var.b() == px8Var.Y) {
            return true;
        }
        switch (xa9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return px8Var.r;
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
        px8 px8Var = this.d;
        if (i != px8Var.x && i != px8Var.M && i != px8Var.V && i != px8Var.R) {
            if (i != px8Var.H && i != px8Var.I && i != px8Var.K && i != px8Var.J && i != px8Var.S && i != px8Var.T && i != px8Var.Y) {
                if (i != px8Var.P && i != px8Var.X && i != px8Var.L && i != px8Var.U) {
                    if (i == px8Var.W) {
                        return 3;
                    }
                    if (i != px8Var.N && i != px8Var.O) {
                        if (i == px8Var.y) {
                            return 5;
                        }
                        if (i != px8Var.E && i != px8Var.Z) {
                            if (i == px8Var.F || i == px8Var.G || i == px8Var.Q) {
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
    public final void t(xa9 xa9Var, int i) {
        int i2;
        String g0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject N0;
        int i7;
        boolean z;
        int i8;
        px8 px8Var = this.d;
        wqb wqbVar = px8Var.e;
        long j = px8Var.h;
        long j2 = px8Var.f;
        int i9 = xa9Var.f;
        View view = xa9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                fh5 fh5Var = (fh5) view;
                if (i == px8Var.x) {
                    fh5Var.setText(nd6.M0(2131750403, null));
                    return;
                } else if (i == px8Var.M) {
                    fh5Var.setText(nd6.M0(2131746334, null));
                    return;
                } else if (i == px8Var.V) {
                    fh5Var.setText(nd6.M0(2131747599, null));
                    return;
                } else if (i == px8Var.R) {
                    fh5Var.setText(nd6.M0(2131742899, null));
                    return;
                } else {
                    return;
                }
            case 1:
                rpb rpbVar = (rpb) view;
                String p = nr7.p(j2, j, false);
                i2 = ((e) px8Var).currentAccount;
                SharedPreferences sharedPreferences = ye7.t1(i2).X3;
                if (i == px8Var.Y) {
                    rpbVar.b(nd6.M0(2131745799, null), false);
                    asb.X(rpbVar.getTextView(), brb.q7, wqbVar);
                    return;
                }
                asb.X(rpbVar.getTextView(), brb.G6, wqbVar);
                if (i == px8Var.H) {
                    String string = sharedPreferences.getString(b10.i("sound_", p), nd6.M0(2131744976, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = px8Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = nd6.M0(2131751612, null);
                        } else {
                            g0 = gs7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = nd6.M0(2131747850, null);
                    } else if (string.equals("Default")) {
                        string = nd6.M0(2131744976, null);
                    }
                    rpbVar.c(nd6.M0(2131744979, null), string, false, true);
                    return;
                } else if (i == px8Var.S) {
                    String string2 = sharedPreferences.getString(b10.i("ringtone_", p), nd6.M0(2131751532, null));
                    if (string2.equals("NoSound")) {
                        string2 = nd6.M0(2131747850, null);
                    }
                    rpbVar.c(nd6.M0(2131742861, null), string2, false, false);
                    return;
                } else if (i == px8Var.I) {
                    int g = ow6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M0 = nd6.M0(2131743237, null);
                            String M02 = nd6.M0(2131745062, null);
                            if (px8Var.J == -1 && px8Var.K == -1) {
                                z2 = false;
                            }
                            rpbVar.c(M0, M02, false, z2);
                            return;
                        } else if (g == 2) {
                            String M03 = nd6.M0(2131743237, null);
                            String M04 = nd6.M0(2131743235, null);
                            if (px8Var.J == -1 && px8Var.K == -1) {
                                z2 = false;
                            }
                            rpbVar.c(M03, M04, false, z2);
                            return;
                        } else if (g == 3) {
                            String M05 = nd6.M0(2131743237, null);
                            String M06 = nd6.M0(2131748445, null);
                            if (px8Var.J == -1 && px8Var.K == -1) {
                                z2 = false;
                            }
                            rpbVar.c(M05, M06, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M07 = nd6.M0(2131743237, null);
                    String M08 = nd6.M0(2131743236, null);
                    if (px8Var.J == -1 && px8Var.K == -1) {
                        z2 = false;
                    }
                    rpbVar.c(M07, M08, false, z2);
                    return;
                } else if (i == px8Var.K) {
                    int g2 = ow6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747578, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747575, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747577, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747576, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747574, null), false, false);
                        return;
                    }
                } else if (i == px8Var.J) {
                    int g3 = ow6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = ow6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M09 = nd6.M0(2131744996, null);
                        String M010 = nd6.M0(2131744995, null);
                        if (px8Var.K == -1) {
                            z2 = false;
                        }
                        rpbVar.c(M09, M010, false, z2);
                        return;
                    }
                    String G = nd6.G(g4 / 60, "Minutes", new Object[0]);
                    String M011 = nd6.M0(2131744996, null);
                    String a0 = nd6.a0("SmartNotificationsInfo", null, 2131744994, Integer.valueOf(g3), G);
                    if (px8Var.K == -1) {
                        z2 = false;
                    }
                    rpbVar.c(M011, a0, false, z2);
                    return;
                } else if (i == px8Var.T) {
                    int g5 = ow6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            rpbVar.c(nd6.M0(2131743237, null), nd6.M0(2131745062, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            rpbVar.c(nd6.M0(2131743237, null), nd6.M0(2131743235, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            rpbVar.c(nd6.M0(2131743237, null), nd6.M0(2131748445, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    rpbVar.c(nd6.M0(2131743237, null), nd6.M0(2131743236, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                job jobVar = (job) view;
                jobVar.setFixedSize(0);
                if (i == px8Var.P) {
                    jobVar.setText(nd6.M0(2131746333, null));
                    return;
                } else if (i == px8Var.X) {
                    jobVar.setText(nd6.M0(2131747597, null));
                    return;
                } else if (i == px8Var.L) {
                    if (px8Var.K == -1) {
                        jobVar.setText("");
                        return;
                    } else {
                        jobVar.setText(nd6.M0(2131746566, null));
                        return;
                    }
                } else if (i == px8Var.U) {
                    jobVar.setText(nd6.M0(2131742864, null));
                    return;
                } else {
                    return;
                }
            case 3:
                znb znbVar = (znb) view;
                String p2 = nr7.p(j2, j, false);
                i3 = ((e) px8Var).currentAccount;
                SharedPreferences sharedPreferences2 = ye7.t1(i3).X3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = ow6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (fh3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (znb.f[i10] == i4) {
                            i4 = znb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                znbVar.b(i4, nd6.M0(2131747598, null), false);
                return;
            case 4:
                x49 x49Var = (x49) view;
                i5 = ((e) px8Var).currentAccount;
                SharedPreferences sharedPreferences3 = ye7.t1(i5).X3;
                int g6 = ow6.g("popup_", nr7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (fh3.y(j2)) {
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
                if (i == px8Var.N) {
                    String M012 = nd6.M0(2131746794, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    x49Var.c(M012, z3, true);
                    x49Var.setTag(1);
                    return;
                } else if (i == px8Var.O) {
                    String M013 = nd6.M0(2131746795, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    x49Var.c(M013, z2, false);
                    x49Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                wdc wdcVar = (wdc) view;
                if (fh3.D(j2)) {
                    i7 = ((e) px8Var).currentAccount;
                    N0 = ye7.t1(i7).Y1(Long.valueOf(j2));
                } else {
                    i6 = ((e) px8Var).currentAccount;
                    N0 = ye7.t1(i6).N0(Long.valueOf(-j2));
                }
                wdcVar.a(null, N0);
                return;
            case 6:
                kfa kfaVar = (kfa) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= px8Var.a0 - 1) {
                    z2 = false;
                }
                if (kfaVar.c != z || kfaVar.d != z2) {
                    kfaVar.c = z;
                    kfaVar.d = z2;
                    int i11 = kfaVar.b;
                    if (i11 == 0) {
                        kfaVar.setBackground(null);
                        return;
                    } else {
                        kfaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                xnb xnbVar = (xnb) view;
                i8 = ((e) px8Var).currentAccount;
                SharedPreferences sharedPreferences4 = ye7.t1(i8).X3;
                if (i == px8Var.F) {
                    xnbVar.f(nd6.M0(2131747619, null), px8Var.r, true);
                    return;
                } else if (i == px8Var.G) {
                    String p3 = nr7.p(j2, j, false);
                    xnbVar.f(nd6.M0(2131748259, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == px8Var.Q) {
                    String i12 = b10.i("stories_", nr7.p(j2, j, false));
                    if (px8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    xnbVar.f(nd6.M0(2131744369, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View fh5Var;
        wqb wqbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                fh5Var = new fh5(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 1:
                fh5Var = new rpb(0, wqbVar, context);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 2:
                fh5Var = new job(context, wqbVar);
                break;
            case 3:
                fh5Var = new znb(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 4:
                fh5Var = new x49(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 5:
                fh5Var = new wdc(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 6:
                fh5Var = new kfa(context, (mk9) null);
                break;
            default:
                fh5Var = new xnb(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
        }
        return ow6.h(fh5Var, fh5Var, -1, -2);
    }

    @Override
    public final void y(xa9 xa9Var) {
        int i = xa9Var.f;
        View view = xa9Var.a;
        px8 px8Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            xnb xnbVar = (xnb) view;
                            if (xa9Var.b() == px8Var.G) {
                                xnbVar.e(null, px8Var.r);
                                return;
                            } else if (xa9Var.b() == px8Var.Q) {
                                xnbVar.e(null, px8Var.r);
                                return;
                            } else {
                                xnbVar.e(null, true);
                                return;
                            }
                        }
                        ((x49) view).b(null, px8Var.r);
                        return;
                    }
                    ((znb) view).a(null, px8Var.r);
                    return;
                }
                ((job) view).c(null, px8Var.r);
                return;
            }
            rpb rpbVar = (rpb) view;
            if (xa9Var.b() == px8Var.Y) {
                rpbVar.a(null, true);
                return;
            } else {
                rpbVar.a(null, px8Var.r);
                return;
            }
        }
        ((fh5) view).a(null, px8Var.r);
    }
}
