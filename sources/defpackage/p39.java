package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p39 extends jf9 {
    public final Context c;
    public final r39 d;

    public p39(r39 r39Var, Context context) {
        this.d = r39Var;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int b = kg9Var.b();
        r39 r39Var = this.d;
        if (b == r39Var.J) {
            return r39Var.r;
        }
        if (kg9Var.b() == r39Var.b0) {
            return true;
        }
        switch (kg9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return r39Var.r;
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
        r39 r39Var = this.d;
        if (i != r39Var.x && i != r39Var.P && i != r39Var.Y && i != r39Var.U) {
            if (i != r39Var.K && i != r39Var.L && i != r39Var.N && i != r39Var.M && i != r39Var.V && i != r39Var.W && i != r39Var.b0) {
                if (i != r39Var.S && i != r39Var.a0 && i != r39Var.O && i != r39Var.X) {
                    if (i == r39Var.Z) {
                        return 3;
                    }
                    if (i != r39Var.Q && i != r39Var.R) {
                        if (i == r39Var.y) {
                            return 5;
                        }
                        if (i != r39Var.H && i != r39Var.c0) {
                            if (i == r39Var.I || i == r39Var.J || i == r39Var.T) {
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
    public final void t(kg9 kg9Var, int i) {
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
        r39 r39Var = this.d;
        wie wieVar = r39Var.e;
        long j = r39Var.h;
        long j2 = r39Var.f;
        int i9 = kg9Var.f;
        View view = kg9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                zl5 zl5Var = (zl5) view;
                if (i == r39Var.x) {
                    zl5Var.setText(ki6.M0(2131750354, null));
                    return;
                } else if (i == r39Var.P) {
                    zl5Var.setText(ki6.M0(2131746203, null));
                    return;
                } else if (i == r39Var.Y) {
                    zl5Var.setText(ki6.M0(2131747469, null));
                    return;
                } else if (i == r39Var.U) {
                    zl5Var.setText(ki6.M0(2131742724, null));
                    return;
                } else {
                    return;
                }
            case 1:
                rhe rheVar = (rhe) view;
                String p = xx7.p(j2, j, false);
                i2 = ((e) r39Var).currentAccount;
                SharedPreferences sharedPreferences = gj7.w1(i2).c4;
                if (i == r39Var.b0) {
                    rheVar.b(ki6.M0(2131745665, null), false);
                    cke.X(rheVar.getTextView(), aje.k7, wieVar);
                    return;
                }
                cke.X(rheVar.getTextView(), aje.A6, wieVar);
                if (i == r39Var.K) {
                    String string = sharedPreferences.getString(h50.i("sound_", p), ki6.M0(2131744807, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = r39Var.getMediaDataController().D0.c(j3);
                        if (c == null) {
                            o0 = ki6.M0(2131751602, null);
                        } else {
                            o0 = py7.o0(c, c.file_name_fixed);
                        }
                        string = o0;
                    } else if (string.equals("NoSound")) {
                        string = ki6.M0(2131747720, null);
                    } else if (string.equals("Default")) {
                        string = ki6.M0(2131744807, null);
                    }
                    rheVar.c(ki6.M0(2131744810, null), string, false, true);
                    return;
                } else if (i == r39Var.V) {
                    String string2 = sharedPreferences.getString(h50.i("ringtone_", p), ki6.M0(2131751522, null));
                    if (string2.equals("NoSound")) {
                        string2 = ki6.M0(2131747720, null);
                    }
                    rheVar.c(ki6.M0(2131742686, null), string2, false, false);
                    return;
                } else if (i == r39Var.L) {
                    int h = ss6.h("vibrate_", p, sharedPreferences, 0);
                    if (h != 0 && h != 4) {
                        if (h == 1) {
                            String M0 = ki6.M0(2131743063, null);
                            String M02 = ki6.M0(2131744922, null);
                            if (r39Var.M == -1 && r39Var.N == -1) {
                                z2 = false;
                            }
                            rheVar.c(M0, M02, false, z2);
                            return;
                        } else if (h == 2) {
                            String M03 = ki6.M0(2131743063, null);
                            String M04 = ki6.M0(2131743061, null);
                            if (r39Var.M == -1 && r39Var.N == -1) {
                                z2 = false;
                            }
                            rheVar.c(M03, M04, false, z2);
                            return;
                        } else if (h == 3) {
                            String M05 = ki6.M0(2131743063, null);
                            String M06 = ki6.M0(2131748362, null);
                            if (r39Var.M == -1 && r39Var.N == -1) {
                                z2 = false;
                            }
                            rheVar.c(M05, M06, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M07 = ki6.M0(2131743063, null);
                    String M08 = ki6.M0(2131743062, null);
                    if (r39Var.M == -1 && r39Var.N == -1) {
                        z2 = false;
                    }
                    rheVar.c(M07, M08, false, z2);
                    return;
                } else if (i == r39Var.N) {
                    int h2 = ss6.h("priority_", p, sharedPreferences, 3);
                    if (h2 == 0) {
                        rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747448, null), false, false);
                        return;
                    } else if (h2 != 1 && h2 != 2) {
                        if (h2 == 3) {
                            rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747445, null), false, false);
                            return;
                        } else if (h2 == 4) {
                            rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747447, null), false, false);
                            return;
                        } else if (h2 == 5) {
                            rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747446, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747444, null), false, false);
                        return;
                    }
                } else if (i == r39Var.M) {
                    int h3 = ss6.h("smart_max_count_", p, sharedPreferences, 2);
                    int h4 = ss6.h("smart_delay_", p, sharedPreferences, 180);
                    if (h3 == 0) {
                        String M09 = ki6.M0(2131744827, null);
                        String M010 = ki6.M0(2131744826, null);
                        if (r39Var.N == -1) {
                            z2 = false;
                        }
                        rheVar.c(M09, M010, false, z2);
                        return;
                    }
                    String G = ki6.G(h4 / 60, "Minutes", new Object[0]);
                    String M011 = ki6.M0(2131744827, null);
                    String a0 = ki6.a0("SmartNotificationsInfo", null, 2131744825, Integer.valueOf(h3), G);
                    if (r39Var.N == -1) {
                        z2 = false;
                    }
                    rheVar.c(M011, a0, false, z2);
                    return;
                } else if (i == r39Var.W) {
                    int h5 = ss6.h("calls_vibrate_", p, sharedPreferences, 0);
                    if (h5 != 0 && h5 != 4) {
                        if (h5 == 1) {
                            rheVar.c(ki6.M0(2131743063, null), ki6.M0(2131744922, null), false, true);
                            return;
                        } else if (h5 == 2) {
                            rheVar.c(ki6.M0(2131743063, null), ki6.M0(2131743061, null), false, true);
                            return;
                        } else if (h5 == 3) {
                            rheVar.c(ki6.M0(2131743063, null), ki6.M0(2131748362, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    rheVar.c(ki6.M0(2131743063, null), ki6.M0(2131743062, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                jge jgeVar = (jge) view;
                jgeVar.setFixedSize(0);
                if (i == r39Var.S) {
                    jgeVar.setText(ki6.M0(2131746202, null));
                    return;
                } else if (i == r39Var.a0) {
                    jgeVar.setText(ki6.M0(2131747467, null));
                    return;
                } else if (i == r39Var.O) {
                    if (r39Var.N == -1) {
                        jgeVar.setText("");
                        return;
                    } else {
                        jgeVar.setText(ki6.M0(2131746435, null));
                        return;
                    }
                } else if (i == r39Var.X) {
                    jgeVar.setText(ki6.M0(2131742689, null));
                    return;
                } else {
                    return;
                }
            case 3:
                zfe zfeVar = (zfe) view;
                String p2 = xx7.p(j2, j, false);
                i3 = ((e) r39Var).currentAccount;
                SharedPreferences sharedPreferences2 = gj7.w1(i3).c4;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = ss6.h("color_", p2, sharedPreferences2, -16776961);
                } else if (fj3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (zfe.f[i10] == i4) {
                            i4 = zfe.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                zfeVar.b(i4, ki6.M0(2131747468, null), false);
                return;
            case 4:
                wa9 wa9Var = (wa9) view;
                i5 = ((e) r39Var).currentAccount;
                SharedPreferences sharedPreferences3 = gj7.w1(i5).c4;
                int h6 = ss6.h("popup_", xx7.p(j2, j, false), sharedPreferences3, 0);
                if (h6 == 0) {
                    if (fj3.y(j2)) {
                        str = "popupGroup";
                    } else {
                        str = "popupAll";
                    }
                    if (sharedPreferences3.getInt(str, 0) != 0) {
                        h6 = 1;
                    } else {
                        h6 = 2;
                    }
                }
                if (i == r39Var.Q) {
                    String M012 = ki6.M0(2131746663, null);
                    if (h6 == 1) {
                        z3 = true;
                    }
                    wa9Var.c(M012, z3, true);
                    wa9Var.setTag(1);
                    return;
                } else if (i == r39Var.R) {
                    String M013 = ki6.M0(2131746664, null);
                    if (h6 != 2) {
                        z2 = false;
                    }
                    wa9Var.c(M013, z2, false);
                    wa9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                x5f x5fVar = (x5f) view;
                if (fj3.D(j2)) {
                    i7 = ((e) r39Var).currentAccount;
                    O0 = gj7.w1(i7).b2(Long.valueOf(j2));
                } else {
                    i6 = ((e) r39Var).currentAccount;
                    O0 = gj7.w1(i6).O0(Long.valueOf(-j2));
                }
                x5fVar.a(null, O0);
                return;
            case 6:
                yka ykaVar = (yka) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= r39Var.d0 - 1) {
                    z2 = false;
                }
                if (ykaVar.c != z || ykaVar.d != z2) {
                    ykaVar.c = z;
                    ykaVar.d = z2;
                    int i11 = ykaVar.b;
                    if (i11 == 0) {
                        ykaVar.setBackground(null);
                        return;
                    } else {
                        ykaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                xfe xfeVar = (xfe) view;
                i8 = ((e) r39Var).currentAccount;
                SharedPreferences sharedPreferences4 = gj7.w1(i8).c4;
                if (i == r39Var.I) {
                    xfeVar.f(ki6.M0(2131747489, null), r39Var.r, true);
                    return;
                } else if (i == r39Var.J) {
                    String p3 = xx7.p(j2, j, false);
                    xfeVar.f(ki6.M0(2131748176, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == r39Var.T) {
                    String i12 = h50.i("stories_", xx7.p(j2, j, false));
                    if (r39Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    xfeVar.f(ki6.M0(2131744197, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View zl5Var;
        wie wieVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                zl5Var = new zl5(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 1:
                zl5Var = new rhe(0, wieVar, context);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 2:
                zl5Var = new jge(context, wieVar);
                break;
            case 3:
                zl5Var = new zfe(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 4:
                zl5Var = new wa9(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 5:
                zl5Var = new x5f(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 6:
                zl5Var = new yka(context, (g59) null);
                break;
            default:
                zl5Var = new xfe(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
        }
        return ss6.i(zl5Var, zl5Var, -1, -2);
    }

    @Override
    public final void y(kg9 kg9Var) {
        int i = kg9Var.f;
        View view = kg9Var.a;
        r39 r39Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            xfe xfeVar = (xfe) view;
                            if (kg9Var.b() == r39Var.J) {
                                xfeVar.e(null, r39Var.r);
                                return;
                            } else if (kg9Var.b() == r39Var.T) {
                                xfeVar.e(null, r39Var.r);
                                return;
                            } else {
                                xfeVar.e(null, true);
                                return;
                            }
                        }
                        ((wa9) view).b(null, r39Var.r);
                        return;
                    }
                    ((zfe) view).a(null, r39Var.r);
                    return;
                }
                ((jge) view).c(null, r39Var.r);
                return;
            }
            rhe rheVar = (rhe) view;
            if (kg9Var.b() == r39Var.b0) {
                rheVar.a(null, true);
                return;
            } else {
                rheVar.a(null, r39Var.r);
                return;
            }
        }
        ((zl5) view).a(null, r39Var.r);
    }
}
