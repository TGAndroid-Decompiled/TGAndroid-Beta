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
public final class ak9 implements gfc {
    public final byte a;
    public final Object b;

    public ak9(Object obj, byte b) {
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
        ccc cccVar;
        byte b = this.a;
        float f3 = -0.07f;
        float f4 = 0.25f;
        TLRPC.User user = null;
        TL_account.TL_birthday tL_birthday = null;
        byte b2 = 24;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xk9 xk9Var = (xk9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    xk9Var.Q1(pageblockmath);
                    return;
                }
                return;
            case 1:
                ns9 ns9Var = (ns9) obj2;
                if (((Boolean) obj).booleanValue() && !ns9Var.w) {
                    ns9Var.n = true;
                    ns9Var.R = true;
                    ns9Var.E(false);
                    ab6.N = ns9Var;
                    ns9Var.S = NativeInstance.createVideoCapturer(ns9Var.Q, ns9Var.R ? 1 : 0);
                    ns9Var.M();
                    ns9Var.I();
                    ns9Var.n();
                    ep7.f(ns9Var.e).k(177, Long.valueOf(ns9Var.f.id));
                    return;
                }
                return;
            case 2:
                zec zecVar = (zec) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (pqb.I.o()) {
                    f4 = 0.04f;
                }
                gl.i(colorMatrix, f4);
                if (pqb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                gl.h(colorMatrix, f);
                Bitmap l = gl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (pqb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!pqb.I.o()) {
                    if (pqb.I.o()) {
                        f3 = -0.2f;
                    }
                    gl.h(colorMatrix2, f3);
                }
                Bitmap l2 = gl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                zecVar.a(l, l2);
                return;
            case 3:
                c4a c4aVar = (c4a) obj2;
                Long l3 = (Long) obj;
                c4aVar.y2 = false;
                if (l3 != null) {
                    user = ce7.s1(c4aVar.a).X1(l3);
                }
                c4aVar.x2 = user;
                if (user == null) {
                    z = true;
                }
                c4aVar.z2 = z;
                if (user != null) {
                    c4aVar.c1();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((y4a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                k6a k6aVar = (k6a) obj;
                r6a r6aVar = ((o6a) obj2).e;
                while (true) {
                    ArrayList arrayList = r6aVar.H;
                    if (i < arrayList.size()) {
                        if (k6aVar != arrayList.get(i)) {
                            ((k6a) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                ym0.j(((l7a) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                sta staVar = (sta) obj2;
                Integer num = (Integer) obj;
                staVar.d2.g();
                staVar.f2.O(true);
                return;
            case 8:
                vva vvaVar = (vva) obj2;
                vvaVar.s = new Matrix();
                vvaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                vvaVar.r = bitmapShader;
                Paint paint = vvaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                gl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                sxa sxaVar = (sxa) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = l96.e(131072);
                if (sxaVar.e != e) {
                    sxaVar.e = e;
                    sxaVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((wza) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 11:
                ((nx0) obj2).a(((Boolean) obj).booleanValue());
                return;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = sc6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = sc6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(sc6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = sc6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = sc6.K("Gift2Availability4Value", i2, ',', sc6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 13:
                ((StickersActivity) obj2).o0((View) obj);
                return;
            case 14:
                q9b q9bVar = (q9b) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                q9bVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    q9bVar.m = true;
                    q9bVar.l = str;
                    q9bVar.f = TextUtils.isEmpty(str);
                    View view = q9bVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = q9bVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                abb abbVar = (abb) obj2;
                abbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                abbVar.s = paint2;
                Bitmap bitmap2 = abbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                abbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (pqb.I.o()) {
                    f4 = 0.08f;
                }
                gl.i(colorMatrix4, f4);
                if (pqb.I.o()) {
                    f3 = -0.02f;
                }
                gl.h(colorMatrix4, f3);
                abbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                abbVar.w = new Matrix();
                return;
            case 16:
                hbb hbbVar = (hbb) obj2;
                j76 j76Var = (j76) obj;
                if (j76Var == null) {
                    hbbVar.a1();
                    return;
                }
                hbbVar.j2 = j76Var.e;
                hbbVar.i2 = j76Var.f;
                return;
            case 17:
                ((fcb) obj2).n.a0.B1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((jdb) obj2).h((gfc) obj);
                return;
            case 19:
                lhb lhbVar = (lhb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = lhbVar.a;
                TLRPC.UserFull Y1 = ce7.s1(i4).Y1(pdc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    rg7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new qp8(lhbVar, Y1, tL_birthday, (byte) 24), 1024);
                ce7.s1(i4).j2();
                ce7.s1(i4).v4(0L, "BIRTHDAY_SETUP");
                ep7.f(i4).k(108, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).A0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((kr1) obj2).F(((Integer) obj).intValue());
                return;
            case 22:
                ((k2c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                hcc hccVar = (hcc) obj2;
                hccVar.g3.R(hccVar.U((View) obj), hccVar.k3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((enc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((mqc) ((i1d) obj2).e).m(obj);
                return;
            case 27:
                gl.d3(new fmc((tvc) obj2, (TLRPC.UserFull) obj, (byte) 24));
                return;
            case 28:
                wvc wvcVar = (wvc) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b2 = 12;
                }
                if (wvcVar.a != b2) {
                    wvcVar.a = b2;
                    wvcVar.X(wvcVar.getParentActivity());
                    wvcVar.b0();
                    s76 s76Var = wvcVar.h;
                    if (wvcVar.s != null) {
                        V = sc6.V(null, null, 2131742735, Integer.valueOf(b2));
                    } else {
                        V = sc6.V(null, null, 2131742733, Integer.valueOf(b2));
                    }
                    s76Var.setText(V);
                    return;
                }
                return;
            default:
                f0d f0dVar = (f0d) obj2;
                f0dVar.r = ((ArrayList) obj).size();
                va vaVar = f0dVar.a;
                if (vaVar != null && (cccVar = vaVar.g3) != null && vaVar.H) {
                    cccVar.O(true);
                    return;
                }
                return;
        }
    }
}
