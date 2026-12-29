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
public final class tg implements re, ov2, sbf, lq7, qbf, wz6, frb, NativeInstance.PayloadCallback {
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
        wu9 wu9Var = (wu9) this.c;
        AtomicReference atomicReference = wu9Var.H;
        StaticLayout staticLayout = wu9Var.b;
        ArrayList arrayList = wu9Var.x;
        kza.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        uza.a(canvas, wu9Var.b);
        nn.drawAnimatedEmojis(canvas, wu9Var.b, wu9Var.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        reb rebVar = (reb) this.c;
        HashMap hashMap = (HashMap) this.d;
        seb sebVar = rebVar.a;
        int i = sebVar.T;
        HashMap hashMap2 = sebVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((vz6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    rebVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        sebVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                sebVar.f();
            }
        }
    }

    @Override
    public final Object h() {
        ((cl2) ((dc0) this.c).d).I((vc0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String W = dc7.W(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(W)) {
            str = W;
        }
        ze zeVar = new ze(3, null, context);
        ?? tLMethod = new TLMethod();
        tLMethod.stickerset = zz6.c0(tL_messages_stickerSet.set);
        tLMethod.sticker = zz6.d0(document, str);
        ConnectionsManager.getInstance(t9f.w0).sendRequest(tLMethod, new vv0(zeVar, i, document, obj, (Object) tLMethod, (byte) 13));
        try {
            zeVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((xu7) this.c).i1(this.b, (tu7) this.d, (v6f) obj, (View) obj2, (Float) serializable, (Float) serializable2);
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
                an7 an7Var = (an7) obj;
                String trim = pkVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    an7Var.a(trim);
                    zeVar.dismiss();
                    return;
                }
                nm.E3(pkVar);
                return;
            case 1:
                c61 c61Var = (c61) obj2;
                eub eubVar = (eub) obj;
                String obj3 = c61Var.getText().toString();
                if (obj3.length() > 32) {
                    nm.E3(c61Var);
                    return;
                }
                j61 d = j61.d(i3);
                eub c = d.c(eubVar.link);
                if (c != null) {
                    u4c u4cVar = new u4c();
                    u4cVar.message = c.message;
                    u4cVar.entities = c.entities;
                    u4cVar.title = obj3;
                    d.b(c, u4cVar, null);
                }
                zeVar.dismiss();
                return;
            case 2:
                yv1 yv1Var = (yv1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                yv1Var.getMessagesController().Q3(yv1Var.e, yv1Var.f, this.b, false, !zArr[1], z);
                o41 B = v41.B(yv1Var, true, null, null, yv1Var.Na);
                B.j();
                t31 t31Var = B.e;
                t31Var.postDelayed(new d31(t31Var, (byte) 2), 550L);
                return;
            case 3:
                ((yv1) obj2).N9(i3, (dc7) obj);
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
                og5 og5Var = ((pf5) obj2).q1.b;
                og5Var.S2.C(i3, editTextBoldCursor.getText().toString());
                nm.x1(editTextBoldCursor);
                UndoView Y0 = og5Var.Y0();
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
                    lk6 lk6Var = new lk6(0);
                    lk6Var.P0 = new oi(hashMap, i3, (byte) 10);
                    launchActivity.u0(lk6Var);
                    return;
                }
                return;
            case 8:
                ((lk6) obj2).Q0(900, i3, (k2d) obj);
                return;
            case 11:
                wrf.Y0(i3, (ule) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).z0((c08) obj, i3);
                return;
            case 15:
                h6a h6aVar = (h6a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = h6aVar.getText().toString();
                if (obj4.length() > 12) {
                    nm.E3(h6aVar);
                    return;
                }
                mk7.w1(i3).B4(af9.e(reaction), obj4);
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
