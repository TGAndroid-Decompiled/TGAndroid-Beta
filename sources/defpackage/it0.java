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
public final class it0 implements kyc {
    public final byte a;
    public final int b;
    public final Object c;

    public it0(int i, Object obj, byte b) {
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
                    pq7 v1 = pq7.v1(i3);
                    TLMethod_messages_inviteUsersToBot tLMethod_messages_inviteUsersToBot = new TLMethod_messages_inviteUsersToBot();
                    tLMethod_messages_inviteUsersToBot.bot = v1.t1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tLMethod_messages_inviteUsersToBot.users.add(v1.t1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_inviteUsersToBot, new ln(uwc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                h82 h82Var = (h82) obj2;
                h82Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = cn.c0(h82Var.C0.getLatitude());
                tL_messageMediaGeoLive.geo._long = cn.c0(h82Var.C0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                h82Var.I0.b(tL_messageMediaGeoLive, h82Var.J0, true, 0, ((Long) obj).longValue());
                h82Var.d.V(true);
                return;
            case 2:
                lx7 lx7Var = (lx7) obj2;
                View view = (View) obj;
                za zaVar = lx7Var.b;
                if (view instanceof kx7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    htc G = zaVar.j3.G(U);
                    if (G != null) {
                        kx7 kx7Var = (kx7) view;
                        kx7Var.setPosition(lx7Var.c(U));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        kx7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                s39 s39Var = (s39) obj2;
                int[] iArr = (int[]) obj;
                bsb bsbVar = s39Var.d;
                int i4 = iArr[0];
                s39Var.b0 = i4;
                bsbVar.A0 = i4;
                int i5 = iArr[1];
                s39Var.c0 = i5;
                bsbVar.B0 = i5;
                s39Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                s39Var.invalidate();
                j0d j0dVar = s39Var.n;
                if (j0dVar != null) {
                    int i6 = s39Var.b0;
                    int i7 = s39Var.c0;
                    ko4 ko4Var = j0dVar.b;
                    if (ko4Var == null) {
                        j0dVar.n = i6;
                        j0dVar.r = i7;
                    } else {
                        ko4Var.f(i6, i7);
                    }
                }
                wp8 wp8Var = s39Var.s;
                if (wp8Var != null) {
                    int i8 = s39Var.b0;
                    int i9 = s39Var.c0;
                    ko4 ko4Var2 = wp8Var.p0;
                    if (ko4Var2 != null) {
                        ko4Var2.f(i8, i9);
                        return;
                    }
                    wp8Var.N0 = i8;
                    wp8Var.O0 = i9;
                    return;
                }
                return;
            case 4:
                ri9 ri9Var = (ri9) ((v49) obj2).b;
                ri9Var.l0();
                i = ((e) ri9Var).currentAccount;
                vi9.f(i).k(i3, (String) obj);
                return;
            case 5:
                duc ducVar = (duc) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ducVar.getClass();
                if (LaunchActivity.L1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(ducVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(ducVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624066, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = cn.M(80.0f);
                        int i10 = l8c.C6;
                        ShapeDrawable I = l8c.I(M, l8c.v0(null, i10, false));
                        j9c M2 = n9c.M(i10);
                        imageView.setBackground(I);
                        n9c.j(imageView, I, M2, null, null);
                        linearLayout.addView((View) imageView, mgf.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(ducVar.getContext());
                        textView.setTypeface(cn.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(xo6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        n9c.X(textView, l8c.d5, null);
                        linearLayout.addView(textView, mgf.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(ducVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(xo6.a0(null, null, 2131743351, duc.a((ztc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = y50.l(str2, "• ");
                                l.append(duc.a((ztc) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(xo6.a0(null, null, 2131743352, str2));
                        }
                        n9c.X(textView2, l8c.d5, null);
                        linearLayout.addView(textView2, mgf.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(ducVar.getContext());
                        frameLayout.setPadding(cn.M(24.0f), cn.M(10.0f), cn.M(24.0f), cn.M(10.0f));
                        int M3 = cn.M(12.0f);
                        int i12 = l8c.k7;
                        int v0 = l8c.v0(null, i12, false);
                        float f2 = 0.15f;
                        if (l8c.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Z = l8c.Z(M3, l8c.q1(f, v0));
                        if (l8c.I.o()) {
                            f2 = 0.2f;
                        }
                        j9c K = n9c.K(f2, i12);
                        frameLayout.setBackground(Z);
                        n9c.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(ducVar.getContext());
                        textView3.setTypeface(cn.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        j19.y(textView3, i12, null, null, 2131743347);
                        frameLayout.addView(textView3, mgf.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, mgf.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        f81 f81Var = new f81(null, ducVar.getContext(), true);
                        f81Var.setRoundRadius(24);
                        anf.b(f81Var, 0.02f, 1.5f);
                        f81Var.i(xo6.M0(2131749187, null), false, true);
                        linearLayout.addView(f81Var, mgf.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        i01 h = dg9.h(1, null, ducVar.getContext(), false);
                        h.Q = linearLayout;
                        h.show();
                        h.e0 = false;
                        h.f0 = false;
                        vz0 vz0Var = new vz0(h, (byte) 5);
                        cn.r(f81Var.N);
                        f81Var.setCountFilled(false);
                        f81Var.M = 5;
                        f81Var.c(5, false);
                        f81Var.setShowZero(false);
                        h31 h31Var = new h31(f81Var, vz0Var, (byte) 5);
                        f81Var.N = h31Var;
                        cn.h3(h31Var, 1000L);
                        f81Var.setOnClickListener(new o2c(f81Var, h, (byte) 9));
                    } else {
                        xyb.v(null, 2131743325, new d61(p41.a(ducVar.getContext()), null), null);
                    }
                }
                ducVar.e.a(false, true);
                pq7.v1(i3).U1().a();
                return;
            case 6:
                kyc kycVar = (kyc) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = pq7.v1(i3).a2(l2);
                }
                kycVar.a(user);
                return;
            default:
                cid cidVar = (cid) obj2;
                String str3 = (String) obj;
                if (!cidVar.r && i3 == cidVar.N) {
                    cidVar.I = 0;
                    cidVar.P = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    cidVar.y = str;
                    f81 f81Var2 = cidVar.d0;
                    if (f81Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        f81Var2.setEnabled(z2);
                    }
                    cidVar.a.j3.O(true);
                    return;
                }
                return;
        }
    }

    public it0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
