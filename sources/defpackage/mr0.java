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
public final class mr0 implements mkc {
    public final byte a;
    public final int b;
    public final Object c;

    public mr0(int i, Object obj, byte b) {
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
                    qh7 s1 = qh7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new dm(ijc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                h62 h62Var = (h62) obj2;
                h62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = ul.c0(h62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = ul.c0(h62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                h62Var.F0.b(tL_messageMediaGeoLive, h62Var.G0, true, 0, ((Long) obj).longValue());
                h62Var.d.W(true);
                return;
            case 2:
                fo7 fo7Var = (fo7) obj2;
                View view = (View) obj;
                ya yaVar = fo7Var.b;
                if (view instanceof eo7) {
                    yaVar.getClass();
                    int S = RecyclerView.S(view);
                    yfc G = yaVar.h3.G(S);
                    if (G != null) {
                        eo7 eo7Var = (eo7) view;
                        eo7Var.setPosition(fo7Var.c(S));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        eo7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                jt8 jt8Var = (jt8) obj2;
                int[] iArr = (int[]) obj;
                ufb ufbVar = jt8Var.d;
                int i4 = iArr[0];
                jt8Var.V = i4;
                ufbVar.A0 = i4;
                int i5 = iArr[1];
                jt8Var.W = i5;
                ufbVar.B0 = i5;
                jt8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                jt8Var.invalidate();
                hmc hmcVar = jt8Var.n;
                if (hmcVar != null) {
                    int i6 = jt8Var.V;
                    int i7 = jt8Var.W;
                    zi4 zi4Var = hmcVar.b;
                    if (zi4Var == null) {
                        hmcVar.n = i6;
                        hmcVar.r = i7;
                    } else {
                        zi4Var.f(i6, i7);
                    }
                }
                rf8 rf8Var = jt8Var.s;
                if (rf8Var != null) {
                    int i8 = jt8Var.V;
                    int i9 = jt8Var.W;
                    zi4 zi4Var2 = rf8Var.m0;
                    if (zi4Var2 != null) {
                        zi4Var2.f(i8, i9);
                        return;
                    }
                    rf8Var.K0 = i8;
                    rf8Var.L0 = i9;
                    return;
                }
                return;
            case 4:
                z79 z79Var = (z79) ((qu8) obj2).b;
                z79Var.e0();
                i = ((e) z79Var).currentAccount;
                d89.f(i).k(i3, (String) obj);
                return;
            case 5:
                tgc tgcVar = (tgc) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                tgcVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(tgcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(tgcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624051, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = ul.M(80.0f);
                        int i10 = svb.I6;
                        ShapeDrawable K = svb.K(M, svb.x0(null, i10, false));
                        mwb M2 = qwb.M(i10);
                        imageView.setBackground(K);
                        qwb.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, n0f.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(tgcVar.getContext());
                        textView.setTypeface(ul.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(fg6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        qwb.X(textView, svb.j5, null);
                        linearLayout.addView(textView, n0f.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(tgcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(fg6.a0(null, null, 2131743502, tgc.a((qgc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = f10.l(str2, "• ");
                                l.append(tgc.a((qgc) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(fg6.a0(null, null, 2131743503, str2));
                        }
                        qwb.X(textView2, svb.j5, null);
                        linearLayout.addView(textView2, n0f.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(tgcVar.getContext());
                        frameLayout.setPadding(ul.M(24.0f), ul.M(10.0f), ul.M(24.0f), ul.M(10.0f));
                        int M3 = ul.M(12.0f);
                        int i12 = svb.q7;
                        int x0 = svb.x0(null, i12, false);
                        float f2 = 0.15f;
                        if (svb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = svb.b0(M3, svb.r1(f, x0));
                        if (svb.I.o()) {
                            f2 = 0.2f;
                        }
                        mwb K2 = qwb.K(f2, i12);
                        frameLayout.setBackground(b0);
                        qwb.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(tgcVar.getContext());
                        textView3.setTypeface(ul.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        er8.x(textView3, i12, null, null, 2131743498);
                        frameLayout.addView(textView3, n0f.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, n0f.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        g61 g61Var = new g61(null, tgcVar.getContext(), true);
                        g61Var.setRoundRadius(24);
                        b7f.b(g61Var, 0.02f, 1.5f);
                        g61Var.i(fg6.M0(2131749295, null), false, true);
                        linearLayout.addView(g61Var, n0f.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        qy0 h = to9.h(1, null, tgcVar.getContext(), false);
                        h.N = linearLayout;
                        h.show();
                        h.b0 = false;
                        h.c0 = false;
                        dy0 dy0Var = new dy0(h, (byte) 5);
                        ul.r(g61Var.K);
                        g61Var.setCountFilled(false);
                        g61Var.J = 5;
                        g61Var.c(5, false);
                        g61Var.setShowZero(false);
                        d41 d41Var = new d41(g61Var, dy0Var, (byte) 2);
                        g61Var.K = d41Var;
                        ul.f3(d41Var, 1000L);
                        g61Var.setOnClickListener(new vpb(g61Var, h, (byte) 9));
                    } else {
                        pvb.x(null, 2131743476, new h41(s21.a(tgcVar.getContext()), null), null);
                    }
                }
                tgcVar.e.a(false, true);
                qh7.s1(i3).R1().a();
                return;
            case 6:
                mkc mkcVar = (mkc) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = qh7.s1(i3).X1(l2);
                }
                mkcVar.a(user);
                return;
            default:
                m2d m2dVar = (m2d) obj2;
                String str3 = (String) obj;
                if (!m2dVar.r && i3 == m2dVar.K) {
                    m2dVar.F = 0;
                    m2dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    m2dVar.y = str;
                    g61 g61Var2 = m2dVar.a0;
                    if (g61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        g61Var2.setEnabled(z2);
                    }
                    m2dVar.a.h3.O(true);
                    return;
                }
                return;
        }
    }

    public mr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
