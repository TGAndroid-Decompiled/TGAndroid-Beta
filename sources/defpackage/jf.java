package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
public final class jf implements md, kv2, nic, um7, lic, dw6, nmb, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public jf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void a(Canvas canvas) {
        pq9 pq9Var = (pq9) this.c;
        AtomicReference atomicReference = pq9Var.E;
        StaticLayout staticLayout = pq9Var.b;
        ArrayList arrayList = pq9Var.x;
        eva.h((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        ova.a(canvas, pq9Var.b);
        om.drawAnimatedEmojis(canvas, pq9Var.b, pq9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf.accept(java.lang.Object):void");
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        sab sabVar = (sab) this.c;
        HashMap hashMap = (HashMap) this.d;
        tab tabVar = sabVar.a;
        int i = tabVar.Q;
        HashMap hashMap2 = tabVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((cw6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    sabVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        tabVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                tabVar.f();
            }
        }
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((wq7) this.c).M0(this.b, (tq7) this.d, (bec) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = s87.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        pd pdVar = new pd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = gw6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = gw6.c0(document, str);
        ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_stickers_addStickerToSet, new cv0(pdVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            pdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final Object m() {
        ((no3) ((ya0) this.c).d).F((qb0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void n(pd pdVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                pj pjVar = (pj) obj2;
                mj7 mj7Var = (mj7) obj;
                String trim = pjVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    mj7Var.a(trim);
                    pdVar.dismiss();
                    return;
                }
                ol.A3(pjVar);
                return;
            case 1:
                i51 i51Var = (i51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = i51Var.getText().toString();
                if (obj3.length() > 32) {
                    ol.A3(i51Var);
                    return;
                }
                p51 d = p51.d(i3);
                TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                if (c != null) {
                    TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                    tL_inputBusinessChatLink.message = c.message;
                    tL_inputBusinessChatLink.entities = c.entities;
                    tL_inputBusinessChatLink.title = obj3;
                    d.b(c, tL_inputBusinessChatLink, null);
                }
                pdVar.dismiss();
                return;
            case 2:
                bw1 bw1Var = (bw1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                bw1Var.getMessagesController().K3(bw1Var.e, bw1Var.f, this.b, false, !zArr[1], z);
                t31 B = b41.B(bw1Var, true, null, null, bw1Var.Da);
                B.j();
                x21 x21Var = B.e;
                x21Var.postDelayed(new h21(x21Var, (byte) 2), 550L);
                return;
            case 3:
                ((bw1) obj2).C9(i3, (s87) obj);
                return;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).k0(i3, (ArrayList) obj);
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                dd5 dd5Var = ((zb5) obj2).n1.b;
                dd5Var.P2.C(i3, editTextBoldCursor.getText().toString());
                ol.u1(editTextBoldCursor);
                UndoView X0 = dd5Var.X0();
                if (i3 == 0) {
                    i2 = 39;
                } else {
                    i2 = 100;
                }
                X0.j(i2, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    return;
                }
                return;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.C1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && ol.I1((e) z00.g(1, arrayList))) {
                    ug6 ug6Var = new ug6(0);
                    ug6Var.M0 = new dh(hashMap, i3, (byte) 9);
                    launchActivity.t0(ug6Var);
                    return;
                }
                return;
            case 8:
                ((ug6) obj2).I0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                xwc.O0(i3, (rtb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).r0((ev7) obj, i3);
                return;
            case 15:
                t1a t1aVar = (t1a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = t1aVar.getText().toString();
                if (obj4.length() > 12) {
                    ol.A3(t1aVar);
                    return;
                }
                yg7.s1(i3).v4(ea9.d(reaction), obj4);
                pdVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).k0(i3, (boolean[]) obj);
                return;
        }
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public jf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public jf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
