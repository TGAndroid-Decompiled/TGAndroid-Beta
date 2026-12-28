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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
public final class tg implements re, nv2, b8f, gp7, z7f, py6, xob, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public tg(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg.accept(java.lang.Object):void");
    }

    @Override
    public final void b(Canvas canvas) {
        et9 et9Var = (et9) this.c;
        AtomicReference atomicReference = et9Var.H;
        StaticLayout staticLayout = et9Var.b;
        ArrayList arrayList = et9Var.x;
        pxa.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        zxa.a(canvas, et9Var.b);
        nn.drawAnimatedEmojis(canvas, et9Var.b, et9Var.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        ycb ycbVar = (ycb) this.c;
        HashMap hashMap = (HashMap) this.d;
        zcb zcbVar = ycbVar.a;
        int i = zcbVar.T;
        HashMap hashMap2 = zcbVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((oy6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ycbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        zcbVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                zcbVar.f();
            }
        }
    }

    @Override
    public final Object h() {
        ((bl2) ((dc0) this.c).d).I((vc0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String W = xa7.W(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(W)) {
            str = W;
        }
        ze zeVar = new ze(3, null, context);
        ?? tLMethod = new TLMethod();
        tLMethod.stickerset = sy6.c0(tL_messages_stickerSet.set);
        tLMethod.sticker = sy6.d0(document, str);
        ConnectionsManager.getInstance(b6f.w0).sendRequest(tLMethod, new vv0(zeVar, i, document, obj, (Object) tLMethod, (byte) 13));
        try {
            zeVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((st7) this.c).i1(this.b, (ot7) this.d, (d3f) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override
    public final void u(ze zeVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                pk pkVar = (pk) obj2;
                vl7 vl7Var = (vl7) obj;
                String trim = pkVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    vl7Var.a(trim);
                    zeVar.dismiss();
                    return;
                }
                nm.E3(pkVar);
                return;
            case 1:
                b61 b61Var = (b61) obj2;
                wrb wrbVar = (wrb) obj;
                String obj3 = b61Var.getText().toString();
                if (obj3.length() > 32) {
                    nm.E3(b61Var);
                    return;
                }
                i61 d = i61.d(i3);
                wrb c = d.c(wrbVar.link);
                if (c != null) {
                    d2c d2cVar = new d2c();
                    d2cVar.message = c.message;
                    d2cVar.entities = c.entities;
                    d2cVar.title = obj3;
                    d.b(c, d2cVar, null);
                }
                zeVar.dismiss();
                return;
            case 2:
                yv1 yv1Var = (yv1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                yv1Var.getMessagesController().S3(yv1Var.e, yv1Var.f, this.b, false, !zArr[1], z);
                n41 B = u41.B(yv1Var, true, null, null, yv1Var.Na);
                B.j();
                s31 s31Var = B.e;
                s31Var.postDelayed(new c31(s31Var, (byte) 2), 550L);
                return;
            case 3:
                ((yv1) obj2).N9(i3, (xa7) obj);
                return;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).s0(i3, (ArrayList) obj);
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                mg5 mg5Var = ((nf5) obj2).q1.b;
                mg5Var.S2.C(i3, editTextBoldCursor.getText().toString());
                nm.x1(editTextBoldCursor);
                UndoView Y0 = mg5Var.Y0();
                if (i3 == 0) {
                    i2 = 39;
                } else {
                    i2 = 100;
                }
                Y0.j(i2, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    return;
                }
                return;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty() && nm.L1((e) h50.g(1, arrayList))) {
                    qj6 qj6Var = new qj6(0);
                    qj6Var.P0 = new oi(hashMap, i3, (byte) 10);
                    launchActivity.u0(qj6Var);
                    return;
                }
                return;
            case 8:
                ((qj6) obj2).Q0(900, i3, (qzc) obj);
                return;
            case 11:
                cof.Y0(i3, (wie) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).z0((wy7) obj, i3);
                return;
            case 15:
                m4a m4aVar = (m4a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = m4aVar.getText().toString();
                if (obj4.length() > 12) {
                    nm.E3(m4aVar);
                    return;
                }
                gj7.w1(i3).D4(id9.e(reaction), obj4);
                zeVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).s0(i3, (boolean[]) obj);
                return;
        }
    }

    public tg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public tg(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
