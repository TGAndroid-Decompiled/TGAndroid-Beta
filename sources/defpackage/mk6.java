package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class mk6 extends oi0 {
    public int H;
    public yea I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public dc7 R;
    public rwb S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final ule W;
    public boolean X;
    public TLRPC.TL_messageMediaVenue Y;
    public TLRPC.TL_messageMediaVenue Z;
    public boolean a0;
    public final boolean b0;
    public ek6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    public mk6(Context context, int i, long j, boolean z, ule uleVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = t9f.w0;
        this.Q = -1;
        this.T = new ArrayList();
        this.X = true;
        this.e0 = false;
        this.f0 = false;
        this.b0 = z3;
        this.y = context;
        this.O = i;
        this.P = j;
        this.V = z;
        this.W = uleVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i == 6) {
            if (zk6.f(this.x).h(this.P) == null && this.J == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.K;
        byte b = this.O;
        if (b == 8) {
            if (location != null || (location = this.J) != null) {
                this.U = true;
                Q();
                zk6.d(location, this.e ? 1 : 0, this);
                return;
            }
            return;
        }
        int i = 0;
        if (b == 4) {
            if (location != null || (location = this.J) != null) {
                Location location2 = this.N;
                if (location2 == null || location2.distanceTo(location) > 100.0f) {
                    this.M = null;
                }
                this.U = true;
                Q();
                zk6.d(location, 0, this);
            }
        } else if (location != null) {
            Location location3 = this.N;
            if (location3 == null || location3.distanceTo(location) > 20.0f) {
                this.M = null;
            }
            this.U = true;
            Q();
            if (this.d) {
                i = 2;
            }
            zk6.d(location, i, this);
        }
    }

    public final Object I(int i) {
        byte b = this.O;
        if (b == 4) {
            if (this.M != null) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                tL_messageMediaVenue.address = this.M;
                ?? tLObject = new TLObject();
                tL_messageMediaVenue.geo = tLObject;
                Location location = this.K;
                if (location != null) {
                    tLObject.lat = location.getLatitude();
                    tL_messageMediaVenue.geo._long = this.K.getLongitude();
                    return tL_messageMediaVenue;
                }
                Location location2 = this.J;
                if (location2 != null) {
                    tLObject.lat = location2.getLatitude();
                    tL_messageMediaVenue.geo._long = this.J.getLongitude();
                }
                return tL_messageMediaVenue;
            }
            return null;
        }
        dc7 dc7Var = this.R;
        if (dc7Var != null) {
            if (i == 1) {
                return dc7Var;
            }
            if (i > 4 && i < this.T.size() + 5) {
                return this.T.get(i - 5);
            }
            return null;
        }
        int i2 = 2;
        if (b == 2) {
            yk6 h = zk6.f(this.x).h(this.P);
            if (h != null && h.d != Integer.MAX_VALUE) {
                i2 = 3;
            }
            if (i >= i2) {
                return this.T.get(i - i2);
            }
            return null;
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        boolean z;
        boolean z2 = false;
        this.U = false;
        this.N = location;
        byte b = this.O;
        if (b == 8) {
            this.M = str2;
        } else {
            this.M = str;
        }
        if (b == 7 && this.f0) {
            this.Y = null;
            this.Z = null;
        }
        if (this.Z != null) {
            z = true;
        } else {
            z = false;
        }
        if (b == 7) {
            this.Y = tL_messageMediaVenue;
            this.Z = tL_messageMediaVenue2;
            if (tL_messageMediaVenue2 == null) {
                z2 = true;
            }
            if (z == z2) {
                g(1);
                if (this.Z == null) {
                    s(2);
                    return;
                } else {
                    i(2);
                    return;
                }
            }
            m(1, 2);
            return;
        }
        Q();
    }

    public final void L(Location location) {
        this.K = location;
        H();
        Q();
    }

    public final void M(Location location) {
        boolean z;
        int i;
        if (this.J == null) {
            z = true;
        } else {
            z = false;
        }
        this.J = location;
        if (this.K == null) {
            H();
        }
        if (z && (i = this.Q) > 0) {
            g(i);
        }
        if (this.R != null) {
            h(1, new Object());
            if (!this.T.isEmpty()) {
                n(2, this.T.size(), new Object());
            }
        } else if (this.O != 2) {
            Q();
        } else if (!this.T.isEmpty()) {
            n(2, this.T.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.T = new ArrayList(arrayList);
        long e = t9f.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((gk6) this.T.get(i)).a == e || ((gk6) this.T.get(i)).b.out) {
                this.T.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.e0 == z && this.f0 == z2) {
            return;
        }
        this.e0 = z;
        this.f0 = z2;
        if (z2) {
            this.Y = null;
            this.Z = null;
        }
        f();
    }

    public final void P(int i) {
        this.H = i;
        FrameLayout frameLayout = this.g0;
        if (frameLayout != null) {
            oh9 oh9Var = (oh9) frameLayout.getLayoutParams();
            if (oh9Var == null) {
                oh9Var = new oh9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) oh9Var).height = this.H;
            }
            this.g0.setLayoutParams(oh9Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(yea yeaVar) {
        String M0;
        if (yeaVar != null) {
            byte b = this.O;
            if (b == 8) {
                if (!TextUtils.isEmpty(this.L)) {
                    M0 = this.L;
                } else if (!TextUtils.isEmpty(this.M)) {
                    M0 = this.M;
                } else if (this.U) {
                    M0 = fj6.M0(2131748415, null);
                } else {
                    M0 = fj6.M0(2131743292, null);
                }
                yeaVar.b(fj6.M0(2131745034, null), M0);
                yeaVar.setHasLocation(true);
                return;
            }
            String str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    yeaVar.b(fj6.M0(2131745134, null), fj6.a0(null, null, 2131754688, fj6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    yeaVar.setHasLocation(true);
                    return;
                }
                String M02 = fj6.M0(2131745134, null);
                if (!this.e0) {
                    str = fj6.M0(2131748415, null);
                }
                yeaVar.b(M02, str);
                yeaVar.setHasLocation(!this.e0);
                return;
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (!TextUtils.isEmpty(this.M)) {
                str = this.M;
            } else {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = fj6.M0(2131748415, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = fj6.M0(2131748415, null);
                    }
                }
            }
            if (this.a0) {
                yeaVar.b(fj6.M0(2131753890, null), str);
            } else if (b == 4) {
                yeaVar.b(fj6.M0(2131752135, null), str);
            } else {
                yeaVar.b(fj6.M0(2131745113, null), str);
            }
            yeaVar.setHasLocation(true);
        }
    }

    @Override
    public final int b() {
        int i = 2;
        byte b = this.O;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.V;
            int i2 = 0;
            if (b == 7) {
                if (this.Z != null) {
                    i2 = 1;
                }
                i = i2 + 2 + (z ? 1 : 0);
            } else if (this.R != null) {
                if (this.T.isEmpty()) {
                    if (!this.b0) {
                        i2 = 1;
                    }
                } else {
                    i2 = this.T.size() + 3;
                }
                i = 2 + i2;
            } else if (b == 2) {
                yk6 h = zk6.f(this.x).h(this.P);
                int size = this.T.size() + 2;
                if (h != null && h.d != Integer.MAX_VALUE) {
                    i2 = 1;
                }
                i = size + i2;
            } else {
                if (b == 1) {
                    i = 3;
                }
                i += z ? 1 : 0;
            }
        }
        if (this.c0 != null && this.d0) {
            return i + 1;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        yk6 h;
        if (i == b() - 1 && this.c0 != null && this.d0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.O;
        if (b != 6) {
            if (this.V && i == b() - 1) {
                return 11;
            }
            if (b != 5) {
                if (b != 4) {
                    if (b != 2 && b != 1) {
                        h = null;
                    } else {
                        h = zk6.f(this.x).h(this.P);
                    }
                    if (this.R != null) {
                        if (this.T.isEmpty()) {
                            if (i == 2) {
                                return 9;
                            }
                            return 8;
                        } else if (i == 2) {
                            return 10;
                        } else {
                            if (i == 3) {
                                return 2;
                            }
                            if (i == 4) {
                                this.Q = i;
                                return 6;
                            }
                            return 8;
                        }
                    } else if (b == 2) {
                        if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                            if (i == 1) {
                                if (h == null || h.d != Integer.MAX_VALUE) {
                                    this.Q = i;
                                    return 6;
                                }
                            } else {
                                return 8;
                            }
                        }
                        return 7;
                    } else if (b == 1 && i == 2) {
                        if (h != null) {
                            this.Q = -1;
                            return 7;
                        }
                        this.Q = i;
                        return 6;
                    } else if (b == 7) {
                        return 12;
                    }
                }
                return 1;
            }
            return 8;
        }
        return 8;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        long j;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            if (i2 != 8) {
                                if (i2 == 12) {
                                    pk6 pk6Var = (pk6) view;
                                    if (this.f0) {
                                        if (i != 1 || this.Z == null) {
                                            z2 = false;
                                        }
                                        pk6Var.a(null, 2, z2, false);
                                        return;
                                    } else if (i == 1) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = this.Y;
                                        if (this.Z == null) {
                                            z2 = false;
                                        }
                                        pk6Var.a(tL_messageMediaVenue, 2, z2, this.X);
                                        return;
                                    } else {
                                        pk6Var.a(this.Z, 2, false, this.X);
                                        return;
                                    }
                                }
                                return;
                            }
                            hta htaVar = (hta) view;
                            if (this.O == 6) {
                                htaVar.b(this.R, this.J, this.e0);
                                return;
                            }
                            rwb rwbVar = this.S;
                            long j2 = this.P;
                            if (rwbVar != null) {
                                TextView textView = htaVar.f;
                                Location location = htaVar.y;
                                cg0 cg0Var = htaVar.c;
                                htaVar.I = t9f.w0;
                                String str = rwbVar.address;
                                htaVar.n = null;
                                boolean D = gj3.D(j2);
                                int i4 = htaVar.I;
                                String str2 = "";
                                if (D) {
                                    k2d b2 = mk7.w1(i4).b2(Long.valueOf(j2));
                                    if (b2 != null) {
                                        htaVar.n = new sd0(0, b2);
                                        str2 = faf.r(b2);
                                        cg0Var.g(b2, htaVar.n);
                                    }
                                } else {
                                    bxb O0 = mk7.w1(i4).O0(Long.valueOf(-j2));
                                    if (O0 != null) {
                                        sd0 sd0Var = new sd0(O0);
                                        htaVar.n = sd0Var;
                                        str2 = O0.title;
                                        cg0Var.g(O0, sd0Var);
                                    }
                                }
                                htaVar.d.l(str2, false);
                                location.setLatitude(rwbVar.geo_point.lat);
                                location.setLongitude(rwbVar.geo_point._long);
                                htaVar.h = true;
                                textView.setSingleLine(true);
                                textView.setText(str);
                                return;
                            }
                            dc7 dc7Var = this.R;
                            if (dc7Var != null) {
                                if (i == 1) {
                                    htaVar.b(dc7Var, this.J, this.e0);
                                    return;
                                }
                                i3 = 5;
                            }
                            int i5 = i - i3;
                            yk6 h = zk6.f(this.x).h(j2);
                            if (h != null && h.d != Integer.MAX_VALUE) {
                                i5--;
                            }
                            if (i5 >= 0 && i5 < this.T.size()) {
                                gk6 gk6Var = (gk6) this.T.get(i5);
                                Location location2 = this.J;
                                cg0 cg0Var2 = htaVar.c;
                                bwa bwaVar = htaVar.d;
                                Location location3 = htaVar.y;
                                htaVar.x = gk6Var;
                                boolean D2 = gj3.D(gk6Var.a);
                                int i6 = htaVar.I;
                                if (D2) {
                                    k2d b22 = mk7.w1(i6).b2(Long.valueOf(gk6Var.a));
                                    if (b22 != null) {
                                        htaVar.n.p(b22);
                                        bwaVar.l(jx2.m(0, b22.first_name, b22.last_name), false);
                                        cg0Var2.g(b22, htaVar.n);
                                    }
                                } else {
                                    bxb O02 = mk7.w1(i6).O0(Long.valueOf(-gk6Var.a));
                                    if (O02 != null) {
                                        htaVar.n.o(O02);
                                        bwaVar.l(O02.title, false);
                                        cg0Var2.g(O02, htaVar.n);
                                    }
                                }
                                pq5 a = gk6Var.e.a();
                                location3.setLatitude(a.a);
                                location3.setLongitude(a.b);
                                TLRPC.Message message = gk6Var.b;
                                int i7 = message.edit_date;
                                if (i7 != 0) {
                                    j = i7;
                                } else {
                                    j = message.date;
                                }
                                String D3 = fj6.D(j);
                                TextView textView2 = htaVar.f;
                                if (location2 != null) {
                                    textView2.setText(D3 + " - " + fj6.y(location3.distanceTo(location2), 0, null));
                                    return;
                                }
                                textView2.setText(D3);
                                return;
                            }
                            return;
                        }
                        yea yeaVar = (yea) view;
                        if (this.J == null) {
                            z2 = false;
                        }
                        yeaVar.setHasLocation(z2);
                        return;
                    }
                    yea yeaVar2 = (yea) view;
                    if (this.J != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yeaVar2.setHasLocation(z);
                    int i8 = i + 1;
                    if (i8 >= b() || d(i8) != 7) {
                        z2 = false;
                    }
                    yeaVar2.y = z2;
                    yeaVar2.invalidate();
                    return;
                }
                ((bm5) view).setText(fj6.M0(2131748473, null));
                return;
            }
            yea yeaVar3 = (yea) view;
            yea yeaVar4 = this.I;
            if (yeaVar4 == null || !yeaVar4.isAttachedToWindow()) {
                this.I = yeaVar3;
            }
            R(yeaVar3);
            return;
        }
        oh9 oh9Var = (oh9) view.getLayoutParams();
        if (oh9Var == null) {
            oh9Var = new oh9(-1, this.H);
        } else {
            ((ViewGroup.MarginLayoutParams) oh9Var).height = this.H;
        }
        view.setLayoutParams(oh9Var);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        al6 al6Var;
        Context context = this.y;
        if (i != 0) {
            ule uleVar = this.W;
            if (i != 1) {
                if (i != 2) {
                    long j = this.P;
                    switch (i) {
                        case 6:
                            yea yeaVar = new yea(uleVar, context, true, false);
                            yeaVar.setDialogId(j);
                            view = yeaVar;
                            break;
                        case 7:
                            yea yeaVar2 = new yea(uleVar, context, true, true);
                            yeaVar2.setDialogId(j);
                            view = yeaVar2;
                            break;
                        case 8:
                            byte b = this.O;
                            if (b != 4 && b != 5 && b != 3) {
                                i2 = 54;
                            } else {
                                i2 = 16;
                            }
                            al6Var = new hta(i2, uleVar, context, true);
                            view = al6Var;
                            break;
                        case 9:
                            al6 al6Var2 = new al6(context, uleVar);
                            al6Var2.setOnButtonClick(new t35(this, (byte) 26));
                            al6Var = al6Var2;
                            view = al6Var;
                            break;
                        case 10:
                            View tmaVar = new tma(context, (y69) null);
                            new wo2(new ColorDrawable(yle.u0(yle.U6, uleVar)), yle.Y0(context, 2131231239, yle.V6)).x = true;
                            view = tmaVar;
                            break;
                        case 11:
                            View view2 = new View(context);
                            view2.setTag(-33024);
                            view = view2;
                            break;
                        case 12:
                            pk6 pk6Var = new pk6(context, uleVar);
                            pk6Var.setAllowTextAnimation(true);
                            view = pk6Var;
                            break;
                        case 13:
                            view = this.c0;
                            break;
                        default:
                            view = new View(context);
                            break;
                    }
                } else {
                    view = new bm5(context, uleVar);
                }
            } else {
                view = new yea(uleVar, context, false, false);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new oh9(-1, this.H));
            view = frameLayout;
        }
        return new ci9(view);
    }

    @Override
    public final void y(ci9 ci9Var) {
        if (ci9Var.f == 1) {
            this.I = (yea) ci9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
