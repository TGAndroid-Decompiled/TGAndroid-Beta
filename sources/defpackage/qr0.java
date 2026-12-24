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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_inviteUsersToBot;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class qr0 implements cqc {
    public final byte a;
    public final int b;
    public final Object c;

    public qr0(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        int i;
        float f;
        byte b = this.a;
        TLRPC.User user = null;
        String str = null;
        user = null;
        user = null;
        int i2 = 0;
        boolean z2 = false;
        int i3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                TLRPC.User user2 = (TLRPC.User) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    pk7 u1 = pk7.u1(i3);
                    TLMethod_messages_inviteUsersToBot tLMethod_messages_inviteUsersToBot = new TLMethod_messages_inviteUsersToBot();
                    tLMethod_messages_inviteUsersToBot.bot = u1.s1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tLMethod_messages_inviteUsersToBot.users.add(u1.s1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_inviteUsersToBot, new km(moc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                c62 c62Var = (c62) obj2;
                c62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = bm.c0(c62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = bm.c0(c62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                c62Var.F0.b(tL_messageMediaGeoLive, c62Var.G0, true, 0, ((Long) obj).longValue());
                c62Var.d.V(true);
                return;
            case 2:
                dr7 dr7Var = (dr7) obj2;
                View view = (View) obj;
                za zaVar = dr7Var.b;
                if (view instanceof cr7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    ykc G = zaVar.g3.G(U);
                    if (G != null) {
                        cr7 cr7Var = (cr7) view;
                        cr7Var.setPosition(dr7Var.c(U));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cr7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cx8 cx8Var = (cx8) obj2;
                int[] iArr = (int[]) obj;
                hkb hkbVar = cx8Var.d;
                int i4 = iArr[0];
                cx8Var.V = i4;
                hkbVar.A0 = i4;
                int i5 = iArr[1];
                cx8Var.W = i5;
                hkbVar.B0 = i5;
                cx8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                cx8Var.invalidate();
                bsc bscVar = cx8Var.n;
                if (bscVar != null) {
                    int i6 = cx8Var.V;
                    int i7 = cx8Var.W;
                    oj4 oj4Var = bscVar.b;
                    if (oj4Var == null) {
                        bscVar.n = i6;
                        bscVar.r = i7;
                    } else {
                        oj4Var.f(i6, i7);
                    }
                }
                jj8 jj8Var = cx8Var.s;
                if (jj8Var != null) {
                    int i8 = cx8Var.V;
                    int i9 = cx8Var.W;
                    oj4 oj4Var2 = jj8Var.m0;
                    if (oj4Var2 != null) {
                        oj4Var2.f(i8, i9);
                        return;
                    }
                    jj8Var.K0 = i8;
                    jj8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                xb9 xb9Var = (xb9) ((ey8) obj2).b;
                xb9Var.e0();
                i = ((e) xb9Var).currentAccount;
                bc9.f(i).k(i3, (String) obj);
                return;
            case 5:
                ulc ulcVar = (ulc) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ulcVar.getClass();
                if (LaunchActivity.I1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(ulcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(ulcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624052, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = bm.M(80.0f);
                        int i10 = p0c.C6;
                        ShapeDrawable I = p0c.I(M, p0c.v0(null, i10, false));
                        n1c M2 = r1c.M(i10);
                        imageView.setBackground(I);
                        r1c.j(imageView, I, M2, null, null);
                        linearLayout.addView((View) imageView, o6f.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(ulcVar.getContext());
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(wi6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        r1c.X(textView, p0c.d5, null);
                        linearLayout.addView(textView, o6f.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(ulcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(wi6.a0(null, null, 2131743382, ulc.a((qlc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder m = o40.m(str2, "• ");
                                m.append(ulc.a((qlc) arrayList2.get(i11)));
                                m.append("\n");
                                str2 = m.toString();
                            }
                            textView2.setText(wi6.a0(null, null, 2131743383, str2));
                        }
                        r1c.X(textView2, p0c.d5, null);
                        linearLayout.addView(textView2, o6f.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(ulcVar.getContext());
                        frameLayout.setPadding(bm.M(24.0f), bm.M(10.0f), bm.M(24.0f), bm.M(10.0f));
                        int M3 = bm.M(12.0f);
                        int i12 = p0c.k7;
                        int v0 = p0c.v0(null, i12, false);
                        float f2 = 0.15f;
                        if (p0c.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Z = p0c.Z(M3, p0c.p1(f, v0));
                        if (p0c.I.o()) {
                            f2 = 0.2f;
                        }
                        n1c K = r1c.K(f2, i12);
                        frameLayout.setBackground(Z);
                        r1c.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(ulcVar.getContext());
                        textView3.setTypeface(bm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        vu8.y(textView3, i12, null, null, 2131743378);
                        frameLayout.addView(textView3, o6f.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, o6f.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        l61 l61Var = new l61(null, ulcVar.getContext(), true);
                        l61Var.setRoundRadius(24);
                        cdf.b(l61Var, 0.02f, 1.5f);
                        l61Var.i(wi6.M0(2131749220, null), false, true);
                        linearLayout.addView(l61Var, o6f.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        ry0 g = nu9.g(1, null, ulcVar.getContext(), false);
                        g.N = linearLayout;
                        g.show();
                        g.b0 = false;
                        g.c0 = false;
                        ey0 ey0Var = new ey0(g, (byte) 5);
                        bm.r(l61Var.K);
                        l61Var.setCountFilled(false);
                        l61Var.J = 5;
                        l61Var.c(5, false);
                        l61Var.setShowZero(false);
                        f41 f41Var = new f41(l61Var, ey0Var, (byte) 3);
                        l61Var.K = f41Var;
                        bm.h3(f41Var, 1000L);
                        l61Var.setOnClickListener(new sub(l61Var, g, (byte) 9));
                    } else {
                        m0c.x(null, 2131743356, new j41(u21.a(ulcVar.getContext()), null), null);
                    }
                }
                ulcVar.e.a(false, true);
                pk7.u1(i3).T1().a();
                return;
            case 6:
                cqc cqcVar = (cqc) obj2;
                Long l = (Long) obj;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = pk7.u1(i3).Z1(l);
                }
                cqcVar.a(user);
                return;
            default:
                m8d m8dVar = (m8d) obj2;
                String str3 = (String) obj;
                if (!m8dVar.r && i3 == m8dVar.K) {
                    m8dVar.F = 0;
                    m8dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    m8dVar.y = str;
                    l61 l61Var2 = m8dVar.a0;
                    if (l61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        l61Var2.setEnabled(z2);
                    }
                    m8dVar.a.g3.O(true);
                    return;
                }
                return;
        }
    }

    public qr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
