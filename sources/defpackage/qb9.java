package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qb9 extends tn9 {
    public final Context c;
    public final sb9 d;

    public qb9(sb9 sb9Var, Context context) {
        this.d = sb9Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int b = vo9Var.b();
        sb9 sb9Var = this.d;
        if (b == sb9Var.J) {
            return sb9Var.r;
        }
        if (vo9Var.b() == sb9Var.b0) {
            return true;
        }
        switch (vo9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return sb9Var.r;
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
        sb9 sb9Var = this.d;
        if (i != sb9Var.x && i != sb9Var.P && i != sb9Var.Y && i != sb9Var.U) {
            if (i != sb9Var.K && i != sb9Var.L && i != sb9Var.N && i != sb9Var.M && i != sb9Var.V && i != sb9Var.W && i != sb9Var.b0) {
                if (i != sb9Var.S && i != sb9Var.a0 && i != sb9Var.O && i != sb9Var.X) {
                    if (i == sb9Var.Z) {
                        return 3;
                    }
                    if (i != sb9Var.Q && i != sb9Var.R) {
                        if (i == sb9Var.y) {
                            return 5;
                        }
                        if (i != sb9Var.H && i != sb9Var.c0) {
                            if (i == sb9Var.I || i == sb9Var.J || i == sb9Var.T) {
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
    public final void t(vo9 vo9Var, int i) {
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
        sb9 sb9Var = this.d;
        z6c z6cVar = sb9Var.e;
        long j = sb9Var.h;
        long j2 = sb9Var.f;
        int i9 = vo9Var.f;
        View view = vo9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                tr5 tr5Var = (tr5) view;
                if (i == sb9Var.x) {
                    tr5Var.setText(uo6.M0(2131750354, null));
                    return;
                } else if (i == sb9Var.P) {
                    tr5Var.setText(uo6.M0(2131746203, null));
                    return;
                } else if (i == sb9Var.Y) {
                    tr5Var.setText(uo6.M0(2131747469, null));
                    return;
                } else if (i == sb9Var.U) {
                    tr5Var.setText(uo6.M0(2131742724, null));
                    return;
                } else {
                    return;
                }
            case 1:
                u5c u5cVar = (u5c) view;
                String p = t48.p(j2, j, false);
                i2 = ((e) sb9Var).currentAccount;
                SharedPreferences sharedPreferences = cq7.w1(i2).c4;
                if (i == sb9Var.b0) {
                    u5cVar.b(uo6.M0(2131745665, null), false);
                    f8c.X(u5cVar.getTextView(), d7c.k7, z6cVar);
                    return;
                }
                f8c.X(u5cVar.getTextView(), d7c.A6, z6cVar);
                if (i == sb9Var.K) {
                    String string = sharedPreferences.getString(y50.i("sound_", p), uo6.M0(2131744807, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = sb9Var.getMediaDataController().D0.c(j3);
                        if (c == null) {
                            n0 = uo6.M0(2131751602, null);
                        } else {
                            n0 = m58.n0(c, c.file_name_fixed);
                        }
                        string = n0;
                    } else if (string.equals("NoSound")) {
                        string = uo6.M0(2131747720, null);
                    } else if (string.equals("Default")) {
                        string = uo6.M0(2131744807, null);
                    }
                    u5cVar.c(uo6.M0(2131744810, null), string, false, true);
                    return;
                } else if (i == sb9Var.V) {
                    String string2 = sharedPreferences.getString(y50.i("ringtone_", p), uo6.M0(2131751522, null));
                    if (string2.equals("NoSound")) {
                        string2 = uo6.M0(2131747720, null);
                    }
                    u5cVar.c(uo6.M0(2131742686, null), string2, false, false);
                    return;
                } else if (i == sb9Var.L) {
                    int g = jz6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M0 = uo6.M0(2131743063, null);
                            String M02 = uo6.M0(2131744922, null);
                            if (sb9Var.M == -1 && sb9Var.N == -1) {
                                z2 = false;
                            }
                            u5cVar.c(M0, M02, false, z2);
                            return;
                        } else if (g == 2) {
                            String M03 = uo6.M0(2131743063, null);
                            String M04 = uo6.M0(2131743061, null);
                            if (sb9Var.M == -1 && sb9Var.N == -1) {
                                z2 = false;
                            }
                            u5cVar.c(M03, M04, false, z2);
                            return;
                        } else if (g == 3) {
                            String M05 = uo6.M0(2131743063, null);
                            String M06 = uo6.M0(2131748362, null);
                            if (sb9Var.M == -1 && sb9Var.N == -1) {
                                z2 = false;
                            }
                            u5cVar.c(M05, M06, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M07 = uo6.M0(2131743063, null);
                    String M08 = uo6.M0(2131743062, null);
                    if (sb9Var.M == -1 && sb9Var.N == -1) {
                        z2 = false;
                    }
                    u5cVar.c(M07, M08, false, z2);
                    return;
                } else if (i == sb9Var.N) {
                    int g2 = jz6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747448, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747445, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747447, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747446, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747444, null), false, false);
                        return;
                    }
                } else if (i == sb9Var.M) {
                    int g3 = jz6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = jz6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M09 = uo6.M0(2131744827, null);
                        String M010 = uo6.M0(2131744826, null);
                        if (sb9Var.N == -1) {
                            z2 = false;
                        }
                        u5cVar.c(M09, M010, false, z2);
                        return;
                    }
                    String G = uo6.G(g4 / 60, "Minutes", new Object[0]);
                    String M011 = uo6.M0(2131744827, null);
                    String a0 = uo6.a0("SmartNotificationsInfo", null, 2131744825, Integer.valueOf(g3), G);
                    if (sb9Var.N == -1) {
                        z2 = false;
                    }
                    u5cVar.c(M011, a0, false, z2);
                    return;
                } else if (i == sb9Var.W) {
                    int g5 = jz6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            u5cVar.c(uo6.M0(2131743063, null), uo6.M0(2131744922, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            u5cVar.c(uo6.M0(2131743063, null), uo6.M0(2131743061, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            u5cVar.c(uo6.M0(2131743063, null), uo6.M0(2131748362, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    u5cVar.c(uo6.M0(2131743063, null), uo6.M0(2131743062, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                m4c m4cVar = (m4c) view;
                m4cVar.setFixedSize(0);
                if (i == sb9Var.S) {
                    m4cVar.setText(uo6.M0(2131746202, null));
                    return;
                } else if (i == sb9Var.a0) {
                    m4cVar.setText(uo6.M0(2131747467, null));
                    return;
                } else if (i == sb9Var.O) {
                    if (sb9Var.N == -1) {
                        m4cVar.setText("");
                        return;
                    } else {
                        m4cVar.setText(uo6.M0(2131746435, null));
                        return;
                    }
                } else if (i == sb9Var.X) {
                    m4cVar.setText(uo6.M0(2131742689, null));
                    return;
                } else {
                    return;
                }
            case 3:
                c4c c4cVar = (c4c) view;
                String p2 = t48.p(j2, j, false);
                i3 = ((e) sb9Var).currentAccount;
                SharedPreferences sharedPreferences2 = cq7.w1(i3).c4;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = jz6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (im3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (c4c.f[i10] == i4) {
                            i4 = c4c.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                c4cVar.b(i4, uo6.M0(2131747468, null), false);
                return;
            case 4:
                cj9 cj9Var = (cj9) view;
                i5 = ((e) sb9Var).currentAccount;
                SharedPreferences sharedPreferences3 = cq7.w1(i5).c4;
                int g6 = jz6.g("popup_", t48.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (im3.y(j2)) {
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
                if (i == sb9Var.Q) {
                    String M012 = uo6.M0(2131746663, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    cj9Var.c(M012, z3, true);
                    cj9Var.setTag(1);
                    return;
                } else if (i == sb9Var.R) {
                    String M013 = uo6.M0(2131746664, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    cj9Var.c(M013, z2, false);
                    cj9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                uuc uucVar = (uuc) view;
                if (im3.D(j2)) {
                    i7 = ((e) sb9Var).currentAccount;
                    O0 = cq7.w1(i7).b2(Long.valueOf(j2));
                } else {
                    i6 = ((e) sb9Var).currentAccount;
                    O0 = cq7.w1(i6).O0(Long.valueOf(-j2));
                }
                uucVar.a(null, O0);
                return;
            case 6:
                qua quaVar = (qua) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= sb9Var.d0 - 1) {
                    z2 = false;
                }
                if (quaVar.c != z || quaVar.d != z2) {
                    quaVar.c = z;
                    quaVar.d = z2;
                    int i11 = quaVar.b;
                    if (i11 == 0) {
                        quaVar.setBackground(null);
                        return;
                    } else {
                        quaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                a4c a4cVar = (a4c) view;
                i8 = ((e) sb9Var).currentAccount;
                SharedPreferences sharedPreferences4 = cq7.w1(i8).c4;
                if (i == sb9Var.I) {
                    a4cVar.f(uo6.M0(2131747489, null), sb9Var.r, true);
                    return;
                } else if (i == sb9Var.J) {
                    String p3 = t48.p(j2, j, false);
                    a4cVar.f(uo6.M0(2131748176, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == sb9Var.T) {
                    String i12 = y50.i("stories_", t48.p(j2, j, false));
                    if (sb9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    a4cVar.f(uo6.M0(2131744197, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View tr5Var;
        z6c z6cVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                tr5Var = new tr5(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 1:
                tr5Var = new u5c(0, z6cVar, context);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 2:
                tr5Var = new m4c(context, z6cVar);
                break;
            case 3:
                tr5Var = new c4c(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 4:
                tr5Var = new cj9(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 5:
                tr5Var = new uuc(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 6:
                tr5Var = new qua(context, (hd9) null);
                break;
            default:
                tr5Var = new a4c(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
        }
        return jz6.h(tr5Var, tr5Var, -1, -2);
    }

    @Override
    public final void y(vo9 vo9Var) {
        int i = vo9Var.f;
        View view = vo9Var.a;
        sb9 sb9Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            a4c a4cVar = (a4c) view;
                            if (vo9Var.b() == sb9Var.J) {
                                a4cVar.e(null, sb9Var.r);
                                return;
                            } else if (vo9Var.b() == sb9Var.T) {
                                a4cVar.e(null, sb9Var.r);
                                return;
                            } else {
                                a4cVar.e(null, true);
                                return;
                            }
                        }
                        ((cj9) view).b(null, sb9Var.r);
                        return;
                    }
                    ((c4c) view).a(null, sb9Var.r);
                    return;
                }
                ((m4c) view).c(null, sb9Var.r);
                return;
            }
            u5c u5cVar = (u5c) view;
            if (vo9Var.b() == sb9Var.b0) {
                u5cVar.a(null, true);
                return;
            } else {
                u5cVar.a(null, sb9Var.r);
                return;
            }
        }
        ((tr5) view).a(null, sb9Var.r);
    }
}
