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
public final class gr0 implements pic {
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
                    yg7 s1 = yg7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new xl(lhc.r(user2), arrayList));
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
                nn7 nn7Var = (nn7) obj2;
                View view = (View) obj;
                wa waVar = nn7Var.b;
                if (view instanceof mn7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    bec G = waVar.g3.G(S);
                    if (G != null) {
                        mn7 mn7Var = (mn7) view;
                        mn7Var.setPosition(nn7Var.c(S));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mn7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                sr8 sr8Var = (sr8) obj2;
                int[] iArr = (int[]) obj;
                vdb vdbVar = sr8Var.d;
                int i4 = iArr[0];
                sr8Var.V = i4;
                vdbVar.A0 = i4;
                int i5 = iArr[1];
                sr8Var.W = i5;
                vdbVar.B0 = i5;
                sr8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                sr8Var.invalidate();
                kkc kkcVar = sr8Var.n;
                if (kkcVar != null) {
                    int i6 = sr8Var.V;
                    int i7 = sr8Var.W;
                    li4 li4Var = kkcVar.b;
                    if (li4Var == null) {
                        kkcVar.n = i6;
                        kkcVar.r = i7;
                    } else {
                        li4Var.f(i6, i7);
                    }
                }
                be8 be8Var = sr8Var.s;
                if (be8Var != null) {
                    int i8 = sr8Var.V;
                    int i9 = sr8Var.W;
                    li4 li4Var2 = be8Var.m0;
                    if (li4Var2 != null) {
                        li4Var2.f(i8, i9);
                        return;
                    }
                    be8Var.K0 = i8;
                    be8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                g69 g69Var = (g69) ((at8) obj2).b;
                g69Var.e0();
                i = ((e) g69Var).currentAccount;
                k69.f(i).k(i3, (String) obj);
                return;
            case 5:
                wec wecVar = (wec) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                wecVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(wecVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(wecVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624050, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = ol.M(80.0f);
                        int i10 = wtb.I6;
                        ShapeDrawable K = wtb.K(M, wtb.w0(null, i10, false));
                        qub M2 = uub.M(i10);
                        imageView.setBackground(K);
                        uub.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, sye.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(wecVar.getContext());
                        textView.setTypeface(ol.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(of6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        uub.X(textView, wtb.j5, null);
                        linearLayout.addView(textView, sye.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(wecVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(of6.a0(null, null, 2131743546, wec.a((tec) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = z00.l(str2, "• ");
                                l.append(wec.a((tec) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(of6.a0(null, null, 2131743547, str2));
                        }
                        uub.X(textView2, wtb.j5, null);
                        linearLayout.addView(textView2, sye.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(wecVar.getContext());
                        frameLayout.setPadding(ol.M(24.0f), ol.M(10.0f), ol.M(24.0f), ol.M(10.0f));
                        int M3 = ol.M(12.0f);
                        int i12 = wtb.q7;
                        int w0 = wtb.w0(null, i12, false);
                        float f2 = 0.15f;
                        if (wtb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = wtb.b0(M3, wtb.p1(f, w0));
                        if (wtb.I.o()) {
                            f2 = 0.2f;
                        }
                        qub K2 = uub.K(f2, i12);
                        frameLayout.setBackground(b0);
                        uub.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(wecVar.getContext());
                        textView3.setTypeface(ol.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        np8.x(textView3, i12, null, null, 2131743542);
                        frameLayout.addView(textView3, sye.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, sye.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        a61 a61Var = new a61(null, wecVar.getContext(), true);
                        a61Var.setRoundRadius(24);
                        d5f.b(a61Var, 0.02f, 1.5f);
                        a61Var.i(of6.M0(2131749294, null), false, true);
                        linearLayout.addView(a61Var, sye.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        ky0 h = cn9.h(1, null, wecVar.getContext(), false);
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
                        a61Var.setOnClickListener(new znb(a61Var, h, (byte) 8));
                    } else {
                        ttb.x(null, 2131743520, new b41(m21.a(wecVar.getContext()), null), null);
                    }
                }
                wecVar.e.a(false, true);
                yg7.s1(i3).R1().a();
                return;
            case 6:
                pic picVar = (pic) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = yg7.s1(i3).X1(l2);
                }
                picVar.a(user);
                return;
            default:
                r0d r0dVar = (r0d) obj2;
                String str3 = (String) obj;
                if (!r0dVar.r && i3 == r0dVar.K) {
                    r0dVar.F = 0;
                    r0dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    r0dVar.y = str;
                    a61 a61Var2 = r0dVar.a0;
                    if (a61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        a61Var2.setEnabled(z2);
                    }
                    r0dVar.a.g3.O(true);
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
