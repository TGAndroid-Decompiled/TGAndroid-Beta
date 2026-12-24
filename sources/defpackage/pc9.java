package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pc9 extends to9 {
    public final Context c;
    public final rc9 d;

    public pc9(rc9 rc9Var, Context context) {
        this.d = rc9Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int b = vp9Var.b();
        rc9 rc9Var = this.d;
        if (b == rc9Var.J) {
            return rc9Var.r;
        }
        if (vp9Var.b() == rc9Var.b0) {
            return true;
        }
        switch (vp9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return rc9Var.r;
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
        rc9 rc9Var = this.d;
        if (i != rc9Var.x && i != rc9Var.P && i != rc9Var.Y && i != rc9Var.U) {
            if (i != rc9Var.K && i != rc9Var.L && i != rc9Var.N && i != rc9Var.M && i != rc9Var.V && i != rc9Var.W && i != rc9Var.b0) {
                if (i != rc9Var.S && i != rc9Var.a0 && i != rc9Var.O && i != rc9Var.X) {
                    if (i == rc9Var.Z) {
                        return 3;
                    }
                    if (i != rc9Var.Q && i != rc9Var.R) {
                        if (i == rc9Var.y) {
                            return 5;
                        }
                        if (i != rc9Var.H && i != rc9Var.c0) {
                            if (i == rc9Var.I || i == rc9Var.J || i == rc9Var.T) {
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        String n0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject N0;
        int i7;
        boolean z;
        int i8;
        rc9 rc9Var = this.d;
        h8c h8cVar = rc9Var.e;
        long j = rc9Var.h;
        long j2 = rc9Var.f;
        int i9 = vp9Var.f;
        View view = vp9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                xr5 xr5Var = (xr5) view;
                if (i == rc9Var.x) {
                    xr5Var.setText(xo6.M0(2131750355, null));
                    return;
                } else if (i == rc9Var.P) {
                    xr5Var.setText(xo6.M0(2131746200, null));
                    return;
                } else if (i == rc9Var.Y) {
                    xr5Var.setText(xo6.M0(2131747466, null));
                    return;
                } else if (i == rc9Var.U) {
                    xr5Var.setText(xo6.M0(2131742721, null));
                    return;
                } else {
                    return;
                }
            case 1:
                b7c b7cVar = (b7c) view;
                String p = h58.p(j2, j, false);
                i2 = ((e) rc9Var).currentAccount;
                SharedPreferences sharedPreferences = pq7.v1(i2).c4;
                if (i == rc9Var.b0) {
                    b7cVar.b(xo6.M0(2131745662, null), false);
                    n9c.X(b7cVar.getTextView(), l8c.k7, h8cVar);
                    return;
                }
                n9c.X(b7cVar.getTextView(), l8c.A6, h8cVar);
                if (i == rc9Var.K) {
                    String string = sharedPreferences.getString(y50.i("sound_", p), xo6.M0(2131744804, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = rc9Var.getMediaDataController().D0.c(j3);
                        if (c == null) {
                            n0 = xo6.M0(2131751602, null);
                        } else {
                            n0 = a68.n0(c, c.file_name_fixed);
                        }
                        string = n0;
                    } else if (string.equals("NoSound")) {
                        string = xo6.M0(2131747717, null);
                    } else if (string.equals("Default")) {
                        string = xo6.M0(2131744804, null);
                    }
                    b7cVar.c(xo6.M0(2131744807, null), string, false, true);
                    return;
                } else if (i == rc9Var.V) {
                    String string2 = sharedPreferences.getString(y50.i("ringtone_", p), xo6.M0(2131751522, null));
                    if (string2.equals("NoSound")) {
                        string2 = xo6.M0(2131747717, null);
                    }
                    b7cVar.c(xo6.M0(2131742683, null), string2, false, false);
                    return;
                } else if (i == rc9Var.L) {
                    int f = yz6.f("vibrate_", p, sharedPreferences, 0);
                    if (f != 0 && f != 4) {
                        if (f == 1) {
                            String M0 = xo6.M0(2131743060, null);
                            String M02 = xo6.M0(2131744919, null);
                            if (rc9Var.M == -1 && rc9Var.N == -1) {
                                z2 = false;
                            }
                            b7cVar.c(M0, M02, false, z2);
                            return;
                        } else if (f == 2) {
                            String M03 = xo6.M0(2131743060, null);
                            String M04 = xo6.M0(2131743058, null);
                            if (rc9Var.M == -1 && rc9Var.N == -1) {
                                z2 = false;
                            }
                            b7cVar.c(M03, M04, false, z2);
                            return;
                        } else if (f == 3) {
                            String M05 = xo6.M0(2131743060, null);
                            String M06 = xo6.M0(2131748359, null);
                            if (rc9Var.M == -1 && rc9Var.N == -1) {
                                z2 = false;
                            }
                            b7cVar.c(M05, M06, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M07 = xo6.M0(2131743060, null);
                    String M08 = xo6.M0(2131743059, null);
                    if (rc9Var.M == -1 && rc9Var.N == -1) {
                        z2 = false;
                    }
                    b7cVar.c(M07, M08, false, z2);
                    return;
                } else if (i == rc9Var.N) {
                    int f2 = yz6.f("priority_", p, sharedPreferences, 3);
                    if (f2 == 0) {
                        b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747445, null), false, false);
                        return;
                    } else if (f2 != 1 && f2 != 2) {
                        if (f2 == 3) {
                            b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747442, null), false, false);
                            return;
                        } else if (f2 == 4) {
                            b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747444, null), false, false);
                            return;
                        } else if (f2 == 5) {
                            b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747443, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747441, null), false, false);
                        return;
                    }
                } else if (i == rc9Var.M) {
                    int f3 = yz6.f("smart_max_count_", p, sharedPreferences, 2);
                    int f4 = yz6.f("smart_delay_", p, sharedPreferences, 180);
                    if (f3 == 0) {
                        String M09 = xo6.M0(2131744824, null);
                        String M010 = xo6.M0(2131744823, null);
                        if (rc9Var.N == -1) {
                            z2 = false;
                        }
                        b7cVar.c(M09, M010, false, z2);
                        return;
                    }
                    String G = xo6.G(f4 / 60, "Minutes", new Object[0]);
                    String M011 = xo6.M0(2131744824, null);
                    String a0 = xo6.a0("SmartNotificationsInfo", null, 2131744822, Integer.valueOf(f3), G);
                    if (rc9Var.N == -1) {
                        z2 = false;
                    }
                    b7cVar.c(M011, a0, false, z2);
                    return;
                } else if (i == rc9Var.W) {
                    int f5 = yz6.f("calls_vibrate_", p, sharedPreferences, 0);
                    if (f5 != 0 && f5 != 4) {
                        if (f5 == 1) {
                            b7cVar.c(xo6.M0(2131743060, null), xo6.M0(2131744919, null), false, true);
                            return;
                        } else if (f5 == 2) {
                            b7cVar.c(xo6.M0(2131743060, null), xo6.M0(2131743058, null), false, true);
                            return;
                        } else if (f5 == 3) {
                            b7cVar.c(xo6.M0(2131743060, null), xo6.M0(2131748359, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    b7cVar.c(xo6.M0(2131743060, null), xo6.M0(2131743059, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                s5c s5cVar = (s5c) view;
                s5cVar.setFixedSize(0);
                if (i == rc9Var.S) {
                    s5cVar.setText(xo6.M0(2131746199, null));
                    return;
                } else if (i == rc9Var.a0) {
                    s5cVar.setText(xo6.M0(2131747464, null));
                    return;
                } else if (i == rc9Var.O) {
                    if (rc9Var.N == -1) {
                        s5cVar.setText("");
                        return;
                    } else {
                        s5cVar.setText(xo6.M0(2131746432, null));
                        return;
                    }
                } else if (i == rc9Var.X) {
                    s5cVar.setText(xo6.M0(2131742686, null));
                    return;
                } else {
                    return;
                }
            case 3:
                i5c i5cVar = (i5c) view;
                String p2 = h58.p(j2, j, false);
                i3 = ((e) rc9Var).currentAccount;
                SharedPreferences sharedPreferences2 = pq7.v1(i3).c4;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = yz6.f("color_", p2, sharedPreferences2, -16776961);
                } else if (km3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (i5c.f[i10] == i4) {
                            i4 = i5c.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                i5cVar.b(i4, xo6.M0(2131747465, null), false);
                return;
            case 4:
                ck9 ck9Var = (ck9) view;
                i5 = ((e) rc9Var).currentAccount;
                SharedPreferences sharedPreferences3 = pq7.v1(i5).c4;
                int f6 = yz6.f("popup_", h58.p(j2, j, false), sharedPreferences3, 0);
                if (f6 == 0) {
                    if (km3.y(j2)) {
                        str = "popupGroup";
                    } else {
                        str = "popupAll";
                    }
                    if (sharedPreferences3.getInt(str, 0) != 0) {
                        f6 = 1;
                    } else {
                        f6 = 2;
                    }
                }
                if (i == rc9Var.Q) {
                    String M012 = xo6.M0(2131746660, null);
                    if (f6 == 1) {
                        z3 = true;
                    }
                    ck9Var.c(M012, z3, true);
                    ck9Var.setTag(1);
                    return;
                } else if (i == rc9Var.R) {
                    String M013 = xo6.M0(2131746661, null);
                    if (f6 != 2) {
                        z2 = false;
                    }
                    ck9Var.c(M013, z2, false);
                    ck9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                dwc dwcVar = (dwc) view;
                if (km3.D(j2)) {
                    i7 = ((e) rc9Var).currentAccount;
                    N0 = pq7.v1(i7).a2(Long.valueOf(j2));
                } else {
                    i6 = ((e) rc9Var).currentAccount;
                    N0 = pq7.v1(i6).N0(Long.valueOf(-j2));
                }
                dwcVar.a(null, N0);
                return;
            case 6:
                qva qvaVar = (qva) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= rc9Var.d0 - 1) {
                    z2 = false;
                }
                if (qvaVar.c != z || qvaVar.d != z2) {
                    qvaVar.c = z;
                    qvaVar.d = z2;
                    int i11 = qvaVar.b;
                    if (i11 == 0) {
                        qvaVar.setBackground(null);
                        return;
                    } else {
                        qvaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                g5c g5cVar = (g5c) view;
                i8 = ((e) rc9Var).currentAccount;
                SharedPreferences sharedPreferences4 = pq7.v1(i8).c4;
                if (i == rc9Var.I) {
                    g5cVar.f(xo6.M0(2131747486, null), rc9Var.r, true);
                    return;
                } else if (i == rc9Var.J) {
                    String p3 = h58.p(j2, j, false);
                    g5cVar.f(xo6.M0(2131748173, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == rc9Var.T) {
                    String i12 = y50.i("stories_", h58.p(j2, j, false));
                    if (rc9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    g5cVar.f(xo6.M0(2131744194, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View xr5Var;
        h8c h8cVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                xr5Var = new xr5(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 1:
                xr5Var = new b7c(0, h8cVar, context);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 2:
                xr5Var = new s5c(context, h8cVar);
                break;
            case 3:
                xr5Var = new i5c(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 4:
                xr5Var = new ck9(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 5:
                xr5Var = new dwc(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 6:
                xr5Var = new qva(context, (dg9) null);
                break;
            default:
                xr5Var = new g5c(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
        }
        return yz6.g(xr5Var, xr5Var, -1, -2);
    }

    @Override
    public final void y(vp9 vp9Var) {
        int i = vp9Var.f;
        View view = vp9Var.a;
        rc9 rc9Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            g5c g5cVar = (g5c) view;
                            if (vp9Var.b() == rc9Var.J) {
                                g5cVar.e(null, rc9Var.r);
                                return;
                            } else if (vp9Var.b() == rc9Var.T) {
                                g5cVar.e(null, rc9Var.r);
                                return;
                            } else {
                                g5cVar.e(null, true);
                                return;
                            }
                        }
                        ((ck9) view).b(null, rc9Var.r);
                        return;
                    }
                    ((i5c) view).a(null, rc9Var.r);
                    return;
                }
                ((s5c) view).c(null, rc9Var.r);
                return;
            }
            b7c b7cVar = (b7c) view;
            if (vp9Var.b() == rc9Var.b0) {
                b7cVar.a(null, true);
                return;
            } else {
                b7cVar.a(null, rc9Var.r);
                return;
            }
        }
        ((xr5) view).a(null, rc9Var.r);
    }
}
