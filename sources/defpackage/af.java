package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
public final class af implements ed, xt2, efc, dk7, cfc, lt6, ijb, NativeInstance.PayloadCallback {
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
        on9 on9Var = (on9) this.c;
        AtomicReference atomicReference = on9Var.E;
        StaticLayout staticLayout = on9Var.b;
        ArrayList arrayList = on9Var.x;
        zra.h((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        jsa.a(canvas, on9Var.b);
        gm.drawAnimatedEmojis(canvas, on9Var.b, on9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        o7b o7bVar = (o7b) this.c;
        HashMap hashMap = (HashMap) this.d;
        p7b p7bVar = o7bVar.a;
        int i = p7bVar.Q;
        HashMap hashMap2 = p7bVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((kt6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    o7bVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        p7bVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                p7bVar.f();
            }
        }
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String str = "😀";
        String V = y57.V(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(V)) {
            str = V;
        }
        hd hdVar = new hd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = ot6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = ot6.c0(document, str);
        ConnectionsManager.getInstance(pdc.t0).sendRequest(tL_stickers_addStickerToSet, new eu0(hdVar, i, document, obj, tL_stickers_addStickerToSet, (byte) 13));
        try {
            hdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        la4 la4Var;
        String str;
        db4 db4Var;
        int i;
        zn7 zn7Var = (zn7) this.c;
        wn7 wn7Var = (wn7) this.d;
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (!(view instanceof w94)) {
            Object obj3 = tacVar.H;
            boolean z = obj3 instanceof y57;
            int i2 = this.b;
            int i3 = -1;
            if (z) {
                y57 y57Var = (y57) obj3;
                if (view instanceof la4) {
                    la4Var = (la4) view;
                } else {
                    la4Var = null;
                }
                if (la4Var != null) {
                    float floatValue = f.floatValue();
                    float floatValue2 = f2.floatValue();
                    ea4 ea4Var = la4Var.y;
                    if (la4Var.S >= 1.0f && ea4Var.getVisibility() == 0 && floatValue2 >= ea4Var.getTop() && floatValue2 <= ea4Var.getBottom()) {
                        float scrollX = (floatValue + ea4Var.getScrollX()) - la4.h();
                        int i4 = 0;
                        while (true) {
                            int[] iArr = la4Var.e0;
                            if (i4 >= iArr.length) {
                                break;
                            }
                            if (scrollX >= iArr[i4] && scrollX <= i + la4Var.f0[i4]) {
                                i3 = i4;
                                break;
                            }
                            i4++;
                        }
                    }
                }
                int i5 = i3;
                if (i5 >= 0) {
                    ArrayList arrayList = new ArrayList(la4Var.getMedia());
                    if (i5 < arrayList.size() && zn7Var.getParentActivity() != null) {
                        String f3 = ab4.f((y57) arrayList.get(i5));
                        y57 message = la4Var.getMessage();
                        if (f3 != null) {
                            db4Var = zn7Var.m0(i2, message, "open_media", f3);
                        } else {
                            db4Var = null;
                        }
                        PhotoViewer.q0().T1(null, zn7Var, null);
                        if (PhotoViewer.q0().n1(arrayList, i5, y57.B0(((y57) arrayList.get(0)).k), 0L, 0L, new on7(zn7Var, i2, message)) && db4Var != null) {
                            zn7Var.g0(db4Var, true, null);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (la4Var != null && la4Var.S > 0.5f && la4Var.M && la4Var.b0 > la4Var.c0 && la4Var.T < 1.0f) {
                    String E0 = zn7.E0(i2, y57Var);
                    HashMap hashMap = zn7Var.W;
                    xn7 xn7Var = (xn7) hashMap.get(E0);
                    if (xn7Var == null || xn7Var.b < 1.0f) {
                        zn7Var.I0(zn7Var.m0(i2, y57Var, "expand", null));
                    }
                    if (xn7Var == null) {
                        xn7Var = new xn7(zn7Var, 0.0f, 0.0f);
                        hashMap.put(E0, xn7Var);
                    }
                    xn7Var.a(1.0f);
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    long B0 = y57.B0(y57Var.k);
                    if (B0 < 0) {
                        str = "chat_id";
                    } else {
                        str = "user_id";
                    }
                    bundle.putLong(str, Math.abs(B0));
                    bundle.putInt("message_id", y57Var.e1());
                    bundle.putBoolean("from_news", true);
                    bundle.putBoolean("for_news", true);
                    if (zn7Var.getMessagesController().C(bundle, zn7Var, null, null)) {
                        cv1 cv1Var = new cv1(bundle);
                        cv1Var.ub = y57Var;
                        zn7Var.a0.b();
                        zn7Var.G0(cv1Var, i2, y57Var);
                        zn7Var.presentFragment(cv1Var);
                        return;
                    }
                    return;
                }
            }
            int i6 = tacVar.d;
            if (i6 == -1) {
                zn7Var.B0(i2, wn7Var.q);
                return;
            } else if (i6 == -2) {
                zn7Var.A0();
                return;
            } else {
                return;
            }
        }
        throw null;
    }

    @Override
    public final Object j() {
        ((zm3) ((ba0) this.c).d).E((ta0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override
    public final void w(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hj hjVar = (hj) obj2;
                pg7 pg7Var = (pg7) obj;
                String trim = hjVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    pg7Var.a(trim);
                    hdVar.dismiss();
                    return;
                }
                gl.A3(hjVar);
                return;
            case 1:
                l41 l41Var = (l41) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = l41Var.getText().toString();
                if (obj3.length() > 32) {
                    gl.A3(l41Var);
                    return;
                }
                s41 d = s41.d(i3);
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
                cv1 cv1Var = (cv1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                cv1Var.getMessagesController().L3(cv1Var.e, cv1Var.f, this.b, false, !zArr[1], z);
                w21 B = e31.B(cv1Var, true, null, null, cv1Var.Ca);
                B.j();
                a21 a21Var = B.e;
                a21Var.postDelayed(new k11(a21Var, (byte) 2), 550L);
                return;
            case 3:
                ((cv1) obj2).C9(i3, (y57) obj);
                return;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).i0(i3, (ArrayList) obj);
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                ha5 ha5Var = ((e95) obj2).r1.b;
                ha5Var.T2.C(i3, editTextBoldCursor.getText().toString());
                gl.u1(editTextBoldCursor);
                UndoView d1 = ha5Var.d1();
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
                if (!arrayList.isEmpty() && gl.I1((e) b00.g(1, arrayList))) {
                    yd6 yd6Var = new yd6(0);
                    yd6Var.M0 = new vg(hashMap, i3, (byte) 9);
                    launchActivity.t0(yd6Var);
                    return;
                }
                return;
            case 8:
                ((yd6) obj2).H0(900, i3, (TLRPC.User) obj);
                return;
            case 11:
                otc.K0(i3, (kqb) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).p0((cs7) obj, i3);
                return;
            case 15:
                ty9 ty9Var = (ty9) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = ty9Var.getText().toString();
                if (obj4.length() > 12) {
                    gl.A3(ty9Var);
                    return;
                }
                ce7.s1(i3).w4(e79.d(reaction), obj4);
                hdVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).i0(i3, (boolean[]) obj);
                return;
        }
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
