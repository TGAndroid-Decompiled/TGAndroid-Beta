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
public final class hr0 implements qic {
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
                    ah7 s1 = ah7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new yl(mhc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                d62 d62Var = (d62) obj2;
                d62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = pl.c0(d62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = pl.c0(d62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                d62Var.F0.b(tL_messageMediaGeoLive, d62Var.G0, true, 0, ((Long) obj).longValue());
                d62Var.d.W(true);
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
                        int M = pl.M(80.0f);
                        int i10 = wtb.I6;
                        ShapeDrawable K = wtb.K(M, wtb.w0(null, i10, false));
                        qub M2 = uub.M(i10);
                        imageView.setBackground(K);
                        uub.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, sye.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(xecVar.getContext());
                        textView.setTypeface(pl.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(qf6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        uub.X(textView, wtb.j5, null);
                        linearLayout.addView(textView, sye.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(xecVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(qf6.a0(null, null, 2131743544, xec.a((uec) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = a10.l(str2, "• ");
                                l.append(xec.a((uec) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(qf6.a0(null, null, 2131743545, str2));
                        }
                        uub.X(textView2, wtb.j5, null);
                        linearLayout.addView(textView2, sye.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(xecVar.getContext());
                        frameLayout.setPadding(pl.M(24.0f), pl.M(10.0f), pl.M(24.0f), pl.M(10.0f));
                        int M3 = pl.M(12.0f);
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
                        TextView textView3 = new TextView(xecVar.getContext());
                        textView3.setTypeface(pl.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        op8.x(textView3, i12, null, null, 2131743540);
                        frameLayout.addView(textView3, sye.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, sye.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        b61 b61Var = new b61(null, xecVar.getContext(), true);
                        b61Var.setRoundRadius(24);
                        d5f.b(b61Var, 0.02f, 1.5f);
                        b61Var.i(qf6.M0(2131749294, null), false, true);
                        linearLayout.addView(b61Var, sye.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        ly0 g = ep9.g(1, null, xecVar.getContext(), false);
                        g.N = linearLayout;
                        g.show();
                        g.b0 = false;
                        g.c0 = false;
                        yx0 yx0Var = new yx0(g, (byte) 5);
                        pl.r(b61Var.K);
                        b61Var.setCountFilled(false);
                        b61Var.J = 5;
                        b61Var.c(5, false);
                        b61Var.setShowZero(false);
                        y31 y31Var = new y31(b61Var, yx0Var, (byte) 2);
                        b61Var.K = y31Var;
                        pl.f3(y31Var, 1000L);
                        b61Var.setOnClickListener(new aob(b61Var, g, (byte) 8));
                    } else {
                        zzb.x(null, 2131743518, new c41(n21.a(xecVar.getContext()), null), null);
                    }
                }
                xecVar.e.a(false, true);
                ah7.s1(i3).R1().a();
                return;
            case 6:
                qic qicVar = (qic) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = ah7.s1(i3).X1(l2);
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
                    b61 b61Var2 = s0dVar.a0;
                    if (b61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        b61Var2.setEnabled(z2);
                    }
                    s0dVar.a.g3.O(true);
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
