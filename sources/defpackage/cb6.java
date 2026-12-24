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
import org.telegram.tlgen.TLMethod_account_registerPasskey;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_messages_declineUrlAuth;
import org.telegram.tlgen.TLMethod_messages_getHistory;
import org.telegram.tlgen.TLMethod_messages_getPeerDialogs;
import org.telegram.tlgen.TLMethod_messages_getReplies;
import org.telegram.tlgen.TLMethod_messages_getSavedHistory;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
public final class cb6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cb6(int i, TLRPC.TL_error tL_error, e eVar, TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tLMethod_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        dv0 dv0Var = (dv0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            dv0Var.a(Boolean.FALSE, "cancelled");
        } else {
            wna.b(this.b, user, userFull, dv0Var);
        }
    }

    @Override
    public final void run() {
        int i;
        iv2 iv2Var;
        TLObject tLObject;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        ?? r10 = 0;
        fb4 fb4Var = null;
        int i2 = 0;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                qb6 qb6Var = (qb6) this.c;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                bi9 bi9Var = qb6Var.j1;
                ArrayList arrayList = qb6Var.r2;
                arrayList.clear();
                ArrayList arrayList2 = qb6Var.q2;
                arrayList2.clear();
                arrayList.addAll((ArrayList) this.d);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.add(tL_messages_inactiveChats.chats.get(i4));
                }
                qb6Var.z2 = false;
                qb6Var.A2.b(qb6Var.e2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 < bi9Var.getChildCount()) {
                        if (bi9Var.getChildAt(i5) instanceof ob6) {
                            i = bi9Var.getChildAt(i5).getTop();
                        } else {
                            i5++;
                        }
                    } else {
                        i = 0;
                    }
                }
                qb6Var.t1();
                if (qb6Var.c2 >= 0 && i != 0) {
                    ((cc6) bi9Var.getLayoutManager()).g1(qb6Var.c2 + 1, i);
                }
                if (qb6Var.D2 == null) {
                    qb6Var.D2 = qb6.b1(qb6Var.Y1, qb6Var.a);
                }
                int max = Math.max(arrayList2.size(), qb6Var.D2.e);
                nb6 nb6Var = qb6Var.o2;
                if (nb6Var != null) {
                    nb6Var.j(max, false);
                    qb6Var.o2.setBagePosition(max / qb6Var.D2.f);
                    nb6 nb6Var2 = qb6Var.o2;
                    nb6Var2.I = true;
                    nb6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                eh6 eh6Var = (eh6) this.c;
                int i6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!eh6Var.w) {
                    if (!eh6Var.F && i6 == eh6Var.E) {
                        if (tLObject2 instanceof Vector) {
                            if (!((Vector) tLObject2).toIntArray().contains(Integer.valueOf(eh6Var.E))) {
                                eh6Var.x();
                            } else {
                                eh6Var.v();
                            }
                        } else if (tLObject2 instanceof TL_phone.groupCall) {
                            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                            pk7.u1(eh6Var.e).m4(groupcall.users, false);
                            pk7.u1(eh6Var.e).f4(groupcall.chats, false);
                            eh6Var.s = groupcall.call;
                            xw7.f(eh6Var.e).k(178, Long.valueOf(eh6Var.s.id));
                        } else if (tL_error != null) {
                            if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                                zf4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                                bm.g3(new ch6(eh6Var, (byte) 6));
                            } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                                bm.g3(new ch6(eh6Var, (byte) 7));
                            }
                        }
                    }
                    if (eh6Var.I) {
                        Runnable runnable = eh6Var.J;
                        if (runnable != null) {
                            bm.r(runnable);
                        }
                        ch6 ch6Var = new ch6(eh6Var, (byte) 8);
                        eh6Var.J = ch6Var;
                        bm.h3(ch6Var, 4000L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((wi6) this.c).f((ti6) this.d, null, true, this.b, (vh7) this.e);
                return;
            case 3:
                uz6 uz6Var = (uz6) this.c;
                ?? r2 = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (r2 != null) {
                        SQLitePreparedStatement executeFast = uz6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(r2.getObjectSize());
                        r2.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i7);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = uz6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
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
                mla mlaVar = (mla) this.e;
                b57 b57Var = ((c77) this.c).b;
                b57Var.C0();
                g47 N = b57Var.N((IBinder) this.d);
                if (N != null) {
                    iv2Var = (iv2) ((pt) b57Var.c).get(N);
                } else {
                    iv2Var = null;
                }
                if (iv2Var != null) {
                    r10 = iv2Var.b;
                }
                if (r10 != 0) {
                    synchronized (r10.c) {
                        ija ijaVar = (ija) ((pt) r10.d).remove(Integer.valueOf(i8));
                        if (ijaVar != null) {
                            if (ijaVar.r.getClass() == mla.class) {
                                ijaVar.l(mlaVar);
                            } else {
                                rtd.f("SequencedFutureManager", "Type mismatch, expected " + ijaVar.r.getClass() + ", but was " + mla.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                y67 y67Var = (y67) this.e;
                int i9 = this.b;
                g47 N2 = ((c77) this.c).b.N((IBinder) this.d);
                if (N2 != null) {
                    y67Var.a(N2, i9);
                    return;
                }
                return;
            case 6:
                ((pk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((pk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((pk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((pk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                pk7 pk7Var = (pk7) this.c;
                kp6 kp6Var = (kp6) this.d;
                kp6 kp6Var2 = (kp6) this.e;
                int i10 = this.b;
                pk7Var.O1 = false;
                if (kp6Var == null && kp6Var2 == null) {
                    pk7Var.P1 = 0;
                    pk7Var.Q1 = null;
                    pk7Var.R1 = null;
                    return;
                }
                pk7Var.P1 = i10;
                pk7Var.Q1 = kp6Var;
                pk7Var.R1 = kp6Var2;
                if (pk7Var.S1 != null) {
                    Utilities.d.a(pk7Var.S1);
                    pk7Var.S1 = null;
                }
                if (!pk7Var.G(false)) {
                    pk7Var.S1 = new ai7(pk7Var, (byte) 6);
                    Utilities.d.c(pk7Var.S1, Math.abs(pk7Var.getConnectionsManager().getCurrentTime() - pk7Var.P1) * 1000);
                    return;
                }
                return;
            case 11:
                pk7 pk7Var2 = (pk7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i11 = this.b;
                rj7 rj7Var = (rj7) this.e;
                if (tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates) {
                    TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                    pk7Var2.f4(tL_chatlists_chatlistUpdates.chats, false);
                    pk7Var2.m4(tL_chatlists_chatlistUpdates.users, false);
                    SparseArray sparseArray = pk7Var2.f0;
                    ?? obj = new Object();
                    obj.a = false;
                    obj.b = System.currentTimeMillis();
                    obj.c = tL_chatlists_chatlistUpdates;
                    sparseArray.put(i11, obj);
                    pk7Var2.getNotificationCenter().k(337, Integer.valueOf(i11));
                    return;
                }
                rj7Var.a = false;
                return;
            case 12:
                en7 en7Var = (en7) this.c;
                ?? r22 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        en7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r22).stepThis().dispose();
                        r22 = en7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
                        try {
                            try {
                                if (r22.next()) {
                                    try {
                                        byteBufferValue = r22.byteBufferValue(0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        tLObject = null;
                                    }
                                    if (byteBufferValue != null) {
                                        int readInt32 = byteBufferValue.readInt32(false);
                                        if (readInt32 == 911761060) {
                                            tLObject = TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false);
                                        } else {
                                            tLObject = TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                        }
                                        try {
                                            byteBufferValue.reuse();
                                        } catch (Exception e3) {
                                            e = e3;
                                            try {
                                                en7Var.p(e, true);
                                                r22.dispose();
                                                r4.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                en7Var.p(e, true);
                                                r4.run(tLObject, null);
                                                if (r22 != 0) {
                                                    r22.dispose();
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        r22.dispose();
                                        r4.run(tLObject, null);
                                        return;
                                    }
                                }
                                tLObject = null;
                                r22.dispose();
                                r4.run(tLObject, null);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                r3 = 0;
                                r4.run(r3, null);
                                if (r22 != 0) {
                                    r22.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            tLObject = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e6) {
                    e = e6;
                    r22 = 0;
                    tLObject = null;
                } catch (Throwable th3) {
                    th = th3;
                    r22 = 0;
                    r3 = 0;
                }
            case 13:
                int i12 = this.b;
                TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = (TLMethod_feed_setInterestCategories) this.d;
                ov7 ov7Var = (ov7) this.e;
                boolean z5 = ((TLObject) this.c) instanceof TLRPC.TL_boolTrue;
                if (z5) {
                    ArrayList<Integer> arrayList3 = tLMethod_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = kv7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList3);
                        kv7.e(i12).r(i12);
                    }
                }
                ov7Var.a(Boolean.valueOf(z5));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (view instanceof fzb) {
                    String M0 = wi6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                    if (i13 >= 0 && i13 < arrayList4.size()) {
                        ((dz7) arrayList4.get(i13)).f = M0;
                    }
                    ((fzb) view).c(wi6.M0(2131743091, "Vibrate"), M0, true, true);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                vw0 vw0Var = (vw0) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                h08.a = null;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (vw0Var != null) {
                        boolean z6 = vw0.R0;
                        try {
                            jSONObject = new JSONObject();
                        } catch (Exception unused) {
                            jSONObject = null;
                        }
                        vw0Var.v("oauth_result_failed", jSONObject);
                    }
                    if (tLMethod_messages_requestUrlAuth != null && !TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                        TLMethod_messages_declineUrlAuth tLMethod_messages_declineUrlAuth = new TLMethod_messages_declineUrlAuth();
                        tLMethod_messages_declineUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
                        ConnectionsManager.getInstance(i14).sendRequest(tLMethod_messages_declineUrlAuth, null);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                int i15 = this.b;
                ((y2b) this.c).run();
                l38.x(tL_starGiftUnique, wi6.a0(null, null, 2131749403, (String) this.e), null);
                String str3 = tL_starGiftUnique.slug;
                if (!TextUtils.isEmpty(str3)) {
                    bm.h3(new uw1(i15, 0, 0L, str3, false), l38.b[0]);
                    return;
                }
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str4 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = wi6.M0(2131747238, null);
                alertDialog$Builder.a.U = wi6.M0(2131747239, null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new ao(passkeysActivity, passkey, str4, i16, (byte) 6));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                int i17 = this.b;
                vpc vpcVar = (vpc) this.e;
                de deVar = new de(3, null, (Context) this.c);
                deVar.r(500L);
                deVar.setOnCancelListener(new hr2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped((TLMethod_account_registerPasskey) this.d, new tc((byte) 0), new ji7(deVar, vpcVar, (byte) 6)), vpcVar, (byte) 1));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                iu5 iu5Var = (iu5) this.d;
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
                            ue3 ue3Var = new ue3((byte) 5);
                            Bitmap bitmap = iu5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            ue3Var.d = bitmap;
                            ae0 ae0Var = (ae0) ue3Var.b;
                            ae0Var.a = width;
                            ae0Var.b = height;
                            ae0Var.c = i18;
                            if (fb4Var.h(ue3Var).size() != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bm.g3(new kz6(photoViewer, str5, z, (byte) 13));
                        } else {
                            if (l21.a) {
                                zf4.d("face detection is not operational");
                            }
                            bm.g3(new w38(photoViewer, iu5Var, str5, (byte) 14));
                        }
                    } catch (Exception e7) {
                        zf4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    fb4Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r10.d();
                    }
                    throw th4;
                }
            case 20:
                FrameLayout frameLayout = (FrameLayout) this.d;
                kp6 kp6Var3 = (kp6) this.e;
                int i19 = this.b;
                Activity activity = ((dm8) this.c).S2.E;
                int m = kp6Var3.m();
                if (kp6Var3.m() == 1) {
                    j = ((TLRPC.Dialog) kp6Var3.n(0)).id;
                } else {
                    j = 0;
                }
                j41.v(activity, null, frameLayout, m, j, i19, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                dk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLMethod_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((hb9) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                hb9 hb9Var = (hb9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                hb9Var.W4 = false;
                if (hb9Var.X4 == null) {
                    hb9Var.X4 = bitmap2;
                    hb9Var.Y4 = iArr2;
                    hb9Var.Z4 = i20;
                    return;
                }
                return;
            case 24:
                bc9 bc9Var = (bc9) this.c;
                ArrayList arrayList5 = bc9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str6 = (String) this.e;
                int i21 = this.b;
                int i22 = bc9Var.a;
                if ((message.flags & 1073741824) != 0) {
                    ac9 c = bc9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        ac9 ac9Var = new ac9();
                        ac9Var.a = message.quick_reply_shortcut_id;
                        ac9Var.d = message.id;
                        fc7 fc7Var = new fc7(i22, message, false, true);
                        ac9Var.e = fc7Var;
                        fc7Var.s0(false);
                        if (str6 != null) {
                            ac9Var.b = str6;
                            bc9Var.a(str6);
                        }
                        ac9Var.e.l(i21, str6);
                        ac9Var.f = 1;
                        arrayList5.add(ac9Var);
                        for (int i23 = 0; i23 < arrayList5.size(); i23++) {
                            ((ac9) arrayList5.get(i23)).c = i23;
                        }
                        en7 a0 = en7.a0(i22);
                        a0.a.b(new d09(a0, ac9Var, (byte) 26));
                        xw7.f(i22).k(124, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            fc7 fc7Var2 = new fc7(i22, message, false, true);
                            c.e = fc7Var2;
                            fc7Var2.s0(false);
                            bc9Var.l();
                            xw7.f(i22).k(124, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            bc9Var.l();
                            xw7.f(i22).k(124, new Object[0]);
                        }
                    }
                }
                if (str6 == null && i21 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    en7.a0(i22).n1(arrayList6, true, true, false, ot3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = znc.h(i22).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new fc7(i22, message, true, true));
                    pk7.u1(i22).C5(5, e8, arrayList7);
                    return;
                }
                return;
            case 25:
                wn9 wn9Var = (wn9) this.c;
                int i26 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str7 = (String) this.e;
                HashMap hashMap = wn9Var.o;
                HashMap hashMap2 = wn9Var.q;
                HashMap hashMap3 = wn9Var.p;
                ArrayList arrayList8 = wn9Var.j;
                ArrayList arrayList9 = wn9Var.i;
                ArrayList arrayList10 = wn9Var.h;
                cqc cqcVar = wn9Var.d;
                int i27 = wn9Var.a;
                ArrayList arrayList11 = wn9Var.e;
                if (i26 == wn9Var.C) {
                    wn9Var.B = -1;
                    if (!(tLObject4 instanceof TL_stars.resaleStarGifts)) {
                        wn9Var.z = false;
                        wn9Var.A = true;
                        if (cqcVar != null) {
                            cqcVar.a(Boolean.valueOf(TextUtils.isEmpty(str7)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    pk7.u1(i27).m4(resalestargifts.users, false);
                    pk7.u1(i27).f4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str7)) {
                        arrayList11.clear();
                        wn9Var.g = 0;
                        wn9Var.w = 0;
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
                        boolean z7 = z2;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift2;
                            if (o6b.D1(i27, tL_starGiftUnique2) || (wn9Var.x && l38.p(tL_starGiftUnique2))) {
                                wn9Var.w++;
                            } else {
                                arrayList11.add(tL_starGiftUnique2);
                            }
                        }
                        str7 = str8;
                        z2 = z7;
                    }
                    String str9 = str7;
                    boolean z8 = z2;
                    wn9Var.f = Math.max(arrayList11.size(), resalestargifts.count - wn9Var.w);
                    if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                        wn9Var.g = resalestargifts.unlisted_count;
                    }
                    if (arrayList11.size() < wn9Var.f && !TextUtils.isEmpty(resalestargifts.next_offset)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    wn9Var.A = z3;
                    wn9Var.s = resalestargifts.next_offset;
                    wn9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList13 = resalestargifts.attributes;
                    if (arrayList13 != null && !arrayList13.isEmpty()) {
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList8.clear();
                        arrayList10.addAll(a9b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList9.addAll(a9b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList8.addAll(a9b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        wn9Var.k = resalestargifts.attributes_hash;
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
                    if (cqcVar != null) {
                        cqcVar.a(Boolean.valueOf(z8));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                k7a.c(((k7a) this.c).getContext(), this.b, ((h7a) this.d).a.g(), (k0c) this.e);
                return;
            case 27:
                q8a q8aVar = (q8a) this.c;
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
                q8aVar.getMessagesStorage().f2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                bm.g3(new b29(q8aVar, message2, i29, (byte) 7));
                return;
            case 28:
                a();
                return;
            default:
                goa goaVar = (goa) this.c;
                coa coaVar = (coa) this.e;
                int i30 = this.b;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = goaVar.c;
                if (coaVar != null) {
                    z4 = true;
                }
                goaVar.d = z4;
                if (z4 && i30 >= 0 && i30 < arrayList16.size()) {
                    goaVar.a++;
                    ((foa) arrayList16.get(i30)).c++;
                    goaVar.g.edit().putInt(nu9.k(i30, "score"), ((foa) arrayList16.get(i30)).c).putInt("scoreall", goaVar.a).apply();
                    goaVar.i = null;
                } else {
                    goaVar.i = arrayList15;
                }
                goaVar.e.a(coaVar);
                return;
        }
    }

    public cb6(goa goaVar, coa coaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = goaVar;
        this.e = coaVar;
        this.b = i;
        this.d = arrayList;
    }

    public cb6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public cb6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public cb6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
