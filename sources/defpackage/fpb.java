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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateTheme;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Wallet.c;
public final class fpb implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fpb(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        fi7 fi7Var;
        int i1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        boolean contains;
        int i;
        TLRPC.Message message;
        int i2;
        nx1 nx1Var = null;
        String str = null;
        nx1Var = null;
        nx1Var = null;
        r9 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                gpb gpbVar = (gpb) this.b;
                TLObject tLObject = (TLObject) this.c;
                Runnable runnable = (Runnable) this.d;
                jpb jpbVar = gpbVar.q;
                ArrayList arrayList = gpbVar.G;
                ArrayList arrayList2 = gpbVar.i;
                ArrayList arrayList3 = gpbVar.H;
                gpbVar.F = 0;
                gpbVar.C = false;
                gpbVar.D = true;
                gpbVar.r = true;
                ArrayList arrayList4 = new ArrayList();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList5 = ((Vector) tLObject).objects;
                    int size = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList5.get(i3);
                        i3++;
                        arrayList4.add((TL_bots.botPreviewMedia) obj);
                    }
                } else if (tLObject instanceof TL_bots.previewInfo) {
                    TL_bots.previewInfo previewinfo = (TL_bots.previewInfo) tLObject;
                    arrayList.clear();
                    arrayList.addAll(previewinfo.lang_codes);
                    arrayList4.addAll(previewinfo.media);
                } else {
                    return;
                }
                ArrayList arrayList6 = new ArrayList(arrayList2);
                arrayList2.clear();
                arrayList3.clear();
                int size2 = arrayList4.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    TL_bots.botPreviewMedia botpreviewmedia = (TL_bots.botPreviewMedia) obj2;
                    ArrayList arrayList7 = arrayList4;
                    fi7 fi7Var2 = new fi7(gpbVar.c, new epb(gpbVar, gpbVar.d, botpreviewmedia));
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList6.size()) {
                            if (pq7.s0(((fi7) arrayList6.get(i5)).l.media, botpreviewmedia.media)) {
                                fi7Var = (fi7) arrayList6.get(i5);
                            } else {
                                i5++;
                            }
                        } else {
                            fi7Var = null;
                        }
                    }
                    TL_stories.StoryItem storyItem2 = fi7Var2.l;
                    TLRPC.Message message2 = fi7Var2.k;
                    if (fi7Var == null) {
                        i1 = gpbVar.I;
                        gpbVar.I = i1 + 1;
                    } else {
                        i1 = fi7Var.i1();
                    }
                    message2.id = i1;
                    storyItem2.id = i1;
                    fi7Var2.j = gpbVar;
                    fi7Var2.s0(false);
                    if (arrayList3.isEmpty()) {
                        arrayList3.add(new ArrayList());
                    }
                    ((ArrayList) arrayList3.get(0)).add(Integer.valueOf(fi7Var2.i1()));
                    arrayList2.add(fi7Var2);
                    arrayList4 = arrayList7;
                }
                cn.r(jpbVar);
                cn.g3(jpbVar);
                if (runnable != null) {
                    cn.g3(runnable);
                    return;
                }
                return;
            case 1:
                epb epbVar = (epb) this.c;
                se seVar = (se) this.d;
                ArrayList arrayList8 = ((gpb) this.b).i;
                for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                    fi7 fi7Var3 = (fi7) arrayList8.get(i6);
                    if (fi7Var3 != null && (storyItem = fi7Var3.l) != null && (messageMedia = storyItem.media) != null) {
                        TLRPC.MessageMedia messageMedia2 = epbVar.media;
                        TLRPC.Document document = messageMedia2.document;
                        if (document != null) {
                            TLRPC.Document document2 = messageMedia.document;
                            if (document2 == null) {
                                continue;
                            } else if (document2.id == document.id) {
                                seVar.a((epb) storyItem);
                                return;
                            }
                        }
                        TLRPC.Photo photo2 = messageMedia2.photo;
                        if (photo2 != null && (photo = messageMedia.photo) != null && photo.id == photo2.id) {
                            seVar.a((epb) storyItem);
                            return;
                        }
                    }
                }
                seVar.a(null);
                return;
            case 2:
                qrb qrbVar = (qrb) this.b;
                ft3 ft3Var = (ft3) this.c;
                long[] jArr = (long[]) this.d;
                if (qrbVar.E != null && qrbVar.J != null) {
                    if (DictationAsr.O(ft3Var)) {
                        DictationAsr.h0(jArr);
                        qrbVar.E.w(jArr[0], jArr[1], true);
                        return;
                    } else if (DictationAsr.N(ft3Var)) {
                        qrbVar.v();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                String[] strArr = (String[]) this.b;
                int[][] iArr = (int[][]) this.c;
                bbb bbbVar = (bbb) this.d;
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    String str2 = strArr[i7];
                    if (str2 != null) {
                        AnimatedFileNative.d(str2, iArr[i7], 0L);
                    }
                }
                cn.g3(bbbVar);
                return;
            case 4:
                AnimatedFileNative.d((String) this.b, ((int[][]) this.c)[0], 0L);
                cn.g3((bbb) this.d);
                return;
            case 5:
                rtb rtbVar = (rtb) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                pq7 pq7Var = (pq7) this.d;
                wtb wtbVar = rtbVar.d0;
                rtbVar.w.setLoading(false);
                if (tLObject2 != null) {
                    int i8 = wtb.W1;
                    ArrayList E0 = wtbVar.E0();
                    for (int i9 = 0; i9 < E0.size(); i9++) {
                        TLRPC.User user = (TLRPC.User) E0.get(i9);
                        if (user != null && (contains = rtbVar.c.contains(Long.valueOf(user.id))) != user.close_friend) {
                            user.close_friend = contains;
                            int i10 = user.flags2;
                            if (contains) {
                                i = i10 | 4;
                            } else {
                                i = i10 & (-5);
                            }
                            user.flags2 = i;
                            pq7Var.n4(user, false, false);
                        }
                    }
                }
                wtbVar.B0();
                if (wtbVar.S1) {
                    wtbVar.C0(new utb(1, wtbVar.a, (ArrayList) null), new xm8(wtbVar, (byte) 1), false);
                    return;
                }
                wtbVar.B0();
                wtbVar.k1.E(0);
                return;
            case 6:
                ((bsb) this.c).O0 = (File) this.d;
                oub oubVar = ((svb) this.b).h1;
                if (oubVar != null) {
                    oubVar.b.j3.O(false);
                    return;
                }
                return;
            case 7:
                svb svbVar = (svb) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), svbVar.F0.getMatrix(), true);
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
                cn.g3(runnable2);
                return;
            case 8:
                lwb lwbVar = ((cwb) this.b).d;
                lwbVar.r0.D(lwbVar.h, ((mpb) this.c).d, (ArrayList) this.d);
                return;
            case 9:
                ((MediaBrowserService.Result) ((xs6) this.c).b).sendResult(((l4c) this.b).d((String) this.d));
                return;
            case 10:
                ((k4c) this.b).q((String) this.c, (Bundle) this.d);
                return;
            case 11:
                k8c k8cVar = (k8c) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                k8c k8cVar2 = (k8c) this.d;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) tLObject3;
                    k8cVar.k0 = ok4.t(null, tL_wallPaper.document);
                    j38.f(k8cVar.I).a(k8cVar, 145);
                    j38.f(k8cVar.I).a(k8cVar, 146);
                    ok4.I(k8cVar2.I).a0(tL_wallPaper.document, tL_wallPaper, 1, 1);
                    return;
                }
                k8cVar.r();
                return;
            case 12:
                ((qbc) this.b).j0((TLRPC.TL_error) this.c, (TLMethod_account_updateTheme) this.d);
                return;
            case 13:
                qbc qbcVar = (qbc) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                qbcVar.y = 0;
                String str4 = qbcVar.H;
                if (str4 != null && str4.equals(str3)) {
                    if (tL_error != null && ("THEME_SLUG_INVALID".equals(tL_error.text) || "THEME_SLUG_OCCUPIED".equals(tL_error.text))) {
                        qbcVar.m0(l8c.j7, xo6.M0(2131745059, null));
                        return;
                    } else {
                        qbcVar.m0(l8c.q6, xo6.a0("SetUrlAvailable", null, 2131745061, str3));
                        return;
                    }
                }
                return;
            case 14:
                k8c k8cVar3 = (k8c) this.c;
                k8cVar3.f = !k8cVar3.b((File) this.d, k8cVar3.c);
                cn.g3(new y9c((f) this.b, k8cVar3, (byte) 3));
                return;
            case 15:
                wdc wdcVar = (wdc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList9 = wdcVar.d;
                if (tLObject4 instanceof TLRPC.TL_help_timezonesList) {
                    arrayList9.clear();
                    arrayList9.addAll(((TLRPC.TL_help_timezonesList) tLObject4).timezones);
                    SerializedData serializedData = new SerializedData(tLObject4.getObjectSize());
                    tLObject4.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    j38.f(wdcVar.a).k(221, new Object[0]);
                }
                wdcVar.c = true;
                wdcVar.b = false;
                return;
            case 16:
                kec kecVar = (kec) this.b;
                yx1 yx1Var = (yx1) this.c;
                fi7 fi7Var4 = kecVar.K;
                int i11 = ((TLRPC.TodoItem) this.d).id;
                if (fi7Var4 != null && (message = fi7Var4.k) != null && (message.media instanceof TLRPC.TL_messageMediaToDo)) {
                    fi7.E0(message);
                    ?? obj3 = new Object();
                    obj3.a = fi7Var4;
                    obj3.b = -1;
                    obj3.c = -1;
                    obj3.g = true;
                    obj3.d = i11;
                    obj3.f();
                    nx1Var = obj3;
                }
                yx1Var.pc(fi7Var4, nx1Var);
                kecVar.b(false);
                return;
            case 17:
                aic aicVar = (aic) this.b;
                ArrayList arrayList10 = aicVar.h;
                arrayList10.clear();
                ArrayList arrayList11 = aicVar.f;
                arrayList11.clear();
                arrayList10.addAll((ArrayList) this.c);
                arrayList11.addAll(((TLRPC.TL_messages_inactiveChats) this.d).chats);
                aicVar.d.f();
                if (aicVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    aicVar.H = ofFloat;
                    ofFloat.addUpdateListener(new usb(aicVar, (byte) 10));
                    aicVar.H.setDuration(100L);
                    aicVar.H.start();
                } else {
                    aicVar.I = 1.0f;
                }
                cn.r(aicVar.M);
                if (aicVar.J.getVisibility() == 0) {
                    aicVar.J.animate().alpha(0.0f).setListener(new whc(aicVar, (byte) 2)).start();
                    return;
                }
                return;
            case 18:
                qkc qkcVar = (qkc) this.b;
                qkcVar.s.e((ArrayList) this.c, qkcVar.a);
                ((Runnable) this.d).run();
                return;
            case 19:
                mkc mkcVar = (mkc) this.b;
                String str5 = (String) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList12 = mkcVar.j0;
                if (str5.equals(mkcVar.h0)) {
                    int i12 = mkcVar.q0;
                    mkcVar.v0 = false;
                    mkcVar.r0 = false;
                    if (tLObject5 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject5;
                        for (int i13 = 0; i13 < messages_messages.messages.size(); i13++) {
                            fi7 fi7Var5 = new fi7(qkc.y0(mkcVar.z0), messages_messages.messages.get(i13), false, false);
                            fi7Var5.Y5(str5, true);
                            arrayList12.add(fi7Var5);
                        }
                        mkcVar.N();
                        if (arrayList12.size() < messages_messages.count && !messages_messages.messages.isEmpty()) {
                            z = true;
                        }
                        mkcVar.s0 = z;
                    } else {
                        mkcVar.s0 = false;
                    }
                    if (mkcVar.q0 == 0) {
                        mkcVar.t0.e(mkcVar.r0, true);
                    }
                    mkcVar.u0.b(i12);
                    return;
                }
                return;
            case 20:
                coc cocVar = (coc) this.b;
                xe4 xe4Var = (xe4) this.d;
                n4a n4aVar = cocVar.e;
                zq9 g = ((z06) this.c).g();
                bb7 bb7Var = cocVar.d;
                wg3 wg3Var = (wg3) n4aVar.b;
                ye4 ye4Var = wg3Var.o;
                q9f.a(ye4Var, g, (String) bb7Var.c, (String) bb7Var.d);
                r39 r39Var = wg3Var.h;
                ye4Var.q = xe4Var;
                r39Var.E(ye4Var.a(), xe4Var);
                return;
            case 21:
                hqc hqcVar = (hqc) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                storyItem3.detectedLng = "und";
                hqcVar.getMessagesController().R1().k.h(storyItem3.dialogId, storyItem3);
                hqcVar.N.remove((fqc) this.d);
                return;
            case 22:
                irc ircVar = (irc) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.c;
                SparseArray sparseArray = ircVar.f;
                ArrayList arrayList13 = ircVar.e;
                ArrayList arrayList14 = ircVar.n;
                SparseArray sparseArray2 = ircVar.d;
                ircVar.r = false;
                if (tL_error2 == null && (tLObject6 instanceof TLRPC.TL_messages_featuredStickers)) {
                    ArrayList<TLRPC.StickerSetCovered> arrayList15 = ((TLRPC.TL_messages_featuredStickers) tLObject6).sets;
                    if (arrayList15.size() < 40) {
                        ircVar.s = true;
                    }
                    if (!arrayList15.isEmpty()) {
                        if (arrayList14.isEmpty()) {
                            int i14 = ircVar.x;
                            ircVar.x = i14 + 1;
                            sparseArray2.put(i14, -1);
                        }
                        arrayList14.addAll(arrayList15);
                        int size3 = arrayList13.size();
                        for (int i15 = 0; i15 < arrayList15.size(); i15++) {
                            TLRPC.StickerSetCovered stickerSetCovered = arrayList15.get(i15);
                            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                                arrayList13.add(stickerSetCovered);
                                sparseArray.put(ircVar.x, stickerSetCovered);
                                int i16 = ircVar.x;
                                ircVar.x = i16 + 1;
                                int i17 = size3 + 1;
                                sparseArray2.put(i16, Integer.valueOf(size3));
                                if (!stickerSetCovered.covers.isEmpty()) {
                                    i2 = (int) Math.ceil(stickerSetCovered.covers.size() / ircVar.w);
                                    for (int i18 = 0; i18 < stickerSetCovered.covers.size(); i18++) {
                                        sparseArray2.put(ircVar.x + i18, stickerSetCovered.covers.get(i18));
                                    }
                                } else {
                                    sparseArray2.put(ircVar.x, stickerSetCovered.cover);
                                    i2 = 1;
                                }
                                int i19 = 0;
                                while (true) {
                                    int i20 = ircVar.w * i2;
                                    int i21 = ircVar.x;
                                    if (i19 < i20) {
                                        sparseArray.put(i21 + i19, stickerSetCovered);
                                        i19++;
                                    } else {
                                        ircVar.x = i20 + i21;
                                        size3 = i17;
                                    }
                                }
                            }
                        }
                        ircVar.f();
                        return;
                    }
                    return;
                }
                ircVar.s = true;
                return;
            case 23:
                lxc lxcVar = (lxc) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                lxcVar.p = false;
                if (!(tLObject7 instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                    d61 d61Var = lxcVar.o;
                    if (tL_error3 != null) {
                        str = tL_error3.text;
                    }
                    nxc.j(d61Var, str);
                    return;
                }
                TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject7;
                nxc.b(lxcVar, null, xo6.M0(2131750405, null), xo6.a0(null, null, 2131750406, "@" + lxcVar.d, xo6.a0(null, null, 2131749480, c.u(tL_assignUsernameResultWallet.amount, false))), new fxc(lxcVar, tL_assignUsernameResultWallet, (byte) 3));
                return;
            case 24:
                fxc fxcVar = (fxc) this.b;
                String str6 = (String) this.c;
                String str7 = (String) this.d;
                if (fxcVar != null) {
                    fxcVar.run();
                }
                y50.w(xo6.a0(null, null, 2131750422, str6, str7), nxc.k(), 2131623990, 36);
                return;
            case 25:
                vxc vxcVar = (vxc) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                wda wdaVar = vxcVar.f;
                if (vxcVar.n) {
                    vxcVar.h = null;
                    vxcVar.d = arrayList16;
                    vxcVar.e = arrayList17;
                    wdaVar.f(arrayList16, null);
                    if (vxcVar.n && !wdaVar.e()) {
                        vxcVar.w.f.e(false, true);
                    }
                    vxcVar.f();
                    return;
                }
                return;
            case 26:
                dl6 dl6Var = (dl6) this.b;
                dua duaVar = (dua) this.c;
                try {
                    try {
                        duaVar.n(((pz) this.d).apply(ybf.a(dl6Var)));
                        return;
                    } catch (Throwable th) {
                        duaVar.m(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    duaVar.m(e);
                    return;
                } catch (CancellationException unused2) {
                    duaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    duaVar.m(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    duaVar.m(e);
                    return;
                }
            case 27:
                dua duaVar2 = (dua) this.b;
                kt6 kt6Var = (kt6) this.c;
                cta ctaVar = (cta) this.d;
                try {
                    if (!(duaVar2.a instanceof h2)) {
                        kt6Var.run();
                        duaVar2.l(ctaVar);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    duaVar2.m(th2);
                    return;
                }
            case 28:
                int[] iArr2 = (int[]) this.b;
                Runnable runnable3 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i22 = iArr2[0] + 1;
                iArr2[0] = i22;
                if (i22 == ((kyc[]) this.c).length) {
                    runnable3.run();
                    return;
                }
                return;
            default:
                ((VideoAds) this.b).lambda$show$3((w51) this.c, (TLRPC.TL_sponsoredMessage) this.d);
                return;
        }
    }

    public fpb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
