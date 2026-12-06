package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
public final class azc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public azc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        nvb nvbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                dzc dzcVar = (dzc) this.b;
                yyc yycVar = (yyc) this.c;
                dzcVar.b = yycVar;
                yycVar.m(dzcVar.c);
                dzcVar.h0 = Float.NaN;
                dzcVar.b(dzcVar.d0, dzcVar.g0);
                dzcVar.e.setVisibility(0);
                ((zyc) this.d).run();
                o29 o29Var = dzcVar.d;
                if (o29Var != null) {
                    dzcVar.d = null;
                    o29Var.run();
                    return;
                }
                return;
            case 1:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((g95) this.c, (mkc) this.d);
                return;
            case 2:
                ((fkc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 3:
                ((fkc) this.b).a((String) this.c, (String) this.d);
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((g95) this.c, (fkc) this.d);
                return;
            case 5:
                z0d z0dVar = (z0d) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                z0dVar.C = false;
                a1d a1dVar = z0dVar.d0;
                boolean z2 = a1dVar.b1;
                jzc jzcVar = a1dVar.c;
                if (!z2) {
                    if (z0dVar.u == null) {
                        z0dVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (jzcVar.isShown() && jzcVar.getAlpha() > 0.0f) {
                            y0d y0dVar = z0dVar.r;
                            y0dVar.a(0.0f);
                            y0dVar.b = 1.0f;
                        }
                    }
                    z0dVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && z0dVar.w == null) {
                        z0dVar.w = bitmap;
                    }
                    if (z0dVar.D) {
                        z0dVar.c();
                    }
                    a1dVar.h0();
                    return;
                }
                return;
            case 6:
                j1d j1dVar = (j1d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j1dVar.getResourceProvider(), j1dVar.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131742724, null);
                alertDialog$Builder.a.U = fg6.M0(2131742727, null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.j(fg6.M0(2131742729, null), new db8(j1dVar, (c) this.c, (y65) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 7:
                u3d u3dVar = (u3d) this.c;
                ul.e3(new t3d((v3d) this.b, u3dVar, x3d.e(u3dVar.a, new rfb((File) this.d, (byte) 5))));
                return;
            case 8:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        if4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    if4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = x4d.a;
                    if4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    x4d.d = null;
                    qy0 qy0Var = x4d.c;
                    if (qy0Var != null) {
                        qy0Var.dismiss();
                        x4d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = er8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                if4.b(p.toString());
                BigInteger bigInteger2 = x4d.a;
                if (bArr.length != 272) {
                    if4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                vn2 vn2Var = x4d.d;
                if (vn2Var != null && Arrays.equals((byte[]) vn2Var.b, copyOfRange)) {
                    if4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                if4.b("wear-auth: new session " + x4d.c(copyOfRange) + " from " + str2);
                x4d.d = new vn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        nvbVar = S.getResourceProvider();
                    } else {
                        nvbVar = null;
                    }
                    qy0 qy0Var2 = x4d.c;
                    if (qy0Var2 != null) {
                        qy0Var2.dismiss();
                        x4d.c = null;
                    }
                    qy0 h = to9.h(1, nvbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.N = frameLayout;
                    int i3 = uic.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (uic.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new ena((byte) 16));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = ul.M(14.0f);
                        int i5 = svb.i5;
                        Drawable b0 = svb.b0(M, svb.w0(i5, nvbVar));
                        mwb M2 = qwb.M(i5);
                        frameLayout3.setBackground(b0);
                        qwb.j(frameLayout3, b0, M2, null, nvbVar);
                        gf0 gf0Var = new gf0(context);
                        gf0Var.setRoundRadius(ul.M(14.0f));
                        gf0Var.getImageReceiver().B0 = true;
                        uc0 uc0Var = new uc0((nvb) null);
                        int[] iArr2 = {uic.t0};
                        TLRPC.User f = uic.h(iArr2[0]).f();
                        uc0Var.q(f);
                        gf0Var.g(f, uc0Var);
                        frameLayout3.addView(gf0Var, n0f.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        qwb.s(imageView, svb.r5, nvbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, n0f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, n0f.e(52, 28, 17));
                        frameLayout2.setPadding(ul.M(8.0f), ul.M(4.0f), ul.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, n0f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        b7f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout j = to9.j(context, 1);
                        frameLayout.addView(j, n0f.e(-1, -1, 119));
                        gf0 gf0Var2 = new gf0(context);
                        j.addView(gf0Var2, n0f.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        yw6.d0(i3).f2(gf0Var2, "Utya3D", "😎", "130_130");
                        int i6 = svb.j5;
                        TextView b = s8f.b(context, 20.0f, i6, true, nvbVar);
                        to9.q(b, 17, null, 2131742444);
                        j.addView(b, n0f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = s8f.b(context, 14.0f, i6, false, null);
                        to9.q(b2, 17, null, 2131742445);
                        j.addView(b2, n0f.t(-1, -2, 49, 32, 0, 32, 24));
                        g61 i7 = pvb.i(24, nvbVar, context, true);
                        i7.setText(fg6.M0(2131747929, null));
                        j.addView(i7, n0f.t(-1, 48, 7, 12, 12, 12, 8));
                        int i8 = svb.a7;
                        h.p0(i8);
                        h.H(i8);
                        frameLayout2.setOnClickListener(new lg(h, frameLayout3, arrayList, iArr2, uc0Var, gf0Var, (byte) 5));
                        i7.setOnClickListener(new vpb(i7, iArr2, (byte) 26));
                        x4d.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                f6d f6dVar = (f6d) this.b;
                e6d e6dVar = (e6d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                f6dVar.getClass();
                if (f6d.f != null) {
                    if ((e6dVar.d > 0 && e6dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        f6dVar.d.put(e6dVar.b, bitmap2);
                        if (z) {
                            int i9 = e6dVar.d;
                            int i10 = e6dVar.e;
                            if (i9 == 0) {
                                if (i10 == 0) {
                                    e6dVar.d = bitmap2.getWidth();
                                    e6dVar.e = bitmap2.getHeight();
                                } else {
                                    e6dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * e6dVar.e);
                                }
                            } else if (i10 == 0) {
                                e6dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * e6dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) f6d.f.remove(e6dVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj2 = arrayList2.get(i);
                            i++;
                            Pair pair = (Pair) obj2;
                            ((ImageReceiver) pair.first).f0(bitmap2);
                            if (z && (obj = pair.second) != null) {
                                ((Runnable) obj).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                d7d d7dVar = (d7d) this.b;
                WebView webView = (WebView) this.c;
                pz5 pz5Var = (pz5) this.d;
                synchronized (d7dVar.a) {
                    if (!d7dVar.u && d7dVar.o == webView && d7dVar.p == pz5Var && !d7dVar.r) {
                        if (d7dVar.s) {
                            if4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            d7dVar.q();
                            return;
                        }
                        d7dVar.s = true;
                        if4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        d7dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).q((c9d) this.c, (String) this.d);
                return;
        }
    }
}
