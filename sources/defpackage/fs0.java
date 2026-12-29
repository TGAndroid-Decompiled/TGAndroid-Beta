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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class fs0 implements ubf {
    public final byte a;
    public final int b;
    public final Object c;

    public fs0(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        float f;
        byte b = this.a;
        k2d k2dVar = null;
        String str = null;
        k2dVar = null;
        k2dVar = null;
        int i = 0;
        boolean z2 = false;
        int i2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                k2d k2dVar2 = (k2d) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    mk7 w1 = mk7.w1(i2);
                    ?? tLMethod = new TLMethod();
                    tLMethod.users = new ArrayList<>();
                    tLMethod.bot = w1.u1(k2dVar2);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        tLMethod.users.add(w1.u1((k2d) obj3));
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wm(faf.r(k2dVar2), arrayList));
                    return;
                }
                return;
            case 1:
                b62 b62Var = (b62) obj2;
                b62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                ?? tLObject = new TLObject();
                tL_messageMediaGeoLive.geo = tLObject;
                tLObject.lat = nm.c0(b62Var.C0.getLatitude());
                tL_messageMediaGeoLive.geo._long = nm.c0(b62Var.C0.getLongitude());
                tL_messageMediaGeoLive.period = i2;
                b62Var.I0.c(tL_messageMediaGeoLive, b62Var.J0, true, 0, ((Long) obj).longValue());
                b62Var.d.W(true);
                return;
            case 2:
                ir7 ir7Var = (ir7) obj2;
                View view = (View) obj;
                xa xaVar = ir7Var.b;
                if (view instanceof hr7) {
                    xaVar.getClass();
                    int U = RecyclerView.U(view);
                    v6f G = xaVar.j3.G(U);
                    if (G != null) {
                        hr7 hr7Var = (hr7) view;
                        hr7Var.setPosition(ir7Var.c(U));
                        if (i2 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hr7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                tw8 tw8Var = (tw8) obj2;
                int[] iArr = (int[]) obj;
                fib fibVar = tw8Var.d;
                int i3 = iArr[0];
                tw8Var.b0 = i3;
                fibVar.A0 = i3;
                int i4 = iArr[1];
                tw8Var.c0 = i4;
                fibVar.B0 = i4;
                tw8Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i2, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                tw8Var.invalidate();
                udf udfVar = tw8Var.n;
                if (udfVar != null) {
                    int i5 = tw8Var.b0;
                    int i6 = tw8Var.c0;
                    mk4 mk4Var = udfVar.b;
                    if (mk4Var == null) {
                        udfVar.n = i5;
                        udfVar.r = i6;
                    } else {
                        mk4Var.f(i5, i6);
                    }
                }
                cj8 cj8Var = tw8Var.s;
                if (cj8Var != null) {
                    int i7 = tw8Var.b0;
                    int i8 = tw8Var.c0;
                    mk4 mk4Var2 = cj8Var.p0;
                    if (mk4Var2 != null) {
                        mk4Var2.f(i7, i8);
                        return;
                    }
                    cj8Var.N0 = i7;
                    cj8Var.O0 = i8;
                    return;
                }
                return;
            case 4:
                fb9 fb9Var = (fb9) ((sv8) obj2).b;
                fb9Var.m0();
                jb9.f(fb9.l0(fb9Var)).k(i2, (String) obj);
                return;
            case 5:
                q7f q7fVar = (q7f) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                q7fVar.getClass();
                if (LaunchActivity.K1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(q7fVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(q7fVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624066, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = nm.M(80.0f);
                        int i9 = yle.C6;
                        ShapeDrawable I = yle.I(M, yle.v0(null, i9, false));
                        wme M2 = ane.M(i9);
                        imageView.setBackground(I);
                        ane.j(imageView, I, M2, null, null);
                        linearLayout.addView((View) imageView, euh.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(q7fVar.getContext());
                        textView.setTypeface(nm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(fj6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        ane.X(textView, yle.d5, null);
                        linearLayout.addView(textView, euh.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(q7fVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(fj6.a0(null, null, 2131743320, q7f.a((n7f) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i10 = 0; i10 < Math.min(arrayList2.size(), 10); i10++) {
                                StringBuilder l = h50.l(str2, "• ");
                                l.append(q7f.a((n7f) arrayList2.get(i10)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(fj6.a0(null, null, 2131743321, str2));
                        }
                        ane.X(textView2, yle.d5, null);
                        linearLayout.addView(textView2, euh.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(q7fVar.getContext());
                        frameLayout.setPadding(nm.M(24.0f), nm.M(10.0f), nm.M(24.0f), nm.M(10.0f));
                        int M3 = nm.M(12.0f);
                        int i11 = yle.k7;
                        int v0 = yle.v0(null, i11, false);
                        float f2 = 0.15f;
                        if (yle.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Z = yle.Z(M3, yle.q1(f, v0));
                        if (yle.I.o()) {
                            f2 = 0.2f;
                        }
                        wme K = ane.K(f2, i11);
                        frameLayout.setBackground(Z);
                        ane.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(q7fVar.getContext());
                        textView3.setTypeface(nm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        nu8.y(textView3, i11, null, null, 2131743316);
                        frameLayout.addView(textView3, euh.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, euh.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        w61 w61Var = new w61(null, q7fVar.getContext(), true);
                        w61Var.setRoundRadius(24);
                        u0i.b(w61Var, 0.02f, 1.5f);
                        w61Var.i(fj6.M0(2131749190, null), false, true);
                        linearLayout.addView(w61Var, euh.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        dz0 h = y69.h(1, null, q7fVar.getContext(), false);
                        h.Q = linearLayout;
                        h.show();
                        h.e0 = false;
                        h.f0 = false;
                        qy0 qy0Var = new qy0(h, (byte) 5);
                        nm.r(w61Var.N);
                        w61Var.setCountFilled(false);
                        w61Var.M = 5;
                        w61Var.c(5, false);
                        w61Var.setShowZero(false);
                        a21 a21Var = new a21(w61Var, qy0Var, (byte) 5);
                        w61Var.N = a21Var;
                        nm.i3(a21Var, 1000L);
                        w61Var.setOnClickListener(new hge(w61Var, h, (byte) 9));
                    } else {
                        mob.w(null, 2131743294, new v41(i31.a(q7fVar.getContext()), null), null);
                    }
                }
                q7fVar.e.a(false, true);
                mk7.w1(i2).V1().a();
                return;
            case 6:
                ubf ubfVar = (ubf) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    k2dVar = mk7.w1(i2).b2(l2);
                }
                ubfVar.a(k2dVar);
                return;
            default:
                pvf pvfVar = (pvf) obj2;
                String str3 = (String) obj;
                if (!pvfVar.r && i2 == pvfVar.N) {
                    pvfVar.I = 0;
                    pvfVar.P = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    pvfVar.y = str;
                    w61 w61Var2 = pvfVar.d0;
                    if (w61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        w61Var2.setEnabled(z2);
                    }
                    pvfVar.a.j3.O(true);
                    return;
                }
                return;
        }
    }

    public fs0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
