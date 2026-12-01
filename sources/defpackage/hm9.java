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
public final class hm9 implements phc {
    public final byte a;
    public final Object b;

    public hm9(Object obj, byte b) {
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
        lec lecVar;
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
                en9 en9Var = (en9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    en9Var.T1(pageblockmath);
                    return;
                }
                return;
            case 1:
                tu9 tu9Var = (tu9) obj2;
                if (((Boolean) obj).booleanValue() && !tu9Var.w) {
                    tu9Var.n = true;
                    tu9Var.R = true;
                    tu9Var.E(false);
                    cd6.N = tu9Var;
                    tu9Var.S = NativeInstance.createVideoCapturer(tu9Var.Q, tu9Var.R ? 1 : 0);
                    tu9Var.M();
                    tu9Var.I();
                    tu9Var.n();
                    kr7.f(tu9Var.e).k(176, Long.valueOf(tu9Var.f.id));
                    return;
                }
                return;
            case 2:
                ihc ihcVar = (ihc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (zsb.I.o()) {
                    f4 = 0.04f;
                }
                gl.i(colorMatrix, f4);
                if (zsb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                gl.h(colorMatrix, f);
                Bitmap l = gl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (zsb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!zsb.I.o()) {
                    if (zsb.I.o()) {
                        f3 = -0.2f;
                    }
                    gl.h(colorMatrix2, f3);
                }
                Bitmap l2 = gl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                ihcVar.a(l, l2);
                return;
            case 3:
                i6a i6aVar = (i6a) obj2;
                Long l3 = (Long) obj;
                i6aVar.u2 = false;
                if (l3 != null) {
                    user = fg7.s1(i6aVar.a).X1(l3);
                }
                i6aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                i6aVar.v2 = z;
                if (user != null) {
                    i6aVar.W0();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((f7a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                r8a r8aVar = (r8a) obj;
                y8a y8aVar = ((v8a) obj2).e;
                while (true) {
                    ArrayList arrayList = y8aVar.H;
                    if (i < arrayList.size()) {
                        if (r8aVar != arrayList.get(i)) {
                            ((r8a) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 6:
                jn0.j(((s9a) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                bwa bwaVar = (bwa) obj2;
                Integer num = (Integer) obj;
                bwaVar.Z1.g();
                bwaVar.b2.O(true);
                return;
            case 8:
                eya eyaVar = (eya) obj2;
                eyaVar.s = new Matrix();
                eyaVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                eyaVar.r = bitmapShader;
                Paint paint = eyaVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                gl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                a0b a0bVar = (a0b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = mb6.e(131072);
                if (a0bVar.e != e) {
                    a0bVar.e = e;
                    a0bVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((f2b) obj2).T((TL_stars.StarGifts) obj);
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
                ((StickersActivity) obj2).p0((View) obj);
                return;
            case 14:
                zbb zbbVar = (zbb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                zbbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    zbbVar.m = true;
                    zbbVar.l = str;
                    zbbVar.f = TextUtils.isEmpty(str);
                    View view = zbbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = zbbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                idb idbVar = (idb) obj2;
                idbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                idbVar.s = paint2;
                Bitmap bitmap2 = idbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                idbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (zsb.I.o()) {
                    f4 = 0.08f;
                }
                gl.i(colorMatrix4, f4);
                if (zsb.I.o()) {
                    f3 = -0.02f;
                }
                gl.h(colorMatrix4, f3);
                idbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                idbVar.w = new Matrix();
                return;
            case 16:
                odb odbVar = (odb) obj2;
                k96 k96Var = (k96) obj;
                if (k96Var == null) {
                    odbVar.U0();
                    return;
                }
                odbVar.f2 = k96Var.e;
                odbVar.e2 = k96Var.f;
                return;
            case 17:
                ((leb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((rfb) obj2).h((phc) obj);
                return;
            case 19:
                ujb ujbVar = (ujb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = ujbVar.a;
                TLRPC.UserFull Y1 = fg7.s1(i4).Y1(yfc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    ui7.a0(i4).l2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new zr8(ujbVar, Y1, tL_birthday, (byte) 24), 1024);
                fg7.s1(i4).j2();
                fg7.s1(i4).v4(0L, "BIRTHDAY_SETUP");
                kr7.f(i4).k(108, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).A0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((vr1) obj2).E(((Integer) obj).intValue());
                return;
            case 22:
                ((t4c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                qec qecVar = (qec) obj2;
                qecVar.g3.R(qecVar.U((View) obj), qecVar.k3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((ppc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((wsc) ((a4d) obj2).e).m(obj);
                return;
            case 27:
                gl.d3(new ooc((eyc) obj2, (TLRPC.UserFull) obj, (byte) 25));
                return;
            case 28:
                iyc iycVar = (iyc) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b2 = 12;
                }
                if (iycVar.a != b2) {
                    iycVar.a = b2;
                    iycVar.Y(iycVar.getParentActivity());
                    iycVar.c0();
                    t96 t96Var = iycVar.h;
                    if (iycVar.s != null) {
                        V = ue6.V(null, null, 2131742735, Integer.valueOf(b2));
                    } else {
                        V = ue6.V(null, null, 2131742733, Integer.valueOf(b2));
                    }
                    t96Var.setText(V);
                    return;
                }
                return;
            default:
                x2d x2dVar = (x2d) obj2;
                x2dVar.r = ((ArrayList) obj).size();
                va vaVar = x2dVar.a;
                if (vaVar != null && (lecVar = vaVar.g3) != null && vaVar.H) {
                    lecVar.O(true);
                    return;
                }
                return;
        }
    }
}
