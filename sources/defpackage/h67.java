package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.SurfaceView;
import android.widget.ImageView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_channels_updatePaidMessagesPrice;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class h67 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h67(c77 c77Var, i57 i57Var, g47 g47Var, dr5 dr5Var) {
        this.a = (byte) 1;
        this.d = c77Var;
        this.b = i57Var;
        this.c = g47Var;
        this.e = dr5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h67.a():void");
    }

    private final void b() {
        SQLitePreparedStatement executeFast;
        en7 en7Var = (en7) this.b;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.c;
        String str2 = (String) this.e;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                if (document != null) {
                    executeFast = sQLiteDatabase.executeFast("UPDATE web_recent_v3 SET document = ? WHERE image_url = ?");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                    document.serializeToStream(nativeByteBuffer);
                    executeFast.bindByteBuffer(1, nativeByteBuffer);
                    executeFast.bindString(2, str);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer.reuse();
                } else {
                    executeFast = sQLiteDatabase.executeFast("UPDATE web_recent_v3 SET local_url = ? WHERE image_url = ?");
                    executeFast.requery();
                    executeFast.bindString(1, str2);
                    executeFast.bindString(2, str);
                    executeFast.step();
                    executeFast.dispose();
                }
                executeFast.dispose();
            } catch (Exception e) {
                en7Var.p(e, true);
                if (0 != 0) {
                    sQLitePreparedStatement.dispose();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    private final void c() {
        fz7 fz7Var = (fz7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        ArrayList arrayList3 = (ArrayList) this.e;
        m6a m6aVar = fz7Var.h;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = fz7Var.n;
        if (!notificationsCustomSettingsActivity.f) {
            return;
        }
        fz7Var.f = null;
        fz7Var.d = arrayList;
        fz7Var.e = arrayList2;
        m6aVar.f(arrayList3, null);
        if (notificationsCustomSettingsActivity.f && !m6aVar.e()) {
            notificationsCustomSettingsActivity.c.c();
        }
        fz7Var.f();
    }

    private final void d() {
        boolean z;
        boolean z2;
        String str;
        TLRPC.Chat M0;
        int i;
        int i2;
        String M02;
        String a0;
        b41 Q;
        b41 b41Var;
        String str2;
        id8 id8Var;
        id8 id8Var2;
        p pVar = (p) this.b;
        TLRPC.Message message = (TLRPC.Message) this.e;
        pVar.b1 = true;
        pVar.g1 = 1;
        pVar.C0((tr5) this.d, (Activity) this.c);
        TLRPC.InputInvoice inputInvoice = pVar.c1;
        boolean z3 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
        if (z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
            z = true;
        } else {
            z = false;
        }
        if (z3 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3 && (id8Var2 = pVar.a1) != null) {
            id8Var2.c(pVar.g1);
        }
        pVar.i0();
        if (z3 && (id8Var = pVar.a1) != null) {
            id8Var.c(pVar.g1);
        }
        long f0 = pVar.f0();
        int i3 = (f0 > 0L ? 1 : (f0 == 0L ? 0 : -1));
        if (i3 > 0) {
            str = moc.l(pVar.getMessagesController().Z1(Long.valueOf(f0)));
        } else {
            str = "";
            if (i3 < 0 && (M0 = pVar.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                str = M0.title;
            }
        }
        long e0 = pVar.e0();
        if (z3) {
            if (!z && !z2) {
                i = 2131624225;
            } else {
                i = 2131624224;
            }
        } else {
            i = 2131624119;
        }
        int i4 = i;
        if (!z3) {
            M02 = null;
        } else {
            if (z2) {
                i2 = 2131744573;
            } else if (z) {
                i2 = 2131744581;
            } else {
                i2 = 2131744640;
            }
            M02 = wi6.M0(i2, null);
        }
        if (z3) {
            if (z2) {
                a0 = wi6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
            } else {
                if (z) {
                    str2 = "StarsGiftSentPopupInfo";
                } else {
                    str2 = "StarsAcquiredInfo";
                }
                a0 = wi6.K(str2, (int) e0, ',', str);
            }
        } else {
            a0 = wi6.a0(null, null, 2131746994, pVar.S0[0], pVar.r0);
        }
        SpannableStringBuilder W2 = bm.W2(a0);
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        j41 b0 = j41.b0(T);
        if (i3 != 0 && M02 != null && !z2) {
            Q = b0.L(i4, M02, W2, wi6.M0(2131743026, null), new d77((byte) 1, f0));
        } else {
            String str3 = M02;
            if (str3 != null) {
                Q = b0.I(i4, str3, W2);
            } else {
                Q = b0.Q(i4, 36, W2);
            }
        }
        Q.s = false;
        Q.j = 5000;
        if (message != null) {
            b41Var = Q;
            u93 u93Var = new u93(pVar, b41Var, z, message, (byte) 3);
            f31 f31Var = b41Var.e;
            if (f31Var != null) {
                f31Var.setOnClickListener(u93Var);
            }
        } else {
            b41Var = Q;
        }
        b41Var.k(z2);
    }

    private final void e() {
        ((p) this.b).l0((TLObject) this.d, (TLRPC.TL_error) this.c, (TLMethod_account_getTmpPassword) this.e);
    }

    private final void f() {
        long j;
        hkb hkbVar;
        File file;
        ArrayList arrayList;
        TL_stories.StoryItem storyItem;
        TLRPC.Photo photo;
        pob pobVar;
        qg8 qg8Var = (qg8) this.b;
        qob qobVar = (qob) this.c;
        tg8 tg8Var = (tg8) this.e;
        xnb D = xnb.D((Activity) this.d, qg8Var.x.d2);
        k40 k40Var = qg8Var.x.n2;
        if (k40Var != null && (pobVar = (pob) k40Var.c) != null) {
            j = pobVar.currentPosition;
        } else {
            j = 0;
        }
        du3 du3Var = pk7.u1(qg8Var.x.d2).Q1().w;
        TL_stories.StoryItem storyItem2 = qg8Var.x.p1.a;
        long j2 = storyItem2.dialogId;
        ArrayList arrayList2 = du3Var.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            hkbVar = (hkb) obj;
            if (hkbVar.g && storyItem2.id == hkbVar.f && j2 == hkbVar.e) {
                TLRPC.MessageMedia messageMedia = storyItem2.media;
                TLRPC.Document document = messageMedia.document;
                arrayList = arrayList2;
                storyItem = storyItem2;
                if ((document == null || document.id == hkbVar.H) && ((photo = messageMedia.photo) == null || photo.id == hkbVar.I)) {
                    hkbVar.h = true;
                    break;
                }
            } else {
                arrayList = arrayList2;
                storyItem = storyItem2;
            }
            storyItem2 = storyItem;
            arrayList2 = arrayList;
        }
        hkbVar = null;
        if (hkbVar == null || hkbVar.u || (file = hkbVar.L) == null || !file.exists()) {
            hkbVar = hkb.n(qg8Var.x.p1.f(), qg8Var.x.p1.a);
            hkbVar.e = qg8Var.x.c1;
        }
        hkb g = hkbVar.g();
        if (qg8Var.x.u0()) {
            vg8 vg8Var = qg8Var.x;
            g.J0 = vg8Var.c1;
            g.L0 = pk7.q5(vg8Var.p1.a.media);
            rhb rhbVar = qobVar.O0;
            if (rhbVar instanceof lhb) {
                g.K0 = ((lhb) rhbVar).E;
            }
        }
        D.S(tnb.d(qobVar), g, j);
        D.R = new hg8(qg8Var, (byte) 2);
        D.S = new ig8(qg8Var, tg8Var, (byte) 1);
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.d;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        cqc cqcVar = (cqc) this.e;
        vg8 vg8Var = ((qg8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            pk7.u1(vg8Var.d2).m4(tL_stories_stories.users, false);
            pk7.u1(vg8Var.d2).f4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    cqcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        cqcVar.a(null);
    }

    private final void h() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        xv6 xv6Var = (xv6) this.d;
        String str = (String) this.c;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (xv6Var.g != null) {
            try {
                new File(xv6Var.g).delete();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        xv6Var.d = -1L;
        xv6Var.g = str;
        xv6Var.e = null;
        xv6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        qn8 qn8Var = photoViewer.d;
        if (qn8Var != null) {
            qn8Var.X(photoViewer.O4);
        }
        wl8 wl8Var = photoViewer.h1;
        if (wl8Var != null) {
            wl8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void i() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        xv6 xv6Var = (xv6) this.c;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((xv6) this.d).I);
        if (decodeFile == null) {
            bm.g3(new gk8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(xv6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], xv6Var.F);
        int max2 = Math.max(iArr[2], xv6Var.G);
        if ((iArr[8] / 90) % 2 == 1) {
            max2 = max;
            max = max2;
        }
        float f = max;
        float f2 = max2;
        float max3 = Math.max(decodeFile.getWidth() / f, decodeFile.getHeight() / f2);
        int i = (int) (f2 * max3);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f * max3), i, config);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        canvas.translate(createBitmap.getWidth() / 2, createBitmap.getHeight() / 2);
        float max4 = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
        canvas.scale(max4, max4);
        canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2, (-decodeFile.getHeight()) / 2, paint);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.close();
            Bitmap createBitmap2 = Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            bm.g3(new h67(photoViewer, xv6Var, str, createBitmap2, (byte) 19));
        } catch (Exception e) {
            zf4.g(e, true);
            bm.g3(new gk8(photoViewer, (byte) 5));
        }
    }

    private final void j() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.d;
        boolean[] zArr = (boolean[]) this.c;
        bl8 bl8Var = (bl8) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        ImageView imageView = photoViewer.x3;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            photoViewer.x3.setVisibility(0);
            SurfaceView surfaceView = photoViewer.D2;
            if (surfaceView != null) {
                surfaceView.setVisibility(4);
            }
            if (!zArr[0]) {
                zArr[0] = true;
                bl8Var.run();
            }
        }
    }

    private final void k() {
        TLObject tLObject = (TLObject) this.d;
        znc zncVar = (znc) this.c;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((pl8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            pk7.u1(i).m4(tL_photos_photo.users, false);
            TLRPC.User Z1 = pk7.u1(photoViewer.U).Z1(Long.valueOf(zncVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (Z1 != null) {
                    Z1.photo.photo_id = tL_photos_photo.photo.id;
                    zncVar.v(Z1);
                    zncVar.u(true);
                }
            }
        }
    }

    private final void l() {
        ((vt8) this.b).c0((TLRPC.TL_error) this.d, (TLObject) this.c, (TLMethod_channels_updatePaidMessagesPrice) this.e);
    }

    private final void m() {
        cx8 cx8Var = (cx8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.d;
        hkb hkbVar = (hkb) this.c;
        boolean[] zArr = (boolean[]) this.e;
        an0 an0Var = cx8Var.H;
        Bitmap bitmap = cx8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            cx8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        cx8Var.a = bitmap2;
        if (hkbVar != null && !hkbVar.c && hkbVar.K && bitmap2 != null) {
            hkbVar.k0 = bitmap2.getWidth();
            hkbVar.l0 = cx8Var.a.getHeight();
            hkbVar.z();
        }
        if (zArr[0] && hkbVar != null && an0Var != null && cx8Var.a != null) {
            an0Var.e();
            an0Var.f(hkbVar.b(0.2f, cx8Var.a), false);
            gmb gmbVar = cx8Var.w;
            if (gmbVar != null) {
                gmbVar.run();
            }
        }
        cx8Var.r();
        cx8Var.invalidate();
    }

    private final void n() {
        ((PrivacyControlActivity) this.b).E0((TLRPC.TL_error) this.d, (TLObject) this.c, (boolean[]) this.e);
    }

    private final void o() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        de deVar = (de) this.d;
        TLObject tLObject = (TLObject) this.c;
        TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = (TLMethod_account_setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = tLMethod_account_setAccountTTL.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void p() {
        RectF rectF = ProfileActivity.g7;
        ((ProfileActivity) this.b).O2((TLRPC.TL_error) this.d, (TLObject) this.c, (String) this.e);
    }

    private final void q() {
        TLObject M0;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        RectF rectF = ProfileActivity.g7;
        if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
            if (profileActivity.e1 != 0) {
                M0 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
            } else {
                M0 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1));
            }
            hv4.a(profileActivity.getParentActivity(), 0, tL_username.username, M0, (TL_fragment.TL_collectibleInfo) tLObject, profileActivity.A0);
            return;
        }
        j41.e0(tL_error);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h67.run():void");
    }

    public h67(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
