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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class bbb implements zec {
    public final byte a;
    public final Object b;

    public bbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long duration;
        float f;
        float f2;
        ccc cccVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                hbb hbbVar = (hbb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar2 = (ccc) obj2;
                if (hbbVar.c2 || hbbVar.b2 != null) {
                    TLRPC.WebPage webPage = hbbVar.b2;
                    cbb cbbVar = new cbb(hbbVar, (byte) 0);
                    int i = fbb.b;
                    tac K = tac.K(fbb.class);
                    K.H = webPage;
                    K.E = cbbVar;
                    arrayList.add(K);
                }
                arrayList.add(tac.k(hbbVar.T1));
                arrayList.add(tac.B(1, null));
                tac i2 = tac.i(2, sc6.M0(2131744283, null));
                i2.L(hbbVar.h2);
                arrayList.add(i2);
                if (hbbVar.h2) {
                    arrayList.add(tac.k(hbbVar.U1));
                }
                arrayList.add(tac.B(3, null));
                arrayList.add(tac.k(hbbVar.V1));
                return;
            case 1:
                jeb jebVar = (jeb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (jebVar.Y0.getDuration() < 100) {
                    duration = jebVar.L1.h0;
                } else {
                    duration = jebVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                rab rabVar = jebVar.L1;
                float f4 = rabVar.a0;
                float f5 = rabVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j = f6 * f7;
                ydb ydbVar = jebVar.Y0;
                long j2 = (f5 * f7) + ((float) j);
                jebVar.N1 = j2;
                ydbVar.m(j2);
                ndb ndbVar = jebVar.w1;
                if (ndbVar != null) {
                    ndbVar.setCoverTime(jebVar.N1);
                }
                rab rabVar2 = jebVar.L1;
                if (rabVar2 != null && rabVar2.g) {
                    rabVar2.j = true;
                    return;
                }
                return;
            case 2:
                ((rhb) obj3).X((ArrayList) obj, (ccc) obj2);
                return;
            case 3:
                ((ikb) obj3).C0((ArrayList) obj, (ccc) obj2);
                return;
            case 4:
                hkb hkbVar = (hkb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                ccc cccVar3 = (ccc) obj2;
                arrayList2.add(tac.k(hkbVar.T1));
                arrayList2.add(tac.k(hkbVar.U1));
                return;
            case 5:
                ((tub) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 6:
                ((mvb) obj3).X((ArrayList) obj, (ccc) obj2);
                return;
            case 7:
                bwb bwbVar = (bwb) obj3;
                k05 k05Var = bwbVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                bwbVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                bwbVar.w = paint;
                Bitmap bitmap2 = bwbVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                bwbVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (pqb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                gl.i(colorMatrix, f);
                if (pqb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                gl.h(colorMatrix, f2);
                bwbVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                bwbVar.x = new Matrix();
                k05Var.a(bitmap);
                uk0.c(k05Var, bwbVar.b);
                bwbVar.G.d();
                return;
            case 8:
                i6c i6cVar = (i6c) obj3;
                String str = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                s5c s5cVar = i6cVar.y1;
                h6c h6cVar = i6cVar.H1;
                if (str != null) {
                    i6cVar.O1 = false;
                    i6cVar.z1.setText(i6cVar.N0(str));
                    h6cVar.D(s5cVar);
                    return;
                } else if (!i6cVar.J) {
                    int i3 = 2131743593;
                    if (i6cVar.O1) {
                        i6cVar.dismiss();
                        ep7 e = ep7.e();
                        if (bool2.booleanValue()) {
                            i3 = 2131743594;
                        }
                        e.k(296, 1, sc6.M0(i3, null));
                        return;
                    }
                    e31 e31Var = new e31((FrameLayout) i6cVar.b, i6cVar.J0);
                    if (bool2.booleanValue()) {
                        i3 = 2131743594;
                    }
                    mqb.x(null, i3, e31Var, null);
                    d6c d6cVar = i6cVar.w1.e;
                    String str2 = i6cVar.v1;
                    i6cVar.u1 = str2;
                    d6cVar.setText(i6c.K0(str2, null, null));
                    h6cVar.D(s5cVar);
                    return;
                } else {
                    return;
                }
            case 9:
                ((ecc) obj3).X((ArrayList) obj, (ccc) obj2);
                return;
            case 10:
                otc otcVar = (otc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    otcVar.V0 = true;
                    otcVar.W0 = password.has_password;
                    va vaVar = otcVar.a;
                    if (vaVar != null && (cccVar = vaVar.g3) != null) {
                        cccVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                asc ascVar = (asc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    ascVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        n01.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                ascVar.a((tL_error2 == null || (r9 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 12:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 13:
                String str3 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((hxc) obj3).h = false;
                return;
            default:
                ((km3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
