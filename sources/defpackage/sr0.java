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
public final class sr0 implements zmc {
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
                    mj7 s1 = mj7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj2));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new km(tlc.r(user2), arrayList));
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
                tL_geoPoint.lat = bm.c0(i62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = bm.c0(i62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i4;
                i62Var.F0.b(tL_messageMediaGeoLive, i62Var.G0, true, 0, ((Long) obj).longValue());
                i62Var.d.W(true);
                return;
            case 2:
                zp7 zp7Var = (zp7) this.c;
                int i5 = this.b;
                View view = (View) obj;
                za zaVar = zp7Var.b;
                if (view instanceof yp7) {
                    zaVar.getClass();
                    int T = RecyclerView.T(view);
                    iic G = zaVar.h3.G(T);
                    if (G != null) {
                        yp7 yp7Var = (yp7) view;
                        yp7Var.setPosition(zp7Var.c(T));
                        if (i5 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yp7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i6 = this.b;
                wl4 wl4Var = (wl4) this.c;
                vl7 vl7Var = (vl7) obj;
                if (vl7Var != null && !vl7Var.a.isEmpty()) {
                    Utilities.e.b(new wc5(vl7Var, i6, wl4Var, (byte) 18));
                    return;
                } else {
                    nt7.J0(i6, wl4Var, vl7Var, null);
                    return;
                }
            case 4:
                kv8 kv8Var = (kv8) this.c;
                int i7 = this.b;
                int[] iArr = (int[]) obj;
                gib gibVar = kv8Var.d;
                int i8 = iArr[0];
                kv8Var.V = i8;
                gibVar.A0 = i8;
                int i9 = iArr[1];
                kv8Var.W = i9;
                gibVar.B0 = i9;
                kv8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i7, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                kv8Var.invalidate();
                voc vocVar = kv8Var.n;
                if (vocVar != null) {
                    int i10 = kv8Var.V;
                    int i11 = kv8Var.W;
                    sj4 sj4Var = vocVar.b;
                    if (sj4Var == null) {
                        vocVar.n = i10;
                        vocVar.r = i11;
                    } else {
                        sj4Var.f(i10, i11);
                    }
                }
                sh8 sh8Var = kv8Var.s;
                if (sh8Var != null) {
                    int i12 = kv8Var.V;
                    int i13 = kv8Var.W;
                    sj4 sj4Var2 = sh8Var.m0;
                    if (sj4Var2 != null) {
                        sj4Var2.f(i12, i13);
                        return;
                    }
                    sh8Var.K0 = i12;
                    sh8Var.L0 = i13;
                    return;
                }
                return;
            case 5:
                aa9 aa9Var = (aa9) ((pw8) this.c).b;
                aa9Var.f0();
                i = ((e) aa9Var).currentAccount;
                ea9.f(i).k(this.b, (String) obj);
                return;
            case 6:
                ejc ejcVar = (ejc) this.c;
                int i14 = this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                ejcVar.getClass();
                if (LaunchActivity.F1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(ejcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(ejcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624051, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = bm.M(80.0f);
                        int i15 = eyb.C6;
                        ShapeDrawable H = eyb.H(M, eyb.v0(null, i15, false));
                        czb M2 = gzb.M(i15);
                        imageView.setBackground(H);
                        gzb.j(imageView, H, M2, null, null);
                        linearLayout.addView((View) imageView, j3f.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(ejcVar.getContext());
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(ii6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        gzb.X(textView, eyb.d5, null);
                        linearLayout.addView(textView, j3f.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(ejcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(ii6.a0(null, null, 2131743463, ejc.a((ajc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i16 = 0; i16 < Math.min(arrayList2.size(), 10); i16++) {
                                StringBuilder m = o40.m(str2, "• ");
                                m.append(ejc.a((ajc) arrayList2.get(i16)));
                                m.append("\n");
                                str2 = m.toString();
                            }
                            textView2.setText(ii6.a0(null, null, 2131743464, str2));
                        }
                        gzb.X(textView2, eyb.d5, null);
                        linearLayout.addView(textView2, j3f.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(ejcVar.getContext());
                        frameLayout.setPadding(bm.M(24.0f), bm.M(10.0f), bm.M(24.0f), bm.M(10.0f));
                        int M3 = bm.M(12.0f);
                        int i17 = eyb.k7;
                        int v0 = eyb.v0(null, i17, false);
                        float f2 = 0.15f;
                        if (eyb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Y = eyb.Y(M3, eyb.p1(f, v0));
                        if (eyb.I.o()) {
                            f2 = 0.2f;
                        }
                        czb K = gzb.K(f2, i17);
                        frameLayout.setBackground(Y);
                        gzb.j(frameLayout, Y, K, null, null);
                        TextView textView3 = new TextView(ejcVar.getContext());
                        textView3.setTypeface(bm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        dt8.y(textView3, i17, null, null, 2131743459);
                        frameLayout.addView(textView3, j3f.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, j3f.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        o61 o61Var = new o61(null, ejcVar.getContext(), true);
                        o61Var.setRoundRadius(24);
                        t9f.b(o61Var, 0.02f, 1.5f);
                        o61Var.i(ii6.M0(2131749269, null), false, true);
                        linearLayout.addView(o61Var, j3f.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        vy0 g = qs9.g(1, null, ejcVar.getContext(), false);
                        g.N = linearLayout;
                        g.show();
                        g.b0 = false;
                        g.c0 = false;
                        iy0 iy0Var = new iy0(g, (byte) 5);
                        bm.r(o61Var.K);
                        o61Var.setCountFilled(false);
                        o61Var.J = 5;
                        o61Var.c(5, false);
                        o61Var.setShowZero(false);
                        i41 i41Var = new i41(o61Var, iy0Var, (byte) 3);
                        o61Var.K = i41Var;
                        bm.g3(i41Var, 1000L);
                        o61Var.setOnClickListener(new jsb(o61Var, g, (byte) 9));
                    } else {
                        l4c.x(null, 2131743437, new m41(x21.a(ejcVar.getContext()), null), null);
                    }
                }
                ejcVar.e.a(false, true);
                mj7.s1(i14).R1().a();
                return;
            case 7:
                int i18 = this.b;
                zmc zmcVar = (zmc) this.c;
                Long l = (Long) obj;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = mj7.s1(i18).X1(l);
                }
                zmcVar.a(user);
                return;
            default:
                d5d d5dVar = (d5d) this.c;
                int i19 = this.b;
                String str3 = (String) obj;
                if (!d5dVar.r && i19 == d5dVar.K) {
                    d5dVar.F = 0;
                    d5dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    d5dVar.y = str;
                    o61 o61Var2 = d5dVar.a0;
                    if (o61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        o61Var2.setEnabled(z2);
                    }
                    d5dVar.a.h3.O(true);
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
