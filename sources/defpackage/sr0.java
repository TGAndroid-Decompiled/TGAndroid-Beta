package defpackage;

import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class sr0 implements qmc {
    public final byte a;
    public final int b;
    public final Object c;

    public sr0(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        int i;
        float f;
        TLRPC.User user = null;
        String str = null;
        user = null;
        user = null;
        int i2 = 0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                int i3 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ij7 s1 = ij7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj2));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new km(klc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                i62 i62Var = (i62) this.c;
                int i4 = this.b;
                i62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = bm.c0(i62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = bm.c0(i62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i4;
                i62Var.F0.b(tL_messageMediaGeoLive, i62Var.G0, true, 0, ((Long) obj).longValue());
                i62Var.d.W(true);
                return;
            case 2:
                vp7 vp7Var = (vp7) this.c;
                int i5 = this.b;
                View view = (View) obj;
                za zaVar = vp7Var.b;
                if (view instanceof up7) {
                    zaVar.getClass();
                    int T = RecyclerView.T(view);
                    zhc G = zaVar.h3.G(T);
                    if (G != null) {
                        up7 up7Var = (up7) view;
                        up7Var.setPosition(vp7Var.c(T));
                        if (i5 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        up7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i6 = this.b;
                tl4 tl4Var = (tl4) this.c;
                rl7 rl7Var = (rl7) obj;
                if (rl7Var != null && !rl7Var.a.isEmpty()) {
                    Utilities.e.b(new tc5(rl7Var, i6, tl4Var, (byte) 17));
                    return;
                } else {
                    jt7.J0(i6, tl4Var, rl7Var, null);
                    return;
                }
            case 4:
                gv8 gv8Var = (gv8) this.c;
                int i7 = this.b;
                int[] iArr = (int[]) obj;
                whb whbVar = gv8Var.d;
                int i8 = iArr[0];
                gv8Var.V = i8;
                whbVar.A0 = i8;
                int i9 = iArr[1];
                gv8Var.W = i9;
                whbVar.B0 = i9;
                gv8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i7, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                gv8Var.invalidate();
                moc mocVar = gv8Var.n;
                if (mocVar != null) {
                    int i10 = gv8Var.V;
                    int i11 = gv8Var.W;
                    pj4 pj4Var = mocVar.b;
                    if (pj4Var == null) {
                        mocVar.n = i10;
                        mocVar.r = i11;
                    } else {
                        pj4Var.f(i10, i11);
                    }
                }
                oh8 oh8Var = gv8Var.s;
                if (oh8Var != null) {
                    int i12 = gv8Var.V;
                    int i13 = gv8Var.W;
                    pj4 pj4Var2 = oh8Var.m0;
                    if (pj4Var2 != null) {
                        pj4Var2.f(i12, i13);
                        return;
                    }
                    oh8Var.K0 = i12;
                    oh8Var.L0 = i13;
                    return;
                }
                return;
            case 5:
                w99 w99Var = (w99) ((lw8) this.c).b;
                w99Var.f0();
                i = ((e) w99Var).currentAccount;
                aa9.f(i).k(this.b, (String) obj);
                return;
            case 6:
                vic vicVar = (vic) this.c;
                int i14 = this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                vicVar.getClass();
                if (LaunchActivity.F1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(vicVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(vicVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624051, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = bm.M(80.0f);
                        int i15 = vxb.C6;
                        ShapeDrawable H = vxb.H(M, vxb.v0(null, i15, false));
                        tyb M2 = xyb.M(i15);
                        imageView.setBackground(H);
                        xyb.j(imageView, H, M2, null, null);
                        linearLayout.addView((View) imageView, x2f.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(vicVar.getContext());
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(fi6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        xyb.X(textView, vxb.d5, null);
                        linearLayout.addView(textView, x2f.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(vicVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(fi6.a0(null, null, 2131743463, vic.a((ric) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i16 = 0; i16 < Math.min(arrayList2.size(), 10); i16++) {
                                StringBuilder m = o40.m(str2, "• ");
                                m.append(vic.a((ric) arrayList2.get(i16)));
                                m.append("\n");
                                str2 = m.toString();
                            }
                            textView2.setText(fi6.a0(null, null, 2131743464, str2));
                        }
                        xyb.X(textView2, vxb.d5, null);
                        linearLayout.addView(textView2, x2f.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(vicVar.getContext());
                        frameLayout.setPadding(bm.M(24.0f), bm.M(10.0f), bm.M(24.0f), bm.M(10.0f));
                        int M3 = bm.M(12.0f);
                        int i17 = vxb.k7;
                        int v0 = vxb.v0(null, i17, false);
                        float f2 = 0.15f;
                        if (vxb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Y = vxb.Y(M3, vxb.p1(f, v0));
                        if (vxb.I.o()) {
                            f2 = 0.2f;
                        }
                        tyb K = xyb.K(f2, i17);
                        frameLayout.setBackground(Y);
                        xyb.j(frameLayout, Y, K, null, null);
                        TextView textView3 = new TextView(vicVar.getContext());
                        textView3.setTypeface(bm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        zs8.y(textView3, i17, null, null, 2131743459);
                        frameLayout.addView(textView3, x2f.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, x2f.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        o61 o61Var = new o61(null, vicVar.getContext(), true);
                        o61Var.setRoundRadius(24);
                        h9f.b(o61Var, 0.02f, 1.5f);
                        o61Var.i(fi6.M0(2131749269, null), false, true);
                        linearLayout.addView(o61Var, x2f.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        vy0 g = ms9.g(1, null, vicVar.getContext(), false);
                        g.N = linearLayout;
                        g.show();
                        g.b0 = false;
                        g.c0 = false;
                        iy0 iy0Var = new iy0(g, (byte) 5);
                        bm.r(o61Var.K);
                        o61Var.setCountFilled(false);
                        o61Var.J = 5;
                        o61Var.c(5, false);
                        o61Var.setShowZero(false);
                        i41 i41Var = new i41(o61Var, iy0Var, (byte) 3);
                        o61Var.K = i41Var;
                        bm.g3(i41Var, 1000L);
                        o61Var.setOnClickListener(new yrb(o61Var, g, (byte) 9));
                    } else {
                        c4c.x(null, 2131743437, new m41(x21.a(vicVar.getContext()), null), null);
                    }
                }
                vicVar.e.a(false, true);
                ij7.s1(i14).R1().a();
                return;
            case 7:
                int i18 = this.b;
                qmc qmcVar = (qmc) this.c;
                Long l = (Long) obj;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = ij7.s1(i18).X1(l);
                }
                qmcVar.a(user);
                return;
            default:
                r4d r4dVar = (r4d) this.c;
                int i19 = this.b;
                String str3 = (String) obj;
                if (!r4dVar.r && i19 == r4dVar.K) {
                    r4dVar.F = 0;
                    r4dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    r4dVar.y = str;
                    o61 o61Var2 = r4dVar.a0;
                    if (o61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        o61Var2.setEnabled(z2);
                    }
                    r4dVar.a.h3.O(true);
                    return;
                }
                return;
        }
    }

    public sr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
