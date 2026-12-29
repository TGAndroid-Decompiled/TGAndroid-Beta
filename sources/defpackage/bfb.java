package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.util.SparseArray;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;
public final class bfb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bfb(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = tLObject;
    }

    @Override
    public final void run() {
        dc7 dc7Var;
        int j1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        int i;
        TLRPC.Message message;
        int i2;
        pv1 pv1Var = null;
        pv1Var = null;
        pv1Var = null;
        r7 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                xfb xfbVar = (xfb) this.c;
                TLObject tLObject = (TLObject) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                int i3 = xfbVar.a;
                xfbVar.R = true;
                if (mob.d(psb.boolTrue, tLObject)) {
                    xfbVar.S = null;
                    ex7.f(i3).k(201, new Object[0]);
                    return;
                } else if (tLObject instanceof lkd) {
                    xfbVar.S = new iz(1, ((lkd) tLObject).count_remains, -1L);
                    ex7.f(i3).k(201, new Object[0]);
                    return;
                } else {
                    xfbVar.m(tL_error);
                    return;
                }
            case 1:
                jfb jfbVar = (jfb) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                Runnable runnable = (Runnable) this.d;
                mfb mfbVar = jfbVar.q;
                ArrayList arrayList = jfbVar.G;
                ArrayList arrayList2 = jfbVar.i;
                ArrayList arrayList3 = jfbVar.H;
                jfbVar.F = 0;
                jfbVar.C = false;
                jfbVar.D = true;
                jfbVar.r = true;
                ArrayList arrayList4 = new ArrayList();
                if (tLObject2 instanceof Vector) {
                    ArrayList<T> arrayList5 = ((Vector) tLObject2).objects;
                    int size = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList5.get(i4);
                        i4++;
                        arrayList4.add((utb) obj);
                    }
                } else if (tLObject2 instanceof c9d) {
                    c9d c9dVar = (c9d) tLObject2;
                    arrayList.clear();
                    arrayList.addAll(c9dVar.lang_codes);
                    arrayList4.addAll(c9dVar.media);
                } else {
                    return;
                }
                ArrayList arrayList6 = new ArrayList(arrayList2);
                arrayList2.clear();
                arrayList3.clear();
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList4.get(i5);
                    i5++;
                    utb utbVar = (utb) obj2;
                    ArrayList arrayList7 = arrayList4;
                    dc7 dc7Var2 = new dc7(jfbVar.c, new ifb(jfbVar, jfbVar.d, utbVar));
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList6.size()) {
                            if (mk7.t0(((dc7) arrayList6.get(i6)).l.media, utbVar.media)) {
                                dc7Var = (dc7) arrayList6.get(i6);
                            } else {
                                i6++;
                            }
                        } else {
                            dc7Var = null;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = dc7Var2.l;
                    TLRPC.Message message2 = dc7Var2.k;
                    if (dc7Var == null) {
                        j1 = jfbVar.I;
                        jfbVar.I = j1 + 1;
                    } else {
                        j1 = dc7Var.j1();
                    }
                    message2.id = j1;
                    storyItem2.id = j1;
                    dc7Var2.j = jfbVar;
                    dc7Var2.s0(false);
                    if (arrayList3.isEmpty()) {
                        arrayList3.add(new ArrayList());
                    }
                    ((ArrayList) arrayList3.get(0)).add(Integer.valueOf(dc7Var2.j1()));
                    arrayList2.add(dc7Var2);
                    arrayList4 = arrayList7;
                }
                nm.r(mfbVar);
                nm.h3(mfbVar);
                if (runnable != null) {
                    nm.h3(runnable);
                    return;
                }
                return;
            case 2:
                ifb ifbVar = (ifb) this.b;
                xi7 xi7Var = (xi7) this.d;
                ArrayList arrayList8 = ((jfb) this.c).i;
                for (int i7 = 0; i7 < arrayList8.size(); i7++) {
                    dc7 dc7Var3 = (dc7) arrayList8.get(i7);
                    if (dc7Var3 != null && (storyItem = dc7Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = ifbVar.media;
                        TLRPC.Document document = messageMedia2.document;
                        if (document != null) {
                            TLRPC.Document document2 = messageMedia.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                xi7Var.a((ifb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            xi7Var.a((ifb) storyItem);
                            return;
                        }
                    }
                }
                xi7Var.a(null);
                return;
            case 3:
                uhb uhbVar = (uhb) this.c;
                yp3 yp3Var = (yp3) this.b;
                long[] jArr = (long[]) this.d;
                if (uhbVar.E != null && uhbVar.J != null) {
                    if (DictationAsr.O(yp3Var)) {
                        DictationAsr.h0(jArr);
                        uhbVar.E.p(jArr[0], jArr[1], true);
                        return;
                    } else if (DictationAsr.N(yp3Var)) {
                        uhbVar.B();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                String[] strArr = (String[]) this.c;
                int[][] iArr = (int[][]) this.b;
                p1b p1bVar = (p1b) this.d;
                for (int i8 = 0; i8 < strArr.length; i8++) {
                    String str = strArr[i8];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i8], 0L);
                    }
                }
                nm.h3(p1bVar);
                return;
            case 5:
                AnimatedFileNative.d((String) this.c, ((int[][]) this.b)[0], 0L);
                nm.h3((p1b) this.d);
                return;
            case 6:
                sjb sjbVar = (sjb) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                mk7 mk7Var = (mk7) this.d;
                xjb xjbVar = sjbVar.d0;
                sjbVar.w.setLoading(false);
                if (tLObject3 != null) {
                    int i9 = xjb.W1;
                    ArrayList E0 = xjbVar.E0();
                    for (int i10 = 0; i10 < E0.size(); i10++) {
                        k2d k2dVar = (k2d) E0.get(i10);
                        if (k2dVar != null && (contains = sjbVar.c.contains(Long.valueOf(k2dVar.id))) != k2dVar.close_friend) {
                            k2dVar.close_friend = contains;
                            int i11 = k2dVar.flags2;
                            if (contains) {
                                i = i11 | 4;
                            } else {
                                i = i11 & (-5);
                            }
                            k2dVar.flags2 = i;
                            mk7Var.n4(k2dVar, false, false);
                        }
                    }
                }
                xjbVar.B0();
                if (xjbVar.S1) {
                    xjbVar.C0(new vjb(1, xjbVar.a, (ArrayList) null), new hg8(xjbVar, (byte) 1), false);
                    return;
                }
                xjbVar.B0();
                xjbVar.k1.E(0);
                return;
            case 7:
                ((fib) this.b).O0 = (File) this.d;
                okb okbVar = ((rlb) this.c).h1;
                if (okbVar != null) {
                    okbVar.b.j3.O(false);
                    return;
                }
                return;
            case 8:
                rlb rlbVar = (rlb) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                Runnable runnable2 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), rlbVar.F0.getMatrix(), true);
                        bitmap.recycle();
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                        if (createScaledBitmap != null) {
                            if (createScaledBitmap != createBitmap) {
                                createBitmap.recycle();
                            }
                            Utilities.blurBitmap(createScaledBitmap, 7);
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "cthumb.jpg"));
                            createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            createScaledBitmap.recycle();
                            fileOutputStream.close();
                        }
                    } catch (Throwable unused) {
                    }
                }
                nm.h3(runnable2);
                return;
            case 9:
                lmb lmbVar = ((cmb) this.c).d;
                lmbVar.r0.D(lmbVar.h, ((pfb) this.b).d, (ArrayList) this.d);
                return;
            case 10:
                ((MediaBrowserService.Result) ((b96) this.b).b).sendResult(((zhe) this.c).d((String) this.d));
                return;
            case 11:
                ((jr7) this.c).q((String) this.b, (Bundle) this.d);
                return;
            case 12:
                xle xleVar = (xle) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                xle xleVar2 = (xle) this.d;
                if (tLObject4 instanceof q4d) {
                    q4d q4dVar = (q4d) tLObject4;
                    xleVar.k0 = pg4.t(null, q4dVar.document);
                    ex7.f(xleVar.I).a(xleVar, 145);
                    ex7.f(xleVar.I).a(xleVar, 146);
                    pg4.I(xleVar2.I).a0(q4dVar.document, q4dVar, 1, 1);
                    return;
                }
                xleVar.r();
                return;
            case 13:
                ((yoe) this.c).k0((TLRPC.TL_error) this.d, (hqd) this.b);
                return;
            case 14:
                yoe yoeVar = (yoe) this.c;
                String str2 = (String) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                yoeVar.y = 0;
                String str3 = yoeVar.H;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error2 != null && ("THEME_SLUG_INVALID".equals(tL_error2.text) || "THEME_SLUG_OCCUPIED".equals(tL_error2.text))) {
                        yoeVar.n0(yle.j7, fj6.M0(2131745029, null));
                        return;
                    } else {
                        yoeVar.n0(yle.q6, fj6.a0("SetUrlAvailable", null, 2131745031, str2));
                        return;
                    }
                }
                return;
            case 15:
                xle xleVar3 = (xle) this.b;
                xleVar3.f = !xleVar3.b((File) this.d, xleVar3.c);
                nm.h3(new lne((f) this.c, xleVar3, (byte) 3));
                return;
            case 16:
                dre dreVar = (dre) this.c;
                TLObject tLObject5 = (TLObject) this.b;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList9 = dreVar.d;
                if (tLObject5 instanceof ncd) {
                    arrayList9.clear();
                    arrayList9.addAll(((ncd) tLObject5).timezones);
                    SerializedData serializedData = new SerializedData(tLObject5.getObjectSize());
                    tLObject5.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    ex7.f(dreVar.a).k(221, new Object[0]);
                }
                dreVar.c = true;
                dreVar.b = false;
                return;
            case 17:
                pre preVar = (pre) this.c;
                yv1 yv1Var = (yv1) this.b;
                dc7 dc7Var4 = preVar.K;
                int i12 = ((gvc) this.d).id;
                if (dc7Var4 != null && (message = dc7Var4.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    dc7.E0(message);
                    ?? obj3 = new Object();
                    obj3.a = dc7Var4;
                    obj3.b = -1;
                    obj3.c = -1;
                    obj3.g = true;
                    obj3.d = i12;
                    obj3.f();
                    pv1Var = obj3;
                }
                yv1Var.vc(dc7Var4, pv1Var);
                preVar.b(false);
                return;
            case 18:
                eve eveVar = (eve) this.c;
                ArrayList arrayList10 = eveVar.h;
                arrayList10.clear();
                ArrayList arrayList11 = eveVar.f;
                arrayList11.clear();
                arrayList10.addAll((ArrayList) this.b);
                arrayList11.addAll(((dfd) this.d).chats);
                eveVar.d.f();
                if (eveVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    eveVar.H = ofFloat;
                    ofFloat.addUpdateListener(new jib(eveVar, (byte) 11));
                    eveVar.H.setDuration(100L);
                    eveVar.H.start();
                } else {
                    eveVar.I = 1.0f;
                }
                nm.r(eveVar.M);
                if (eveVar.J.getVisibility() == 0) {
                    eveVar.J.animate().alpha(0.0f).setListener(new bve(eveVar, (byte) 2)).start();
                    return;
                }
                return;
            case 19:
                xxe xxeVar = (xxe) this.c;
                xxeVar.s.e((ArrayList) this.b, xxeVar.a);
                ((Runnable) this.d).run();
                return;
            case 20:
                txe txeVar = (txe) this.c;
                String str4 = (String) this.d;
                TLObject tLObject6 = (TLObject) this.b;
                ArrayList arrayList12 = txeVar.j0;
                if (str4.equals(txeVar.h0)) {
                    int i13 = txeVar.q0;
                    txeVar.v0 = false;
                    txeVar.r0 = false;
                    if (tLObject6 instanceof ifd) {
                        ifd ifdVar = (ifd) tLObject6;
                        for (int i14 = 0; i14 < ifdVar.messages.size(); i14++) {
                            dc7 dc7Var5 = new dc7(xxe.y0(txeVar.z0), ifdVar.messages.get(i14), false, false);
                            dc7Var5.a6(str4, true);
                            arrayList12.add(dc7Var5);
                        }
                        txeVar.N();
                        if (arrayList12.size() < ifdVar.count && !ifdVar.messages.isEmpty()) {
                            z = true;
                        }
                        txeVar.s0 = z;
                    } else {
                        txeVar.s0 = false;
                    }
                    if (txeVar.q0 == 0) {
                        txeVar.t0.e(txeVar.r0, true);
                    }
                    txeVar.u0.b(i13);
                    return;
                }
                return;
            case 21:
                l1f l1fVar = (l1f) this.c;
                cb4 cb4Var = (cb4) this.d;
                sw9 sw9Var = l1fVar.e;
                gj9 g = ((dv5) this.b).g();
                d57 d57Var = l1fVar.d;
                sd3 sd3Var = (sd3) sw9Var.b;
                db4 db4Var = sd3Var.o;
                doh.a(db4Var, g, (String) d57Var.c, (String) d57Var.d);
                hj8 hj8Var = sd3Var.h;
                db4Var.q = cb4Var;
                hj8Var.c2(db4Var.a(), cb4Var);
                return;
            case 22:
                x3f x3fVar = (x3f) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.b;
                storyItem3.detectedLng = "und";
                x3fVar.getMessagesController().S1().k.h(storyItem3.dialogId, storyItem3);
                x3fVar.S.remove((v3f) this.d);
                return;
            case 23:
                x4f x4fVar = (x4f) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject7 = (TLObject) this.b;
                SparseArray sparseArray = x4fVar.f;
                ArrayList arrayList13 = x4fVar.e;
                ArrayList arrayList14 = x4fVar.n;
                SparseArray sparseArray2 = x4fVar.d;
                x4fVar.r = false;
                if (tL_error3 == null && (tLObject7 instanceof sed)) {
                    ArrayList<juc> arrayList15 = ((sed) tLObject7).sets;
                    if (arrayList15.size() < 40) {
                        x4fVar.s = true;
                    }
                    if (!arrayList15.isEmpty()) {
                        if (arrayList14.isEmpty()) {
                            int i15 = x4fVar.x;
                            x4fVar.x = i15 + 1;
                            sparseArray2.put(i15, -1);
                        }
                        arrayList14.addAll(arrayList15);
                        int size3 = arrayList13.size();
                        for (int i16 = 0; i16 < arrayList15.size(); i16++) {
                            juc jucVar = arrayList15.get(i16);
                            if (!jucVar.covers.isEmpty() || jucVar.cover != null) {
                                arrayList13.add(jucVar);
                                sparseArray.put(x4fVar.x, jucVar);
                                int i17 = x4fVar.x;
                                x4fVar.x = i17 + 1;
                                int i18 = size3 + 1;
                                sparseArray2.put(i17, Integer.valueOf(size3));
                                if (!jucVar.covers.isEmpty()) {
                                    i2 = (int) Math.ceil(jucVar.covers.size() / x4fVar.w);
                                    for (int i19 = 0; i19 < jucVar.covers.size(); i19++) {
                                        sparseArray2.put(x4fVar.x + i19, jucVar.covers.get(i19));
                                    }
                                } else {
                                    sparseArray2.put(x4fVar.x, jucVar.cover);
                                    i2 = 1;
                                }
                                int i20 = 0;
                                while (true) {
                                    int i21 = x4fVar.w * i2;
                                    int i22 = x4fVar.x;
                                    if (i20 < i21) {
                                        sparseArray.put(i22 + i20, jucVar);
                                        i20++;
                                    } else {
                                        x4fVar.x = i21 + i22;
                                        size3 = i18;
                                    }
                                }
                            }
                        }
                        x4fVar.f();
                        return;
                    }
                    return;
                }
                x4fVar.s = true;
                return;
            case 24:
                gbf gbfVar = (gbf) this.c;
                ArrayList arrayList16 = (ArrayList) this.b;
                ArrayList arrayList17 = (ArrayList) this.d;
                q5a q5aVar = gbfVar.f;
                if (gbfVar.n) {
                    gbfVar.h = null;
                    gbfVar.d = arrayList16;
                    gbfVar.e = arrayList17;
                    q5aVar.f(arrayList16, null);
                    if (gbfVar.n && !q5aVar.e()) {
                        gbfVar.w.f.e(false, true);
                    }
                    gbfVar.f();
                    return;
                }
                return;
            case 25:
                we6 we6Var = (we6) this.c;
                hla hlaVar = (hla) this.b;
                try {
                    try {
                        hlaVar.n(((yy) this.d).apply(uph.a(we6Var)));
                        return;
                    } catch (Throwable th) {
                        hlaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    hlaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    hlaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    hlaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    hlaVar.m(e);
                    return;
                }
            case 26:
                hla hlaVar2 = (hla) this.c;
                dn6 dn6Var = (dn6) this.b;
                gka gkaVar = (gka) this.d;
                try {
                    if (!(hlaVar2.a instanceof h2)) {
                        dn6Var.run();
                        hlaVar2.l(gkaVar);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    hlaVar2.m(th2);
                    return;
                }
            case 27:
                int[] iArr2 = (int[]) this.c;
                Runnable runnable3 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i23 = iArr2[0] + 1;
                iArr2[0] = i23;
                if (i23 == ((ubf[]) this.b).length) {
                    runnable3.run();
                    return;
                }
                return;
            case 28:
                ((VideoAds) this.c).lambda$show$3((o41) this.b, (trc) this.d);
                return;
            default:
                ((VideoAds) this.c).lambda$show$5((o41) this.b, (boolean[]) this.d);
                return;
        }
    }

    public bfb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
