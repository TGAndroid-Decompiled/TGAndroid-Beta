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
public final class pxc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pxc(ohc ohcVar, String str, String str2) {
        this.a = (byte) 1;
        this.b = ohcVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void run() {
        atb atbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                ((ohc) this.b).a((Long) this.d, (String) this.c);
                return;
            case 1:
                ((ohc) this.b).a((String) this.c, (String) this.d);
                return;
            case 2:
                ((WalletEngine2) this.d).lambda$previewTonConnect$2((w75) this.c, (ohc) this.b);
                return;
            case 3:
                hyc hycVar = (hyc) this.b;
                int[] iArr = (int[]) this.d;
                Bitmap bitmap = (Bitmap) this.c;
                hycVar.C = false;
                iyc iycVar = hycVar.d0;
                boolean z2 = iycVar.b1;
                pwc pwcVar = iycVar.c;
                if (!z2) {
                    if (hycVar.u == null) {
                        hycVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (pwcVar.isShown() && pwcVar.getAlpha() > 0.0f) {
                            gyc gycVar = hycVar.r;
                            gycVar.a(0.0f);
                            gycVar.b = 1.0f;
                        }
                    }
                    hycVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && hycVar.w == null) {
                        hycVar.w = bitmap;
                    }
                    if (hycVar.D) {
                        hycVar.c();
                    }
                    iycVar.h0();
                    return;
                }
                return;
            case 4:
                syc sycVar = (syc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sycVar.getResourceProvider(), sycVar.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131742772, null);
                alertDialog$Builder.a.U = ue6.M0(2131742775, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131742777, null), new y88(sycVar, (c) this.d, (o55) this.c, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 5:
                b1d b1dVar = (b1d) this.d;
                gl.d3(new a1d((c1d) this.b, b1dVar, e1d.e(b1dVar.a, new adb((File) this.c, (byte) 5))));
                return;
            case 6:
                String str = (String) this.c;
                String str2 = (String) this.b;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        zd4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    zd4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = c2d.a;
                    zd4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    c2d.d = null;
                    yx0 yx0Var = c2d.c;
                    if (yx0Var != null) {
                        yx0Var.dismiss();
                        c2d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = zo8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                zd4.b(p.toString());
                BigInteger bigInteger2 = c2d.a;
                if (bArr.length != 272) {
                    zd4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                dn2 dn2Var = c2d.d;
                if (dn2Var != null && Arrays.equals((byte[]) dn2Var.b, copyOfRange)) {
                    zd4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                zd4.b("wear-auth: new session " + c2d.c(copyOfRange) + " from " + str2);
                c2d.d = new dn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        atbVar = S.getResourceProvider();
                    } else {
                        atbVar = null;
                    }
                    yx0 yx0Var2 = c2d.c;
                    if (yx0Var2 != null) {
                        yx0Var2.dismiss();
                        c2d.c = null;
                    }
                    yx0 h = nm9.h(1, atbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.N = frameLayout;
                    int i3 = dgc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (dgc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new fsa((byte) 15));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = gl.M(14.0f);
                        int i5 = etb.i5;
                        Drawable b0 = etb.b0(M, etb.v0(i5, atbVar));
                        ytb M2 = cub.M(i5);
                        frameLayout3.setBackground(b0);
                        cub.j(frameLayout3, b0, M2, null, atbVar);
                        ne0 ne0Var = new ne0(context);
                        ne0Var.setRoundRadius(gl.M(14.0f));
                        ne0Var.getImageReceiver().B0 = true;
                        bc0 bc0Var = new bc0((atb) null);
                        int[] iArr2 = {dgc.t0};
                        TLRPC.User f = dgc.h(iArr2[0]).f();
                        bc0Var.q(f);
                        ne0Var.g(f, bc0Var);
                        frameLayout3.addView(ne0Var, vxe.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        cub.s(imageView, etb.r5, atbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, vxe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, vxe.e(52, 28, 17));
                        frameLayout2.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, vxe.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        g4f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout i6 = nm9.i(context, 1);
                        frameLayout.addView(i6, vxe.e(-1, -1, 119));
                        ne0 ne0Var2 = new ne0(context);
                        i6.addView(ne0Var2, vxe.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        nv6.d0(i3).f2(ne0Var2, "Utya3D", "😎", "130_130");
                        int i7 = etb.j5;
                        TextView b = v5f.b(context, 20.0f, i7, true, atbVar);
                        nm9.p(b, 17, null, 2131742492);
                        i6.addView(b, vxe.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = v5f.b(context, 14.0f, i7, false, null);
                        nm9.p(b2, 17, null, 2131742493);
                        i6.addView(b2, vxe.t(-1, -2, 49, 32, 0, 32, 24));
                        o51 i8 = psb.i(24, atbVar, context, true);
                        i8.setText(ue6.M0(2131747971, null));
                        i6.addView(i8, vxe.t(-1, 48, 7, 12, 12, 12, 8));
                        int i9 = etb.a7;
                        h.p0(i9);
                        h.I(i9);
                        frameLayout2.setOnClickListener(new wf(h, frameLayout3, arrayList, iArr2, bc0Var, ne0Var, (byte) 5));
                        i8.setOnClickListener(new hnb(i8, iArr2, (byte) 25));
                        c2d.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 7:
                k3d k3dVar = (k3d) this.b;
                j3d j3dVar = (j3d) this.d;
                Bitmap bitmap2 = (Bitmap) this.c;
                k3dVar.getClass();
                if (k3d.f != null) {
                    if ((j3dVar.d > 0 && j3dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        k3dVar.d.put(j3dVar.b, bitmap2);
                        if (z) {
                            int i10 = j3dVar.d;
                            int i11 = j3dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    j3dVar.d = bitmap2.getWidth();
                                    j3dVar.e = bitmap2.getHeight();
                                } else {
                                    j3dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * j3dVar.e);
                                }
                            } else if (i11 == 0) {
                                j3dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * j3dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) k3d.f.remove(j3dVar.b);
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
                j4d j4dVar = (j4d) this.b;
                WebView webView = (WebView) this.d;
                ey5 ey5Var = (ey5) this.c;
                synchronized (j4dVar.a) {
                    if (!j4dVar.u && j4dVar.o == webView && j4dVar.p == ey5Var && !j4dVar.r) {
                        if (j4dVar.s) {
                            zd4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            j4dVar.q();
                            return;
                        }
                        j4dVar.s = true;
                        zd4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        j4dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).p((h6d) this.d, (String) this.c);
                return;
        }
    }

    public pxc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public pxc(WalletEngine2 walletEngine2, w75 w75Var, ohc ohcVar) {
        this.a = (byte) 2;
        this.d = walletEngine2;
        this.c = w75Var;
        this.b = ohcVar;
    }

    public pxc(byte[] bArr, String str, String str2) {
        this.a = (byte) 6;
        this.c = str;
        this.b = str2;
        this.d = bArr;
    }
}
