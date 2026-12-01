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
public final class af implements ed, ru2, qhc, fm7, ohc, lv6, ulb, NativeInstance.PayloadCallback {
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
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af.accept(java.lang.Object):void");
    }

    @Override
    public final void b(Canvas canvas) {
        yp9 yp9Var = (yp9) this.c;
        AtomicReference atomicReference = yp9Var.E;
        StaticLayout staticLayout = yp9Var.b;
        ArrayList arrayList = yp9Var.x;
        lua.h((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        vua.a(canvas, yp9Var.b);
        gm.drawAnimatedEmojis(canvas, yp9Var.b, yp9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void f(String str, ArrayList arrayList) {
        z9b z9bVar = (z9b) this.c;
        HashMap hashMap = (HashMap) this.d;
        aab aabVar = z9bVar.a;
        int i = aabVar.Q;
        HashMap hashMap2 = aabVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((kv6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    z9bVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        aabVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                aabVar.f();
            }
        }
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = a87.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        hd hdVar = new hd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = ov6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = ov6.c0(document, str);
        ConnectionsManager.getInstance(bgc.t0).sendRequest(tL_stickers_addStickerToSet, new qu0(hdVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            hdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((gq7) this.c).E0(this.b, (dq7) this.d, (fdc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final Object n() {
        ((vn3) ((la0) this.c).d).F((db0) this.d, this.b + 1, false);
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
                ((ov1) obj2).B9(i3, (a87) obj);
                return;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).j0(i3, (ArrayList) obj);
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                jc5 jc5Var = ((gb5) obj2).n1.b;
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
                    bg6 bg6Var = new bg6(0);
                    bg6Var.M0 = new vg(hashMap, i3, (byte) 9);
                    launchActivity.t0(bg6Var);
                    return;
                }
                return;
            case 8:
                ((bg6) obj2).H0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                cwc.N0(i3, (ysb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).q0((ou7) obj, i3);
                return;
            case 15:
                d1a d1aVar = (d1a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = d1aVar.getText().toString();
                if (obj4.length() > 12) {
                    gl.A3(d1aVar);
                    return;
                }
                fg7.s1(i3).w4(m99.d(reaction), obj4);
                hdVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).j0(i3, (boolean[]) obj);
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
