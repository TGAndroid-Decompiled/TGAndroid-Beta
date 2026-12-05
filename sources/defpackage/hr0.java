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
public final class hr0 implements fkc {
    public final byte a;
    public final int b;
    public final Object c;

    public hr0(int i, Object obj, byte b) {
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
                    kh7 s1 = kh7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new yl(bjc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                c62 c62Var = (c62) obj2;
                c62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = pl.c0(c62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = pl.c0(c62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                c62Var.F0.b(tL_messageMediaGeoLive, c62Var.G0, true, 0, ((Long) obj).longValue());
                c62Var.d.W(true);
                return;
            case 2:
                zn7 zn7Var = (zn7) obj2;
                View view = (View) obj;
                wa waVar = zn7Var.b;
                if (view instanceof yn7) {
                    waVar.getClass();
                    int S = RecyclerView.S(view);
                    rfc G = waVar.g3.G(S);
                    if (G != null) {
                        yn7 yn7Var = (yn7) view;
                        yn7Var.setPosition(zn7Var.c(S));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        yn7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dt8 dt8Var = (dt8) obj2;
                int[] iArr = (int[]) obj;
                lfb lfbVar = dt8Var.d;
                int i4 = iArr[0];
                dt8Var.V = i4;
                lfbVar.A0 = i4;
                int i5 = iArr[1];
                dt8Var.W = i5;
                lfbVar.B0 = i5;
                dt8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                dt8Var.invalidate();
                amc amcVar = dt8Var.n;
                if (amcVar != null) {
                    int i6 = dt8Var.V;
                    int i7 = dt8Var.W;
                    vi4 vi4Var = amcVar.b;
                    if (vi4Var == null) {
                        amcVar.n = i6;
                        amcVar.r = i7;
                    } else {
                        vi4Var.f(i6, i7);
                    }
                }
                kf8 kf8Var = dt8Var.s;
                if (kf8Var != null) {
                    int i8 = dt8Var.V;
                    int i9 = dt8Var.W;
                    vi4 vi4Var2 = kf8Var.m0;
                    if (vi4Var2 != null) {
                        vi4Var2.f(i8, i9);
                        return;
                    }
                    kf8Var.K0 = i8;
                    kf8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                q79 q79Var = (q79) ((ku8) obj2).b;
                q79Var.e0();
                i = ((e) q79Var).currentAccount;
                u79.f(i).k(i3, (String) obj);
                return;
            case 5:
                mgc mgcVar = (mgc) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                mgcVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(mgcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(mgcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624050, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = pl.M(80.0f);
                        int i10 = lvb.I6;
                        ShapeDrawable K = lvb.K(M, lvb.w0(null, i10, false));
                        fwb M2 = jwb.M(i10);
                        imageView.setBackground(K);
                        jwb.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, j0f.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(mgcVar.getContext());
                        textView.setTypeface(pl.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(ag6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        jwb.X(textView, lvb.j5, null);
                        linearLayout.addView(textView, j0f.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(mgcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(ag6.a0(null, null, 2131743501, mgc.a((jgc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = a10.l(str2, "• ");
                                l.append(mgc.a((jgc) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(ag6.a0(null, null, 2131743502, str2));
                        }
                        jwb.X(textView2, lvb.j5, null);
                        linearLayout.addView(textView2, j0f.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(mgcVar.getContext());
                        frameLayout.setPadding(pl.M(24.0f), pl.M(10.0f), pl.M(24.0f), pl.M(10.0f));
                        int M3 = pl.M(12.0f);
                        int i12 = lvb.q7;
                        int w0 = lvb.w0(null, i12, false);
                        float f2 = 0.15f;
                        if (lvb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = lvb.b0(M3, lvb.p1(f, w0));
                        if (lvb.I.o()) {
                            f2 = 0.2f;
                        }
                        fwb K2 = jwb.K(f2, i12);
                        frameLayout.setBackground(b0);
                        jwb.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(mgcVar.getContext());
                        textView3.setTypeface(pl.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        xq8.x(textView3, i12, null, null, 2131743497);
                        frameLayout.addView(textView3, j0f.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, j0f.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        b61 b61Var = new b61(null, mgcVar.getContext(), true);
                        b61Var.setRoundRadius(24);
                        x6f.b(b61Var, 0.02f, 1.5f);
                        b61Var.i(ag6.M0(2131749294, null), false, true);
                        linearLayout.addView(b61Var, j0f.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        ly0 h = io9.h(1, null, mgcVar.getContext(), false);
                        h.N = linearLayout;
                        h.show();
                        h.b0 = false;
                        h.c0 = false;
                        yx0 yx0Var = new yx0(h, (byte) 5);
                        pl.r(b61Var.K);
                        b61Var.setCountFilled(false);
                        b61Var.J = 5;
                        b61Var.c(5, false);
                        b61Var.setShowZero(false);
                        y31 y31Var = new y31(b61Var, yx0Var, (byte) 2);
                        b61Var.K = y31Var;
                        pl.f3(y31Var, 1000L);
                        b61Var.setOnClickListener(new npb(b61Var, h, (byte) 9));
                    } else {
                        wub.y(null, 2131743475, new c41(n21.a(mgcVar.getContext()), null), null);
                    }
                }
                mgcVar.e.a(false, true);
                kh7.s1(i3).R1().a();
                return;
            case 6:
                fkc fkcVar = (fkc) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = kh7.s1(i3).X1(l2);
                }
                fkcVar.a(user);
                return;
            default:
                f2d f2dVar = (f2d) obj2;
                String str3 = (String) obj;
                if (!f2dVar.r && i3 == f2dVar.K) {
                    f2dVar.F = 0;
                    f2dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    f2dVar.y = str;
                    b61 b61Var2 = f2dVar.a0;
                    if (b61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        b61Var2.setEnabled(z2);
                    }
                    f2dVar.a.g3.O(true);
                    return;
                }
                return;
        }
    }

    public hr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
