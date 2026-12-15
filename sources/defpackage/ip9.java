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
public final class ip9 implements zmc {
    public final byte a;
    public final Object b;

    public ip9(Object obj, byte b) {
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
        byte b = this.a;
        float f3 = -0.07f;
        float f4 = 0.25f;
        TLRPC.User user = null;
        TL_account.TL_birthday tL_birthday = null;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((up9) obj2).Q.X1((TL_iv.RichMessage) obj);
                return;
            case 1:
                kr9 kr9Var = (kr9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    kr9Var.U1(pageblockmath);
                    return;
                }
                return;
            case 2:
                cz9 cz9Var = (cz9) obj2;
                if (((Boolean) obj).booleanValue() && !cz9Var.w) {
                    cz9Var.n = true;
                    cz9Var.R = true;
                    cz9Var.E(false);
                    qg6.N = cz9Var;
                    cz9Var.S = NativeInstance.createVideoCapturer(cz9Var.Q, cz9Var.R ? 1 : 0);
                    cz9Var.M();
                    cz9Var.I();
                    cz9Var.n();
                    sv7.f(cz9Var.e).k(178, Long.valueOf(cz9Var.f.id));
                    return;
                }
                return;
            case 3:
                smc smcVar = (smc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (eyb.I.o()) {
                    f4 = 0.04f;
                }
                bm.i(colorMatrix, f4);
                if (eyb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                bm.h(colorMatrix, f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (eyb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!eyb.I.o()) {
                    if (eyb.I.o()) {
                        f3 = -0.2f;
                    }
                    bm.h(colorMatrix2, f3);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                smcVar.a(l, l2);
                return;
            case 4:
                raa raaVar = (raa) obj2;
                Long l3 = (Long) obj;
                raaVar.u2 = false;
                if (l3 != null) {
                    user = mj7.s1(raaVar.a).X1(l3);
                }
                raaVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                raaVar.v2 = z;
                if (user != null) {
                    raaVar.W0();
                    return;
                }
                return;
            case 5:
                HashMap hashMap = ((mba) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                yca ycaVar = (yca) obj;
                fda fdaVar = ((cda) obj2).e;
                while (true) {
                    ArrayList arrayList = fdaVar.H;
                    if (i < arrayList.size()) {
                        if (ycaVar != arrayList.get(i)) {
                            ((yca) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                ho0.j(((zda) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 8:
                ala alaVar = (ala) obj2;
                im9 im9Var = (im9) obj;
                alaVar.T = null;
                if (alaVar.getParentActivity() != null) {
                    alaVar.l0(im9Var);
                    return;
                }
                return;
            case 9:
                y0b y0bVar = (y0b) obj2;
                Integer num = (Integer) obj;
                y0bVar.Z1.g();
                y0bVar.b2.O(true);
                return;
            case 10:
                c3b c3bVar = (c3b) obj2;
                c3bVar.s = new Matrix();
                c3bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                c3bVar.r = bitmapShader;
                Paint paint = c3bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 11:
                a5b a5bVar = (a5b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = ze6.e(131072);
                if (a5bVar.e != e) {
                    a5bVar.e = e;
                    a5bVar.invalidate();
                    return;
                }
                return;
            case 12:
                ((e7b) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 13:
                ((Boolean) obj).getClass();
                ((vy0) obj2).dismiss();
                return;
            case 14:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = ii6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = ii6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ii6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = ii6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = ii6.K("Gift2Availability4Value", i2, ',', ii6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 15:
                ((StickersActivity) obj2).r0((View) obj);
                return;
            case 16:
                ahb ahbVar = (ahb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                ahbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    ahbVar.m = true;
                    ahbVar.l = str;
                    ahbVar.f = TextUtils.isEmpty(str);
                    View view = ahbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = ahbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                pib pibVar = (pib) obj2;
                pibVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                pibVar.s = paint2;
                Bitmap bitmap2 = pibVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                pibVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (eyb.I.o()) {
                    f4 = 0.08f;
                }
                bm.i(colorMatrix4, f4);
                if (eyb.I.o()) {
                    f3 = -0.02f;
                }
                bm.h(colorMatrix4, f3);
                pibVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                pibVar.w = new Matrix();
                return;
            case 18:
                vib vibVar = (vib) obj2;
                xc6 xc6Var = (xc6) obj;
                if (xc6Var == null) {
                    vibVar.U0();
                    return;
                }
                vibVar.f2 = xc6Var.e;
                vibVar.e2 = xc6Var.f;
                return;
            case 19:
                ((rjb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 20:
                ((xkb) obj2).h((zmc) obj);
                return;
            case 21:
                zob zobVar = (zob) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = zobVar.a;
                TLRPC.UserFull Y1 = mj7.s1(i4).Y1(glc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    am7.a0(i4).p2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new iw8(zobVar, Y1, tL_birthday, (byte) 26), 1024);
                mj7.s1(i4).j2();
                mj7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                sv7.f(i4).k(110, new Object[0]);
                return;
            case 22:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                return;
            case 23:
                ((rs1) obj2).E(((Integer) obj).intValue());
                return;
            case 24:
                ((bac) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 25:
                yjc yjcVar = (yjc) obj2;
                yjcVar.h3.R(yjcVar.V((View) obj), yjcVar.l3);
                return;
            case 26:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((yuc) obj2).v(true);
                return;
            case 27:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 28:
                ((hyc) ((aia) obj2).e).n(obj);
                return;
            default:
                bm.f3(new iwc((p3d) obj2, (TLRPC.UserFull) obj, (byte) 18));
                return;
        }
    }
}
