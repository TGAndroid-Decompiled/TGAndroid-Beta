package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i39 extends gf9 {
    public final Context c;
    public final k39 d;

    public i39(k39 k39Var, Context context) {
        this.d = k39Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int b = ig9Var.b();
        k39 k39Var = this.d;
        if (b == k39Var.G) {
            return k39Var.r;
        }
        if (ig9Var.b() == k39Var.Y) {
            return true;
        }
        switch (ig9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return k39Var.r;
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
        k39 k39Var = this.d;
        if (i != k39Var.x && i != k39Var.M && i != k39Var.V && i != k39Var.R) {
            if (i != k39Var.H && i != k39Var.I && i != k39Var.K && i != k39Var.J && i != k39Var.S && i != k39Var.T && i != k39Var.Y) {
                if (i != k39Var.P && i != k39Var.X && i != k39Var.L && i != k39Var.U) {
                    if (i == k39Var.W) {
                        return 3;
                    }
                    if (i != k39Var.N && i != k39Var.O) {
                        if (i == k39Var.y) {
                            return 5;
                        }
                        if (i != k39Var.E && i != k39Var.Z) {
                            if (i == k39Var.F || i == k39Var.G || i == k39Var.Q) {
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
    public final void t(ig9 ig9Var, int i) {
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
        k39 k39Var = this.d;
        iwb iwbVar = k39Var.e;
        long j = k39Var.h;
        long j2 = k39Var.f;
        int i9 = ig9Var.f;
        View view = ig9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                zk5 zk5Var = (zk5) view;
                if (i == k39Var.x) {
                    zk5Var.setText(kh6.M0(2131750428, null));
                    return;
                } else if (i == k39Var.M) {
                    zk5Var.setText(kh6.M0(2131746305, null));
                    return;
                } else if (i == k39Var.V) {
                    zk5Var.setText(kh6.M0(2131747570, null));
                    return;
                } else if (i == k39Var.R) {
                    zk5Var.setText(kh6.M0(2131742864, null));
                    return;
                } else {
                    return;
                }
            case 1:
                evb evbVar = (evb) view;
                String p = cx7.p(j2, j, false);
                i2 = ((e) k39Var).currentAccount;
                SharedPreferences sharedPreferences = xi7.s1(i2).Z3;
                if (i == k39Var.Y) {
                    evbVar.b(kh6.M0(2131745767, null), false);
                    lxb.X(evbVar.getTextView(), nwb.q7, iwbVar);
                    return;
                }
                lxb.X(evbVar.getTextView(), nwb.G6, iwbVar);
                if (i == k39Var.H) {
                    String string = sharedPreferences.getString(k10.i("sound_", p), kh6.M0(2131744944, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = k39Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = kh6.M0(2131751637, null);
                        } else {
                            g0 = ux7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = kh6.M0(2131747821, null);
                    } else if (string.equals("Default")) {
                        string = kh6.M0(2131744944, null);
                    }
                    evbVar.c(kh6.M0(2131744947, null), string, false, true);
                    return;
                } else if (i == k39Var.S) {
                    String string2 = sharedPreferences.getString(k10.i("ringtone_", p), kh6.M0(2131751557, null));
                    if (string2.equals("NoSound")) {
                        string2 = kh6.M0(2131747821, null);
                    }
                    evbVar.c(kh6.M0(2131742826, null), string2, false, false);
                    return;
                } else if (i == k39Var.I) {
                    int g = j07.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = kh6.M0(2131743202, null);
                            String M03 = kh6.M0(2131745030, null);
                            if (k39Var.J == -1 && k39Var.K == -1) {
                                z2 = false;
                            }
                            evbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = kh6.M0(2131743202, null);
                            String M05 = kh6.M0(2131743200, null);
                            if (k39Var.J == -1 && k39Var.K == -1) {
                                z2 = false;
                            }
                            evbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = kh6.M0(2131743202, null);
                            String M07 = kh6.M0(2131748458, null);
                            if (k39Var.J == -1 && k39Var.K == -1) {
                                z2 = false;
                            }
                            evbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = kh6.M0(2131743202, null);
                    String M09 = kh6.M0(2131743201, null);
                    if (k39Var.J == -1 && k39Var.K == -1) {
                        z2 = false;
                    }
                    evbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == k39Var.K) {
                    int g2 = j07.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747549, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747546, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747548, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747547, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747545, null), false, false);
                        return;
                    }
                } else if (i == k39Var.J) {
                    int g3 = j07.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = j07.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = kh6.M0(2131744964, null);
                        String M011 = kh6.M0(2131744963, null);
                        if (k39Var.K == -1) {
                            z2 = false;
                        }
                        evbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = kh6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = kh6.M0(2131744964, null);
                    String a0 = kh6.a0("SmartNotificationsInfo", null, 2131744962, Integer.valueOf(g3), G);
                    if (k39Var.K == -1) {
                        z2 = false;
                    }
                    evbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == k39Var.T) {
                    int g5 = j07.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            evbVar.c(kh6.M0(2131743202, null), kh6.M0(2131745030, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            evbVar.c(kh6.M0(2131743202, null), kh6.M0(2131743200, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            evbVar.c(kh6.M0(2131743202, null), kh6.M0(2131748458, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    evbVar.c(kh6.M0(2131743202, null), kh6.M0(2131743201, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                wtb wtbVar = (wtb) view;
                wtbVar.setFixedSize(0);
                if (i == k39Var.P) {
                    wtbVar.setText(kh6.M0(2131746304, null));
                    return;
                } else if (i == k39Var.X) {
                    wtbVar.setText(kh6.M0(2131747568, null));
                    return;
                } else if (i == k39Var.L) {
                    if (k39Var.K == -1) {
                        wtbVar.setText("");
                        return;
                    } else {
                        wtbVar.setText(kh6.M0(2131746537, null));
                        return;
                    }
                } else if (i == k39Var.U) {
                    wtbVar.setText(kh6.M0(2131742829, null));
                    return;
                } else {
                    return;
                }
            case 3:
                mtb mtbVar = (mtb) view;
                String p2 = cx7.p(j2, j, false);
                i3 = ((e) k39Var).currentAccount;
                SharedPreferences sharedPreferences2 = xi7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = j07.g("color_", p2, sharedPreferences2, -16776961);
                } else if (gi3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (mtb.f[i10] == i4) {
                            i4 = mtb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                mtbVar.b(i4, kh6.M0(2131747569, null), false);
                return;
            case 4:
                pa9 pa9Var = (pa9) view;
                i5 = ((e) k39Var).currentAccount;
                SharedPreferences sharedPreferences3 = xi7.s1(i5).Z3;
                int g6 = j07.g("popup_", cx7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (gi3.y(j2)) {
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
                if (i == k39Var.N) {
                    String M013 = kh6.M0(2131746765, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    pa9Var.c(M013, z3, true);
                    pa9Var.setTag(1);
                    return;
                } else if (i == k39Var.O) {
                    String M014 = kh6.M0(2131746766, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    pa9Var.c(M014, z2, false);
                    pa9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                jjc jjcVar = (jjc) view;
                if (gi3.D(j2)) {
                    i7 = ((e) k39Var).currentAccount;
                    M0 = xi7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) k39Var).currentAccount;
                    M0 = xi7.s1(i6).M0(Long.valueOf(-j2));
                }
                jjcVar.a(null, M0);
                return;
            case 6:
                ska skaVar = (ska) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= k39Var.a0 - 1) {
                    z2 = false;
                }
                if (skaVar.c != z || skaVar.d != z2) {
                    skaVar.c = z;
                    skaVar.d = z2;
                    int i11 = skaVar.b;
                    if (i11 == 0) {
                        skaVar.setBackground(null);
                        return;
                    } else {
                        skaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                ktb ktbVar = (ktb) view;
                i8 = ((e) k39Var).currentAccount;
                SharedPreferences sharedPreferences4 = xi7.s1(i8).Z3;
                if (i == k39Var.F) {
                    ktbVar.f(kh6.M0(2131747590, null), k39Var.r, true);
                    return;
                } else if (i == k39Var.G) {
                    String p3 = cx7.p(j2, j, false);
                    ktbVar.f(kh6.M0(2131748272, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == k39Var.Q) {
                    String i12 = k10.i("stories_", cx7.p(j2, j, false));
                    if (k39Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    ktbVar.f(kh6.M0(2131744334, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View zk5Var;
        iwb iwbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                zk5Var = new zk5(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 1:
                zk5Var = new evb(0, iwbVar, context);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 2:
                zk5Var = new wtb(context, iwbVar);
                break;
            case 3:
                zk5Var = new mtb(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 4:
                zk5Var = new pa9(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 5:
                zk5Var = new jjc(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 6:
                zk5Var = new ska(context, (op9) null);
                break;
            default:
                zk5Var = new ktb(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
        }
        return j07.h(zk5Var, zk5Var, -1, -2);
    }

    @Override
    public final void y(ig9 ig9Var) {
        int i = ig9Var.f;
        View view = ig9Var.a;
        k39 k39Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            ktb ktbVar = (ktb) view;
                            if (ig9Var.b() == k39Var.G) {
                                ktbVar.e(null, k39Var.r);
                                return;
                            } else if (ig9Var.b() == k39Var.Q) {
                                ktbVar.e(null, k39Var.r);
                                return;
                            } else {
                                ktbVar.e(null, true);
                                return;
                            }
                        }
                        ((pa9) view).b(null, k39Var.r);
                        return;
                    }
                    ((mtb) view).a(null, k39Var.r);
                    return;
                }
                ((wtb) view).c(null, k39Var.r);
                return;
            }
            evb evbVar = (evb) view;
            if (ig9Var.b() == k39Var.Y) {
                evbVar.a(null, true);
                return;
            } else {
                evbVar.a(null, k39Var.r);
                return;
            }
        }
        ((zk5) view).a(null, k39Var.r);
    }
}
