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
import org.telegram.tgnet.TLRPC;
public class ri6 extends xh0 {
    public int E;
    public zca F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public pa7 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final iwb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public ji6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    public ri6(Context context, int i, long j, boolean z, iwb iwbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = njc.t0;
        this.N = -1;
        this.Q = new ArrayList();
        this.U = true;
        this.b0 = false;
        this.c0 = false;
        this.Y = z3;
        this.y = context;
        this.L = i;
        this.M = j;
        this.S = z;
        this.T = iwbVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i == 6) {
            if (ej6.f(this.x).h(this.M) == null && this.G == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.H;
        byte b = this.L;
        if (b == 8) {
            if (location != null || (location = this.G) != null) {
                this.R = true;
                Q();
                ej6.d(location, this.e ? 1 : 0, this);
                return;
            }
            return;
        }
        int i = 0;
        if (b == 4) {
            if (location != null || (location = this.G) != null) {
                Location location2 = this.K;
                if (location2 == null || location2.distanceTo(location) > 100.0f) {
                    this.J = null;
                }
                this.R = true;
                Q();
                ej6.d(location, 0, this);
            }
        } else if (location != null) {
            Location location3 = this.K;
            if (location3 == null || location3.distanceTo(location) > 20.0f) {
                this.J = null;
            }
            this.R = true;
            Q();
            if (this.d) {
                i = 2;
            }
            ej6.d(location, i, this);
        }
    }

    public final Object I(int i) {
        byte b = this.L;
        if (b == 4) {
            if (this.J != null) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                tL_messageMediaVenue.address = this.J;
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaVenue.geo = tL_geoPoint;
                Location location = this.H;
                if (location != null) {
                    tL_geoPoint.lat = location.getLatitude();
                    tL_messageMediaVenue.geo._long = this.H.getLongitude();
                    return tL_messageMediaVenue;
                }
                Location location2 = this.G;
                if (location2 != null) {
                    tL_geoPoint.lat = location2.getLatitude();
                    tL_messageMediaVenue.geo._long = this.G.getLongitude();
                }
                return tL_messageMediaVenue;
            }
            return null;
        }
        pa7 pa7Var = this.O;
        if (pa7Var != null) {
            if (i == 1) {
                return pa7Var;
            }
            if (i > 4 && i < this.Q.size() + 5) {
                return this.Q.get(i - 5);
            }
            return null;
        }
        int i2 = 2;
        if (b == 2) {
            dj6 h = ej6.f(this.x).h(this.M);
            if (h != null && h.d != Integer.MAX_VALUE) {
                i2 = 3;
            }
            if (i >= i2) {
                return this.Q.get(i - i2);
            }
            return null;
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        boolean z;
        boolean z2 = false;
        this.R = false;
        this.K = location;
        byte b = this.L;
        if (b == 8) {
            this.J = str2;
        } else {
            this.J = str;
        }
        if (b == 7 && this.c0) {
            this.V = null;
            this.W = null;
        }
        if (this.W != null) {
            z = true;
        } else {
            z = false;
        }
        if (b == 7) {
            this.V = tL_messageMediaVenue;
            this.W = tL_messageMediaVenue2;
            if (tL_messageMediaVenue2 == null) {
                z2 = true;
            }
            if (z == z2) {
                g(1);
                if (this.W == null) {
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
        this.H = location;
        H();
        Q();
    }

    public final void M(Location location) {
        boolean z;
        int i;
        if (this.G == null) {
            z = true;
        } else {
            z = false;
        }
        this.G = location;
        if (this.H == null) {
            H();
        }
        if (z && (i = this.N) > 0) {
            g(i);
        }
        if (this.O != null) {
            h(1, new Object());
            if (!this.Q.isEmpty()) {
                n(2, this.Q.size(), new Object());
            }
        } else if (this.L != 2) {
            Q();
        } else if (!this.Q.isEmpty()) {
            n(2, this.Q.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.Q = new ArrayList(arrayList);
        long e = njc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((li6) this.Q.get(i)).a == e || ((li6) this.Q.get(i)).b.out) {
                this.Q.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.b0 == z && this.c0 == z2) {
            return;
        }
        this.b0 = z;
        this.c0 = z2;
        if (z2) {
            this.V = null;
            this.W = null;
        }
        f();
    }

    public final void P(int i) {
        this.E = i;
        FrameLayout frameLayout = this.d0;
        if (frameLayout != null) {
            uf9 uf9Var = (uf9) frameLayout.getLayoutParams();
            if (uf9Var == null) {
                uf9Var = new uf9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) uf9Var).height = this.E;
            }
            this.d0.setLayoutParams(uf9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(zca zcaVar) {
        String M0;
        if (zcaVar != null) {
            byte b = this.L;
            if (b == 8) {
                if (!TextUtils.isEmpty(this.I)) {
                    M0 = this.I;
                } else if (!TextUtils.isEmpty(this.J)) {
                    M0 = this.J;
                } else if (this.R) {
                    M0 = kh6.M0(2131748514, null);
                } else {
                    M0 = kh6.M0(2131743465, null);
                }
                zcaVar.b(kh6.M0(2131745175, null), M0);
                zcaVar.setHasLocation(true);
                return;
            }
            String str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    zcaVar.b(kh6.M0(2131745275, null), kh6.a0(null, null, 2131754688, kh6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    zcaVar.setHasLocation(true);
                    return;
                }
                String M02 = kh6.M0(2131745275, null);
                if (!this.b0) {
                    str = kh6.M0(2131748514, null);
                }
                zcaVar.b(M02, str);
                zcaVar.setHasLocation(!this.b0);
                return;
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (!TextUtils.isEmpty(this.J)) {
                str = this.J;
            } else {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = kh6.M0(2131748514, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = kh6.M0(2131748514, null);
                    }
                }
            }
            if (this.X) {
                zcaVar.b(kh6.M0(2131753922, null), str);
            } else if (b == 4) {
                zcaVar.b(kh6.M0(2131752169, null), str);
            } else {
                zcaVar.b(kh6.M0(2131745254, null), str);
            }
            zcaVar.setHasLocation(true);
        }
    }

    @Override
    public final int b() {
        int i = 2;
        byte b = this.L;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.S;
            int i2 = 0;
            if (b == 7) {
                if (this.W != null) {
                    i2 = 1;
                }
                i = i2 + 2 + (z ? 1 : 0);
            } else if (this.O != null) {
                if (this.Q.isEmpty()) {
                    if (!this.Y) {
                        i2 = 1;
                    }
                } else {
                    i2 = this.Q.size() + 3;
                }
                i = 2 + i2;
            } else if (b == 2) {
                dj6 h = ej6.f(this.x).h(this.M);
                int size = this.Q.size() + 2;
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
        if (this.Z != null && this.a0) {
            return i + 1;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        dj6 h;
        if (i == b() - 1 && this.Z != null && this.a0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.L;
        if (b != 6) {
            if (this.S && i == b() - 1) {
                return 11;
            }
            if (b != 5) {
                if (b != 4) {
                    if (b != 2 && b != 1) {
                        h = null;
                    } else {
                        h = ej6.f(this.x).h(this.M);
                    }
                    if (this.O != null) {
                        if (this.Q.isEmpty()) {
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
                                this.N = i;
                                return 6;
                            }
                            return 8;
                        }
                    } else if (b == 2) {
                        if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                            if (i == 1) {
                                if (h == null || h.d != Integer.MAX_VALUE) {
                                    this.N = i;
                                    return 6;
                                }
                            } else {
                                return 8;
                            }
                        }
                        return 7;
                    } else if (b == 1 && i == 2) {
                        if (h != null) {
                            this.N = -1;
                            return 7;
                        }
                        this.N = i;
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
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        long j;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            if (i2 != 8) {
                                if (i2 == 12) {
                                    ui6 ui6Var = (ui6) view;
                                    if (this.c0) {
                                        if (i != 1 || this.W == null) {
                                            z2 = false;
                                        }
                                        ui6Var.a(null, 2, z2, false);
                                        return;
                                    } else if (i == 1) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = this.V;
                                        if (this.W == null) {
                                            z2 = false;
                                        }
                                        ui6Var.a(tL_messageMediaVenue, 2, z2, this.U);
                                        return;
                                    } else {
                                        ui6Var.a(this.W, 2, false, this.U);
                                        return;
                                    }
                                }
                                return;
                            }
                            gsa gsaVar = (gsa) view;
                            if (this.L == 6) {
                                gsaVar.b(this.O, this.G, this.b0);
                                return;
                            }
                            TLRPC.TL_channelLocation tL_channelLocation = this.P;
                            long j2 = this.M;
                            if (tL_channelLocation != null) {
                                TextView textView = gsaVar.f;
                                Location location = gsaVar.y;
                                lf0 lf0Var = gsaVar.c;
                                gsaVar.F = njc.t0;
                                String str = tL_channelLocation.address;
                                gsaVar.n = null;
                                boolean D = gi3.D(j2);
                                int i4 = gsaVar.F;
                                String str2 = "";
                                if (D) {
                                    TLRPC.User X1 = xi7.s1(i4).X1(Long.valueOf(j2));
                                    if (X1 != null) {
                                        gsaVar.n = new zc0(0, X1);
                                        str2 = bkc.r(X1);
                                        lf0Var.g(X1, gsaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat M0 = xi7.s1(i4).M0(Long.valueOf(-j2));
                                    if (M0 != null) {
                                        zc0 zc0Var = new zc0(M0);
                                        gsaVar.n = zc0Var;
                                        str2 = M0.title;
                                        lf0Var.g(M0, zc0Var);
                                    }
                                }
                                gsaVar.d.l(str2, false);
                                location.setLatitude(tL_channelLocation.geo_point.lat);
                                location.setLongitude(tL_channelLocation.geo_point._long);
                                gsaVar.h = true;
                                textView.setSingleLine(true);
                                textView.setText(str);
                                return;
                            }
                            pa7 pa7Var = this.O;
                            if (pa7Var != null) {
                                if (i == 1) {
                                    gsaVar.b(pa7Var, this.G, this.b0);
                                    return;
                                }
                                i3 = 5;
                            }
                            int i5 = i - i3;
                            dj6 h = ej6.f(this.x).h(j2);
                            if (h != null && h.d != Integer.MAX_VALUE) {
                                i5--;
                            }
                            if (i5 >= 0 && i5 < this.Q.size()) {
                                li6 li6Var = (li6) this.Q.get(i5);
                                Location location2 = this.G;
                                lf0 lf0Var2 = gsaVar.c;
                                qua quaVar = gsaVar.d;
                                Location location3 = gsaVar.y;
                                gsaVar.x = li6Var;
                                boolean D2 = gi3.D(li6Var.a);
                                int i6 = gsaVar.F;
                                if (D2) {
                                    TLRPC.User X12 = xi7.s1(i6).X1(Long.valueOf(li6Var.a));
                                    if (X12 != null) {
                                        gsaVar.n.q(X12);
                                        quaVar.l(sx2.m(0, X12.first_name, X12.last_name), false);
                                        lf0Var2.g(X12, gsaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat M02 = xi7.s1(i6).M0(Long.valueOf(-li6Var.a));
                                    if (M02 != null) {
                                        gsaVar.n.p(M02);
                                        quaVar.l(M02.title, false);
                                        lf0Var2.g(M02, gsaVar.n);
                                    }
                                }
                                np5 a = li6Var.e.a();
                                location3.setLatitude(a.a);
                                location3.setLongitude(a.b);
                                TLRPC.Message message = li6Var.b;
                                int i7 = message.edit_date;
                                if (i7 != 0) {
                                    j = i7;
                                } else {
                                    j = message.date;
                                }
                                String D3 = kh6.D(j);
                                TextView textView2 = gsaVar.f;
                                if (location2 != null) {
                                    textView2.setText(D3 + " - " + kh6.y(location3.distanceTo(location2), 0, null));
                                    return;
                                }
                                textView2.setText(D3);
                                return;
                            }
                            return;
                        }
                        zca zcaVar = (zca) view;
                        if (this.G == null) {
                            z2 = false;
                        }
                        zcaVar.setHasLocation(z2);
                        return;
                    }
                    zca zcaVar2 = (zca) view;
                    if (this.G != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zcaVar2.setHasLocation(z);
                    int i8 = i + 1;
                    if (i8 >= b() || d(i8) != 7) {
                        z2 = false;
                    }
                    zcaVar2.y = z2;
                    zcaVar2.invalidate();
                    return;
                }
                ((zk5) view).setText(kh6.M0(2131748572, null));
                return;
            }
            zca zcaVar3 = (zca) view;
            zca zcaVar4 = this.F;
            if (zcaVar4 == null || !zcaVar4.isAttachedToWindow()) {
                this.F = zcaVar3;
            }
            R(zcaVar3);
            return;
        }
        uf9 uf9Var = (uf9) view.getLayoutParams();
        if (uf9Var == null) {
            uf9Var = new uf9(-1, this.E);
        } else {
            ((ViewGroup.MarginLayoutParams) uf9Var).height = this.E;
        }
        view.setLayoutParams(uf9Var);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        fj6 fj6Var;
        Context context = this.y;
        if (i != 0) {
            iwb iwbVar = this.T;
            if (i != 1) {
                if (i != 2) {
                    long j = this.M;
                    switch (i) {
                        case 6:
                            zca zcaVar = new zca(iwbVar, context, true, false);
                            zcaVar.setDialogId(j);
                            view = zcaVar;
                            break;
                        case 7:
                            zca zcaVar2 = new zca(iwbVar, context, true, true);
                            zcaVar2.setDialogId(j);
                            view = zcaVar2;
                            break;
                        case 8:
                            byte b = this.L;
                            if (b != 4 && b != 5 && b != 3) {
                                i2 = 54;
                            } else {
                                i2 = 16;
                            }
                            fj6Var = new gsa(i2, iwbVar, context, true);
                            view = fj6Var;
                            break;
                        case 9:
                            fj6 fj6Var2 = new fj6(context, iwbVar);
                            fj6Var2.setOnButtonClick(new tf5(this, (byte) 22));
                            fj6Var = fj6Var2;
                            view = fj6Var;
                            break;
                        case 10:
                            View skaVar = new ska(context, (op9) null);
                            new zo2(new ColorDrawable(nwb.w0(nwb.a7, iwbVar)), nwb.X0(context, 2131231236, nwb.b7)).x = true;
                            view = skaVar;
                            break;
                        case 11:
                            View view2 = new View(context);
                            view2.setTag(-33024);
                            view = view2;
                            break;
                        case 12:
                            ui6 ui6Var = new ui6(context, iwbVar);
                            ui6Var.setAllowTextAnimation(true);
                            view = ui6Var;
                            break;
                        case 13:
                            view = this.Z;
                            break;
                        default:
                            view = new View(context);
                            break;
                    }
                } else {
                    view = new zk5(context, iwbVar);
                }
            } else {
                view = new zca(iwbVar, context, false, false);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new uf9(-1, this.E));
            view = frameLayout;
        }
        return new ig9(view);
    }

    @Override
    public final void y(ig9 ig9Var) {
        if (ig9Var.f == 1) {
            this.F = (zca) ig9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
