package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
public final class cg implements fe, tu2, pfc, yk7, nfc, fu6, sjb, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public cg(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg.accept(java.lang.Object):void");
    }

    @Override
    public final void b(Canvas canvas) {
        yn9 yn9Var = (yn9) this.c;
        AtomicReference atomicReference = yn9Var.E;
        StaticLayout staticLayout = yn9Var.b;
        ArrayList arrayList = yn9Var.x;
        isa.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        ssa.a(canvas, yn9Var.b);
        hn.drawAnimatedEmojis(canvas, yn9Var.b, yn9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        v7b v7bVar = (v7b) this.c;
        HashMap hashMap = (HashMap) this.d;
        w7b w7bVar = v7bVar.a;
        int i = w7bVar.Q;
        HashMap hashMap2 = w7bVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((eu6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    v7bVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        w7bVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                w7bVar.f();
            }
        }
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = s67.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        ie ieVar = new ie(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = iu6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = iu6.c0(document, str);
        ConnectionsManager.getInstance(aec.t0).sendRequest(tL_stickers_addStickerToSet, new ev0(ieVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            ieVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final Object k() {
        ((wn3) ((bb0) this.c).d).E((tb0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ya4 ya4Var;
        String str;
        kb4 kb4Var;
        int i;
        qo7 qo7Var = (qo7) this.c;
        oo7 oo7Var = (oo7) this.d;
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        Object obj3 = ebcVar.H;
        boolean z = obj3 instanceof s67;
        int i2 = this.b;
        int i3 = -1;
        if (z) {
            s67 s67Var = (s67) obj3;
            if (view instanceof ya4) {
                ya4Var = (ya4) view;
            } else {
                ya4Var = null;
            }
            if (ya4Var != null) {
                float floatValue = f.floatValue();
                float floatValue2 = f2.floatValue();
                HorizontalScrollView horizontalScrollView = ya4Var.y;
                if (ya4Var.R >= 1.0f && horizontalScrollView.getVisibility() == 0 && floatValue2 >= horizontalScrollView.getTop() && floatValue2 <= horizontalScrollView.getBottom()) {
                    float scrollX = (floatValue + horizontalScrollView.getScrollX()) - ya4.g();
                    int i4 = 0;
                    while (true) {
                        int[] iArr = ya4Var.d0;
                        if (i4 >= iArr.length) {
                            break;
                        }
                        if (scrollX >= iArr[i4] && scrollX <= i + ya4Var.e0[i4]) {
                            i3 = i4;
                            break;
                        }
                        i4++;
                    }
                }
            }
            int i5 = i3;
            if (i5 >= 0) {
                ArrayList arrayList = new ArrayList(ya4Var.getMedia());
                if (i5 < arrayList.size() && qo7Var.getParentActivity() != null) {
                    String f3 = hb4.f((s67) arrayList.get(i5));
                    s67 message = ya4Var.getMessage();
                    if (f3 != null) {
                        kb4Var = qo7Var.n0(i2, message, "open_media", f3);
                    } else {
                        kb4Var = null;
                    }
                    PhotoViewer.r0().T1(null, qo7Var, null);
                    if (PhotoViewer.r0().n1(arrayList, i5, s67.B0(((s67) arrayList.get(0)).k), 0L, 0L, new fo7(i2, message, qo7Var)) && kb4Var != null) {
                        qo7Var.h0(kb4Var, true, null);
                        return;
                    }
                    return;
                }
                return;
            } else if (ya4Var != null && ya4Var.R > 0.5f && ya4Var.L && ya4Var.a0 > ya4Var.b0 && ya4Var.S < 1.0f) {
                String z0 = qo7.z0(i2, s67Var);
                HashMap hashMap = qo7Var.W;
                po7 po7Var = (po7) hashMap.get(z0);
                if (po7Var == null || po7Var.b < 1.0f) {
                    qo7Var.D0(qo7Var.n0(i2, s67Var, "expand", null));
                }
                if (po7Var == null) {
                    po7Var = new po7(qo7Var, 0.0f, 0.0f);
                    hashMap.put(z0, po7Var);
                }
                po7Var.a(1.0f);
                return;
            } else {
                Bundle bundle = new Bundle();
                long B0 = s67.B0(s67Var.k);
                if (B0 < 0) {
                    str = "chat_id";
                } else {
                    str = "user_id";
                }
                bundle.putLong(str, Math.abs(B0));
                bundle.putInt("message_id", s67Var.e1());
                bundle.putBoolean("from_news", true);
                bundle.putBoolean("for_news", true);
                if (qo7Var.getMessagesController().C(bundle, qo7Var, null, null)) {
                    zv1 zv1Var = new zv1(bundle);
                    zv1Var.ub = s67Var;
                    qo7Var.a0.b();
                    qo7Var.B0(zv1Var, i2, s67Var);
                    qo7Var.presentFragment(zv1Var);
                    return;
                }
                return;
            }
        }
        int i6 = ebcVar.d;
        if (i6 == -1) {
            qo7Var.w0(i2, oo7Var.q);
        } else if (i6 == -2) {
            qo7Var.v0();
        }
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override
    public final void v(ie ieVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ik ikVar = (ik) obj2;
                lh7 lh7Var = (lh7) obj;
                String trim = ikVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    lh7Var.a(trim);
                    ieVar.dismiss();
                    return;
                }
                hm.z3(ikVar);
                return;
            case 1:
                k51 k51Var = (k51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = k51Var.getText().toString();
                if (obj3.length() > 32) {
                    hm.z3(k51Var);
                    return;
                }
                r51 d = r51.d(i3);
                TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                if (c != null) {
                    TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                    tL_inputBusinessChatLink.message = c.message;
                    tL_inputBusinessChatLink.entities = c.entities;
                    tL_inputBusinessChatLink.title = obj3;
                    d.b(c, tL_inputBusinessChatLink, null);
                }
                ieVar.dismiss();
                return;
            case 2:
                zv1 zv1Var = (zv1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                zv1Var.getMessagesController().M3(zv1Var.e, zv1Var.f, this.b, false, !zArr[1], z);
                v31 B = d41.B(zv1Var, true, null, null, zv1Var.Ca);
                B.j();
                z21 z21Var = B.e;
                z21Var.postDelayed(new j21(z21Var, (byte) 2), 550L);
                return;
            case 3:
                ((zv1) obj2).D9(i3, (s67) obj);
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
                db5 db5Var = ((z95) obj2).r1.b;
                db5Var.T2.C(i3, editTextBoldCursor.getText().toString());
                hm.t1(editTextBoldCursor);
                UndoView d1 = db5Var.d1();
                if (i3 == 0) {
                    i2 = 39;
                } else {
                    i2 = 100;
                }
                d1.j(i2, 0L, null);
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
                if (!arrayList.isEmpty() && hm.H1((e) b10.g(1, arrayList))) {
                    te6 te6Var = new te6(0);
                    te6Var.M0 = new wh(hashMap, i3, (byte) 9);
                    launchActivity.t0(te6Var);
                    return;
                }
                return;
            case 8:
                ((te6) obj2).I0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                ytc.L0(i3, (wqb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).r0((ns7) obj, i3);
                return;
            case 15:
                cz9 cz9Var = (cz9) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = cz9Var.getText().toString();
                if (obj4.length() > 12) {
                    hm.z3(cz9Var);
                    return;
                }
                ye7.t1(i3).x4(l79.d(reaction), obj4);
                ieVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).k0(i3, (boolean[]) obj);
                return;
        }
    }

    public cg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public cg(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
