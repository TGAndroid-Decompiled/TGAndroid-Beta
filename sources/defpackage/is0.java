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
public final class is0 implements yvc {
    public final byte a;
    public final int b;
    public final Object c;

    public is0(int i, Object obj, byte b) {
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
                    ep7 s1 = ep7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj2));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new lm(muc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                k72 k72Var = (k72) this.c;
                int i4 = this.b;
                k72Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = cm.c0(k72Var.C0.getLatitude());
                tL_messageMediaGeoLive.geo._long = cm.c0(k72Var.C0.getLongitude());
                tL_messageMediaGeoLive.period = i4;
                k72Var.I0.b(tL_messageMediaGeoLive, k72Var.J0, true, 0, ((Long) obj).longValue());
                k72Var.d.V(true);
                return;
            case 2:
                aw7 aw7Var = (aw7) this.c;
                int i5 = this.b;
                View view = (View) obj;
                za zaVar = aw7Var.b;
                if (view instanceof zv7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    zqc G = zaVar.k3.G(U);
                    if (G != null) {
                        zv7 zv7Var = (zv7) view;
                        zv7Var.setPosition(aw7Var.c(U));
                        if (i5 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zv7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i6 = this.b;
                pp4 pp4Var = (pp4) this.c;
                nr7 nr7Var = (nr7) obj;
                if (nr7Var != null && !nr7Var.a.isEmpty()) {
                    Utilities.e.b(new rh5(nr7Var, i6, pp4Var, (byte) 18));
                    return;
                } else {
                    pz7.Q0(i6, pp4Var, nr7Var, null);
                    return;
                }
            case 4:
                f29 f29Var = (f29) this.c;
                int i7 = this.b;
                int[] iArr = (int[]) obj;
                aqb aqbVar = f29Var.d;
                int i8 = iArr[0];
                f29Var.b0 = i8;
                aqbVar.A0 = i8;
                int i9 = iArr[1];
                f29Var.c0 = i9;
                aqbVar.B0 = i9;
                f29Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i7, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                f29Var.invalidate();
                xxc xxcVar = f29Var.n;
                if (xxcVar != null) {
                    int i10 = f29Var.b0;
                    int i11 = f29Var.c0;
                    gn4 gn4Var = xxcVar.b;
                    if (gn4Var == null) {
                        xxcVar.n = i10;
                        xxcVar.r = i11;
                    } else {
                        gn4Var.f(i10, i11);
                    }
                }
                ko8 ko8Var = f29Var.s;
                if (ko8Var != null) {
                    int i12 = f29Var.b0;
                    int i13 = f29Var.c0;
                    gn4 gn4Var2 = ko8Var.p0;
                    if (gn4Var2 != null) {
                        gn4Var2.f(i12, i13);
                        return;
                    }
                    ko8Var.N0 = i12;
                    ko8Var.O0 = i13;
                    return;
                }
                return;
            case 5:
                xg9 xg9Var = (xg9) ((h39) this.c).b;
                xg9Var.l0();
                i = ((e) xg9Var).currentAccount;
                bh9.f(i).k(this.b, (String) obj);
                return;
            case 6:
                vrc vrcVar = (vrc) this.c;
                int i14 = this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                vrcVar.getClass();
                if (LaunchActivity.I1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(vrcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(vrcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624065, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = cm.M(80.0f);
                        int i15 = j6c.C6;
                        ShapeDrawable H = j6c.H(M, j6c.v0(null, i15, false));
                        i7c M2 = m7c.M(i15);
                        imageView.setBackground(H);
                        m7c.j(imageView, H, M2, null, null);
                        linearLayout.addView((View) imageView, zdf.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(vrcVar.getContext());
                        textView.setTypeface(cm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(on6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        m7c.X(textView, j6c.d5, null);
                        linearLayout.addView(textView, zdf.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(vrcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(on6.a0(null, null, 2131743427, vrc.a((rrc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i16 = 0; i16 < Math.min(arrayList2.size(), 10); i16++) {
                                StringBuilder l = y40.l(str2, "• ");
                                l.append(vrc.a((rrc) arrayList2.get(i16)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(on6.a0(null, null, 2131743428, str2));
                        }
                        m7c.X(textView2, j6c.d5, null);
                        linearLayout.addView(textView2, zdf.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(vrcVar.getContext());
                        frameLayout.setPadding(cm.M(24.0f), cm.M(10.0f), cm.M(24.0f), cm.M(10.0f));
                        int M3 = cm.M(12.0f);
                        int i17 = j6c.k7;
                        int v0 = j6c.v0(null, i17, false);
                        float f2 = 0.15f;
                        if (j6c.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Y = j6c.Y(M3, j6c.p1(f, v0));
                        if (j6c.I.o()) {
                            f2 = 0.2f;
                        }
                        i7c K = m7c.K(f2, i17);
                        frameLayout.setBackground(Y);
                        m7c.j(frameLayout, Y, K, null, null);
                        TextView textView3 = new TextView(vrcVar.getContext());
                        textView3.setTypeface(cm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        wz8.y(textView3, i17, null, null, 2131743423);
                        frameLayout.addView(textView3, zdf.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, zdf.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        f71 f71Var = new f71(null, vrcVar.getContext(), true);
                        f71Var.setRoundRadius(24);
                        nkf.b(f71Var, 0.02f, 1.5f);
                        f71Var.i(on6.M0(2131749233, null), false, true);
                        linearLayout.addView(f71Var, zdf.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        jz0 i18 = le9.i(1, null, vrcVar.getContext(), false);
                        i18.Q = linearLayout;
                        i18.show();
                        i18.e0 = false;
                        i18.f0 = false;
                        wy0 wy0Var = new wy0(i18, (byte) 6);
                        cm.r(f71Var.N);
                        f71Var.setCountFilled(false);
                        f71Var.M = 5;
                        f71Var.c(5, false);
                        f71Var.setShowZero(false);
                        m21 m21Var = new m21(f71Var, wy0Var, (byte) 4);
                        f71Var.N = m21Var;
                        cm.g3(m21Var, 1000L);
                        f71Var.setOnClickListener(new n0c(f71Var, i18, (byte) 9));
                    } else {
                        cyb.v(null, 2131743401, new d51(p31.a(vrcVar.getContext()), null), null);
                    }
                }
                vrcVar.e.a(false, true);
                ep7.s1(i14).R1().a();
                return;
            case 7:
                int i19 = this.b;
                yvc yvcVar = (yvc) this.c;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = ep7.s1(i19).X1(l2);
                }
                yvcVar.a(user);
                return;
            default:
                nfd nfdVar = (nfd) this.c;
                int i20 = this.b;
                String str3 = (String) obj;
                if (!nfdVar.r && i20 == nfdVar.N) {
                    nfdVar.I = 0;
                    nfdVar.P = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    nfdVar.y = str;
                    f71 f71Var2 = nfdVar.d0;
                    if (f71Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        f71Var2.setEnabled(z2);
                    }
                    nfdVar.a.k3.O(true);
                    return;
                }
                return;
        }
    }

    public is0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
