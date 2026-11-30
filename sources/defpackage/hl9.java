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
public final class hl9 implements ngc {
    public final byte a;
    public final Object b;

    public hl9(Object obj, byte b) {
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
        jdc jdcVar;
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
                em9 em9Var = (em9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    em9Var.Q1(pageblockmath);
                    return;
                }
                return;
            case 1:
                ut9 ut9Var = (ut9) obj2;
                if (((Boolean) obj).booleanValue() && !ut9Var.w) {
                    ut9Var.n = true;
                    ut9Var.R = true;
                    ut9Var.E(false);
                    fc6.N = ut9Var;
                    ut9Var.S = NativeInstance.createVideoCapturer(ut9Var.Q, ut9Var.R ? 1 : 0);
                    ut9Var.M();
                    ut9Var.I();
                    ut9Var.n();
                    lq7.f(ut9Var.e).k(176, Long.valueOf(ut9Var.f.id));
                    return;
                }
                return;
            case 2:
                ggc ggcVar = (ggc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (xrb.I.o()) {
                    f4 = 0.04f;
                }
                hl.i(colorMatrix, f4);
                if (xrb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                hl.h(colorMatrix, f);
                Bitmap l = hl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (xrb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!xrb.I.o()) {
                    if (xrb.I.o()) {
                        f3 = -0.2f;
                    }
                    hl.h(colorMatrix2, f3);
                }
                Bitmap l2 = hl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                ggcVar.a(l, l2);
                return;
            case 3:
                j5a j5aVar = (j5a) obj2;
                Long l3 = (Long) obj;
                j5aVar.y2 = false;
                if (l3 != null) {
                    user = ef7.s1(j5aVar.a).X1(l3);
                }
                j5aVar.x2 = user;
                if (user == null) {
                    z = true;
                }
                j5aVar.z2 = z;
                if (user != null) {
                    j5aVar.c1();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((f6a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                r7a r7aVar = (r7a) obj;
                y7a y7aVar = ((v7a) obj2).e;
                while (true) {
                    ArrayList arrayList = y7aVar.H;
                    if (i < arrayList.size()) {
                        if (r7aVar != arrayList.get(i)) {
                            ((r7a) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                ym0.j(((s8a) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                ava avaVar = (ava) obj2;
                Integer num = (Integer) obj;
                avaVar.d2.g();
                avaVar.f2.O(true);
                return;
            case 8:
                dxa dxaVar = (dxa) obj2;
                dxaVar.s = new Matrix();
                dxaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                dxaVar.r = bitmapShader;
                Paint paint = dxaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                hl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                zya zyaVar = (zya) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = oa6.e(131072);
                if (zyaVar.e != e) {
                    zyaVar.e = e;
                    zyaVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((e1b) obj2).T((TL_stars.StarGifts) obj);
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
                            concat = xd6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = xd6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(xd6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = xd6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = xd6.K("Gift2Availability4Value", i2, ',', xd6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 13:
                ((StickersActivity) obj2).p0((View) obj);
                return;
            case 14:
                xab xabVar = (xab) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                xabVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    xabVar.m = true;
                    xabVar.l = str;
                    xabVar.f = TextUtils.isEmpty(str);
                    View view = xabVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = xabVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                icb icbVar = (icb) obj2;
                icbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                icbVar.s = paint2;
                Bitmap bitmap2 = icbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                icbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (xrb.I.o()) {
                    f4 = 0.08f;
                }
                hl.i(colorMatrix4, f4);
                if (xrb.I.o()) {
                    f3 = -0.02f;
                }
                hl.h(colorMatrix4, f3);
                icbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                icbVar.w = new Matrix();
                return;
            case 16:
                ocb ocbVar = (ocb) obj2;
                m86 m86Var = (m86) obj;
                if (m86Var == null) {
                    ocbVar.a1();
                    return;
                }
                ocbVar.j2 = m86Var.e;
                ocbVar.i2 = m86Var.f;
                return;
            case 17:
                ((ldb) obj2).n.a0.B1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((qeb) obj2).h((ngc) obj);
                return;
            case 19:
                sib sibVar = (sib) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = sibVar.a;
                TLRPC.UserFull Y1 = ef7.s1(i4).Y1(wec.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    uh7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new yq8(sibVar, Y1, tL_birthday, (byte) 24), 1024);
                ef7.s1(i4).j2();
                ef7.s1(i4).v4(0L, "BIRTHDAY_SETUP");
                lq7.f(i4).k(108, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).A0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((kr1) obj2).F(((Integer) obj).intValue());
                return;
            case 22:
                ((r3c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                odc odcVar = (odc) obj2;
                odcVar.g3.R(odcVar.U((View) obj), odcVar.k3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((noc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((wrc) ((a3d) obj2).e).m(obj);
                return;
            case 27:
                hl.d3(new nnc((dxc) obj2, (TLRPC.UserFull) obj, (byte) 25));
                return;
            case 28:
                hxc hxcVar = (hxc) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b2 = 12;
                }
                if (hxcVar.a != b2) {
                    hxcVar.a = b2;
                    hxcVar.Y(hxcVar.getParentActivity());
                    hxcVar.c0();
                    v86 v86Var = hxcVar.h;
                    if (hxcVar.s != null) {
                        V = xd6.V(null, null, 2131742735, Integer.valueOf(b2));
                    } else {
                        V = xd6.V(null, null, 2131742733, Integer.valueOf(b2));
                    }
                    v86Var.setText(V);
                    return;
                }
                return;
            default:
                x1d x1dVar = (x1d) obj2;
                x1dVar.r = ((ArrayList) obj).size();
                wa waVar = x1dVar.a;
                if (waVar != null && (jdcVar = waVar.g3) != null && waVar.H) {
                    jdcVar.O(true);
                    return;
                }
                return;
        }
    }
}
