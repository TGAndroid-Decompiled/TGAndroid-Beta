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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class uq0 implements vhc {
    public final byte a;
    public final int b;
    public final Object c;

    public uq0(int i, Object obj, byte b) {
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
                    fg7 s1 = fg7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new pl(rgc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                p52 p52Var = (p52) obj2;
                p52Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = gl.c0(p52Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = gl.c0(p52Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                p52Var.F0.b(tL_messageMediaGeoLive, p52Var.G0, true, 0, ((Long) obj).longValue());
                p52Var.d.W(true);
                return;
            case 2:
                ym7 ym7Var = (ym7) obj2;
                View view = (View) obj;
                va vaVar = ym7Var.b;
                if (view instanceof xm7) {
                    vaVar.getClass();
                    int S = RecyclerView.S(view);
                    hdc G = vaVar.g3.G(S);
                    if (G != null) {
                        xm7 xm7Var = (xm7) view;
                        xm7Var.setPosition(ym7Var.c(S));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        xm7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                er8 er8Var = (er8) obj2;
                int[] iArr = (int[]) obj;
                ddb ddbVar = er8Var.d;
                int i4 = iArr[0];
                er8Var.V = i4;
                ddbVar.A0 = i4;
                int i5 = iArr[1];
                er8Var.W = i5;
                ddbVar.B0 = i5;
                er8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                er8Var.invalidate();
                rjc rjcVar = er8Var.n;
                if (rjcVar != null) {
                    int i6 = er8Var.V;
                    int i7 = er8Var.W;
                    qh4 qh4Var = rjcVar.b;
                    if (qh4Var == null) {
                        rjcVar.n = i6;
                        rjcVar.r = i7;
                    } else {
                        qh4Var.f(i6, i7);
                    }
                }
                md8 md8Var = er8Var.s;
                if (md8Var != null) {
                    int i8 = er8Var.V;
                    int i9 = er8Var.W;
                    qh4 qh4Var2 = md8Var.m0;
                    if (qh4Var2 != null) {
                        qh4Var2.f(i8, i9);
                        return;
                    }
                    md8Var.K0 = i8;
                    md8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                p59 p59Var = (p59) ((ms8) obj2).b;
                p59Var.e0();
                i = ((e) p59Var).currentAccount;
                t59.f(i).k(i3, (String) obj);
                return;
            case 5:
                cec cecVar = (cec) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                cecVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(cecVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(cecVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624050, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = gl.M(80.0f);
                        int i10 = etb.I6;
                        ShapeDrawable K = etb.K(M, etb.w0(null, i10, false));
                        ytb M2 = cub.M(i10);
                        imageView.setBackground(K);
                        cub.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, vxe.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(cecVar.getContext());
                        textView.setTypeface(gl.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(ue6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        cub.X(textView, etb.j5, null);
                        linearLayout.addView(textView, vxe.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(cecVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(ue6.a0(null, null, 2131743547, cec.a((zdc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = m00.l(str2, "• ");
                                l.append(cec.a((zdc) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(ue6.a0(null, null, 2131743548, str2));
                        }
                        cub.X(textView2, etb.j5, null);
                        linearLayout.addView(textView2, vxe.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(cecVar.getContext());
                        frameLayout.setPadding(gl.M(24.0f), gl.M(10.0f), gl.M(24.0f), gl.M(10.0f));
                        int M3 = gl.M(12.0f);
                        int i12 = etb.q7;
                        int w0 = etb.w0(null, i12, false);
                        float f2 = 0.15f;
                        if (etb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = etb.b0(M3, etb.p1(f, w0));
                        if (etb.I.o()) {
                            f2 = 0.2f;
                        }
                        ytb K2 = cub.K(f2, i12);
                        frameLayout.setBackground(b0);
                        cub.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(cecVar.getContext());
                        textView3.setTypeface(gl.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        zo8.x(textView3, i12, null, null, 2131743543);
                        frameLayout.addView(textView3, vxe.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, vxe.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        o51 o51Var = new o51(null, cecVar.getContext(), true);
                        o51Var.setRoundRadius(24);
                        g4f.b(o51Var, 0.02f, 1.5f);
                        o51Var.i(ue6.M0(2131749294, null), false, true);
                        linearLayout.addView(o51Var, vxe.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        yx0 h = nm9.h(1, null, cecVar.getContext(), false);
                        h.N = linearLayout;
                        h.show();
                        h.b0 = false;
                        h.c0 = false;
                        lx0 lx0Var = new lx0(h, (byte) 5);
                        gl.r(o51Var.K);
                        o51Var.setCountFilled(false);
                        o51Var.J = 5;
                        o51Var.c(5, false);
                        o51Var.setShowZero(false);
                        l31 l31Var = new l31(o51Var, lx0Var, (byte) 2);
                        o51Var.K = l31Var;
                        gl.e3(l31Var, 1000L);
                        o51Var.setOnClickListener(new hnb(o51Var, h, (byte) 8));
                    } else {
                        psb.y(null, 2131743521, new p31(a21.a(cecVar.getContext()), null), null);
                    }
                }
                cecVar.e.a(false, true);
                fg7.s1(i3).R1().a();
                return;
            case 6:
                vhc vhcVar = (vhc) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = fg7.s1(i3).X1(l2);
                }
                vhcVar.a(user);
                return;
            default:
                xzc xzcVar = (xzc) obj2;
                String str3 = (String) obj;
                if (!xzcVar.r && i3 == xzcVar.K) {
                    xzcVar.F = 0;
                    xzcVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    xzcVar.y = str;
                    o51 o51Var2 = xzcVar.a0;
                    if (o51Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        o51Var2.setEnabled(z2);
                    }
                    xzcVar.a.g3.O(true);
                    return;
                }
                return;
        }
    }

    public uq0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
