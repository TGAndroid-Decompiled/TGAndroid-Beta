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
public final class hp9 implements xmc {
    public final byte a;
    public final Object b;

    public hp9(Object obj, byte b) {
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
                ((tp9) obj2).Q.X1((TL_iv.RichMessage) obj);
                return;
            case 1:
                jr9 jr9Var = (jr9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    jr9Var.U1(pageblockmath);
                    return;
                }
                return;
            case 2:
                bz9 bz9Var = (bz9) obj2;
                if (((Boolean) obj).booleanValue() && !bz9Var.w) {
                    bz9Var.n = true;
                    bz9Var.R = true;
                    bz9Var.E(false);
                    pg6.N = bz9Var;
                    bz9Var.S = NativeInstance.createVideoCapturer(bz9Var.Q, bz9Var.R ? 1 : 0);
                    bz9Var.M();
                    bz9Var.I();
                    bz9Var.n();
                    rv7.f(bz9Var.e).k(178, Long.valueOf(bz9Var.f.id));
                    return;
                }
                return;
            case 3:
                qmc qmcVar = (qmc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (cyb.I.o()) {
                    f4 = 0.04f;
                }
                bm.i(colorMatrix, f4);
                if (cyb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                bm.h(colorMatrix, f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (cyb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!cyb.I.o()) {
                    if (cyb.I.o()) {
                        f3 = -0.2f;
                    }
                    bm.h(colorMatrix2, f3);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                qmcVar.a(l, l2);
                return;
            case 4:
                qaa qaaVar = (qaa) obj2;
                Long l3 = (Long) obj;
                qaaVar.u2 = false;
                if (l3 != null) {
                    user = lj7.s1(qaaVar.a).X1(l3);
                }
                qaaVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                qaaVar.v2 = z;
                if (user != null) {
                    qaaVar.W0();
                    return;
                }
                return;
            case 5:
                HashMap hashMap = ((lba) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                xca xcaVar = (xca) obj;
                eda edaVar = ((bda) obj2).e;
                while (true) {
                    ArrayList arrayList = edaVar.H;
                    if (i < arrayList.size()) {
                        if (xcaVar != arrayList.get(i)) {
                            ((xca) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                ho0.j(((yda) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 8:
                zka zkaVar = (zka) obj2;
                hm9 hm9Var = (hm9) obj;
                zkaVar.T = null;
                if (zkaVar.getParentActivity() != null) {
                    zkaVar.l0(hm9Var);
                    return;
                }
                return;
            case 9:
                x0b x0bVar = (x0b) obj2;
                Integer num = (Integer) obj;
                x0bVar.Z1.g();
                x0bVar.b2.O(true);
                return;
            case 10:
                b3b b3bVar = (b3b) obj2;
                b3bVar.s = new Matrix();
                b3bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                b3bVar.r = bitmapShader;
                Paint paint = b3bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 11:
                z4b z4bVar = (z4b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = ye6.e(131072);
                if (z4bVar.e != e) {
                    z4bVar.e = e;
                    z4bVar.invalidate();
                    return;
                }
                return;
            case 12:
                ((d7b) obj2).T((TL_stars.StarGifts) obj);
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
                            concat = hi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = hi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(hi6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = hi6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = hi6.K("Gift2Availability4Value", i2, ',', hi6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 15:
                ((StickersActivity) obj2).r0((View) obj);
                return;
            case 16:
                zgb zgbVar = (zgb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                zgbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    zgbVar.m = true;
                    zgbVar.l = str;
                    zgbVar.f = TextUtils.isEmpty(str);
                    View view = zgbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = zgbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                mib mibVar = (mib) obj2;
                mibVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                mibVar.s = paint2;
                Bitmap bitmap2 = mibVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                mibVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (cyb.I.o()) {
                    f4 = 0.08f;
                }
                bm.i(colorMatrix4, f4);
                if (cyb.I.o()) {
                    f3 = -0.02f;
                }
                bm.h(colorMatrix4, f3);
                mibVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                mibVar.w = new Matrix();
                return;
            case 18:
                sib sibVar = (sib) obj2;
                wc6 wc6Var = (wc6) obj;
                if (wc6Var == null) {
                    sibVar.U0();
                    return;
                }
                sibVar.f2 = wc6Var.e;
                sibVar.e2 = wc6Var.f;
                return;
            case 19:
                ((ojb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 20:
                ((ukb) obj2).h((xmc) obj);
                return;
            case 21:
                wob wobVar = (wob) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = wobVar.a;
                TLRPC.UserFull Y1 = lj7.s1(i4).Y1(dlc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    zl7.a0(i4).p2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new hw8(wobVar, Y1, tL_birthday, (byte) 26), 1024);
                lj7.s1(i4).j2();
                lj7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                rv7.f(i4).k(110, new Object[0]);
                return;
            case 22:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                return;
            case 23:
                ((rs1) obj2).E(((Integer) obj).intValue());
                return;
            case 24:
                ((z9c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 25:
                wjc wjcVar = (wjc) obj2;
                wjcVar.h3.R(wjcVar.V((View) obj), wjcVar.l3);
                return;
            case 26:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((wuc) obj2).v(true);
                return;
            case 27:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 28:
                ((fyc) ((zha) obj2).e).n(obj);
                return;
            default:
                bm.f3(new xxc((n3d) obj2, (TLRPC.UserFull) obj, (byte) 17));
                return;
        }
    }
}
