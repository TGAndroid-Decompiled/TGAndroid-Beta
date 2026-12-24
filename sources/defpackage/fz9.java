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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
public final class fz9 implements kyc {
    public final byte a;
    public final Object b;

    public fz9(Object obj, byte b) {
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
                b0a b0aVar = (b0a) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    b0aVar.V1(pageblockmath);
                    return;
                }
                return;
            case 1:
                e8a e8aVar = (e8a) obj2;
                if (((Boolean) obj).booleanValue() && !e8aVar.w) {
                    e8aVar.n = true;
                    e8aVar.U = true;
                    e8aVar.E(false);
                    fn6.Q = e8aVar;
                    e8aVar.V = NativeInstance.createVideoCapturer(e8aVar.T, e8aVar.U ? 1 : 0);
                    e8aVar.M();
                    e8aVar.I();
                    e8aVar.n();
                    j38.f(e8aVar.e).k(178, Long.valueOf(e8aVar.f.id));
                    return;
                }
                return;
            case 2:
                dyc dycVar = (dyc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (l8c.I.o()) {
                    f4 = 0.04f;
                }
                cn.i(colorMatrix, f4);
                if (l8c.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                cn.h(colorMatrix, f);
                Bitmap l = cn.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (l8c.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!l8c.I.o()) {
                    if (l8c.I.o()) {
                        f3 = -0.2f;
                    }
                    cn.h(colorMatrix2, f3);
                }
                Bitmap l2 = cn.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                dycVar.a(l, l2);
                return;
            case 3:
                cka ckaVar = (cka) obj2;
                Long l3 = (Long) obj;
                ckaVar.x2 = false;
                if (l3 != null) {
                    user = pq7.v1(ckaVar.a).a2(l3);
                }
                ckaVar.w2 = user;
                if (user == null) {
                    z = true;
                }
                ckaVar.y2 = z;
                if (user != null) {
                    ckaVar.X0();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((ala) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                mma mmaVar = (mma) obj;
                tma tmaVar = ((qma) obj2).e;
                while (true) {
                    ArrayList arrayList = tmaVar.K;
                    if (i < arrayList.size()) {
                        if (mmaVar != arrayList.get(i)) {
                            ((mma) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                xp0.j(((nna) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                rua ruaVar = (rua) obj2;
                zu9 zu9Var = (zu9) obj;
                ruaVar.W = null;
                if (ruaVar.getParentActivity() != null) {
                    ruaVar.r0(zu9Var);
                    return;
                }
                return;
            case 8:
                e4b e4bVar = (e4b) obj2;
                Integer num = (Integer) obj;
                e4bVar.h = false;
                f81 f81Var = e4bVar.d;
                if (f81Var != null) {
                    f81Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    e4bVar.k0();
                    return;
                }
                return;
            case 9:
                cn.g3(new aha((vh9) obj2, (String) obj, (byte) 23));
                return;
            case 10:
                cn.g3(new aha((ww1) obj2, (Boolean) obj, (byte) 24));
                return;
            case 11:
                pab pabVar = (pab) obj2;
                Integer num2 = (Integer) obj;
                pabVar.c2.g();
                pabVar.e2.O(true);
                return;
            case 12:
                vcb vcbVar = (vcb) obj2;
                vcbVar.s = new Matrix();
                vcbVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                vcbVar.r = bitmapShader;
                Paint paint = vcbVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                cn.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 13:
                teb tebVar = (teb) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = ol6.e(131072);
                if (tebVar.e != e) {
                    tebVar.e = e;
                    tebVar.invalidate();
                    return;
                }
                return;
            case 14:
                ((ygb) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 15:
                ((Boolean) obj).getClass();
                ((i01) obj2).dismiss();
                return;
            case 16:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = xo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = xo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(xo6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = xo6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = xo6.K("Gift2Availability4Value", i2, ',', xo6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                return;
            case 18:
                sqb sqbVar = (sqb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                sqbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    sqbVar.m = true;
                    sqbVar.l = str;
                    sqbVar.f = TextUtils.isEmpty(str);
                    View view = sqbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = sqbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ksb ksbVar = (ksb) obj2;
                ksbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                ksbVar.s = paint2;
                Bitmap bitmap2 = ksbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                ksbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (l8c.I.o()) {
                    f4 = 0.08f;
                }
                cn.i(colorMatrix4, f4);
                if (l8c.I.o()) {
                    f3 = -0.02f;
                }
                cn.h(colorMatrix4, f3);
                ksbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                ksbVar.w = new Matrix();
                return;
            case 20:
                qsb qsbVar = (qsb) obj2;
                mj6 mj6Var = (mj6) obj;
                if (mj6Var == null) {
                    qsbVar.V0();
                    return;
                }
                qsbVar.i2 = mj6Var.e;
                qsbVar.h2 = mj6Var.f;
                return;
            case 21:
                ((ntb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                return;
            case 22:
                ((sub) obj2).h((kyc) obj);
                return;
            case 23:
                dzb dzbVar = (dzb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                int i4 = dzbVar.a;
                TLRPC.UserFull b2 = pq7.v1(i4).b2(hwc.h(i4).e());
                if (b2 != null) {
                    tL_birthday = b2.birthday;
                    b2.flags2 |= 32;
                    b2.birthday = tL_birthday2;
                    et7.a0(i4).p2(b2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod_account_updateBirthday, new zi8(dzbVar, b2, tL_birthday, (byte) 29), 1024);
                pq7.v1(i4).m2();
                pq7.v1(i4).A4(0L, "BIRTHDAY_SETUP");
                j38.f(i4).k(110, new Object[0]);
                return;
            case 24:
                ((ThemeActivity) obj2).J0((TL_account.contentSettings) obj);
                return;
            case 25:
                ((gu1) obj2).E(((Integer) obj).intValue());
                return;
            case 26:
                ((qkc) obj2).b0 = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 27:
                yuc yucVar = (yuc) obj2;
                yucVar.j3.R(yucVar.W((View) obj), yucVar.n3);
                return;
            case 28:
                lxc lxcVar = (lxc) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    nxc.j(lxcVar.o, str3);
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((r7d) obj2).v(true);
                return;
        }
    }
}
