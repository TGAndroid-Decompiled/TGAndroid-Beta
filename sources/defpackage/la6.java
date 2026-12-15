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
public final class la6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public la6(int i, tl4 tl4Var, rl7 rl7Var, ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = i;
        this.c = tl4Var;
        this.e = rl7Var;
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
        ?? r11 = 0;
        fb4 fb4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                za6 za6Var = (za6) this.c;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                ag9 ag9Var = za6Var.j1;
                ArrayList arrayList = za6Var.r2;
                arrayList.clear();
                ArrayList arrayList2 = za6Var.q2;
                arrayList2.clear();
                arrayList.addAll((ArrayList) this.d);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.add(tL_messages_inactiveChats.chats.get(i4));
                }
                za6Var.z2 = false;
                za6Var.A2.b(za6Var.e2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 < ag9Var.getChildCount()) {
                        if (ag9Var.getChildAt(i5) instanceof xa6) {
                            i = ag9Var.getChildAt(i5).getTop();
                        } else {
                            i5++;
                        }
                    } else {
                        i = 0;
                    }
                }
                za6Var.s1();
                if (za6Var.c2 >= 0 && i != 0) {
                    ((lb6) ag9Var.getLayoutManager()).g1(za6Var.c2 + 1, i);
                }
                if (za6Var.D2 == null) {
                    za6Var.D2 = za6.a1(za6Var.Y1, za6Var.a);
                }
                int max = Math.max(arrayList2.size(), za6Var.D2.e);
                wa6 wa6Var = za6Var.o2;
                if (wa6Var != null) {
                    wa6Var.j(max, false);
                    za6Var.o2.setBagePosition(max / za6Var.D2.f);
                    wa6 wa6Var2 = za6Var.o2;
                    wa6Var2.I = true;
                    wa6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                ng6 ng6Var = (ng6) this.c;
                int i6 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!ng6Var.w) {
                    if (!ng6Var.F && i6 == ng6Var.E) {
                        if (tLObject instanceof Vector) {
                            if (!((Vector) tLObject).toIntArray().contains(Integer.valueOf(ng6Var.E))) {
                                ng6Var.x();
                            } else {
                                ng6Var.v();
                            }
                        } else if (tLObject instanceof TL_phone.groupCall) {
                            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                            ij7.s1(ng6Var.e).k4(groupcall.users, false);
                            ij7.s1(ng6Var.e).d4(groupcall.chats, false);
                            ng6Var.s = groupcall.call;
                            ov7.f(ng6Var.e).k(178, Long.valueOf(ng6Var.s.id));
                        } else if (tL_error != null) {
                            if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                                zf4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                                bm.f3(new lg6(ng6Var, (byte) 6));
                            } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                                bm.f3(new lg6(ng6Var, (byte) 7));
                            }
                        }
                    }
                    if (ng6Var.I) {
                        Runnable runnable = ng6Var.J;
                        if (runnable != null) {
                            bm.r(runnable);
                        }
                        lg6 lg6Var = new lg6(ng6Var, (byte) 8);
                        ng6Var.J = lg6Var;
                        bm.g3(lg6Var, 4000L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((fi6) this.c).f((ci6) this.d, null, true, this.b, (mg7) this.e);
                return;
            case 3:
                my6 my6Var = (my6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = my6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = my6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 4:
                int i8 = this.b;
                jja jjaVar = (jja) this.e;
                s37 s37Var = ((t57) this.c).b;
                s37Var.y0();
                x27 M = s37Var.M((IBinder) this.d);
                if (M != null) {
                    kv2Var = (kv2) ((pt) s37Var.c).get(M);
                } else {
                    kv2Var = null;
                }
                if (kv2Var != null) {
                    r11 = kv2Var.b;
                }
                if (r11 != 0) {
                    synchronized (r11.c) {
                        gha ghaVar = (gha) ((pt) r11.d).remove(Integer.valueOf(i8));
                        if (ghaVar != null) {
                            if (ghaVar.r.getClass() == jja.class) {
                                ghaVar.l(jjaVar);
                            } else {
                                zpd.f("SequencedFutureManager", "Type mismatch, expected " + ghaVar.r.getClass() + ", but was " + jja.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                p57 p57Var = (p57) this.e;
                int i9 = this.b;
                x27 M2 = ((t57) this.c).b.M((IBinder) this.d);
                if (M2 != null) {
                    p57Var.a(M2, i9);
                    return;
                }
                return;
            case 6:
                ((ij7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((ij7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((ij7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((ij7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                ij7 ij7Var = (ij7) this.c;
                ro6 ro6Var = (ro6) this.d;
                ro6 ro6Var2 = (ro6) this.e;
                int i10 = this.b;
                ij7Var.O1 = false;
                if (ro6Var == null && ro6Var2 == null) {
                    ij7Var.P1 = 0;
                    ij7Var.Q1 = null;
                    ij7Var.R1 = null;
                    return;
                }
                ij7Var.P1 = i10;
                ij7Var.Q1 = ro6Var;
                ij7Var.R1 = ro6Var2;
                if (ij7Var.S1 != null) {
                    Utilities.d.a(ij7Var.S1);
                    ij7Var.S1 = null;
                }
                if (!ij7Var.G(false)) {
                    ij7Var.S1 = new ug7(ij7Var, (byte) 5);
                    Utilities.d.c(ij7Var.S1, Math.abs(ij7Var.getConnectionsManager().getCurrentTime() - ij7Var.P1) * 1000);
                    return;
                }
                return;
            case 11:
                ij7 ij7Var2 = (ij7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i11 = this.b;
                ji7 ji7Var = (ji7) this.e;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates) {
                    TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                    ij7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                    ij7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                    SparseArray sparseArray = ij7Var2.f0;
                    ?? obj = new Object();
                    obj.a = false;
                    obj.b = System.currentTimeMillis();
                    obj.c = tL_chatlists_chatlistUpdates;
                    sparseArray.put(i11, obj);
                    ij7Var2.getNotificationCenter().k(334, Integer.valueOf(i11));
                    return;
                }
                ji7Var.a = false;
                return;
            case 12:
                wl7 wl7Var = (wl7) this.c;
                ?? r2 = this.b;
                TLRPC.messages_BotResults messages_botresults = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        wl7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = wl7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{messages_botresults});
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
                                            wl7Var.p(e, true);
                                            messages_botresults = messages_botresults;
                                            r2.dispose();
                                            r4.run(messages_botresults, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            wl7Var.p(e, true);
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
                ((jt7) this.c).j1((TLObject) this.d, (ft7) this.e, this.b);
                return;
            case 14:
                jt7.J0(this.b, (tl4) this.c, (rl7) this.e, (ArrayList) this.d);
                return;
            case 15:
                int i12 = this.b;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                fu7 fu7Var = (fu7) this.e;
                boolean z4 = ((TLObject) this.c) instanceof TLRPC.TL_boolTrue;
                if (z4) {
                    ArrayList<Integer> arrayList3 = tL_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = bu7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList3);
                        bu7.e(i12).r(i12);
                    }
                }
                fu7Var.a(Boolean.valueOf(z4));
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (view instanceof nwb) {
                    String M0 = fi6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                    if (i13 >= 0 && i13 < arrayList4.size()) {
                        ((ux7) arrayList4.get(i13)).f = M0;
                    }
                    ((nwb) view).c(fi6.M0(2131743172, "Vibrate"), M0, true, true);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                zw0 zw0Var = (zw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                xy7.a = null;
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
                ((x0b) this.c).run();
                s18.x(tL_starGiftUnique, fi6.a0(null, null, 2131749440, (String) this.e), null);
                String str3 = tL_starGiftUnique.slug;
                if (!TextUtils.isEmpty(str3)) {
                    bm.g3(new bx1(i15, 0, 0L, str3, false), s18.b[0]);
                    return;
                }
                return;
            case 19:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str4 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = fi6.M0(2131747287, null);
                alertDialog$Builder.a.U = fi6.M0(2131747288, null);
                alertDialog$Builder.j(fi6.M0(2131751557, null), new ao(passkeysActivity, passkey, str4, i16, (byte) 6));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                int i17 = this.b;
                jmc jmcVar = (jmc) this.e;
                de deVar = new de(3, null, (Context) this.c);
                deVar.r(500L);
                deVar.setOnCancelListener(new jr2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped((TL_account.registerPasskey) this.d, new tc((byte) 0), new yg7(deVar, jmcVar, (byte) 6)), jmcVar, (byte) 1));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                tt5 tt5Var = (tt5) this.d;
                int i18 = this.b;
                String str5 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    try {
                        eb4 eb4Var = new eb4(a.b);
                        eb4Var.g(0);
                        eb4Var.f(0);
                        eb4Var.b = false;
                        fb4Var = eb4Var.a();
                        if (fb4Var.c.k()) {
                            jp3 jp3Var = new jp3((byte) 4);
                            Bitmap bitmap = tt5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            jp3Var.d = bitmap;
                            ae0 ae0Var = (ae0) jp3Var.b;
                            ae0Var.a = width;
                            ae0Var.b = height;
                            ae0Var.c = i18;
                            if (fb4Var.h(jp3Var).size() != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bm.f3(new ey6(photoViewer, str5, z, (byte) 13));
                        } else {
                            if (o21.a) {
                                zf4.d("face detection is not operational");
                            }
                            bm.f3(new ra8(photoViewer, tt5Var, str5, (byte) 8));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r11.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    zf4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                fb4Var.d();
                return;
            case 22:
                FrameLayout frameLayout = (FrameLayout) this.d;
                ro6 ro6Var3 = (ro6) this.e;
                int i19 = this.b;
                Activity activity = ((hk8) this.c).S2.E;
                int m = ro6Var3.m();
                if (ro6Var3.m() == 1) {
                    j = ((TLRPC.Dialog) ro6Var3.n(0)).id;
                } else {
                    j = 0;
                }
                m41.v(activity, null, frameLayout, m, j, i19, -115203550, -1, 1500, false, null).j();
                return;
            case 23:
                dk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 24:
                ((g99) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 25:
                g99 g99Var = (g99) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                g99Var.W4 = false;
                if (g99Var.X4 == null) {
                    g99Var.X4 = bitmap2;
                    g99Var.Y4 = iArr2;
                    g99Var.Z4 = i20;
                    return;
                }
                return;
            case 26:
                aa9 aa9Var = (aa9) this.c;
                ArrayList arrayList5 = aa9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str6 = (String) this.e;
                int i21 = this.b;
                int i22 = aa9Var.a;
                if ((message.flags & 1073741824) != 0) {
                    z99 c = aa9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        z99 z99Var = new z99();
                        z99Var.a = message.quick_reply_shortcut_id;
                        z99Var.d = message.id;
                        xa7 xa7Var = new xa7(i22, message, false, true);
                        z99Var.e = xa7Var;
                        xa7Var.r0(false);
                        if (str6 != null) {
                            z99Var.b = str6;
                            aa9Var.a(str6);
                        }
                        z99Var.e.l(i21, str6);
                        z99Var.f = 1;
                        arrayList5.add(z99Var);
                        for (int i23 = 0; i23 < arrayList5.size(); i23++) {
                            ((z99) arrayList5.get(i23)).c = i23;
                        }
                        wl7 a0 = wl7.a0(i22);
                        a0.a.b(new j09(a0, z99Var, (byte) 20));
                        ov7.f(i22).k(124, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            xa7 xa7Var2 = new xa7(i22, message, false, true);
                            c.e = xa7Var2;
                            xa7Var2.r0(false);
                            aa9Var.l();
                            ov7.f(i22).k(124, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            aa9Var.l();
                            ov7.f(i22).k(124, new Object[0]);
                        }
                    }
                }
                if (str6 == null && i21 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    wl7.a0(i22).m1(arrayList6, true, true, false, it3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = wkc.h(i22).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new xa7(i22, message, true, true));
                    ij7.s1(i22).A5(5, e8, arrayList7);
                    return;
                }
                return;
            case 27:
                ul9 ul9Var = (ul9) this.c;
                int i26 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                String str7 = (String) this.e;
                HashMap hashMap = ul9Var.n;
                HashMap hashMap2 = ul9Var.p;
                HashMap hashMap3 = ul9Var.o;
                ArrayList arrayList8 = ul9Var.i;
                ArrayList arrayList9 = ul9Var.h;
                ArrayList arrayList10 = ul9Var.g;
                qmc qmcVar = ul9Var.d;
                int i27 = ul9Var.a;
                ArrayList arrayList11 = ul9Var.e;
                if (i26 == ul9Var.B) {
                    ul9Var.A = -1;
                    if (!(tLObject3 instanceof TL_stars.resaleStarGifts)) {
                        ul9Var.y = false;
                        ul9Var.z = true;
                        if (qmcVar != null) {
                            qmcVar.a(Boolean.valueOf(TextUtils.isEmpty(str7)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject3;
                    ij7.s1(i27).k4(resalestargifts.users, false);
                    ij7.s1(i27).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str7)) {
                        arrayList11.clear();
                        ul9Var.v = 0;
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
                            if (p4b.A1(i27, tL_starGiftUnique2) || (ul9Var.w && s18.p(tL_starGiftUnique2))) {
                                ul9Var.v++;
                            } else {
                                arrayList11.add(tL_starGiftUnique2);
                            }
                        }
                        str7 = str8;
                        z2 = z6;
                    }
                    String str9 = str7;
                    boolean z7 = z2;
                    ul9Var.f = Math.max(arrayList11.size(), resalestargifts.count - ul9Var.v);
                    if (arrayList11.size() < ul9Var.f && !TextUtils.isEmpty(resalestargifts.next_offset)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    ul9Var.z = z3;
                    ul9Var.r = resalestargifts.next_offset;
                    ul9Var.y = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList13 = resalestargifts.attributes;
                    if (arrayList13 != null && !arrayList13.isEmpty()) {
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList8.clear();
                        arrayList10.addAll(a7b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList9.addAll(a7b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList8.addAll(a7b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        ul9Var.j = resalestargifts.attributes_hash;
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
                    if (qmcVar != null) {
                        qmcVar.a(Boolean.valueOf(z7));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                i5a.c(((i5a) this.c).getContext(), this.b, ((f5a) this.d).a.g(), (rxb) this.e);
                return;
            default:
                p6a p6aVar = (p6a) this.c;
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
                p6aVar.getMessagesStorage().e2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                bm.f3(new i09(p6aVar, message2, i29, (byte) 7));
                return;
        }
    }

    public la6(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 23;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    public la6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public la6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public la6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
