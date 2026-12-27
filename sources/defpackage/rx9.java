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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
public final class rx9 implements qhe {
    public final byte a;
    public final Object b;

    public rx9(Object obj, byte b) {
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
        TLRPC.User user = null;
        TL_account.TL_birthday tL_birthday = null;
        float f4 = 0.25f;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ey9) obj2).T.Z1((r7c) obj);
                return;
            case 1:
                uz9 uz9Var = (uz9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    uz9Var.W1(pageblockmath);
                    return;
                }
                return;
            case 2:
                x7a x7aVar = (x7a) obj2;
                if (((Boolean) obj).booleanValue() && !x7aVar.w) {
                    x7aVar.n = true;
                    x7aVar.U = true;
                    x7aVar.E(false);
                    ym6.Q = x7aVar;
                    x7aVar.V = NativeInstance.createVideoCapturer(x7aVar.T, x7aVar.U ? 1 : 0);
                    x7aVar.M();
                    x7aVar.I();
                    x7aVar.n();
                    e38.f(x7aVar.e).k(178, Long.valueOf(x7aVar.f.id));
                    return;
                }
                return;
            case 3:
                jhe jheVar = (jhe) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (ord.I.o()) {
                    f4 = 0.04f;
                }
                an.i(colorMatrix, f4);
                if (ord.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                an.h(colorMatrix, f);
                Bitmap l = an.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (ord.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!ord.I.o()) {
                    if (ord.I.o()) {
                        f3 = -0.2f;
                    }
                    an.h(colorMatrix2, f3);
                }
                Bitmap l2 = an.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                jheVar.a(l, l2);
                return;
            case 4:
                vja vjaVar = (vja) obj2;
                Long l3 = (Long) obj;
                vjaVar.x2 = false;
                if (l3 != null) {
                    user = kq7.w1(vjaVar.a).b2(l3);
                }
                vjaVar.w2 = user;
                if (user == null) {
                    z = true;
                }
                vjaVar.y2 = z;
                if (user != null) {
                    vjaVar.X0();
                    return;
                }
                return;
            case 5:
                HashMap hashMap = ((ska) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                ema emaVar = (ema) obj;
                lma lmaVar = ((ima) obj2).e;
                while (true) {
                    ArrayList arrayList = lmaVar.K;
                    if (i < arrayList.size()) {
                        if (emaVar != arrayList.get(i)) {
                            ((ema) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                tp0.j(((fna) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 8:
                w3b w3bVar = (w3b) obj2;
                Integer num = (Integer) obj;
                w3bVar.h = false;
                z71 z71Var = w3bVar.d;
                if (z71Var != null) {
                    z71Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    w3bVar.l0();
                    return;
                }
                return;
            case 9:
                an.h3(new tja((pu9) obj2, (String) obj, (byte) 21));
                return;
            case 10:
                an.h3(new tja((pw1) obj2, (Boolean) obj, (byte) 22));
                return;
            case 11:
                iab iabVar = (iab) obj2;
                Integer num2 = (Integer) obj;
                iabVar.c2.g();
                iabVar.e2.O(true);
                return;
            case 12:
                ocb ocbVar = (ocb) obj2;
                ocbVar.s = new Matrix();
                ocbVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                ocbVar.r = bitmapShader;
                Paint paint = ocbVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                an.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 13:
                neb nebVar = (neb) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = il6.e(131072);
                if (nebVar.e != e) {
                    nebVar.e = e;
                    nebVar.invalidate();
                    return;
                }
                return;
            case 14:
                ((sgb) obj2).T((yoc) obj);
                return;
            case 15:
                ((Boolean) obj).getClass();
                ((d01) obj2).dismiss();
                return;
            case 16:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = qo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = qo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(qo6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = qo6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = qo6.K("Gift2Availability4Value", i2, ',', qo6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                return;
            case 18:
                lqb lqbVar = (lqb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                lqbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    lqbVar.m = true;
                    lqbVar.l = str;
                    lqbVar.f = TextUtils.isEmpty(str);
                    View view = lqbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = lqbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                esb esbVar = (esb) obj2;
                esbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                esbVar.s = paint2;
                Bitmap bitmap2 = esbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                esbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (ord.I.o()) {
                    f4 = 0.08f;
                }
                an.i(colorMatrix4, f4);
                if (ord.I.o()) {
                    f3 = -0.02f;
                }
                an.h(colorMatrix4, f3);
                esbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                esbVar.w = new Matrix();
                return;
            case 20:
                ksb ksbVar = (ksb) obj2;
                gj6 gj6Var = (gj6) obj;
                if (gj6Var == null) {
                    ksbVar.V0();
                    return;
                }
                ksbVar.i2 = gj6Var.e;
                ksbVar.h2 = gj6Var.f;
                return;
            case 21:
                ((gtb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                return;
            case 22:
                ((lub) obj2).h((qhe) obj);
                return;
            case 23:
                xyb xybVar = (xyb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = tL_birthday2;
                int i4 = xybVar.a;
                TLRPC.UserFull c2 = kq7.w1(i4).c2(mfe.h(i4).e());
                if (c2 != null) {
                    tL_birthday = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = tL_birthday2;
                    at7.b0(i4).q2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new ui8(xybVar, c2, tL_birthday, (byte) 28), 1024);
                kq7.w1(i4).n2();
                kq7.w1(i4).C4(0L, "BIRTHDAY_SETUP");
                e38.f(i4).k(110, new Object[0]);
                return;
            case 24:
                ((ThemeActivity) obj2).J0((ahc) obj);
                return;
            case 25:
                ((zt1) obj2).E(((Integer) obj).intValue());
                return;
            case 26:
                ((u3e) obj2).b0 = (opc) obj;
                return;
            case 27:
                cee ceeVar = (cee) obj2;
                ceeVar.j3.R(ceeVar.W((View) obj), ceeVar.n3);
                return;
            case 28:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((yqe) obj2).v(true);
                return;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
        }
    }
}
