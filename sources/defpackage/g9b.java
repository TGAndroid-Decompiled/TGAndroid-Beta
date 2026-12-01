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
public final class g9b implements lhc {
    public final byte a;
    public final Object b;

    public g9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long duration;
        float f;
        float f2;
        oec oecVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                t9b t9bVar = (t9b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                t9bVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = ov6.b0(t9bVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(bgc.t0).sendRequest(tL_stickers_renameStickerSet, new ih1((shc) obj2, (byte) 3));
                return;
            case 1:
                rdb rdbVar = (rdb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar2 = (oec) obj2;
                if (rdbVar.Y1 || rdbVar.X1 != null) {
                    TLRPC.WebPage webPage = rdbVar.X1;
                    mdb mdbVar = new mdb(rdbVar, (byte) 0);
                    int i = pdb.b;
                    fdc L = fdc.L(pdb.class);
                    L.H = webPage;
                    L.E = mdbVar;
                    arrayList.add(L);
                }
                arrayList.add(fdc.k(rdbVar.P1));
                arrayList.add(fdc.C(1, null));
                fdc i2 = fdc.i(2, ve6.M0(2131744283, null));
                i2.M(rdbVar.d2);
                arrayList.add(i2);
                if (rdbVar.d2) {
                    arrayList.add(fdc.k(rdbVar.Q1));
                }
                arrayList.add(fdc.C(3, null));
                arrayList.add(fdc.k(rdbVar.R1));
                return;
            case 2:
                ugb ugbVar = (ugb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (ugbVar.Y0.getDuration() < 100) {
                    duration = ugbVar.L1.h0;
                } else {
                    duration = ugbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                cdb cdbVar = ugbVar.L1;
                float f4 = cdbVar.a0;
                float f5 = cdbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j = f6 * f7;
                jgb jgbVar = ugbVar.Y0;
                long j2 = (f5 * f7) + ((float) j);
                ugbVar.N1 = j2;
                jgbVar.m(j2);
                yfb yfbVar = ugbVar.w1;
                if (yfbVar != null) {
                    yfbVar.setCoverTime(ugbVar.N1);
                }
                cdb cdbVar2 = ugbVar.L1;
                if (cdbVar2 != null && cdbVar2.g) {
                    cdbVar2.j = true;
                    return;
                }
                return;
            case 3:
                ((dkb) obj3).Y((ArrayList) obj, (oec) obj2);
                return;
            case 4:
                ((vmb) obj3).C0((ArrayList) obj, (oec) obj2);
                return;
            case 5:
                umb umbVar = (umb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                oec oecVar3 = (oec) obj2;
                arrayList2.add(fdc.k(umbVar.P1));
                arrayList2.add(fdc.k(umbVar.Q1));
                return;
            case 6:
                ((fxb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 7:
                ((zxb) obj3).Y((ArrayList) obj, (oec) obj2);
                return;
            case 8:
                oyb oybVar = (oyb) obj3;
                d25 d25Var = oybVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                oybVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                oybVar.w = paint;
                Bitmap bitmap2 = oybVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                oybVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (ctb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                gl.i(colorMatrix, f);
                if (ctb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                gl.h(colorMatrix, f2);
                oybVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                oybVar.x = new Matrix();
                d25Var.a(bitmap);
                fl0.d(d25Var, oybVar.b);
                oybVar.G.d();
                return;
            case 9:
                u8c u8cVar = (u8c) obj3;
                String str = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                e8c e8cVar = u8cVar.u1;
                t8c t8cVar = u8cVar.D1;
                if (str != null) {
                    u8cVar.K1 = false;
                    u8cVar.v1.setText(u8cVar.H0(str));
                    t8cVar.D(e8cVar);
                    return;
                } else if (!u8cVar.I) {
                    int i3 = 2131743593;
                    if (u8cVar.K1) {
                        u8cVar.dismiss();
                        nr7 e = nr7.e();
                        if (bool2.booleanValue()) {
                            i3 = 2131743594;
                        }
                        e.k(296, 1, ve6.M0(i3, null));
                        return;
                    }
                    p31 p31Var = new p31((FrameLayout) u8cVar.b, u8cVar.H0);
                    if (bool2.booleanValue()) {
                        i3 = 2131743594;
                    }
                    nsb.y(null, i3, p31Var, null);
                    p8c p8cVar = u8cVar.s1.e;
                    String str2 = u8cVar.r1;
                    u8cVar.q1 = str2;
                    p8cVar.setText(u8c.E0(str2, null, null));
                    t8cVar.D(e8cVar);
                    return;
                } else {
                    return;
                }
            case 10:
                ((qec) obj3).Y((ArrayList) obj, (oec) obj2);
                return;
            case 11:
                cwc cwcVar = (cwc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    cwcVar.a1 = true;
                    cwcVar.b1 = password.has_password;
                    va vaVar = cwcVar.a;
                    if (vaVar != null && (oecVar = vaVar.g3) != null) {
                        oecVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ruc rucVar = (ruc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    rucVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        y01.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                rucVar.a((tL_error2 == null || (r9 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                String str3 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((vzc) obj3).h = false;
                return;
            default:
                ((fn3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
