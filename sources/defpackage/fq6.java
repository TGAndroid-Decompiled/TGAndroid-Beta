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
public class fq6 extends kj0 {
    public int H;
    public ona I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public fi7 R;
    public TLRPC.TL_channelLocation S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final h8c W;
    public boolean X;
    public TLRPC.TL_messageMediaVenue Y;
    public TLRPC.TL_messageMediaVenue Z;
    public boolean a0;
    public final boolean b0;
    public xp6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    public fq6(Context context, int i, long j, boolean z, h8c h8cVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = hwc.w0;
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
        this.W = h8cVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i == 6) {
            if (sq6.f(this.x).h(this.P) == null && this.J == null) {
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
                sq6.d(location, this.e ? 1 : 0, this);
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
                sq6.d(location, 0, this);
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
            sq6.d(location, i, this);
        }
    }

    public final Object I(int i) {
        byte b = this.O;
        if (b == 4) {
            if (this.M != null) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                tL_messageMediaVenue.address = this.M;
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaVenue.geo = tL_geoPoint;
                Location location = this.K;
                if (location != null) {
                    tL_geoPoint.lat = location.getLatitude();
                    tL_messageMediaVenue.geo._long = this.K.getLongitude();
                    return tL_messageMediaVenue;
                }
                Location location2 = this.J;
                if (location2 != null) {
                    tL_geoPoint.lat = location2.getLatitude();
                    tL_messageMediaVenue.geo._long = this.J.getLongitude();
                }
                return tL_messageMediaVenue;
            }
            return null;
        }
        fi7 fi7Var = this.R;
        if (fi7Var != null) {
            if (i == 1) {
                return fi7Var;
            }
            if (i > 4 && i < this.T.size() + 5) {
                return this.T.get(i - 5);
            }
            return null;
        }
        int i2 = 2;
        if (b == 2) {
            rq6 h = sq6.f(this.x).h(this.P);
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
        long e = hwc.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((zp6) this.T.get(i)).a == e || ((zp6) this.T.get(i)).b.out) {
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
            hp9 hp9Var = (hp9) frameLayout.getLayoutParams();
            if (hp9Var == null) {
                hp9Var = new hp9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) hp9Var).height = this.H;
            }
            this.g0.setLayoutParams(hp9Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(ona onaVar) {
        String M0;
        if (onaVar != null) {
            byte b = this.O;
            if (b == 8) {
                if (!TextUtils.isEmpty(this.L)) {
                    M0 = this.L;
                } else if (!TextUtils.isEmpty(this.M)) {
                    M0 = this.M;
                } else if (this.U) {
                    M0 = xo6.M0(2131748415, null);
                } else {
                    M0 = xo6.M0(2131743323, null);
                }
                onaVar.b(xo6.M0(2131745064, null), M0);
                onaVar.setHasLocation(true);
                return;
            }
            String str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    onaVar.b(xo6.M0(2131745164, null), xo6.a0(null, null, 2131754688, xo6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    onaVar.setHasLocation(true);
                    return;
                }
                String M02 = xo6.M0(2131745164, null);
                if (!this.e0) {
                    str = xo6.M0(2131748415, null);
                }
                onaVar.b(M02, str);
                onaVar.setHasLocation(!this.e0);
                return;
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (!TextUtils.isEmpty(this.M)) {
                str = this.M;
            } else {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = xo6.M0(2131748415, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = xo6.M0(2131748415, null);
                    }
                }
            }
            if (this.a0) {
                onaVar.b(xo6.M0(2131753890, null), str);
            } else if (b == 4) {
                onaVar.b(xo6.M0(2131752135, null), str);
            } else {
                onaVar.b(xo6.M0(2131745143, null), str);
            }
            onaVar.setHasLocation(true);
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
                rq6 h = sq6.f(this.x).h(this.P);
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
        rq6 h;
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
                        h = sq6.f(this.x).h(this.P);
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
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        long j;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            if (i2 != 8) {
                                if (i2 == 12) {
                                    iq6 iq6Var = (iq6) view;
                                    if (this.f0) {
                                        if (i != 1 || this.Z == null) {
                                            z2 = false;
                                        }
                                        iq6Var.a(null, 2, z2, false);
                                        return;
                                    } else if (i == 1) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = this.Y;
                                        if (this.Z == null) {
                                            z2 = false;
                                        }
                                        iq6Var.a(tL_messageMediaVenue, 2, z2, this.X);
                                        return;
                                    } else {
                                        iq6Var.a(this.Z, 2, false, this.X);
                                        return;
                                    }
                                }
                                return;
                            }
                            u2b u2bVar = (u2b) view;
                            if (this.O == 6) {
                                u2bVar.b(this.R, this.J, this.e0);
                                return;
                            }
                            TLRPC.TL_channelLocation tL_channelLocation = this.S;
                            long j2 = this.P;
                            if (tL_channelLocation != null) {
                                TextView textView = u2bVar.f;
                                Location location = u2bVar.y;
                                yg0 yg0Var = u2bVar.c;
                                u2bVar.I = hwc.w0;
                                String str = tL_channelLocation.address;
                                u2bVar.n = null;
                                boolean D = km3.D(j2);
                                int i4 = u2bVar.I;
                                String str2 = "";
                                if (D) {
                                    TLRPC.User a2 = pq7.v1(i4).a2(Long.valueOf(j2));
                                    if (a2 != null) {
                                        u2bVar.n = new le0(0, a2);
                                        str2 = uwc.r(a2);
                                        yg0Var.g(a2, u2bVar.n);
                                    }
                                } else {
                                    TLRPC.Chat N0 = pq7.v1(i4).N0(Long.valueOf(-j2));
                                    if (N0 != null) {
                                        le0 le0Var = new le0(N0);
                                        u2bVar.n = le0Var;
                                        str2 = N0.title;
                                        yg0Var.g(N0, le0Var);
                                    }
                                }
                                u2bVar.d.l(str2, false);
                                location.setLatitude(tL_channelLocation.geo_point.lat);
                                location.setLongitude(tL_channelLocation.geo_point._long);
                                u2bVar.h = true;
                                textView.setSingleLine(true);
                                textView.setText(str);
                                return;
                            }
                            fi7 fi7Var = this.R;
                            if (fi7Var != null) {
                                if (i == 1) {
                                    u2bVar.b(fi7Var, this.J, this.e0);
                                    return;
                                }
                                i3 = 5;
                            }
                            int i5 = i - i3;
                            rq6 h = sq6.f(this.x).h(j2);
                            if (h != null && h.d != Integer.MAX_VALUE) {
                                i5--;
                            }
                            if (i5 >= 0 && i5 < this.T.size()) {
                                zp6 zp6Var = (zp6) this.T.get(i5);
                                Location location2 = this.J;
                                yg0 yg0Var2 = u2bVar.c;
                                p5b p5bVar = u2bVar.d;
                                Location location3 = u2bVar.y;
                                u2bVar.x = zp6Var;
                                boolean D2 = km3.D(zp6Var.a);
                                int i6 = u2bVar.I;
                                if (D2) {
                                    TLRPC.User a22 = pq7.v1(i6).a2(Long.valueOf(zp6Var.a));
                                    if (a22 != null) {
                                        u2bVar.n.q(a22);
                                        p5bVar.l(j03.m(0, a22.first_name, a22.last_name), false);
                                        yg0Var2.g(a22, u2bVar.n);
                                    }
                                } else {
                                    TLRPC.Chat N02 = pq7.v1(i6).N0(Long.valueOf(-zp6Var.a));
                                    if (N02 != null) {
                                        u2bVar.n.p(N02);
                                        p5bVar.l(N02.title, false);
                                        yg0Var2.g(N02, u2bVar.n);
                                    }
                                }
                                lw5 a = zp6Var.e.a();
                                location3.setLatitude(a.a);
                                location3.setLongitude(a.b);
                                TLRPC.Message message = zp6Var.b;
                                int i7 = message.edit_date;
                                if (i7 != 0) {
                                    j = i7;
                                } else {
                                    j = message.date;
                                }
                                String D3 = xo6.D(j);
                                TextView textView2 = u2bVar.f;
                                if (location2 != null) {
                                    textView2.setText(D3 + " - " + xo6.y(location3.distanceTo(location2), 0, null));
                                    return;
                                }
                                textView2.setText(D3);
                                return;
                            }
                            return;
                        }
                        ona onaVar = (ona) view;
                        if (this.J == null) {
                            z2 = false;
                        }
                        onaVar.setHasLocation(z2);
                        return;
                    }
                    ona onaVar2 = (ona) view;
                    if (this.J != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    onaVar2.setHasLocation(z);
                    int i8 = i + 1;
                    if (i8 >= b() || d(i8) != 7) {
                        z2 = false;
                    }
                    onaVar2.y = z2;
                    onaVar2.invalidate();
                    return;
                }
                ((xr5) view).setText(xo6.M0(2131748473, null));
                return;
            }
            ona onaVar3 = (ona) view;
            ona onaVar4 = this.I;
            if (onaVar4 == null || !onaVar4.isAttachedToWindow()) {
                this.I = onaVar3;
            }
            R(onaVar3);
            return;
        }
        hp9 hp9Var = (hp9) view.getLayoutParams();
        if (hp9Var == null) {
            hp9Var = new hp9(-1, this.H);
        } else {
            ((ViewGroup.MarginLayoutParams) hp9Var).height = this.H;
        }
        view.setLayoutParams(hp9Var);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        tq6 tq6Var;
        Context context = this.y;
        if (i != 0) {
            h8c h8cVar = this.W;
            if (i != 1) {
                if (i != 2) {
                    long j = this.P;
                    switch (i) {
                        case 6:
                            ona onaVar = new ona(h8cVar, context, true, false);
                            onaVar.setDialogId(j);
                            view = onaVar;
                            break;
                        case 7:
                            ona onaVar2 = new ona(h8cVar, context, true, true);
                            onaVar2.setDialogId(j);
                            view = onaVar2;
                            break;
                        case 8:
                            byte b = this.O;
                            if (b != 4 && b != 5 && b != 3) {
                                i2 = 54;
                            } else {
                                i2 = 16;
                            }
                            tq6Var = new u2b(i2, h8cVar, context, true);
                            view = tq6Var;
                            break;
                        case 9:
                            tq6 tq6Var2 = new tq6(context, h8cVar);
                            tq6Var2.setOnButtonClick(new e95(this, (byte) 25));
                            tq6Var = tq6Var2;
                            view = tq6Var;
                            break;
                        case 10:
                            View qvaVar = new qva(context, (dg9) null);
                            new sr2(new ColorDrawable(l8c.u0(l8c.U6, h8cVar)), l8c.Y0(context, 2131231239, l8c.V6)).x = true;
                            view = qvaVar;
                            break;
                        case 11:
                            View view2 = new View(context);
                            view2.setTag(-33024);
                            view = view2;
                            break;
                        case 12:
                            iq6 iq6Var = new iq6(context, h8cVar);
                            iq6Var.setAllowTextAnimation(true);
                            view = iq6Var;
                            break;
                        case 13:
                            view = this.c0;
                            break;
                        default:
                            view = new View(context);
                            break;
                    }
                } else {
                    view = new xr5(context, h8cVar);
                }
            } else {
                view = new ona(h8cVar, context, false, false);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new hp9(-1, this.H));
            view = frameLayout;
        }
        return new vp9(view);
    }

    @Override
    public final void y(vp9 vp9Var) {
        if (vp9Var.f == 1) {
            this.I = (ona) vp9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
