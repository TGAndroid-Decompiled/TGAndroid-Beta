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
public final class tyc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tyc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        hvb hvbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                wyc wycVar = (wyc) this.b;
                ryc rycVar = (ryc) this.c;
                wycVar.b = rycVar;
                rycVar.m(wycVar.c);
                wycVar.h0 = Float.NaN;
                wycVar.b(wycVar.d0, wycVar.g0);
                wycVar.e.setVisibility(0);
                ((syc) this.d).run();
                f29 f29Var = wycVar.d;
                if (f29Var != null) {
                    wycVar.d = null;
                    f29Var.run();
                    return;
                }
                return;
            case 1:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((a95) this.c, (fkc) this.d);
                return;
            case 2:
                ((yjc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 3:
                ((yjc) this.b).a((String) this.c, (String) this.d);
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((a95) this.c, (yjc) this.d);
                return;
            case 5:
                s0d s0dVar = (s0d) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                s0dVar.C = false;
                t0d t0dVar = s0dVar.d0;
                boolean z2 = t0dVar.b1;
                czc czcVar = t0dVar.c;
                if (!z2) {
                    if (s0dVar.u == null) {
                        s0dVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (czcVar.isShown() && czcVar.getAlpha() > 0.0f) {
                            r0d r0dVar = s0dVar.r;
                            r0dVar.a(0.0f);
                            r0dVar.b = 1.0f;
                        }
                    }
                    s0dVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && s0dVar.w == null) {
                        s0dVar.w = bitmap;
                    }
                    if (s0dVar.D) {
                        s0dVar.c();
                    }
                    t0dVar.h0();
                    return;
                }
                return;
            case 6:
                c1d c1dVar = (c1d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c1dVar.getResourceProvider(), c1dVar.getParentActivity());
                alertDialog$Builder.a.S = ag6.M0(2131742723, null);
                alertDialog$Builder.a.U = ag6.M0(2131742726, null);
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.j(ag6.M0(2131742728, null), new wa8(c1dVar, (c) this.c, (s65) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 7:
                n3d n3dVar = (n3d) this.c;
                pl.e3(new m3d((o3d) this.b, n3dVar, q3d.e(n3dVar.a, new ifb((File) this.d, (byte) 5))));
                return;
            case 8:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        ef4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    ef4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = q4d.a;
                    ef4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    q4d.d = null;
                    ly0 ly0Var = q4d.c;
                    if (ly0Var != null) {
                        ly0Var.dismiss();
                        q4d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = xq8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                ef4.b(p.toString());
                BigInteger bigInteger2 = q4d.a;
                if (bArr.length != 272) {
                    ef4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                rn2 rn2Var = q4d.d;
                if (rn2Var != null && Arrays.equals((byte[]) rn2Var.b, copyOfRange)) {
                    ef4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                ef4.b("wear-auth: new session " + q4d.c(copyOfRange) + " from " + str2);
                q4d.d = new rn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        hvbVar = S.getResourceProvider();
                    } else {
                        hvbVar = null;
                    }
                    ly0 ly0Var2 = q4d.c;
                    if (ly0Var2 != null) {
                        ly0Var2.dismiss();
                        q4d.c = null;
                    }
                    ly0 h = io9.h(1, hvbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.N = frameLayout;
                    int i3 = nic.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (nic.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new kua((byte) 15));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = pl.M(14.0f);
                        int i5 = lvb.i5;
                        Drawable b0 = lvb.b0(M, lvb.v0(i5, hvbVar));
                        fwb M2 = jwb.M(i5);
                        frameLayout3.setBackground(b0);
                        jwb.j(frameLayout3, b0, M2, null, hvbVar);
                        bf0 bf0Var = new bf0(context);
                        bf0Var.setRoundRadius(pl.M(14.0f));
                        bf0Var.getImageReceiver().B0 = true;
                        pc0 pc0Var = new pc0((hvb) null);
                        int[] iArr2 = {nic.t0};
                        TLRPC.User f = nic.h(iArr2[0]).f();
                        pc0Var.q(f);
                        bf0Var.g(f, pc0Var);
                        frameLayout3.addView(bf0Var, j0f.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        jwb.s(imageView, lvb.r5, hvbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, j0f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, j0f.e(52, 28, 17));
                        frameLayout2.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, j0f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        x6f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout i6 = io9.i(context, 1);
                        frameLayout.addView(i6, j0f.e(-1, -1, 119));
                        bf0 bf0Var2 = new bf0(context);
                        i6.addView(bf0Var2, j0f.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        sw6.d0(i3).f2(bf0Var2, "Utya3D", "😎", "130_130");
                        int i7 = lvb.j5;
                        TextView b = n8f.b(context, 20.0f, i7, true, hvbVar);
                        io9.p(b, 17, null, 2131742443);
                        i6.addView(b, j0f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = n8f.b(context, 14.0f, i7, false, null);
                        io9.p(b2, 17, null, 2131742444);
                        i6.addView(b2, j0f.t(-1, -2, 49, 32, 0, 32, 24));
                        b61 i8 = wub.i(24, hvbVar, context, true);
                        i8.setText(ag6.M0(2131747928, null));
                        i6.addView(i8, j0f.t(-1, 48, 7, 12, 12, 12, 8));
                        int i9 = lvb.a7;
                        h.p0(i9);
                        h.H(i9);
                        frameLayout2.setOnClickListener(new fg(h, frameLayout3, arrayList, iArr2, pc0Var, bf0Var, (byte) 5));
                        i8.setOnClickListener(new npb(i8, iArr2, (byte) 26));
                        q4d.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                y5d y5dVar = (y5d) this.b;
                x5d x5dVar = (x5d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                y5dVar.getClass();
                if (y5d.f != null) {
                    if ((x5dVar.d > 0 && x5dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        y5dVar.d.put(x5dVar.b, bitmap2);
                        if (z) {
                            int i10 = x5dVar.d;
                            int i11 = x5dVar.e;
                            if (i10 == 0) {
                                if (i11 == 0) {
                                    x5dVar.d = bitmap2.getWidth();
                                    x5dVar.e = bitmap2.getHeight();
                                } else {
                                    x5dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * x5dVar.e);
                                }
                            } else if (i11 == 0) {
                                x5dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * x5dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) y5d.f.remove(x5dVar.b);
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
                w6d w6dVar = (w6d) this.b;
                WebView webView = (WebView) this.c;
                kz5 kz5Var = (kz5) this.d;
                synchronized (w6dVar.a) {
                    if (!w6dVar.u && w6dVar.o == webView && w6dVar.p == kz5Var && !w6dVar.r) {
                        if (w6dVar.s) {
                            ef4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            w6dVar.q();
                            return;
                        }
                        w6dVar.s = true;
                        ef4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        w6dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).q((w8d) this.c, (String) this.d);
                return;
        }
    }
}
