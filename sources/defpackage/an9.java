package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
public final class an9 implements pic {
    public final byte a;
    public final Object b;

    public an9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        float f;
        float f2;
        String K;
        String concat;
        String str;
        CharSequence V;
        kfc kfcVar;
        byte b = this.a;
        float f3 = -0.07f;
        byte b2 = 24;
        float f4 = 0.25f;
        TLRPC.User user = null;
        TL_account.TL_birthday tL_birthday = null;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xn9 xn9Var = (xn9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    xn9Var.U1(pageblockmath);
                    return;
                }
                return;
            case 1:
                mv9 mv9Var = (mv9) obj2;
                if (((Boolean) obj).booleanValue() && !mv9Var.w) {
                    mv9Var.n = true;
                    mv9Var.R = true;
                    mv9Var.E(false);
                    wd6.N = mv9Var;
                    mv9Var.S = NativeInstance.createVideoCapturer(mv9Var.Q, mv9Var.R ? 1 : 0);
                    mv9Var.M();
                    mv9Var.I();
                    mv9Var.n();
                    ds7.f(mv9Var.e).k(176, Long.valueOf(mv9Var.f.id));
                    return;
                }
                return;
            case 2:
                iic iicVar = (iic) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (wtb.I.o()) {
                    f4 = 0.04f;
                }
                ol.i(colorMatrix, f4);
                if (wtb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                ol.h(colorMatrix, f);
                Bitmap l = ol.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (wtb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!wtb.I.o()) {
                    if (wtb.I.o()) {
                        f3 = -0.2f;
                    }
                    ol.h(colorMatrix2, f3);
                }
                Bitmap l2 = ol.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                iicVar.a(l, l2);
                return;
            case 3:
                b7a b7aVar = (b7a) obj2;
                Long l3 = (Long) obj;
                b7aVar.u2 = false;
                if (l3 != null) {
                    user = yg7.s1(b7aVar.a).X1(l3);
                }
                b7aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                b7aVar.v2 = z;
                if (user != null) {
                    b7aVar.W0();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((x7a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                j9a j9aVar = (j9a) obj;
                q9a q9aVar = ((n9a) obj2).e;
                while (true) {
                    ArrayList arrayList = q9aVar.H;
                    if (i < arrayList.size()) {
                        if (j9aVar != arrayList.get(i)) {
                            ((j9a) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                vn0.j(((kaa) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                xwa xwaVar = (xwa) obj2;
                Integer num = (Integer) obj;
                xwaVar.Z1.g();
                xwaVar.b2.O(true);
                return;
            case 8:
                aza azaVar = (aza) obj2;
                azaVar.s = new Matrix();
                azaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                azaVar.r = bitmapShader;
                Paint paint = azaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                ol.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                w0b w0bVar = (w0b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = fc6.e(131072);
                if (w0bVar.e != e) {
                    w0bVar.e = e;
                    w0bVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((b3b) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 11:
                ((Boolean) obj).getClass();
                ((ky0) obj2).dismiss();
                return;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = of6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = of6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(of6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = of6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = of6.K("Gift2Availability4Value", i2, ',', of6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 13:
                ((StickersActivity) obj2).q0((View) obj);
                return;
            case 14:
                vcb vcbVar = (vcb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                vcbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    vcbVar.m = true;
                    vcbVar.l = str;
                    vcbVar.f = TextUtils.isEmpty(str);
                    View view = vcbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = vcbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                eeb eebVar = (eeb) obj2;
                eebVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                eebVar.s = paint2;
                Bitmap bitmap2 = eebVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                eebVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (wtb.I.o()) {
                    f4 = 0.08f;
                }
                ol.i(colorMatrix4, f4);
                if (wtb.I.o()) {
                    f3 = -0.02f;
                }
                ol.h(colorMatrix4, f3);
                eebVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                eebVar.w = new Matrix();
                return;
            case 16:
                leb lebVar = (leb) obj2;
                da6 da6Var = (da6) obj;
                if (da6Var == null) {
                    lebVar.U0();
                    return;
                }
                lebVar.f2 = da6Var.e;
                lebVar.e2 = da6Var.f;
                return;
            case 17:
                ((hfb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((ngb) obj2).h((pic) obj);
                return;
            case 19:
                qkb qkbVar = (qkb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = qkbVar.a;
                TLRPC.UserFull Y1 = yg7.s1(i4).Y1(xgc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    oj7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new ss8(qkbVar, Y1, tL_birthday, (byte) 24), 1024);
                yg7.s1(i4).j2();
                yg7.s1(i4).u4(0L, "BIRTHDAY_SETUP");
                ds7.f(i4).k(108, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((is1) obj2).D(((Integer) obj).intValue());
                return;
            case 22:
                ((q5c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                pfc pfcVar = (pfc) obj2;
                pfcVar.g3.R(pfcVar.U((View) obj), pfcVar.k3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((pqc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((vtc) ((c5d) obj2).e).m(obj);
                return;
            case 27:
                ol.d3(new imc((dzc) obj2, (TLRPC.UserFull) obj, (byte) 26));
                return;
            case 28:
                gzc gzcVar = (gzc) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b2 = 12;
                }
                if (gzcVar.a != b2) {
                    gzcVar.a = b2;
                    gzcVar.Z(gzcVar.getParentActivity());
                    gzcVar.d0();
                    ma6 ma6Var = gzcVar.h;
                    if (gzcVar.s != null) {
                        V = of6.V(null, null, 2131742729, Integer.valueOf(b2));
                    } else {
                        V = of6.V(null, null, 2131742727, Integer.valueOf(b2));
                    }
                    ma6Var.setText(V);
                    return;
                }
                return;
            default:
                z3d z3dVar = (z3d) obj2;
                z3dVar.r = ((ArrayList) obj).size();
                wa waVar = z3dVar.a;
                if (waVar != null && (kfcVar = waVar.g3) != null && waVar.H) {
                    kfcVar.O(true);
                    return;
                }
                return;
        }
    }
}
