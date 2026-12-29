package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class h59 extends bh9 {
    public final Context c;
    public final j59 d;

    public h59(j59 j59Var, Context context) {
        this.d = j59Var;
        this.c = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int b = ci9Var.b();
        j59 j59Var = this.d;
        if (b == j59Var.J) {
            return j59Var.r;
        }
        if (ci9Var.b() == j59Var.b0) {
            return true;
        }
        switch (ci9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return j59Var.r;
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
        j59 j59Var = this.d;
        if (i != j59Var.x && i != j59Var.P && i != j59Var.Y && i != j59Var.U) {
            if (i != j59Var.K && i != j59Var.L && i != j59Var.N && i != j59Var.M && i != j59Var.V && i != j59Var.W && i != j59Var.b0) {
                if (i != j59Var.S && i != j59Var.a0 && i != j59Var.O && i != j59Var.X) {
                    if (i == j59Var.Z) {
                        return 3;
                    }
                    if (i != j59Var.Q && i != j59Var.R) {
                        if (i == j59Var.y) {
                            return 5;
                        }
                        if (i != j59Var.H && i != j59Var.c0) {
                            if (i == j59Var.I || i == j59Var.J || i == j59Var.T) {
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
    public final void t(ci9 ci9Var, int i) {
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
        j59 j59Var = this.d;
        ule uleVar = j59Var.e;
        long j = j59Var.h;
        long j2 = j59Var.f;
        int i9 = ci9Var.f;
        View view = ci9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                bm5 bm5Var = (bm5) view;
                if (i == j59Var.x) {
                    bm5Var.setText(fj6.M0(2131750354, null));
                    return;
                } else if (i == j59Var.P) {
                    bm5Var.setText(fj6.M0(2131746170, null));
                    return;
                } else if (i == j59Var.Y) {
                    bm5Var.setText(fj6.M0(2131747436, null));
                    return;
                } else if (i == j59Var.U) {
                    bm5Var.setText(fj6.M0(2131742689, null));
                    return;
                } else {
                    return;
                }
            case 1:
                nke nkeVar = (nke) view;
                String p = dz7.p(j2, j, false);
                i2 = ((e) j59Var).currentAccount;
                SharedPreferences sharedPreferences = mk7.w1(i2).c4;
                if (i == j59Var.b0) {
                    nkeVar.b(fj6.M0(2131745632, null), false);
                    ane.X(nkeVar.getTextView(), yle.k7, uleVar);
                    return;
                }
                ane.X(nkeVar.getTextView(), yle.A6, uleVar);
                if (i == j59Var.K) {
                    String string = sharedPreferences.getString(h50.i("sound_", p), fj6.M0(2131744774, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = j59Var.getMediaDataController().D0.c(j3);
                        if (c == null) {
                            o0 = fj6.M0(2131751602, null);
                        } else {
                            o0 = vz7.o0(c, c.file_name_fixed);
                        }
                        string = o0;
                    } else if (string.equals("NoSound")) {
                        string = fj6.M0(2131747687, null);
                    } else if (string.equals("Default")) {
                        string = fj6.M0(2131744774, null);
                    }
                    nkeVar.c(fj6.M0(2131744777, null), string, false, true);
                    return;
                } else if (i == j59Var.V) {
                    String string2 = sharedPreferences.getString(h50.i("ringtone_", p), fj6.M0(2131751522, null));
                    if (string2.equals("NoSound")) {
                        string2 = fj6.M0(2131747687, null);
                    }
                    nkeVar.c(fj6.M0(2131742651, null), string2, false, false);
                    return;
                } else if (i == j59Var.L) {
                    int h = zt6.h("vibrate_", p, sharedPreferences, 0);
                    if (h != 0 && h != 4) {
                        if (h == 1) {
                            String M0 = fj6.M0(2131743029, null);
                            String M02 = fj6.M0(2131744889, null);
                            if (j59Var.M == -1 && j59Var.N == -1) {
                                z2 = false;
                            }
                            nkeVar.c(M0, M02, false, z2);
                            return;
                        } else if (h == 2) {
                            String M03 = fj6.M0(2131743029, null);
                            String M04 = fj6.M0(2131743027, null);
                            if (j59Var.M == -1 && j59Var.N == -1) {
                                z2 = false;
                            }
                            nkeVar.c(M03, M04, false, z2);
                            return;
                        } else if (h == 3) {
                            String M05 = fj6.M0(2131743029, null);
                            String M06 = fj6.M0(2131748329, null);
                            if (j59Var.M == -1 && j59Var.N == -1) {
                                z2 = false;
                            }
                            nkeVar.c(M05, M06, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M07 = fj6.M0(2131743029, null);
                    String M08 = fj6.M0(2131743028, null);
                    if (j59Var.M == -1 && j59Var.N == -1) {
                        z2 = false;
                    }
                    nkeVar.c(M07, M08, false, z2);
                    return;
                } else if (i == j59Var.N) {
                    int h2 = zt6.h("priority_", p, sharedPreferences, 3);
                    if (h2 == 0) {
                        nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747415, null), false, false);
                        return;
                    } else if (h2 != 1 && h2 != 2) {
                        if (h2 == 3) {
                            nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747412, null), false, false);
                            return;
                        } else if (h2 == 4) {
                            nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747414, null), false, false);
                            return;
                        } else if (h2 == 5) {
                            nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747413, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747411, null), false, false);
                        return;
                    }
                } else if (i == j59Var.M) {
                    int h3 = zt6.h("smart_max_count_", p, sharedPreferences, 2);
                    int h4 = zt6.h("smart_delay_", p, sharedPreferences, 180);
                    if (h3 == 0) {
                        String M09 = fj6.M0(2131744794, null);
                        String M010 = fj6.M0(2131744793, null);
                        if (j59Var.N == -1) {
                            z2 = false;
                        }
                        nkeVar.c(M09, M010, false, z2);
                        return;
                    }
                    String G = fj6.G(h4 / 60, "Minutes", new Object[0]);
                    String M011 = fj6.M0(2131744794, null);
                    String a0 = fj6.a0("SmartNotificationsInfo", null, 2131744792, Integer.valueOf(h3), G);
                    if (j59Var.N == -1) {
                        z2 = false;
                    }
                    nkeVar.c(M011, a0, false, z2);
                    return;
                } else if (i == j59Var.W) {
                    int h5 = zt6.h("calls_vibrate_", p, sharedPreferences, 0);
                    if (h5 != 0 && h5 != 4) {
                        if (h5 == 1) {
                            nkeVar.c(fj6.M0(2131743029, null), fj6.M0(2131744889, null), false, true);
                            return;
                        } else if (h5 == 2) {
                            nkeVar.c(fj6.M0(2131743029, null), fj6.M0(2131743027, null), false, true);
                            return;
                        } else if (h5 == 3) {
                            nkeVar.c(fj6.M0(2131743029, null), fj6.M0(2131748329, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    nkeVar.c(fj6.M0(2131743029, null), fj6.M0(2131743028, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                fje fjeVar = (fje) view;
                fjeVar.setFixedSize(0);
                if (i == j59Var.S) {
                    fjeVar.setText(fj6.M0(2131746169, null));
                    return;
                } else if (i == j59Var.a0) {
                    fjeVar.setText(fj6.M0(2131747434, null));
                    return;
                } else if (i == j59Var.O) {
                    if (j59Var.N == -1) {
                        fjeVar.setText("");
                        return;
                    } else {
                        fjeVar.setText(fj6.M0(2131746402, null));
                        return;
                    }
                } else if (i == j59Var.X) {
                    fjeVar.setText(fj6.M0(2131742654, null));
                    return;
                } else {
                    return;
                }
            case 3:
                vie vieVar = (vie) view;
                String p2 = dz7.p(j2, j, false);
                i3 = ((e) j59Var).currentAccount;
                SharedPreferences sharedPreferences2 = mk7.w1(i3).c4;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = zt6.h("color_", p2, sharedPreferences2, -16776961);
                } else if (gj3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (vie.f[i10] == i4) {
                            i4 = vie.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                vieVar.b(i4, fj6.M0(2131747435, null), false);
                return;
            case 4:
                pc9 pc9Var = (pc9) view;
                i5 = ((e) j59Var).currentAccount;
                SharedPreferences sharedPreferences3 = mk7.w1(i5).c4;
                int h6 = zt6.h("popup_", dz7.p(j2, j, false), sharedPreferences3, 0);
                if (h6 == 0) {
                    if (gj3.y(j2)) {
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
                if (i == j59Var.Q) {
                    String M012 = fj6.M0(2131746630, null);
                    if (h6 == 1) {
                        z3 = true;
                    }
                    pc9Var.c(M012, z3, true);
                    pc9Var.setTag(1);
                    return;
                } else if (i == j59Var.R) {
                    String M013 = fj6.M0(2131746631, null);
                    if (h6 != 2) {
                        z2 = false;
                    }
                    pc9Var.c(M013, z2, false);
                    pc9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                p9f p9fVar = (p9f) view;
                if (gj3.D(j2)) {
                    i7 = ((e) j59Var).currentAccount;
                    O0 = mk7.w1(i7).b2(Long.valueOf(j2));
                } else {
                    i6 = ((e) j59Var).currentAccount;
                    O0 = mk7.w1(i6).O0(Long.valueOf(-j2));
                }
                p9fVar.a(null, O0);
                return;
            case 6:
                tma tmaVar = (tma) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= j59Var.d0 - 1) {
                    z2 = false;
                }
                if (tmaVar.c != z || tmaVar.d != z2) {
                    tmaVar.c = z;
                    tmaVar.d = z2;
                    int i11 = tmaVar.b;
                    if (i11 == 0) {
                        tmaVar.setBackground(null);
                        return;
                    } else {
                        tmaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                tie tieVar = (tie) view;
                i8 = ((e) j59Var).currentAccount;
                SharedPreferences sharedPreferences4 = mk7.w1(i8).c4;
                if (i == j59Var.I) {
                    tieVar.f(fj6.M0(2131747456, null), j59Var.r, true);
                    return;
                } else if (i == j59Var.J) {
                    String p3 = dz7.p(j2, j, false);
                    tieVar.f(fj6.M0(2131748143, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == j59Var.T) {
                    String i12 = h50.i("stories_", dz7.p(j2, j, false));
                    if (j59Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    tieVar.f(fj6.M0(2131744164, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View bm5Var;
        ule uleVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                bm5Var = new bm5(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 1:
                bm5Var = new nke(0, uleVar, context);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 2:
                bm5Var = new fje(context, uleVar);
                break;
            case 3:
                bm5Var = new vie(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 4:
                bm5Var = new pc9(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 5:
                bm5Var = new p9f(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 6:
                bm5Var = new tma(context, (y69) null);
                break;
            default:
                bm5Var = new tie(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
        }
        return zt6.i(bm5Var, bm5Var, -1, -2);
    }

    @Override
    public final void y(ci9 ci9Var) {
        int i = ci9Var.f;
        View view = ci9Var.a;
        j59 j59Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            tie tieVar = (tie) view;
                            if (ci9Var.b() == j59Var.J) {
                                tieVar.e(null, j59Var.r);
                                return;
                            } else if (ci9Var.b() == j59Var.T) {
                                tieVar.e(null, j59Var.r);
                                return;
                            } else {
                                tieVar.e(null, true);
                                return;
                            }
                        }
                        ((pc9) view).b(null, j59Var.r);
                        return;
                    }
                    ((vie) view).a(null, j59Var.r);
                    return;
                }
                ((fje) view).c(null, j59Var.r);
                return;
            }
            nke nkeVar = (nke) view;
            if (ci9Var.b() == j59Var.b0) {
                nkeVar.a(null, true);
                return;
            } else {
                nkeVar.a(null, j59Var.r);
                return;
            }
        }
        ((bm5) view).a(null, j59Var.r);
    }
}
