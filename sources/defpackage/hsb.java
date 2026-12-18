package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Cells.f;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.c;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class hsb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public hsb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        int i;
        gn gnVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        gn gnVar2;
        ow1 ow1Var = null;
        String str = null;
        ow1Var = null;
        ow1Var = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                qtb qtbVar = (qtb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), qtbVar.F0.getMatrix(), true);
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
                cm.f3(runnable);
                return;
            case 1:
                kub kubVar = ((bub) this.b).d;
                kubVar.r0.D(kubVar.h, ((onb) this.c).d, (ArrayList) this.d);
                return;
            case 2:
                ((MediaBrowserService.Result) ((vw6) this.c).b).sendResult(((k2c) this.b).d((String) this.d));
                return;
            case 3:
                ((j2c) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 4:
                i6c i6cVar = (i6c) this.b;
                TLObject tLObject = (TLObject) this.c;
                i6c i6cVar2 = (i6c) this.d;
                if (tLObject instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject;
                    i6cVar.k0 = kj4.s(null, tL_wallPaper.document);
                    v18.f(i6cVar.I).a(i6cVar, 145);
                    v18.f(i6cVar.I).a(i6cVar, 146);
                    kj4.H(i6cVar2.I).Z(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                i6cVar.r();
                return;
            case 5:
                ((o9c) this.b).j0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 6:
                o9c o9cVar = (o9c) this.b;
                String str2 = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                o9cVar.y = 0;
                String str3 = o9cVar.H;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error != null && ("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        o9cVar.m0(j6c.j7, on6.M0(2131745104, null));
                        return;
                    } else {
                        o9cVar.m0(j6c.q6, on6.a0("SetUrlAvailable", null, 2131745106, str2));
                        return;
                    }
                }
                return;
            case 7:
                i6c i6cVar3 = (i6c) this.c;
                i6cVar3.f = !i6cVar3.b((File) this.d, i6cVar3.c);
                cm.f3(new hob((f) this.b, i6cVar3, (byte) 23));
                return;
            case 8:
                rbc rbcVar = (rbc) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = rbcVar.d;
                if (tLObject2 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject2).timezones);
                    SerializedData serializedData = new SerializedData(tLObject2.getObjectSize());
                    tLObject2.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    v18.f(rbcVar.a).k(218, new Object[0]);
                }
                rbcVar.c = true;
                rbcVar.b = false;
                return;
            case 9:
                ecc eccVar = (ecc) this.b;
                zw1 zw1Var = (zw1) this.c;
                ug7 ug7Var = eccVar.K;
                int i2 = ((TLRPC.TodoItem) this.d).id;
                if (ug7Var != null && (message = ug7Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    ug7.B0(message);
                    ?? obj2 = new Object();
                    obj2.a = ug7Var;
                    obj2.b = -1;
                    obj2.c = -1;
                    obj2.g = true;
                    obj2.d = i2;
                    obj2.f();
                    ow1Var = obj2;
                }
                zw1Var.kc(ug7Var, ow1Var);
                eccVar.b(false);
                return;
            case 10:
                ufc ufcVar = (ufc) this.b;
                ArrayList arrayList2 = ufcVar.h;
                arrayList2.clear();
                ArrayList arrayList3 = ufcVar.f;
                arrayList3.clear();
                arrayList2.addAll((ArrayList) this.c);
                arrayList3.addAll(((TLRPC.TL_messages_inactiveChats) this.d).chats);
                ufcVar.d.f();
                if (ufcVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ufcVar.H = ofFloat;
                    ofFloat.addUpdateListener(new grb(ufcVar, (byte) 9));
                    ufcVar.H.setDuration(100L);
                    ufcVar.H.start();
                } else {
                    ufcVar.I = 1.0f;
                }
                cm.r(ufcVar.M);
                if (ufcVar.J.getVisibility() == 0) {
                    ufcVar.J.animate().alpha(0.0f).setListener(new qfc(ufcVar, (byte) 2)).start();
                    return;
                }
                return;
            case 11:
                lic licVar = (lic) this.b;
                licVar.s.d((ArrayList) this.c, licVar.a);
                ((Runnable) this.d).run();
                return;
            case 12:
                hic hicVar = (hic) this.b;
                String str4 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                ArrayList arrayList4 = hicVar.j0;
                if (str4.equals(hicVar.h0)) {
                    int i3 = hicVar.q0;
                    hicVar.v0 = false;
                    hicVar.r0 = false;
                    if (tLObject3 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                        for (int i4 = 0; i4 < messages_messages.messages.size(); i4++) {
                            ug7 ug7Var2 = new ug7(lic.x0(hicVar.z0), messages_messages.messages.get(i4), false, false);
                            ug7Var2.R5(str4, true);
                            arrayList4.add(ug7Var2);
                        }
                        hicVar.N();
                        if (arrayList4.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        hicVar.s0 = z;
                    } else {
                        hicVar.s0 = false;
                    }
                    if (hicVar.q0 == 0) {
                        hicVar.t0.e(hicVar.r0, true);
                    }
                    hicVar.u0.b(i3);
                    return;
                }
                return;
            case 13:
                ylc ylcVar = (ylc) this.b;
                td4 td4Var = (td4) this.d;
                y2a y2aVar = ylcVar.e;
                hp9 g = ((sz5) this.c).g();
                p97 p97Var = ylcVar.d;
                sf3 sf3Var = (sf3) y2aVar.b;
                ud4 ud4Var = sf3Var.o;
                d7f.a(ud4Var, g, (String) p97Var.c, (String) p97Var.d);
                d99 d99Var = sf3Var.h;
                ud4Var.q = td4Var;
                d99Var.G(ud4Var.a(), td4Var);
                return;
            case 14:
                boc bocVar = (boc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                storyItem.detectedLng = "und";
                bocVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                bocVar.N.remove((znc) this.d);
                return;
            case 15:
                dpc dpcVar = (dpc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                SparseArray sparseArray = dpcVar.f;
                ArrayList arrayList5 = dpcVar.e;
                ArrayList arrayList6 = dpcVar.n;
                SparseArray sparseArray2 = dpcVar.d;
                dpcVar.r = false;
                if (tL_error2 == null && (tLObject4 instanceof TLRPC.TL_messages_featuredStickers)) {
                    ArrayList<TLRPC.StickerSetCovered> arrayList7 = ((TLRPC.TL_messages_featuredStickers) tLObject4).sets;
                    if (arrayList7.size() < 40) {
                        dpcVar.s = true;
                    }
                    if (!arrayList7.isEmpty()) {
                        if (arrayList6.isEmpty()) {
                            int i5 = dpcVar.x;
                            dpcVar.x = i5 + 1;
                            sparseArray2.put(i5, -1);
                        }
                        arrayList6.addAll(arrayList7);
                        int size = arrayList5.size();
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList7.get(i6);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList5.add(stickerSetCovered);
                                sparseArray.put(dpcVar.x, stickerSetCovered);
                                int i7 = dpcVar.x;
                                dpcVar.x = i7 + 1;
                                int i8 = size + 1;
                                sparseArray2.put(i7, Integer.valueOf(size));
                                if (!stickerSetCovered.covers.isEmpty()) {
                                    i = (int) Math.ceil(stickerSetCovered.covers.size() / dpcVar.w);
                                    for (int i9 = 0; i9 < stickerSetCovered.covers.size(); i9++) {
                                        sparseArray2.put(dpcVar.x + i9, stickerSetCovered.covers.get(i9));
                                    }
                                } else {
                                    sparseArray2.put(dpcVar.x, stickerSetCovered.cover);
                                    i = 1;
                                }
                                int i10 = 0;
                                while (true) {
                                    int i11 = dpcVar.w * i;
                                    int i12 = dpcVar.x;
                                    if (i10 < i11) {
                                        sparseArray.put(i12 + i10, stickerSetCovered);
                                        i10++;
                                    } else {
                                        dpcVar.x = i11 + i12;
                                        size = i8;
                                    }
                                }
                            }
                        }
                        dpcVar.f();
                        return;
                    }
                    return;
                }
                dpcVar.s = true;
                return;
            case 16:
                TLObject tLObject5 = (TLObject) this.b;
                yuc yucVar = (yuc) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                if (!(tLObject5 instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                    d51 d51Var = yucVar.m;
                    if (tL_error3 != null) {
                        str = tL_error3.text;
                    }
                    bvc.h(d51Var, str);
                    return;
                }
                TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject5;
                bvc.c(yucVar, null, on6.M0(2131750451, null), on6.a0(null, null, 2131750452, "@" + yucVar.d, on6.a0(null, null, 2131749526, c.s(tL_assignUsernameResultWallet.amount, false))), new nic(yucVar, tL_assignUsernameResultWallet, (byte) 21));
                return;
            case 17:
                jvc jvcVar = (jvc) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                ica icaVar = jvcVar.f;
                if (jvcVar.n) {
                    jvcVar.h = null;
                    jvcVar.d = arrayList8;
                    jvcVar.e = arrayList9;
                    icaVar.f(arrayList8, null);
                    if (jvcVar.n && !icaVar.e()) {
                        jvcVar.w.f.e(false, true);
                    }
                    jvcVar.f();
                    return;
                }
                return;
            case 18:
                uj6 uj6Var = (uj6) this.b;
                msa msaVar = (msa) this.c;
                try {
                    try {
                        msaVar.n(((py) this.d).apply(l9f.a(uj6Var)));
                        return;
                    } catch (Throwable th) {
                        msaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    msaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    msaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    msaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    msaVar.m(e);
                    return;
                }
            case 19:
                msa msaVar2 = (msa) this.b;
                ps6 ps6Var = (ps6) this.c;
                lra lraVar = (lra) this.d;
                try {
                    if (!(msaVar2.a instanceof h2)) {
                        ps6Var.run();
                        msaVar2.l(lraVar);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    msaVar2.m(th2);
                    return;
                }
            case 20:
                int[] iArr = (int[]) this.b;
                Runnable runnable2 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i13 = iArr[0] + 1;
                iArr[0] = i13;
                if (i13 == ((yvc[]) this.c).length) {
                    runnable2.run();
                    return;
                }
                return;
            case 21:
                ((VideoAds) this.b).lambda$show$3((w41) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 22:
                ((VideoAds) this.b).lambda$show$5((w41) this.c, (boolean[]) this.d);
                return;
            case 23:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 24:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 25:
                ew4 ew4Var = (ew4) this.c;
                String str5 = ovc.a;
                vc4 vc4Var = ((pc4) ((n0d) ((iga) this.b).c)).a;
                vc4Var.S = ew4Var;
                je3 je3Var = vc4Var.s;
                pk U = je3Var.U();
                je3Var.V(U, 1017, new fe3(U, ew4Var, (be3) this.d, (byte) 23));
                return;
            case 26:
                final jr8 jr8Var = (jr8) this.b;
                Uri uri = (Uri) this.c;
                ug7 ug7Var3 = (ug7) this.d;
                jr8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj3 = kj4.H(intValue).K.get(Utilities.z(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.A(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.A(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.A(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.z(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.v(uri.getQueryParameter("reference"));
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_documentAttributeFilename.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tL_documentAttributeFilename);
                    tL_document.attributes.add(new TLRPC.TL_documentAttributeVideo());
                    if (kj4.H(intValue).U(kj4.s(null, tL_document))) {
                        File A = kj4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, ny6.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        kj4.H(intValue);
                        absolutePath = kj4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    gnVar = new gn(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    jr8Var.b = gnVar;
                } else {
                    gnVar = new gn(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    jr8Var.b = gnVar;
                }
                jr8Var.c = gnVar.d[4];
                float f = jr8Var.h;
                if (f != 0.0f) {
                    jr8Var.e(ug7Var3, f, jr8Var.r);
                    jr8Var.h = 0.0f;
                }
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        jr8 jr8Var2 = jr8Var;
                        switch (b) {
                            case 0:
                                jr8Var2.a = true;
                                jr8Var2.e = null;
                                if (jr8Var2.b != null) {
                                    jr8Var2.s = true;
                                    PhotoViewer photoViewer = jr8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                jr8Var2.a = true;
                                jr8Var2.e = null;
                                if (jr8Var2.b != null) {
                                    jr8Var2.s = true;
                                    PhotoViewer photoViewer2 = jr8Var2.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    if (photoViewer2.x3) {
                                        photoViewer2.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 27:
                final jr8 jr8Var2 = (jr8) this.b;
                a0d a0dVar = (a0d) this.c;
                ug7 ug7Var4 = (ug7) this.d;
                jr8Var2.getClass();
                if (a0dVar.b()) {
                    gnVar2 = new gn(new File(a0dVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    jr8Var2.b = gnVar2;
                } else {
                    int i14 = ztc.w0;
                    try {
                        i14 = Utilities.z(a0dVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                    }
                    int i15 = i14;
                    try {
                        obj = kj4.H(i15).K.get(Utilities.z(a0dVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        pj4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = a0dVar.g;
                    if (kj4.H(i15).U(kj4.s(null, document))) {
                        File A2 = kj4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, ny6.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        kj4.H(i15);
                        absolutePath2 = kj4.L(document, null, false, true).getAbsolutePath();
                    }
                    gnVar2 = new gn(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i15, true);
                    jr8Var2.b = gnVar2;
                }
                jr8Var2.c = gnVar2.d[4];
                float f2 = jr8Var2.h;
                if (f2 != 0.0f) {
                    jr8Var2.e(ug7Var4, f2, jr8Var2.r);
                    jr8Var2.h = 0.0f;
                }
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        jr8 jr8Var22 = jr8Var2;
                        switch (b) {
                            case 0:
                                jr8Var22.a = true;
                                jr8Var22.e = null;
                                if (jr8Var22.b != null) {
                                    jr8Var22.s = true;
                                    PhotoViewer photoViewer = jr8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                jr8Var22.a = true;
                                jr8Var22.e = null;
                                if (jr8Var22.b != null) {
                                    jr8Var22.s = true;
                                    PhotoViewer photoViewer2 = jr8Var22.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    if (photoViewer2.x3) {
                                        photoViewer2.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 28:
                b4d b4dVar = (b4d) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                noc nocVar = b4dVar.f;
                int i16 = b4dVar.b;
                b4d.g = System.currentTimeMillis();
                if (tLObject6 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject6;
                    ep7.s1(i16).k4(tL_stories_storyViews.users, false);
                    if (!b4dVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        b4dVar.d = 0;
                        b4dVar.e = false;
                        return;
                    }
                    v18.f(i16).k(330, new Object[0]);
                }
                b4dVar.d = 0;
                if (b4dVar.e) {
                    cm.r(nocVar);
                    cm.g3(nocVar, 10000L);
                    return;
                }
                return;
            default:
                VoIPDebugToSend.c((VoIPDebugToSend) this.b, (File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
        }
    }
}
