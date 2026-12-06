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
public final class qf implements td, ov2, kkc, mn7, ikc, vw6, job, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public qf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void a(Canvas canvas) {
        fs9 fs9Var = (fs9) this.c;
        AtomicReference atomicReference = fs9Var.E;
        StaticLayout staticLayout = fs9Var.b;
        ArrayList arrayList = fs9Var.x;
        axa.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        lxa.a(canvas, fs9Var.b);
        um.drawAnimatedEmojis(canvas, fs9Var.b, fs9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf.accept(java.lang.Object):void");
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        ocb ocbVar = (ocb) this.c;
        HashMap hashMap = (HashMap) this.d;
        pcb pcbVar = ocbVar.a;
        int i = pcbVar.Q;
        HashMap hashMap2 = pcbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((uw6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ocbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        pcbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                pcbVar.f();
            }
        }
    }

    @Override
    public final Object f() {
        ((uo3) ((eb0) this.c).d).E((wb0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = k97.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        wd wdVar = new wd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = yw6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = yw6.c0(document, str);
        ConnectionsManager.getInstance(uic.t0).sendRequest(tL_stickers_addStickerToSet, new iv0(wdVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            wdVar.t(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((rr7) this.c).b1(this.b, (nr7) this.d, (yfc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final void r(wd wdVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                wj wjVar = (wj) obj2;
                ek7 ek7Var = (ek7) obj;
                String trim = wjVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    ek7Var.a(trim);
                    wdVar.dismiss();
                    return;
                }
                ul.B3(wjVar);
                return;
            case 1:
                o51 o51Var = (o51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = o51Var.getText().toString();
                if (obj3.length() > 32) {
                    ul.B3(o51Var);
                    return;
                }
                v51 d = v51.d(i3);
                TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                if (c != null) {
                    TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                    tL_inputBusinessChatLink.message = c.message;
                    tL_inputBusinessChatLink.entities = c.entities;
                    tL_inputBusinessChatLink.title = obj3;
                    d.b(c, tL_inputBusinessChatLink, null);
                }
                wdVar.dismiss();
                return;
            case 2:
                gw1 gw1Var = (gw1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, this.b, false, !zArr[1], z);
                z31 B = h41.B(gw1Var, true, null, null, gw1Var.Da);
                B.j();
                d31 d31Var = B.e;
                d31Var.postDelayed(new n21(d31Var, (byte) 2), 550L);
                return;
            case 3:
                ((gw1) obj2).C9(i3, (k97) obj);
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
                td5 td5Var = ((pc5) obj2).n1.b;
                td5Var.P2.C(i3, editTextBoldCursor.getText().toString());
                ul.v1(editTextBoldCursor);
                UndoView X0 = td5Var.X0();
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
                if (!arrayList.isEmpty() && ul.J1((e) f10.g(1, arrayList))) {
                    lh6 lh6Var = new lh6(0);
                    lh6Var.M0 = new kh(hashMap, i3, (byte) 9);
                    launchActivity.t0(lh6Var);
                    return;
                }
                return;
            case 8:
                ((lh6) obj2).I0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                wyc.O0(i3, (nvb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).r0((ww7) obj, i3);
                return;
            case 15:
                l3a l3aVar = (l3a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = l3aVar.getText().toString();
                if (obj4.length() > 12) {
                    ul.B3(l3aVar);
                    return;
                }
                qh7.s1(i3).x4(wb9.d(reaction), obj4);
                wdVar.dismiss();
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

    public qf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public qf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
