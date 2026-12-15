package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
public final class oa6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public oa6(int i, wl4 wl4Var, vl7 vl7Var, ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = i;
        this.c = wl4Var;
        this.e = vl7Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        int i;
        kv2 kv2Var;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        ?? r10 = 0;
        ib4 ib4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                cb6 cb6Var = (cb6) this.c;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                eg9 eg9Var = cb6Var.j1;
                ArrayList arrayList = cb6Var.r2;
                arrayList.clear();
                ArrayList arrayList2 = cb6Var.q2;
                arrayList2.clear();
                arrayList.addAll((ArrayList) this.d);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.add(tL_messages_inactiveChats.chats.get(i4));
                }
                cb6Var.z2 = false;
                cb6Var.A2.b(cb6Var.e2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 < eg9Var.getChildCount()) {
                        if (eg9Var.getChildAt(i5) instanceof ab6) {
                            i = eg9Var.getChildAt(i5).getTop();
                        } else {
                            i5++;
                        }
                    } else {
                        i = 0;
                    }
                }
                cb6Var.s1();
                if (cb6Var.c2 >= 0 && i != 0) {
                    ((ob6) eg9Var.getLayoutManager()).g1(cb6Var.c2 + 1, i);
                }
                if (cb6Var.D2 == null) {
                    cb6Var.D2 = cb6.a1(cb6Var.Y1, cb6Var.a);
                }
                int max = Math.max(arrayList2.size(), cb6Var.D2.e);
                za6 za6Var = cb6Var.o2;
                if (za6Var != null) {
                    za6Var.j(max, false);
                    cb6Var.o2.setBagePosition(max / cb6Var.D2.f);
                    za6 za6Var2 = cb6Var.o2;
                    za6Var2.I = true;
                    za6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                qg6 qg6Var = (qg6) this.c;
                int i6 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!qg6Var.w) {
                    if (!qg6Var.F && i6 == qg6Var.E) {
                        if (tLObject instanceof Vector) {
                            if (!((Vector) tLObject).toIntArray().contains(Integer.valueOf(qg6Var.E))) {
                                qg6Var.x();
                            } else {
                                qg6Var.v();
                            }
                        } else if (tLObject instanceof TL_phone.groupCall) {
                            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                            mj7.s1(qg6Var.e).k4(groupcall.users, false);
                            mj7.s1(qg6Var.e).d4(groupcall.chats, false);
                            qg6Var.s = groupcall.call;
                            sv7.f(qg6Var.e).k(178, Long.valueOf(qg6Var.s.id));
                        } else if (tL_error != null) {
                            if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                                cg4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                                bm.f3(new og6(qg6Var, (byte) 6));
                            } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                                bm.f3(new og6(qg6Var, (byte) 7));
                            }
                        }
                    }
                    if (qg6Var.I) {
                        Runnable runnable = qg6Var.J;
                        if (runnable != null) {
                            bm.r(runnable);
                        }
                        og6 og6Var = new og6(qg6Var, (byte) 8);
                        qg6Var.J = og6Var;
                        bm.g3(og6Var, 4000L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((ii6) this.c).f((fi6) this.d, null, true, this.b, (qg7) this.e);
                return;
            case 3:
                qy6 qy6Var = (qy6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = qy6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i7);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = qy6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 4:
                int i8 = this.b;
                nja njaVar = (nja) this.e;
                w37 w37Var = ((x57) this.c).b;
                w37Var.y0();
                b37 M = w37Var.M((IBinder) this.d);
                if (M != null) {
                    kv2Var = (kv2) ((pt) w37Var.c).get(M);
                } else {
                    kv2Var = null;
                }
                if (kv2Var != null) {
                    r10 = kv2Var.b;
                }
                if (r10 != 0) {
                    synchronized (r10.c) {
                        kha khaVar = (kha) ((pt) r10.d).remove(Integer.valueOf(i8));
                        if (khaVar != null) {
                            if (khaVar.r.getClass() == nja.class) {
                                khaVar.l(njaVar);
                            } else {
                                lqd.f("SequencedFutureManager", "Type mismatch, expected " + khaVar.r.getClass() + ", but was " + nja.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                t57 t57Var = (t57) this.e;
                int i9 = this.b;
                b37 M2 = ((x57) this.c).b.M((IBinder) this.d);
                if (M2 != null) {
                    t57Var.a(M2, i9);
                    return;
                }
                return;
            case 6:
                ((mj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((mj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((mj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((mj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                mj7 mj7Var = (mj7) this.c;
                uo6 uo6Var = (uo6) this.d;
                uo6 uo6Var2 = (uo6) this.e;
                int i10 = this.b;
                mj7Var.O1 = false;
                if (uo6Var == null && uo6Var2 == null) {
                    mj7Var.P1 = 0;
                    mj7Var.Q1 = null;
                    mj7Var.R1 = null;
                    return;
                }
                mj7Var.P1 = i10;
                mj7Var.Q1 = uo6Var;
                mj7Var.R1 = uo6Var2;
                if (mj7Var.S1 != null) {
                    Utilities.d.a(mj7Var.S1);
                    mj7Var.S1 = null;
                }
                if (!mj7Var.G(false)) {
                    mj7Var.S1 = new yg7(mj7Var, (byte) 5);
                    Utilities.d.c(mj7Var.S1, Math.abs(mj7Var.getConnectionsManager().getCurrentTime() - mj7Var.P1) * 1000);
                    return;
                }
                return;
            case 11:
                mj7 mj7Var2 = (mj7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i11 = this.b;
                ni7 ni7Var = (ni7) this.e;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates) {
                    TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                    mj7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                    mj7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                    SparseArray sparseArray = mj7Var2.f0;
                    ?? obj = new Object();
                    obj.a = false;
                    obj.b = System.currentTimeMillis();
                    obj.c = tL_chatlists_chatlistUpdates;
                    sparseArray.put(i11, obj);
                    mj7Var2.getNotificationCenter().k(334, Integer.valueOf(i11));
                    return;
                }
                ni7Var.a = false;
                return;
            case 12:
                am7 am7Var = (am7) this.c;
                ?? r2 = this.b;
                TLRPC.messages_BotResults messages_botresults = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        am7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = am7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{messages_botresults});
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        try {
                            if (r2.next()) {
                                try {
                                    byteBufferValue = r2.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    messages_botresults = null;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    if (readInt32 == 911761060) {
                                        messages_botresults = TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false);
                                    } else {
                                        messages_botresults = TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                    }
                                    try {
                                        byteBufferValue.reuse();
                                        messages_botresults = messages_botresults;
                                    } catch (Exception e3) {
                                        e = e3;
                                        try {
                                            am7Var.p(e, true);
                                            messages_botresults = messages_botresults;
                                            r2.dispose();
                                            r4.run(messages_botresults, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            am7Var.p(e, true);
                                            r4.run(messages_botresults, null);
                                            if (r2 != 0) {
                                                r2.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    r2.dispose();
                                    r4.run(messages_botresults, null);
                                    return;
                                }
                            }
                            messages_botresults = 0;
                            r2.dispose();
                            r4.run(messages_botresults, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            messages_botresults = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        messages_botresults = 0;
                        r4.run(messages_botresults, null);
                        if (r2 != 0) {
                            r2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    r2 = 0;
                    messages_botresults = 0;
                } catch (Throwable th3) {
                    th = th3;
                    r2 = 0;
                    messages_botresults = 0;
                }
            case 13:
                ((nt7) this.c).j1((TLObject) this.d, (jt7) this.e, this.b);
                return;
            case 14:
                nt7.J0(this.b, (wl4) this.c, (vl7) this.e, (ArrayList) this.d);
                return;
            case 15:
                int i12 = this.b;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                ju7 ju7Var = (ju7) this.e;
                boolean z4 = ((TLObject) this.c) instanceof TLRPC.TL_boolTrue;
                if (z4) {
                    ArrayList<Integer> arrayList3 = tL_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = fu7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList3);
                        fu7.e(i12).r(i12);
                    }
                }
                ju7Var.a(Boolean.valueOf(z4));
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (view instanceof wwb) {
                    String M0 = ii6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                    if (i13 >= 0 && i13 < arrayList4.size()) {
                        ((yx7) arrayList4.get(i13)).f = M0;
                    }
                    ((wwb) view).c(ii6.M0(2131743172, "Vibrate"), M0, true, true);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                zw0 zw0Var = (zw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                bz7.a = null;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (zw0Var != null) {
                        boolean z5 = zw0.R0;
                        try {
                            jSONObject = new JSONObject();
                        } catch (Exception unused) {
                            jSONObject = null;
                        }
                        zw0Var.v("oauth_result_failed", jSONObject);
                    }
                    if (tL_messages_requestUrlAuth != null && !TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                        TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                        tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                        ConnectionsManager.getInstance(i14).sendRequest(tL_messages_declineUrlAuth, null);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                int i15 = this.b;
                ((b1b) this.c).run();
                w18.x(tL_starGiftUnique, ii6.a0(null, null, 2131749440, (String) this.e), null);
                String str3 = tL_starGiftUnique.slug;
                if (!TextUtils.isEmpty(str3)) {
                    bm.g3(new bx1(i15, 0, 0L, str3, false), w18.b[0]);
                    return;
                }
                return;
            case 19:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str4 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131747287, null);
                alertDialog$Builder.a.U = ii6.M0(2131747288, null);
                alertDialog$Builder.j(ii6.M0(2131751557, null), new ao(passkeysActivity, passkey, str4, i16, (byte) 6));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                int i17 = this.b;
                smc smcVar = (smc) this.e;
                de deVar = new de(3, null, (Context) this.c);
                deVar.r(500L);
                deVar.setOnCancelListener(new jr2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped((TL_account.registerPasskey) this.d, new tc((byte) 0), new ch7(deVar, smcVar, (byte) 6)), smcVar, (byte) 1));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                wt5 wt5Var = (wt5) this.d;
                int i18 = this.b;
                String str5 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    try {
                        hb4 hb4Var = new hb4(a.b);
                        hb4Var.g(0);
                        hb4Var.f(0);
                        hb4Var.b = false;
                        ib4Var = hb4Var.a();
                        if (ib4Var.c.k()) {
                            lp3 lp3Var = new lp3((byte) 4);
                            Bitmap bitmap = wt5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            lp3Var.d = bitmap;
                            ae0 ae0Var = (ae0) lp3Var.b;
                            ae0Var.a = width;
                            ae0Var.b = height;
                            ae0Var.c = i18;
                            if (ib4Var.h(lp3Var).size() != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bm.f3(new iy6(photoViewer, str5, z, (byte) 13));
                        } else {
                            if (o21.a) {
                                cg4.d("face detection is not operational");
                            }
                            bm.f3(new va8(photoViewer, wt5Var, str5, (byte) 8));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r10.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    cg4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                ib4Var.d();
                return;
            case 22:
                FrameLayout frameLayout = (FrameLayout) this.d;
                uo6 uo6Var3 = (uo6) this.e;
                int i19 = this.b;
                Activity activity = ((lk8) this.c).S2.E;
                int m = uo6Var3.m();
                if (uo6Var3.m() == 1) {
                    j = ((TLRPC.Dialog) uo6Var3.n(0)).id;
                } else {
                    j = 0;
                }
                m41.v(activity, null, frameLayout, m, j, i19, -115203550, -1, 1500, false, null).j();
                return;
            case 23:
                dk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 24:
                ((k99) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 25:
                k99 k99Var = (k99) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                k99Var.W4 = false;
                if (k99Var.X4 == null) {
                    k99Var.X4 = bitmap2;
                    k99Var.Y4 = iArr2;
                    k99Var.Z4 = i20;
                    return;
                }
                return;
            case 26:
                ea9 ea9Var = (ea9) this.c;
                ArrayList arrayList5 = ea9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str6 = (String) this.e;
                int i21 = this.b;
                int i22 = ea9Var.a;
                if ((message.flags & 1073741824) != 0) {
                    da9 c = ea9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        da9 da9Var = new da9();
                        da9Var.a = message.quick_reply_shortcut_id;
                        da9Var.d = message.id;
                        bb7 bb7Var = new bb7(i22, message, false, true);
                        da9Var.e = bb7Var;
                        bb7Var.r0(false);
                        if (str6 != null) {
                            da9Var.b = str6;
                            ea9Var.a(str6);
                        }
                        da9Var.e.l(i21, str6);
                        da9Var.f = 1;
                        arrayList5.add(da9Var);
                        for (int i23 = 0; i23 < arrayList5.size(); i23++) {
                            ((da9) arrayList5.get(i23)).c = i23;
                        }
                        am7 a0 = am7.a0(i22);
                        a0.a.b(new xz8(a0, da9Var, (byte) 21));
                        sv7.f(i22).k(124, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            bb7 bb7Var2 = new bb7(i22, message, false, true);
                            c.e = bb7Var2;
                            bb7Var2.r0(false);
                            ea9Var.l();
                            sv7.f(i22).k(124, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            ea9Var.l();
                            sv7.f(i22).k(124, new Object[0]);
                        }
                    }
                }
                if (str6 == null && i21 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    am7.a0(i22).n1(arrayList6, true, true, false, lt3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = glc.h(i22).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new bb7(i22, message, true, true));
                    mj7.s1(i22).A5(5, e8, arrayList7);
                    return;
                }
                return;
            case 27:
                yl9 yl9Var = (yl9) this.c;
                int i26 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                String str7 = (String) this.e;
                HashMap hashMap = yl9Var.n;
                HashMap hashMap2 = yl9Var.p;
                HashMap hashMap3 = yl9Var.o;
                ArrayList arrayList8 = yl9Var.i;
                ArrayList arrayList9 = yl9Var.h;
                ArrayList arrayList10 = yl9Var.g;
                zmc zmcVar = yl9Var.d;
                int i27 = yl9Var.a;
                ArrayList arrayList11 = yl9Var.e;
                if (i26 == yl9Var.B) {
                    yl9Var.A = -1;
                    if (!(tLObject3 instanceof TL_stars.resaleStarGifts)) {
                        yl9Var.y = false;
                        yl9Var.z = true;
                        if (zmcVar != null) {
                            zmcVar.a(Boolean.valueOf(TextUtils.isEmpty(str7)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject3;
                    mj7.s1(i27).k4(resalestargifts.users, false);
                    mj7.s1(i27).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str7)) {
                        arrayList11.clear();
                        yl9Var.v = 0;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ArrayList<TL_stars.StarGift> arrayList12 = resalestargifts.gifts;
                    int size = arrayList12.size();
                    while (i2 < size) {
                        TL_stars.StarGift starGift = arrayList12.get(i2);
                        i2++;
                        String str8 = str7;
                        TL_stars.StarGift starGift2 = starGift;
                        boolean z6 = z2;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift2;
                            if (t4b.A1(i27, tL_starGiftUnique2) || (yl9Var.w && w18.p(tL_starGiftUnique2))) {
                                yl9Var.v++;
                            } else {
                                arrayList11.add(tL_starGiftUnique2);
                            }
                        }
                        str7 = str8;
                        z2 = z6;
                    }
                    String str9 = str7;
                    boolean z7 = z2;
                    yl9Var.f = Math.max(arrayList11.size(), resalestargifts.count - yl9Var.v);
                    if (arrayList11.size() < yl9Var.f && !TextUtils.isEmpty(resalestargifts.next_offset)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    yl9Var.z = z3;
                    yl9Var.r = resalestargifts.next_offset;
                    yl9Var.y = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList13 = resalestargifts.attributes;
                    if (arrayList13 != null && !arrayList13.isEmpty()) {
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList8.clear();
                        arrayList10.addAll(e7b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList9.addAll(e7b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList8.addAll(e7b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        yl9Var.j = resalestargifts.attributes_hash;
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str9)) {
                        hashMap3.clear();
                        hashMap2.clear();
                        hashMap.clear();
                        ArrayList<TL_stars.starGiftAttributeCounter> arrayList14 = resalestargifts.counters;
                        int size2 = arrayList14.size();
                        int i28 = 0;
                        while (i28 < size2) {
                            TL_stars.starGiftAttributeCounter stargiftattributecounter = arrayList14.get(i28);
                            i28++;
                            TL_stars.starGiftAttributeCounter stargiftattributecounter2 = stargiftattributecounter;
                            TL_stars.StarGiftAttributeId starGiftAttributeId = stargiftattributecounter2.attribute;
                            if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdBackdrop) {
                                hashMap3.put(Integer.valueOf(starGiftAttributeId.backdrop_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdPattern) {
                                hashMap2.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdModel) {
                                hashMap.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            }
                        }
                    }
                    if (zmcVar != null) {
                        zmcVar.a(Boolean.valueOf(z7));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                m5a.c(((m5a) this.c).getContext(), this.b, ((j5a) this.d).a.g(), (ayb) this.e);
                return;
            default:
                t6a t6aVar = (t6a) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i29 = this.b;
                TLRPC.MessageAction messageAction = message2.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                t6aVar.getMessagesStorage().f2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                bm.f3(new jy8(t6aVar, message2, i29, (byte) 8));
                return;
        }
    }

    public oa6(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 23;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    public oa6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public oa6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public oa6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
