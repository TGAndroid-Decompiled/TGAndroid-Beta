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
public final class kf implements nd, kv2, dkc, gn7, bkc, pw6, bob, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public kf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void a(Canvas canvas) {
        ur9 ur9Var = (ur9) this.c;
        AtomicReference atomicReference = ur9Var.E;
        StaticLayout staticLayout = ur9Var.b;
        ArrayList arrayList = ur9Var.x;
        swa.h((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        cxa.a(canvas, ur9Var.b);
        pm.drawAnimatedEmojis(canvas, ur9Var.b, ur9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf.accept(java.lang.Object):void");
    }

    @Override
    public final void e(String str, ArrayList arrayList) {
        fcb fcbVar = (fcb) this.c;
        HashMap hashMap = (HashMap) this.d;
        gcb gcbVar = fcbVar.a;
        int i = gcbVar.Q;
        HashMap hashMap2 = gcbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((ow6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    fcbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        gcbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                gcbVar.f();
            }
        }
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = e97.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        qd qdVar = new qd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = sw6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = sw6.c0(document, str);
        ConnectionsManager.getInstance(nic.t0).sendRequest(tL_stickers_addStickerToSet, new dv0(qdVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            qdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final Object i() {
        ((oo3) ((za0) this.c).d).E((rb0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((lr7) this.c).a1(this.b, (hr7) this.d, (rfc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qj qjVar = (qj) obj2;
                yj7 yj7Var = (yj7) obj;
                String trim = qjVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    yj7Var.a(trim);
                    qdVar.dismiss();
                    return;
                }
                pl.B3(qjVar);
                return;
            case 1:
                j51 j51Var = (j51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = j51Var.getText().toString();
                if (obj3.length() > 32) {
                    pl.B3(j51Var);
                    return;
                }
                q51 d = q51.d(i3);
                TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                if (c != null) {
                    TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                    tL_inputBusinessChatLink.message = c.message;
                    tL_inputBusinessChatLink.entities = c.entities;
                    tL_inputBusinessChatLink.title = obj3;
                    d.b(c, tL_inputBusinessChatLink, null);
                }
                qdVar.dismiss();
                return;
            case 2:
                bw1 bw1Var = (bw1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                bw1Var.getMessagesController().M3(bw1Var.e, bw1Var.f, this.b, false, !zArr[1], z);
                u31 B = c41.B(bw1Var, true, null, null, bw1Var.Da);
                B.j();
                y21 y21Var = B.e;
                y21Var.postDelayed(new i21(y21Var, (byte) 2), 550L);
                return;
            case 3:
                ((bw1) obj2).C9(i3, (e97) obj);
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
                nd5 nd5Var = ((jc5) obj2).n1.b;
                nd5Var.P2.C(i3, editTextBoldCursor.getText().toString());
                pl.v1(editTextBoldCursor);
                UndoView X0 = nd5Var.X0();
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
                if (!arrayList.isEmpty() && pl.J1((e) a10.g(1, arrayList))) {
                    gh6 gh6Var = new gh6(0);
                    gh6Var.M0 = new eh(hashMap, i3, (byte) 9);
                    launchActivity.t0(gh6Var);
                    return;
                }
                return;
            case 8:
                ((gh6) obj2).I0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                pyc.O0(i3, (hvb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).r0((pw7) obj, i3);
                return;
            case 15:
                a3a a3aVar = (a3a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = a3aVar.getText().toString();
                if (obj4.length() > 12) {
                    pl.B3(a3aVar);
                    return;
                }
                kh7.s1(i3).x4(nb9.d(reaction), obj4);
                qdVar.dismiss();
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

    public kf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public kf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
