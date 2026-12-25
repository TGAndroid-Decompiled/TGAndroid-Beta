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
public final class ht0 implements cxc {
    public final byte a;
    public final int b;
    public final Object c;

    public ht0(int i, Object obj, byte b) {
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
                    cq7 w1 = cq7.w1(i3);
                    TLMethod_messages_inviteUsersToBot tLMethod_messages_inviteUsersToBot = new TLMethod_messages_inviteUsersToBot();
                    tLMethod_messages_inviteUsersToBot.bot = w1.u1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tLMethod_messages_inviteUsersToBot.users.add(w1.u1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_inviteUsersToBot, new ln(lvc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                f82 f82Var = (f82) obj2;
                f82Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = cn.c0(f82Var.C0.getLatitude());
                tL_messageMediaGeoLive.geo._long = cn.c0(f82Var.C0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                f82Var.I0.b(tL_messageMediaGeoLive, f82Var.J0, true, 0, ((Long) obj).longValue());
                f82Var.d.V(true);
                return;
            case 2:
                xw7 xw7Var = (xw7) obj2;
                View view = (View) obj;
                za zaVar = xw7Var.b;
                if (view instanceof ww7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    yrc G = zaVar.j3.G(U);
                    if (G != null) {
                        ww7 ww7Var = (ww7) view;
                        ww7Var.setPosition(xw7Var.c(U));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ww7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                s29 s29Var = (s29) obj2;
                int[] iArr = (int[]) obj;
                crb crbVar = s29Var.d;
                int i4 = iArr[0];
                s29Var.b0 = i4;
                crbVar.A0 = i4;
                int i5 = iArr[1];
                s29Var.c0 = i5;
                crbVar.B0 = i5;
                s29Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                s29Var.invalidate();
                xyc xycVar = s29Var.n;
                if (xycVar != null) {
                    int i6 = s29Var.b0;
                    int i7 = s29Var.c0;
                    io4 io4Var = xycVar.b;
                    if (io4Var == null) {
                        xycVar.n = i6;
                        xycVar.r = i7;
                    } else {
                        io4Var.f(i6, i7);
                    }
                }
                xo8 xo8Var = s29Var.s;
                if (xo8Var != null) {
                    int i8 = s29Var.b0;
                    int i9 = s29Var.c0;
                    io4 io4Var2 = xo8Var.p0;
                    if (io4Var2 != null) {
                        io4Var2.f(i8, i9);
                        return;
                    }
                    xo8Var.N0 = i8;
                    xo8Var.O0 = i9;
                    return;
                }
                return;
            case 4:
                rh9 rh9Var = (rh9) ((y39) obj2).b;
                rh9Var.l0();
                i = ((e) rh9Var).currentAccount;
                vh9.f(i).k(i3, (String) obj);
                return;
            case 5:
                usc uscVar = (usc) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                uscVar.getClass();
                if (LaunchActivity.K1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(uscVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(uscVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624066, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = cn.M(80.0f);
                        int i10 = d7c.C6;
                        ShapeDrawable I = d7c.I(M, d7c.v0(null, i10, false));
                        b8c M2 = f8c.M(i10);
                        imageView.setBackground(I);
                        f8c.j(imageView, I, M2, null, null);
                        linearLayout.addView((View) imageView, eff.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(uscVar.getContext());
                        textView.setTypeface(cn.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(uo6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        f8c.X(textView, d7c.d5, null);
                        linearLayout.addView(textView, eff.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(uscVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(uo6.a0(null, null, 2131743354, usc.a((qsc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = y50.l(str2, "• ");
                                l.append(usc.a((qsc) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(uo6.a0(null, null, 2131743355, str2));
                        }
                        f8c.X(textView2, d7c.d5, null);
                        linearLayout.addView(textView2, eff.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(uscVar.getContext());
                        frameLayout.setPadding(cn.M(24.0f), cn.M(10.0f), cn.M(24.0f), cn.M(10.0f));
                        int M3 = cn.M(12.0f);
                        int i12 = d7c.k7;
                        int v0 = d7c.v0(null, i12, false);
                        float f2 = 0.15f;
                        if (d7c.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Z = d7c.Z(M3, d7c.q1(f, v0));
                        if (d7c.I.o()) {
                            f2 = 0.2f;
                        }
                        b8c K = f8c.K(f2, i12);
                        frameLayout.setBackground(Z);
                        f8c.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(uscVar.getContext());
                        textView3.setTypeface(cn.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        k09.y(textView3, i12, null, null, 2131743350);
                        frameLayout.addView(textView3, eff.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, eff.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        d81 d81Var = new d81(null, uscVar.getContext(), true);
                        d81Var.setRoundRadius(24);
                        slf.b(d81Var, 0.02f, 1.5f);
                        d81Var.i(uo6.M0(2131749190, null), false, true);
                        linearLayout.addView(d81Var, eff.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        h01 h = hd9.h(1, null, uscVar.getContext(), false);
                        h.Q = linearLayout;
                        h.show();
                        h.e0 = false;
                        h.f0 = false;
                        uz0 uz0Var = new uz0(h, (byte) 5);
                        cn.r(d81Var.N);
                        d81Var.setCountFilled(false);
                        d81Var.M = 5;
                        d81Var.c(5, false);
                        d81Var.setShowZero(false);
                        f31 f31Var = new f31(d81Var, uz0Var, (byte) 5);
                        d81Var.N = f31Var;
                        cn.h3(f31Var, 1000L);
                        d81Var.setOnClickListener(new i1c(d81Var, h, (byte) 9));
                    } else {
                        bxb.v(null, 2131743328, new b61(n41.a(uscVar.getContext()), null), null);
                    }
                }
                uscVar.e.a(false, true);
                cq7.w1(i3).V1().a();
                return;
            case 6:
                cxc cxcVar = (cxc) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = cq7.w1(i3).b2(l2);
                }
                cxcVar.a(user);
                return;
            default:
                tgd tgdVar = (tgd) obj2;
                String str3 = (String) obj;
                if (!tgdVar.r && i3 == tgdVar.N) {
                    tgdVar.I = 0;
                    tgdVar.P = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    tgdVar.y = str;
                    d81 d81Var2 = tgdVar.d0;
                    if (d81Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        d81Var2.setEnabled(z2);
                    }
                    tgdVar.a.j3.O(true);
                    return;
                }
                return;
        }
    }

    public ht0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
