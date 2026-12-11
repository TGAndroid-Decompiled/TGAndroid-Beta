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
public final class sr0 implements xkc {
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
                    li7 s1 = li7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj2));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new jm(rjc.r(user2), arrayList));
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
                tL_geoPoint.lat = am.c0(i62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = am.c0(i62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i4;
                i62Var.F0.b(tL_messageMediaGeoLive, i62Var.G0, true, 0, ((Long) obj).longValue());
                i62Var.d.W(true);
                return;
            case 2:
                zo7 zo7Var = (zo7) this.c;
                int i5 = this.b;
                View view = (View) obj;
                ya yaVar = zo7Var.b;
                if (view instanceof yo7) {
                    yaVar.getClass();
                    int S = RecyclerView.S(view);
                    ggc G = yaVar.h3.G(S);
                    if (G != null) {
                        yo7 yo7Var = (yo7) view;
                        yo7Var.setPosition(zo7Var.c(S));
                        if (i5 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yo7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i6 = this.b;
                hl4 hl4Var = (hl4) this.c;
                uk7 uk7Var = (uk7) obj;
                if (uk7Var != null && !uk7Var.a.isEmpty()) {
                    Utilities.e.b(new yb5(uk7Var, i6, hl4Var, (byte) 17));
                    return;
                } else {
                    ms7.J0(i6, hl4Var, uk7Var, null);
                    return;
                }
            case 4:
                gu8 gu8Var = (gu8) this.c;
                int i7 = this.b;
                int[] iArr = (int[]) obj;
                kgb kgbVar = gu8Var.d;
                int i8 = iArr[0];
                gu8Var.V = i8;
                kgbVar.A0 = i8;
                int i9 = iArr[1];
                gu8Var.W = i9;
                kgbVar.B0 = i9;
                gu8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i7, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                gu8Var.invalidate();
                smc smcVar = gu8Var.n;
                if (smcVar != null) {
                    int i10 = gu8Var.V;
                    int i11 = gu8Var.W;
                    cj4 cj4Var = smcVar.b;
                    if (cj4Var == null) {
                        smcVar.n = i10;
                        smcVar.r = i11;
                    } else {
                        cj4Var.f(i10, i11);
                    }
                }
                ng8 ng8Var = gu8Var.s;
                if (ng8Var != null) {
                    int i12 = gu8Var.V;
                    int i13 = gu8Var.W;
                    cj4 cj4Var2 = ng8Var.m0;
                    if (cj4Var2 != null) {
                        cj4Var2.f(i12, i13);
                        return;
                    }
                    ng8Var.K0 = i12;
                    ng8Var.L0 = i13;
                    return;
                }
                return;
            case 5:
                v89 v89Var = (v89) ((mv8) this.c).b;
                v89Var.f0();
                i = ((e) v89Var).currentAccount;
                z89.f(i).k(this.b, (String) obj);
                return;
            case 6:
                chc chcVar = (chc) this.c;
                int i14 = this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                chcVar.getClass();
                if (LaunchActivity.F1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(chcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(chcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624051, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = am.M(80.0f);
                        int i15 = jwb.I6;
                        ShapeDrawable K = jwb.K(M, jwb.x0(null, i15, false));
                        dxb M2 = hxb.M(i15);
                        imageView.setBackground(K);
                        hxb.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, b1f.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(chcVar.getContext());
                        textView.setTypeface(am.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(jh6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        hxb.X(textView, jwb.j5, null);
                        linearLayout.addView(textView, b1f.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(chcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(jh6.a0(null, null, 2131743479, chc.a((ygc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i16 = 0; i16 < Math.min(arrayList2.size(), 10); i16++) {
                                StringBuilder l = j10.l(str2, "• ");
                                l.append(chc.a((ygc) arrayList2.get(i16)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(jh6.a0(null, null, 2131743480, str2));
                        }
                        hxb.X(textView2, jwb.j5, null);
                        linearLayout.addView(textView2, b1f.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(chcVar.getContext());
                        frameLayout.setPadding(am.M(24.0f), am.M(10.0f), am.M(24.0f), am.M(10.0f));
                        int M3 = am.M(12.0f);
                        int i17 = jwb.q7;
                        int x0 = jwb.x0(null, i17, false);
                        float f2 = 0.15f;
                        if (jwb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = jwb.b0(M3, jwb.r1(f, x0));
                        if (jwb.I.o()) {
                            f2 = 0.2f;
                        }
                        dxb K2 = hxb.K(f2, i17);
                        frameLayout.setBackground(b0);
                        hxb.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(chcVar.getContext());
                        textView3.setTypeface(am.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        zr8.x(textView3, i17, null, null, 2131743475);
                        frameLayout.addView(textView3, b1f.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, b1f.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        l61 l61Var = new l61(null, chcVar.getContext(), true);
                        l61Var.setRoundRadius(24);
                        n7f.b(l61Var, 0.02f, 1.5f);
                        l61Var.i(jh6.M0(2131749278, null), false, true);
                        linearLayout.addView(l61Var, b1f.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        vy0 h = gp9.h(1, null, chcVar.getContext(), false);
                        h.N = linearLayout;
                        h.show();
                        h.b0 = false;
                        h.c0 = false;
                        iy0 iy0Var = new iy0(h, (byte) 5);
                        am.r(l61Var.K);
                        l61Var.setCountFilled(false);
                        l61Var.J = 5;
                        l61Var.c(5, false);
                        l61Var.setShowZero(false);
                        i41 i41Var = new i41(l61Var, iy0Var, (byte) 3);
                        l61Var.K = i41Var;
                        am.g3(i41Var, 1000L);
                        l61Var.setOnClickListener(new tib(l61Var, h, (byte) 10));
                    } else {
                        gwb.x(null, 2131743453, new m41(x21.a(chcVar.getContext()), null), null);
                    }
                }
                chcVar.e.a(false, true);
                li7.s1(i14).R1().a();
                return;
            case 7:
                int i18 = this.b;
                xkc xkcVar = (xkc) this.c;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = li7.s1(i18).X1(l2);
                }
                xkcVar.a(user);
                return;
            default:
                x2d x2dVar = (x2d) this.c;
                int i19 = this.b;
                String str3 = (String) obj;
                if (!x2dVar.r && i19 == x2dVar.K) {
                    x2dVar.F = 0;
                    x2dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    x2dVar.y = str;
                    l61 l61Var2 = x2dVar.a0;
                    if (l61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        l61Var2.setEnabled(z2);
                    }
                    x2dVar.a.h3.O(true);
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
