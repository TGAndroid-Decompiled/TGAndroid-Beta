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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
public final class fq9 implements ubf {
    public final byte a;
    public final Object b;

    public fq9(Object obj, byte b) {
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
        k2d k2dVar = null;
        osb osbVar = null;
        float f4 = 0.25f;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((qq9) obj2).T.Z1((qoc) obj);
                return;
            case 1:
                fs9 fs9Var = (fs9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    fs9Var.W1(pageblockmath);
                    return;
                }
                return;
            case 2:
                g0a g0aVar = (g0a) obj2;
                if (((Boolean) obj).booleanValue() && !g0aVar.w) {
                    g0aVar.n = true;
                    g0aVar.U = true;
                    g0aVar.E(false);
                    wg6.Q = g0aVar;
                    g0aVar.V = NativeInstance.createVideoCapturer(g0aVar.T, g0aVar.U ? 1 : 0);
                    g0aVar.M();
                    g0aVar.I();
                    g0aVar.n();
                    ex7.f(g0aVar.e).k(178, Long.valueOf(g0aVar.f.id));
                    return;
                }
                return;
            case 3:
                nbf nbfVar = (nbf) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (yle.I.o()) {
                    f4 = 0.04f;
                }
                nm.i(colorMatrix, f4);
                if (yle.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                nm.h(colorMatrix, f);
                Bitmap l = nm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (yle.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!yle.I.o()) {
                    if (yle.I.o()) {
                        f3 = -0.2f;
                    }
                    nm.h(colorMatrix2, f3);
                }
                Bitmap l2 = nm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                nbfVar.a(l, l2);
                return;
            case 4:
                uba ubaVar = (uba) obj2;
                Long l3 = (Long) obj;
                ubaVar.x2 = false;
                if (l3 != null) {
                    k2dVar = mk7.w1(ubaVar.a).b2(l3);
                }
                ubaVar.w2 = k2dVar;
                if (k2dVar == null) {
                    z = true;
                }
                ubaVar.y2 = z;
                if (k2dVar != null) {
                    ubaVar.X0();
                    return;
                }
                return;
            case 5:
                HashMap hashMap = ((jca) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                wda wdaVar = (wda) obj;
                dea deaVar = ((aea) obj2).e;
                while (true) {
                    ArrayList arrayList = deaVar.K;
                    if (i < arrayList.size()) {
                        if (wdaVar != arrayList.get(i)) {
                            ((wda) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                xo0.j(((xea) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 8:
                rua ruaVar = (rua) obj2;
                Integer num = (Integer) obj;
                ruaVar.h = false;
                w61 w61Var = ruaVar.d;
                if (w61Var != null) {
                    w61Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    ruaVar.l0();
                    return;
                }
                return;
            case 9:
                nm.h3(new t8a((yn9) obj2, (String) obj, (byte) 23));
                return;
            case 10:
                nm.h3(new t8a((ox1) obj2, (Boolean) obj, (byte) 24));
                return;
            case 11:
                a1b a1bVar = (a1b) obj2;
                Integer num2 = (Integer) obj;
                a1bVar.c2.g();
                a1bVar.e2.O(true);
                return;
            case 12:
                f3b f3bVar = (f3b) obj2;
                f3bVar.s = new Matrix();
                f3bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                f3bVar.r = bitmapShader;
                Paint paint = f3bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                nm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 13:
                c5b c5bVar = (c5b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = tuh.e(131072);
                if (c5bVar.e != e) {
                    c5bVar.e = e;
                    c5bVar.invalidate();
                    return;
                }
                return;
            case 14:
                ((h7b) obj2).T((uid) obj);
                return;
            case 15:
                ((Boolean) obj).getClass();
                ((dz0) obj2).dismiss();
                return;
            case 16:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = fj6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = fj6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(fj6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = fj6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = fj6.K("Gift2Availability4Value", i2, ',', fj6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                return;
            case 18:
                ugb ugbVar = (ugb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                ugbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    ugbVar.m = true;
                    ugbVar.l = str;
                    ugbVar.f = TextUtils.isEmpty(str);
                    View view = ugbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = ugbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                oib oibVar = (oib) obj2;
                oibVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                oibVar.s = paint2;
                Bitmap bitmap2 = oibVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                oibVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (yle.I.o()) {
                    f4 = 0.08f;
                }
                nm.i(colorMatrix4, f4);
                if (yle.I.o()) {
                    f3 = -0.02f;
                }
                nm.h(colorMatrix4, f3);
                oibVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                oibVar.w = new Matrix();
                return;
            case 20:
                uib uibVar = (uib) obj2;
                fd6 fd6Var = (fd6) obj;
                if (fd6Var == null) {
                    uibVar.V0();
                    return;
                }
                uibVar.i2 = fd6Var.e;
                uibVar.h2 = fd6Var.f;
                return;
            case 21:
                ((ojb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                return;
            case 22:
                ((skb) obj2).h((ubf) obj);
                return;
            case 23:
                ipb ipbVar = (ipb) obj2;
                osb osbVar2 = (osb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = osbVar2;
                int i4 = ipbVar.a;
                l2d c2 = mk7.w1(i4).c2(t9f.h(i4).e());
                if (c2 != null) {
                    osbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = osbVar2;
                    cn7.c0(i4).r2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new pc8(ipbVar, c2, osbVar, (byte) 28), 1024);
                mk7.w1(i4).n2();
                mk7.w1(i4).A4(0L, "BIRTHDAY_SETUP");
                ex7.f(i4).k(110, new Object[0]);
                return;
            case 24:
                ((ThemeActivity) obj2).J0((z5d) obj);
                return;
            case 25:
                ((os1) obj2).E(((Integer) obj).intValue());
                return;
            case 26:
                ((xxe) obj2).b0 = (ujd) obj;
                return;
            case 27:
                l8f l8fVar = (l8f) obj2;
                l8fVar.j3.R(l8fVar.W((View) obj), l8fVar.n3);
                return;
            case 28:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((jlf) obj2).v(true);
                return;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
        }
    }
}
