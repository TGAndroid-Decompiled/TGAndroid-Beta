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
public final class jq0 implements ngc {
    public final byte a;
    public final int b;
    public final Object c;

    public jq0(int i, Object obj, byte b) {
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
                    ef7 s1 = ef7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new ql(jfc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                x42 x42Var = (x42) obj2;
                x42Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = hl.c0(x42Var.i0.getLatitude());
                tL_messageMediaGeoLive.geo._long = hl.c0(x42Var.i0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                x42Var.o0.b(tL_messageMediaGeoLive, x42Var.p0, true, 0, ((Long) obj).longValue());
                x42Var.b.a(true);
                return;
            case 2:
                yl7 yl7Var = (yl7) obj2;
                View view = (View) obj;
                wa waVar = yl7Var.b;
                if (view instanceof xl7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    acc G = waVar.g3.G(S);
                    if (G != null) {
                        xl7 xl7Var = (xl7) view;
                        xl7Var.setPosition(yl7Var.c(S));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        xl7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zp8 zp8Var = (zp8) obj2;
                int[] iArr = (int[]) obj;
                zbb zbbVar = zp8Var.d;
                int i4 = iArr[0];
                zp8Var.V = i4;
                zbbVar.A0 = i4;
                int i5 = iArr[1];
                zp8Var.W = i5;
                zbbVar.B0 = i5;
                zp8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                zp8Var.invalidate();
                jic jicVar = zp8Var.n;
                if (jicVar != null) {
                    int i6 = zp8Var.V;
                    int i7 = zp8Var.W;
                    ug4 ug4Var = jicVar.b;
                    if (ug4Var == null) {
                        jicVar.n = i6;
                        jicVar.r = i7;
                    } else {
                        ug4Var.f(i6, i7);
                    }
                }
                hc8 hc8Var = zp8Var.s;
                if (hc8Var != null) {
                    int i8 = zp8Var.V;
                    int i9 = zp8Var.W;
                    ug4 ug4Var2 = hc8Var.m0;
                    if (ug4Var2 != null) {
                        ug4Var2.f(i8, i9);
                        return;
                    }
                    hc8Var.K0 = i8;
                    hc8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                l49 l49Var = (l49) ((fr8) obj2).b;
                l49Var.d0();
                i = ((e) l49Var).currentAccount;
                p49.f(i).k(i3, (String) obj);
                return;
            case 5:
                vcc vccVar = (vcc) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                vccVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(vccVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(vccVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624050, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = hl.M(80.0f);
                        int i10 = xrb.I6;
                        ShapeDrawable K = xrb.K(M, xrb.w0(null, i10, false));
                        rsb M2 = vsb.M(i10);
                        imageView.setBackground(K);
                        vsb.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, rwe.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(vccVar.getContext());
                        textView.setTypeface(hl.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(xd6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        vsb.X(textView, xrb.j5, null);
                        linearLayout.addView(textView, rwe.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(vccVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(xd6.a0(null, null, 2131743552, vcc.a((scc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = b00.l(str2, "• ");
                                l.append(vcc.a((scc) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(xd6.a0(null, null, 2131743553, str2));
                        }
                        vsb.X(textView2, xrb.j5, null);
                        linearLayout.addView(textView2, rwe.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(vccVar.getContext());
                        frameLayout.setPadding(hl.M(24.0f), hl.M(10.0f), hl.M(24.0f), hl.M(10.0f));
                        int M3 = hl.M(12.0f);
                        int i12 = xrb.q7;
                        int w0 = xrb.w0(null, i12, false);
                        float f2 = 0.15f;
                        if (xrb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = xrb.b0(M3, xrb.p1(f, w0));
                        if (xrb.I.o()) {
                            f2 = 0.2f;
                        }
                        rsb K2 = vsb.K(f2, i12);
                        frameLayout.setBackground(b0);
                        vsb.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(vccVar.getContext());
                        textView3.setTypeface(hl.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        tn8.x(textView3, i12, null, null, 2131743548);
                        frameLayout.addView(textView3, rwe.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, rwe.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        d51 d51Var = new d51(null, vccVar.getContext(), true);
                        d51Var.setRoundRadius(24);
                        c3f.b(d51Var, 0.02f, 1.5f);
                        d51Var.i(xd6.M0(2131749294, null), false, true);
                        linearLayout.addView(d51Var, rwe.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        nx0 h = jl9.h(1, null, vccVar.getContext(), false);
                        h.O = linearLayout;
                        h.show();
                        h.c0 = false;
                        h.d0 = false;
                        ax0 ax0Var = new ax0(h, (byte) 5);
                        hl.r(d51Var.K);
                        d51Var.setCountFilled(false);
                        d51Var.J = 5;
                        d51Var.c(5, false);
                        d51Var.setShowZero(false);
                        a31 a31Var = new a31(d51Var, ax0Var, (byte) 2);
                        d51Var.K = a31Var;
                        hl.e3(a31Var, 1000L);
                        d51Var.setOnClickListener(new anb(d51Var, h, (byte) 7));
                    } else {
                        irb.y(null, 2131743526, new e31(p11.a(vccVar.getContext()), null), null);
                    }
                }
                vccVar.e.a(false, true);
                ef7.s1(i3).R1().a();
                return;
            case 6:
                ngc ngcVar = (ngc) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = ef7.s1(i3).X1(l2);
                }
                ngcVar.a(user);
                return;
            default:
                syc sycVar = (syc) obj2;
                String str3 = (String) obj;
                if (!sycVar.r && i3 == sycVar.K) {
                    sycVar.F = 0;
                    sycVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    sycVar.y = str;
                    d51 d51Var2 = sycVar.a0;
                    if (d51Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        d51Var2.setEnabled(z2);
                    }
                    sycVar.a.g3.O(true);
                    return;
                }
                return;
        }
    }

    public jq0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
