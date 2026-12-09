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
public final class rr0 implements glc {
    public final byte a;
    public final int b;
    public final Object c;

    public rr0(int i, Object obj, byte b) {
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
                    xi7 s1 = xi7.s1(i3);
                    TLRPC.TL_messages_inviteUsersToBot tL_messages_inviteUsersToBot = new TLRPC.TL_messages_inviteUsersToBot();
                    tL_messages_inviteUsersToBot.bot = s1.q1(user2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        tL_messages_inviteUsersToBot.users.add(s1.q1((TLRPC.User) obj2));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_inviteUsersToBot, new km(bkc.r(user2), arrayList));
                    return;
                }
                return;
            case 1:
                l62 l62Var = (l62) this.c;
                int i4 = this.b;
                l62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeoLive.geo = tL_geoPoint;
                tL_geoPoint.lat = bm.c0(l62Var.z0.getLatitude());
                tL_messageMediaGeoLive.geo._long = bm.c0(l62Var.z0.getLongitude());
                tL_messageMediaGeoLive.period = i4;
                l62Var.F0.b(tL_messageMediaGeoLive, l62Var.G0, true, 0, ((Long) obj).longValue());
                l62Var.d.W(true);
                return;
            case 2:
                mp7 mp7Var = (mp7) this.c;
                int i5 = this.b;
                View view = (View) obj;
                za zaVar = mp7Var.b;
                if (view instanceof lp7) {
                    zaVar.getClass();
                    int S = RecyclerView.S(view);
                    sgc G = zaVar.h3.G(S);
                    if (G != null) {
                        lp7 lp7Var = (lp7) view;
                        lp7Var.setPosition(mp7Var.c(S));
                        if (i5 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        lp7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i6 = this.b;
                hl4 hl4Var = (hl4) this.c;
                hl7 hl7Var = (hl7) obj;
                if (hl7Var != null && !hl7Var.a.isEmpty()) {
                    Utilities.e.b(new yb5(hl7Var, i6, hl4Var, (byte) 17));
                    return;
                } else {
                    zs7.I0(i6, hl4Var, hl7Var, null);
                    return;
                }
            case 4:
                pu8 pu8Var = (pu8) this.c;
                int i7 = this.b;
                int[] iArr = (int[]) obj;
                pgb pgbVar = pu8Var.d;
                int i8 = iArr[0];
                pu8Var.V = i8;
                pgbVar.A0 = i8;
                int i9 = iArr[1];
                pu8Var.W = i9;
                pgbVar.B0 = i9;
                pu8Var.U.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i7, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                pu8Var.invalidate();
                cnc cncVar = pu8Var.n;
                if (cncVar != null) {
                    int i10 = pu8Var.V;
                    int i11 = pu8Var.W;
                    dj4 dj4Var = cncVar.b;
                    if (dj4Var == null) {
                        cncVar.n = i10;
                        cncVar.r = i11;
                    } else {
                        dj4Var.f(i10, i11);
                    }
                }
                wg8 wg8Var = pu8Var.s;
                if (wg8Var != null) {
                    int i12 = pu8Var.V;
                    int i13 = pu8Var.W;
                    dj4 dj4Var2 = wg8Var.m0;
                    if (dj4Var2 != null) {
                        dj4Var2.f(i12, i13);
                        return;
                    }
                    wg8Var.K0 = i12;
                    wg8Var.L0 = i13;
                    return;
                }
                return;
            case 5:
                e99 e99Var = (e99) ((vv8) this.c).b;
                e99Var.e0();
                i = ((e) e99Var).currentAccount;
                i99.f(i).k(this.b, (String) obj);
                return;
            case 6:
                nhc nhcVar = (nhc) this.c;
                int i14 = this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                nhcVar.getClass();
                if (LaunchActivity.E1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(nhcVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(nhcVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624051, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = bm.M(80.0f);
                        int i15 = nwb.I6;
                        ShapeDrawable K = nwb.K(M, nwb.x0(null, i15, false));
                        hxb M2 = lxb.M(i15);
                        imageView.setBackground(K);
                        lxb.j(imageView, K, M2, null, null);
                        linearLayout.addView((View) imageView, k1f.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(nhcVar.getContext());
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(kh6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        lxb.X(textView, nwb.j5, null);
                        linearLayout.addView(textView, k1f.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(nhcVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(kh6.a0(null, null, 2131743493, nhc.a((khc) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i16 = 0; i16 < Math.min(arrayList2.size(), 10); i16++) {
                                StringBuilder l = k10.l(str2, "• ");
                                l.append(nhc.a((khc) arrayList2.get(i16)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(kh6.a0(null, null, 2131743494, str2));
                        }
                        lxb.X(textView2, nwb.j5, null);
                        linearLayout.addView(textView2, k1f.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(nhcVar.getContext());
                        frameLayout.setPadding(bm.M(24.0f), bm.M(10.0f), bm.M(24.0f), bm.M(10.0f));
                        int M3 = bm.M(12.0f);
                        int i17 = nwb.q7;
                        int x0 = nwb.x0(null, i17, false);
                        float f2 = 0.15f;
                        if (nwb.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable b0 = nwb.b0(M3, nwb.r1(f, x0));
                        if (nwb.I.o()) {
                            f2 = 0.2f;
                        }
                        hxb K2 = lxb.K(f2, i17);
                        frameLayout.setBackground(b0);
                        lxb.j(frameLayout, b0, K2, null, null);
                        TextView textView3 = new TextView(nhcVar.getContext());
                        textView3.setTypeface(bm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        js8.x(textView3, i17, null, null, 2131743489);
                        frameLayout.addView(textView3, k1f.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, k1f.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        l61 l61Var = new l61(null, nhcVar.getContext(), true);
                        l61Var.setRoundRadius(24);
                        w7f.b(l61Var, 0.02f, 1.5f);
                        l61Var.i(kh6.M0(2131749286, null), false, true);
                        linearLayout.addView(l61Var, k1f.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        vy0 h = op9.h(1, null, nhcVar.getContext(), false);
                        h.N = linearLayout;
                        h.show();
                        h.b0 = false;
                        h.c0 = false;
                        iy0 iy0Var = new iy0(h, (byte) 5);
                        bm.r(l61Var.K);
                        l61Var.setCountFilled(false);
                        l61Var.J = 5;
                        l61Var.c(5, false);
                        l61Var.setShowZero(false);
                        i41 i41Var = new i41(l61Var, iy0Var, (byte) 3);
                        l61Var.K = i41Var;
                        bm.g3(i41Var, 1000L);
                        l61Var.setOnClickListener(new ahb(l61Var, h, (byte) 11));
                    } else {
                        kwb.x(null, 2131743467, new m41(x21.a(nhcVar.getContext()), null), null);
                    }
                }
                nhcVar.e.a(false, true);
                xi7.s1(i14).R1().a();
                return;
            case 7:
                int i18 = this.b;
                glc glcVar = (glc) this.c;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    user = xi7.s1(i18).X1(l2);
                }
                glcVar.a(user);
                return;
            default:
                i3d i3dVar = (i3d) this.c;
                int i19 = this.b;
                String str3 = (String) obj;
                if (!i3dVar.r && i19 == i3dVar.K) {
                    i3dVar.F = 0;
                    i3dVar.M = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    i3dVar.y = str;
                    l61 l61Var2 = i3dVar.a0;
                    if (l61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        l61Var2.setEnabled(z2);
                    }
                    i3dVar.a.h3.O(true);
                    return;
                }
                return;
        }
    }

    public rr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
