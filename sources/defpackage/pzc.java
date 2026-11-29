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
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.x;
public final class pzc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pzc(x xVar, u3d u3dVar, String str) {
        this.a = (byte) 3;
        this.c = xVar;
        this.d = u3dVar;
        this.b = str;
    }

    @Override
    public final void run() {
        wqb wqbVar;
        Object obj;
        int i = 0;
        boolean z = true;
        switch (this.a) {
            case 0:
                String str = (String) this.b;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i2 = WearAuthListenerService.r;
                str.getClass();
                if (!str.equals("/tg-wear-auth/offer")) {
                    if (!str.equals("/tg-wear-auth/cancel")) {
                        fd4.b("wear-auth: unexpected path ".concat(str));
                        return;
                    }
                    fd4.b("wear-auth: cancel from " + str2);
                    BigInteger bigInteger = szc.a;
                    fd4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    szc.d = null;
                    my0 my0Var = szc.c;
                    if (my0Var != null) {
                        my0Var.dismiss();
                        szc.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = um8.p("wear-auth: offer from ", str2, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                fd4.b(p.toString());
                BigInteger bigInteger2 = szc.a;
                if (bArr.length != 272) {
                    fd4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                hn2 hn2Var = szc.d;
                if (hn2Var != null && Arrays.equals((byte[]) hn2Var.b, copyOfRange)) {
                    fd4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                fd4.b("wear-auth: new session " + szc.c(copyOfRange) + " from " + str2);
                szc.d = new hn2(copyOfRange, copyOfRange2, str2);
                Context context = LaunchActivity.H1;
                if (context == null) {
                    context = a.b;
                }
                if (context != null) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        wqbVar = S.getResourceProvider();
                    } else {
                        wqbVar = null;
                    }
                    my0 my0Var2 = szc.c;
                    if (my0Var2 != null) {
                        my0Var2.dismiss();
                        szc.c = null;
                    }
                    my0 h = mk9.h(1, wqbVar, context, false);
                    FrameLayout frameLayout = new FrameLayout(context);
                    h.O = frameLayout;
                    int i3 = aec.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i4 = 0; i4 < 4; i4++) {
                        if (aec.h(i4).o()) {
                            if (!ConnectionsManager.getInstance(i4).isTestBackend()) {
                                i3 = i4;
                            }
                            arrayList.add(Integer.valueOf(i4));
                        }
                    }
                    Collections.sort(arrayList, new bqa((byte) 15));
                    if (!arrayList.isEmpty()) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        int L = hm.L(14.0f);
                        int i5 = brb.i5;
                        Drawable b0 = brb.b0(L, brb.v0(i5, wqbVar));
                        wrb M = asb.M(i5);
                        frameLayout3.setBackground(b0);
                        asb.j(frameLayout3, b0, M, null, wqbVar);
                        df0 df0Var = new df0(context);
                        df0Var.setRoundRadius(hm.L(14.0f));
                        df0Var.getImageReceiver().B0 = true;
                        rc0 rc0Var = new rc0((wqb) null);
                        int[] iArr = {aec.t0};
                        TLRPC.User f = aec.h(iArr[0]).f();
                        rc0Var.q(f);
                        df0Var.g(f, rc0Var);
                        frameLayout3.addView(df0Var, dve.e(28, 28, 115));
                        ImageView imageView = new ImageView(context);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        asb.s(imageView, brb.r5, wqbVar, PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(2131230874);
                        frameLayout3.addView(imageView, dve.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                        frameLayout2.addView(frameLayout3, dve.e(52, 28, 17));
                        frameLayout2.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), 0);
                        frameLayout.addView(frameLayout2, dve.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                        s1f.a(frameLayout2);
                        if (arrayList.size() <= 1) {
                            frameLayout2.setVisibility(8);
                        }
                        LinearLayout j = mk9.j(context, 1);
                        frameLayout.addView(j, dve.e(-1, -1, 119));
                        df0 df0Var2 = new df0(context);
                        j.addView(df0Var2, dve.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                        iu6.d0(i3).f2(df0Var2, "Utya3D", "😎", "130_130");
                        int i6 = brb.j5;
                        TextView b = k3f.b(context, 20.0f, i6, true, wqbVar);
                        mk9.q(b, 17, null, 2131742543);
                        j.addView(b, dve.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                        TextView b2 = k3f.b(context, 14.0f, i6, false, null);
                        mk9.q(b2, 17, null, 2131742544);
                        j.addView(b2, dve.t(-1, -2, 49, 32, 0, 32, 24));
                        c61 i7 = yqb.i(24, wqbVar, context, true);
                        i7.setText(nd6.M0(2131747949, null));
                        j.addView(i7, dve.t(-1, 48, 7, 12, 12, 12, 8));
                        int i8 = brb.a7;
                        h.u0(i8);
                        h.L(i8);
                        frameLayout2.setOnClickListener(new xg(h, frameLayout3, arrayList, iArr, rc0Var, df0Var, (byte) 5));
                        i7.setOnClickListener(new jmb(i7, iArr, (byte) 19));
                        szc.c = h;
                        h.show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                z0d z0dVar = (z0d) this.b;
                y0d y0dVar = (y0d) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                z0dVar.getClass();
                if (z0d.f != null) {
                    if ((y0dVar.d > 0 && y0dVar.e > 0) || bitmap == null) {
                        z = false;
                    }
                    if (bitmap != null) {
                        z0dVar.d.put(y0dVar.b, bitmap);
                        if (z) {
                            int i9 = y0dVar.d;
                            int i10 = y0dVar.e;
                            if (i9 == 0) {
                                if (i10 == 0) {
                                    y0dVar.d = bitmap.getWidth();
                                    y0dVar.e = bitmap.getHeight();
                                } else {
                                    y0dVar.d = (int) ((bitmap.getWidth() / bitmap.getHeight()) * y0dVar.e);
                                }
                            } else if (i10 == 0) {
                                y0dVar.e = (int) ((bitmap.getHeight() / bitmap.getWidth()) * y0dVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) z0d.f.remove(y0dVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj2 = arrayList2.get(i);
                            i++;
                            Pair pair = (Pair) obj2;
                            ((ImageReceiver) pair.first).f0(bitmap);
                            if (z && (obj = pair.second) != null) {
                                ((Runnable) obj).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                x1d x1dVar = (x1d) this.b;
                WebView webView = (WebView) this.c;
                yw5 yw5Var = (yw5) this.d;
                synchronized (x1dVar.a) {
                    if (!x1dVar.u && x1dVar.o == webView && x1dVar.p == yw5Var && !x1dVar.r) {
                        if (x1dVar.s) {
                            fd4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                            x1dVar.q();
                            return;
                        }
                        x1dVar.s = true;
                        fd4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                        x1dVar.h();
                        return;
                    }
                    return;
                }
            default:
                ((x) this.c).p((u3d) this.d, (String) this.b);
                return;
        }
    }

    public pzc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
