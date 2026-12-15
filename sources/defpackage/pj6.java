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
public class pj6 extends yh0 {
    public int E;
    public aea F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public bb7 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final ayb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public hj6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    public pj6(Context context, int i, long j, boolean z, ayb aybVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = glc.t0;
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
        this.T = aybVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i == 6) {
            if (ck6.f(this.x).h(this.M) == null && this.G == null) {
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
                ck6.d(location, this.e ? 1 : 0, this);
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
                ck6.d(location, 0, this);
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
            ck6.d(location, i, this);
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
        bb7 bb7Var = this.O;
        if (bb7Var != null) {
            if (i == 1) {
                return bb7Var;
            }
            if (i > 4 && i < this.Q.size() + 5) {
                return this.Q.get(i - 5);
            }
            return null;
        }
        int i2 = 2;
        if (b == 2) {
            bk6 h = ck6.f(this.x).h(this.M);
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
        long e = glc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((jj6) this.Q.get(i)).a == e || ((jj6) this.Q.get(i)).b.out) {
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
            rg9 rg9Var = (rg9) frameLayout.getLayoutParams();
            if (rg9Var == null) {
                rg9Var = new rg9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) rg9Var).height = this.E;
            }
            this.d0.setLayoutParams(rg9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(aea aeaVar) {
        String M0;
        if (aeaVar != null) {
            byte b = this.L;
            if (b == 8) {
                if (!TextUtils.isEmpty(this.I)) {
                    M0 = this.I;
                } else if (!TextUtils.isEmpty(this.J)) {
                    M0 = this.J;
                } else if (this.R) {
                    M0 = ii6.M0(2131748497, null);
                } else {
                    M0 = ii6.M0(2131743435, null);
                }
                aeaVar.b(ii6.M0(2131745145, null), M0);
                aeaVar.setHasLocation(true);
                return;
            }
            String str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    aeaVar.b(ii6.M0(2131745245, null), ii6.a0(null, null, 2131754688, ii6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    aeaVar.setHasLocation(true);
                    return;
                }
                String M02 = ii6.M0(2131745245, null);
                if (!this.b0) {
                    str = ii6.M0(2131748497, null);
                }
                aeaVar.b(M02, str);
                aeaVar.setHasLocation(!this.b0);
                return;
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (!TextUtils.isEmpty(this.J)) {
                str = this.J;
            } else {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = ii6.M0(2131748497, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = ii6.M0(2131748497, null);
                    }
                }
            }
            if (this.X) {
                aeaVar.b(ii6.M0(2131753922, null), str);
            } else if (b == 4) {
                aeaVar.b(ii6.M0(2131752170, null), str);
            } else {
                aeaVar.b(ii6.M0(2131745224, null), str);
            }
            aeaVar.setHasLocation(true);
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
                bk6 h = ck6.f(this.x).h(this.M);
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
        bk6 h;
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
                        h = ck6.f(this.x).h(this.M);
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
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        long j;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            if (i2 != 8) {
                                if (i2 == 12) {
                                    sj6 sj6Var = (sj6) view;
                                    if (this.c0) {
                                        if (i != 1 || this.W == null) {
                                            z2 = false;
                                        }
                                        sj6Var.a(null, 2, z2, false);
                                        return;
                                    } else if (i == 1) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = this.V;
                                        if (this.W == null) {
                                            z2 = false;
                                        }
                                        sj6Var.a(tL_messageMediaVenue, 2, z2, this.U);
                                        return;
                                    } else {
                                        sj6Var.a(this.W, 2, false, this.U);
                                        return;
                                    }
                                }
                                return;
                            }
                            lta ltaVar = (lta) view;
                            if (this.L == 6) {
                                ltaVar.b(this.O, this.G, this.b0);
                                return;
                            }
                            TLRPC.TL_channelLocation tL_channelLocation = this.P;
                            long j2 = this.M;
                            if (tL_channelLocation != null) {
                                TextView textView = ltaVar.f;
                                Location location = ltaVar.y;
                                mf0 mf0Var = ltaVar.c;
                                ltaVar.F = glc.t0;
                                String str = tL_channelLocation.address;
                                ltaVar.n = null;
                                boolean D = si3.D(j2);
                                int i4 = ltaVar.F;
                                String str2 = "";
                                if (D) {
                                    TLRPC.User X1 = mj7.s1(i4).X1(Long.valueOf(j2));
                                    if (X1 != null) {
                                        ltaVar.n = new ad0(0, X1);
                                        str2 = tlc.r(X1);
                                        mf0Var.g(X1, ltaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat M0 = mj7.s1(i4).M0(Long.valueOf(-j2));
                                    if (M0 != null) {
                                        ad0 ad0Var = new ad0(M0);
                                        ltaVar.n = ad0Var;
                                        str2 = M0.title;
                                        mf0Var.g(M0, ad0Var);
                                    }
                                }
                                ltaVar.d.l(str2, false);
                                location.setLatitude(tL_channelLocation.geo_point.lat);
                                location.setLongitude(tL_channelLocation.geo_point._long);
                                ltaVar.h = true;
                                textView.setSingleLine(true);
                                textView.setText(str);
                                return;
                            }
                            bb7 bb7Var = this.O;
                            if (bb7Var != null) {
                                if (i == 1) {
                                    ltaVar.b(bb7Var, this.G, this.b0);
                                    return;
                                }
                                i3 = 5;
                            }
                            int i5 = i - i3;
                            bk6 h = ck6.f(this.x).h(j2);
                            if (h != null && h.d != Integer.MAX_VALUE) {
                                i5--;
                            }
                            if (i5 >= 0 && i5 < this.Q.size()) {
                                jj6 jj6Var = (jj6) this.Q.get(i5);
                                Location location2 = this.G;
                                mf0 mf0Var2 = ltaVar.c;
                                wva wvaVar = ltaVar.d;
                                Location location3 = ltaVar.y;
                                ltaVar.x = jj6Var;
                                boolean D2 = si3.D(jj6Var.a);
                                int i6 = ltaVar.F;
                                if (D2) {
                                    TLRPC.User X12 = mj7.s1(i6).X1(Long.valueOf(jj6Var.a));
                                    if (X12 != null) {
                                        ltaVar.n.q(X12);
                                        wvaVar.l(by2.m(0, X12.first_name, X12.last_name), false);
                                        mf0Var2.g(X12, ltaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat M02 = mj7.s1(i6).M0(Long.valueOf(-jj6Var.a));
                                    if (M02 != null) {
                                        ltaVar.n.p(M02);
                                        wvaVar.l(M02.title, false);
                                        mf0Var2.g(M02, ltaVar.n);
                                    }
                                }
                                kq5 a = jj6Var.e.a();
                                location3.setLatitude(a.a);
                                location3.setLongitude(a.b);
                                TLRPC.Message message = jj6Var.b;
                                int i7 = message.edit_date;
                                if (i7 != 0) {
                                    j = i7;
                                } else {
                                    j = message.date;
                                }
                                String D3 = ii6.D(j);
                                TextView textView2 = ltaVar.f;
                                if (location2 != null) {
                                    textView2.setText(D3 + " - " + ii6.y(location3.distanceTo(location2), 0, null));
                                    return;
                                }
                                textView2.setText(D3);
                                return;
                            }
                            return;
                        }
                        aea aeaVar = (aea) view;
                        if (this.G == null) {
                            z2 = false;
                        }
                        aeaVar.setHasLocation(z2);
                        return;
                    }
                    aea aeaVar2 = (aea) view;
                    if (this.G != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    aeaVar2.setHasLocation(z);
                    int i8 = i + 1;
                    if (i8 >= b() || d(i8) != 7) {
                        z2 = false;
                    }
                    aeaVar2.y = z2;
                    aeaVar2.invalidate();
                    return;
                }
                ((wl5) view).setText(ii6.M0(2131748555, null));
                return;
            }
            aea aeaVar3 = (aea) view;
            aea aeaVar4 = this.F;
            if (aeaVar4 == null || !aeaVar4.isAttachedToWindow()) {
                this.F = aeaVar3;
            }
            R(aeaVar3);
            return;
        }
        rg9 rg9Var = (rg9) view.getLayoutParams();
        if (rg9Var == null) {
            rg9Var = new rg9(-1, this.E);
        } else {
            ((ViewGroup.MarginLayoutParams) rg9Var).height = this.E;
        }
        view.setLayoutParams(rg9Var);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        dk6 dk6Var;
        Context context = this.y;
        if (i != 0) {
            ayb aybVar = this.T;
            if (i != 1) {
                if (i != 2) {
                    long j = this.M;
                    switch (i) {
                        case 6:
                            aea aeaVar = new aea(aybVar, context, true, false);
                            aeaVar.setDialogId(j);
                            view = aeaVar;
                            break;
                        case 7:
                            aea aeaVar2 = new aea(aybVar, context, true, true);
                            aeaVar2.setDialogId(j);
                            view = aeaVar2;
                            break;
                        case 8:
                            byte b = this.L;
                            if (b != 4 && b != 5 && b != 3) {
                                i2 = 54;
                            } else {
                                i2 = 16;
                            }
                            dk6Var = new lta(i2, aybVar, context, true);
                            view = dk6Var;
                            break;
                        case 9:
                            dk6 dk6Var2 = new dk6(context, aybVar);
                            dk6Var2.setOnButtonClick(new rg5(this, (byte) 23));
                            dk6Var = dk6Var2;
                            view = dk6Var;
                            break;
                        case 10:
                            View amaVar = new ama(context, (qs9) null);
                            new lp2(new ColorDrawable(eyb.u0(eyb.U6, aybVar)), eyb.W0(context, 2131231236, eyb.V6)).x = true;
                            view = amaVar;
                            break;
                        case 11:
                            View view2 = new View(context);
                            view2.setTag(-33024);
                            view = view2;
                            break;
                        case 12:
                            sj6 sj6Var = new sj6(context, aybVar);
                            sj6Var.setAllowTextAnimation(true);
                            view = sj6Var;
                            break;
                        case 13:
                            view = this.Z;
                            break;
                        default:
                            view = new View(context);
                            break;
                    }
                } else {
                    view = new wl5(context, aybVar);
                }
            } else {
                view = new aea(aybVar, context, false, false);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new rg9(-1, this.E));
            view = frameLayout;
        }
        return new fh9(view);
    }

    @Override
    public final void y(fh9 fh9Var) {
        if (fh9Var.f == 1) {
            this.F = (aea) fh9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
