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
public final class gr0 implements qic {
    public final byte a;
    public final int b;
    public final Object c;

    public gr0(int i, Object obj, byte b) {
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
                    zg7 s1 = zg7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new xl(mhc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                c62 c62Var = (c62) obj2;
                c62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = ol.c0(c62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = ol.c0(c62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                c62Var.F0.b(tL_messageMediaGeoLive, c62Var.G0, true, 0, ((Long) obj).longValue());
                c62Var.d.W(true);
                return;
            case 2:
                on7 on7Var = (on7) obj2;
                View view = (View) obj;
                wa waVar = on7Var.b;
                if (view instanceof nn7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    cec G = waVar.g3.G(S);
                    if (G != null) {
                        nn7 nn7Var = (nn7) view;
                        nn7Var.setPosition(on7Var.c(S));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nn7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                tr8 tr8Var = (tr8) obj2;
                int[] iArr = (int[]) obj;
                wdb wdbVar = tr8Var.d;
                int i4 = iArr[0];
                tr8Var.V = i4;
                wdbVar.A0 = i4;
                int i5 = iArr[1];
                tr8Var.W = i5;
                wdbVar.B0 = i5;
                tr8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                tr8Var.invalidate();
                lkc lkcVar = tr8Var.n;
                if (lkcVar != null) {
                    int i6 = tr8Var.V;
                    int i7 = tr8Var.W;
                    mi4 mi4Var = lkcVar.b;
                    if (mi4Var == null) {
                        lkcVar.n = i6;
                        lkcVar.r = i7;
                    } else {
                        mi4Var.f(i6, i7);
                    }
                }
                ce8 ce8Var = tr8Var.s;
                if (ce8Var != null) {
                    int i8 = tr8Var.V;
                    int i9 = tr8Var.W;
                    mi4 mi4Var2 = ce8Var.m0;
                    if (mi4Var2 != null) {
                        mi4Var2.f(i8, i9);
                        return;
                    }
                    ce8Var.K0 = i8;
                    ce8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                h69 h69Var = (h69) ((bt8) obj2).b;
                h69Var.e0();
                i = ((e) h69Var).currentAccount;
                l69.f(i).k(i3, (String) obj);
                return;
            case 5:
                xec xecVar = (xec) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                xecVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(xecVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(xecVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624050, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = ol.M(80.0f);
                        int i10 = xtb.I6;
                        ShapeDrawable K = xtb.K(M, xtb.w0(null, i10, false));
                        rub M2 = vub.M(i10);
                        imageView.setBackground(K);
                        vub.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, tye.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(xecVar.getContext());
                        textView.setTypeface(ol.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(pf6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        vub.X(textView, xtb.j5, null);
                        linearLayout.addView(textView, tye.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(xecVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(pf6.a0(null, null, 2131743546, xec.a((uec) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = z00.l(str2, "• ");
                                l.append(xec.a((uec) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(pf6.a0(null, null, 2131743547, str2));
                        }
                        vub.X(textView2, xtb.j5, null);
                        linearLayout.addView(textView2, tye.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(xecVar.getContext());
                        frameLayout.setPadding(ol.M(24.0f), ol.M(10.0f), ol.M(24.0f), ol.M(10.0f));
                        int M3 = ol.M(12.0f);
                        int i12 = xtb.q7;
                        int w0 = xtb.w0(null, i12, false);
                        float f2 = 0.15f;
                        if (xtb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = xtb.b0(M3, xtb.p1(f, w0));
                        if (xtb.I.o()) {
                            f2 = 0.2f;
                        }
                        rub K2 = vub.K(f2, i12);
                        frameLayout.setBackground(b0);
                        vub.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(xecVar.getContext());
                        textView3.setTypeface(ol.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        op8.x(textView3, i12, null, null, 2131743542);
                        frameLayout.addView(textView3, tye.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, tye.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        a61 a61Var = new a61(null, xecVar.getContext(), true);
                        a61Var.setRoundRadius(24);
                        e5f.b(a61Var, 0.02f, 1.5f);
                        a61Var.i(pf6.M0(2131749294, null), false, true);
                        linearLayout.addView(a61Var, tye.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        ky0 h = dn9.h(1, null, xecVar.getContext(), false);
                        h.N = linearLayout;
                        h.show();
                        h.b0 = false;
                        h.c0 = false;
                        xx0 xx0Var = new xx0(h, (byte) 5);
                        ol.r(a61Var.K);
                        a61Var.setCountFilled(false);
                        a61Var.J = 5;
                        a61Var.c(5, false);
                        a61Var.setShowZero(false);
                        x31 x31Var = new x31(a61Var, xx0Var, (byte) 2);
                        a61Var.K = x31Var;
                        ol.e3(x31Var, 1000L);
                        a61Var.setOnClickListener(new aob(a61Var, h, (byte) 8));
                    } else {
                        utb.x(null, 2131743520, new b41(m21.a(xecVar.getContext()), null), null);
                    }
                }
                xecVar.e.a(false, true);
                zg7.s1(i3).R1().a();
                return;
            case 6:
                qic qicVar = (qic) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = zg7.s1(i3).X1(l2);
                }
                qicVar.a(user);
                return;
            default:
                s0d s0dVar = (s0d) obj2;
                String str3 = (String) obj;
                if (!s0dVar.r && i3 == s0dVar.K) {
                    s0dVar.F = 0;
                    s0dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    s0dVar.y = str;
                    a61 a61Var2 = s0dVar.a0;
                    if (a61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        a61Var2.setEnabled(z2);
                    }
                    s0dVar.a.g3.O(true);
                    return;
                }
                return;
        }
    }

    public gr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
