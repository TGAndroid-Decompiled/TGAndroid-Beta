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
public final class lm9 implements vhc {
    public final byte a;
    public final Object b;

    public lm9(Object obj, byte b) {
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
        qec qecVar;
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
                in9 in9Var = (in9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    in9Var.T1(pageblockmath);
                    return;
                }
                return;
            case 1:
                xu9 xu9Var = (xu9) obj2;
                if (((Boolean) obj).booleanValue() && !xu9Var.w) {
                    xu9Var.n = true;
                    xu9Var.R = true;
                    xu9Var.E(false);
                    cd6.N = xu9Var;
                    xu9Var.S = NativeInstance.createVideoCapturer(xu9Var.Q, xu9Var.R ? 1 : 0);
                    xu9Var.M();
                    xu9Var.I();
                    xu9Var.n();
                    or7.f(xu9Var.e).k(176, Long.valueOf(xu9Var.f.id));
                    return;
                }
                return;
            case 2:
                ohc ohcVar = (ohc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (etb.I.o()) {
                    f4 = 0.04f;
                }
                gl.i(colorMatrix, f4);
                if (etb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                gl.h(colorMatrix, f);
                Bitmap l = gl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (etb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!etb.I.o()) {
                    if (etb.I.o()) {
                        f3 = -0.2f;
                    }
                    gl.h(colorMatrix2, f3);
                }
                Bitmap l2 = gl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                ohcVar.a(l, l2);
                return;
            case 3:
                m6a m6aVar = (m6a) obj2;
                Long l3 = (Long) obj;
                m6aVar.u2 = false;
                if (l3 != null) {
                    user = fg7.s1(m6aVar.a).X1(l3);
                }
                m6aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                m6aVar.v2 = z;
                if (user != null) {
                    m6aVar.W0();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((j7a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                v8a v8aVar = (v8a) obj;
                c9a c9aVar = ((z8a) obj2).e;
                while (true) {
                    ArrayList arrayList = c9aVar.H;
                    if (i < arrayList.size()) {
                        if (v8aVar != arrayList.get(i)) {
                            ((v8a) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                jn0.j(((w9a) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                fwa fwaVar = (fwa) obj2;
                Integer num = (Integer) obj;
                fwaVar.Z1.g();
                fwaVar.b2.O(true);
                return;
            case 8:
                iya iyaVar = (iya) obj2;
                iyaVar.s = new Matrix();
                iyaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                iyaVar.r = bitmapShader;
                Paint paint = iyaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                gl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                e0b e0bVar = (e0b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = mb6.e(131072);
                if (e0bVar.e != e) {
                    e0bVar.e = e;
                    e0bVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((j2b) obj2).T((TL_stars.StarGifts) obj);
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
                            concat = ue6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = ue6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ue6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = ue6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = ue6.K("Gift2Availability4Value", i2, ',', ue6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 13:
                ((StickersActivity) obj2).q0((View) obj);
                return;
            case 14:
                dcb dcbVar = (dcb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                dcbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    dcbVar.m = true;
                    dcbVar.l = str;
                    dcbVar.f = TextUtils.isEmpty(str);
                    View view = dcbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = dcbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                mdb mdbVar = (mdb) obj2;
                mdbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                mdbVar.s = paint2;
                Bitmap bitmap2 = mdbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                mdbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (etb.I.o()) {
                    f4 = 0.08f;
                }
                gl.i(colorMatrix4, f4);
                if (etb.I.o()) {
                    f3 = -0.02f;
                }
                gl.h(colorMatrix4, f3);
                mdbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                mdbVar.w = new Matrix();
                return;
            case 16:
                tdb tdbVar = (tdb) obj2;
                k96 k96Var = (k96) obj;
                if (k96Var == null) {
                    tdbVar.U0();
                    return;
                }
                tdbVar.f2 = k96Var.e;
                tdbVar.e2 = k96Var.f;
                return;
            case 17:
                ((peb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((vfb) obj2).h((vhc) obj);
                return;
            case 19:
                yjb yjbVar = (yjb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = yjbVar.a;
                TLRPC.UserFull Y1 = fg7.s1(i4).Y1(dgc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    vi7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new es8(yjbVar, Y1, tL_birthday, (byte) 24), 1024);
                fg7.s1(i4).j2();
                fg7.s1(i4).v4(0L, "BIRTHDAY_SETUP");
                or7.f(i4).k(108, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((vr1) obj2).E(((Integer) obj).intValue());
                return;
            case 22:
                ((y4c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                vec vecVar = (vec) obj2;
                vecVar.g3.R(vecVar.U((View) obj), vecVar.k3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((vpc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((btc) ((e4d) obj2).e).m(obj);
                return;
            case 27:
                gl.d3(new olc((iyc) obj2, (TLRPC.UserFull) obj, (byte) 26));
                return;
            case 28:
                myc mycVar = (myc) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b2 = 12;
                }
                if (mycVar.a != b2) {
                    mycVar.a = b2;
                    mycVar.Z(mycVar.getParentActivity());
                    mycVar.d0();
                    t96 t96Var = mycVar.h;
                    if (mycVar.s != null) {
                        V = ue6.V(null, null, 2131742730, Integer.valueOf(b2));
                    } else {
                        V = ue6.V(null, null, 2131742728, Integer.valueOf(b2));
                    }
                    t96Var.setText(V);
                    return;
                }
                return;
            default:
                b3d b3dVar = (b3d) obj2;
                b3dVar.r = ((ArrayList) obj).size();
                va vaVar = b3dVar.a;
                if (vaVar != null && (qecVar = vaVar.g3) != null && vaVar.H) {
                    qecVar.O(true);
                    return;
                }
                return;
        }
    }
}
