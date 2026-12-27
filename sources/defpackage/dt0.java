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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class dt0 implements qhe {
    public final byte a;
    public final int b;
    public final Object c;

    public dt0(int i, Object obj, byte b) {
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
                    kq7 w1 = kq7.w1(i3);
                    ?? tLMethod = new TLMethod();
                    tLMethod.users = new ArrayList<>();
                    tLMethod.bot = w1.u1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tLMethod.users.add(w1.u1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new jn(zfe.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                a82 a82Var = (a82) obj2;
                a82Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = an.c0(a82Var.C0.getLatitude());
                tL_messageMediaGeoLive.geo._long = an.c0(a82Var.C0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                a82Var.I0.b(tL_messageMediaGeoLive, a82Var.J0, true, 0, ((Long) obj).longValue());
                a82Var.d.V(true);
                return;
            case 2:
                hx7 hx7Var = (hx7) obj2;
                View view = (View) obj;
                za zaVar = hx7Var.b;
                if (view instanceof gx7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    lce G = zaVar.j3.G(U);
                    if (G != null) {
                        gx7 gx7Var = (gx7) view;
                        gx7Var.setPosition(hx7Var.c(U));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        gx7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                n39 n39Var = (n39) obj2;
                int[] iArr = (int[]) obj;
                urb urbVar = n39Var.d;
                int i4 = iArr[0];
                n39Var.b0 = i4;
                urbVar.A0 = i4;
                int i5 = iArr[1];
                n39Var.c0 = i5;
                urbVar.B0 = i5;
                n39Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                n39Var.invalidate();
                oje ojeVar = n39Var.n;
                if (ojeVar != null) {
                    int i6 = n39Var.b0;
                    int i7 = n39Var.c0;
                    do4 do4Var = ojeVar.b;
                    if (do4Var == null) {
                        ojeVar.n = i6;
                        ojeVar.r = i7;
                    } else {
                        do4Var.f(i6, i7);
                    }
                }
                sp8 sp8Var = n39Var.s;
                if (sp8Var != null) {
                    int i8 = n39Var.b0;
                    int i9 = n39Var.c0;
                    do4 do4Var2 = sp8Var.p0;
                    if (do4Var2 != null) {
                        do4Var2.f(i8, i9);
                        return;
                    }
                    sp8Var.N0 = i8;
                    sp8Var.O0 = i9;
                    return;
                }
                return;
            case 4:
                li9 li9Var = (li9) ((q49) obj2).b;
                li9Var.m0();
                i = ((e) li9Var).currentAccount;
                pi9.f(i).k(i3, (String) obj);
                return;
            case 5:
                hde hdeVar = (hde) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                hdeVar.getClass();
                if (LaunchActivity.K1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(hdeVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(hdeVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624066, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = an.M(80.0f);
                        int i10 = ord.C6;
                        ShapeDrawable I = ord.I(M, ord.v0(null, i10, false));
                        msd M2 = qsd.M(i10);
                        imageView.setBackground(I);
                        qsd.j(imageView, I, M2, null, null);
                        linearLayout.addView((View) imageView, tzg.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(hdeVar.getContext());
                        textView.setTypeface(an.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(qo6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        qsd.X(textView, ord.d5, null);
                        linearLayout.addView(textView, tzg.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(hdeVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(qo6.a0(null, null, 2131743354, hde.a((dde) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = w50.l(str2, "• ");
                                l.append(hde.a((dde) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(qo6.a0(null, null, 2131743355, str2));
                        }
                        qsd.X(textView2, ord.d5, null);
                        linearLayout.addView(textView2, tzg.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(hdeVar.getContext());
                        frameLayout.setPadding(an.M(24.0f), an.M(10.0f), an.M(24.0f), an.M(10.0f));
                        int M3 = an.M(12.0f);
                        int i12 = ord.k7;
                        int v0 = ord.v0(null, i12, false);
                        float f2 = 0.15f;
                        if (ord.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Z = ord.Z(M3, ord.q1(f, v0));
                        if (ord.I.o()) {
                            f2 = 0.2f;
                        }
                        msd K = qsd.K(f2, i12);
                        frameLayout.setBackground(Z);
                        qsd.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(hdeVar.getContext());
                        textView3.setTypeface(an.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        g19.y(textView3, i12, null, null, 2131743350);
                        frameLayout.addView(textView3, tzg.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, tzg.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        z71 z71Var = new z71(null, hdeVar.getContext(), true);
                        z71Var.setRoundRadius(24);
                        m6h.b(z71Var, 0.02f, 1.5f);
                        z71Var.i(qo6.M0(2131749190, null), false, true);
                        linearLayout.addView(z71Var, tzg.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        d01 h = de9.h(1, null, hdeVar.getContext(), false);
                        h.Q = linearLayout;
                        h.show();
                        h.e0 = false;
                        h.f0 = false;
                        qz0 qz0Var = new qz0(h, (byte) 5);
                        an.r(z71Var.N);
                        z71Var.setCountFilled(false);
                        z71Var.M = 5;
                        z71Var.c(5, false);
                        z71Var.setShowZero(false);
                        b31 b31Var = new b31(z71Var, qz0Var, (byte) 5);
                        z71Var.N = b31Var;
                        an.i3(b31Var, 1000L);
                        z71Var.setOnClickListener(new tld(z71Var, h, (byte) 9));
                    } else {
                        ayb.v(null, 2131743328, new x51(j41.a(hdeVar.getContext()), null), null);
                    }
                }
                hdeVar.e.a(false, true);
                kq7.w1(i3).V1().a();
                return;
            case 6:
                qhe qheVar = (qhe) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = kq7.w1(i3).b2(l2);
                }
                qheVar.a(user);
                return;
            default:
                k1f k1fVar = (k1f) obj2;
                String str3 = (String) obj;
                if (!k1fVar.r && i3 == k1fVar.N) {
                    k1fVar.I = 0;
                    k1fVar.P = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    k1fVar.y = str;
                    z71 z71Var2 = k1fVar.d0;
                    if (z71Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        z71Var2.setEnabled(z2);
                    }
                    k1fVar.a.j3.O(true);
                    return;
                }
                return;
        }
    }

    public dt0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
