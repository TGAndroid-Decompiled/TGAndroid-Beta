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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
public final class ox9 implements xkc {
    public final byte a;
    public final Object b;

    public ox9(Object obj, byte b) {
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
        rhc rhcVar;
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
                tx9 tx9Var = (tx9) obj2;
                if (((Boolean) obj).booleanValue() && !tx9Var.w) {
                    tx9Var.n = true;
                    tx9Var.R = true;
                    tx9Var.E(false);
                    rf6.N = tx9Var;
                    tx9Var.S = NativeInstance.createVideoCapturer(tx9Var.Q, tx9Var.R ? 1 : 0);
                    tx9Var.M();
                    tx9Var.I();
                    tx9Var.n();
                    ru7.f(tx9Var.e).k(178, Long.valueOf(tx9Var.f.id));
                    return;
                }
                return;
            case 1:
                qkc qkcVar = (qkc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (jwb.I.o()) {
                    f4 = 0.04f;
                }
                am.i(colorMatrix, f4);
                if (jwb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                am.h(colorMatrix, f);
                Bitmap l = am.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (jwb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!jwb.I.o()) {
                    if (jwb.I.o()) {
                        f3 = -0.2f;
                    }
                    am.h(colorMatrix2, f3);
                }
                Bitmap l2 = am.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                qkcVar.a(l, l2);
                return;
            case 2:
                i9a i9aVar = (i9a) obj2;
                Long l3 = (Long) obj;
                i9aVar.u2 = false;
                if (l3 != null) {
                    user = li7.s1(i9aVar.a).X1(l3);
                }
                i9aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                i9aVar.v2 = z;
                if (user != null) {
                    i9aVar.W0();
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((daa) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 4:
                qba qbaVar = (qba) obj;
                xba xbaVar = ((uba) obj2).e;
                while (true) {
                    ArrayList arrayList = xbaVar.H;
                    if (i < arrayList.size()) {
                        if (qbaVar != arrayList.get(i)) {
                            ((qba) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 5:
                ho0.j(((rca) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 6:
                mja mjaVar = (mja) obj2;
                bl9 bl9Var = (bl9) obj;
                mjaVar.T = null;
                if (mjaVar.getParentActivity() != null) {
                    mjaVar.l0(bl9Var);
                    return;
                }
                return;
            case 7:
                kza kzaVar = (kza) obj2;
                Integer num = (Integer) obj;
                kzaVar.Z1.g();
                kzaVar.b2.O(true);
                return;
            case 8:
                n1b n1bVar = (n1b) obj2;
                n1bVar.s = new Matrix();
                n1bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                n1bVar.r = bitmapShader;
                Paint paint = n1bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                am.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 9:
                k3b k3bVar = (k3b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = ae6.e(131072);
                if (k3bVar.e != e) {
                    k3bVar.e = e;
                    k3bVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((o5b) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 11:
                ((Boolean) obj).getClass();
                ((vy0) obj2).dismiss();
                return;
            case 12:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = jh6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = jh6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(jh6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = jh6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = jh6.K("Gift2Availability4Value", i2, ',', jh6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 13:
                ((StickersActivity) obj2).r0((View) obj);
                return;
            case 14:
                kfb kfbVar = (kfb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                kfbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    kfbVar.m = true;
                    kfbVar.l = str;
                    kfbVar.f = TextUtils.isEmpty(str);
                    View view = kfbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = kfbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                tgb tgbVar = (tgb) obj2;
                tgbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                tgbVar.s = paint2;
                Bitmap bitmap2 = tgbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                tgbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (jwb.I.o()) {
                    f4 = 0.08f;
                }
                am.i(colorMatrix4, f4);
                if (jwb.I.o()) {
                    f3 = -0.02f;
                }
                am.h(colorMatrix4, f3);
                tgbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                tgbVar.w = new Matrix();
                return;
            case 16:
                zgb zgbVar = (zgb) obj2;
                yb6 yb6Var = (yb6) obj;
                if (yb6Var == null) {
                    zgbVar.U0();
                    return;
                }
                zgbVar.f2 = yb6Var.e;
                zgbVar.e2 = yb6Var.f;
                return;
            case 17:
                ((vhb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 18:
                ((bjb) obj2).h((xkc) obj);
                return;
            case 19:
                enb enbVar = (enb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = enbVar.a;
                TLRPC.UserFull Y1 = li7.s1(i4).Y1(djc.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    zk7.a0(i4).m2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new fv8(enbVar, Y1, tL_birthday, (byte) 26), 1024);
                li7.s1(i4).j2();
                li7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                ru7.f(i4).k(110, new Object[0]);
                return;
            case 20:
                ((ThemeActivity) obj2).C0((TL_account.contentSettings) obj);
                return;
            case 21:
                ((rs1) obj2).C(((Integer) obj).intValue());
                return;
            case 22:
                ((z7c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 23:
                whc whcVar = (whc) obj2;
                whcVar.h3.R(whcVar.U((View) obj), whcVar.l3);
                return;
            case 24:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((vsc) obj2).v(true);
                return;
            case 25:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 26:
                ((dwc) ((mga) obj2).e).m(obj);
                return;
            case 27:
                am.f3(new xvc((k1d) obj2, (TLRPC.UserFull) obj, (byte) 17));
                return;
            case 28:
                n1d n1dVar = (n1d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (n1dVar.a != b) {
                    n1dVar.a = b;
                    n1dVar.a0(n1dVar.getParentActivity());
                    n1dVar.e0();
                    hc6 hc6Var = n1dVar.h;
                    if (n1dVar.s != null) {
                        V = jh6.V(null, null, 2131742662, Integer.valueOf(b));
                    } else {
                        V = jh6.V(null, null, 2131742660, Integer.valueOf(b));
                    }
                    hc6Var.setText(V);
                    return;
                }
                return;
            default:
                f6d f6dVar = (f6d) obj2;
                f6dVar.r = ((ArrayList) obj).size();
                ya yaVar = f6dVar.a;
                if (yaVar != null && (rhcVar = yaVar.h3) != null && yaVar.H) {
                    rhcVar.O(true);
                    return;
                }
                return;
        }
    }
}
