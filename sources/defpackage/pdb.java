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
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class pdb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pdb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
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
        r6 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                odb odbVar = (odb) this.c;
                sh7 sh7Var = (sh7) this.d;
                ArrayList arrayList = ((qdb) this.b).i;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    xa7 xa7Var = (xa7) arrayList.get(i3);
                    if (xa7Var != null && (storyItem = xa7Var.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = odbVar.media;
                        TLRPC.Document document = messageMedia2.document;
                        if (document != null) {
                            TLRPC.Document document2 = messageMedia.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                sh7Var.a((odb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            sh7Var.a((odb) storyItem);
                            return;
                        }
                    }
                }
                sh7Var.a(null);
                return;
            case 1:
                zfb zfbVar = (zfb) this.b;
                xp3 xp3Var = (xp3) this.c;
                long[] jArr = (long[]) this.d;
                if (zfbVar.E != null && zfbVar.J != null) {
                    if (DictationAsr.O(xp3Var)) {
                        DictationAsr.h0(jArr);
                        zfbVar.E.o(jArr[0], jArr[1], true);
                        return;
                    } else if (DictationAsr.N(xp3Var)) {
                        zfbVar.v();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                k0b k0bVar = (k0b) this.d;
                for (int i4 = 0; i4 < strArr.length; i4++) {
                    String str = strArr[i4];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i4], 0L);
                    }
                }
                nm.h3(k0bVar);
                return;
            case 3:
                AnimatedFileNative.d((String) this.b, ((int[][]) this.c)[0], 0L);
                nm.h3((k0b) this.d);
                return;
            case 4:
                xhb xhbVar = (xhb) this.b;
                TLObject tLObject = (TLObject) this.c;
                gj7 gj7Var = (gj7) this.d;
                cib cibVar = xhbVar.d0;
                xhbVar.w.setLoading(false);
                if (tLObject != null) {
                    int i5 = cib.W1;
                    ArrayList E0 = cibVar.E0();
                    for (int i6 = 0; i6 < E0.size(); i6++) {
                        qzc qzcVar = (qzc) E0.get(i6);
                        if (qzcVar != null && (contains = xhbVar.c.contains(Long.valueOf(qzcVar.id))) != qzcVar.close_friend) {
                            qzcVar.close_friend = contains;
                            int i7 = qzcVar.flags2;
                            if (contains) {
                                i = i7 | 4;
                            } else {
                                i = i7 & (-5);
                            }
                            qzcVar.flags2 = i;
                            gj7Var.p4(qzcVar, false, false);
                        }
                    }
                }
                cibVar.B0();
                if (cibVar.S1) {
                    cibVar.C0(new aib(1, cibVar.a, (ArrayList) null), new pe8(cibVar, (byte) 1), false);
                    return;
                }
                cibVar.B0();
                cibVar.k1.E(0);
                return;
            case 5:
                ((kgb) this.c).O0 = (File) this.d;
                tib tibVar = ((xjb) this.b).h1;
                if (tibVar != null) {
                    tibVar.b.j3.O(false);
                    return;
                }
                return;
            case 6:
                xjb xjbVar = (xjb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), xjbVar.F0.getMatrix(), true);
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
                nm.h3(runnable);
                return;
            case 7:
                qkb qkbVar = ((hkb) this.b).d;
                qkbVar.r0.D(qkbVar.h, ((wdb) this.c).d, (ArrayList) this.d);
                return;
            case 8:
                ((MediaBrowserService.Result) ((vl6) this.c).b).sendResult(((dfe) this.b).d((String) this.d));
                return;
            case 9:
                ((eq7) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 10:
                zie zieVar = (zie) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                zie zieVar2 = (zie) this.d;
                if (tLObject2 instanceof w1d) {
                    w1d w1dVar = (w1d) tLObject2;
                    zieVar.k0 = og4.t(null, w1dVar.document);
                    yv7.f(zieVar.I).a(zieVar, 145);
                    yv7.f(zieVar.I).a(zieVar, 146);
                    og4.I(zieVar2.I).a0(w1dVar.document, w1dVar, 1, 1);
                    return;
                }
                zieVar.r();
                return;
            case 11:
                ((zle) this.b).k0((TLRPC.TL_error) this.c, (mnd) this.d);
                return;
            case 12:
                zle zleVar = (zle) this.b;
                String str2 = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                zleVar.y = 0;
                String str3 = zleVar.H;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error != null && ("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        zleVar.n0(aje.j7, ki6.M0(2131745062, null));
                        return;
                    } else {
                        zleVar.n0(aje.q6, ki6.a0("SetUrlAvailable", null, 2131745064, str2));
                        return;
                    }
                }
                return;
            case 13:
                zie zieVar3 = (zie) this.c;
                zieVar3.f = !zieVar3.b((File) this.d, zieVar3.c);
                nm.h3(new oeb((f) this.b, zieVar3, (byte) 28));
                return;
            case 14:
                coe coeVar = (coe) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList2 = coeVar.d;
                if (tLObject3 instanceof t9d) {
                    arrayList2.clear();
                    arrayList2.addAll(((t9d) tLObject3).timezones);
                    SerializedData serializedData = new SerializedData(tLObject3.getObjectSize());
                    tLObject3.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    yv7.f(coeVar.a).k(221, new Object[0]);
                }
                coeVar.c = true;
                coeVar.b = false;
                return;
            case 15:
                ooe ooeVar = (ooe) this.b;
                yv1 yv1Var = (yv1) this.c;
                xa7 xa7Var2 = ooeVar.K;
                int i8 = ((nsc) this.d).id;
                if (xa7Var2 != null && (message = xa7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    xa7.E0(message);
                    ?? obj = new Object();
                    obj.a = xa7Var2;
                    obj.b = -1;
                    obj.c = -1;
                    obj.g = true;
                    obj.d = i8;
                    obj.f();
                    pv1Var = obj;
                }
                yv1Var.tc(xa7Var2, pv1Var);
                ooeVar.b(false);
                return;
            case 16:
                dse dseVar = (dse) this.b;
                ArrayList arrayList3 = dseVar.h;
                arrayList3.clear();
                ArrayList arrayList4 = dseVar.f;
                arrayList4.clear();
                arrayList3.addAll((ArrayList) this.c);
                arrayList4.addAll(((jcd) this.d).chats);
                dseVar.d.f();
                if (dseVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dseVar.H = ofFloat;
                    ofFloat.addUpdateListener(new ogb(dseVar, (byte) 11));
                    dseVar.H.setDuration(100L);
                    dseVar.H.start();
                } else {
                    dseVar.I = 1.0f;
                }
                nm.r(dseVar.M);
                if (dseVar.J.getVisibility() == 0) {
                    dseVar.J.animate().alpha(0.0f).setListener(new ase(dseVar, (byte) 2)).start();
                    return;
                }
                return;
            case 17:
                uue uueVar = (uue) this.b;
                uueVar.s.e((ArrayList) this.c, uueVar.a);
                ((Runnable) this.d).run();
                return;
            case 18:
                que queVar = (que) this.b;
                String str4 = (String) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ArrayList arrayList5 = queVar.j0;
                if (str4.equals(queVar.h0)) {
                    int i9 = queVar.q0;
                    queVar.v0 = false;
                    queVar.r0 = false;
                    if (tLObject4 instanceof pcd) {
                        pcd pcdVar = (pcd) tLObject4;
                        for (int i10 = 0; i10 < pcdVar.messages.size(); i10++) {
                            xa7 xa7Var3 = new xa7(uue.y0(queVar.z0), pcdVar.messages.get(i10), false, false);
                            xa7Var3.Z5(str4, true);
                            arrayList5.add(xa7Var3);
                        }
                        queVar.N();
                        if (arrayList5.size() < pcdVar.count && !pcdVar.messages.isEmpty()) {
                            z = true;
                        }
                        queVar.s0 = z;
                    } else {
                        queVar.s0 = false;
                    }
                    if (queVar.q0 == 0) {
                        queVar.t0.e(queVar.r0, true);
                    }
                    queVar.u0.b(i9);
                    return;
                }
                return;
            case 19:
                iye iyeVar = (iye) this.b;
                bb4 bb4Var = (bb4) this.d;
                yu9 yu9Var = iyeVar.e;
                oh9 g = ((bv5) this.c).g();
                w37 w37Var = iyeVar.d;
                rd3 rd3Var = (rd3) yu9Var.b;
                cb4 cb4Var = rd3Var.o;
                kkh.a(cb4Var, g, (String) w37Var.c, (String) w37Var.d);
                ph8 ph8Var = rd3Var.h;
                cb4Var.q = bb4Var;
                ph8Var.c2(cb4Var.a(), bb4Var);
                return;
            case 20:
                i0f i0fVar = (i0f) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                storyItem2.detectedLng = "und";
                i0fVar.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                i0fVar.O.remove((g0f) this.d);
                return;
            case 21:
                f1f f1fVar = (f1f) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                SparseArray sparseArray = f1fVar.f;
                ArrayList arrayList6 = f1fVar.e;
                ArrayList arrayList7 = f1fVar.n;
                SparseArray sparseArray2 = f1fVar.d;
                f1fVar.r = false;
                if (tL_error2 == null && (tLObject5 instanceof ybd)) {
                    ArrayList<rrc> arrayList8 = ((ybd) tLObject5).sets;
                    if (arrayList8.size() < 40) {
                        f1fVar.s = true;
                    }
                    if (!arrayList8.isEmpty()) {
                        if (arrayList7.isEmpty()) {
                            int i11 = f1fVar.x;
                            f1fVar.x = i11 + 1;
                            sparseArray2.put(i11, -1);
                        }
                        arrayList7.addAll(arrayList8);
                        int size = arrayList6.size();
                        for (int i12 = 0; i12 < arrayList8.size(); i12++) {
                            rrc rrcVar = arrayList8.get(i12);
                            if (!rrcVar.covers.isEmpty() || rrcVar.cover != null) {
                                arrayList6.add(rrcVar);
                                sparseArray.put(f1fVar.x, rrcVar);
                                int i13 = f1fVar.x;
                                f1fVar.x = i13 + 1;
                                int i14 = size + 1;
                                sparseArray2.put(i13, Integer.valueOf(size));
                                if (!rrcVar.covers.isEmpty()) {
                                    i2 = (int) Math.ceil(rrcVar.covers.size() / f1fVar.w);
                                    for (int i15 = 0; i15 < rrcVar.covers.size(); i15++) {
                                        sparseArray2.put(f1fVar.x + i15, rrcVar.covers.get(i15));
                                    }
                                } else {
                                    sparseArray2.put(f1fVar.x, rrcVar.cover);
                                    i2 = 1;
                                }
                                int i16 = 0;
                                while (true) {
                                    int i17 = f1fVar.w * i2;
                                    int i18 = f1fVar.x;
                                    if (i16 < i17) {
                                        sparseArray.put(i18 + i16, rrcVar);
                                        i16++;
                                    } else {
                                        f1fVar.x = i17 + i18;
                                        size = i14;
                                    }
                                }
                            }
                        }
                        f1fVar.f();
                        return;
                    }
                    return;
                }
                f1fVar.s = true;
                return;
            case 22:
                o7f o7fVar = (o7f) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                v3a v3aVar = o7fVar.f;
                if (o7fVar.n) {
                    o7fVar.h = null;
                    o7fVar.d = arrayList9;
                    o7fVar.e = arrayList10;
                    v3aVar.f(arrayList9, null);
                    if (o7fVar.n && !v3aVar.e()) {
                        o7fVar.w.f.e(false, true);
                    }
                    o7fVar.f();
                    return;
                }
                return;
            case 23:
                se6 se6Var = (se6) this.b;
                mja mjaVar = (mja) this.c;
                try {
                    try {
                        mjaVar.n(((yy) this.d).apply(bmh.a(se6Var)));
                        return;
                    } catch (Throwable th) {
                        mjaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    mjaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    mjaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    mjaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    ExecutionException executionException = e3;
                    Throwable cause = executionException.getCause();
                    ExecutionException executionException2 = executionException;
                    if (cause != null) {
                        executionException2 = cause;
                    }
                    mjaVar.m(executionException2);
                    return;
                }
            case 24:
                mja mjaVar2 = (mja) this.b;
                vm6 vm6Var = (vm6) this.c;
                mia miaVar = (mia) this.d;
                try {
                    if (!(mjaVar2.a instanceof h2)) {
                        vm6Var.run();
                        mjaVar2.l(miaVar);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    mjaVar2.m(th2);
                    return;
                }
            case 25:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i19 = iArr2[0] + 1;
                iArr2[0] = i19;
                if (i19 == ((d8f[]) this.c).length) {
                    runnable2.run();
                    return;
                }
                return;
            case 26:
                ((VideoAds) this.b).lambda$show$3((n41) this.c, (bpc) this.d);
                return;
            case 27:
                ((VideoAds) this.b).lambda$show$5((n41) this.c, (boolean[]) this.d);
                return;
            case 28:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            default:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
        }
    }
}
