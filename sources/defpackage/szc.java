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
public final class szc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public szc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        iwb iwbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                vzc vzcVar = (vzc) this.b;
                qzc qzcVar = (qzc) this.c;
                vzcVar.b = qzcVar;
                qzcVar.m(vzcVar.c);
                vzcVar.h0 = Float.NaN;
                vzcVar.b(vzcVar.d0, vzcVar.g0);
                vzcVar.e.setVisibility(0);
                ((rzc) this.d).run();
                z39 z39Var = vzcVar.d;
                if (z39Var != null) {
                    vzcVar.d = null;
                    z39Var.run();
                    return;
                }
                return;
            case 1:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((la5) this.c, (glc) this.d);
                return;
            case 2:
                ((zkc) this.b).a((Long) this.c, (String) this.d);
                return;
            case 3:
                ((zkc) this.b).a((String) this.c, (String) this.d);
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((la5) this.c, (zkc) this.d);
                return;
            case 5:
                s1d s1dVar = (s1d) this.b;
                int[] iArr = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                s1dVar.C = false;
                t1d t1dVar = s1dVar.d0;
                boolean z2 = t1dVar.b1;
                b0d b0dVar = t1dVar.c;
                if (!z2) {
                    if (s1dVar.u == null) {
                        s1dVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (b0dVar.isShown() && b0dVar.getAlpha() > 0.0f) {
                            r1d r1dVar = s1dVar.r;
                            r1dVar.a(0.0f);
                            r1dVar.b = 1.0f;
                        }
                    }
                    s1dVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && s1dVar.w == null) {
                        s1dVar.w = bitmap;
                    }
                    if (s1dVar.D) {
                        s1dVar.c();
                    }
                    t1dVar.h0();
                    return;
                }
                return;
            case 6:
                c2d c2dVar = (c2d) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c2dVar.getResourceProvider(), c2dVar.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131742715, null);
                alertDialog$Builder.a.U = kh6.M0(2131742718, null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131742720, null), new ic8(c2dVar, (c) this.c, (e85) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 7:
                p4d p4dVar = (p4d) this.c;
                bm.f3(new o4d((q4d) this.b, p4dVar, s4d.e(p4dVar.a, new mgb((File) this.d, (byte) 5))));
                return;
            case 8:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        mf4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    mf4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = s5d.a;
                    mf4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    s5d.d = null;
                    vy0 vy0Var = s5d.c;
                    if (vy0Var != null) {
                        vy0Var.dismiss();
                        s5d.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = js8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                mf4.b(p.toString());
                BigInteger bigInteger2 = s5d.a;
                if (bArr.length != 272) {
                    mf4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                ao2 ao2Var = s5d.d;
                if (ao2Var != null && Arrays.equals((byte[]) ao2Var.b, copyOfRange)) {
                    mf4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                mf4.b("wear-auth: new session " + s5d.c(copyOfRange) + " from " + str2);
                s5d.d = new ao2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        iwbVar = S.getResourceProvider();
                    } else {
                        iwbVar = null;
                    }
                    vy0 vy0Var2 = s5d.c;
                    if (vy0Var2 != null) {
                        vy0Var2.dismiss();
                        s5d.c = null;
                    }
                    vy0 h = op9.h(1, iwbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.N = frameLayout;
                    int i3 = njc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (njc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new hma((byte) 18));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = bm.M(14.0f);
                        int i5 = nwb.i5;
                        Drawable b0 = nwb.b0(M, nwb.w0(i5, iwbVar));
                        hxb M2 = lxb.M(i5);
                        frameLayout3.setBackground(b0);
                        lxb.j(frameLayout3, b0, M2, null, iwbVar);
                        lf0 lf0Var = new lf0(context);
                        lf0Var.setRoundRadius(bm.M(14.0f));
                        lf0Var.getImageReceiver().B0 = true;
                        zc0 zc0Var = new zc0((iwb) null);
                        int[] iArr2 = {njc.t0};
                        TLRPC.User f = njc.h(iArr2[0]).f();
                        zc0Var.q(f);
                        lf0Var.g(f, zc0Var);
                        frameLayout3.addView(lf0Var, k1f.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        lxb.s(imageView, nwb.r5, iwbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, k1f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, k1f.e(52, 28, 17));
                        frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, k1f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        w7f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout j = op9.j(context, 1);
                        frameLayout.addView(j, k1f.e(-1, -1, 119));
                        lf0 lf0Var2 = new lf0(context);
                        j.addView(lf0Var2, k1f.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        dy6.d0(i3).f2(lf0Var2, "Utya3D", "😎", "130_130");
                        int i6 = nwb.j5;
                        TextView b = n9f.b(context, 20.0f, i6, true, iwbVar);
                        op9.q(b, 17, null, 2131742435);
                        j.addView(b, k1f.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = n9f.b(context, 14.0f, i6, false, null);
                        op9.q(b2, 17, null, 2131742436);
                        j.addView(b2, k1f.t(-1, -2, 49, 32, 0, 32, 24));
                        l61 i7 = kwb.i(24, iwbVar, context, true);
                        i7.setText(kh6.M0(2131747920, null));
                        j.addView(i7, k1f.t(-1, 48, 7, 12, 12, 12, 8));
                        int i8 = nwb.a7;
                        h.p0(i8);
                        h.I(i8);
                        frameLayout2.setOnClickListener(new rg(h, frameLayout3, arrayList, iArr2, zc0Var, lf0Var, (byte) 5));
                        i7.setOnClickListener(new ahb(i7, iArr2, (byte) 28));
                        s5d.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                z6d z6dVar = (z6d) this.b;
                y6d y6dVar = (y6d) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                z6dVar.getClass();
                if (z6d.f != null) {
                    if ((y6dVar.d > 0 && y6dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        z6dVar.d.put(y6dVar.b, bitmap2);
                        if (z) {
                            int i9 = y6dVar.d;
                            int i10 = y6dVar.e;
                            if (i9 == 0) {
                                if (i10 == 0) {
                                    y6dVar.d = bitmap2.getWidth();
                                    y6dVar.e = bitmap2.getHeight();
                                } else {
                                    y6dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * y6dVar.e);
                                }
                            } else if (i10 == 0) {
                                y6dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * y6dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) z6d.f.remove(y6dVar.b);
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
                x7d x7dVar = (x7d) this.b;
                WebView webView = (WebView) this.c;
                t06 t06Var = (t06) this.d;
                synchronized (x7dVar.a) {
                    if (!x7dVar.u && x7dVar.o == webView && x7dVar.p == t06Var && !x7dVar.r) {
                        if (x7dVar.s) {
                            mf4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            x7dVar.q();
                            return;
                        }
                        x7dVar.s = true;
                        mf4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        x7dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).q((v9d) this.c, (String) this.d);
                return;
        }
    }
}
