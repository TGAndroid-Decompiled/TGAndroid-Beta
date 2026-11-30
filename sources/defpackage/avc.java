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
public final class avc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public avc(zec zecVar, String str, String str2) {
        this.a = (byte) 1;
        this.b = zecVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void run() {
        kqb kqbVar;
        Object obj;
        boolean z = true;
        int i = 0;
        switch (this.a) {
            case 0:
                ((zec) this.b).a((Long) this.d, (String) this.c);
                return;
            case 1:
                ((zec) this.b).a((String) this.c, (String) this.d);
                return;
            case 2:
                ((WalletEngine2) this.d).lambda$previewTonConnect$2((w55) this.c, (zec) this.b);
                return;
            case 3:
                svc svcVar = (svc) this.b;
                int[] iArr = (int[]) this.d;
                Bitmap bitmap = (Bitmap) this.c;
                svcVar.C = false;
                tvc tvcVar = svcVar.d0;
                boolean z2 = tvcVar.b1;
                auc aucVar = tvcVar.c;
                if (!z2) {
                    if (svcVar.u == null) {
                        svcVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                        if (aucVar.isShown() && aucVar.getAlpha() > 0.0f) {
                            rvc rvcVar = svcVar.r;
                            rvcVar.a(0.0f);
                            rvcVar.b = 1.0f;
                        }
                    }
                    svcVar.u.setPixels(iArr, 0, 288, 0, 0, 288, 288);
                    if (bitmap != null && svcVar.w == null) {
                        svcVar.w = bitmap;
                    }
                    if (svcVar.D) {
                        svcVar.c();
                    }
                    tvcVar.h0();
                    return;
                }
                return;
            case 4:
                cwc cwcVar = (cwc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cwcVar.getResourceProvider(), cwcVar.getParentActivity());
                alertDialog$Builder.a.S = sc6.M0(2131742774, null);
                alertDialog$Builder.a.U = sc6.M0(2131742777, null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.j(sc6.M0(2131742779, null), new n68(cwcVar, (c) this.d, (w35) this.c, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 5:
                fyc fycVar = (fyc) this.d;
                gl.d3(new eyc((gyc) this.b, fycVar, iyc.e(fycVar.a, new oab((File) this.c, (byte) 5))));
                return;
            case 6:
                String str = (String) this.c;
                String str2 = (String) this.b;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        yc4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    yc4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = izc.a;
                    yc4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    izc.d = null;
                    nx0 nx0Var = izc.c;
                    if (nx0Var != null) {
                        nx0Var.dismiss();
                        izc.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = km8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                yc4.b(p.toString());
                BigInteger bigInteger2 = izc.a;
                if (bArr.length != 272) {
                    yc4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                jm2 jm2Var = izc.d;
                if (jm2Var != null && Arrays.equals((byte[]) jm2Var.b, copyOfRange)) {
                    yc4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                yc4.b("wear-auth: new session " + izc.c(copyOfRange) + " from " + str2);
                izc.d = new jm2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        kqbVar = S.getResourceProvider();
                    } else {
                        kqbVar = null;
                    }
                    nx0 nx0Var2 = izc.c;
                    if (nx0Var2 != null) {
                        nx0Var2.dismiss();
                        izc.c = null;
                    }
                    nx0 h = ck9.h(1, kqbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.O = frameLayout;
                    int i3 = pdc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (pdc.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new spa((byte) 15));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int M = gl.M(14.0f);
                        int i5 = pqb.i5;
                        Drawable b0 = pqb.b0(M, pqb.v0(i5, kqbVar));
                        jrb M2 = nrb.M(i5);
                        frameLayout3.setBackground(b0);
                        nrb.j(frameLayout3, b0, M2, null, kqbVar);
                        de0 de0Var = new de0(context);
                        de0Var.setRoundRadius(gl.M(14.0f));
                        de0Var.getImageReceiver().B0 = true;
                        rb0 rb0Var = new rb0((kqb) null);
                        int[] iArr2 = {pdc.t0};
                        TLRPC.User f = pdc.h(iArr2[0]).f();
                        rb0Var.q(f);
                        de0Var.g(f, rb0Var);
                        frameLayout3.addView(de0Var, que.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        nrb.s(imageView, pqb.r5, kqbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230876);
                        frameLayout3.addView(imageView, que.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, que.e(52, 28, 17));
                        frameLayout2.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                        frameLayout.addView(frameLayout2, que.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        g1f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout j = ck9.j(context, 1);
                        frameLayout.addView(j, que.e(-1, -1, 119));
                        de0 de0Var2 = new de0(context);
                        j.addView(de0Var2, que.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        ot6.d0(i3).f2(de0Var2, "Utya3D", "😎", "130_130");
                        int i6 = pqb.j5;
                        TextView b = y2f.b(context, 20.0f, i6, true, kqbVar);
                        ck9.q(b, 17, null, 2131742567);
                        j.addView(b, que.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = y2f.b(context, 14.0f, i6, false, null);
                        ck9.q(b2, 17, null, 2131742568);
                        j.addView(b2, que.t(-1, -2, 49, 32, 0, 32, 24));
                        d51 i7 = mqb.i(24, kqbVar, context, true);
                        i7.setText(sc6.M0(2131747973, null));
                        j.addView(i7, que.t(-1, 48, 7, 12, 12, 12, 8));
                        int i8 = pqb.a7;
                        h.t0(i8);
                        h.L(i8);
                        frameLayout2.setOnClickListener(new wf(h, frameLayout3, arrayList, iArr2, rb0Var, de0Var, (byte) 5));
                        i7.setOnClickListener(new slb(i7, iArr2, (byte) 20));
                        izc.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 7:
                o0d o0dVar = (o0d) this.b;
                n0d n0dVar = (n0d) this.d;
                Bitmap bitmap2 = (Bitmap) this.c;
                o0dVar.getClass();
                if (o0d.f != null) {
                    if ((n0dVar.d > 0 && n0dVar.e > 0) || bitmap2 == null) {
                        z = false;
                    }
                    if (bitmap2 != null) {
                        o0dVar.d.put(n0dVar.b, bitmap2);
                        if (z) {
                            int i9 = n0dVar.d;
                            int i10 = n0dVar.e;
                            if (i9 == 0) {
                                if (i10 == 0) {
                                    n0dVar.d = bitmap2.getWidth();
                                    n0dVar.e = bitmap2.getHeight();
                                } else {
                                    n0dVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * n0dVar.e);
                                }
                            } else if (i10 == 0) {
                                n0dVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * n0dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) o0d.f.remove(n0dVar.b);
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
                m1d m1dVar = (m1d) this.b;
                WebView webView = (WebView) this.d;
                dw5 dw5Var = (dw5) this.c;
                synchronized (m1dVar.a) {
                    if (!m1dVar.u && m1dVar.o == webView && m1dVar.p == dw5Var && !m1dVar.r) {
                        if (m1dVar.s) {
                            yc4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            m1dVar.q();
                            return;
                        }
                        m1dVar.s = true;
                        yc4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        m1dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.b).p((k3d) this.d, (String) this.c);
                return;
        }
    }

    public avc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    public avc(WalletEngine2 walletEngine2, w55 w55Var, zec zecVar) {
        this.a = (byte) 2;
        this.d = walletEngine2;
        this.c = w55Var;
        this.b = zecVar;
    }

    public avc(byte[] bArr, String str, String str2) {
        this.a = (byte) 6;
        this.c = str;
        this.b = str2;
        this.d = bArr;
    }
}
