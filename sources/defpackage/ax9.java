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
public final class ax9 implements mkc {
    public final byte a;
    public final Object b;

    public ax9(Object obj, byte b) {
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
        hhc hhcVar;
        byte b2;
        byte b3 = this.a;
        float f3 = -0.07f;
        float f4 = 0.25f;
        TLRPC.User user = null;
        TL_account.TL_birthday tL_birthday = null;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                fx9 fx9Var = (fx9) obj2;
                if (((Boolean) obj).booleanValue() && !fx9Var.w) {
                    fx9Var.n = true;
                    fx9Var.R = true;
                    fx9Var.E(false);
                    ne6.N = fx9Var;
                    fx9Var.S = NativeInstance.createVideoCapturer(fx9Var.Q, fx9Var.R ? 1 : 0);
                    fx9Var.M();
                    fx9Var.I();
                    fx9Var.n();
                    yt7.f(fx9Var.e).k(178, Long.valueOf(fx9Var.f.id));
                    return;
                }
                return;
            case 1:
                fkc fkcVar = (fkc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (svb.I.o()) {
                    f4 = 0.04f;
                }
                ul.i(colorMatrix, f4);
                if (svb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                ul.h(colorMatrix, f);
                Bitmap l = ul.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (svb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!svb.I.o()) {
                    if (svb.I.o()) {
                        f3 = -0.2f;
                    }
                    ul.h(colorMatrix2, f3);
                }
                Bitmap l2 = ul.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                fkcVar.a(l, l2);
                return;
            case 2:
                v8a v8aVar = (v8a) obj2;
                Long l3 = (Long) obj;
                v8aVar.u2 = false;
                if (l3 != null) {
                    user = qh7.s1(v8aVar.a).X1(l3);
                }
                v8aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                v8aVar.v2 = z;
                if (user != null) {
                    v8aVar.W0();
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((q9a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 4:
                cba cbaVar = (cba) obj;
                kba kbaVar = ((hba) obj2).e;
                while (true) {
                    ArrayList arrayList = kbaVar.H;
                    if (i < arrayList.size()) {
                        if (cbaVar != arrayList.get(i)) {
                            ((cba) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 5:
                bo0.j(((eca) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 6:
                vya vyaVar = (vya) obj2;
                Integer num = (Integer) obj;
                vyaVar.Z1.g();
                vyaVar.b2.O(true);
                return;
            case 7:
                x0b x0bVar = (x0b) obj2;
                x0bVar.s = new Matrix();
                x0bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                x0bVar.r = bitmapShader;
                Paint paint = x0bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                ul.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 8:
                t2b t2bVar = (t2b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = wc6.e(131072);
                if (t2bVar.e != e) {
                    t2bVar.e = e;
                    t2bVar.invalidate();
                    return;
                }
                return;
            case 9:
                ((x4b) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 10:
                ((Boolean) obj).getClass();
                ((qy0) obj2).dismiss();
                return;
            case 11:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = fg6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = fg6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fg6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = fg6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = fg6.K("Gift2Availability4Value", i2, ',', fg6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 12:
                ((StickersActivity) obj2).q0((View) obj);
                return;
            case 13:
                ueb uebVar = (ueb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                uebVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    uebVar.m = true;
                    uebVar.l = str;
                    uebVar.f = TextUtils.isEmpty(str);
                    View view = uebVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = uebVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                dgb dgbVar = (dgb) obj2;
                dgbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                dgbVar.s = paint2;
                Bitmap bitmap2 = dgbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                dgbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (svb.I.o()) {
                    f4 = 0.08f;
                }
                ul.i(colorMatrix4, f4);
                if (svb.I.o()) {
                    f3 = -0.02f;
                }
                ul.h(colorMatrix4, f3);
                dgbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                dgbVar.w = new Matrix();
                return;
            case 15:
                jgb jgbVar = (jgb) obj2;
                ua6 ua6Var = (ua6) obj;
                if (ua6Var == null) {
                    jgbVar.U0();
                    return;
                }
                jgbVar.f2 = ua6Var.e;
                jgbVar.e2 = ua6Var.f;
                return;
            case 16:
                ((fhb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 17:
                ((kib) obj2).h((mkc) obj);
                return;
            case 18:
                mmb mmbVar = (mmb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = mmbVar.a;
                TLRPC.UserFull Y1 = qh7.s1(i4).Y1(uic.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    gk7.a0(i4).m2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new ju8(mmbVar, Y1, tL_birthday, (byte) 25), 1024);
                qh7.s1(i4).j2();
                qh7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                yt7.f(i4).k(110, new Object[0]);
                return;
            case 19:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                return;
            case 20:
                ((os1) obj2).E(((Integer) obj).intValue());
                return;
            case 21:
                ((l7c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 22:
                mhc mhcVar = (mhc) obj2;
                mhcVar.h3.R(mhcVar.U((View) obj), mhcVar.l3);
                return;
            case 23:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((msc) obj2).v(true);
                return;
            case 24:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 25:
                ((svc) ((z6d) obj2).e).m(obj);
                return;
            case 26:
                ul.e3(new pxc((a1d) obj2, (TLRPC.UserFull) obj, (byte) 7));
                return;
            case 27:
                d1d d1dVar = (d1d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (d1dVar.a != b) {
                    d1dVar.a = b;
                    d1dVar.Z(d1dVar.getParentActivity());
                    d1dVar.d0();
                    db6 db6Var = d1dVar.h;
                    if (d1dVar.s != null) {
                        V = fg6.V(null, null, 2131742685, Integer.valueOf(b));
                    } else {
                        V = fg6.V(null, null, 2131742683, Integer.valueOf(b));
                    }
                    db6Var.setText(V);
                    return;
                }
                return;
            case 28:
                w5d w5dVar = (w5d) obj2;
                w5dVar.r = ((ArrayList) obj).size();
                ya yaVar = w5dVar.a;
                if (yaVar != null && (hhcVar = yaVar.h3) != null && yaVar.H) {
                    hhcVar.O(true);
                    return;
                }
                return;
            default:
                ibd ibdVar = (ibd) obj2;
                if (((d26) obj) == d26.d && ((b2 = ibdVar.s) == 2 || b2 == 3)) {
                    ibdVar.s = (byte) 1;
                }
                ibdVar.h.run();
                return;
        }
    }
}
