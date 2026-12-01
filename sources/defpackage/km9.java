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
public final class km9 implements shc {
    public final byte a;
    public final Object b;

    public km9(Object obj, byte b) {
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
        oec oecVar;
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
                hn9 hn9Var = (hn9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    hn9Var.T1(pageblockmath);
                    return;
                }
                return;
            case 1:
                wu9 wu9Var = (wu9) obj2;
                if (((Boolean) obj).booleanValue() && !wu9Var.w) {
                    wu9Var.n = true;
                    wu9Var.R = true;
                    wu9Var.E(false);
                    dd6.N = wu9Var;
                    wu9Var.S = NativeInstance.createVideoCapturer(wu9Var.Q, wu9Var.R ? 1 : 0);
                    wu9Var.M();
                    wu9Var.I();
                    wu9Var.n();
                    nr7.f(wu9Var.e).k(176, Long.valueOf(wu9Var.f.id));
                    return;
                }
                return;
            case 2:
                lhc lhcVar = (lhc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (ctb.I.o()) {
                    f4 = 0.04f;
                }
                gl.i(colorMatrix, f4);
                if (ctb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                gl.h(colorMatrix, f);
                Bitmap l = gl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (ctb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!ctb.I.o()) {
                    if (ctb.I.o()) {
                        f3 = -0.2f;
                    }
                    gl.h(colorMatrix2, f3);
                }
                Bitmap l2 = gl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                lhcVar.a(l, l2);
                return;
            case 3:
                l6a l6aVar = (l6a) obj2;
                Long l3 = (Long) obj;
                l6aVar.u2 = false;
                if (l3 != null) {
                    user = fg7.s1(l6aVar.a).X1(l3);
                }
                l6aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                l6aVar.v2 = z;
                if (user != null) {
                    l6aVar.W0();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((i7a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                u8a u8aVar = (u8a) obj;
                b9a b9aVar = ((y8a) obj2).e;
                while (true) {
                    ArrayList arrayList = b9aVar.H;
                    if (i < arrayList.size()) {
                        if (u8aVar != arrayList.get(i)) {
                            ((u8a) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                jn0.j(((v9a) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                ewa ewaVar = (ewa) obj2;
                Integer num = (Integer) obj;
                ewaVar.Z1.g();
                ewaVar.b2.O(true);
                return;
            case 8:
                hya hyaVar = (hya) obj2;
                hyaVar.s = new Matrix();
                hyaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                hyaVar.r = bitmapShader;
                Paint paint = hyaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                gl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                d0b d0bVar = (d0b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = mb6.e(131072);
                if (d0bVar.e != e) {
                    d0bVar.e = e;
                    d0bVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((i2b) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 11:
                ((Boolean) obj).getClass();
                ((yx0) obj2).dismiss();
                return;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = ve6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = ve6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ve6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = ve6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = ve6.K("Gift2Availability4Value", i2, ',', ve6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 13:
                ((StickersActivity) obj2).p0((View) obj);
                return;
            case 14:
                ccb ccbVar = (ccb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                ccbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    ccbVar.m = true;
                    ccbVar.l = str;
                    ccbVar.f = TextUtils.isEmpty(str);
                    View view = ccbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = ccbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ldb ldbVar = (ldb) obj2;
                ldbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                ldbVar.s = paint2;
                Bitmap bitmap2 = ldbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                ldbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (ctb.I.o()) {
                    f4 = 0.08f;
                }
                gl.i(colorMatrix4, f4);
                if (ctb.I.o()) {
                    f3 = -0.02f;
                }
                gl.h(colorMatrix4, f3);
                ldbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                ldbVar.w = new Matrix();
                return;
            case 16:
                rdb rdbVar = (rdb) obj2;
                k96 k96Var = (k96) obj;
                if (k96Var == null) {
                    rdbVar.U0();
                    return;
                }
                rdbVar.f2 = k96Var.e;
                rdbVar.e2 = k96Var.f;
                return;
            case 17:
                ((oeb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((ufb) obj2).h((shc) obj);
                return;
            case 19:
                xjb xjbVar = (xjb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = xjbVar.a;
                TLRPC.UserFull Y1 = fg7.s1(i4).Y1(bgc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    vi7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new cs8(xjbVar, Y1, tL_birthday, (byte) 24), 1024);
                fg7.s1(i4).j2();
                fg7.s1(i4).v4(0L, "BIRTHDAY_SETUP");
                nr7.f(i4).k(108, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).A0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((vr1) obj2).E(((Integer) obj).intValue());
                return;
            case 22:
                ((w4c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                tec tecVar = (tec) obj2;
                tecVar.g3.R(tecVar.U((View) obj), tecVar.k3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((spc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((zsc) ((d4d) obj2).e).m(obj);
                return;
            case 27:
                gl.d3(new roc((hyc) obj2, (TLRPC.UserFull) obj, (byte) 25));
                return;
            case 28:
                lyc lycVar = (lyc) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b2 = 12;
                }
                if (lycVar.a != b2) {
                    lycVar.a = b2;
                    lycVar.Y(lycVar.getParentActivity());
                    lycVar.c0();
                    t96 t96Var = lycVar.h;
                    if (lycVar.s != null) {
                        V = ve6.V(null, null, 2131742735, Integer.valueOf(b2));
                    } else {
                        V = ve6.V(null, null, 2131742733, Integer.valueOf(b2));
                    }
                    t96Var.setText(V);
                    return;
                }
                return;
            default:
                a3d a3dVar = (a3d) obj2;
                a3dVar.r = ((ArrayList) obj).size();
                va vaVar = a3dVar.a;
                if (vaVar != null && (oecVar = vaVar.g3) != null && vaVar.H) {
                    oecVar.O(true);
                    return;
                }
                return;
        }
    }
}
