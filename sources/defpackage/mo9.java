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
public final class mo9 implements d8f {
    public final byte a;
    public final Object b;

    public mo9(Object obj, byte b) {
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
        qzc qzcVar = null;
        gqb gqbVar = null;
        float f4 = 0.25f;
        boolean z = false;
        int i = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((xo9) obj2).T.Z1((ylc) obj);
                return;
            case 1:
                mq9 mq9Var = (mq9) obj2;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2)) {
                    TL_iv.pageBlockMath pageblockmath = new TL_iv.pageBlockMath();
                    pageblockmath.source = str2;
                    mq9Var.W1(pageblockmath);
                    return;
                }
                return;
            case 2:
                ny9 ny9Var = (ny9) obj2;
                if (((Boolean) obj).booleanValue() && !ny9Var.w) {
                    ny9Var.n = true;
                    ny9Var.U = true;
                    ny9Var.E(false);
                    sg6.Q = ny9Var;
                    ny9Var.V = NativeInstance.createVideoCapturer(ny9Var.T, ny9Var.U ? 1 : 0);
                    ny9Var.M();
                    ny9Var.I();
                    ny9Var.n();
                    yv7.f(ny9Var.e).k(178, Long.valueOf(ny9Var.f.id));
                    return;
                }
                return;
            case 3:
                w7f w7fVar = (w7f) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (aje.I.o()) {
                    f4 = 0.04f;
                }
                nm.i(colorMatrix, f4);
                if (aje.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                nm.h(colorMatrix, f);
                Bitmap l = nm.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (aje.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!aje.I.o()) {
                    if (aje.I.o()) {
                        f3 = -0.2f;
                    }
                    nm.h(colorMatrix2, f3);
                }
                Bitmap l2 = nm.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                w7fVar.a(l, l2);
                return;
            case 4:
                z9a z9aVar = (z9a) obj2;
                Long l3 = (Long) obj;
                z9aVar.x2 = false;
                if (l3 != null) {
                    qzcVar = gj7.w1(z9aVar.a).b2(l3);
                }
                z9aVar.w2 = qzcVar;
                if (qzcVar == null) {
                    z = true;
                }
                z9aVar.y2 = z;
                if (qzcVar != null) {
                    z9aVar.X0();
                    return;
                }
                return;
            case 5:
                HashMap hashMap = ((oaa) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 6:
                cca ccaVar = (cca) obj;
                jca jcaVar = ((gca) obj2).e;
                while (true) {
                    ArrayList arrayList = jcaVar.K;
                    if (i < arrayList.size()) {
                        if (ccaVar != arrayList.get(i)) {
                            ((cca) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 7:
                xo0.j(((dda) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 8:
                ysa ysaVar = (ysa) obj2;
                Integer num = (Integer) obj;
                ysaVar.h = false;
                v61 v61Var = ysaVar.d;
                if (v61Var != null) {
                    v61Var.setLoading(false);
                }
                if (num.intValue() == 1) {
                    ysaVar.l0();
                    return;
                }
                return;
            case 9:
                nm.h3(new mda((jl9) obj2, (String) obj, (byte) 18));
                return;
            case 10:
                nm.h3(new mda((av1) obj2, (Boolean) obj, (byte) 19));
                return;
            case 11:
                gza gzaVar = (gza) obj2;
                Integer num2 = (Integer) obj;
                gzaVar.c2.g();
                gzaVar.e2.O(true);
                return;
            case 12:
                m1b m1bVar = (m1b) obj2;
                m1bVar.s = new Matrix();
                m1bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                m1bVar.r = bitmapShader;
                Paint paint = m1bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                nm.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 13:
                j3b j3bVar = (j3b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = crh.e(131072);
                if (j3bVar.e != e) {
                    j3bVar.e = e;
                    j3bVar.invalidate();
                    return;
                }
                return;
            case 14:
                ((o5b) obj2).T((agd) obj);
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
                            concat = ki6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = ki6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = ki6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = ki6.K("Gift2Availability4Value", i2, ',', ki6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 17:
                ((StickersActivity) obj2).y0((View) obj);
                return;
            case 18:
                bfb bfbVar = (bfb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                bfbVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    bfbVar.m = true;
                    bfbVar.l = str;
                    bfbVar.f = TextUtils.isEmpty(str);
                    View view = bfbVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = bfbVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 19:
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
                if (aje.I.o()) {
                    f4 = 0.08f;
                }
                nm.i(colorMatrix4, f4);
                if (aje.I.o()) {
                    f3 = -0.02f;
                }
                nm.h(colorMatrix4, f3);
                tgbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                tgbVar.w = new Matrix();
                return;
            case 20:
                zgb zgbVar = (zgb) obj2;
                bd6 bd6Var = (bd6) obj;
                if (bd6Var == null) {
                    zgbVar.V0();
                    return;
                }
                zgbVar.i2 = bd6Var.e;
                zgbVar.h2 = bd6Var.f;
                return;
            case 21:
                ((thb) obj2).n.d0.A1 = ((Integer) obj).intValue();
                return;
            case 22:
                ((xib) obj2).h((d8f) obj);
                return;
            case 23:
                anb anbVar = (anb) obj2;
                gqb gqbVar2 = (gqb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.birthday = gqbVar2;
                int i4 = anbVar.a;
                rzc c2 = gj7.w1(i4).c2(b6f.h(i4).e());
                if (c2 != null) {
                    gqbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = gqbVar2;
                    xl7.b0(i4).q2(c2, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new zv8(anbVar, c2, gqbVar, (byte) 25), 1024);
                gj7.w1(i4).n2();
                gj7.w1(i4).C4(0L, "BIRTHDAY_SETUP");
                yv7.f(i4).k(110, new Object[0]);
                return;
            case 24:
                ((ThemeActivity) obj2).J0((f3d) obj);
                return;
            case 25:
                ((ms1) obj2).E(((Integer) obj).intValue());
                return;
            case 26:
                ((uue) obj2).b0 = (ahd) obj;
                return;
            case 27:
                t4f t4fVar = (t4f) obj2;
                t4fVar.j3.R(t4fVar.W((View) obj), t4fVar.n3);
                return;
            case 28:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((lhf) obj2).v(true);
                return;
            default:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
        }
    }
}
