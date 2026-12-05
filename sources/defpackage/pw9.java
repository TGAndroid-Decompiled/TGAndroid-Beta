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
public final class pw9 implements fkc {
    public final byte a;
    public final Object b;

    public pw9(Object obj, byte b) {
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
        ahc ahcVar;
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
                uw9 uw9Var = (uw9) obj2;
                if (((Boolean) obj).booleanValue() && !uw9Var.w) {
                    uw9Var.n = true;
                    uw9Var.R = true;
                    uw9Var.E(false);
                    ie6.N = uw9Var;
                    uw9Var.S = NativeInstance.createVideoCapturer(uw9Var.Q, uw9Var.R ? 1 : 0);
                    uw9Var.M();
                    uw9Var.I();
                    uw9Var.n();
                    rt7.f(uw9Var.e).k(178, Long.valueOf(uw9Var.f.id));
                    return;
                }
                return;
            case 1:
                yjc yjcVar = (yjc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                if (lvb.I.o()) {
                    f4 = 0.04f;
                }
                pl.i(colorMatrix, f4);
                if (lvb.I.o()) {
                    f = -0.04f;
                } else {
                    f = -0.07f;
                }
                pl.h(colorMatrix, f);
                Bitmap l = pl.l(bitmap, colorMatrix);
                l.setHasAlpha(false);
                ColorMatrix colorMatrix2 = new ColorMatrix();
                if (lvb.I.o()) {
                    f2 = 2.0f;
                } else {
                    f2 = 3.0f;
                }
                colorMatrix2.setSaturation(f2);
                if (!lvb.I.o()) {
                    if (lvb.I.o()) {
                        f3 = -0.2f;
                    }
                    pl.h(colorMatrix2, f3);
                }
                Bitmap l2 = pl.l(bitmap, colorMatrix2);
                l2.setHasAlpha(false);
                bitmap.recycle();
                yjcVar.a(l, l2);
                return;
            case 2:
                k8a k8aVar = (k8a) obj2;
                Long l3 = (Long) obj;
                k8aVar.u2 = false;
                if (l3 != null) {
                    user = kh7.s1(k8aVar.a).X1(l3);
                }
                k8aVar.t2 = user;
                if (user == null) {
                    z = true;
                }
                k8aVar.v2 = z;
                if (user != null) {
                    k8aVar.W0();
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((f9a) obj2).r;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                return;
            case 4:
                raa raaVar = (raa) obj;
                zaa zaaVar = ((waa) obj2).e;
                while (true) {
                    ArrayList arrayList = zaaVar.H;
                    if (i < arrayList.size()) {
                        if (raaVar != arrayList.get(i)) {
                            ((raa) arrayList.get(i)).getClass();
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            case 5:
                wn0.j(((tba) obj2).getContext(), (TLRPC.TL_error) obj);
                return;
            case 6:
                mya myaVar = (mya) obj2;
                Integer num = (Integer) obj;
                myaVar.Z1.g();
                myaVar.b2.O(true);
                return;
            case 7:
                o0b o0bVar = (o0b) obj2;
                o0bVar.s = new Matrix();
                o0bVar.w = new Matrix();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader((Bitmap) obj, tileMode, tileMode);
                o0bVar.r = bitmapShader;
                Paint paint = o0bVar.c;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                pl.i(colorMatrix3, 0.25f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                return;
            case 8:
                k2b k2bVar = (k2b) obj2;
                Boolean bool = (Boolean) obj;
                boolean e = rc6.e(131072);
                if (k2bVar.e != e) {
                    k2bVar.e = e;
                    k2bVar.invalidate();
                    return;
                }
                return;
            case 9:
                ((o4b) obj2).T((TL_stars.StarGifts) obj);
                return;
            case 10:
                ((Boolean) obj).getClass();
                ((ly0) obj2).dismiss();
                return;
            case 11:
                TextView textView = (TextView) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                if (starGift != null) {
                    boolean z2 = starGift instanceof TL_stars.TL_starGiftUnique;
                    int i2 = starGift.availability_remains;
                    if (z2) {
                        if (i2 <= 0) {
                            concat = ag6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total);
                        } else {
                            concat = ag6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(ag6.H(',', "Gift2QuantityIssued2", starGift.availability_total));
                        }
                        textView.setText(concat);
                        return;
                    }
                    int i3 = starGift.availability_total;
                    if (i2 <= 0) {
                        K = ag6.H(',', "Gift2Availability2ValueNone", i3);
                    } else {
                        K = ag6.K("Gift2Availability4Value", i2, ',', ag6.E(i3, ','));
                    }
                    textView.setText(K);
                    return;
                }
                return;
            case 12:
                ((StickersActivity) obj2).q0((View) obj);
                return;
            case 13:
                leb lebVar = (leb) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                lebVar.p = true;
                if (storyItem != null && (str = storyItem.caption) != null) {
                    lebVar.m = true;
                    lebVar.l = str;
                    lebVar.f = TextUtils.isEmpty(str);
                    View view = lebVar.r;
                    if (view != null) {
                        view.invalidate();
                    }
                    Runnable runnable = lebVar.s;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ufb ufbVar = (ufb) obj2;
                ufbVar.n = (Bitmap) obj;
                Paint paint2 = new Paint(1);
                ufbVar.s = paint2;
                Bitmap bitmap2 = ufbVar.n;
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode2, tileMode2);
                ufbVar.r = bitmapShader2;
                paint2.setShader(bitmapShader2);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                if (lvb.I.o()) {
                    f4 = 0.08f;
                }
                pl.i(colorMatrix4, f4);
                if (lvb.I.o()) {
                    f3 = -0.02f;
                }
                pl.h(colorMatrix4, f3);
                ufbVar.s.setColorFilter(new ColorMatrixColorFilter(colorMatrix4));
                ufbVar.w = new Matrix();
                return;
            case 15:
                agb agbVar = (agb) obj2;
                pa6 pa6Var = (pa6) obj;
                if (pa6Var == null) {
                    agbVar.U0();
                    return;
                }
                agbVar.f2 = pa6Var.e;
                agbVar.e2 = pa6Var.f;
                return;
            case 16:
                ((wgb) obj2).n.a0.x1 = ((Integer) obj).intValue();
                return;
            case 17:
                ((bib) obj2).h((fkc) obj);
                return;
            case 18:
                emb embVar = (emb) obj2;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                int i4 = embVar.a;
                TLRPC.UserFull Y1 = kh7.s1(i4).Y1(nic.h(i4).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                    ak7.a0(i4).m2(Y1, false);
                }
                ConnectionsManager.getInstance(i4).sendRequest(updatebirthday, new du8(embVar, Y1, tL_birthday, (byte) 25), 1024);
                kh7.s1(i4).j2();
                kh7.s1(i4).w4(0L, "BIRTHDAY_SETUP");
                rt7.f(i4).k(110, new Object[0]);
                return;
            case 19:
                ((ThemeActivity) obj2).B0((TL_account.contentSettings) obj);
                return;
            case 20:
                ((is1) obj2).D(((Integer) obj).intValue());
                return;
            case 21:
                ((f7c) obj2).Y = (TL_stories.TL_premium_boostsStatus) obj;
                return;
            case 22:
                fhc fhcVar = (fhc) obj2;
                fhcVar.g3.R(fhcVar.U((View) obj), fhcVar.k3);
                return;
            case 23:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((esc) obj2).v(true);
                return;
            case 24:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 25:
                ((lvc) ((s6d) obj2).e).m(obj);
                return;
            case 26:
                pl.e3(new ixc((t0d) obj2, (TLRPC.UserFull) obj, (byte) 7));
                return;
            case 27:
                w0d w0dVar = (w0d) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (w0dVar.a != b) {
                    w0dVar.a = b;
                    w0dVar.Z(w0dVar.getParentActivity());
                    w0dVar.d0();
                    ya6 ya6Var = w0dVar.h;
                    if (w0dVar.s != null) {
                        V = ag6.V(null, null, 2131742684, Integer.valueOf(b));
                    } else {
                        V = ag6.V(null, null, 2131742682, Integer.valueOf(b));
                    }
                    ya6Var.setText(V);
                    return;
                }
                return;
            case 28:
                p5d p5dVar = (p5d) obj2;
                p5dVar.r = ((ArrayList) obj).size();
                wa waVar = p5dVar.a;
                if (waVar != null && (ahcVar = waVar.g3) != null && waVar.H) {
                    ahcVar.O(true);
                    return;
                }
                return;
            default:
                cbd cbdVar = (cbd) obj2;
                if (((y16) obj) == y16.d && ((b2 = cbdVar.s) == 2 || b2 == 3)) {
                    cbdVar.s = (byte) 1;
                }
                cbdVar.h.run();
                return;
        }
    }
}
