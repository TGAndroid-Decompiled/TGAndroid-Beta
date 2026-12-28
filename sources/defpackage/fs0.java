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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class fs0 implements d8f {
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
        int i;
        float f;
        byte b = this.a;
        qzc qzcVar = null;
        String str = null;
        qzcVar = null;
        qzcVar = null;
        int i2 = 0;
        boolean z2 = false;
        int i3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qzc qzcVar2 = (qzc) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    gj7 w1 = gj7.w1(i3);
                    ?? tLMethod = new TLMethod();
                    tLMethod.users = new ArrayList<>();
                    tLMethod.bot = w1.u1(qzcVar2);
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        tLMethod.users.add(w1.u1((qzc) obj3));
                    }
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new wm(n6f.r(qzcVar2), arrayList));
                    return;
                }
                return;
            case 1:
                a62 a62Var = (a62) obj2;
                a62Var.getClass();
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                ?? tLObject = new TLObject();
                tL_messageMediaGeoLive.geo = tLObject;
                tLObject.lat = nm.c0(a62Var.C0.getLatitude());
                tL_messageMediaGeoLive.geo._long = nm.c0(a62Var.C0.getLongitude());
                tL_messageMediaGeoLive.period = i3;
                a62Var.I0.c(tL_messageMediaGeoLive, a62Var.J0, true, 0, ((Long) obj).longValue());
                a62Var.d.V(true);
                return;
            case 2:
                dq7 dq7Var = (dq7) obj2;
                View view = (View) obj;
                xa xaVar = dq7Var.b;
                if (view instanceof cq7) {
                    xaVar.getClass();
                    int U = RecyclerView.U(view);
                    d3f G = xaVar.j3.G(U);
                    if (G != null) {
                        cq7 cq7Var = (cq7) view;
                        cq7Var.setPosition(dq7Var.c(U));
                        if (i3 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cq7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                av8 av8Var = (av8) obj2;
                int[] iArr = (int[]) obj;
                kgb kgbVar = av8Var.d;
                int i4 = iArr[0];
                av8Var.b0 = i4;
                kgbVar.A0 = i4;
                int i5 = iArr[1];
                av8Var.c0 = i5;
                kgbVar.B0 = i5;
                av8Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i3, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                av8Var.invalidate();
                z9f z9fVar = av8Var.n;
                if (z9fVar != null) {
                    int i6 = av8Var.b0;
                    int i7 = av8Var.c0;
                    lk4 lk4Var = z9fVar.b;
                    if (lk4Var == null) {
                        z9fVar.n = i6;
                        z9fVar.r = i7;
                    } else {
                        lk4Var.f(i6, i7);
                    }
                }
                kh8 kh8Var = av8Var.s;
                if (kh8Var != null) {
                    int i8 = av8Var.b0;
                    int i9 = av8Var.c0;
                    lk4 lk4Var2 = kh8Var.p0;
                    if (lk4Var2 != null) {
                        lk4Var2.f(i8, i9);
                        return;
                    }
                    kh8Var.N0 = i8;
                    kh8Var.O0 = i9;
                    return;
                }
                return;
            case 4:
                m99 m99Var = (m99) ((uv8) obj2).b;
                m99Var.m0();
                i = ((e) m99Var).currentAccount;
                q99.f(i).k(i3, (String) obj);
                return;
            case 5:
                z3f z3fVar = (z3f) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                z3fVar.getClass();
                if (LaunchActivity.K1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(z3fVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(z3fVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624066, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = nm.M(80.0f);
                        int i10 = aje.C6;
                        ShapeDrawable I = aje.I(M, aje.v0(null, i10, false));
                        yje M2 = cke.M(i10);
                        imageView.setBackground(I);
                        cke.j(imageView, I, M2, null, null);
                        linearLayout.addView((View) imageView, nqh.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(z3fVar.getContext());
                        textView.setTypeface(nm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(ki6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        cke.X(textView, aje.d5, null);
                        linearLayout.addView(textView, nqh.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(z3fVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(ki6.a0(null, null, 2131743354, z3f.a((v3f) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i11 = 0; i11 < Math.min(arrayList2.size(), 10); i11++) {
                                StringBuilder l = h50.l(str2, "• ");
                                l.append(z3f.a((v3f) arrayList2.get(i11)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(ki6.a0(null, null, 2131743355, str2));
                        }
                        cke.X(textView2, aje.d5, null);
                        linearLayout.addView(textView2, nqh.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(z3fVar.getContext());
                        frameLayout.setPadding(nm.M(24.0f), nm.M(10.0f), nm.M(24.0f), nm.M(10.0f));
                        int M3 = nm.M(12.0f);
                        int i12 = aje.k7;
                        int v0 = aje.v0(null, i12, false);
                        float f2 = 0.15f;
                        if (aje.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Z = aje.Z(M3, aje.q1(f, v0));
                        if (aje.I.o()) {
                            f2 = 0.2f;
                        }
                        yje K = cke.K(f2, i12);
                        frameLayout.setBackground(Z);
                        cke.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(z3fVar.getContext());
                        textView3.setTypeface(nm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        vs8.y(textView3, i12, null, null, 2131743350);
                        frameLayout.addView(textView3, nqh.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, nqh.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        v61 v61Var = new v61(null, z3fVar.getContext(), true);
                        v61Var.setRoundRadius(24);
                        cxh.b(v61Var, 0.02f, 1.5f);
                        v61Var.i(ki6.M0(2131749190, null), false, true);
                        linearLayout.addView(v61Var, nqh.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        dz0 h = g59.h(1, null, z3fVar.getContext(), false);
                        h.Q = linearLayout;
                        h.show();
                        h.e0 = false;
                        h.f0 = false;
                        qy0 qy0Var = new qy0(h, (byte) 5);
                        nm.r(v61Var.N);
                        v61Var.setCountFilled(false);
                        v61Var.M = 5;
                        v61Var.c(5, false);
                        v61Var.setShowZero(false);
                        z11 z11Var = new z11(v61Var, qy0Var, (byte) 5);
                        v61Var.N = z11Var;
                        nm.i3(z11Var, 1000L);
                        v61Var.setOnClickListener(new lde(v61Var, h, (byte) 9));
                    } else {
                        emb.w(null, 2131743328, new u41(h31.a(z3fVar.getContext()), null), null);
                    }
                }
                z3fVar.e.a(false, true);
                gj7.w1(i3).V1().a();
                return;
            case 6:
                d8f d8fVar = (d8f) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    qzcVar = gj7.w1(i3).b2(l2);
                }
                d8fVar.a(qzcVar);
                return;
            default:
                wrf wrfVar = (wrf) obj2;
                String str3 = (String) obj;
                if (!wrfVar.r && i3 == wrfVar.N) {
                    wrfVar.I = 0;
                    wrfVar.P = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    wrfVar.y = str;
                    v61 v61Var2 = wrfVar.d0;
                    if (v61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        v61Var2.setEnabled(z2);
                    }
                    wrfVar.a.j3.O(true);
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
