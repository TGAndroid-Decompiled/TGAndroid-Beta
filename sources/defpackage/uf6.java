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
public final class uf6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public uf6(int i, pp4 pp4Var, nr7 nr7Var, ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = i;
        this.c = pp4Var;
        this.e = nr7Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        int i;
        qw2 qw2Var;
        TLObject tLObject;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        ?? r10 = 0;
        ve4 ve4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ig6 ig6Var = (ig6) this.c;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                bn9 bn9Var = ig6Var.m1;
                ArrayList arrayList = ig6Var.u2;
                arrayList.clear();
                ArrayList arrayList2 = ig6Var.t2;
                arrayList2.clear();
                arrayList.addAll((ArrayList) this.d);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.add(tL_messages_inactiveChats.chats.get(i4));
                }
                ig6Var.C2 = false;
                ig6Var.D2.b(ig6Var.h2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 < bn9Var.getChildCount()) {
                        if (bn9Var.getChildAt(i5) instanceof gg6) {
                            i = bn9Var.getChildAt(i5).getTop();
                        } else {
                            i5++;
                        }
                    } else {
                        i = 0;
                    }
                }
                ig6Var.s1();
                if (ig6Var.f2 >= 0 && i != 0) {
                    ((ug6) bn9Var.getLayoutManager()).g1(ig6Var.f2 + 1, i);
                }
                if (ig6Var.G2 == null) {
                    ig6Var.G2 = ig6.a1(ig6Var.b2, ig6Var.a);
                }
                int max = Math.max(arrayList2.size(), ig6Var.G2.b);
                fg6 fg6Var = ig6Var.r2;
                if (fg6Var != null) {
                    fg6Var.j(max, false);
                    ig6Var.r2.setBagePosition(max / ig6Var.G2.c);
                    fg6 fg6Var2 = ig6Var.r2;
                    fg6Var2.L = true;
                    fg6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                wl6 wl6Var = (wl6) this.c;
                int i6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!wl6Var.w) {
                    if (!wl6Var.I && i6 == wl6Var.H) {
                        if (tLObject2 instanceof Vector) {
                            if (!((Vector) tLObject2).toIntArray().contains(Integer.valueOf(wl6Var.H))) {
                                wl6Var.x();
                            } else {
                                wl6Var.v();
                            }
                        } else if (tLObject2 instanceof TL_phone.groupCall) {
                            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                            ep7.s1(wl6Var.e).k4(groupcall.users, false);
                            ep7.s1(wl6Var.e).d4(groupcall.chats, false);
                            wl6Var.s = groupcall.call;
                            v18.f(wl6Var.e).k(178, Long.valueOf(wl6Var.s.id));
                        } else if (tL_error != null) {
                            if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                                pj4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                                cm.f3(new ul6(wl6Var, (byte) 6));
                            } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                                cm.f3(new ul6(wl6Var, (byte) 7));
                            }
                        }
                    }
                    if (wl6Var.L) {
                        Runnable runnable = wl6Var.M;
                        if (runnable != null) {
                            cm.r(runnable);
                        }
                        ul6 ul6Var = new ul6(wl6Var, (byte) 8);
                        wl6Var.M = ul6Var;
                        cm.g3(ul6Var, 4000L);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((on6) this.c).f((ln6) this.d, null, true, this.b, (hm7) this.e);
                return;
            case 3:
                l47 l47Var = (l47) this.c;
                ?? r2 = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (r2 != null) {
                        SQLitePreparedStatement executeFast = l47Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = l47Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 4:
                int i8 = this.b;
                lra lraVar = (lra) this.e;
                p97 p97Var = ((pb7) this.c).b;
                p97Var.H0();
                v87 Q = p97Var.Q((IBinder) this.d);
                if (Q != null) {
                    qw2Var = (qw2) ((rt) p97Var.c).get(Q);
                } else {
                    qw2Var = null;
                }
                if (qw2Var != null) {
                    r10 = qw2Var.b;
                }
                if (r10 != 0) {
                    synchronized (r10.c) {
                        jpa jpaVar = (jpa) ((rt) r10.d).remove(Integer.valueOf(i8));
                        if (jpaVar != null) {
                            if (jpaVar.r.getClass() == lra.class) {
                                jpaVar.l(lraVar);
                            } else {
                                v0e.g("SequencedFutureManager", "Type mismatch, expected " + jpaVar.r.getClass() + ", but was " + lra.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                lb7 lb7Var = (lb7) this.e;
                int i9 = this.b;
                v87 Q2 = ((pb7) this.c).b.Q((IBinder) this.d);
                if (Q2 != null) {
                    lb7Var.a(Q2, i9);
                    return;
                }
                return;
            case 6:
                ((ep7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((ep7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((ep7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((ep7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                ep7 ep7Var = (ep7) this.c;
                cu6 cu6Var = (cu6) this.d;
                cu6 cu6Var2 = (cu6) this.e;
                int i10 = this.b;
                ep7Var.R1 = false;
                if (cu6Var == null && cu6Var2 == null) {
                    ep7Var.S1 = 0;
                    ep7Var.T1 = null;
                    ep7Var.U1 = null;
                    return;
                }
                ep7Var.S1 = i10;
                ep7Var.T1 = cu6Var;
                ep7Var.U1 = cu6Var2;
                if (ep7Var.V1 != null) {
                    Utilities.d.a(ep7Var.V1);
                    ep7Var.V1 = null;
                }
                if (!ep7Var.G(false)) {
                    ep7Var.V1 = new pm7(ep7Var, (byte) 5);
                    Utilities.d.c(ep7Var.V1, Math.abs(ep7Var.getConnectionsManager().getCurrentTime() - ep7Var.S1) * 1000);
                    return;
                }
                return;
            case 11:
                ep7 ep7Var2 = (ep7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i11 = this.b;
                go7 go7Var = (go7) this.e;
                if (tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates) {
                    TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                    ep7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                    ep7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                    SparseArray sparseArray = ep7Var2.i0;
                    ?? obj = new Object();
                    obj.a = false;
                    obj.b = System.currentTimeMillis();
                    obj.c = tL_chatlists_chatlistUpdates;
                    sparseArray.put(i11, obj);
                    ep7Var2.getNotificationCenter().k(334, Integer.valueOf(i11));
                    return;
                }
                go7Var.a = false;
                return;
            case 12:
                sr7 sr7Var = (sr7) this.c;
                ?? r22 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        sr7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r22).stepThis().dispose();
                        r22 = sr7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
                    } catch (Throwable th) {
                        th = th;
                    }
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
                                            sr7Var.p(e, true);
                                            r22.dispose();
                                            r4.run(tLObject, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sr7Var.p(e, true);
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
                        } catch (Exception e5) {
                            e = e5;
                            tLObject = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = 0;
                        r4.run(r3, null);
                        if (r22 != 0) {
                            r22.dispose();
                        }
                        throw th;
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
                ((pz7) this.c).q1((TLObject) this.d, (lz7) this.e, this.b);
                return;
            case 14:
                pz7.Q0(this.b, (pp4) this.c, (nr7) this.e, (ArrayList) this.d);
                return;
            case 15:
                int i12 = this.b;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                l08 l08Var = (l08) this.e;
                boolean z4 = ((TLObject) this.c) instanceof TLRPC.TL_boolTrue;
                if (z4) {
                    ArrayList<Integer> arrayList3 = tL_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = h08.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList3);
                        h08.e(i12).r(i12);
                    }
                }
                l08Var.a(Boolean.valueOf(z4));
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (view instanceof z4c) {
                    String M0 = on6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                    if (i13 >= 0 && i13 < arrayList4.size()) {
                        ((b48) arrayList4.get(i13)).f = M0;
                    }
                    ((z4c) view).c(on6.M0(2131743136, "Vibrate"), M0, true, true);
                    return;
                }
                notificationsCustomSettingsActivity.x0(true);
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                nx0 nx0Var = (nx0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                e58.a = null;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (nx0Var != null) {
                        boolean z5 = nx0.U0;
                        try {
                            jSONObject = new JSONObject();
                        } catch (Exception unused) {
                            jSONObject = null;
                        }
                        nx0Var.v("oauth_result_failed", jSONObject);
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
                ((u8b) this.c).run();
                j88.x(tL_starGiftUnique, on6.a0(null, null, 2131749416, (String) this.e), null);
                String str3 = tL_starGiftUnique.slug;
                if (!TextUtils.isEmpty(str3)) {
                    cm.g3(new vx1(i15, 0, 0L, str3, false), j88.b[0]);
                    return;
                }
                return;
            case 19:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str4 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131747251, null);
                alertDialog$Builder.a.X = on6.M0(2131747252, null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new bo(passkeysActivity, passkey, str4, i16, (byte) 6));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                int i17 = this.b;
                rvc rvcVar = (rvc) this.e;
                ee eeVar = new ee(3, null, (Context) this.c);
                eeVar.r(500L);
                eeVar.setOnCancelListener(new os2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped((TL_account.registerPasskey) this.d, new tc((byte) 0), new tm7(eeVar, rvcVar, (byte) 6)), rvcVar, (byte) 1));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                sy5 sy5Var = (sy5) this.d;
                int i18 = this.b;
                String str5 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    try {
                        ue4 ue4Var = new ue4(a.b);
                        ue4Var.g(0);
                        ue4Var.f(0);
                        ue4Var.b = false;
                        ve4Var = ue4Var.a();
                        if (ve4Var.c.k()) {
                            re3 re3Var = new re3((byte) 8);
                            Bitmap bitmap = sy5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            re3Var.d = bitmap;
                            le0 le0Var = (le0) re3Var.b;
                            le0Var.a = width;
                            le0Var.b = height;
                            le0Var.c = i18;
                            if (ve4Var.h(re3Var).size() != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            cm.f3(new w37(photoViewer, str5, z, (byte) 14));
                        } else {
                            if (g31.a) {
                                pj4.d("face detection is not operational");
                            }
                            cm.f3(new yf8(photoViewer, sy5Var, str5, (byte) 10));
                        }
                    } catch (Exception e7) {
                        pj4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    ve4Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r10.d();
                    }
                    throw th4;
                }
            case 22:
                FrameLayout frameLayout = (FrameLayout) this.d;
                cu6 cu6Var3 = (cu6) this.e;
                int i19 = this.b;
                Activity activity = ((dr8) this.c).V2.H;
                int m = cu6Var3.m();
                if (cu6Var3.m() == 1) {
                    j = ((TLRPC.Dialog) cu6Var3.n(0)).id;
                } else {
                    j = 0;
                }
                d51.v(activity, null, frameLayout, m, j, i19, -115203550, -1, 1500, false, null).j();
                return;
            case 23:
                ek.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 24:
                ((hg9) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 25:
                hg9 hg9Var = (hg9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                hg9Var.Z4 = false;
                if (hg9Var.a5 == null) {
                    hg9Var.a5 = bitmap2;
                    hg9Var.b5 = iArr2;
                    hg9Var.c5 = i20;
                    return;
                }
                return;
            case 26:
                bh9 bh9Var = (bh9) this.c;
                ArrayList arrayList5 = bh9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str6 = (String) this.e;
                int i21 = this.b;
                int i22 = bh9Var.a;
                if ((message.flags & 1073741824) != 0) {
                    ah9 c = bh9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        ah9 ah9Var = new ah9();
                        ah9Var.a = message.quick_reply_shortcut_id;
                        ah9Var.d = message.id;
                        ug7 ug7Var = new ug7(i22, message, false, true);
                        ah9Var.e = ug7Var;
                        ug7Var.r0(false);
                        if (str6 != null) {
                            ah9Var.b = str6;
                            bh9Var.a(str6);
                        }
                        ah9Var.e.l(i21, str6);
                        ah9Var.f = 1;
                        arrayList5.add(ah9Var);
                        for (int i23 = 0; i23 < arrayList5.size(); i23++) {
                            ((ah9) arrayList5.get(i23)).c = i23;
                        }
                        sr7 a0 = sr7.a0(i22);
                        a0.a.b(new of9(a0, ah9Var, (byte) 4));
                        v18.f(i22).k(124, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            ug7 ug7Var2 = new ug7(i22, message, false, true);
                            c.e = ug7Var2;
                            ug7Var2.r0(false);
                            bh9Var.l();
                            v18.f(i22).k(124, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            bh9Var.l();
                            v18.f(i22).k(124, new Object[0]);
                        }
                    }
                }
                if (str6 == null && i21 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    sr7.a0(i22).n1(arrayList6, true, true, false, bw3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = ztc.h(i22).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new ug7(i22, message, true, true));
                    ep7.s1(i22).A5(5, e8, arrayList7);
                    return;
                }
                return;
            case 27:
                ys9 ys9Var = (ys9) this.c;
                int i26 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str7 = (String) this.e;
                HashMap hashMap = ys9Var.o;
                HashMap hashMap2 = ys9Var.q;
                HashMap hashMap3 = ys9Var.p;
                ArrayList arrayList8 = ys9Var.j;
                ArrayList arrayList9 = ys9Var.i;
                ArrayList arrayList10 = ys9Var.h;
                yvc yvcVar = ys9Var.d;
                int i27 = ys9Var.a;
                ArrayList arrayList11 = ys9Var.e;
                if (i26 == ys9Var.C) {
                    ys9Var.B = -1;
                    if (!(tLObject4 instanceof TL_stars.resaleStarGifts)) {
                        ys9Var.z = false;
                        ys9Var.A = true;
                        if (yvcVar != null) {
                            yvcVar.a(Boolean.valueOf(TextUtils.isEmpty(str7)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    ep7.s1(i27).k4(resalestargifts.users, false);
                    ep7.s1(i27).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str7)) {
                        arrayList11.clear();
                        ys9Var.g = 0;
                        ys9Var.w = 0;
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
                            if (pcb.B1(i27, tL_starGiftUnique2) || (ys9Var.x && j88.p(tL_starGiftUnique2))) {
                                ys9Var.w++;
                            } else {
                                arrayList11.add(tL_starGiftUnique2);
                            }
                        }
                        str7 = str8;
                        z2 = z6;
                    }
                    String str9 = str7;
                    boolean z7 = z2;
                    ys9Var.f = Math.max(arrayList11.size(), resalestargifts.count - ys9Var.w);
                    if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                        ys9Var.g = resalestargifts.unlisted_count;
                    }
                    if (arrayList11.size() < ys9Var.f && !TextUtils.isEmpty(resalestargifts.next_offset)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    ys9Var.A = z3;
                    ys9Var.s = resalestargifts.next_offset;
                    ys9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList13 = resalestargifts.attributes;
                    if (arrayList13 != null && !arrayList13.isEmpty()) {
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList8.clear();
                        arrayList10.addAll(afb.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList9.addAll(afb.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList8.addAll(afb.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        ys9Var.k = resalestargifts.attributes_hash;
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
                    if (yvcVar != null) {
                        yvcVar.a(Boolean.valueOf(z7));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                fda.c(((fda) this.c).getContext(), this.b, ((cda) this.d).a.g(), (f6c) this.e);
                return;
            default:
                lea leaVar = (lea) this.c;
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
                leaVar.getMessagesStorage().f2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                cm.f3(new e59(leaVar, message2, i29, (byte) 8));
                return;
        }
    }

    public uf6(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 23;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    public uf6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public uf6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public uf6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
