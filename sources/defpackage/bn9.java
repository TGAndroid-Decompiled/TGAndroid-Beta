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
public final class bn9 implements qic {
    public final byte a;
    public final Object b;

    public bn9(Object obj, byte b) {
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
        lfc lfcVar;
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
                yn9 yn9Var = (yn9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    yn9Var.U1(pageblockmath);
                    return;
                }
                return;
            case 1:
                nv9 nv9Var = (nv9) obj2;
                if (((Boolean) obj).booleanValue() && !nv9Var.w) {
                    nv9Var.n = true;
                    nv9Var.R = true;
                    nv9Var.E(false);
                    xd6.N = nv9Var;
                    nv9Var.S = NativeInstance.createVideoCapturer(nv9Var.Q, nv9Var.R ? 1 : 0);
                    nv9Var.M();
                    nv9Var.I();
                    nv9Var.n();
                    es7.f(nv9Var.e).k(176, Long.valueOf(nv9Var.f.id));
                    return;
                }
                return;
            case 2:
                jic jicVar = (jic) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (xtb.I.o()) {
                    f4 = 0.04f;
                }
                ol.i(colorMatrix, f4);
                if (xtb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                ol.h(colorMatrix, f);
                Bitmap l = ol.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (xtb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!xtb.I.o()) {
                    if (xtb.I.o()) {
                        f3 = -0.2f;
                    }
                    ol.h(colorMatrix2, f3);
                }
                Bitmap l2 = ol.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                jicVar.a(l, l2);
                return;
            case 3:
                c7a c7aVar = (c7a) obj2;
                Long l3 = (Long) obj;
                c7aVar.u2 = false;
                if (l3 != null) {
                    user = zg7.s1(c7aVar.a).X1(l3);
                }
                c7aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                c7aVar.v2 = z;
                if (user != null) {
                    c7aVar.W0();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((y7a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                k9a k9aVar = (k9a) obj;
                r9a r9aVar = ((o9a) obj2).e;
                while (true) {
                    ArrayList arrayList = r9aVar.H;
                    if (i < arrayList.size()) {
                        if (k9aVar != arrayList.get(i)) {
                            ((k9a) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                vn0.j(((laa) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                ywa ywaVar = (ywa) obj2;
                Integer num = (Integer) obj;
                ywaVar.Z1.g();
                ywaVar.b2.O(true);
                return;
            case 8:
                bza bzaVar = (bza) obj2;
                bzaVar.s = new Matrix();
                bzaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                bzaVar.r = bitmapShader;
                Paint paint = bzaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                ol.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                x0b x0bVar = (x0b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = gc6.e(131072);
                if (x0bVar.e != e) {
                    x0bVar.e = e;
                    x0bVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((c3b) obj2).T((TL_stars.StarGifts) obj);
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
                            concat = pf6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = pf6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(pf6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = pf6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = pf6.K("Gift2Availability4Value", i2, ',', pf6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 13:
                ((StickersActivity) obj2).q0((View) obj);
                return;
            case 14:
                wcb wcbVar = (wcb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                wcbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    wcbVar.m = true;
                    wcbVar.l = str;
                    wcbVar.f = TextUtils.isEmpty(str);
                    View view = wcbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = wcbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                feb febVar = (feb) obj2;
                febVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                febVar.s = paint2;
                Bitmap bitmap2 = febVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                febVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (xtb.I.o()) {
                    f4 = 0.08f;
                }
                ol.i(colorMatrix4, f4);
                if (xtb.I.o()) {
                    f3 = -0.02f;
                }
                ol.h(colorMatrix4, f3);
                febVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                febVar.w = new Matrix();
                return;
            case 16:
                meb mebVar = (meb) obj2;
                ea6 ea6Var = (ea6) obj;
                if (ea6Var == null) {
                    mebVar.U0();
                    return;
                }
                mebVar.f2 = ea6Var.e;
                mebVar.e2 = ea6Var.f;
                return;
            case 17:
                ((ifb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((ogb) obj2).h((qic) obj);
                return;
            case 19:
                rkb rkbVar = (rkb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = rkbVar.a;
                TLRPC.UserFull Y1 = zg7.s1(i4).Y1(ygc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    pj7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new ts8(rkbVar, Y1, tL_birthday, (byte) 24), 1024);
                zg7.s1(i4).j2();
                zg7.s1(i4).u4(0L, "BIRTHDAY_SETUP");
                es7.f(i4).k(108, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((is1) obj2).D(((Integer) obj).intValue());
                return;
            case 22:
                ((r5c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                qfc qfcVar = (qfc) obj2;
                qfcVar.g3.R(qfcVar.U((View) obj), qfcVar.k3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((qqc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((wtc) ((d5d) obj2).e).m(obj);
                return;
            case 27:
                ol.d3(new jmc((ezc) obj2, (TLRPC.UserFull) obj, (byte) 26));
                return;
            case 28:
                hzc hzcVar = (hzc) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b2 = 12;
                }
                if (hzcVar.a != b2) {
                    hzcVar.a = b2;
                    hzcVar.Z(hzcVar.getParentActivity());
                    hzcVar.d0();
                    na6 na6Var = hzcVar.h;
                    if (hzcVar.s != null) {
                        V = pf6.V(null, null, 2131742729, Integer.valueOf(b2));
                    } else {
                        V = pf6.V(null, null, 2131742727, Integer.valueOf(b2));
                    }
                    na6Var.setText(V);
                    return;
                }
                return;
            default:
                a4d a4dVar = (a4d) obj2;
                a4dVar.r = ((ArrayList) obj).size();
                wa waVar = a4dVar.a;
                if (waVar != null && (lfcVar = waVar.g3) != null && waVar.H) {
                    lfcVar.O(true);
                    return;
                }
                return;
        }
    }
}
