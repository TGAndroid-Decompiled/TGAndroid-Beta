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
public final class af implements ed, ru2, thc, fm7, rhc, kv6, vlb, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public af(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void a(Canvas canvas) {
        aq9 aq9Var = (aq9) this.c;
        AtomicReference atomicReference = aq9Var.E;
        StaticLayout staticLayout = aq9Var.b;
        ArrayList arrayList = aq9Var.x;
        mua.h((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        wua.a(canvas, aq9Var.b);
        gm.drawAnimatedEmojis(canvas, aq9Var.b, aq9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af.accept(java.lang.Object):void");
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        aab aabVar = (aab) this.c;
        HashMap hashMap = (HashMap) this.d;
        bab babVar = aabVar.a;
        int i = babVar.Q;
        HashMap hashMap2 = babVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((jv6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    aabVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        babVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                babVar.f();
            }
        }
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((hq7) this.c).K0(this.b, (eq7) this.d, (hdc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = z77.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        hd hdVar = new hd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = nv6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = nv6.c0(document, str);
        ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_stickers_addStickerToSet, new qu0(hdVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            hdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final Object j() {
        ((un3) ((la0) this.c).d).F((db0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void r(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hj hjVar = (hj) obj2;
                ti7 ti7Var = (ti7) obj;
                String trim = hjVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    ti7Var.a(trim);
                    hdVar.dismiss();
                    return;
                }
                gl.A3(hjVar);
                return;
            case 1:
                w41 w41Var = (w41) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = w41Var.getText().toString();
                if (obj3.length() > 32) {
                    gl.A3(w41Var);
                    return;
                }
                d51 d = d51.d(i3);
                TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                if (c != null) {
                    TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                    tL_inputBusinessChatLink.message = c.message;
                    tL_inputBusinessChatLink.entities = c.entities;
                    tL_inputBusinessChatLink.title = obj3;
                    d.b(c, tL_inputBusinessChatLink, null);
                }
                hdVar.dismiss();
                return;
            case 2:
                ov1 ov1Var = (ov1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                ov1Var.getMessagesController().L3(ov1Var.e, ov1Var.f, this.b, false, !zArr[1], z);
                h31 B = p31.B(ov1Var, true, null, null, ov1Var.Da);
                B.j();
                l21 l21Var = B.e;
                l21Var.postDelayed(new v11(l21Var, (byte) 2), 550L);
                return;
            case 3:
                ((ov1) obj2).C9(i3, (z77) obj);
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
                jc5 jc5Var = ((fb5) obj2).n1.b;
                jc5Var.P2.C(i3, editTextBoldCursor.getText().toString());
                gl.u1(editTextBoldCursor);
                UndoView X0 = jc5Var.X0();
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
                if (!arrayList.isEmpty() && gl.I1((e) m00.g(1, arrayList))) {
                    ag6 ag6Var = new ag6(0);
                    ag6Var.M0 = new vg(hashMap, i3, (byte) 9);
                    launchActivity.t0(ag6Var);
                    return;
                }
                return;
            case 8:
                ((ag6) obj2).I0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                dwc.O0(i3, (atb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).r0((pu7) obj, i3);
                return;
            case 15:
                e1a e1aVar = (e1a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = e1aVar.getText().toString();
                if (obj4.length() > 12) {
                    gl.A3(e1aVar);
                    return;
                }
                fg7.s1(i3).w4(o99.d(reaction), obj4);
                hdVar.dismiss();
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

    public af(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public af(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
