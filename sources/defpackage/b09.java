package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b09 extends qb9 {
    public final Context c;
    public final d09 d;

    public b09(d09 d09Var, Context context) {
        this.d = d09Var;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int b = rc9Var.b();
        d09 d09Var = this.d;
        if (b == d09Var.J) {
            return d09Var.r;
        }
        if (rc9Var.b() == d09Var.b0) {
            return true;
        }
        switch (rc9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return d09Var.r;
            default:
                return true;
        }
    }

    @Override
    public final int b() {
        return this.d.d0;
    }

    @Override
    public final int d(int i) {
        d09 d09Var = this.d;
        if (i != d09Var.x && i != d09Var.P && i != d09Var.Y && i != d09Var.U) {
            if (i != d09Var.K && i != d09Var.L && i != d09Var.N && i != d09Var.M && i != d09Var.V && i != d09Var.W && i != d09Var.b0) {
                if (i != d09Var.S && i != d09Var.a0 && i != d09Var.O && i != d09Var.X) {
                    if (i == d09Var.Z) {
                        return 3;
                    }
                    if (i != d09Var.Q && i != d09Var.R) {
                        if (i == d09Var.y) {
                            return 5;
                        }
                        if (i != d09Var.H && i != d09Var.c0) {
                            if (i == d09Var.I || i == d09Var.J || i == d09Var.T) {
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
    public final void t(rc9 rc9Var, int i) {
        int i2;
        String n0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject O0;
        int i7;
        boolean z;
        int i8;
        d09 d09Var = this.d;
        wue wueVar = d09Var.e;
        long j = d09Var.h;
        long j2 = d09Var.f;
        int i9 = rc9Var.f;
        View view = rc9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                xi5 xi5Var = (xi5) view;
                if (i == d09Var.x) {
                    xi5Var.setText(rf6.M0(2131750354, null));
                    return;
                } else if (i == d09Var.P) {
                    xi5Var.setText(rf6.M0(2131746170, null));
                    return;
                } else if (i == d09Var.Y) {
                    xi5Var.setText(rf6.M0(2131747436, null));
                    return;
                } else if (i == d09Var.U) {
                    xi5Var.setText(rf6.M0(2131742687, null));
                    return;
                } else {
                    return;
                }
            case 1:
                pte pteVar = (pte) view;
                String r = vu7.r(j2, j, false);
                i2 = ((e) d09Var).currentAccount;
                SharedPreferences sharedPreferences = gg7.w1(i2).c4;
                if (i == d09Var.b0) {
                    pteVar.b(rf6.M0(2131745632, null), false);
                    bwe.X(pteVar.getTextView(), ave.k7, wueVar);
                    return;
                }
                bwe.X(pteVar.getTextView(), ave.A6, wueVar);
                if (i == d09Var.K) {
                    String string = sharedPreferences.getString(c50.i("sound_", r), rf6.M0(2131744772, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + r, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = d09Var.getMediaDataController().D0.c(j3);
                        if (c == null) {
                            n0 = rf6.M0(2131751602, null);
                        } else {
                            n0 = ov7.n0(c, c.file_name_fixed);
                        }
                        string = n0;
                    } else if (string.equals("NoSound")) {
                        string = rf6.M0(2131747687, null);
                    } else if (string.equals("Default")) {
                        string = rf6.M0(2131744772, null);
                    }
                    pteVar.c(rf6.M0(2131744775, null), string, false, true);
                    return;
                } else if (i == d09Var.V) {
                    String string2 = sharedPreferences.getString(c50.i("ringtone_", r), rf6.M0(2131751522, null));
                    if (string2.equals("NoSound")) {
                        string2 = rf6.M0(2131747687, null);
                    }
                    pteVar.c(rf6.M0(2131742649, null), string2, false, false);
                    return;
                } else if (i == d09Var.L) {
                    int i10 = zo6.i("vibrate_", r, sharedPreferences, 0);
                    if (i10 != 0 && i10 != 4) {
                        if (i10 == 1) {
                            String M0 = rf6.M0(2131743027, null);
                            String M02 = rf6.M0(2131744889, null);
                            if (d09Var.M == -1 && d09Var.N == -1) {
                                z2 = false;
                            }
                            pteVar.c(M0, M02, false, z2);
                            return;
                        } else if (i10 == 2) {
                            String M03 = rf6.M0(2131743027, null);
                            String M04 = rf6.M0(2131743025, null);
                            if (d09Var.M == -1 && d09Var.N == -1) {
                                z2 = false;
                            }
                            pteVar.c(M03, M04, false, z2);
                            return;
                        } else if (i10 == 3) {
                            String M05 = rf6.M0(2131743027, null);
                            String M06 = rf6.M0(2131748329, null);
                            if (d09Var.M == -1 && d09Var.N == -1) {
                                z2 = false;
                            }
                            pteVar.c(M05, M06, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M07 = rf6.M0(2131743027, null);
                    String M08 = rf6.M0(2131743026, null);
                    if (d09Var.M == -1 && d09Var.N == -1) {
                        z2 = false;
                    }
                    pteVar.c(M07, M08, false, z2);
                    return;
                } else if (i == d09Var.N) {
                    int i11 = zo6.i("priority_", r, sharedPreferences, 3);
                    if (i11 == 0) {
                        pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747415, null), false, false);
                        return;
                    } else if (i11 != 1 && i11 != 2) {
                        if (i11 == 3) {
                            pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747412, null), false, false);
                            return;
                        } else if (i11 == 4) {
                            pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747414, null), false, false);
                            return;
                        } else if (i11 == 5) {
                            pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747413, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747411, null), false, false);
                        return;
                    }
                } else if (i == d09Var.M) {
                    int i12 = zo6.i("smart_max_count_", r, sharedPreferences, 2);
                    int i13 = zo6.i("smart_delay_", r, sharedPreferences, 180);
                    if (i12 == 0) {
                        String M09 = rf6.M0(2131744792, null);
                        String M010 = rf6.M0(2131744791, null);
                        if (d09Var.N == -1) {
                            z2 = false;
                        }
                        pteVar.c(M09, M010, false, z2);
                        return;
                    }
                    String G = rf6.G(i13 / 60, "Minutes", new Object[0]);
                    String M011 = rf6.M0(2131744792, null);
                    String a0 = rf6.a0("SmartNotificationsInfo", null, 2131744790, Integer.valueOf(i12), G);
                    if (d09Var.N == -1) {
                        z2 = false;
                    }
                    pteVar.c(M011, a0, false, z2);
                    return;
                } else if (i == d09Var.W) {
                    int i14 = zo6.i("calls_vibrate_", r, sharedPreferences, 0);
                    if (i14 != 0 && i14 != 4) {
                        if (i14 == 1) {
                            pteVar.c(rf6.M0(2131743027, null), rf6.M0(2131744889, null), false, true);
                            return;
                        } else if (i14 == 2) {
                            pteVar.c(rf6.M0(2131743027, null), rf6.M0(2131743025, null), false, true);
                            return;
                        } else if (i14 == 3) {
                            pteVar.c(rf6.M0(2131743027, null), rf6.M0(2131748329, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    pteVar.c(rf6.M0(2131743027, null), rf6.M0(2131743026, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                hse hseVar = (hse) view;
                hseVar.setFixedSize(0);
                if (i == d09Var.S) {
                    hseVar.setText(rf6.M0(2131746169, null));
                    return;
                } else if (i == d09Var.a0) {
                    hseVar.setText(rf6.M0(2131747434, null));
                    return;
                } else if (i == d09Var.O) {
                    if (d09Var.N == -1) {
                        hseVar.setText("");
                        return;
                    } else {
                        hseVar.setText(rf6.M0(2131746402, null));
                        return;
                    }
                } else if (i == d09Var.X) {
                    hseVar.setText(rf6.M0(2131742652, null));
                    return;
                } else {
                    return;
                }
            case 3:
                xre xreVar = (xre) view;
                String r2 = vu7.r(j2, j, false);
                i3 = ((e) d09Var).currentAccount;
                SharedPreferences sharedPreferences2 = gg7.w1(i3).c4;
                if (sharedPreferences2.contains("color_" + r2)) {
                    i4 = zo6.i("color_", r2, sharedPreferences2, -16776961);
                } else if (nth.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i15 = 0;
                while (true) {
                    if (i15 < 9) {
                        if (xre.f[i15] == i4) {
                            i4 = xre.e[i15];
                        } else {
                            i15++;
                        }
                    }
                }
                xreVar.b(i4, rf6.M0(2131747435, null), false);
                return;
            case 4:
                h79 h79Var = (h79) view;
                i5 = ((e) d09Var).currentAccount;
                SharedPreferences sharedPreferences3 = gg7.w1(i5).c4;
                int i16 = zo6.i("popup_", vu7.r(j2, j, false), sharedPreferences3, 0);
                if (i16 == 0) {
                    if (nth.y(j2)) {
                        str = "popupGroup";
                    } else {
                        str = "popupAll";
                    }
                    if (sharedPreferences3.getInt(str, 0) != 0) {
                        i16 = 1;
                    } else {
                        i16 = 2;
                    }
                }
                if (i == d09Var.Q) {
                    String M012 = rf6.M0(2131746630, null);
                    if (i16 == 1) {
                        z3 = true;
                    }
                    h79Var.c(M012, z3, true);
                    h79Var.setTag(1);
                    return;
                } else if (i == d09Var.R) {
                    String M013 = rf6.M0(2131746631, null);
                    if (i16 != 2) {
                        z2 = false;
                    }
                    h79Var.c(M013, z2, false);
                    h79Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                vhf vhfVar = (vhf) view;
                if (nth.D(j2)) {
                    i7 = ((e) d09Var).currentAccount;
                    O0 = gg7.w1(i7).b2(Long.valueOf(j2));
                } else {
                    i6 = ((e) d09Var).currentAccount;
                    O0 = gg7.w1(i6).O0(Long.valueOf(-j2));
                }
                vhfVar.a(null, O0);
                return;
            case 6:
                iga igaVar = (iga) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= d09Var.d0 - 1) {
                    z2 = false;
                }
                if (igaVar.c != z || igaVar.d != z2) {
                    igaVar.c = z;
                    igaVar.d = z2;
                    int i17 = igaVar.b;
                    if (i17 == 0) {
                        igaVar.setBackground(null);
                        return;
                    } else {
                        igaVar.setBackgroundColor(i17);
                        return;
                    }
                }
                return;
            case 7:
                vre vreVar = (vre) view;
                i8 = ((e) d09Var).currentAccount;
                SharedPreferences sharedPreferences4 = gg7.w1(i8).c4;
                if (i == d09Var.I) {
                    vreVar.f(rf6.M0(2131747456, null), d09Var.r, true);
                    return;
                } else if (i == d09Var.J) {
                    String r3 = vu7.r(j2, j, false);
                    vreVar.f(rf6.M0(2131748143, null), sharedPreferences4.getBoolean("content_preview_" + r3, true), true);
                    return;
                } else if (i == d09Var.T) {
                    String i18 = c50.i("stories_", vu7.r(j2, j, false));
                    if (d09Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    vreVar.f(rf6.M0(2131744162, null), sharedPreferences4.getBoolean(i18, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View xi5Var;
        wue wueVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                xi5Var = new xi5(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 1:
                xi5Var = new pte(0, wueVar, context);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 2:
                xi5Var = new hse(context, wueVar);
                break;
            case 3:
                xi5Var = new xre(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 4:
                xi5Var = new h79(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 5:
                xi5Var = new vhf(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 6:
                xi5Var = new iga(context, (dd8) null);
                break;
            default:
                xi5Var = new vre(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
        }
        return zo6.j(xi5Var, xi5Var, -1, -2);
    }

    @Override
    public final void y(rc9 rc9Var) {
        int i = rc9Var.f;
        View view = rc9Var.a;
        d09 d09Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            vre vreVar = (vre) view;
                            if (rc9Var.b() == d09Var.J) {
                                vreVar.e(null, d09Var.r);
                                return;
                            } else if (rc9Var.b() == d09Var.T) {
                                vreVar.e(null, d09Var.r);
                                return;
                            } else {
                                vreVar.e(null, true);
                                return;
                            }
                        }
                        ((h79) view).b(null, d09Var.r);
                        return;
                    }
                    ((xre) view).a(null, d09Var.r);
                    return;
                }
                ((hse) view).c(null, d09Var.r);
                return;
            }
            pte pteVar = (pte) view;
            if (rc9Var.b() == d09Var.b0) {
                pteVar.a(null, true);
                return;
            } else {
                pteVar.a(null, d09Var.r);
                return;
            }
        }
        ((xi5) view).a(null, d09Var.r);
    }
}
