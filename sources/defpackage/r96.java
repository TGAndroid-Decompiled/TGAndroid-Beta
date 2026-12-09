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
public final class r96 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public r96(int i, hl4 hl4Var, hl7 hl7Var, ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = i;
        this.c = hl4Var;
        this.e = hl7Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        int i;
        zu2 zu2Var;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        long j;
        ?? r9 = 0;
        sa4 sa4Var = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                fa6 fa6Var = (fa6) this.c;
                int i2 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                hf9 hf9Var = fa6Var.j1;
                ArrayList arrayList = fa6Var.r2;
                arrayList.clear();
                ArrayList arrayList2 = fa6Var.q2;
                arrayList2.clear();
                arrayList.addAll((ArrayList) this.d);
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList2.add(tL_messages_inactiveChats.chats.get(i3));
                }
                fa6Var.z2 = false;
                fa6Var.A2.b(fa6Var.e2 + 4);
                int i4 = 0;
                while (true) {
                    if (i4 < hf9Var.getChildCount()) {
                        if (hf9Var.getChildAt(i4) instanceof da6) {
                            i = hf9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    } else {
                        i = 0;
                    }
                }
                fa6Var.s1();
                if (fa6Var.c2 >= 0 && i != 0) {
                    ((ra6) hf9Var.getLayoutManager()).g1(fa6Var.c2 + 1, i);
                }
                if (fa6Var.D2 == null) {
                    fa6Var.D2 = fa6.a1(fa6Var.Y1, fa6Var.a);
                }
                int max = Math.max(arrayList2.size(), fa6Var.D2.e);
                ca6 ca6Var = fa6Var.o2;
                if (ca6Var != null) {
                    ca6Var.j(max, false);
                    fa6Var.o2.setBagePosition(max / fa6Var.D2.f);
                    ca6 ca6Var2 = fa6Var.o2;
                    ca6Var2.I = true;
                    ca6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                sf6 sf6Var = (sf6) this.c;
                int i5 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!sf6Var.w) {
                    if (!sf6Var.F && i5 == sf6Var.E) {
                        if (tLObject instanceof Vector) {
                            if (!((Vector) tLObject).toIntArray().contains(Integer.valueOf(sf6Var.E))) {
                                sf6Var.x();
                            } else {
                                sf6Var.v();
                            }
                        } else if (tLObject instanceof TL_phone.groupCall) {
                            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                            xi7.s1(sf6Var.e).k4(groupcall.users, false);
                            xi7.s1(sf6Var.e).d4(groupcall.chats, false);
                            sf6Var.s = groupcall.call;
                            dv7.f(sf6Var.e).k(178, Long.valueOf(sf6Var.s.id));
                        } else if (tL_error != null) {
                            if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                                mf4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                                bm.f3(new qf6(sf6Var, (byte) 6));
                            } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                                bm.f3(new qf6(sf6Var, (byte) 7));
                            }
                        }
                    }
                    if (sf6Var.I) {
                        Runnable runnable = sf6Var.J;
                        if (runnable != null) {
                            bm.r(runnable);
                        }
                        qf6 qf6Var = new qf6(sf6Var, (byte) 8);
                        sf6Var.J = qf6Var;
                        bm.g3(qf6Var, 4000L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((kh6) this.c).f((hh6) this.d, null, true, this.b, (bg7) this.e);
                return;
            case 3:
                dy6 dy6Var = (dy6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i6 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = dy6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i6);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = dy6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 4:
                int i7 = this.b;
                gia giaVar = (gia) this.e;
                j37 j37Var = ((k57) this.c).b;
                j37Var.F0();
                p27 Q = j37Var.Q((IBinder) this.d);
                if (Q != null) {
                    zu2Var = (zu2) ((ot) j37Var.c).get(Q);
                } else {
                    zu2Var = null;
                }
                if (zu2Var != null) {
                    r9 = zu2Var.b;
                }
                if (r9 != 0) {
                    synchronized (r9.c) {
                        jga jgaVar = (jga) ((ot) r9.d).remove(Integer.valueOf(i7));
                        if (jgaVar != null) {
                            if (jgaVar.r.getClass() == gia.class) {
                                jgaVar.l(giaVar);
                            } else {
                                ood.f("SequencedFutureManager", "Type mismatch, expected " + jgaVar.r.getClass() + ", but was " + gia.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                g57 g57Var = (g57) this.e;
                int i8 = this.b;
                p27 Q2 = ((k57) this.c).b.Q((IBinder) this.d);
                if (Q2 != null) {
                    g57Var.a(Q2, i8);
                    return;
                }
                return;
            case 6:
                ((xi7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((xi7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((xi7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((xi7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                xi7 xi7Var = (xi7) this.c;
                wn6 wn6Var = (wn6) this.d;
                wn6 wn6Var2 = (wn6) this.e;
                int i9 = this.b;
                xi7Var.O1 = false;
                if (wn6Var == null && wn6Var2 == null) {
                    xi7Var.P1 = 0;
                    xi7Var.Q1 = null;
                    xi7Var.R1 = null;
                    return;
                }
                xi7Var.P1 = i9;
                xi7Var.Q1 = wn6Var;
                xi7Var.R1 = wn6Var2;
                if (xi7Var.S1 != null) {
                    Utilities.d.a(xi7Var.S1);
                    xi7Var.S1 = null;
                }
                if (!xi7Var.G(false)) {
                    xi7Var.S1 = new kg7(xi7Var, (byte) 5);
                    Utilities.d.c(xi7Var.S1, Math.abs(xi7Var.getConnectionsManager().getCurrentTime() - xi7Var.P1) * 1000);
                    return;
                }
                return;
            case 11:
                xi7 xi7Var2 = (xi7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i10 = this.b;
                ai7 ai7Var = (ai7) this.e;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates) {
                    TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                    xi7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                    xi7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                    SparseArray sparseArray = xi7Var2.f0;
                    ?? obj = new Object();
                    obj.a = false;
                    obj.b = System.currentTimeMillis();
                    obj.c = tL_chatlists_chatlistUpdates;
                    sparseArray.put(i10, obj);
                    xi7Var2.getNotificationCenter().k(334, Integer.valueOf(i10));
                    return;
                }
                ai7Var.a = false;
                return;
            case 12:
                ml7 ml7Var = (ml7) this.c;
                ?? r2 = this.b;
                TLRPC.messages_BotResults messages_botresults = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        ml7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = ml7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{messages_botresults});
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
                                            ml7Var.p(e, true);
                                            messages_botresults = messages_botresults;
                                            r2.dispose();
                                            r4.run(messages_botresults, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            ml7Var.p(e, true);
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
                ((zs7) this.c).i1((TLObject) this.d, (vs7) this.e, this.b);
                return;
            case 14:
                zs7.I0(this.b, (hl4) this.c, (hl7) this.e, (ArrayList) this.d);
                return;
            case 15:
                int i11 = this.b;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                ut7 ut7Var = (ut7) this.e;
                boolean z2 = ((TLObject) this.c) instanceof TLRPC.TL_boolTrue;
                if (z2) {
                    ArrayList<Integer> arrayList3 = tL_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = qt7.f(i11);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList3);
                        qt7.e(i11).r(i11);
                    }
                }
                ut7Var.a(Boolean.valueOf(z2));
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i12 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (view instanceof evb) {
                    String M0 = kh6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                    if (i12 >= 0 && i12 < arrayList4.size()) {
                        ((kx7) arrayList4.get(i12)).f = M0;
                    }
                    ((evb) view).c(kh6.M0(2131743202, "Vibrate"), M0, true, true);
                    return;
                }
                notificationsCustomSettingsActivity.q0(true);
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                zw0 zw0Var = (zw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i13 = this.b;
                ny7.a = null;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (zw0Var != null) {
                        boolean z3 = zw0.R0;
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
                        ConnectionsManager.getInstance(i13).sendRequest(tL_messages_declineUrlAuth, null);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                int i14 = this.b;
                ((tza) this.c).run();
                b18.w(tL_starGiftUnique, kh6.a0(null, null, 2131749457, (String) this.e));
                String str3 = tL_starGiftUnique.slug;
                if (!TextUtils.isEmpty(str3)) {
                    bm.g3(new ex1(i14, 0, 0L, str3, false), b18.b[0]);
                    return;
                }
                return;
            case 19:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str4 = (String) this.e;
                int i15 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131747311, null);
                alertDialog$Builder.a.U = kh6.M0(2131747312, null);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new zn(passkeysActivity, passkey, str4, i15, (byte) 6));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                int i16 = this.b;
                zkc zkcVar = (zkc) this.e;
                de deVar = new de(3, null, (Context) this.c);
                deVar.r(500L);
                deVar.setOnCancelListener(new yq2(i16, ConnectionsManager.getInstance(i16).sendRequestTyped((TL_account.registerPasskey) this.d, new tc((byte) 0), new lg7(deVar, zkcVar, (byte) 6)), zkcVar, (byte) 1));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                zs5 zs5Var = (zs5) this.d;
                int i17 = this.b;
                String str5 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    try {
                        ra4 ra4Var = new ra4(a.b);
                        ra4Var.g(0);
                        ra4Var.f(0);
                        ra4Var.b = false;
                        sa4Var = ra4Var.a();
                        if (sa4Var.c.k()) {
                            xo3 xo3Var = new xo3((byte) 4);
                            Bitmap bitmap = zs5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            xo3Var.d = bitmap;
                            zd0 zd0Var = (zd0) xo3Var.b;
                            zd0Var.a = width;
                            zd0Var.b = height;
                            zd0Var.c = i17;
                            if (sa4Var.h(xo3Var).size() != 0) {
                                z = true;
                            }
                            bm.f3(new ox6(photoViewer, str5, z, (byte) 14));
                        } else {
                            if (o21.a) {
                                mf4.d("face detection is not operational");
                            }
                            bm.f3(new wd8(photoViewer, zs5Var, str5, (byte) 4));
                        }
                    } catch (Exception e7) {
                        mf4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    sa4Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r9.d();
                    }
                    throw th4;
                }
            case 22:
                FrameLayout frameLayout = (FrameLayout) this.d;
                wn6 wn6Var3 = (wn6) this.e;
                int i18 = this.b;
                Activity activity = ((pj8) this.c).S2.E;
                int m = wn6Var3.m();
                if (wn6Var3.m() == 1) {
                    j = ((TLRPC.Dialog) wn6Var3.n(0)).id;
                } else {
                    j = 0;
                }
                m41.v(activity, null, frameLayout, m, j, i18, -115203550, -1, 1500, false, null).j();
                return;
            case 23:
                dk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 24:
                ((o89) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 25:
                o89 o89Var = (o89) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i19 = this.b;
                o89Var.W4 = false;
                if (o89Var.X4 == null) {
                    o89Var.X4 = bitmap2;
                    o89Var.Y4 = iArr2;
                    o89Var.Z4 = i19;
                    return;
                }
                return;
            case 26:
                i99 i99Var = (i99) this.c;
                ArrayList arrayList5 = i99Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str6 = (String) this.e;
                int i20 = this.b;
                int i21 = i99Var.a;
                if ((message.flags & 1073741824) != 0) {
                    h99 c = i99Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        h99 h99Var = new h99();
                        h99Var.a = message.quick_reply_shortcut_id;
                        h99Var.d = message.id;
                        pa7 pa7Var = new pa7(i21, message, false, true);
                        h99Var.e = pa7Var;
                        pa7Var.r0(false);
                        if (str6 != null) {
                            h99Var.b = str6;
                            i99Var.a(str6);
                        }
                        h99Var.e.l(i20, str6);
                        h99Var.f = 1;
                        arrayList5.add(h99Var);
                        for (int i22 = 0; i22 < arrayList5.size(); i22++) {
                            ((h99) arrayList5.get(i22)).c = i22;
                        }
                        ml7 a0 = ml7.a0(i21);
                        a0.a.b(new rz8(a0, h99Var, (byte) 20));
                        dv7.f(i21).k(124, new Object[0]);
                    } else {
                        int i23 = c.d;
                        int i24 = message.id;
                        if (i23 == i24) {
                            c.d = i24;
                            pa7 pa7Var2 = new pa7(i21, message, false, true);
                            c.e = pa7Var2;
                            pa7Var2.r0(false);
                            i99Var.l();
                            dv7.f(i21).k(124, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            i99Var.l();
                            dv7.f(i21).k(124, new Object[0]);
                        }
                    }
                }
                if (str6 == null && i20 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    ml7.a0(i21).l1(arrayList6, true, true, false, ws3.q(i21).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = njc.h(i21).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new pa7(i21, message, true, true));
                    xi7.s1(i21).A5(5, e8, arrayList7);
                    return;
                }
                return;
            case 27:
                m4a.c(((m4a) this.c).getContext(), this.b, ((j4a) this.d).a.g(), (iwb) this.e);
                return;
            case 28:
                t5a t5aVar = (t5a) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i25 = this.b;
                TLRPC.MessageAction messageAction = message2.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                t5aVar.getMessagesStorage().d2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                bm.f3(new qz8(t5aVar, message2, i25, (byte) 7));
                return;
            default:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                hv0 hv0Var = (hv0) this.d;
                int i26 = this.b;
                TLRPC.User user = (TLRPC.User) this.e;
                if (userFull == null) {
                    hv0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    oka.b(i26, user, userFull, hv0Var);
                    return;
                }
        }
    }

    public r96(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 23;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    public r96(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public r96(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public r96(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
