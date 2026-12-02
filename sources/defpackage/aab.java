package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class aab implements jic {
    public final byte a;
    public final Object b;

    public aab(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long duration;
        float f;
        float f2;
        lfc lfcVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                nab nabVar = (nab) obj3;
                CharSequence charSequence = (CharSequence) obj;
                nabVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = hw6.b0(nabVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_stickers_renameStickerSet, new vh1((qic) obj2, (byte) 3));
                return;
            case 1:
                meb mebVar = (meb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar2 = (lfc) obj2;
                if (mebVar.Y1 || mebVar.X1 != null) {
                    TLRPC.WebPage webPage = mebVar.X1;
                    geb gebVar = new geb(mebVar, (byte) 0);
                    int i = keb.b;
                    cec L = cec.L(keb.class);
                    L.H = webPage;
                    L.E = gebVar;
                    arrayList.add(L);
                }
                arrayList.add(cec.k(mebVar.P1));
                arrayList.add(cec.C(1, null));
                cec i2 = cec.i(2, pf6.M0(2131744277, null));
                i2.M(mebVar.d2);
                arrayList.add(i2);
                if (mebVar.d2) {
                    arrayList.add(cec.k(mebVar.Q1));
                }
                arrayList.add(cec.C(3, null));
                arrayList.add(cec.k(mebVar.R1));
                return;
            case 2:
                ohb ohbVar = (ohb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (ohbVar.Y0.getDuration() < 100) {
                    duration = ohbVar.L1.h0;
                } else {
                    duration = ohbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                wdb wdbVar = ohbVar.L1;
                float f4 = wdbVar.a0;
                float f5 = wdbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j = f6 * f7;
                dhb dhbVar = ohbVar.Y0;
                long j2 = (f5 * f7) + ((float) j);
                ohbVar.N1 = j2;
                dhbVar.m(j2);
                sgb sgbVar = ohbVar.w1;
                if (sgbVar != null) {
                    sgbVar.setCoverTime(ohbVar.N1);
                }
                wdb wdbVar2 = ohbVar.L1;
                if (wdbVar2 != null && wdbVar2.g) {
                    wdbVar2.j = true;
                    return;
                }
                return;
            case 3:
                ((xkb) obj3).Z((ArrayList) obj, (lfc) obj2);
                return;
            case 4:
                ((pnb) obj3).D0((ArrayList) obj, (lfc) obj2);
                return;
            case 5:
                onb onbVar = (onb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                lfc lfcVar3 = (lfc) obj2;
                arrayList2.add(cec.k(onbVar.P1));
                arrayList2.add(cec.k(onbVar.Q1));
                return;
            case 6:
                ((ayb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 7:
                ((tyb) obj3).Z((ArrayList) obj, (lfc) obj2);
                return;
            case 8:
                jzb jzbVar = (jzb) obj3;
                x25 x25Var = jzbVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                jzbVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                jzbVar.w = paint;
                Bitmap bitmap2 = jzbVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                jzbVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (xtb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                ol.i(colorMatrix, f);
                if (xtb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                ol.h(colorMatrix, f2);
                jzbVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                jzbVar.x = new Matrix();
                x25Var.a(bitmap);
                rl0.d(x25Var, jzbVar.b);
                jzbVar.G.d();
                return;
            case 9:
                p9c p9cVar = (p9c) obj3;
                String str = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                z8c z8cVar = p9cVar.u1;
                o9c o9cVar = p9cVar.D1;
                if (str != null) {
                    p9cVar.K1 = false;
                    p9cVar.v1.setText(p9cVar.H0(str));
                    o9cVar.D(z8cVar);
                    return;
                } else if (!p9cVar.I) {
                    int i3 = 2131743587;
                    if (p9cVar.K1) {
                        p9cVar.dismiss();
                        es7 e = es7.e();
                        if (bool2.booleanValue()) {
                            i3 = 2131743588;
                        }
                        e.k(296, 1, pf6.M0(i3, null));
                        return;
                    }
                    b41 b41Var = new b41((FrameLayout) p9cVar.b, p9cVar.H0);
                    if (bool2.booleanValue()) {
                        i3 = 2131743588;
                    }
                    utb.x(null, i3, b41Var, null);
                    k9c k9cVar = p9cVar.s1.e;
                    String str2 = p9cVar.r1;
                    p9cVar.q1 = str2;
                    k9cVar.setText(p9c.E0(str2, null, null));
                    o9cVar.D(z8cVar);
                    return;
                } else {
                    return;
                }
            case 10:
                ((nfc) obj3).Z((ArrayList) obj, (lfc) obj2);
                return;
            case 11:
                ywc ywcVar = (ywc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    ywcVar.a1 = true;
                    ywcVar.b1 = password.has_password;
                    wa waVar = ywcVar.a;
                    if (waVar != null && (lfcVar = waVar.g3) != null) {
                        lfcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ovc ovcVar = (ovc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    ovcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        k11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                ovcVar.a((tL_error2 == null || (r9 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                String str3 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((s0d) obj3).h = false;
                return;
            default:
                ((xn3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
