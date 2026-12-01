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
public final class mxc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mxc(x xVar, d6d d6dVar, String str) {
        this.a = (byte) 8;
        this.b = xVar;
        this.d = d6dVar;
        this.c = str;
    }

    @Override
    public final void run() {
        vsb vsbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                ((ihc) this.b).a((String) this.c, (String) this.d);
                return;
            case 1:
                ((WalletEngine2) this.c).lambda$previewTonConnect$2((w75) this.d, (ihc) this.b);
                return;
            case 2:
                dyc dycVar = (dyc) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                dycVar.C = false;
                eyc eycVar = dycVar.d0;
                boolean z2 = eycVar.b1;
                lwc lwcVar = eycVar.c;
                if (!z2) {
                    if (dycVar.u == null) {
                        dycVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (lwcVar.isShown() && lwcVar.getAlpha() > 0.0f) {
                            cyc cycVar = dycVar.r;
                            cycVar.a(0.0f);
                            cycVar.b = 1.0f;
                        }
                    }
                    dycVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && dycVar.w == null) {
                        dycVar.w = bitmap;
                    }
                    if (dycVar.D) {
                        dycVar.c();
                    }
                    eycVar.h0();
                    return;
                }
                return;
            case 3:
                oyc oycVar = (oyc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oycVar.getResourceProvider(), oycVar.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131742774, null);
                alertDialog$Builder.a.U = ue6.M0(2131742777, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131742779, null), new u88(oycVar, (c) this.c, (o55) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                x0d x0dVar = (x0d) this.c;
                gl.d3(new w0d((y0d) this.b, x0dVar, a1d.e(x0dVar.a, new wcb((File) this.d, (byte) 5))));
                return;
            case 5:
                String str = (String) this.c;
                String str2 = (String) this.d;
                byte[] bArr = (byte[]) this.b;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        zd4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    zd4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = y1d.a;
                    zd4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    y1d.d = null;
                    yx0 yx0Var = y1d.c;
                    if (yx0Var != null) {
                        yx0Var.dismiss();
                        y1d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = vo8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                zd4.b(p.toString());
                BigInteger bigInteger2 = y1d.a;
                if (bArr.length != 272) {
                    zd4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                dn2 dn2Var = y1d.d;
                if (dn2Var != null && Arrays.equals((byte[]) dn2Var.b, copyOfRange)) {
                    zd4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                zd4.b("wear-auth: new session " + y1d.c(copyOfRange) + " from " + str2);
                y1d.d = new dn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        vsbVar = S.getResourceProvider();
                    } else {
                        vsbVar = null;
                    }
                    yx0 yx0Var2 = y1d.c;
                    if (yx0Var2 != null) {
                        yx0Var2.dismiss();
                        y1d.c = null;
                    }
                    yx0 h = jm9.h(1, vsbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.N = frameLayout;
                    int i3 = yfc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (yfc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new bsa((byte) 15));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = gl.M(14.0f);
                        int i5 = zsb.i5;
                        Drawable b0 = zsb.b0(M, zsb.v0(i5, vsbVar));
                        ttb M2 = xtb.M(i5);
                        frameLayout3.setBackground(b0);
                        xtb.j(frameLayout3, b0, M2, null, vsbVar);
                        ne0 ne0Var = new ne0(context);
                        ne0Var.setRoundRadius(gl.M(14.0f));
                        ne0Var.getImageReceiver().B0 = true;
                        bc0 bc0Var = new bc0((vsb) null);
                        int[] iArr2 = {yfc.t0};
                        TLRPC.User f = yfc.h(iArr2[0]).f();
                        bc0Var.q(f);
                        ne0Var.g(f, bc0Var);
                        frameLayout3.addView(ne0Var, rxe.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        xtb.s(imageView, zsb.r5, vsbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, rxe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, rxe.e(52, 28, 17));
                        frameLayout2.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, rxe.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        c4f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout i6 = jm9.i(context, 1);
                        frameLayout.addView(i6, rxe.e(-1, -1, 119));
                        ne0 ne0Var2 = new ne0(context);
                        i6.addView(ne0Var2, rxe.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        nv6.d0(i3).f2(ne0Var2, "Utya3D", "😎", "130_130");
                        int i7 = zsb.j5;
                        TextView b = r5f.b(context, 20.0f, i7, true, vsbVar);
                        jm9.p(b, 17, null, 2131742494);
                        i6.addView(b, rxe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = r5f.b(context, 14.0f, i7, false, null);
                        jm9.p(b2, 17, null, 2131742495);
                        i6.addView(b2, rxe.t(-1, -2, 49, 32, 0, 32, 24));
                        o51 i8 = ksb.i(24, vsbVar, context, true);
                        i8.setText(ue6.M0(2131747973, null));
                        i6.addView(i8, rxe.t(-1, 48, 7, 12, 12, 12, 8));
                        int i9 = zsb.a7;
                        h.p0(i9);
                        h.I(i9);
                        frameLayout2.setOnClickListener(new wf(h, frameLayout3, arrayList, iArr2, bc0Var, ne0Var, (byte) 5));
                        i8.setOnClickListener(new dnb(i8, iArr2, (byte) 25));
                        y1d.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                g3d g3dVar = (g3d) this.b;
                f3d f3dVar = (f3d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                g3dVar.getClass();
                if (g3d.f != null) {
                    if ((f3dVar.d > 0 && f3dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        g3dVar.d.put(f3dVar.b, bitmap2);
                        if (z) {
                            int i10 = f3dVar.d;
                            int i11 = f3dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    f3dVar.d = bitmap2.getWidth();
                                    f3dVar.e = bitmap2.getHeight();
                                } else {
                                    f3dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * f3dVar.e);
                                }
                            } else if (i11 == 0) {
                                f3dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * f3dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) g3d.f.remove(f3dVar.b);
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
            case 7:
                e4d e4dVar = (e4d) this.b;
                WebView webView = (WebView) this.c;
                ey5 ey5Var = (ey5) this.d;
                synchronized (e4dVar.a) {
                    if (!e4dVar.u && e4dVar.o == webView && e4dVar.p == ey5Var && !e4dVar.r) {
                        if (e4dVar.s) {
                            zd4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            e4dVar.q();
                            return;
                        }
                        e4dVar.s = true;
                        zd4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        e4dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).p((d6d) this.d, (String) this.c);
                return;
        }
    }

    public mxc(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public mxc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
