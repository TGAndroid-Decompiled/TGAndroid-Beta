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
public final class kq9 implements qmc {
    public final byte a;
    public final Object b;

    public kq9(Object obj, byte b) {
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
        byte b;
        CharSequence V;
        byte b2 = this.a;
        float f3 = -0.07f;
        float f4 = 0.25f;
        TLRPC.User user = null;
        TL_account.TL_birthday tL_birthday = null;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                gr9 gr9Var = (gr9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    gr9Var.U1(pageblockmath);
                    return;
                }
                return;
            case 1:
                yy9 yy9Var = (yy9) obj2;
                if (((Boolean) obj).booleanValue() && !yy9Var.w) {
                    yy9Var.n = true;
                    yy9Var.R = true;
                    yy9Var.E(false);
                    ng6.N = yy9Var;
                    yy9Var.S = NativeInstance.createVideoCapturer(yy9Var.Q, yy9Var.R ? 1 : 0);
                    yy9Var.M();
                    yy9Var.I();
                    yy9Var.n();
                    ov7.f(yy9Var.e).k(178, Long.valueOf(yy9Var.f.id));
                    return;
                }
                return;
            case 2:
                jmc jmcVar = (jmc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (vxb.I.o()) {
                    f4 = 0.04f;
                }
                bm.i(colorMatrix, f4);
                if (vxb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                bm.h(colorMatrix, f);
                Bitmap l = bm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (vxb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!vxb.I.o()) {
                    if (vxb.I.o()) {
                        f3 = -0.2f;
                    }
                    bm.h(colorMatrix2, f3);
                }
                Bitmap l2 = bm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                jmcVar.a(l, l2);
                return;
            case 3:
                naa naaVar = (naa) obj2;
                Long l3 = (Long) obj;
                naaVar.u2 = false;
                if (l3 != null) {
                    user = ij7.s1(naaVar.a).X1(l3);
                }
                naaVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                naaVar.v2 = z;
                if (user != null) {
                    naaVar.W0();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((iba) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                uca ucaVar = (uca) obj;
                bda bdaVar = ((yca) obj2).e;
                while (true) {
                    ArrayList arrayList = bdaVar.H;
                    if (i < arrayList.size()) {
                        if (ucaVar != arrayList.get(i)) {
                            ((uca) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                ho0.j(((vda) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                wka wkaVar = (wka) obj2;
                em9 em9Var = (em9) obj;
                wkaVar.T = null;
                if (wkaVar.getParentActivity() != null) {
                    wkaVar.l0(em9Var);
                    return;
                }
                return;
            case 8:
                u0b u0bVar = (u0b) obj2;
                Integer num = (Integer) obj;
                u0bVar.Z1.g();
                u0bVar.b2.O(true);
                return;
            case 9:
                y2b y2bVar = (y2b) obj2;
                y2bVar.s = new Matrix();
                y2bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                y2bVar.r = bitmapShader;
                Paint paint = y2bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                bm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 10:
                w4b w4bVar = (w4b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = we6.e(131072);
                if (w4bVar.e != e) {
                    w4bVar.e = e;
                    w4bVar.invalidate();
                    return;
                }
                return;
            case 11:
                ((a7b) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 12:
                ((Boolean) obj).getClass();
                ((vy0) obj2).dismiss();
                return;
            case 13:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = fi6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = fi6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fi6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = fi6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = fi6.K("Gift2Availability4Value", i2, ',', fi6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 14:
                ((StickersActivity) obj2).r0((View) obj);
                return;
            case 15:
                wgb wgbVar = (wgb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                wgbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    wgbVar.m = true;
                    wgbVar.l = str;
                    wgbVar.f = TextUtils.isEmpty(str);
                    View view = wgbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = wgbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                fib fibVar = (fib) obj2;
                fibVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                fibVar.s = paint2;
                Bitmap bitmap2 = fibVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                fibVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (vxb.I.o()) {
                    f4 = 0.08f;
                }
                bm.i(colorMatrix4, f4);
                if (vxb.I.o()) {
                    f3 = -0.02f;
                }
                bm.h(colorMatrix4, f3);
                fibVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                fibVar.w = new Matrix();
                return;
            case 17:
                lib libVar = (lib) obj2;
                uc6 uc6Var = (uc6) obj;
                if (uc6Var == null) {
                    libVar.U0();
                    return;
                }
                libVar.f2 = uc6Var.e;
                libVar.e2 = uc6Var.f;
                return;
            case 18:
                ((hjb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 19:
                ((nkb) obj2).h((qmc) obj);
                return;
            case 20:
                pob pobVar = (pob) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = pobVar.a;
                TLRPC.UserFull Y1 = ij7.s1(i4).Y1(wkc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    wl7.a0(i4).o2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new ew8(pobVar, Y1, tL_birthday, (byte) 26), 1024);
                ij7.s1(i4).j2();
                ij7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                ov7.f(i4).k(110, new Object[0]);
                return;
            case 21:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                return;
            case 22:
                ((rs1) obj2).E(((Integer) obj).intValue());
                return;
            case 23:
                ((s9c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 24:
                pjc pjcVar = (pjc) obj2;
                pjcVar.h3.R(pjcVar.V((View) obj), pjcVar.l3);
                return;
            case 25:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((ouc) obj2).v(true);
                return;
            case 26:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 27:
                ((wxc) ((wha) obj2).e).m(obj);
                return;
            case 28:
                bm.f3(new qxc((e3d) obj2, (TLRPC.UserFull) obj, (byte) 17));
                return;
            default:
                h3d h3dVar = (h3d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (h3dVar.a != b) {
                    h3dVar.a = b;
                    h3dVar.a0(h3dVar.getParentActivity());
                    h3dVar.e0();
                    dd6 dd6Var = h3dVar.h;
                    if (h3dVar.s != null) {
                        V = fi6.V(null, null, 2131742645, Integer.valueOf(b));
                    } else {
                        V = fi6.V(null, null, 2131742643, Integer.valueOf(b));
                    }
                    dd6Var.setText(V);
                    return;
                }
                return;
        }
    }
}
