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
public final class kwc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kwc(ggc ggcVar, String str, String str2) {
        this.a = (byte) 1;
        this.b = ggcVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void run() {
        trb trbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                ((ggc) this.b).a((Long) this.d, (String) this.c);
                return;
            case 1:
                ((ggc) this.b).a((String) this.c, (String) this.d);
                return;
            case 2:
                ((WalletEngine2) this.d).lambda$previewTonConnect$2((z65) this.c, (ggc) this.b);
                return;
            case 3:
                cxc cxcVar = (cxc) this.b;
                int[] iArr = (int[]) this.d;
                Bitmap bitmap = (Bitmap) this.c;
                cxcVar.C = false;
                dxc dxcVar = cxcVar.d0;
                boolean z2 = dxcVar.b1;
                lvc lvcVar = dxcVar.c;
                if (!z2) {
                    if (cxcVar.u == null) {
                        cxcVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (lvcVar.isShown() && lvcVar.getAlpha() > 0.0f) {
                            bxc bxcVar = cxcVar.r;
                            bxcVar.a(0.0f);
                            bxcVar.b = 1.0f;
                        }
                    }
                    cxcVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && cxcVar.w == null) {
                        cxcVar.w = bitmap;
                    }
                    if (cxcVar.D) {
                        cxcVar.c();
                    }
                    dxcVar.h0();
                    return;
                }
                return;
            case 4:
                nxc nxcVar = (nxc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nxcVar.getResourceProvider(), nxcVar.getParentActivity());
                alertDialog$Builder.a.S = xd6.M0(2131742774, null);
                alertDialog$Builder.a.U = xd6.M0(2131742777, null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131742779, null), new u78(nxcVar, (c) this.d, (r45) this.c, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 5:
                xzc xzcVar = (xzc) this.d;
                hl.d3(new wzc((yzc) this.b, xzcVar, a0d.e(xzcVar.a, new wbb((File) this.c, (byte) 5))));
                return;
            case 6:
                String str = (String) this.c;
                String str2 = (String) this.b;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        ed4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    ed4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = y0d.a;
                    ed4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    y0d.d = null;
                    nx0 nx0Var = y0d.c;
                    if (nx0Var != null) {
                        nx0Var.dismiss();
                        y0d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = tn8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                ed4.b(p.toString());
                BigInteger bigInteger2 = y0d.a;
                if (bArr.length != 272) {
                    ed4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                km2 km2Var = y0d.d;
                if (km2Var != null && Arrays.equals((byte[]) km2Var.b, copyOfRange)) {
                    ed4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                ed4.b("wear-auth: new session " + y0d.c(copyOfRange) + " from " + str2);
                y0d.d = new km2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        trbVar = S.getResourceProvider();
                    } else {
                        trbVar = null;
                    }
                    nx0 nx0Var2 = y0d.c;
                    if (nx0Var2 != null) {
                        nx0Var2.dismiss();
                        y0d.c = null;
                    }
                    nx0 h = jl9.h(1, trbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.O = frameLayout;
                    int i3 = wec.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (wec.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new ara((byte) 15));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = hl.M(14.0f);
                        int i5 = xrb.i5;
                        Drawable b0 = xrb.b0(M, xrb.v0(i5, trbVar));
                        rsb M2 = vsb.M(i5);
                        frameLayout3.setBackground(b0);
                        vsb.j(frameLayout3, b0, M2, null, trbVar);
                        de0 de0Var = new de0(context);
                        de0Var.setRoundRadius(hl.M(14.0f));
                        de0Var.getImageReceiver().B0 = true;
                        rb0 rb0Var = new rb0((trb) null);
                        int[] iArr2 = {wec.t0};
                        TLRPC.User f = wec.h(iArr2[0]).f();
                        rb0Var.q(f);
                        de0Var.g(f, rb0Var);
                        frameLayout3.addView(de0Var, rwe.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        vsb.s(imageView, xrb.r5, trbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, rwe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, rwe.e(52, 28, 17));
                        frameLayout2.setPadding(hl.M(8.0f), hl.M(4.0f), hl.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, rwe.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        c3f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout i6 = jl9.i(context, 1);
                        frameLayout.addView(i6, rwe.e(-1, -1, 119));
                        de0 de0Var2 = new de0(context);
                        i6.addView(de0Var2, rwe.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        qu6.d0(i3).f2(de0Var2, "Utya3D", "😎", "130_130");
                        int i7 = xrb.j5;
                        TextView b = r4f.b(context, 20.0f, i7, true, trbVar);
                        jl9.p(b, 17, null, 2131742494);
                        i6.addView(b, rwe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = r4f.b(context, 14.0f, i7, false, null);
                        jl9.p(b2, 17, null, 2131742495);
                        i6.addView(b2, rwe.t(-1, -2, 49, 32, 0, 32, 24));
                        d51 i8 = irb.i(24, trbVar, context, true);
                        i8.setText(xd6.M0(2131747973, null));
                        i6.addView(i8, rwe.t(-1, 48, 7, 12, 12, 12, 8));
                        int i9 = xrb.a7;
                        h.u0(i9);
                        h.L(i9);
                        frameLayout2.setOnClickListener(new xf(h, frameLayout3, arrayList, iArr2, rb0Var, de0Var, (byte) 5));
                        i8.setOnClickListener(new anb(i8, iArr2, (byte) 24));
                        y0d.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 7:
                g2d g2dVar = (g2d) this.b;
                f2d f2dVar = (f2d) this.d;
                Bitmap bitmap2 = (Bitmap) this.c;
                g2dVar.getClass();
                if (g2d.f != null) {
                    if ((f2dVar.d > 0 && f2dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        g2dVar.d.put(f2dVar.b, bitmap2);
                        if (z) {
                            int i10 = f2dVar.d;
                            int i11 = f2dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    f2dVar.d = bitmap2.getWidth();
                                    f2dVar.e = bitmap2.getHeight();
                                } else {
                                    f2dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * f2dVar.e);
                                }
                            } else if (i11 == 0) {
                                f2dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * f2dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) g2d.f.remove(f2dVar.b);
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
            case 8:
                e3d e3dVar = (e3d) this.b;
                WebView webView = (WebView) this.d;
                gx5 gx5Var = (gx5) this.c;
                synchronized (e3dVar.a) {
                    if (!e3dVar.u && e3dVar.o == webView && e3dVar.p == gx5Var && !e3dVar.r) {
                        if (e3dVar.s) {
                            ed4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            e3dVar.q();
                            return;
                        }
                        e3dVar.s = true;
                        ed4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        e3dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).p((c5d) this.d, (String) this.c);
                return;
        }
    }

    public kwc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public kwc(WalletEngine2 walletEngine2, z65 z65Var, ggc ggcVar) {
        this.a = (byte) 2;
        this.d = walletEngine2;
        this.c = z65Var;
        this.b = ggcVar;
    }

    public kwc(byte[] bArr, String str, String str2) {
        this.a = (byte) 6;
        this.c = str;
        this.b = str2;
        this.d = bArr;
    }
}
