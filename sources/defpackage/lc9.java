package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lc9 extends no9 {
    public final Context c;
    public final nc9 d;

    public lc9(nc9 nc9Var, Context context) {
        this.d = nc9Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int b = pp9Var.b();
        nc9 nc9Var = this.d;
        if (b == nc9Var.J) {
            return nc9Var.r;
        }
        if (pp9Var.b() == nc9Var.b0) {
            return true;
        }
        switch (pp9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return nc9Var.r;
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
        nc9 nc9Var = this.d;
        if (i != nc9Var.x && i != nc9Var.P && i != nc9Var.Y && i != nc9Var.U) {
            if (i != nc9Var.K && i != nc9Var.L && i != nc9Var.N && i != nc9Var.M && i != nc9Var.V && i != nc9Var.W && i != nc9Var.b0) {
                if (i != nc9Var.S && i != nc9Var.a0 && i != nc9Var.O && i != nc9Var.X) {
                    if (i == nc9Var.Z) {
                        return 3;
                    }
                    if (i != nc9Var.Q && i != nc9Var.R) {
                        if (i == nc9Var.y) {
                            return 5;
                        }
                        if (i != nc9Var.H && i != nc9Var.c0) {
                            if (i == nc9Var.I || i == nc9Var.J || i == nc9Var.T) {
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
    public final void t(pp9 pp9Var, int i) {
        int i2;
        String o0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject O0;
        int i7;
        boolean z;
        int i8;
        nc9 nc9Var = this.d;
        krd krdVar = nc9Var.e;
        long j = nc9Var.h;
        long j2 = nc9Var.f;
        int i9 = pp9Var.f;
        View view = pp9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                or5 or5Var = (or5) view;
                if (i == nc9Var.x) {
                    or5Var.setText(qo6.M0(2131750354, null));
                    return;
                } else if (i == nc9Var.P) {
                    or5Var.setText(qo6.M0(2131746203, null));
                    return;
                } else if (i == nc9Var.Y) {
                    or5Var.setText(qo6.M0(2131747469, null));
                    return;
                } else if (i == nc9Var.U) {
                    or5Var.setText(qo6.M0(2131742724, null));
                    return;
                } else {
                    return;
                }
            case 1:
                fqd fqdVar = (fqd) view;
                String p = c58.p(j2, j, false);
                i2 = ((e) nc9Var).currentAccount;
                SharedPreferences sharedPreferences = kq7.w1(i2).c4;
                if (i == nc9Var.b0) {
                    fqdVar.b(qo6.M0(2131745665, null), false);
                    qsd.X(fqdVar.getTextView(), ord.k7, krdVar);
                    return;
                }
                qsd.X(fqdVar.getTextView(), ord.A6, krdVar);
                if (i == nc9Var.K) {
                    String string = sharedPreferences.getString(w50.i("sound_", p), qo6.M0(2131744807, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = nc9Var.getMediaDataController().D0.c(j3);
                        if (c == null) {
                            o0 = qo6.M0(2131751602, null);
                        } else {
                            o0 = v58.o0(c, c.file_name_fixed);
                        }
                        string = o0;
                    } else if (string.equals("NoSound")) {
                        string = qo6.M0(2131747720, null);
                    } else if (string.equals("Default")) {
                        string = qo6.M0(2131744807, null);
                    }
                    fqdVar.c(qo6.M0(2131744810, null), string, false, true);
                    return;
                } else if (i == nc9Var.V) {
                    String string2 = sharedPreferences.getString(w50.i("ringtone_", p), qo6.M0(2131751522, null));
                    if (string2.equals("NoSound")) {
                        string2 = qo6.M0(2131747720, null);
                    }
                    fqdVar.c(qo6.M0(2131742686, null), string2, false, false);
                    return;
                } else if (i == nc9Var.L) {
                    int g = qz6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M0 = qo6.M0(2131743063, null);
                            String M02 = qo6.M0(2131744922, null);
                            if (nc9Var.M == -1 && nc9Var.N == -1) {
                                z2 = false;
                            }
                            fqdVar.c(M0, M02, false, z2);
                            return;
                        } else if (g == 2) {
                            String M03 = qo6.M0(2131743063, null);
                            String M04 = qo6.M0(2131743061, null);
                            if (nc9Var.M == -1 && nc9Var.N == -1) {
                                z2 = false;
                            }
                            fqdVar.c(M03, M04, false, z2);
                            return;
                        } else if (g == 3) {
                            String M05 = qo6.M0(2131743063, null);
                            String M06 = qo6.M0(2131748362, null);
                            if (nc9Var.M == -1 && nc9Var.N == -1) {
                                z2 = false;
                            }
                            fqdVar.c(M05, M06, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M07 = qo6.M0(2131743063, null);
                    String M08 = qo6.M0(2131743062, null);
                    if (nc9Var.M == -1 && nc9Var.N == -1) {
                        z2 = false;
                    }
                    fqdVar.c(M07, M08, false, z2);
                    return;
                } else if (i == nc9Var.N) {
                    int g2 = qz6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747448, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747445, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747447, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747446, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747444, null), false, false);
                        return;
                    }
                } else if (i == nc9Var.M) {
                    int g3 = qz6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = qz6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M09 = qo6.M0(2131744827, null);
                        String M010 = qo6.M0(2131744826, null);
                        if (nc9Var.N == -1) {
                            z2 = false;
                        }
                        fqdVar.c(M09, M010, false, z2);
                        return;
                    }
                    String G = qo6.G(g4 / 60, "Minutes", new Object[0]);
                    String M011 = qo6.M0(2131744827, null);
                    String a0 = qo6.a0("SmartNotificationsInfo", null, 2131744825, Integer.valueOf(g3), G);
                    if (nc9Var.N == -1) {
                        z2 = false;
                    }
                    fqdVar.c(M011, a0, false, z2);
                    return;
                } else if (i == nc9Var.W) {
                    int g5 = qz6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            fqdVar.c(qo6.M0(2131743063, null), qo6.M0(2131744922, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            fqdVar.c(qo6.M0(2131743063, null), qo6.M0(2131743061, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            fqdVar.c(qo6.M0(2131743063, null), qo6.M0(2131748362, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    fqdVar.c(qo6.M0(2131743063, null), qo6.M0(2131743062, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                xod xodVar = (xod) view;
                xodVar.setFixedSize(0);
                if (i == nc9Var.S) {
                    xodVar.setText(qo6.M0(2131746202, null));
                    return;
                } else if (i == nc9Var.a0) {
                    xodVar.setText(qo6.M0(2131747467, null));
                    return;
                } else if (i == nc9Var.O) {
                    if (nc9Var.N == -1) {
                        xodVar.setText("");
                        return;
                    } else {
                        xodVar.setText(qo6.M0(2131746435, null));
                        return;
                    }
                } else if (i == nc9Var.X) {
                    xodVar.setText(qo6.M0(2131742689, null));
                    return;
                } else {
                    return;
                }
            case 3:
                nod nodVar = (nod) view;
                String p2 = c58.p(j2, j, false);
                i3 = ((e) nc9Var).currentAccount;
                SharedPreferences sharedPreferences2 = kq7.w1(i3).c4;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = qz6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (dm3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (nod.f[i10] == i4) {
                            i4 = nod.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                nodVar.b(i4, qo6.M0(2131747468, null), false);
                return;
            case 4:
                xj9 xj9Var = (xj9) view;
                i5 = ((e) nc9Var).currentAccount;
                SharedPreferences sharedPreferences3 = kq7.w1(i5).c4;
                int g6 = qz6.g("popup_", c58.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (dm3.y(j2)) {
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
                if (i == nc9Var.Q) {
                    String M012 = qo6.M0(2131746663, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    xj9Var.c(M012, z3, true);
                    xj9Var.setTag(1);
                    return;
                } else if (i == nc9Var.R) {
                    String M013 = qo6.M0(2131746664, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    xj9Var.c(M013, z2, false);
                    xj9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                ife ifeVar = (ife) view;
                if (dm3.D(j2)) {
                    i7 = ((e) nc9Var).currentAccount;
                    O0 = kq7.w1(i7).b2(Long.valueOf(j2));
                } else {
                    i6 = ((e) nc9Var).currentAccount;
                    O0 = kq7.w1(i6).O0(Long.valueOf(-j2));
                }
                ifeVar.a(null, O0);
                return;
            case 6:
                iva ivaVar = (iva) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= nc9Var.d0 - 1) {
                    z2 = false;
                }
                if (ivaVar.c != z || ivaVar.d != z2) {
                    ivaVar.c = z;
                    ivaVar.d = z2;
                    int i11 = ivaVar.b;
                    if (i11 == 0) {
                        ivaVar.setBackground(null);
                        return;
                    } else {
                        ivaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                lod lodVar = (lod) view;
                i8 = ((e) nc9Var).currentAccount;
                SharedPreferences sharedPreferences4 = kq7.w1(i8).c4;
                if (i == nc9Var.I) {
                    lodVar.f(qo6.M0(2131747489, null), nc9Var.r, true);
                    return;
                } else if (i == nc9Var.J) {
                    String p3 = c58.p(j2, j, false);
                    lodVar.f(qo6.M0(2131748176, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == nc9Var.T) {
                    String i12 = w50.i("stories_", c58.p(j2, j, false));
                    if (nc9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    lodVar.f(qo6.M0(2131744197, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View or5Var;
        krd krdVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                or5Var = new or5(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 1:
                or5Var = new fqd(0, krdVar, context);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 2:
                or5Var = new xod(context, krdVar);
                break;
            case 3:
                or5Var = new nod(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 4:
                or5Var = new xj9(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 5:
                or5Var = new ife(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 6:
                or5Var = new iva(context, (de9) null);
                break;
            default:
                or5Var = new lod(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
        }
        return qz6.h(or5Var, or5Var, -1, -2);
    }

    @Override
    public final void y(pp9 pp9Var) {
        int i = pp9Var.f;
        View view = pp9Var.a;
        nc9 nc9Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            lod lodVar = (lod) view;
                            if (pp9Var.b() == nc9Var.J) {
                                lodVar.e(null, nc9Var.r);
                                return;
                            } else if (pp9Var.b() == nc9Var.T) {
                                lodVar.e(null, nc9Var.r);
                                return;
                            } else {
                                lodVar.e(null, true);
                                return;
                            }
                        }
                        ((xj9) view).b(null, nc9Var.r);
                        return;
                    }
                    ((nod) view).a(null, nc9Var.r);
                    return;
                }
                ((xod) view).c(null, nc9Var.r);
                return;
            }
            fqd fqdVar = (fqd) view;
            if (pp9Var.b() == nc9Var.b0) {
                fqdVar.a(null, true);
                return;
            } else {
                fqdVar.a(null, nc9Var.r);
                return;
            }
        }
        ((or5) view).a(null, nc9Var.r);
    }
}
