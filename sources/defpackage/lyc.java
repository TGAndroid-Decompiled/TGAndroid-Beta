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
public final class lyc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lyc(jic jicVar, String str, String str2) {
        this.a = (byte) 1;
        this.b = jicVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void run() {
        stb stbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                ((jic) this.b).a((Long) this.d, (String) this.c);
                return;
            case 1:
                ((jic) this.b).a((String) this.c, (String) this.d);
                return;
            case 2:
                ((WalletEngine2) this.d).lambda$previewTonConnect$2((r85) this.c, (jic) this.b);
                return;
            case 3:
                dzc dzcVar = (dzc) this.b;
                int[] iArr = (int[]) this.d;
                Bitmap bitmap = (Bitmap) this.c;
                dzcVar.C = false;
                ezc ezcVar = dzcVar.d0;
                boolean z2 = ezcVar.b1;
                lxc lxcVar = ezcVar.c;
                if (!z2) {
                    if (dzcVar.u == null) {
                        dzcVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (lxcVar.isShown() && lxcVar.getAlpha() > 0.0f) {
                            czc czcVar = dzcVar.r;
                            czcVar.a(0.0f);
                            czcVar.b = 1.0f;
                        }
                    }
                    dzcVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && dzcVar.w == null) {
                        dzcVar.w = bitmap;
                    }
                    if (dzcVar.D) {
                        dzcVar.c();
                    }
                    ezcVar.h0();
                    return;
                }
                return;
            case 4:
                nzc nzcVar = (nzc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nzcVar.getResourceProvider(), nzcVar.getParentActivity());
                alertDialog$Builder.a.S = pf6.M0(2131742768, null);
                alertDialog$Builder.a.U = pf6.M0(2131742771, null);
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.j(pf6.M0(2131742773, null), new o98(nzcVar, (c) this.d, (j65) this.c, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 5:
                x1d x1dVar = (x1d) this.d;
                ol.d3(new w1d((y1d) this.b, x1dVar, a2d.e(x1dVar.a, new tdb((File) this.c, (byte) 5))));
                return;
            case 6:
                String str = (String) this.c;
                String str2 = (String) this.b;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        ve4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    ve4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = b3d.a;
                    ve4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    b3d.d = null;
                    ky0 ky0Var = b3d.c;
                    if (ky0Var != null) {
                        ky0Var.dismiss();
                        b3d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = op8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                ve4.b(p.toString());
                BigInteger bigInteger2 = b3d.a;
                if (bArr.length != 272) {
                    ve4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                rn2 rn2Var = b3d.d;
                if (rn2Var != null && Arrays.equals((byte[]) rn2Var.b, copyOfRange)) {
                    ve4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                ve4.b("wear-auth: new session " + b3d.c(copyOfRange) + " from " + str2);
                b3d.d = new rn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        stbVar = S.getResourceProvider();
                    } else {
                        stbVar = null;
                    }
                    ky0 ky0Var2 = b3d.c;
                    if (ky0Var2 != null) {
                        ky0Var2.dismiss();
                        b3d.c = null;
                    }
                    ky0 h = dn9.h(1, stbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.N = frameLayout;
                    int i3 = ygc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (ygc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new ysa((byte) 15));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = ol.M(14.0f);
                        int i5 = xtb.i5;
                        Drawable b0 = xtb.b0(M, xtb.v0(i5, stbVar));
                        rub M2 = vub.M(i5);
                        frameLayout3.setBackground(b0);
                        vub.j(frameLayout3, b0, M2, null, stbVar);
                        af0 af0Var = new af0(context);
                        af0Var.setRoundRadius(ol.M(14.0f));
                        af0Var.getImageReceiver().B0 = true;
                        oc0 oc0Var = new oc0((stb) null);
                        int[] iArr2 = {ygc.t0};
                        TLRPC.User f = ygc.h(iArr2[0]).f();
                        oc0Var.q(f);
                        af0Var.g(f, oc0Var);
                        frameLayout3.addView(af0Var, tye.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        vub.s(imageView, xtb.r5, stbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, tye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, tye.e(52, 28, 17));
                        frameLayout2.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, tye.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        e5f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout j = dn9.j(context, 1);
                        frameLayout.addView(j, tye.e(-1, -1, 119));
                        af0 af0Var2 = new af0(context);
                        j.addView(af0Var2, tye.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        hw6.d0(i3).f2(af0Var2, "Utya3D", "😎", "130_130");
                        int i6 = xtb.j5;
                        TextView b = u6f.b(context, 20.0f, i6, true, stbVar);
                        dn9.q(b, 17, null, 2131742488);
                        j.addView(b, tye.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = u6f.b(context, 14.0f, i6, false, null);
                        dn9.q(b2, 17, null, 2131742489);
                        j.addView(b2, tye.t(-1, -2, 49, 32, 0, 32, 24));
                        a61 i7 = utb.i(24, stbVar, context, true);
                        i7.setText(pf6.M0(2131747968, null));
                        j.addView(i7, tye.t(-1, 48, 7, 12, 12, 12, 8));
                        int i8 = xtb.a7;
                        h.p0(i8);
                        h.I(i8);
                        frameLayout2.setOnClickListener(new eg(h, frameLayout3, arrayList, iArr2, oc0Var, af0Var, (byte) 5));
                        i7.setOnClickListener(new aob(i7, iArr2, (byte) 25));
                        b3d.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 7:
                j4d j4dVar = (j4d) this.b;
                i4d i4dVar = (i4d) this.d;
                Bitmap bitmap2 = (Bitmap) this.c;
                j4dVar.getClass();
                if (j4d.f != null) {
                    if ((i4dVar.d > 0 && i4dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        j4dVar.d.put(i4dVar.b, bitmap2);
                        if (z) {
                            int i9 = i4dVar.d;
                            int i10 = i4dVar.e;
                            if (i9 == 0) {
                                if (i10 == 0) {
                                    i4dVar.d = bitmap2.getWidth();
                                    i4dVar.e = bitmap2.getHeight();
                                } else {
                                    i4dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * i4dVar.e);
                                }
                            } else if (i10 == 0) {
                                i4dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * i4dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) j4d.f.remove(i4dVar.b);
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
                h5d h5dVar = (h5d) this.b;
                WebView webView = (WebView) this.d;
                zy5 zy5Var = (zy5) this.c;
                synchronized (h5dVar.a) {
                    if (!h5dVar.u && h5dVar.o == webView && h5dVar.p == zy5Var && !h5dVar.r) {
                        if (h5dVar.s) {
                            ve4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            h5dVar.q();
                            return;
                        }
                        h5dVar.s = true;
                        ve4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        h5dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).p((f7d) this.d, (String) this.c);
                return;
        }
    }

    public lyc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public lyc(WalletEngine2 walletEngine2, r85 r85Var, jic jicVar) {
        this.a = (byte) 2;
        this.d = walletEngine2;
        this.c = r85Var;
        this.b = jicVar;
    }

    public lyc(byte[] bArr, String str, String str2) {
        this.a = (byte) 6;
        this.c = str;
        this.b = str2;
        this.d = bArr;
    }
}
