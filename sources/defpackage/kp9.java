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
public final class kp9 implements cnc {
    public final byte a;
    public final Object b;

    public kp9(Object obj, byte b) {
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
                ((wp9) obj2).Q.X1((TL_iv.RichMessage) obj);
                return;
            case 1:
                mr9 mr9Var = (mr9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    mr9Var.U1(pageblockmath);
                    return;
                }
                return;
            case 2:
                ez9 ez9Var = (ez9) obj2;
                if (((Boolean) obj).booleanValue() && !ez9Var.w) {
                    ez9Var.n = true;
                    ez9Var.R = true;
                    ez9Var.E(false);
                    sg6.N = ez9Var;
                    ez9Var.S = NativeInstance.createVideoCapturer(ez9Var.Q, ez9Var.R ? 1 : 0);
                    ez9Var.M();
                    ez9Var.I();
                    ez9Var.n();
                    uv7.f(ez9Var.e).k(178, Long.valueOf(ez9Var.f.id));
                    return;
                }
                return;
            case 3:
                vmc vmcVar = (vmc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (gyb.I.o()) {
                    f4 = 0.04f;
                }
                bm.i(colorMatrix, f4);
                if (gyb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                bm.h(colorMatrix, f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (gyb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!gyb.I.o()) {
                    if (gyb.I.o()) {
                        f3 = -0.2f;
                    }
                    bm.h(colorMatrix2, f3);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                vmcVar.a(l, l2);
                return;
            case 4:
                taa taaVar = (taa) obj2;
                Long l3 = (Long) obj;
                taaVar.u2 = false;
                if (l3 != null) {
                    user = oj7.s1(taaVar.a).X1(l3);
                }
                taaVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                taaVar.v2 = z;
                if (user != null) {
                    taaVar.W0();
                    return;
                }
                return;
            case 5:
                HashMap hashMap = ((oba) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                ada adaVar = (ada) obj;
                hda hdaVar = ((eda) obj2).e;
                while (true) {
                    ArrayList arrayList = hdaVar.H;
                    if (i < arrayList.size()) {
                        if (adaVar != arrayList.get(i)) {
                            ((ada) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                ho0.j(((bea) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 8:
                cla claVar = (cla) obj2;
                km9 km9Var = (km9) obj;
                claVar.T = null;
                if (claVar.getParentActivity() != null) {
                    claVar.l0(km9Var);
                    return;
                }
                return;
            case 9:
                a1b a1bVar = (a1b) obj2;
                Integer num = (Integer) obj;
                a1bVar.Z1.g();
                a1bVar.b2.O(true);
                return;
            case 10:
                e3b e3bVar = (e3b) obj2;
                e3bVar.s = new Matrix();
                e3bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                e3bVar.r = bitmapShader;
                Paint paint = e3bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 11:
                c5b c5bVar = (c5b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = bf6.e(131072);
                if (c5bVar.e != e) {
                    c5bVar.e = e;
                    c5bVar.invalidate();
                    return;
                }
                return;
            case 12:
                ((g7b) obj2).T((TL_stars.StarGifts) obj);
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
                            concat = ki6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = ki6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = ki6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = ki6.K("Gift2Availability4Value", i2, ',', ki6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 15:
                ((StickersActivity) obj2).r0((View) obj);
                return;
            case 16:
                chb chbVar = (chb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                chbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    chbVar.m = true;
                    chbVar.l = str;
                    chbVar.f = TextUtils.isEmpty(str);
                    View view = chbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = chbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                rib ribVar = (rib) obj2;
                ribVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                ribVar.s = paint2;
                Bitmap bitmap2 = ribVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                ribVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (gyb.I.o()) {
                    f4 = 0.08f;
                }
                bm.i(colorMatrix4, f4);
                if (gyb.I.o()) {
                    f3 = -0.02f;
                }
                bm.h(colorMatrix4, f3);
                ribVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                ribVar.w = new Matrix();
                return;
            case 18:
                xib xibVar = (xib) obj2;
                zc6 zc6Var = (zc6) obj;
                if (zc6Var == null) {
                    xibVar.U0();
                    return;
                }
                xibVar.f2 = zc6Var.e;
                xibVar.e2 = zc6Var.f;
                return;
            case 19:
                ((tjb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 20:
                ((zkb) obj2).h((cnc) obj);
                return;
            case 21:
                bpb bpbVar = (bpb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = bpbVar.a;
                TLRPC.UserFull Y1 = oj7.s1(i4).Y1(ilc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    cm7.a0(i4).p2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new kw8(bpbVar, Y1, tL_birthday, (byte) 26), 1024);
                oj7.s1(i4).j2();
                oj7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                uv7.f(i4).k(110, new Object[0]);
                return;
            case 22:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                return;
            case 23:
                ((rs1) obj2).E(((Integer) obj).intValue());
                return;
            case 24:
                ((dac) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 25:
                akc akcVar = (akc) obj2;
                akcVar.h3.R(akcVar.V((View) obj), akcVar.l3);
                return;
            case 26:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((avc) obj2).v(true);
                return;
            case 27:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 28:
                ((jyc) ((cia) obj2).e).n(obj);
                return;
            default:
                bm.f3(new kwc((r3d) obj2, (TLRPC.UserFull) obj, (byte) 18));
                return;
        }
    }
}
