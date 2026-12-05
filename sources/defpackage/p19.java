package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p19 extends sd9 {
    public final Context c;
    public final r19 d;

    public p19(r19 r19Var, Context context) {
        this.d = r19Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int b = ue9Var.b();
        r19 r19Var = this.d;
        if (b == r19Var.G) {
            return r19Var.r;
        }
        if (ue9Var.b() == r19Var.Y) {
            return true;
        }
        switch (ue9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return r19Var.r;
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
        r19 r19Var = this.d;
        if (i != r19Var.x && i != r19Var.M && i != r19Var.V && i != r19Var.R) {
            if (i != r19Var.H && i != r19Var.I && i != r19Var.K && i != r19Var.J && i != r19Var.S && i != r19Var.T && i != r19Var.Y) {
                if (i != r19Var.P && i != r19Var.X && i != r19Var.L && i != r19Var.U) {
                    if (i == r19Var.W) {
                        return 3;
                    }
                    if (i != r19Var.N && i != r19Var.O) {
                        if (i == r19Var.y) {
                            return 5;
                        }
                        if (i != r19Var.E && i != r19Var.Z) {
                            if (i == r19Var.F || i == r19Var.G || i == r19Var.Q) {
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
    public final void t(ue9 ue9Var, int i) {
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
        r19 r19Var = this.d;
        hvb hvbVar = r19Var.e;
        long j = r19Var.h;
        long j2 = r19Var.f;
        int i9 = ue9Var.f;
        View view = ue9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                pj5 pj5Var = (pj5) view;
                if (i == r19Var.x) {
                    pj5Var.setText(ag6.M0(2131750427, null));
                    return;
                } else if (i == r19Var.M) {
                    pj5Var.setText(ag6.M0(2131746313, null));
                    return;
                } else if (i == r19Var.V) {
                    pj5Var.setText(ag6.M0(2131747578, null));
                    return;
                } else if (i == r19Var.R) {
                    pj5Var.setText(ag6.M0(2131742872, null));
                    return;
                } else {
                    return;
                }
            case 1:
                bub bubVar = (bub) view;
                String p = qv7.p(j2, j, false);
                i2 = ((e) r19Var).currentAccount;
                SharedPreferences sharedPreferences = kh7.s1(i2).Z3;
                if (i == r19Var.Y) {
                    bubVar.b(ag6.M0(2131745775, null), false);
                    jwb.X(bubVar.getTextView(), lvb.q7, hvbVar);
                    return;
                }
                jwb.X(bubVar.getTextView(), lvb.G6, hvbVar);
                if (i == r19Var.H) {
                    String string = sharedPreferences.getString(a10.i("sound_", p), ag6.M0(2131744952, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = r19Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = ag6.M0(2131751636, null);
                        } else {
                            g0 = iw7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = ag6.M0(2131747829, null);
                    } else if (string.equals("Default")) {
                        string = ag6.M0(2131744952, null);
                    }
                    bubVar.c(ag6.M0(2131744955, null), string, false, true);
                    return;
                } else if (i == r19Var.S) {
                    String string2 = sharedPreferences.getString(a10.i("ringtone_", p), ag6.M0(2131751556, null));
                    if (string2.equals("NoSound")) {
                        string2 = ag6.M0(2131747829, null);
                    }
                    bubVar.c(ag6.M0(2131742834, null), string2, false, false);
                    return;
                } else if (i == r19Var.I) {
                    int g = wx6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = ag6.M0(2131743210, null);
                            String M03 = ag6.M0(2131745038, null);
                            if (r19Var.J == -1 && r19Var.K == -1) {
                                z2 = false;
                            }
                            bubVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = ag6.M0(2131743210, null);
                            String M05 = ag6.M0(2131743208, null);
                            if (r19Var.J == -1 && r19Var.K == -1) {
                                z2 = false;
                            }
                            bubVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = ag6.M0(2131743210, null);
                            String M07 = ag6.M0(2131748466, null);
                            if (r19Var.J == -1 && r19Var.K == -1) {
                                z2 = false;
                            }
                            bubVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = ag6.M0(2131743210, null);
                    String M09 = ag6.M0(2131743209, null);
                    if (r19Var.J == -1 && r19Var.K == -1) {
                        z2 = false;
                    }
                    bubVar.c(M08, M09, false, z2);
                    return;
                } else if (i == r19Var.K) {
                    int g2 = wx6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747557, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747554, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747556, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747555, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747553, null), false, false);
                        return;
                    }
                } else if (i == r19Var.J) {
                    int g3 = wx6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = wx6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = ag6.M0(2131744972, null);
                        String M011 = ag6.M0(2131744971, null);
                        if (r19Var.K == -1) {
                            z2 = false;
                        }
                        bubVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = ag6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = ag6.M0(2131744972, null);
                    String a0 = ag6.a0("SmartNotificationsInfo", null, 2131744970, Integer.valueOf(g3), G);
                    if (r19Var.K == -1) {
                        z2 = false;
                    }
                    bubVar.c(M012, a0, false, z2);
                    return;
                } else if (i == r19Var.T) {
                    int g5 = wx6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            bubVar.c(ag6.M0(2131743210, null), ag6.M0(2131745038, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            bubVar.c(ag6.M0(2131743210, null), ag6.M0(2131743208, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            bubVar.c(ag6.M0(2131743210, null), ag6.M0(2131748466, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    bubVar.c(ag6.M0(2131743210, null), ag6.M0(2131743209, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                tsb tsbVar = (tsb) view;
                tsbVar.setFixedSize(0);
                if (i == r19Var.P) {
                    tsbVar.setText(ag6.M0(2131746312, null));
                    return;
                } else if (i == r19Var.X) {
                    tsbVar.setText(ag6.M0(2131747576, null));
                    return;
                } else if (i == r19Var.L) {
                    if (r19Var.K == -1) {
                        tsbVar.setText("");
                        return;
                    } else {
                        tsbVar.setText(ag6.M0(2131746545, null));
                        return;
                    }
                } else if (i == r19Var.U) {
                    tsbVar.setText(ag6.M0(2131742837, null));
                    return;
                } else {
                    return;
                }
            case 3:
                jsb jsbVar = (jsb) view;
                String p2 = qv7.p(j2, j, false);
                i3 = ((e) r19Var).currentAccount;
                SharedPreferences sharedPreferences2 = kh7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = wx6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (uh3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (jsb.f[i10] == i4) {
                            i4 = jsb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                jsbVar.b(i4, ag6.M0(2131747577, null), false);
                return;
            case 4:
                b99 b99Var = (b99) view;
                i5 = ((e) r19Var).currentAccount;
                SharedPreferences sharedPreferences3 = kh7.s1(i5).Z3;
                int g6 = wx6.g("popup_", qv7.p(j2, j, false), sharedPreferences3, 0);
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
                if (i == r19Var.N) {
                    String M013 = ag6.M0(2131746773, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    b99Var.c(M013, z3, true);
                    b99Var.setTag(1);
                    return;
                } else if (i == r19Var.O) {
                    String M014 = ag6.M0(2131746774, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    b99Var.c(M014, z2, false);
                    b99Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                jic jicVar = (jic) view;
                if (uh3.D(j2)) {
                    i7 = ((e) r19Var).currentAccount;
                    M0 = kh7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) r19Var).currentAccount;
                    M0 = kh7.s1(i6).M0(Long.valueOf(-j2));
                }
                jicVar.a(null, M0);
                return;
            case 6:
                mja mjaVar = (mja) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= r19Var.a0 - 1) {
                    z2 = false;
                }
                if (mjaVar.c != z || mjaVar.d != z2) {
                    mjaVar.c = z;
                    mjaVar.d = z2;
                    int i11 = mjaVar.b;
                    if (i11 == 0) {
                        mjaVar.setBackground(null);
                        return;
                    } else {
                        mjaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                hsb hsbVar = (hsb) view;
                i8 = ((e) r19Var).currentAccount;
                SharedPreferences sharedPreferences4 = kh7.s1(i8).Z3;
                if (i == r19Var.F) {
                    hsbVar.f(ag6.M0(2131747598, null), r19Var.r, true);
                    return;
                } else if (i == r19Var.G) {
                    String p3 = qv7.p(j2, j, false);
                    hsbVar.f(ag6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == r19Var.Q) {
                    String i12 = a10.i("stories_", qv7.p(j2, j, false));
                    if (r19Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    hsbVar.f(ag6.M0(2131744342, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View pj5Var;
        hvb hvbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                pj5Var = new pj5(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 1:
                pj5Var = new bub(0, hvbVar, context);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 2:
                pj5Var = new tsb(context, hvbVar);
                break;
            case 3:
                pj5Var = new jsb(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 4:
                pj5Var = new b99(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 5:
                pj5Var = new jic(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 6:
                pj5Var = new mja(context, (io9) null);
                break;
            default:
                pj5Var = new hsb(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
        }
        return wx6.h(pj5Var, pj5Var, -1, -2);
    }

    @Override
    public final void y(ue9 ue9Var) {
        int i = ue9Var.f;
        View view = ue9Var.a;
        r19 r19Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            hsb hsbVar = (hsb) view;
                            if (ue9Var.b() == r19Var.G) {
                                hsbVar.e(null, r19Var.r);
                                return;
                            } else if (ue9Var.b() == r19Var.Q) {
                                hsbVar.e(null, r19Var.r);
                                return;
                            } else {
                                hsbVar.e(null, true);
                                return;
                            }
                        }
                        ((b99) view).b(null, r19Var.r);
                        return;
                    }
                    ((jsb) view).a(null, r19Var.r);
                    return;
                }
                ((tsb) view).c(null, r19Var.r);
                return;
            }
            bub bubVar = (bub) view;
            if (ue9Var.b() == r19Var.Y) {
                bubVar.a(null, true);
                return;
            } else {
                bubVar.a(null, r19Var.r);
                return;
            }
        }
        ((pj5) view).a(null, r19Var.r);
    }
}
