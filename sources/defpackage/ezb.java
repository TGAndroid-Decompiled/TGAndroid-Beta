package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class ezb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ezb(hzb hzbVar, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = hzbVar;
        this.d = str;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        TLRPC.Message message;
        int i;
        en enVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        en enVar2;
        boolean z;
        EGLContext eglCreateContext;
        int i2 = 2;
        wv1 wv1Var = null;
        EGLContext eGLContext = null;
        wv1Var = null;
        wv1Var = null;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ((hzb) this.b).d0((TLRPC.TL_error) this.c, (TL_account.updateTheme) this.d);
                return;
            case 1:
                hzb hzbVar = (hzb) this.b;
                String str = (String) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                hzbVar.y = 0;
                String str2 = hzbVar.E;
                if (str2 != null && str2.equals(str)) {
                    if (tL_error != null && ("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        hzbVar.g0(jwb.p7, jh6.M0(2131745156, null));
                        return;
                    } else {
                        hzbVar.g0(jwb.w6, jh6.a0("SetUrlAvailable", null, 2131745158, str));
                        return;
                    }
                }
                return;
            case 2:
                iwb iwbVar = (iwb) this.c;
                iwbVar.f = !iwbVar.b((File) this.d, iwbVar.c);
                am.f3(new nqb((f) this.b, iwbVar, (byte) 7));
                return;
            case 3:
                f1c f1cVar = (f1c) this.b;
                TLObject tLObject = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList = f1cVar.d;
                if (tLObject instanceof TLRPC.TL_help_timezonesList) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_help_timezonesList) tLObject).timezones);
                    SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
                    tLObject.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    ru7.f(f1cVar.a).k(218, new Object[0]);
                }
                f1cVar.c = true;
                f1cVar.b = false;
                return;
            case 4:
                t1c t1cVar = (t1c) this.b;
                hw1 hw1Var = (hw1) this.c;
                ca7 ca7Var = t1cVar.H;
                int i3 = ((TLRPC.TodoItem) this.d).id;
                if (ca7Var != null && (message = ca7Var.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    ca7.B0(message);
                    ?? obj2 = new Object();
                    obj2.a = ca7Var;
                    obj2.b = -1;
                    obj2.c = -1;
                    obj2.g = true;
                    obj2.d = i3;
                    obj2.f();
                    wv1Var = obj2;
                }
                hw1Var.gc(ca7Var, wv1Var);
                t1cVar.b(false);
                return;
            case 5:
                j5c j5cVar = (j5c) this.b;
                ArrayList arrayList2 = j5cVar.h;
                arrayList2.clear();
                ArrayList arrayList3 = j5cVar.f;
                arrayList3.clear();
                arrayList2.addAll((ArrayList) this.c);
                arrayList3.addAll(((TLRPC.TL_messages_inactiveChats) this.d).chats);
                j5cVar.d.f();
                if (j5cVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    j5cVar.E = ofFloat;
                    ofFloat.addUpdateListener(new pmb(j5cVar, (byte) 6));
                    j5cVar.E.setDuration(100L);
                    j5cVar.E.start();
                } else {
                    j5cVar.F = 1.0f;
                }
                am.r(j5cVar.J);
                if (j5cVar.G.getVisibility() == 0) {
                    j5cVar.G.animate().alpha(0.0f).setListener(new f5c(j5cVar, (byte) 2)).start();
                    return;
                }
                return;
            case 6:
                z7c z7cVar = (z7c) this.b;
                z7cVar.s.d((ArrayList) this.c, z7cVar.a);
                ((Runnable) this.d).run();
                return;
            case 7:
                v7c v7cVar = (v7c) this.b;
                String str3 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                ArrayList arrayList4 = v7cVar.g0;
                if (str3.equals(v7cVar.e0)) {
                    int i4 = v7cVar.n0;
                    v7cVar.s0 = false;
                    v7cVar.o0 = false;
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        for (int i5 = 0; i5 < messages_messages.messages.size(); i5++) {
                            ca7 ca7Var2 = new ca7(z7c.r0(v7cVar.w0), messages_messages.messages.get(i5), false, false);
                            ca7Var2.M5(str3, true);
                            arrayList4.add(ca7Var2);
                        }
                        v7cVar.M();
                        if (arrayList4.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z2 = true;
                        }
                        v7cVar.p0 = z2;
                    } else {
                        v7cVar.p0 = false;
                    }
                    if (v7cVar.n0 == 0) {
                        v7cVar.q0.e(v7cVar.o0, true);
                    }
                    v7cVar.r0.b(i4);
                    return;
                }
                return;
            case 8:
                hdc hdcVar = (hdc) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                storyItem.detectedLng = "und";
                hdcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                hdcVar.K.remove((fdc) this.d);
                return;
            case 9:
                jec jecVar = (jec) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                SparseArray sparseArray = jecVar.f;
                ArrayList arrayList5 = jecVar.e;
                ArrayList arrayList6 = jecVar.n;
                SparseArray sparseArray2 = jecVar.d;
                jecVar.r = false;
                if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_messages_featuredStickers)) {
                    ArrayList<TLRPC.StickerSetCovered> arrayList7 = ((TLRPC.TL_messages_featuredStickers) tLObject3).sets;
                    if (arrayList7.size() < 40) {
                        jecVar.s = true;
                    }
                    if (!arrayList7.isEmpty()) {
                        if (arrayList6.isEmpty()) {
                            int i6 = jecVar.x;
                            jecVar.x = i6 + 1;
                            sparseArray2.put(i6, -1);
                        }
                        arrayList6.addAll(arrayList7);
                        int size = arrayList5.size();
                        for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList7.get(i7);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList5.add(stickerSetCovered);
                                sparseArray.put(jecVar.x, stickerSetCovered);
                                int i8 = jecVar.x;
                                jecVar.x = i8 + 1;
                                int i9 = size + 1;
                                sparseArray2.put(i8, Integer.valueOf(size));
                                if (!stickerSetCovered.covers.isEmpty()) {
                                    i = (int) Math.ceil(stickerSetCovered.covers.size() / jecVar.w);
                                    for (int i10 = 0; i10 < stickerSetCovered.covers.size(); i10++) {
                                        sparseArray2.put(jecVar.x + i10, stickerSetCovered.covers.get(i10));
                                    }
                                } else {
                                    sparseArray2.put(jecVar.x, stickerSetCovered.cover);
                                    i = 1;
                                }
                                int i11 = 0;
                                while (true) {
                                    int i12 = jecVar.w * i;
                                    int i13 = jecVar.x;
                                    if (i11 < i12) {
                                        sparseArray.put(i13 + i11, stickerSetCovered);
                                        i11++;
                                    } else {
                                        jecVar.x = i12 + i13;
                                        size = i9;
                                    }
                                }
                            }
                        }
                        jecVar.f();
                        return;
                    }
                    return;
                }
                jecVar.s = true;
                return;
            case 10:
                ikc ikcVar = (ikc) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                g3a g3aVar = ikcVar.f;
                if (ikcVar.n) {
                    ikcVar.h = null;
                    ikcVar.d = arrayList8;
                    ikcVar.e = arrayList9;
                    g3aVar.f(arrayList8, null);
                    if (ikcVar.n && !g3aVar.e()) {
                        ikcVar.w.f.e(false, true);
                    }
                    ikcVar.f();
                    return;
                }
                return;
            case 11:
                pd6 pd6Var = (pd6) this.b;
                zia ziaVar = (zia) this.c;
                try {
                    try {
                        ziaVar.n(((jy) this.d).apply(jwe.a(pd6Var)));
                        return;
                    } catch (Throwable th) {
                        ziaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    ziaVar.m(e);
                    return;
                } catch (CancellationException unused) {
                    ziaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    ziaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    ziaVar.m(e);
                    return;
                }
            case 12:
                zia ziaVar2 = (zia) this.b;
                jn6 jn6Var = (jn6) this.c;
                yha yhaVar = (yha) this.d;
                try {
                    if (!(ziaVar2.a instanceof i2)) {
                        jn6Var.run();
                        ziaVar2.l(yhaVar);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    ziaVar2.m(th2);
                    return;
                }
            case 13:
                int[] iArr = (int[]) this.b;
                Runnable runnable = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i14 = iArr[0] + 1;
                iArr[0] = i14;
                if (i14 == ((xkc[]) this.c).length) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$3((e41) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
            case 15:
                ((VideoAds) this.b).lambda$show$5((e41) this.c, (boolean[]) this.d);
                return;
            case 16:
                VideoFileRenderer.d((VideoFileRenderer) this.b, (VideoFrame.I420Buffer) this.c, (VideoFrame) this.d);
                return;
            case 17:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 18:
                sr4 sr4Var = (sr4) this.c;
                String str4 = nkc.a;
                a94 a94Var = ((v84) ((eoc) ((qec) this.b).c)).a;
                a94Var.S = sr4Var;
                lc3 lc3Var = a94Var.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1017, new hc3(U, sr4Var, (dc3) this.d, (byte) 19));
                return;
            case 19:
                final nj8 nj8Var = (nj8) this.b;
                Uri uri = (Uri) this.c;
                ca7 ca7Var3 = (ca7) this.d;
                nj8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj3 = gf4.H(intValue).H.get(Utilities.z(uri.getQueryParameter("rid")));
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
                    if (gf4.H(intValue).U(gf4.s(null, tL_document))) {
                        File A = gf4.A(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(A, xz6.p(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        gf4.H(intValue);
                        absolutePath = gf4.L(tL_document, null, false, true).getAbsolutePath();
                    }
                    enVar = new en(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    nj8Var.b = enVar;
                } else {
                    enVar = new en(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    nj8Var.b = enVar;
                }
                nj8Var.c = enVar.d[4];
                float f = nj8Var.h;
                if (f != 0.0f) {
                    nj8Var.e(ca7Var3, f, nj8Var.r);
                    nj8Var.h = 0.0f;
                }
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        nj8 nj8Var2 = nj8Var;
                        switch (b) {
                            case 0:
                                nj8Var2.a = true;
                                nj8Var2.e = null;
                                if (nj8Var2.b != null) {
                                    nj8Var2.s = true;
                                    PhotoViewer photoViewer = nj8Var2.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                nj8Var2.a = true;
                                nj8Var2.e = null;
                                if (nj8Var2.b != null) {
                                    nj8Var2.s = true;
                                    PhotoViewer photoViewer2 = nj8Var2.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    if (photoViewer2.u3) {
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
            case 20:
                final nj8 nj8Var2 = (nj8) this.b;
                snc sncVar = (snc) this.c;
                ca7 ca7Var4 = (ca7) this.d;
                nj8Var2.getClass();
                if (sncVar.b()) {
                    enVar2 = new en(new File(sncVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    nj8Var2.b = enVar2;
                } else {
                    int i15 = djc.t0;
                    try {
                        i15 = Utilities.z(sncVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e4) {
                        lf4.g(e4, true);
                    }
                    int i16 = i15;
                    try {
                        obj = gf4.H(i16).H.get(Utilities.z(sncVar.d.getQueryParameter("rid")));
                    } catch (Exception e5) {
                        lf4.g(e5, true);
                        obj = null;
                    }
                    TLRPC.Document document = sncVar.g;
                    if (gf4.H(i16).U(gf4.s(null, document))) {
                        File A2 = gf4.A(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(A2, xz6.p(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        gf4.H(i16);
                        absolutePath2 = gf4.L(document, null, false, true).getAbsolutePath();
                    }
                    en enVar3 = new en(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i16, true);
                    nj8Var2.b = enVar3;
                    enVar2 = enVar3;
                }
                nj8Var2.c = enVar2.d[4];
                float f2 = nj8Var2.h;
                if (f2 != 0.0f) {
                    nj8Var2.e(ca7Var4, f2, nj8Var2.r);
                    nj8Var2.h = 0.0f;
                }
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        nj8 nj8Var22 = nj8Var2;
                        switch (b) {
                            case 0:
                                nj8Var22.a = true;
                                nj8Var22.e = null;
                                if (nj8Var22.b != null) {
                                    nj8Var22.s = true;
                                    PhotoViewer photoViewer = nj8Var22.N.a;
                                    Drawable[] drawableArr = PhotoViewer.f9;
                                    if (photoViewer.u3) {
                                        photoViewer.l2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                nj8Var22.a = true;
                                nj8Var22.e = null;
                                if (nj8Var22.b != null) {
                                    nj8Var22.s = true;
                                    PhotoViewer photoViewer2 = nj8Var22.N.a;
                                    Drawable[] drawableArr2 = PhotoViewer.f9;
                                    if (photoViewer2.u3) {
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
            case 21:
                orc orcVar = (orc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = (TL_stories.TL_stories_getStoriesViews) this.d;
                jnc jncVar = orcVar.f;
                int i17 = orcVar.b;
                orc.g = System.currentTimeMillis();
                if (tLObject4 != null) {
                    TL_stories.TL_stories_storyViews tL_stories_storyViews = (TL_stories.TL_stories_storyViews) tLObject4;
                    li7.s1(i17).k4(tL_stories_storyViews.users, false);
                    if (!orcVar.d(tL_stories_getStoriesViews.id, tL_stories_storyViews)) {
                        orcVar.d = 0;
                        orcVar.e = false;
                        return;
                    }
                    ru7.f(i17).k(330, new Object[0]);
                }
                orcVar.d = 0;
                if (orcVar.e) {
                    am.r(jncVar);
                    am.g3(jncVar, 10000L);
                    return;
                }
                return;
            case 22:
                VoIPDebugToSend.c((VoIPDebugToSend) this.b, (File) this.c, (TL_phone.saveCallDebug) this.d);
                return;
            case 23:
                kvb kvbVar = (kvb) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr2 = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                if (context != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb3.append(z);
                kvbVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    ih6.i("Only an EGL 1.4 context can be shared");
                    return;
                }
                if (context != null) {
                    eGLContext = ((EglBase14.Context) context).getRawContext();
                }
                ?? obj4 = new Object();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                obj4.d = eGLSurface;
                obj4.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                    int[] iArr3 = new int[2];
                    if (EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1)) {
                        obj4.c = eglGetDisplay;
                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                        int[] iArr4 = new int[1];
                        if (EGL14.eglChooseConfig(eglGetDisplay, iArr2, 0, eGLConfigArr, 0, 1, iArr4, 0)) {
                            if (iArr4[0] > 0) {
                                EGLConfig eGLConfig = eGLConfigArr[0];
                                if (eGLConfig != null) {
                                    obj4.b = eGLConfig;
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 < iArr2.length - 1) {
                                            if (iArr2[i18] == 12352) {
                                                int i19 = iArr2[i18 + 1];
                                                if (i19 != 4) {
                                                    if (i19 == 64) {
                                                        i2 = 3;
                                                    }
                                                }
                                            } else {
                                                i18++;
                                            }
                                        }
                                    }
                                    i2 = 1;
                                    Logging.d("VoIPEglBase", "Using OpenGL ES version " + i2);
                                    EGLDisplay eGLDisplay = obj4.c;
                                    EGLConfig eGLConfig2 = obj4.b;
                                    if (eGLContext != null && eGLContext == EGL14.EGL_NO_CONTEXT) {
                                        ul4.i("Invalid sharedContext");
                                        return;
                                    }
                                    int[] iArr5 = {12440, i2, 12344};
                                    if (eGLContext == null) {
                                        eGLContext = EGL14.EGL_NO_CONTEXT;
                                    }
                                    synchronized (EglBase.lock) {
                                        eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, eGLContext, iArr5, 0);
                                    }
                                    if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                        obj4.a = eglCreateContext;
                                        kvbVar.r = obj4;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                ul4.i("eglChooseConfig returned null");
                                return;
                            }
                            ul4.i("Unable to find any matching EGL config");
                            return;
                        }
                        throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                    }
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
            case 24:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 25:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((te2) this.c, (NativeInstance) this.d);
                return;
            case 26:
                ((p0b) this.b).run();
                ((uz5) this.c).N((uz5) this.d);
                return;
            case 27:
                skc skcVar = (skc) this.b;
                yq7[] yq7VarArr = (yq7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (skcVar == null) {
                    yq7 yq7Var = yq7VarArr[0];
                    if (yq7Var != null) {
                        yq7Var.dismiss();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(hw1.ha(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                yq7[] yq7VarArr2 = (yq7[]) this.b;
                yq7VarArr2[0].setOnDismissListener(new ag((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                yq7VarArr2[0].dismiss();
                return;
            default:
                skc skcVar2 = (skc) this.b;
                yq7[] yq7VarArr3 = (yq7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (skcVar2 == null) {
                    yq7 yq7Var2 = yq7VarArr3[0];
                    if (yq7Var2 != null) {
                        yq7Var2.dismiss();
                    }
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        S2.presentFragment(hw1.ha(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ezb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
