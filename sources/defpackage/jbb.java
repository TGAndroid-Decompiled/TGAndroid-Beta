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
public final class jbb implements kfc {
    public final byte a;
    public final Object b;

    public jbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long duration;
        float f;
        float f2;
        ncc nccVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                pbb pbbVar = (pbb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar2 = (ncc) obj2;
                if (pbbVar.c2 || pbbVar.b2 != null) {
                    TLRPC.WebPage webPage = pbbVar.b2;
                    kbb kbbVar = new kbb(pbbVar, (byte) 0);
                    int i = nbb.b;
                    ebc K = ebc.K(nbb.class);
                    K.H = webPage;
                    K.E = kbbVar;
                    arrayList.add(K);
                }
                arrayList.add(ebc.k(pbbVar.T1));
                arrayList.add(ebc.B(1, null));
                ebc i2 = ebc.i(2, nd6.M0(2131744259, null));
                i2.L(pbbVar.h2);
                arrayList.add(i2);
                if (pbbVar.h2) {
                    arrayList.add(ebc.k(pbbVar.U1));
                }
                arrayList.add(ebc.B(3, null));
                arrayList.add(ebc.k(pbbVar.V1));
                return;
            case 1:
                seb sebVar = (seb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (sebVar.Y0.getDuration() < 100) {
                    duration = sebVar.L1.h0;
                } else {
                    duration = sebVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                zab zabVar = sebVar.L1;
                float f4 = zabVar.a0;
                float f5 = zabVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j = f6 * f7;
                heb hebVar = sebVar.Y0;
                long j2 = (f5 * f7) + ((float) j);
                sebVar.N1 = j2;
                hebVar.m(j2);
                wdb wdbVar = sebVar.w1;
                if (wdbVar != null) {
                    wdbVar.setCoverTime(sebVar.N1);
                }
                zab zabVar2 = sebVar.L1;
                if (zabVar2 != null && zabVar2.g) {
                    zabVar2.j = true;
                    return;
                }
                return;
            case 2:
                ((bib) obj3).Z((ArrayList) obj, (ncc) obj2);
                return;
            case 3:
                ((tkb) obj3).D0((ArrayList) obj, (ncc) obj2);
                return;
            case 4:
                skb skbVar = (skb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                ncc nccVar3 = (ncc) obj2;
                arrayList2.add(ebc.k(skbVar.T1));
                arrayList2.add(ebc.k(skbVar.U1));
                return;
            case 5:
                ((fvb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 6:
                ((xvb) obj3).Z((ArrayList) obj, (ncc) obj2);
                return;
            case 7:
                lwb lwbVar = (lwb) obj3;
                g15 g15Var = lwbVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                lwbVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                lwbVar.w = paint;
                Bitmap bitmap2 = lwbVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                lwbVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (brb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                hm.i(colorMatrix, f);
                if (brb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                hm.h(colorMatrix, f2);
                lwbVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                lwbVar.x = new Matrix();
                g15Var.a(bitmap);
                ul0.c(g15Var, lwbVar.b);
                lwbVar.G.d();
                return;
            case 8:
                s6c s6cVar = (s6c) obj3;
                String str = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                c6c c6cVar = s6cVar.y1;
                r6c r6cVar = s6cVar.H1;
                if (str != null) {
                    s6cVar.O1 = false;
                    s6cVar.z1.setText(s6cVar.N0(str));
                    r6cVar.D(c6cVar);
                    return;
                } else if (!s6cVar.J) {
                    int i3 = 2131743569;
                    if (s6cVar.O1) {
                        s6cVar.dismiss();
                        op7 e = op7.e();
                        if (bool2.booleanValue()) {
                            i3 = 2131743570;
                        }
                        e.k(296, 1, nd6.M0(i3, null));
                        return;
                    }
                    d41 d41Var = new d41((FrameLayout) s6cVar.b, s6cVar.J0);
                    if (bool2.booleanValue()) {
                        i3 = 2131743570;
                    }
                    yqb.x(null, i3, d41Var, null);
                    n6c n6cVar = s6cVar.w1.e;
                    String str2 = s6cVar.v1;
                    s6cVar.u1 = str2;
                    n6cVar.setText(s6c.K0(str2, null, null));
                    r6cVar.D(c6cVar);
                    return;
                } else {
                    return;
                }
            case 9:
                ((pcc) obj3).Z((ArrayList) obj, (ncc) obj2);
                return;
            case 10:
                ytc ytcVar = (ytc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    ytcVar.V0 = true;
                    ytcVar.W0 = password.has_password;
                    wa waVar = ytcVar.a;
                    if (waVar != null && (nccVar = waVar.g3) != null) {
                        nccVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ksc kscVar = (ksc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    kscVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        m11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                kscVar.a((tL_error2 == null || (r9 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 12:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 13:
                String str3 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((rxc) obj3).h = false;
                return;
            default:
                ((hn3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
