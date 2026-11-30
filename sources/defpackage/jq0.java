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
public final class jq0 implements gfc {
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
                    ce7 s1 = ce7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new pl(cec.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                x42 x42Var = (x42) obj2;
                x42Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = gl.c0(x42Var.i0.getLatitude());
                tL_messageMediaGeoLive.geo._long = gl.c0(x42Var.i0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                x42Var.o0.b(tL_messageMediaGeoLive, x42Var.p0, true, 0, ((Long) obj).longValue());
                x42Var.b.a(true);
                return;
            case 2:
                wk7 wk7Var = (wk7) obj2;
                View view = (View) obj;
                va vaVar = wk7Var.b;
                if (view instanceof vk7) {
                    vaVar.getClass();
                    int S = RecyclerView.S(view);
                    tac G = vaVar.g3.G(S);
                    if (G != null) {
                        vk7 vk7Var = (vk7) view;
                        vk7Var.setPosition(wk7Var.c(S));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vk7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ro8 ro8Var = (ro8) obj2;
                int[] iArr = (int[]) obj;
                rab rabVar = ro8Var.d;
                int i4 = iArr[0];
                ro8Var.V = i4;
                rabVar.A0 = i4;
                int i5 = iArr[1];
                ro8Var.W = i5;
                rabVar.B0 = i5;
                ro8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                ro8Var.invalidate();
                bhc bhcVar = ro8Var.n;
                if (bhcVar != null) {
                    int i6 = ro8Var.V;
                    int i7 = ro8Var.W;
                    og4 og4Var = bhcVar.b;
                    if (og4Var == null) {
                        bhcVar.n = i6;
                        bhcVar.r = i7;
                    } else {
                        og4Var.f(i6, i7);
                    }
                }
                ab8 ab8Var = ro8Var.s;
                if (ab8Var != null) {
                    int i8 = ro8Var.V;
                    int i9 = ro8Var.W;
                    og4 og4Var2 = ab8Var.m0;
                    if (og4Var2 != null) {
                        og4Var2.f(i8, i9);
                        return;
                    }
                    ab8Var.K0 = i8;
                    ab8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                f39 f39Var = (f39) ((xp8) obj2).b;
                f39Var.c0();
                i = ((e) f39Var).currentAccount;
                j39.f(i).k(i3, (String) obj);
                return;
            case 5:
                obc obcVar = (obc) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                obcVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(obcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(obcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624050, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = gl.M(80.0f);
                        int i10 = pqb.I6;
                        ShapeDrawable K = pqb.K(M, pqb.w0(null, i10, false));
                        jrb M2 = nrb.M(i10);
                        imageView.setBackground(K);
                        nrb.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, que.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(obcVar.getContext());
                        textView.setTypeface(gl.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(sc6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        nrb.X(textView, pqb.j5, null);
                        linearLayout.addView(textView, que.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(obcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(sc6.a0(null, null, 2131743552, obc.a((lbc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = b00.l(str2, "• ");
                                l.append(obc.a((lbc) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(sc6.a0(null, null, 2131743553, str2));
                        }
                        nrb.X(textView2, pqb.j5, null);
                        linearLayout.addView(textView2, que.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(obcVar.getContext());
                        frameLayout.setPadding(gl.M(24.0f), gl.M(10.0f), gl.M(24.0f), gl.M(10.0f));
                        int M3 = gl.M(12.0f);
                        int i12 = pqb.q7;
                        int w0 = pqb.w0(null, i12, false);
                        float f2 = 0.15f;
                        if (pqb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = pqb.b0(M3, pqb.p1(f, w0));
                        if (pqb.I.o()) {
                            f2 = 0.2f;
                        }
                        jrb K2 = nrb.K(f2, i12);
                        frameLayout.setBackground(b0);
                        nrb.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(obcVar.getContext());
                        textView3.setTypeface(gl.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        km8.x(textView3, i12, null, null, 2131743548);
                        frameLayout.addView(textView3, que.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, que.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        d51 d51Var = new d51(null, obcVar.getContext(), true);
                        d51Var.setRoundRadius(24);
                        g1f.b(d51Var, 0.02f, 1.5f);
                        d51Var.i(sc6.M0(2131749294, null), false, true);
                        linearLayout.addView(d51Var, que.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        nx0 h = ck9.h(1, null, obcVar.getContext(), false);
                        h.O = linearLayout;
                        h.show();
                        h.c0 = false;
                        h.d0 = false;
                        ax0 ax0Var = new ax0(h, (byte) 5);
                        gl.r(d51Var.K);
                        d51Var.setCountFilled(false);
                        d51Var.J = 5;
                        d51Var.c(5, false);
                        d51Var.setShowZero(false);
                        a31 a31Var = new a31(d51Var, ax0Var, (byte) 2);
                        d51Var.K = a31Var;
                        gl.e3(a31Var, 1000L);
                        d51Var.setOnClickListener(new slb(d51Var, h, (byte) 7));
                    } else {
                        mqb.x(null, 2131743526, new e31(p11.a(obcVar.getContext()), null), null);
                    }
                }
                obcVar.e.a(false, true);
                ce7.s1(i3).R1().a();
                return;
            case 6:
                gfc gfcVar = (gfc) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = ce7.s1(i3).X1(l2);
                }
                gfcVar.a(user);
                return;
            default:
                hxc hxcVar = (hxc) obj2;
                String str3 = (String) obj;
                if (!hxcVar.r && i3 == hxcVar.K) {
                    hxcVar.F = 0;
                    hxcVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    hxcVar.y = str;
                    d51 d51Var2 = hxcVar.a0;
                    if (d51Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        d51Var2.setEnabled(z2);
                    }
                    hxcVar.a.g3.O(true);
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
