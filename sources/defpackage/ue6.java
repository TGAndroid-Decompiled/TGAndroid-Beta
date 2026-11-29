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
public class ue6 extends ph0 {
    public int E;
    public t7a F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public s67 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final wqb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public me6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    public ue6(Context context, int i, long j, boolean z, wqb wqbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = aec.t0;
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
        this.T = wqbVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 6) {
            if (hf6.f(this.x).h(this.M) == null && this.G == null) {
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
                hf6.d(location, this.e ? 1 : 0, this);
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
                hf6.d(location, 0, this);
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
            hf6.d(location, i, this);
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
        s67 s67Var = this.O;
        if (s67Var != null) {
            if (i == 1) {
                return s67Var;
            }
            if (i > 4 && i < this.Q.size() + 5) {
                return this.Q.get(i - 5);
            }
            return null;
        }
        int i2 = 2;
        if (b == 2) {
            gf6 h = hf6.f(this.x).h(this.M);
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
            l(1, 2);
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
        long e = aec.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((oe6) this.Q.get(i)).a == e || ((oe6) this.Q.get(i)).b.out) {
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
            ja9 ja9Var = (ja9) frameLayout.getLayoutParams();
            if (ja9Var == null) {
                ja9Var = new ja9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) ja9Var).height = this.E;
            }
            this.d0.setLayoutParams(ja9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(t7a t7aVar) {
        String M0;
        if (t7aVar != null) {
            byte b = this.L;
            if (b == 8) {
                if (!TextUtils.isEmpty(this.I)) {
                    M0 = this.I;
                } else if (!TextUtils.isEmpty(this.J)) {
                    M0 = this.J;
                } else if (this.R) {
                    M0 = nd6.M0(2131748501, null);
                } else {
                    M0 = nd6.M0(2131743500, null);
                }
                t7aVar.b(nd6.M0(2131745207, null), M0);
                t7aVar.setHasLocation(true);
                return;
            }
            String str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    t7aVar.b(nd6.M0(2131745307, null), nd6.a0(null, null, 2131754688, nd6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    t7aVar.setHasLocation(true);
                    return;
                }
                String M02 = nd6.M0(2131745307, null);
                if (!this.b0) {
                    str = nd6.M0(2131748501, null);
                }
                t7aVar.b(M02, str);
                t7aVar.setHasLocation(!this.b0);
                return;
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (!TextUtils.isEmpty(this.J)) {
                str = this.J;
            } else {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = nd6.M0(2131748501, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = nd6.M0(2131748501, null);
                    }
                }
            }
            if (this.X) {
                t7aVar.b(nd6.M0(2131753898, null), str);
            } else if (b == 4) {
                t7aVar.b(nd6.M0(2131752144, null), str);
            } else {
                t7aVar.b(nd6.M0(2131745286, null), str);
            }
            t7aVar.setHasLocation(true);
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
                gf6 h = hf6.f(this.x).h(this.M);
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
        gf6 h;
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
                        h = hf6.f(this.x).h(this.M);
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
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        long j;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            if (i2 != 8) {
                                if (i2 == 12) {
                                    xe6 xe6Var = (xe6) view;
                                    if (this.c0) {
                                        if (i != 1 || this.W == null) {
                                            z2 = false;
                                        }
                                        xe6Var.a(null, 2, z2, false);
                                        return;
                                    } else if (i == 1) {
                                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = this.V;
                                        if (this.W == null) {
                                            z2 = false;
                                        }
                                        xe6Var.a(tL_messageMediaVenue, 2, z2, this.U);
                                        return;
                                    } else {
                                        xe6Var.a(this.W, 2, false, this.U);
                                        return;
                                    }
                                }
                                return;
                            }
                            vma vmaVar = (vma) view;
                            if (this.L == 6) {
                                vmaVar.b(this.O, this.G, this.b0);
                                return;
                            }
                            TLRPC.TL_channelLocation tL_channelLocation = this.P;
                            long j2 = this.M;
                            if (tL_channelLocation != null) {
                                TextView textView = vmaVar.f;
                                Location location = vmaVar.y;
                                df0 df0Var = vmaVar.c;
                                vmaVar.F = aec.t0;
                                String str = tL_channelLocation.address;
                                vmaVar.n = null;
                                boolean D = fh3.D(j2);
                                int i4 = vmaVar.F;
                                String str2 = "";
                                if (D) {
                                    TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(j2));
                                    if (Y1 != null) {
                                        vmaVar.n = new rc0(0, Y1);
                                        str2 = nec.r(Y1);
                                        df0Var.g(Y1, vmaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(-j2));
                                    if (N0 != null) {
                                        rc0 rc0Var = new rc0(N0);
                                        vmaVar.n = rc0Var;
                                        str2 = N0.title;
                                        df0Var.g(N0, rc0Var);
                                    }
                                }
                                vmaVar.d.l(str2, false);
                                location.setLatitude(tL_channelLocation.geo_point.lat);
                                location.setLongitude(tL_channelLocation.geo_point._long);
                                vmaVar.h = true;
                                textView.setSingleLine(true);
                                textView.setText(str);
                                return;
                            }
                            s67 s67Var = this.O;
                            if (s67Var != null) {
                                if (i == 1) {
                                    vmaVar.b(s67Var, this.G, this.b0);
                                    return;
                                }
                                i3 = 5;
                            }
                            int i5 = i - i3;
                            gf6 h = hf6.f(this.x).h(j2);
                            if (h != null && h.d != Integer.MAX_VALUE) {
                                i5--;
                            }
                            if (i5 >= 0 && i5 < this.Q.size()) {
                                oe6 oe6Var = (oe6) this.Q.get(i5);
                                Location location2 = this.G;
                                df0 df0Var2 = vmaVar.c;
                                yoa yoaVar = vmaVar.d;
                                Location location3 = vmaVar.y;
                                vmaVar.x = oe6Var;
                                boolean D2 = fh3.D(oe6Var.a);
                                int i6 = vmaVar.F;
                                if (D2) {
                                    TLRPC.User Y12 = ye7.t1(i6).Y1(Long.valueOf(oe6Var.a));
                                    if (Y12 != null) {
                                        vmaVar.n.q(Y12);
                                        yoaVar.l(rw2.m(0, Y12.first_name, Y12.last_name), false);
                                        df0Var2.g(Y12, vmaVar.n);
                                    }
                                } else {
                                    TLRPC.Chat N02 = ye7.t1(i6).N0(Long.valueOf(-oe6Var.a));
                                    if (N02 != null) {
                                        vmaVar.n.p(N02);
                                        yoaVar.l(N02.title, false);
                                        df0Var2.g(N02, vmaVar.n);
                                    }
                                }
                                ul5 a = oe6Var.e.a();
                                location3.setLatitude(a.a);
                                location3.setLongitude(a.b);
                                TLRPC.Message message = oe6Var.b;
                                int i7 = message.edit_date;
                                if (i7 != 0) {
                                    j = i7;
                                } else {
                                    j = message.date;
                                }
                                String D3 = nd6.D(j);
                                TextView textView2 = vmaVar.f;
                                if (location2 != null) {
                                    textView2.setText(D3 + " - " + nd6.y(location3.distanceTo(location2), 0, null));
                                    return;
                                }
                                textView2.setText(D3);
                                return;
                            }
                            return;
                        }
                        t7a t7aVar = (t7a) view;
                        if (this.G == null) {
                            z2 = false;
                        }
                        t7aVar.setHasLocation(z2);
                        return;
                    }
                    t7a t7aVar2 = (t7a) view;
                    if (this.G != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    t7aVar2.setHasLocation(z);
                    int i8 = i + 1;
                    if (i8 >= b() || d(i8) != 7) {
                        z2 = false;
                    }
                    t7aVar2.y = z2;
                    t7aVar2.invalidate();
                    return;
                }
                ((fh5) view).setText(nd6.M0(2131748559, null));
                return;
            }
            t7a t7aVar3 = (t7a) view;
            t7a t7aVar4 = this.F;
            if (t7aVar4 == null || !t7aVar4.isAttachedToWindow()) {
                this.F = t7aVar3;
            }
            R(t7aVar3);
            return;
        }
        ja9 ja9Var = (ja9) view.getLayoutParams();
        if (ja9Var == null) {
            ja9Var = new ja9(-1, this.E);
        } else {
            ((ViewGroup.MarginLayoutParams) ja9Var).height = this.E;
        }
        view.setLayoutParams(ja9Var);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        if6 if6Var;
        Context context = this.y;
        if (i != 0) {
            wqb wqbVar = this.T;
            if (i != 1) {
                if (i != 2) {
                    long j = this.M;
                    switch (i) {
                        case 6:
                            t7a t7aVar = new t7a(wqbVar, context, true, false);
                            t7aVar.setDialogId(j);
                            view = t7aVar;
                            break;
                        case 7:
                            t7a t7aVar2 = new t7a(wqbVar, context, true, true);
                            t7aVar2.setDialogId(j);
                            view = t7aVar2;
                            break;
                        case 8:
                            byte b = this.L;
                            if (b != 4 && b != 5 && b != 3) {
                                i2 = 54;
                            } else {
                                i2 = 16;
                            }
                            if6Var = new vma(i2, wqbVar, context, true);
                            view = if6Var;
                            break;
                        case 9:
                            if6 if6Var2 = new if6(context, wqbVar);
                            if6Var2.setOnButtonClick(new fc5(this, (byte) 21));
                            if6Var = if6Var2;
                            view = if6Var;
                            break;
                        case 10:
                            View kfaVar = new kfa(context, (mk9) null);
                            new go2(new ColorDrawable(brb.v0(brb.a7, wqbVar)), brb.W0(context, 2131231234, brb.b7)).x = true;
                            view = kfaVar;
                            break;
                        case 11:
                            View view2 = new View(context);
                            view2.setTag(-33024);
                            view = view2;
                            break;
                        case 12:
                            xe6 xe6Var = new xe6(context, wqbVar);
                            xe6Var.setAllowTextAnimation(true);
                            view = xe6Var;
                            break;
                        case 13:
                            view = this.Z;
                            break;
                        default:
                            view = new View(context);
                            break;
                    }
                } else {
                    view = new fh5(context, wqbVar);
                }
            } else {
                view = new t7a(wqbVar, context, false, false);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new ja9(-1, this.E));
            view = frameLayout;
        }
        return new xa9(view);
    }

    @Override
    public final void y(xa9 xa9Var) {
        if (xa9Var.f == 1) {
            this.F = (t7a) xa9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
