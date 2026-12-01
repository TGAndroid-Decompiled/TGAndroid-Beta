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
public final class h9b implements ohc {
    public final byte a;
    public final Object b;

    public h9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long duration;
        float f;
        float f2;
        qec qecVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                u9b u9bVar = (u9b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                u9bVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = nv6.b0(u9bVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_stickers_renameStickerSet, new ih1((vhc) obj2, (byte) 3));
                return;
            case 1:
                tdb tdbVar = (tdb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                qec qecVar2 = (qec) obj2;
                if (tdbVar.Y1 || tdbVar.X1 != null) {
                    TLRPC.WebPage webPage = tdbVar.X1;
                    ndb ndbVar = new ndb(tdbVar, (byte) 0);
                    int i = rdb.b;
                    hdc L = hdc.L(rdb.class);
                    L.H = webPage;
                    L.E = ndbVar;
                    arrayList.add(L);
                }
                arrayList.add(hdc.k(tdbVar.P1));
                arrayList.add(hdc.C(1, null));
                hdc i2 = hdc.i(2, ue6.M0(2131744281, null));
                i2.M(tdbVar.d2);
                arrayList.add(i2);
                if (tdbVar.d2) {
                    arrayList.add(hdc.k(tdbVar.Q1));
                }
                arrayList.add(hdc.C(3, null));
                arrayList.add(hdc.k(tdbVar.R1));
                return;
            case 2:
                vgb vgbVar = (vgb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (vgbVar.Y0.getDuration() < 100) {
                    duration = vgbVar.L1.h0;
                } else {
                    duration = vgbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                ddb ddbVar = vgbVar.L1;
                float f4 = ddbVar.a0;
                float f5 = ddbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j = f6 * f7;
                kgb kgbVar = vgbVar.Y0;
                long j2 = (f5 * f7) + ((float) j);
                vgbVar.N1 = j2;
                kgbVar.m(j2);
                zfb zfbVar = vgbVar.w1;
                if (zfbVar != null) {
                    zfbVar.setCoverTime(vgbVar.N1);
                }
                ddb ddbVar2 = vgbVar.L1;
                if (ddbVar2 != null && ddbVar2.g) {
                    ddbVar2.j = true;
                    return;
                }
                return;
            case 3:
                ((ekb) obj3).Z((ArrayList) obj, (qec) obj2);
                return;
            case 4:
                ((wmb) obj3).D0((ArrayList) obj, (qec) obj2);
                return;
            case 5:
                vmb vmbVar = (vmb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                qec qecVar3 = (qec) obj2;
                arrayList2.add(hdc.k(vmbVar.P1));
                arrayList2.add(hdc.k(vmbVar.Q1));
                return;
            case 6:
                ((ixb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 7:
                ((ayb) obj3).Z((ArrayList) obj, (qec) obj2);
                return;
            case 8:
                qyb qybVar = (qyb) obj3;
                c25 c25Var = qybVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                qybVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                qybVar.w = paint;
                Bitmap bitmap2 = qybVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                qybVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (etb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                gl.i(colorMatrix, f);
                if (etb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                gl.h(colorMatrix, f2);
                qybVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                qybVar.x = new Matrix();
                c25Var.a(bitmap);
                fl0.d(c25Var, qybVar.b);
                qybVar.G.d();
                return;
            case 9:
                w8c w8cVar = (w8c) obj3;
                String str = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                g8c g8cVar = w8cVar.u1;
                v8c v8cVar = w8cVar.D1;
                if (str != null) {
                    w8cVar.K1 = false;
                    w8cVar.v1.setText(w8cVar.H0(str));
                    v8cVar.D(g8cVar);
                    return;
                } else if (!w8cVar.I) {
                    int i3 = 2131743591;
                    if (w8cVar.K1) {
                        w8cVar.dismiss();
                        or7 e = or7.e();
                        if (bool2.booleanValue()) {
                            i3 = 2131743592;
                        }
                        e.k(296, 1, ue6.M0(i3, null));
                        return;
                    }
                    p31 p31Var = new p31((FrameLayout) w8cVar.b, w8cVar.H0);
                    if (bool2.booleanValue()) {
                        i3 = 2131743592;
                    }
                    psb.y(null, i3, p31Var, null);
                    r8c r8cVar = w8cVar.s1.e;
                    String str2 = w8cVar.r1;
                    w8cVar.q1 = str2;
                    r8cVar.setText(w8c.E0(str2, null, null));
                    v8cVar.D(g8cVar);
                    return;
                } else {
                    return;
                }
            case 10:
                ((sec) obj3).Z((ArrayList) obj, (qec) obj2);
                return;
            case 11:
                dwc dwcVar = (dwc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    dwcVar.a1 = true;
                    dwcVar.b1 = password.has_password;
                    va vaVar = dwcVar.a;
                    if (vaVar != null && (qecVar = vaVar.g3) != null) {
                        qecVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                tuc tucVar = (tuc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    tucVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        y01.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                tucVar.a((tL_error2 == null || (r9 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                String str3 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((xzc) obj3).h = false;
                return;
            default:
                ((en3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
