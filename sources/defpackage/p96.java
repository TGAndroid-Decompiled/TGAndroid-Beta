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
public final class p96 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public p96(int i, hl4 hl4Var, uk7 uk7Var, ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = i;
        this.c = hl4Var;
        this.e = uk7Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        int i;
        yu2 yu2Var;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        ?? r10 = 0;
        ra4 ra4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                da6 da6Var = (da6) this.c;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                ye9 ye9Var = da6Var.j1;
                ArrayList arrayList = da6Var.r2;
                arrayList.clear();
                ArrayList arrayList2 = da6Var.q2;
                arrayList2.clear();
                arrayList.addAll((ArrayList) this.d);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.add(tL_messages_inactiveChats.chats.get(i4));
                }
                da6Var.z2 = false;
                da6Var.A2.b(da6Var.e2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 < ye9Var.getChildCount()) {
                        if (ye9Var.getChildAt(i5) instanceof ba6) {
                            i = ye9Var.getChildAt(i5).getTop();
                        } else {
                            i5++;
                        }
                    } else {
                        i = 0;
                    }
                }
                da6Var.s1();
                if (da6Var.c2 >= 0 && i != 0) {
                    ((pa6) ye9Var.getLayoutManager()).g1(da6Var.c2 + 1, i);
                }
                if (da6Var.D2 == null) {
                    da6Var.D2 = da6.a1(da6Var.Y1, da6Var.a);
                }
                int max = Math.max(arrayList2.size(), da6Var.D2.e);
                aa6 aa6Var = da6Var.o2;
                if (aa6Var != null) {
                    aa6Var.j(max, false);
                    da6Var.o2.setBagePosition(max / da6Var.D2.f);
                    aa6 aa6Var2 = da6Var.o2;
                    aa6Var2.I = true;
                    aa6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                rf6 rf6Var = (rf6) this.c;
                int i6 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!rf6Var.w) {
                    if (!rf6Var.F && i6 == rf6Var.E) {
                        if (tLObject instanceof Vector) {
                            if (!((Vector) tLObject).toIntArray().contains(Integer.valueOf(rf6Var.E))) {
                                rf6Var.x();
                            } else {
                                rf6Var.v();
                            }
                        } else if (tLObject instanceof TL_phone.groupCall) {
                            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                            li7.s1(rf6Var.e).k4(groupcall.users, false);
                            li7.s1(rf6Var.e).d4(groupcall.chats, false);
                            rf6Var.s = groupcall.call;
                            ru7.f(rf6Var.e).k(178, Long.valueOf(rf6Var.s.id));
                        } else if (tL_error != null) {
                            if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                                lf4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                                am.f3(new pf6(rf6Var, (byte) 6));
                            } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                                am.f3(new pf6(rf6Var, (byte) 7));
                            }
                        }
                    }
                    if (rf6Var.I) {
                        Runnable runnable = rf6Var.J;
                        if (runnable != null) {
                            am.r(runnable);
                        }
                        pf6 pf6Var = new pf6(rf6Var, (byte) 8);
                        rf6Var.J = pf6Var;
                        am.g3(pf6Var, 4000L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((jh6) this.c).f((gh6) this.d, null, true, this.b, (pf7) this.e);
                return;
            case 3:
                rx6 rx6Var = (rx6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = rx6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = rx6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 4:
                int i8 = this.b;
                yha yhaVar = (yha) this.e;
                x27 x27Var = ((y47) this.c).b;
                x27Var.F0();
                d27 N = x27Var.N((IBinder) this.d);
                if (N != null) {
                    yu2Var = (yu2) ((ot) x27Var.c).get(N);
                } else {
                    yu2Var = null;
                }
                if (yu2Var != null) {
                    r10 = yu2Var.b;
                }
                if (r10 != 0) {
                    synchronized (r10.c) {
                        bga bgaVar = (bga) ((ot) r10.d).remove(Integer.valueOf(i8));
                        if (bgaVar != null) {
                            if (bgaVar.r.getClass() == yha.class) {
                                bgaVar.l(yhaVar);
                            } else {
                                hod.f("SequencedFutureManager", "Type mismatch, expected " + bgaVar.r.getClass() + ", but was " + yha.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                u47 u47Var = (u47) this.e;
                int i9 = this.b;
                d27 N2 = ((y47) this.c).b.N((IBinder) this.d);
                if (N2 != null) {
                    u47Var.a(N2, i9);
                    return;
                }
                return;
            case 6:
                ((li7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((li7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((li7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((li7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                li7 li7Var = (li7) this.c;
                vn6 vn6Var = (vn6) this.d;
                vn6 vn6Var2 = (vn6) this.e;
                int i10 = this.b;
                li7Var.O1 = false;
                if (vn6Var == null && vn6Var2 == null) {
                    li7Var.P1 = 0;
                    li7Var.Q1 = null;
                    li7Var.R1 = null;
                    return;
                }
                li7Var.P1 = i10;
                li7Var.Q1 = vn6Var;
                li7Var.R1 = vn6Var2;
                if (li7Var.S1 != null) {
                    Utilities.d.a(li7Var.S1);
                    li7Var.S1 = null;
                }
                if (!li7Var.G(false)) {
                    li7Var.S1 = new xf7(li7Var, (byte) 5);
                    Utilities.d.c(li7Var.S1, Math.abs(li7Var.getConnectionsManager().getCurrentTime() - li7Var.P1) * 1000);
                    return;
                }
                return;
            case 11:
                li7 li7Var2 = (li7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i11 = this.b;
                mh7 mh7Var = (mh7) this.e;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates) {
                    TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                    li7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                    li7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                    SparseArray sparseArray = li7Var2.f0;
                    ?? obj = new Object();
                    obj.a = false;
                    obj.b = System.currentTimeMillis();
                    obj.c = tL_chatlists_chatlistUpdates;
                    sparseArray.put(i11, obj);
                    li7Var2.getNotificationCenter().k(334, Integer.valueOf(i11));
                    return;
                }
                mh7Var.a = false;
                return;
            case 12:
                zk7 zk7Var = (zk7) this.c;
                ?? r2 = this.b;
                TLRPC.messages_BotResults messages_botresults = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        zk7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = zk7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{messages_botresults});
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
                                            zk7Var.p(e, true);
                                            messages_botresults = messages_botresults;
                                            r2.dispose();
                                            r4.run(messages_botresults, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            zk7Var.p(e, true);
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
                ((ms7) this.c).k1((TLObject) this.d, (is7) this.e, this.b);
                return;
            case 14:
                ms7.J0(this.b, (hl4) this.c, (uk7) this.e, (ArrayList) this.d);
                return;
            case 15:
                int i12 = this.b;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                it7 it7Var = (it7) this.e;
                boolean z4 = ((TLObject) this.c) instanceof TLRPC.TL_boolTrue;
                if (z4) {
                    ArrayList<Integer> arrayList3 = tL_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = et7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList3);
                        et7.e(i12).r(i12);
                    }
                }
                it7Var.a(Boolean.valueOf(z4));
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (view instanceof avb) {
                    String M0 = jh6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                    if (i13 >= 0 && i13 < arrayList4.size()) {
                        ((xw7) arrayList4.get(i13)).f = M0;
                    }
                    ((avb) view).c(jh6.M0(2131743188, "Vibrate"), M0, true, true);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                zw0 zw0Var = (zw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                ay7.a = null;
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
                ((nza) this.c).run();
                q08.x(tL_starGiftUnique, jh6.a0(null, null, 2131749449, (String) this.e));
                String str3 = tL_starGiftUnique.slug;
                if (!TextUtils.isEmpty(str3)) {
                    am.g3(new bx1(i15, 0, 0L, str3, false), q08.b[0]);
                    return;
                }
                return;
            case 19:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str4 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = jh6.M0(2131747303, null);
                alertDialog$Builder.a.U = jh6.M0(2131747304, null);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new zn(passkeysActivity, passkey, str4, i16, (byte) 6));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                int i17 = this.b;
                qkc qkcVar = (qkc) this.e;
                ce ceVar = new ce(3, null, (Context) this.c);
                ceVar.r(500L);
                ceVar.setOnCancelListener(new xq2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped((TL_account.registerPasskey) this.d, new sc((byte) 0), new yf7(ceVar, qkcVar, (byte) 6)), qkcVar, (byte) 1));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                ys5 ys5Var = (ys5) this.d;
                int i18 = this.b;
                String str5 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    try {
                        qa4 qa4Var = new qa4(a.b);
                        qa4Var.g(0);
                        qa4Var.f(0);
                        qa4Var.b = false;
                        ra4Var = qa4Var.a();
                        if (ra4Var.c.k()) {
                            wo3 wo3Var = new wo3((byte) 4);
                            Bitmap bitmap = ys5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            wo3Var.d = bitmap;
                            zd0 zd0Var = (zd0) wo3Var.b;
                            zd0Var.a = width;
                            zd0Var.b = height;
                            zd0Var.c = i18;
                            if (ra4Var.h(wo3Var).size() != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            am.f3(new jx6(photoViewer, str5, z, (byte) 13));
                        } else {
                            if (o21.a) {
                                lf4.d("face detection is not operational");
                            }
                            am.f3(new p98(photoViewer, ys5Var, str5, (byte) 6));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r10.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    lf4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                ra4Var.d();
                return;
            case 22:
                FrameLayout frameLayout = (FrameLayout) this.d;
                vn6 vn6Var3 = (vn6) this.e;
                int i19 = this.b;
                Activity activity = ((gj8) this.c).S2.E;
                int m = vn6Var3.m();
                if (vn6Var3.m() == 1) {
                    j = ((TLRPC.Dialog) vn6Var3.n(0)).id;
                } else {
                    j = 0;
                }
                m41.v(activity, null, frameLayout, m, j, i19, -115203550, -1, 1500, false, null).j();
                return;
            case 23:
                ck.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 24:
                ((f89) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 25:
                f89 f89Var = (f89) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                f89Var.W4 = false;
                if (f89Var.X4 == null) {
                    f89Var.X4 = bitmap2;
                    f89Var.Y4 = iArr2;
                    f89Var.Z4 = i20;
                    return;
                }
                return;
            case 26:
                z89 z89Var = (z89) this.c;
                ArrayList arrayList5 = z89Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str6 = (String) this.e;
                int i21 = this.b;
                int i22 = z89Var.a;
                if ((message.flags & 1073741824) != 0) {
                    y89 c = z89Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        y89 y89Var = new y89();
                        y89Var.a = message.quick_reply_shortcut_id;
                        y89Var.d = message.id;
                        ca7 ca7Var = new ca7(i22, message, false, true);
                        y89Var.e = ca7Var;
                        ca7Var.r0(false);
                        if (str6 != null) {
                            y89Var.b = str6;
                            z89Var.a(str6);
                        }
                        y89Var.e.l(i21, str6);
                        y89Var.f = 1;
                        arrayList5.add(y89Var);
                        for (int i23 = 0; i23 < arrayList5.size(); i23++) {
                            ((y89) arrayList5.get(i23)).c = i23;
                        }
                        zk7 a0 = zk7.a0(i22);
                        a0.a.b(new iz8(a0, y89Var, (byte) 20));
                        ru7.f(i22).k(124, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            ca7 ca7Var2 = new ca7(i22, message, false, true);
                            c.e = ca7Var2;
                            ca7Var2.r0(false);
                            z89Var.l();
                            ru7.f(i22).k(124, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            z89Var.l();
                            ru7.f(i22).k(124, new Object[0]);
                        }
                    }
                }
                if (str6 == null && i21 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    zk7.a0(i22).l1(arrayList6, true, true, false, us3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = djc.h(i22).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new ca7(i22, message, true, true));
                    li7.s1(i22).A5(5, e8, arrayList7);
                    return;
                }
                return;
            case 27:
                sk9 sk9Var = (sk9) this.c;
                int i26 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                String str7 = (String) this.e;
                HashMap hashMap = sk9Var.n;
                HashMap hashMap2 = sk9Var.p;
                HashMap hashMap3 = sk9Var.o;
                ArrayList arrayList8 = sk9Var.i;
                ArrayList arrayList9 = sk9Var.h;
                ArrayList arrayList10 = sk9Var.g;
                xkc xkcVar = sk9Var.d;
                int i27 = sk9Var.a;
                ArrayList arrayList11 = sk9Var.e;
                if (i26 == sk9Var.B) {
                    sk9Var.A = -1;
                    if (!(tLObject3 instanceof TL_stars.resaleStarGifts)) {
                        sk9Var.y = false;
                        sk9Var.z = true;
                        if (xkcVar != null) {
                            xkcVar.a(Boolean.valueOf(TextUtils.isEmpty(str7)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject3;
                    li7.s1(i27).k4(resalestargifts.users, false);
                    li7.s1(i27).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str7)) {
                        arrayList11.clear();
                        sk9Var.v = 0;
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
                            if (d3b.A1(i27, tL_starGiftUnique2) || ((sk9Var.w || sk9Var.x) && q08.p(tL_starGiftUnique2))) {
                                sk9Var.v++;
                            } else {
                                arrayList11.add(tL_starGiftUnique2);
                            }
                        }
                        str7 = str8;
                        z2 = z6;
                    }
                    String str9 = str7;
                    boolean z7 = z2;
                    sk9Var.f = Math.max(arrayList11.size(), resalestargifts.count - sk9Var.v);
                    if (arrayList11.size() < sk9Var.f && !TextUtils.isEmpty(resalestargifts.next_offset)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    sk9Var.z = z3;
                    sk9Var.r = resalestargifts.next_offset;
                    sk9Var.y = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList13 = resalestargifts.attributes;
                    if (arrayList13 != null && !arrayList13.isEmpty()) {
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList8.clear();
                        arrayList10.addAll(o5b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList9.addAll(o5b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList8.addAll(o5b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        sk9Var.j = resalestargifts.attributes_hash;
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
                    if (xkcVar != null) {
                        xkcVar.a(Boolean.valueOf(z7));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                d4a.c(((d4a) this.c).getContext(), this.b, ((a4a) this.d).a.g(), (ewb) this.e);
                return;
            default:
                l5a l5aVar = (l5a) this.c;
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
                l5aVar.getMessagesStorage().d2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                am.f3(new hz8(l5aVar, message2, i29, (byte) 7));
                return;
        }
    }

    public p96(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 23;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    public p96(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public p96(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public p96(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
