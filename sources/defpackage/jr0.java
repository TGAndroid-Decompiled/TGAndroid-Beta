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
public final class jr0 implements rfc {
    public final byte a;
    public final int b;
    public final Object c;

    public jr0(int i, Object obj, byte b) {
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
                    ye7 t1 = ye7.t1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = t1.r1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(t1.r1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new qm(nec.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                t52 t52Var = (t52) obj2;
                t52Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = hm.b0(t52Var.i0.getLatitude());
                tL_messageMediaGeoLive.geo._long = hm.b0(t52Var.i0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                t52Var.o0.b(tL_messageMediaGeoLive, t52Var.p0, true, 0, ((Long) obj).longValue());
                t52Var.b.a(true);
                return;
            case 2:
                rl7 rl7Var = (rl7) obj2;
                View view = (View) obj;
                wa waVar = rl7Var.b;
                if (view instanceof ql7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    ebc G = waVar.g3.G(S);
                    if (G != null) {
                        ql7 ql7Var = (ql7) view;
                        ql7Var.setPosition(rl7Var.c(S));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ql7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ap8 ap8Var = (ap8) obj2;
                int[] iArr = (int[]) obj;
                zab zabVar = ap8Var.d;
                int i4 = iArr[0];
                ap8Var.V = i4;
                zabVar.A0 = i4;
                int i5 = iArr[1];
                ap8Var.W = i5;
                zabVar.B0 = i5;
                ap8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                ap8Var.invalidate();
                mhc mhcVar = ap8Var.n;
                if (mhcVar != null) {
                    int i6 = ap8Var.V;
                    int i7 = ap8Var.W;
                    vg4 vg4Var = mhcVar.b;
                    if (vg4Var == null) {
                        mhcVar.n = i6;
                        mhcVar.r = i7;
                    } else {
                        vg4Var.f(i6, i7);
                    }
                }
                kb8 kb8Var = ap8Var.s;
                if (kb8Var != null) {
                    int i8 = ap8Var.V;
                    int i9 = ap8Var.W;
                    vg4 vg4Var2 = kb8Var.m0;
                    if (vg4Var2 != null) {
                        vg4Var2.f(i8, i9);
                        return;
                    }
                    kb8Var.K0 = i8;
                    kb8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                m39 m39Var = (m39) ((eq8) obj2).b;
                m39Var.e0();
                i = ((e) m39Var).currentAccount;
                q39.f(i).k(i3, (String) obj);
                return;
            case 5:
                zbc zbcVar = (zbc) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                zbcVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(zbcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(zbcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624050, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int L = hm.L(80.0f);
                        int i10 = brb.I6;
                        ShapeDrawable K = brb.K(L, brb.w0(null, i10, false));
                        wrb M = asb.M(i10);
                        imageView.setBackground(K);
                        asb.j(imageView, K, M, null, null);
                        linearLayout.addView((View) imageView, dve.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(zbcVar.getContext());
                        textView.setTypeface(hm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(nd6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        asb.X(textView, brb.j5, null);
                        linearLayout.addView(textView, dve.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(zbcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(nd6.a0(null, null, 2131743528, zbc.a((wbc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = b10.l(str2, "• ");
                                l.append(zbc.a((wbc) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(nd6.a0(null, null, 2131743529, str2));
                        }
                        asb.X(textView2, brb.j5, null);
                        linearLayout.addView(textView2, dve.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(zbcVar.getContext());
                        frameLayout.setPadding(hm.L(24.0f), hm.L(10.0f), hm.L(24.0f), hm.L(10.0f));
                        int L2 = hm.L(12.0f);
                        int i12 = brb.q7;
                        int w0 = brb.w0(null, i12, false);
                        float f2 = 0.15f;
                        if (brb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = brb.b0(L2, brb.p1(f, w0));
                        if (brb.I.o()) {
                            f2 = 0.2f;
                        }
                        wrb K2 = asb.K(f2, i12);
                        frameLayout.setBackground(b0);
                        asb.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(zbcVar.getContext());
                        textView3.setTypeface(hm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        um8.x(textView3, i12, null, null, 2131743524);
                        frameLayout.addView(textView3, dve.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, dve.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        c61 c61Var = new c61(null, zbcVar.getContext(), true);
                        c61Var.setRoundRadius(24);
                        s1f.b(c61Var, 0.02f, 1.5f);
                        c61Var.i(nd6.M0(2131749270, null), false, true);
                        linearLayout.addView(c61Var, dve.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        my0 h = mk9.h(1, null, zbcVar.getContext(), false);
                        h.O = linearLayout;
                        h.show();
                        h.c0 = false;
                        h.d0 = false;
                        zx0 zx0Var = new zx0(h, (byte) 5);
                        hm.r(c61Var.K);
                        c61Var.setCountFilled(false);
                        c61Var.J = 5;
                        c61Var.c(5, false);
                        c61Var.setShowZero(false);
                        z31 z31Var = new z31(c61Var, zx0Var, (byte) 3);
                        c61Var.K = z31Var;
                        hm.d3(z31Var, 1000L);
                        c61Var.setOnClickListener(new jmb((byte) 6, h, c61Var));
                    } else {
                        yqb.x(null, 2131743502, new d41(o21.a(zbcVar.getContext()), null), null);
                    }
                }
                zbcVar.e.a(false, true);
                ye7.t1(i3).S1().a();
                return;
            case 6:
                rfc rfcVar = (rfc) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = ye7.t1(i3).Y1(l2);
                }
                rfcVar.a(user);
                return;
            default:
                rxc rxcVar = (rxc) obj2;
                String str3 = (String) obj;
                if (!rxcVar.r && i3 == rxcVar.K) {
                    rxcVar.F = 0;
                    rxcVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    rxcVar.y = str;
                    c61 c61Var2 = rxcVar.a0;
                    if (c61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        c61Var2.setEnabled(z2);
                    }
                    rxcVar.a.g3.O(true);
                    return;
                }
                return;
        }
    }

    public jr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
