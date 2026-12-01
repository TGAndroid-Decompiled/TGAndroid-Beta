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
public final class d9b implements ihc {
    public final byte a;
    public final Object b;

    public d9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long duration;
        float f;
        float f2;
        lec lecVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                q9b q9bVar = (q9b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                q9bVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = nv6.b0(q9bVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(yfc.t0).sendRequest(tL_stickers_renameStickerSet, new ih1((phc) obj2, (byte) 3));
                return;
            case 1:
                odb odbVar = (odb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                lec lecVar2 = (lec) obj2;
                if (odbVar.Y1 || odbVar.X1 != null) {
                    TLRPC.WebPage webPage = odbVar.X1;
                    jdb jdbVar = new jdb(odbVar, (byte) 0);
                    int i = mdb.b;
                    cdc K = cdc.K(mdb.class);
                    K.H = webPage;
                    K.E = jdbVar;
                    arrayList.add(K);
                }
                arrayList.add(cdc.k(odbVar.P1));
                arrayList.add(cdc.B(1, null));
                cdc i2 = cdc.i(2, ue6.M0(2131744283, null));
                i2.L(odbVar.d2);
                arrayList.add(i2);
                if (odbVar.d2) {
                    arrayList.add(cdc.k(odbVar.Q1));
                }
                arrayList.add(cdc.B(3, null));
                arrayList.add(cdc.k(odbVar.R1));
                return;
            case 2:
                rgb rgbVar = (rgb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (rgbVar.Y0.getDuration() < 100) {
                    duration = rgbVar.L1.h0;
                } else {
                    duration = rgbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                zcb zcbVar = rgbVar.L1;
                float f4 = zcbVar.a0;
                float f5 = zcbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j = f6 * f7;
                ggb ggbVar = rgbVar.Y0;
                long j2 = (f5 * f7) + ((float) j);
                rgbVar.N1 = j2;
                ggbVar.m(j2);
                vfb vfbVar = rgbVar.w1;
                if (vfbVar != null) {
                    vfbVar.setCoverTime(rgbVar.N1);
                }
                zcb zcbVar2 = rgbVar.L1;
                if (zcbVar2 != null && zcbVar2.g) {
                    zcbVar2.j = true;
                    return;
                }
                return;
            case 3:
                ((akb) obj3).Y((ArrayList) obj, (lec) obj2);
                return;
            case 4:
                ((smb) obj3).C0((ArrayList) obj, (lec) obj2);
                return;
            case 5:
                rmb rmbVar = (rmb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                lec lecVar3 = (lec) obj2;
                arrayList2.add(cdc.k(rmbVar.P1));
                arrayList2.add(cdc.k(rmbVar.Q1));
                return;
            case 6:
                ((dxb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 7:
                ((wxb) obj3).Y((ArrayList) obj, (lec) obj2);
                return;
            case 8:
                lyb lybVar = (lyb) obj3;
                c25 c25Var = lybVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                lybVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                lybVar.w = paint;
                Bitmap bitmap2 = lybVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                lybVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (zsb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                gl.i(colorMatrix, f);
                if (zsb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                gl.h(colorMatrix, f2);
                lybVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                lybVar.x = new Matrix();
                c25Var.a(bitmap);
                fl0.d(c25Var, lybVar.b);
                lybVar.G.d();
                return;
            case 9:
                r8c r8cVar = (r8c) obj3;
                String str = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                b8c b8cVar = r8cVar.u1;
                q8c q8cVar = r8cVar.D1;
                if (str != null) {
                    r8cVar.K1 = false;
                    r8cVar.v1.setText(r8cVar.H0(str));
                    q8cVar.D(b8cVar);
                    return;
                } else if (!r8cVar.I) {
                    int i3 = 2131743593;
                    if (r8cVar.K1) {
                        r8cVar.dismiss();
                        kr7 e = kr7.e();
                        if (bool2.booleanValue()) {
                            i3 = 2131743594;
                        }
                        e.k(296, 1, ue6.M0(i3, null));
                        return;
                    }
                    p31 p31Var = new p31((FrameLayout) r8cVar.b, r8cVar.H0);
                    if (bool2.booleanValue()) {
                        i3 = 2131743594;
                    }
                    ksb.y(null, i3, p31Var, null);
                    m8c m8cVar = r8cVar.s1.e;
                    String str2 = r8cVar.r1;
                    r8cVar.q1 = str2;
                    m8cVar.setText(r8c.E0(str2, null, null));
                    q8cVar.D(b8cVar);
                    return;
                } else {
                    return;
                }
            case 10:
                ((nec) obj3).Y((ArrayList) obj, (lec) obj2);
                return;
            case 11:
                zvc zvcVar = (zvc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    zvcVar.a1 = true;
                    zvcVar.b1 = password.has_password;
                    va vaVar = zvcVar.a;
                    if (vaVar != null && (lecVar = vaVar.g3) != null) {
                        lecVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ouc oucVar = (ouc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    oucVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        y01.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                oucVar.a((tL_error2 == null || (r9 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                String str3 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((szc) obj3).h = false;
                return;
            default:
                ((en3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
