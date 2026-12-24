package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_checkChatInvite;
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.ui.LaunchActivity;
public final class jv0 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public jv0(l61 l61Var, ry0[] ry0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = l61Var;
        this.e = ry0VarArr;
        this.b = i;
        this.f = tLObject;
        this.d = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                bm.g3(new pu((vw0) obj4, (String) obj, tLObject, tL_error, this.b, (qw0) obj2, (sw0) obj3));
                return;
            case 1:
                bm.g3(new of(tLObject, this.b, (de) obj4, (Context) obj, (k0c) obj2, (ej5) obj3));
                return;
            case 2:
                bm.g3(new of((ze2) obj4, this.b, tLObject, (ut0) obj, (ArrayList) obj2, (HashSet) obj3, (byte) 5));
                return;
            case 3:
                bm.g3(new pu(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (op1) obj3));
                return;
            case 4:
                bm.g3(new pu((de) obj4, (r11) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                return;
            case 5:
                String str = LaunchActivity.G1;
                bm.g3(new pu((LaunchActivity) obj4, tLObject, (r11) obj2, tL_error, (pk7) obj3, this.b, (String) obj, (byte) 11));
                return;
            case 6:
                String str2 = LaunchActivity.G1;
                bm.g3(new pu((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (n86) obj3, this.b, (String) obj));
                return;
            case 7:
                String str3 = LaunchActivity.G1;
                bm.g3(new pu((LaunchActivity) obj4, tL_error, tLObject, this.b, (de) obj2, (n86) obj3, (String) obj));
                return;
            case 8:
                bm.g3(new pu((x87) obj4, this.b, (ArrayList) obj, (kp6) obj2, tL_error, tLObject, (pk7) obj3));
                return;
            case 9:
                bm.g3(new of(tLObject, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (bu1) obj2, (tr5) obj3, (byte) 9));
                return;
            case 10:
                bm.g3(new of((it8) obj4, (Integer[]) obj, this.b, tLObject, (ArrayList) obj2, (TLRPC.PollAnswerVoters) obj3, (byte) 10));
                return;
            case 11:
                bm.g3(new of((l61) obj4, tLObject, (ry0[]) obj, (k0c) obj2, this.b, (TLMethod_messages_checkChatInvite) obj3));
                return;
            case 12:
                bm.g3(new ef7((l61) obj4, (ry0[]) obj2, this.b, (TLObject) obj3, (String) obj, (byte) 29));
                return;
            case 13:
                bm.g3(new pu((de) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLMethod_stickers_addStickerToSet) obj3));
                return;
            default:
                bm.g3(new of((zjb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                return;
        }
    }

    public jv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public jv0(l61 l61Var, ry0[] ry0VarArr, k0c k0cVar, int i, TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = l61Var;
        this.d = ry0VarArr;
        this.e = k0cVar;
        this.b = i;
        this.f = tLMethod_messages_checkChatInvite;
    }

    public jv0(zjb zjbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = zjbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public jv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public jv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public jv0(LaunchActivity launchActivity, int i, de deVar, n86 n86Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = deVar;
        this.f = n86Var;
        this.d = str;
    }

    public jv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
