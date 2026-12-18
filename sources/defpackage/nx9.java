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
public final class nx9 implements yvc {
    public final byte a;
    public final Object b;

    public nx9(Object obj, byte b) {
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
        int i;
        int i2;
        byte b = this.a;
        float f3 = -0.07f;
        float f4 = 0.25f;
        TLRPC.User user = null;
        TL_account.TL_birthday tL_birthday = null;
        boolean z = false;
        int i3 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ky9 ky9Var = (ky9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    ky9Var.U1(pageblockmath);
                    return;
                }
                return;
            case 1:
                q6a q6aVar = (q6a) obj2;
                if (((Boolean) obj).booleanValue() && !q6aVar.w) {
                    q6aVar.n = true;
                    q6aVar.U = true;
                    q6aVar.E(false);
                    wl6.Q = q6aVar;
                    q6aVar.V = NativeInstance.createVideoCapturer(q6aVar.T, q6aVar.U ? 1 : 0);
                    q6aVar.M();
                    q6aVar.I();
                    q6aVar.n();
                    v18.f(q6aVar.e).k(178, Long.valueOf(q6aVar.f.id));
                    return;
                }
                return;
            case 2:
                rvc rvcVar = (rvc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (j6c.I.o()) {
                    f4 = 0.04f;
                }
                cm.i(colorMatrix, f4);
                if (j6c.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                cm.h(colorMatrix, f);
                Bitmap l = cm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (j6c.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!j6c.I.o()) {
                    if (j6c.I.o()) {
                        f3 = -0.2f;
                    }
                    cm.h(colorMatrix2, f3);
                }
                Bitmap l2 = cm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                rvcVar.a(l, l2);
                return;
            case 3:
                mia miaVar = (mia) obj2;
                Long l3 = (Long) obj;
                miaVar.x2 = false;
                if (l3 != null) {
                    user = ep7.s1(miaVar.a).X1(l3);
                }
                miaVar.w2 = user;
                if (user == null) {
                    z = true;
                }
                miaVar.y2 = z;
                if (user != null) {
                    miaVar.W0();
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((hja) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 5:
                uka ukaVar = (uka) obj;
                bla blaVar = ((yka) obj2).e;
                while (true) {
                    ArrayList arrayList = blaVar.K;
                    if (i3 < arrayList.size()) {
                        if (ukaVar != arrayList.get(i3)) {
                            ((uka) arrayList.get(i3)).getClass();
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            case 6:
                xo0.j(((wla) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 7:
                ata ataVar = (ata) obj2;
                it9 it9Var = (it9) obj;
                ataVar.W = null;
                if (ataVar.getParentActivity() != null) {
                    ataVar.r0(it9Var);
                    return;
                }
                return;
            case 8:
                t8b t8bVar = (t8b) obj2;
                Integer num = (Integer) obj;
                t8bVar.c2.g();
                t8bVar.e2.O(true);
                return;
            case 9:
                yab yabVar = (yab) obj2;
                yabVar.s = new Matrix();
                yabVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                yabVar.r = bitmapShader;
                Paint paint = yabVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                cm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 10:
                wcb wcbVar = (wcb) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = fk6.e(131072);
                if (wcbVar.e != e) {
                    wcbVar.e = e;
                    wcbVar.invalidate();
                    return;
                }
                return;
            case 11:
                ((afb) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 12:
                ((Boolean) obj).getClass();
                ((jz0) obj2).dismiss();
                return;
            case 13:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i4 = starGift.availability_remains;
                    if (z2) {
                        if (i4 <= 0) {
                            concat = on6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = on6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(on6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i5 = starGift.availability_total;
                    if (i4 <= 0) {
                        K = on6.H(',', "Gift2Availability2ValueNone", i5);
                    } else {
                        K = on6.K("Gift2Availability4Value", i4, ',', on6.E(i5, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 14:
                ((StickersActivity) obj2).x0((View) obj);
                return;
            case 15:
                uob uobVar = (uob) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                uobVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    uobVar.m = true;
                    uobVar.l = str;
                    uobVar.f = TextUtils.isEmpty(str);
                    View view = uobVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = uobVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                iqb iqbVar = (iqb) obj2;
                iqbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                iqbVar.s = paint2;
                Bitmap bitmap2 = iqbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                iqbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (j6c.I.o()) {
                    f4 = 0.08f;
                }
                cm.i(colorMatrix4, f4);
                if (j6c.I.o()) {
                    f3 = -0.02f;
                }
                cm.h(colorMatrix4, f3);
                iqbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                iqbVar.w = new Matrix();
                return;
            case 17:
                oqb oqbVar = (oqb) obj2;
                di6 di6Var = (di6) obj;
                if (di6Var == null) {
                    oqbVar.U0();
                    return;
                }
                oqbVar.i2 = di6Var.e;
                oqbVar.h2 = di6Var.f;
                return;
            case 18:
                ((lrb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                return;
            case 19:
                ((rsb) obj2).h((yvc) obj);
                return;
            case 20:
                bxb bxbVar = (bxb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i6 = bxbVar.a;
                TLRPC.UserFull Y1 = ep7.s1(i6).Y1(ztc.h(i6).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    sr7.a0(i6).p2(Y1, false);
                }
                ConnectionsManager.getInstance(i6).sendRequest(updatebirthday, new nh8(bxbVar, Y1, tL_birthday, (byte) 29), 1024);
                ep7.s1(i6).j2();
                ep7.s1(i6).w4(0L, "BIRTHDAY_SETUP");
                v18.f(i6).k(110, new Object[0]);
                return;
            case 21:
                ((ThemeActivity) obj2).J0((TL_account.contentSettings) obj);
                return;
            case 22:
                ((jt1) obj2).E(((Integer) obj).intValue());
                return;
            case 23:
                ((lic) obj2).b0 = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 24:
                qsc qscVar = (qsc) obj2;
                qscVar.k3.R(qscVar.W((View) obj), qscVar.o3);
                return;
            case 25:
                yuc yucVar = (yuc) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    bvc.h(yucVar.m, str3);
                    return;
                }
                return;
            case 26:
                String str4 = (String) obj2;
                Boolean bool2 = (Boolean) obj;
                d51 Y = d51.Y();
                if (bool2.booleanValue()) {
                    i = 2131623990;
                } else {
                    i = 2131624012;
                }
                if (bool2.booleanValue()) {
                    i2 = 2131750455;
                } else {
                    i2 = 2131750454;
                }
                y40.w(on6.a0(null, null, i2, str4), Y, i, 36);
                return;
            case 27:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((i5d) obj2).v(true);
                return;
            case 28:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            default:
                ((s8d) ((zpa) obj2).e).l(obj);
                return;
        }
    }
}
